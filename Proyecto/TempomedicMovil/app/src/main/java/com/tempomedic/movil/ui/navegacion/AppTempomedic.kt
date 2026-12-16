package com.tempomedic.movil.ui.navegacion

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tempomedic.movil.datos.TempomedicViewModel
import com.tempomedic.movil.ui.Biometria
import com.tempomedic.movil.ui.pantallas.PantallaAjustes
import com.tempomedic.movil.ui.pantallas.PantallaBloqueoBiometria
import com.tempomedic.movil.ui.pantallas.PantallaBloqueoPin
import com.tempomedic.movil.ui.pantallas.PantallaCitas
import com.tempomedic.movil.ui.pantallas.PantallaCrearCuenta
import com.tempomedic.movil.ui.pantallas.PantallaHoy
import com.tempomedic.movil.ui.pantallas.PantallaIniciarSesion
import com.tempomedic.movil.ui.pantallas.PantallaMedicamentos
import com.tempomedic.movil.ui.pantallas.PantallaNuevoMedicamento
import com.tempomedic.movil.ui.pantallas.PantallaPedirCita
import com.tempomedic.movil.ui.pantallas.PantallaRecuperarContrasena
import com.tempomedic.movil.ui.tema.ColoresTempomedic
import kotlinx.coroutines.launch
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp

/** Rutas de navegación (una por boceto). */
object Rutas {
    const val CREAR_CUENTA = "crear_cuenta"
    const val INICIAR_SESION = "iniciar_sesion"
    const val RECUPERAR = "recuperar"
    const val BLOQUEO_PIN = "bloqueo_pin"
    const val BLOQUEO_BIOMETRIA = "bloqueo_biometria"
    const val HOY = "hoy"
    const val MEDICAMENTOS = "medicamentos"
    const val CITAS = "citas"
    const val AJUSTES = "ajustes"
    const val MEDICAMENTO = "medicamento?id={id}"
    const val CITA = "cita?id={id}"

    fun medicamento(id: Long? = null) = if (id == null) "medicamento" else "medicamento?id=$id"
    fun cita(id: Long? = null) = if (id == null) "cita" else "cita?id=$id"
}

private data class Pestana(val ruta: String, val texto: String, val icono: ImageVector)

private val PESTANAS = listOf(
    Pestana(Rutas.HOY, "Hoy", Icons.Filled.Home),
    Pestana(Rutas.MEDICAMENTOS, "Medicamentos", Icons.Outlined.FavoriteBorder),
    Pestana(Rutas.CITAS, "Citas", Icons.Filled.DateRange),
    Pestana(Rutas.AJUSTES, "Ajustes", Icons.Filled.Settings)
)

/** Vacía la pila y abre [ruta] (por ejemplo, al entrar o al cerrar sesión). */
private fun NavHostController.irSinVolver(ruta: String) {
    navigate(ruta) {
        popUpTo(graph.id) { inclusive = true }
        launchSingleTop = true
    }
}

