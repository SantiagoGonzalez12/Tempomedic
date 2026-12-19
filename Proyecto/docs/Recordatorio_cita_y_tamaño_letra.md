# 1\. Esquema de lógica (diagrama de flujo)

El flujo cubre los dos escenarios de la historia de usuario (HU-01): el camino feliz (fecha futura válida) y el error/borde (fecha pasada o campo vacío).

![Diagrama de flujo](img/LogicaFormulario.png)

## 1.1 Explicación detallada de la lógica

### 1.1.1. Entrada de datos

El formulario utiliza selectores nativos de Android como:

* `DatePicker` (o `MaterialDatePicker`) para la fecha, evitando errores de tecleo.  
* `TimePicker` para la hora.  
* Campos de apoyo para especialidad y centro, según RF-03.

Al pulsar “Guardar” se combinan fecha y hora en un único instante (`LocalDateTime` en Kotlin, convertido a `Instant`/epoch millis).

### 1.1.2. Validación (RN-02)

Antes de llamar a la API se realizan dos comprobaciones en el ViewModel/Repositorio:

1. **Campo vacío**: si no se ha seleccionado fecha u hora, se muestra el mensaje “*Por favor, introduzca una fecha válida y futura*” y no se invoca a la base de datos.  
2. **Fecha pasada**: se compara el instante seleccionado con el actual (`Instant.now()` o `System.currentTimeMillis()`). Si es menor o igual, se aplica el mismo mensaje de error.

En ambos casos se conservan los datos previos del formulario y no se guarda el registro incorrecto (HU-01, escenario 2). La validación reside en el ViewModel/Repositorio para que sea reutilizable y testeable.

### 1.1.3. Persistencia (RF-03)

Solo si la validación es correcta, se lanza la petición asíncrona contra la API REST. El éxito se define como **HTTP 201 Created** sobre la tabla `cita` del ERD. Si la respuesta no es 201 o falla la red, se muestra un aviso de error, no se programa ningún aviso y el flujo vuelve al formulario (rollback lógico).

### 1.1.4. Programación del recordatorio

Únicamente tras un 201 se programa la notificación:

* **Canal obligatorio**: se crea un `NotificationChannel` al iniciar la app (Android 8.0 / API 26+) \[7\].  
* **Permisos**: en Android 12+ se comprueba `SCHEDULE\_EXACT\_ALARM` antes de programar \[2\], pero en Android 13+ se solicita `POST\_NOTIFICATIONS` \[8\].  
* **Mecanismo**: para el requisito de puntualidad de RF-03 se usa `AlarmManager` con alarma exacta (`setExactAndAllowWhileIdle` \+ `PendingIntent` \+ `BroadcastReceiver`) \[1\]. `WorkManager` se descarta como opción principal porque puede retrasarse y no garantiza el momento exacto \[3\].  
* **Contenido accesible**: la notificación indica fecha y hora de la cita, no solo un icono, para cumplir el criterio de accesibilidad de la app. Por lo cual se comprobará con `canScheduleExactAlarms()` en Android 12+ \[2\].

### 1.1.5. Resultado

* **Éxito**: confirmación al usuario, limpieza del formulario y aviso programado.  
* **Fallo**: mensaje de error, datos previos intactos y sin notificación huérfana.

# 2\. Análisis de opciones técnicas

## 2.1. Programación de la notificación: `AlarmManager` vs. `WorkManager`

| Criterio | `AlarmManager` (alarma exacta) | `WorkManager` |
| :---- | :---- | :---- |
| Precisión | Alta: dispara en el instante configurado mediante `setExactAndAllowWhileIdle()` | Baja: es un planificador diferible; el sistema puede retrasar la ejecución para ahorrar batería \[5\] |
| Comportamiento con la app cerrada | Funciona aunque la app no esté en ejecución e incluso si el dispositivo está dormido | Se ejecuta en segundo plano, pero el momento exacto no está garantizado \[5\] |
| Permisos (Android 12+) | Requiere `SCHEDULE\_EXACT\_ALARM`, que desde Android 13/14 se deniega por defecto y debe pedirse al usuario \[2\] | No necesita permiso de alarma exacta |
| Requisito de negocio (RF-03) | El aviso debe dispararse “en la fecha/hora configuradas”; encaja con la precisión de una alarma | Un retraso de minutos u horas podría incumplir el criterio de “notificación puntual” \[5\] |
| Complejidad | Mayor: requiere `BroadcastReceiver`, `PendingIntent` y gestionar el permiso exacto | Menor: se define un `Worker` con `setInitialDelay()` \[4\] |

