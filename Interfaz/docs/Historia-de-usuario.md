- **ID y Título:** HU-4.1 — Ver mi listado de medicación en un informe dentro de la app  
  - **Descripción:** Como persona con tratamiento activo, quiero pulsar un botón y ver en pantalla un informe con mis medicamentos (nombre, dosis y frecuencia) para revisarlos de un vistazo antes de una cita. (CE a, b, f, h)  
  - **Criterios de Aceptación:**  
    - **Escenario 1 (camino feliz):** Dado que tengo medicamentos activos, cuando pulso “Generar informe”, entonces se abre el visor incrustado con cabecera, detalle y pie, y los datos coinciden con los guardados.  
    - **Escenario 2 (borde):** Dado que no tengo medicamentos, cuando pulso “Generar informe”, entonces veo un mensaje claro de que no hay datos y no una hoja en blanco, y la app no lanza excepción.

- **ID y Título:** HU-4.2 — Exportar el informe a PDF  
  - **Descripción:** Como persona que acude a una consulta, quiero exportar el informe a PDF para enseñárselo al médico sin depender de la app. (CE f, h)  
  - **Criterios de Aceptación:**  
    - **Escenario 1:** Dado que tengo el informe abierto, cuando pulso “Exportar a PDF” y elijo destino, entonces se genera un PDF con tildes y eñes correctas.  
    - **Escenario 2:** Dado que no puedo escribir en el destino elegido, cuando intento exportar, entonces veo un aviso comprensible y la app sigue funcionando.

- **ID y Título:** HU-4.3 — Consultar mi cumplimiento por fechas con totales  
  - **Descripción:** Como paciente con medicación crónica, quiero filtrar mi historial de tomas por rango de fechas (y por medicamento) y ver el total de tomadas, pospuestas y omitidas con el porcentaje de cumplimiento para detectar olvidos y comentarlos con mi médico. (CE c, d)  
  - **Criterios de Aceptación:**  
    - **Escenario 1:** Dado que tengo tomas registradas, cuando elijo un rango y genero el informe, entonces solo aparecen las tomas de ese rango y los recuentos coinciden con los registros.  
    - **Escenario 2:** Dado que dejo el filtro vacío o el rango no contiene tomas, cuando genero el informe, entonces se aplica un comportamiento definido (todo el histórico o mensaje de sin datos) sin error.  
  - **Accesibilidad:** cada estado aparece con texto (Pendiente, Tomada, Pospuesta, Omitida), no solo con color.

- **ID y Título:** HU-4.4 — Ver mi cumplimiento en un gráfico  
  - **Descripción:** Como paciente con medicación crónica, quiero ver un gráfico de mis tomas por estado para entender de un vistazo cómo voy. (CE e)  
  - **Criterios de Aceptación:**  
    - **Escenario 1:** Dado que hay tomas en el rango elegido, cuando genero el informe, entonces el gráfico refleja los mismos recuentos que la tabla y lleva leyenda con texto y valores.  
    - **Escenario 2:** Dado que no hay tomas, cuando genero el informe, entonces no se muestra un gráfico vacío roto, sino el mensaje de sin datos.

- **ID y Título:** HU-4.5 — Consultar mis próximas citas en un informe  
  - **Descripción:** Como persona que gestiona medicación y citas a la vez, quiero un informe de mis citas del periodo que elija, con el total de citas para organizarme. (CE b, c, d)  
  - **Criterios de Aceptación:**  
    - **Escenario 1:** Dado que tengo citas futuras, cuando filtro por fechas, entonces aparecen ordenadas por fecha con su total.  
    - **Escenario 2:** Dado que no hay citas en el periodo, cuando genero el informe, entonces veo un mensaje informativo.

- **ID y Título:** HU-4.6 — Informe con la letra que yo uso en la app  
  - **Descripción:** Como persona mayor con problemas de vista, quiero que el informe respete el tamaño de letra que elegí en la app (Normal, Grande o Muy grande) para poder leerlo sin esfuerzo. (CE f, g)  
  - **Criterios de Aceptación:**  
    - **Escenario 1:** Dado que he elegido “Grande”, cuando genero cualquier informe, entonces el texto sale ampliado, sin cortes ni solapamientos.  
    - **Escenario 2:** Dado que el tamaño elegido haría desbordar una columna, cuando genero el informe, entonces el texto no se corta y la tabla sigue siendo legible.