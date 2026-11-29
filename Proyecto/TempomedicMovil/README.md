# Tempomedic Móvil (Android · Kotlin · Jetpack Compose)

Aplicación Android de Tempomedic construida a partir de los bocetos de `Interfaz/docs/img/BocetosVistas`. Los componentes de la librería de escritorio (Swing) se han rehecho para Android con Jetpack Compose y se usan dentro de las pantallas reales de la app (PI 3.6).

## Cómo abrirla

1. Abre **Android Studio** (Ladybug 2024.2 o posterior) y elige **File → Open** sobre esta carpeta (`Proyecto/TempomedicMovil`).
2. Espera a que termine **Gradle Sync**. Android Studio descarga Gradle 8.11.1, el plugin de Android y las librerías.
3. Elige un emulador o un móvil con Android 8.0 o superior (API 26+) y pulsa **Run ▶**.
4. Las pruebas unitarias se ejecutan con clic derecho sobre `app/src/test` → **Run Tests**.

Al abrirla por primera vez pide crear una cuenta. Después carga los mismos datos de ejemplo que los bocetos (Paracetamol, Omeprazol, Ibuprofeno y dos citas).

## Pantallas (una por boceto)

| Boceto | Pantalla | Componentes que usa |
| --- | --- | --- |
| 01 Crear cuenta | `PantallaCrearCuenta` | `CampoCorreo`, `CampoPassword`, `CampoVerificarPassword` |
| 02 Iniciar sesión | `PantallaIniciarSesion` | `CampoCorreo`, `CampoPassword` |
| 03 Recuperar contraseña | `PantallaRecuperarContrasena` | `CampoCorreo` |
| 04 Bloqueo por PIN | `PantallaBloqueoPin` | `CampoPin` |
| 04.5 Biometría | `PantallaBloqueoBiometria` | `BiometricPrompt` del sistema |
| 05 Hoy | `PantallaHoy` | `TarjetaMedicamento` |
| 06 Medicamentos | `PantallaMedicamentos` | `TarjetaTempomedic` |
| 07 Añadir medicamento | `PantallaNuevoMedicamento` | `CampoHora`, `Desplegable`, `SelectorOpciones` |
| 08 Citas | `PantallaCitas` | `TarjetaTempomedic` |
| 09 Pedir cita | `PantallaPedirCita` | `BuscadorCentro`, `CampoFecha`, `CampoHora` |
| 10 Ajustes | `PantallaAjustes` | `SelectorOpciones`, `CasillaVerificacion`, `CampoPin` |

Hoy, Medicamentos, Citas y Ajustes se recorren con la barra inferior. Los formularios tienen flecha de volver.

## Estructura

```
app/src/main/java/com/tempomedic/movil/
├── MainActivity.kt          Única actividad (FragmentActivity, por la biometría)
├── componentes/             Componentes reutilizables (equivalen a la librería Swing)
│   ├── Validadores.kt       Reglas en Kotlin puro: correo, contraseña, PIN, fecha, hora, centros
│   ├── CamposTexto.kt       CampoCorreo, CampoPassword, CampoVerificarPassword, CampoFecha, CampoHora
│   ├── CampoPin.kt          4 casillas para el PIN
│   ├── BuscadorCentro.kt    Búsqueda con lista filtrada
│   ├── TarjetaMedicamento.kt Tarjeta de toma con semáforo y botones
│   └── Controles.kt         Botones, selector de opciones, desplegable, cabeceras
├── datos/                   Modelos, ViewModel y almacenamiento local
└── ui/                      Tema, navegación, pantallas y biometría
```

## Equivalencia con la librería de escritorio

| Escritorio (Swing) | Android (Compose) | Cambio principal |
| --- | --- | --- |
| `Correo extends JTextField` | `CampoCorreo(valor, onValorChange)` | El valor lo guarda la pantalla (*state hoisting*) en lugar del componente. |
| `getCorreo()` / `PROP_CORREO` | `Validadores.esCorreoValido(valor)` | La pantalla decide con la misma regla. |
| `VerificarPassword.setPasswordOriginal()` | `CampoVerificarPassword(passwordOriginal = …)` | Se pasa como parámetro y se vuelve a comprobar en cada recomposición. |
| `Pin` (4 `JTextField` + `KeyListener`) | `CampoPin` (un campo dibujado como 4 cajas) | Borrar y pegar funcionan sin código adicional. |
| `Fecha`/`Hora` con `DocumentFilter` | `CampoFecha`/`CampoHora` con `VisualTransformation` | Se guardan solo los dígitos; "/" y ":" se dibujan. |
| `Medicamento.onEstadoCambiadoListener` | `TarjetaMedicamento(onCambiarEstado = …)` | Callback de Kotlin. |

## Pruebas

- `ValidadoresTest` y `ModelosTest` (JUnit) cubren todas las reglas de los componentes y el cálculo de tomas y citas.
- El flujo completo del `TempomedicViewModel` se ha comprobado con 25 casos: crear cuenta, iniciar sesión, PIN, biometría, medicamentos, citas, ajustes, persistencia y eliminar cuenta.

## Pendiente

- Los datos se guardan solo en el móvil (`SharedPreferences`). La conexión con la base de datos del proyecto irá en `datos/Almacen.kt`.
- Las notificaciones y alarmas de cada toma todavía no se programan. El tipo de aviso se guarda, pero no suena nada.
- El PIN se pide al abrir la app, no al volver a ella desde segundo plano.
- Los medicamentos que se toman solo algunos días ("Lunes y jueves" en el boceto) aún no están soportados: la frecuencia va de cada 4 horas a diaria.
