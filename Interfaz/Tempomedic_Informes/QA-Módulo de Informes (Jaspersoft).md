\#\# Módulo de Informes (Jaspersoft)

\#\#\# Informes implementados  
\* \*\*\`informe\_medicacion.jrxml\`\*\*: Listado de medicación activa filtrada por \`ID\_USUARIO\` (UUID). Incluye soporte de accesibilidad tipográfica (\`Normal\`, \`Grande\` y \`Muy grande\`), ajuste automático de línea para nombres largos y aviso limpio cuando el usuario tiene 0 medicamentos registrados.  
\* \*\*\`cumplimiento\_tomas.jrxml\`\*\*: Informe de adherencia entre \`FECHA\_INICIO\` y \`FECHA\_FIN\` para un \`ID\_USUARIO\`, con desglose de estados (\`Tomada\`, \`Pospuesta\`, \`Omitida\`, \`Pendiente\`), cálculo porcentual de cumplimiento y gráfico de barras sincronizado.  
\* \*\*\`agenda\_citas.jrxml\`\*\*: Listado cronológico de próximas citas médicas filtradas por rango temporal y \`ID\_USUARIO\`, con recuento total, próximas citas y control de periodos sin citas.

\#\#\# Evidencias de pruebas (QA)  
#### Base de datos (Neon)
![Prueba BBDD 01](CapturasPruebas/Prueba_BBDD_01.png)
![Prueba BBDD 02](CapturasPruebas/Prueba_BBDD_02.png)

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

