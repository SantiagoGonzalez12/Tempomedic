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


### 1. Inconsistencias en el manejo de errores y propiedades

* **`Password.kt` vs. el resto (`Hora`, `Fecha`, `Correo`):**
  * **Problema:** En `Hora.kt`, cuando la validación falla (`validarYFormatear()`), se limpia la propiedad (`this.hora = ""`) y se cambia el fondo a rojo. En `Password.kt`, si se asigna `passwordValidada = ""` directamente, el *setter* sobrescribe el campo visual con `"Contraseña"` (`TEXTO_POR_DEFECTO`). Para evitar borrar lo que el usuario escribió mal al perder el foco, `Password.kt` recurrió a `actualizarEstadoInternoSinResetVisual("", passwordAnterior)`, disparando `PropertyChange` con `""` **sin actualizar realmente la variable interna `field`** (conservando el último valor válido anterior).
  * **Solución:** Separar la actualización de la propiedad interna del formateo del *placeholder* para que `passwordValidada` sí quede vacía (`""`) al fallar sin borrar el texto introducido por el usuario mientras el campo está en rojo:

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
        passwordValidada = ""
        background = COLOR_ERROR
    }
    firePropertyChange(PROP_PASSWORD, anterior, passwordValidada)
}
```

* **Duplicación de `firePropertyChange` al fallar validación en `Hora.kt`:**
  * **Problema:** En `validarYFormatear()`, al asignar `this.hora = ""` ya se dispara `PropertyChange` dentro de su *setter*, y la siguiente línea volvía a llamar a `firePropertyChange(PROP_HORA, this.hora, "")` con `oldValue == newValue == ""`.
  * **Solución:** Dejar que el *setter* de `hora` gestione únicamente la notificación de cambio de propiedad:

```kotlin
private fun validarYFormatear() {
    val textoActual = text.trim()

    if (REGEX_HORA.matches(textoActual)) {
        this.hora = textoActual
        background = COLOR_FONDO
    } else {
        background = COLOR_ERROR
        this.hora = ""
    }

    revalidate()
    repaint()
}
```

### 2. Fallos o limitaciones detectadas en el código de `main`

* **Archivo `Hora.kt` truncado originalmente:**
  * **Problema:** El archivo original de `Hora.kt` estaba cortado a mitad de la expresión regular (`REGEX_HORA = Regex("^([01]?[0-9]|2[0-3]):[0-5]`), impidiendo compilar el proyecto.
  * **Solución:** Reconstruir la expresión regular completa (`Regex("^([01]?[0-9]|2[0-3]):[0-5][0-9]$")`) y el resto de métodos (`validarYFormatear()`, `hora`) a partir de la especificación de `Hora.java`.

* **Autoformateo de `Hora.kt` al borrar los dos puntos:**
  * **Problema:** En `DocumentFilter.replace()`, si el usuario escribe `14:3` y borra `:3` quedándose con `14`, la condición `if (currentText.length == 2 && !currentText.contains(":"))` vuelve a insertar `:` automáticamente (`14:`), dificultando el borrado hacia atrás.
  * **Solución:** Insertar los dos puntos únicamente cuando se están añadiendo caracteres (`text.isNotEmpty()` y `length == 0`):

```kotlin
currentText = fb.document.getText(0, fb.document.length)
if (text.isNotEmpty() && length == 0 && currentText.length == 2 && !currentText.contains(":")) {
    super.insertString(fb, 2, ":", SimpleAttributeSet())
}
```

* **Comportamiento al borrar texto en `VerificarPassword.kt`:**
  * **Problema:** En `checkMatch()`, la guarda `if (textoActual.isEmpty()) return` provoca que, si las contraseñas coincidían (`verificacionCorrecta = true`) y el usuario borra todo el contenido sin perder el foco, la propiedad permanezca en `true`.
  * **Solución:** Resetear inmediatamente el estado a `false` y restaurar el fondo neutro de foco (`COLOR_FOCO`) cuando el campo quede vacío:

```kotlin
private fun checkMatch() {
    if (textoPorDefecto) return

    val textoActual = String(password)
    if (textoActual.isEmpty()) {
        updateVerificacion(false)
        background = COLOR_FOCO
        return
    }

    if (textoActual == passwordOriginal && passwordOriginal.isNotEmpty()) {
        updateVerificacion(true)
        background = COLOR_FONDO
    } else {
        updateVerificacion(false)
        background = COLOR_ERROR
    }
}
```

* **Validación por código y filtrado en `Pin.kt`:**
  * **Problema:** El *setter* de `pin` solo comprobaba `value.length != 4`, aceptando letras si se asignaba por código (por ejemplo, `pin = "12a4"`), y depender solo de `KeyListener` no bloquea el pegado de texto con ratón (`Ctrl+V`).
  * **Solución:** Validar con `Regex("^\\d{4}$")` en el *setter* y combinar un `DocumentFilter` de 1 dígito por caja con el `KeyListener` de navegación:

```kotlin
var pin: String = ""
    set(value) {
        val pinAnterior = field

        if (!value.matches(Regex("^\\d{4}$"))) {
            cajas.forEach { it.text = "" }
            field = ""
        } else {
            field = value
            cajas.forEachIndexed { i, caja ->
                caja.text = value[i].toString()
            }
        }

        firePropertyChange(PROP_PIN, pinAnterior, field)
    }
```

---

### 3. Diferencias de estilo y convenciones JavaBeans entre archivos

* **Nomenclatura de propiedades en `BeanInfo`:**
  * **Problema:** En `Password.kt` la propiedad se llama `passwordValidada`, mientras que en `PasswordBeanInfo` se expone como `"password"`. En `VerificarPassword.kt` fue necesario anotar `@get:JvmName("isVerificacionCorrecta")` para cumplir con la convención *getter* booleana de JavaBeans.
  * **Solución:** Unificar los nombres de propiedad entre las clases de componente y sus `BeanInfo`, y mantener `@get:JvmName("is...")` en todas las propiedades booleanas expuestas.
* **Estrategia de filtrado de entrada:**
  * **Problema:** `Hora`, `Fecha` y `Correo` usan `AbstractDocument.DocumentFilter`, `Pin` usa `KeyListener` y `VerificarPassword` usa `DocumentListener`.
  * **Solución:** Estandarizar `DocumentFilter` en todos los componentes que restringen caracteres de entrada para cubrir tanto teclado como portapapeles.

## Arquitectura y Stack Tecnológico

| Tecnología / Herramienta | Versión / Detalle | Función en el proyecto |
| :--- | :--- | :--- |
| **Lenguaje** | Kotlin (JVM Target 11) | Implementación de componentes, descriptores `BeanInfo` y tests unitarios. |
| **Framework UI** | Java Swing / AWT | Herencia de `JTextField`, `JPasswordField` y `JPanel` con soporte `Serializable`. |
| **Estándar JavaBeans** | `java.beans.SimpleBeanInfo` | Introspección, descripción de propiedades y notificación con `PropertyChangeSupport`. |
| **Sistema de Build** | Gradle (Kotlin DSL) | Gestión de dependencias, empaquetado JAR y automatización de tareas. |
| **Documentación** | JetBrains Dokka (`dokkaJavadoc`) | Generación automática de documentación HTML en formato JavaDoc estándar. |
| **Testing** | JUnit 4 (`4.13.2`) | Verificación unitaria de estados iniciales, filtros de entrada, validaciones y eventos. |

### Estructura del Proyecto

```text
LibreriaComponentesMovilTempomedic/
├── build.gradle.kts                          # Configuración de compilación, JAR, Dokka y JUnit
├── settings.gradle.kts                       # Nombre del proyecto y repositorios
├── src/
│   ├── main/kotlin/com/tempomedic/componentes/
│   │   ├── BuscadorCentro.kt                 # Componente compuesto de búsqueda de centros
│   │   ├── BuscadorCentroBeanInfo.kt         # Descriptor JavaBean de BuscadorCentro
│   │   ├── Correo.kt                         # Campo de texto con validación de email
│   │   ├── CorreoBeanInfo.kt                 # Descriptor JavaBean de Correo
│   │   ├── Fecha.kt                          # Campo de texto con autoformateo dd/mm/aaaa
│   │   ├── FechaBeanInfo.kt                  # Descriptor JavaBean de Fecha
│   │   ├── Hora.kt                           # Campo de texto con autoformateo HH:mm
│   │   ├── HoraBeanInfo.kt                   # Descriptor JavaBean de Hora
│   │   ├── Medicamento.kt                    # Tarjeta visual de medicación con semáforo de estado
│   │   ├── MedicamentoBeanInfo.kt            # Descriptor JavaBean de Medicamento
│   │   ├── Password.kt                       # Campo de contraseña con botón mostrar/ocultar
│   │   ├── PasswordBeanInfo.kt               # Descriptor JavaBean de Password
│   │   ├── Pin.kt                            # Panel de 4 dígitos numéricos con salto de foco
│   │   ├── PinBeanInfo.kt                    # Descriptor JavaBean de Pin
│   │   ├── VerificarPassword.kt              # Validación cruzada de coincidencia de contraseñas
│   │   └── VerificarPasswordBeanInfo.kt      # Descriptor JavaBean de VerificarPassword
│   └── test/kotlin/com/tempomedic/componentes/
│       └── *Test.kt                          # Suite de pruebas unitarias JUnit 4
└── build/
    ├── libs/
    │   ├── TempoMedicComponentes-1.0.0.jar          # Artefacto principal para NetBeans Matisse
    │   └── TempoMedicComponentes-1.0.0-javadoc.jar  # Documentación JavaDoc empaquetada
    ├── dokka/javadoc/index.html                     # Documentación técnica navegable en web
    └── reports/tests/test/index.html                # Informe HTML de ejecución de tests