package com.tempomedic.movil

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tempomedic.movil.datos.TemaApp
import com.tempomedic.movil.datos.TempomedicViewModel
import com.tempomedic.movil.ui.navegacion.AppTempomedic
import com.tempomedic.movil.ui.tema.TempomedicTema

/**
 * Única actividad de la app. Hereda de FragmentActivity porque el diálogo
 * de biometría del sistema (BiometricPrompt) lo necesita.
 */
class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val vm: TempomedicViewModel = viewModel()
            TempomedicTema(
                oscuro = vm.tema == TemaApp.OSCURO,
                escalaTexto = vm.tamanoTexto.escala
            ) {
                AppTempomedic(vm)
            }
        }
    }
}
