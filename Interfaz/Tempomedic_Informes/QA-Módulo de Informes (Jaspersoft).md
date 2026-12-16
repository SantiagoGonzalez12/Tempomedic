## Módulo de Informes (Jaspersoft)

### Informes implementados
* **`informe_medicacion.jrxml`**: Listado de medicación activa filtrada por `ID_USUARIO` (UUID). Incluye soporte de accesibilidad tipográfica (`Normal`, `Grande` y `Muy grande`), ajuste automático de línea para nombres largos y aviso limpio cuando el usuario tiene 0 medicamentos registrados.
* **`cumplimiento_tomas.jrxml`**: Informe de adherencia entre `FECHA_INICIO` y `FECHA_FIN` para un `ID_USUARIO`, con desglose de estados (`Tomada`, `Pospuesta`, `Omitida`, `Pendiente`), cálculo porcentual de cumplimiento y gráfico de barras sincronizado.
* **`agenda_citas.jrxml`**: Listado cronológico de próximas citas médicas filtradas por rango temporal y `ID_USUARIO`, con recuento total, próximas citas y control de periodos sin citas.

\#\#\# Evidencias de pruebas (QA)  

#### Informe de medicación (`informe_medicacion.jrxml`)
![Prueba medicación 01](CapturasPruebas/Prueba_Informe_Medicacion_01.png)
![Prueba medicación 02](CapturasPruebas/Prueba_Informe_Medicacion_02.png)
![Prueba medicación 03](CapturasPruebas/Prueba_Informe_Medicacion_03.png)
![Prueba medicación sin registros](CapturasPruebas/Prueba_Informe_Medicacion_04.png)

#### Informe de cumplimiento (`cumplimiento_tomas.jrxml`)
![Prueba cumplimiento 01](CapturasPruebas/Prueba_Informe_Cumplimiento_01.png)
![Prueba cumplimiento 02](CapturasPruebas/Prueba_Informe_Cumplimiento_02.png)
![Prueba cumplimiento sin tomas](CapturasPruebas/Prueba_Informe_Cumplimiento_03.png)
![Prueba cumplimiento gráfica](CapturasPruebas/Prueba_Informe_Cumplimiento_Grafica.png)

#### Agenda de citas (`agenda_citas.jrxml`)
![Prueba citas 01](CapturasPruebas/Prueba_Informe_Citas_01.png)
![Prueba citas 02](CapturasPruebas/Prueba_Informe_Citas_02.png)
![Prueba citas 03](CapturasPruebas/Prueba_Informe_Citas_03.png)