**Conclusión**, en Tempomedic, donde el recordatorio de una cita médica debe saltar en un momento concreto y el usuario espera puntualidad (RF-03), `AlarmManager` **con alarma exacta es la opción técnicamente correcta**. `WorkManager` sería aceptable si el negocio tolerase retrasos, pero no es el caso. Como mitigación, en el flujo se incluye la comprobación de permiso (`canScheduleExactAlarms()`) antes de programar \[2\].

## 2.2. Persistencia de la cita

* **API REST (HTTP 201 Created)**: RF-03 exige que el registro se persista en `cita` con respuesta 201\. En Android, la vía estándar es **Retrofit \+ OkHttp** contra el backend \[6\].  
* **Caché local con Room**: se puede usar **Room** sobre SQLite cifrado como caché local *offline-first* para consultar citas y mantener recordatorios sin conexión \[9\]. La fuente de verdad sigue siendo la API REST sobre PostgreSQL/Neon; Room no sustituye a la API, sino que mejora la resiliencia. Esta separación es coherente con la arquitectura de *data stores* de referencia \[6\].  
* **Validación previa al envío**: la validación de fecha futura y no vacía ocurre en el ViewModel/Repositorio antes de lanzar la llamada HTTP, evitando peticiones inválidas.

## 2.3. Casos de prueba

| Caso | Entrada | Resultado esperado |
| :---- | :---- | :---- |
| Válido | Fecha/hora futura | HTTP 201 \+ aviso programado |
| Vacío | Sin fecha u hora | Mensaje de error, no se guarda |
| Pasado | Fecha anterior a hoy | Mensaje de error, no se guarda |
| Fallo de red | API no responde | Rollback, aviso, sin notificación |

# 3\. Referencias (IEEE)

\[1\] Android Developers, “Schedule alarms,” Background work. \[En línea\]. Disponible en: https\://developer.android.google.cn/develop/background-work/services/alarms

\[2\] Android Developers, “Schedule exact alarms are denied by default,” Android 14 changes. \[En línea\]. Disponible en: https\://developer.android.google.cn/about/versions/14/changes/schedule-exact-alarms

\[3\] Android Developers, “Schedule tasks with WorkManager,” App architecture – Data layer. \[En línea\]. Disponible en: https\://developer.android.google.cn/develop/background-work/background-tasks/persistent

\[4\] Volcengine, “Android 8.0+ 如何创建/调度未来通知？” volcengine.com, 2026\. \[En línea\]. Disponible en: https\://www\.volcengine.com/article/312023

\[5\] Volcengine, “Android定时任务选AlarmManager还是WorkManager,” volcengine.com, 2026\. \[En línea\]. Disponible en: https\://www\.volcengine.com/article/3026205

\[6\] Medtronic Labs, "Technology Stack," \*SPICE Product Docs\*, s.f. \[En línea\]. Disponible en: https\://spice.docs.medtroniclabs.org/architecture/technology-stack\#data-stores\#1

\[7\] Android Developers, “Create and manage notification channels,” Notifications. \[En línea\]. Disponible en: https\://developer.android.google.cn/develop/ui/views/notifications/channels

\[8\] Android Developers, “Notification runtime permission,” Permissions. \[En línea\]. Disponible en: https\://developer.android.google.cn/develop/ui/views/notifications/notification-permission

\[9\] Android Developers, “Save data in a local database using Room,” Data and file storage. \[En línea\]. Disponible en: https\://developer.android.com/training/data-storage/room
