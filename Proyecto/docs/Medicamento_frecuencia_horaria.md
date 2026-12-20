# 1\. ¿Qué hace el motor de generación?

El motor convierte una pauta (un registro en `medicamento` con `primera\_toma` y `frecuencia\_horas`) en una **serie de tomas programadas** (`registro\_toma` con `estado \= pendiente`). Es decir, no es el usuario quien crea las tomas una a una, sino que al guardar el medicamento, se genera automáticamente las próximas tomas según el patrón `primera\_toma \+ k \* frecuencia\_horas`.

Puntos clave:

* **Origen**: `POST /medicamento` con `nombre`, `dosis\_mg`, `frecuencia\_horas` y `primera\_toma`.  
* **Generación**: N registros en `registro\_toma`, cada uno con `medicamento\_id`, `fecha\_hora\_programada \= primera\_toma \+ k \* frecuencia\_horas` y `estado\_toma \= pendiente`.  
* **Ventana temporal**: se genera un horizonte (ej. 30 días) y un job diario extiende un día más. Esto controla el tamaño de la tabla y cumple RNF-01 (≤300 ms).  
* **Idempotencia**: si se edita la pauta o se reenvía el alta, el motor no duplica tomas futuras, sino que recalcula y sustituye las `pendiente` afectadas.  
* **Cancelación**: al eliminar el medicamento (RF-06 / RN-04) se cancela o elimina todo `registro\_toma` pendiente asociado.  
* **Primera toma en pasado**: si el usuario registra un tratamiento ya iniciado, las tomas anteriores no se generan como pendientes; se calcula la próxima toma futura a partir del patrón y se generan las que caigan en el horizonte.

# 2\. Diagramas de flujo

![Diagrama de flujo motor de generación](img/Motor_de_generacion.png)

Y un segundo flujo, para el job que extiende la ventana:

![Diagrama de flujo extención job](img/Motor_de_generacion_1.png)

# 3\. Decisiones técnicas

1. **Horizonte de generación**: propuesta de **30 días** con extensión diaria. Por el tamaño de tabla, edición/cancelación sencilla y rendimiento (RNF-01).  
2. **Batch insert**: las tomas del horizonte se insertan en lote (`bulk insert`) para mantenerse dentro de ≤300 ms.  
3. **Idempotencia**: al editar `frecuencia\_horas` o `primera\_toma`, se recalcula solo las `pendiente` futuras, las `tomada`/`omitida` históricas no se tocan.  
4. **Cancelación (RN-04)**: al eliminar el medicamento, borrar/omitir los `registro\_toma` pendientes.  
5. **Zona horaria**: guardar `fecha\_hora\_programada` en UTC (`timestamptz` en PostgreSQL) y convertir en el cliente.  
6. **Primera toma pasada**: no generar tomas pasadas como pendientes; calcular la próxima futura.

# 4\. Referencias

\[1\] PostgreSQL Global Development Group, "Date/Time Types — Timestamp with Time Zone," PostgreSQL Documentation. \[En línea\]. Disponible en: https\://www\.postgresql.org/docs/current/datatype-datetime.html

\[2\] Android Developers, "Schedule alarms," Background work. \[En línea\]. Disponible en: https\://developer.android.com/develop/background-work/services/alarms  
