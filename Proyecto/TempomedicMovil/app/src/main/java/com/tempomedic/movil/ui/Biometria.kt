package com.tempomedic.movil.ui

import android.content.Context
import android.content.ContextWrapper
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricManager.Authenticators.BIOMETRIC_WEAK
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity

/** Desbloqueo con huella o cara (boceto 04.5) usando androidx.biometric. */
object Biometria {

    /** true si el móvil tiene biometría configurada y disponible. */
    fun disponible(context: Context): Boolean =
        BiometricManager.from(context).canAuthenticate(BIOMETRIC_WEAK) == BiometricManager.BIOMETRIC_SUCCESS

    /**
     * Muestra el diálogo del sistema. [onExito] si se reconoce al usuario,
     * [onUsarPin] si pulsa "Usar PIN" o la biometría no está disponible.
     */
    fun autenticar(context: Context, onExito: () -> Unit, onUsarPin: () -> Unit) {
        val actividad = context.buscarActividad()
        if (actividad == null || !disponible(context)) {
            onUsarPin()
            return
        }
        val prompt = BiometricPrompt(
            actividad,
            ContextCompat.getMainExecutor(actividad),
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    onExito()
                }

                override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                    if (errorCode == BiometricPrompt.ERROR_NEGATIVE_BUTTON) onUsarPin()
                }
            }
        )
        val info = BiometricPrompt.PromptInfo.Builder()
            .setTitle("Desbloquear Tempomedic")
            .setSubtitle("Usa tu huella o tu cara")
            .setNegativeButtonText("Usar PIN")
            .setAllowedAuthenticators(BIOMETRIC_WEAK)
            .build()
        prompt.authenticate(info)
    }

    private fun Context.buscarActividad(): FragmentActivity? {
        var c: Context = this
        while (c is ContextWrapper) {
            if (c is FragmentActivity) return c
            c = c.baseContext
        }
        return null
    }
}
