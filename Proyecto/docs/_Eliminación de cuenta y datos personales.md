

## **4.5 Eliminación de cuenta y datos personales (\#206)**

### **1\. Descripción y objetivo**

Permitir que un usuario con sesión iniciada pueda solicitar y completar la eliminación definitiva de su cuenta desde los ajustes de su perfil. La operación debe borrar todos sus datos personales y médicos de la base de datos tras verificar su identidad con la contraseña actual.

### **2\. Investigación previa (Normativa y seguridad)**

Al gestionar datos de salud en *Tempomedic*, la funcionalidad debe cumplir con los requisitos básicos de protección de datos (**RGPD**):

* Art. 9 RGPD (Categorías especiales de datos): Justifica por qué el borrado de los datos médicos (medicación, tomas, citas) requiere el máximo rigor legal.  
* Art. 17 RGPD (Derecho de supresión): Respalda exactamente el Escenario 1 (eliminación real y definitiva de los datos en la base de datos).  
* Art. 32 RGPD (Seguridad del tratamiento): Respalda tanto la petición de contraseña previa del Escenario 1 como el bloqueo ante contraseña errónea del Escenario 2 (integridad y control de acceso ante acciones destructivas).

### **3\. Requisitos y criterios de aceptación**

* **Escenario 1 (Camino feliz):** El usuario accede a la configuración de su perfil, selecciona *«Eliminar cuenta»*, introduce su contraseña actual correcta y confirma. El sistema elimina todos sus datos personales y médicos de la base de datos, cierra la sesión y redirige a VentanaInicioSesion.  
* **Escenario 2 (Error / Borde):** El usuario intenta eliminar su cuenta introduciendo una contraseña incorrecta. El sistema cancela el borrado, muestra un mensaje de error de autenticación y mantiene la cuenta y todos sus datos intactos.

### **4\. Solución técnica propuesta** 

1. **Capa de interfaz (**VentanaAjustes**):**  
   * Incorporar el botón **«Eliminar cuenta»** diferenciado visualmente para evitar pulsaciones accidentales.  
   * Abrir un JDialog modal de confirmación que advierta de que la acción es irreversible, incluya un JPasswordField para la contraseña actual y los botones *Cancelar* y *Confirmar*.  
2. **Capa de lógica y datos:**  
   * Verificar que la contraseña introducida coincida con la almacenada en la base de datos   
   * Si coincide, ejecutar el DELETE del usuario:  
     * Con ON DELETE CASCADE en las tablas relacionadas (medicamentos, tomas, citas) para eliminar sus registros asociados.  
         
   * Vaciar la sesión del usuario en memoria, cerrar la ventana actual y mostrar VentanaInicioSesion.  
   * Si no coincide o el campo está vacío, mostrar un mensaje de error sin realizar cambios en la base de datos.  
     

### **5\. Pruebas previstas** 

* \[ \] Borrar una cuenta con la contraseña correcta y verificar en la BD que se eliminan el usuario y sus registros.  
* \[ \] Comprobar que no es posible volver a iniciar sesión con las credenciales eliminadas.  
* \[ \] Introducir una contraseña incorrecta y verificar que aparece el mensaje de error y los datos siguen intactos.  
* \[ \] Pulsar Cancelar en el diálogo de confirmación y comprobar que la sesión y la cuenta no se alteran

### **6\.  Documentación del proceso de eliminación de cuenta
1. **Inicio desde el perfil:** El usuario, con sesión iniciada, entra en la configuración de su perfil y pulsa el botón **«Eliminar cuenta»**.
2. **Confirmación y reautenticación:** Se muestra un diálogo de advertencia indicando que el borrado es irreversible, junto con un campo para introducir la **contraseña actual** y los botones *Cancelar* y *Confirmar*.
   * Si pulsa **Cancelar**, se cierra y la cuenta sigue intacta.
3. **Validación de la contraseña:** El sistema comprueba que la contraseña no esté vacía y que coincida con la guardada en la base de datos.
   * Si es **incorrecta**, se muestra un mensaje de error de autenticación y se mantiene la cuenta y sus datos sin cambios.
4. **Borrado físico en base de datos:** Si es **correcta**, se ejecuta el `DELETE` del usuario para eliminar definitivamente tanto su cuenta como todos sus datos médicos.
5. **Cierre de sesión y redirección:** Tras confirmar el borrado, se limpia la sesión del usuario, se cierra la ventana actual y se redirige a la pantalla de inicio de sesión.

### 6.1 Diagrama de flujo

![Diagrama de flujo de eliminación de cuenta](img/flujoEliminacionCuenta.jpeg)

### **7\. Enlaces normativas y artículos** 

\[1\] GDPR-Text, «Artículo 9 RGPD – Tratamiento de categorías especiales de datos personales». \[En línea\]. Disponible en: https\://gdpr-text.com/es/read/article-9/. \[Accedido: 19-dic-2026\].

\[2\] GDPR-Text, «Artículo 17 RGPD – Derecho de supresión ("el derecho al olvido")». \[En línea\]. Disponible en: https\://gdpr-text.com/es/read/article-17/. \[Accedido: 19-dic-2026\].

\[3\] Agencia Española de Protección de Datos (AEPD), «Seguridad de los tratamientos». \[En línea\]. Disponible en: https\://www\.aepd.es/derechos-y-deberes/cumple-tus-deberes/medidas-de-cumplimiento/seguridad-de-los-tratamientos. \[Accedido: 19-dic-2026\].

\[4\] Agencia Española de Protección de Datos (AEPD), «Tus derechos en relación con tus datos de salud». \[En línea\]. Disponible en: https\://www\.aepd.es/areas-de-actuacion/salud/tus-derechos-en-relacion-con-tus-datos-de-salud. \[Accedido: 19-dic-2026\].

\[5\] Agencia Española de Protección de Datos (AEPD), «Guía de protección de datos por defecto». \[En línea\]. Disponible en: https\://www\.aepd.es/guias/guia-proteccion-datos-por-defecto.pdf. \[Accedido: 19-dic-2026\].

