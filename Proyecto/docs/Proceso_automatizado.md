# 1. ¿Qué hace el proceso automatizado (SYS-01)?

El proceso automatizado **SYS-01** (planificador de avisos) detecta las tomas que no han sido confirmadas dentro del margen establecido, las marca como `Omitida` en la tabla `registro_toma` y emite una alerta de dosis omitida. El proceso **no altera el historial previo**: las tomas ya registradas como `tomada`, `omitida` o cerradas no se borran ni se modifican (RN-06).

Puntos clave:

* **Origen**: job periódico (Quartz/cron) o, como alternativa offline, `WorkManager` en Android.
* **Candidatas**: `registro_toma` con `estado_toma = pendiente` y `fecha_hora_programada + margen` ya vencida. O `estado_toma = pospuesta` y `pospuesta_hasta + margen` ya vencida.
* **Actualización**: `estado_toma = omitida` y `pospuesta_hasta = NULL` en el mismo `UPDATE`.
* **Idempotencia y concurrencia**: `UPDATE` condicional `WHERE id = ? AND estado_toma IN ('pendiente','pospuesta')`. Solo si afecta a 1 fila se emite alerta; si el usuario confirma antes, afecta a 0 y no se alerta.
* **Historial intacto**: no se borran filas ni se recalculan tomas anteriores; solo cambia la fila candidata (RN-06).
* **Alerta**: estado con texto explícito `Omitida` con medicamento, dosis y hora programada, cumpliendo accesibilidad (HU-05).
* **Margen**: 60 minutos por defecto; si se quiere configurable, añadir una columna `margen_omision_minutos` en `ajustes_usuario` o `medicamento`.

# 2. Diagramas de flujo

![Diagrama de flujo del job SYS-01](img/Proceso_omitidas.png)

*Figura 1. Flujo principal del job SYS-01: búsqueda de candidatas, actualización condicional a `omitida` y emisión de alerta.*

![Diagrama de estados de registro_toma](img/Estados_toma.png)

*Figura 2. Transiciones de estado de una toma. SYS-01 solo actúa sobre `pendiente` y `pospuesta`; las tomas `tomada` y `omitida` no se modifican (historial intacto, RN-06).*

# 3. Decisiones técnicas

1. **Planificador**: job periódico (Quartz o cron) cada 15 minutos; SYS-01 es un actor de sistema con acceso restringido a endpoints autenticados. Alternativa offline: `WorkManager`, que reconcilia el estado al abrir la app.
2. **Margen de omisión**: 60 minutos constante en la lógica de negocio. Si debe ser configurable, añadir una columna `margen_omision_minutos` en `ajustes_usuario` o `medicamento`.
3. **Idempotencia y concurrencia**: `UPDATE` condicional por fila; si `rowcount = 1` se emite la alerta, si `rowcount = 0` se salta. Así se evita duplicar alertas y que el job sobrescriba una confirmación del usuario.
4. **Rendimiento**: índice en `registro_toma(estado_toma, fecha_hora_programada)` e índice parcial `WHERE estado_toma = 'pospuesta'`; procesar en lotes pequeños y transacción por lote para mantenerse dentro de RNF-01 (≤ 300 ms). El job no bloquea la UI.
5. **Zona horaria**: `timestamptz` en UTC; comparación con `now()`/`Instant.now()`; visualización en `Europe/Madrid`.
6. **Historial previo**: solo se actualiza `estado_toma` y `pospuesta_hasta` de la toma candidata; no se borra ni se modifican tomas `tomada`/`omitida`; no se recalcula el pasado (RN-06).
7. **Error de BD o red**: el job reintenta en el siguiente ciclo y no deja estados parciales.
8. **Canal de alerta**: marca `omitida` y registra el evento; muestra notificación en el canal de avisos con texto explícito y actualiza la UI. Si el job se ejecuta en el cliente con `WorkManager`, la notificación se emite localmente.

# 4. Referencias

[1] PostgreSQL Global Development Group, "Date/Time Types — Timestamp with Time Zone," PostgreSQL Documentation. [En línea]. Disponible en: https://www.postgresql.org/docs/current/datatype-datetime.html

[2] Quartz Scheduler, "Quartz Documentation." [En línea]. Disponible en: https://www.quartz-scheduler.org/documentation/

[3] Android Developers, "Schedule tasks with WorkManager," Background tasks. [En línea]. Disponible en: https://developer.android.com/develop/background-work/background-tasks/persistent

[4] PostgreSQL Global Development Group, "Partial Indexes," PostgreSQL Documentation. [En línea]. Disponible en: https://www.postgresql.org/docs/current/indexes-partial.html

[5] Android Developers, "Create and manage notification channels," Notifications. [En línea]. Disponible en: https://developer.android.com/develop/ui/views/notifications/channels