@Composable
fun AppTempomedic(vm: TempomedicViewModel) {
    val nav = rememberNavController()
    val contexto = LocalContext.current
    val avisos = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val avisar: (String) -> Unit = { texto -> scope.launch { avisos.showSnackbar(texto) } }

    // Pantalla inicial según el estado guardado
    val inicio = remember {
        when {
            !vm.cuentaCreada -> Rutas.CREAR_CUENTA
            !vm.sesionIniciada -> Rutas.INICIAR_SESION
            vm.bloqueada && vm.biometria && Biometria.disponible(contexto) -> Rutas.BLOQUEO_BIOMETRIA
            vm.bloqueada -> Rutas.BLOQUEO_PIN
            else -> Rutas.HOY
        }
    }

    val entrada by nav.currentBackStackEntryAsState()
    val rutaActual = entrada?.destination?.route
    val conBarra = PESTANAS.any { it.ruta == rutaActual }

    Scaffold(
        snackbarHost = { SnackbarHost(avisos) },
        bottomBar = {
            if (conBarra) BarraInferior(rutaActual) { ruta ->
                nav.navigate(ruta) {
                    popUpTo(Rutas.HOY) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
            }
        }
    ) { relleno ->
        NavHost(
            navController = nav,
            startDestination = inicio,
            modifier = Modifier.padding(relleno)
        ) {
            // ----------------------------------------------------- acceso
            composable(Rutas.CREAR_CUENTA) {
                PantallaCrearCuenta(
                    onCrear = { correo, pass ->
                        vm.crearCuenta(correo, pass)
                        avisar("Cuenta creada. Puedes activar un PIN en Ajustes.")
                        nav.irSinVolver(Rutas.HOY)
                    },
                    onIrAIniciarSesion = { nav.irSinVolver(Rutas.INICIAR_SESION) }
                )
            }
            composable(Rutas.INICIAR_SESION) {
                PantallaIniciarSesion(
                    onIniciar = { correo, pass ->
                        val error = vm.iniciarSesion(correo, pass)
                        if (error == null) nav.irSinVolver(Rutas.HOY)
                        error
                    },
                    onOlvidada = { nav.navigate(Rutas.RECUPERAR) },
                    onCrearCuenta = { nav.irSinVolver(Rutas.CREAR_CUENTA) }
                )
            }
            composable(Rutas.RECUPERAR) {
                PantallaRecuperarContrasena(onVolver = { nav.popBackStack() })
            }
            composable(Rutas.BLOQUEO_PIN) {
                PantallaBloqueoPin(
                    onComprobar = { pin ->
                        val ok = vm.desbloquearConPin(pin)
                        if (ok) nav.irSinVolver(Rutas.HOY)
                        ok
                    },
                    onOlvidado = {
                        vm.cerrarSesion()
                        nav.irSinVolver(Rutas.INICIAR_SESION)
                    },
                    biometriaDisponible = vm.biometria && Biometria.disponible(contexto),
                    onUsarBiometria = { nav.irSinVolver(Rutas.BLOQUEO_BIOMETRIA) }
                )
            }
            composable(Rutas.BLOQUEO_BIOMETRIA) {
                PantallaBloqueoBiometria(
                    onDesbloquear = {
                        Biometria.autenticar(
                            contexto,
                            onExito = {
                                vm.desbloquearConBiometria()
                                nav.irSinVolver(Rutas.HOY)
                            },
                            onUsarPin = { nav.irSinVolver(Rutas.BLOQUEO_PIN) }
                        )
                    },
                    onUsarPin = { nav.irSinVolver(Rutas.BLOQUEO_PIN) }
                )
            }

            // ------------------------------------------------- pestañas
            composable(Rutas.HOY) {
                PantallaHoy(
                    tomas = vm.tomasDeHoy(),
                    citas = vm.citasProximas(),
                    onCambiarEstado = { toma, estado -> vm.cambiarEstadoToma(toma, estado) }
                )
            }
            composable(Rutas.MEDICAMENTOS) {
                PantallaMedicamentos(
                    medicamentos = vm.medicamentos,
                    onAnadir = { nav.navigate(Rutas.medicamento()) },
                    onEditar = { nav.navigate(Rutas.medicamento(it)) },
                    onEliminar = { m ->
                        vm.eliminarMedicamento(m.id)
                        avisar("${m.nombre} eliminado")
                    }
                )
            }
            composable(Rutas.CITAS) {
                PantallaCitas(
                    citas = vm.citasProximas(),
                    onPedir = { nav.navigate(Rutas.cita()) },
                    onEditar = { nav.navigate(Rutas.cita(it)) },
                    onCancelar = { c ->
                        vm.cancelarCita(c.id)
                        avisar("Cita de ${c.especialidad} cancelada")
                    }
                )
            }
            composable(Rutas.AJUSTES) {
                PantallaAjustes(
                    vm = vm,
                    onCerrarSesion = {
                        vm.cerrarSesion()
                        nav.irSinVolver(Rutas.INICIAR_SESION)
                    },
                    onEliminarCuenta = {
                        vm.eliminarCuenta()
                        nav.irSinVolver(Rutas.CREAR_CUENTA)
                    },
                    avisar = avisar
                )
            }

            // ------------------------------------------------ formularios
            composable(
                Rutas.MEDICAMENTO,
                arguments = listOf(navArgument("id") { type = NavType.LongType; defaultValue = -1L })
            ) { e ->
                val id = e.arguments?.getLong("id") ?: -1L
                PantallaNuevoMedicamento(
                    existente = if (id >= 0) vm.medicamento(id) else null,
                    avisoPorDefecto = vm.avisoPorDefecto,
                    onGuardar = { nombre, dosis, frecuencia, hora, aviso ->
                        vm.guardarMedicamento(if (id >= 0) id else null, nombre, dosis, frecuencia, hora, aviso)
                        avisar("$nombre guardado")
                        nav.popBackStack()
                    },
                    onVolver = { nav.popBackStack() }
                )
            }
            composable(
                Rutas.CITA,
                arguments = listOf(navArgument("id") { type = NavType.LongType; defaultValue = -1L })
            ) { e ->
                val id = e.arguments?.getLong("id") ?: -1L
                PantallaPedirCita(
                    existente = if (id >= 0) vm.cita(id) else null,
                    onConfirmar = { especialidad, centro, fecha, hora ->
                        vm.guardarCita(if (id >= 0) id else null, especialidad, centro, fecha, hora)
                        avisar("Cita de $especialidad guardada")
                        nav.popBackStack()
                    },
                    onVolver = { nav.popBackStack() }
                )
            }
        }
    }
}

@Composable
private fun BarraInferior(rutaActual: String?, onIr: (String) -> Unit) {
    NavigationBar(containerColor = ColoresTempomedic.Azul) {
        PESTANAS.forEach { p ->
            NavigationBarItem(
                selected = p.ruta == rutaActual,
                onClick = { if (p.ruta != rutaActual) onIr(p.ruta) },
                icon = { Icon(p.icono, contentDescription = p.texto) },
                label = {
                    Text(
                        text = p.texto,
                        fontSize = 11.sp,
                        maxLines = 2,
                        softWrap = true,
                        overflow = TextOverflow.Ellipsis,
                        textAlign = TextAlign.Center
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.Black,
                    selectedTextColor = Color.Black,
                    indicatorColor = ColoresTempomedic.AzulClaro,
                    unselectedIconColor = Color.White,
                    unselectedTextColor = Color.White
                )
            )
        }
    }
}
