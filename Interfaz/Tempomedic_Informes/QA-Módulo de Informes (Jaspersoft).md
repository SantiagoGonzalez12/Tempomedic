\#\# Módulo de Informes (Jaspersoft)

\#\#\# Informes implementados  
\* \*\*\`informe\_medicacion.jrxml\`\*\*: Listado de medicación activa filtrada por \`ID\_USUARIO\` (UUID). Incluye soporte de accesibilidad tipográfica (\`Normal\`, \`Grande\` y \`Muy grande\`), ajuste automático de línea para nombres largos y aviso limpio cuando el usuario tiene 0 medicamentos registrados.  
\* \*\*\`cumplimiento\_tomas.jrxml\`\*\*: Informe de adherencia entre \`FECHA\_INICIO\` y \`FECHA\_FIN\` para un \`ID\_USUARIO\`, con desglose de estados (\`Tomada\`, \`Pospuesta\`, \`Omitida\`, \`Pendiente\`), cálculo porcentual de cumplimiento y gráfico de barras sincronizado.  
\* \*\*\`agenda\_citas.jrxml\`\*\*: Listado cronológico de próximas citas médicas filtradas por rango temporal y \`ID\_USUARIO\`, con recuento total, próximas citas y control de periodos sin citas.

\#\#\# Evidencias de pruebas (QA)  
\!\[Informe de medicación con datos\](docs/img\_informes/Prueba\_Informe\_Medicacion\_03.png)  
\!\[Informe de medicación vacío\](docs/img\_informes/Prueba\_Informe\_Medicacion\_04.png)  
\!\[Informe de cumplimiento con gráfico\](docs/img\_informes/Prueba\_Informe\_Cumplimiento\_Grafica\_2.png)  
\!\[Informe de cumplimiento sin tomas\](docs/img\_informes/Prueba\_Informe\_Cumplimiento\_03.png)  
\!\[Agenda de citas\](docs/img\_informes/Prueba\_Informe\_Citas\_02.png)

