### 1. Inconsistencias en el manejo de errores y propiedades
* **`Password.kt` vs. el resto (`Hora`, `Fecha`, `Correo`)**:
  * En `Hora.kt`, cuando la validación falla (`validarYFormatear()`), se limpia la propiedad (`this.hora = ""`) y se cambia el fondo a rojo.
  * En `Password.kt`, si se asigna `passwordValidada = ""` directamente, el *setter* sobrescribe el campo visual con `"Contraseña"` (`TEXTO_POR_DEFECTO`). Para evitar borrar lo que el usuario escribió mal al perder el foco, `Password.kt` tuvo que recurrir al método auxiliar `actualizarEstadoInternoSinResetVisual("", passwordAnterior)`, que dispara el evento `PropertyChange` con `""` **sin actualizar realmente la variable interna `field`** (por lo que `passwordValidada` sigue conservando el último valor válido anterior si antes hubo uno).
* **Bug en `firePropertyChange` al fallar validación en `Hora.kt`**:
  * En `Hora.kt`, dentro de `validarYFormatear()` cuando el formato es incorrecto:
    ```kotlin
    this.hora = ""
    firePropertyChange(PROP_HORA, this.hora, "")
    ```
    Al asignar primero `this.hora = ""` (que ya dispara un `PropertyChange` dentro de su *setter*) y luego volver a llamar a `firePropertyChange(PROP_HORA, this.hora, "")`, el valor anterior y el nuevo son ambos `""` (en Swing, cuando `oldValue == newValue`, el evento se ignora y se duplica innecesariamente la lógica del *setter*).

### 2. Fallos o limitaciones detectadas en el código de `main`
* **Archivo `Hora.kt` truncado originalmente**:
  * El archivo original de `Hora.kt` estaba cortado a mitad de la expresión regular (`REGEX_HORA = Regex("^([01]?[0-9]|2[0-3]):[0-5]`), lo que impedía compilar el proyecto hasta reconstruirlo a partir de `Hora.java`.
* **Comportamiento al borrar texto en `VerificarPassword.kt`**:
  * En `checkMatch()`, existe la condición `if (textoActual.isEmpty()) return`. Si el usuario escribe la contraseña correcta (`verificacionCorrecta` pasa a `true` y fondo azul) y después borra todo el contenido **sin salir del campo** (sin perder el foco), `verificacionCorrecta` se queda en `true` hasta que pierda el foco (`focusLost`).
* **Autoformateo de `Hora.kt` al borrar los dos puntos**:
  * En `DocumentFilter.replace()`, si el usuario escribe `14:3` y borra el `:3` quedándose con `14`, la condición `if (currentText.length == 2 && !currentText.contains(":"))` vuelve a insertar `:` automáticamente (`14:`), lo que puede dificultar borrar completamente las dos primeras cifras con la tecla *Backspace* desde el final.
* **Saltos de foco y validación por código en `Pin.kt`**:
  * El salto entre las 4 cajas usa `requestFocus()` en `keyReleased`, pero cuando se introduce un dígito programáticamente o muy rápido, la reconstrucción del PIN (`actualizarPIN()`) depende de que se dispare `keyReleased` en cada caja individualmente. Además, si se asigna `pin = "12a4"` (4 caracteres con una letra), el *setter* de `Pin` solo comprueba `value.length != 4`, por lo que aceptaría letras si se asigna por código en lugar de por teclado.

### 3. Diferencias de estilo y convenciones entre archivos
* **Getters y Setters para JavaBeans (`BeanInfo`)**:
  * En `Hora.kt`, la propiedad `var hora: String?` genera automáticamente `getHora()` y `setHora()`, coincidiendo con `HoraBeanInfo`.
  * En `Password.kt`, la propiedad se llama `passwordValidada` (generando `getPasswordValidada` / `setPasswordValidada`), pero en `PasswordBeanInfo` la propiedad expuesta al diseñador visual se llama `"password"` mapeada manualmente a esos métodos.
  * En `VerificarPassword.kt`, para que `VerificarPasswordBeanInfo` encontrara el *getter* booleano estándar de JavaBeans, fue necesario añadir explícitamente `@get:JvmName("isVerificacionCorrecta")`, ya que Kotlin por defecto lo habría compilado como `getVerificacionCorrecta()`.
* **Estrategia de filtrado de entrada**:
  * Los componentes de texto formateado (`Hora`, `Fecha`, `Correo`) utilizan `AbstractDocument.setDocumentFilter(...)`, mientras que `Pin` utiliza `KeyListener` (`keyTyped` / `keyReleased`) y `VerificarPassword` utiliza `DocumentListener`. Esto obligó a adaptar las pruebas unitarias para simular `Document.insertString` en unos, `KeyEvent` en otro y cambios de texto directo en el resto.

  ## Soluciones para los fallos e inconsistencias en `main`

### 1. Corregir el reinicio visual y el estado interno en `Password.kt`
* **Problema:** Al fallar la validación, `passwordValidada` conservaba el valor anterior válido porque llamar a `passwordValidada = ""` sobrescribía el texto del usuario con `"Contraseña"`.
* **Solución:** Separar la actualización de la propiedad interna del formateo del *placeholder* (o usar un parámetro interno) para que `field` sí quede vacío (`""`) al fallar, sin borrar lo que escribió el usuario mientras el campo está en rojo:

```kotlin
var passwordValidada: String = ""
    private set

fun setPassword(value: String) {
    val anterior = passwordValidada
    passwordValidada = value
    if (value.isEmpty()) {
        text = TEXTO_POR_DEFECTO
        echoChar = 0.toChar()
        textoPorDefecto = true
    } else {
        text = value
        echoChar = '•'
        textoPorDefecto = false
    }
    firePropertyChange(PROP_PASSWORD, anterior, passwordValidada)
}

private fun validarPassword(textoActual: String) {
    val anterior = passwordValidada
    if (textoActual.length >= LONGITUD_MINIMA && ' ' !in textoActual) {
        passwordValidada = textoActual
        background = COLOR_FONDO
    } else {
        passwordValidada = "" // Ahora sí limpia el valor interno sin tocar el texto visual
        background = COLOR_ERROR
    }
    firePropertyChange(PROP_PASSWORD, anterior, passwordValidada)
}