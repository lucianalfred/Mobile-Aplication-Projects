package isptec.co.ao.aplm.gravadordechamadas

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.TelephonyManager
import android.util.Log
import android.widget.Toast

class CallReceiver : BroadcastReceiver() {

    private var isRecording = false

    override fun onReceive(context: Context, intent: Intent) {
        val state = intent.getStringExtra(TelephonyManager.EXTRA_STATE)

        when (state) {
            TelephonyManager.EXTRA_STATE_RINGING -> {
                Log.d("CallRecorder", "Chamada recebida - Iniciando gravação...")
                Toast.makeText(context, "Chamada recebida - Gravando...", Toast.LENGTH_SHORT).show()
                startRecording(context)
            }

            TelephonyManager.EXTRA_STATE_OFFHOOK -> {
                Log.d("CallRecorder", "Chamada efetuada - Gravando...")
                startRecording(context)
            }

            TelephonyManager.EXTRA_STATE_IDLE -> {
                if (isRecording) {
                    Log.d("CallRecorder", "Chamada finalizada - Parando gravação.")
                    stopRecording()
                }
            }
        }
    }

    private fun startRecording(context: Context) {
        isRecording = true
        // Simulação: gravação de áudio genérica via microfone
        Log.d("CallRecorder", "Simulação de gravação iniciada")
    }

    private fun stopRecording() {
        isRecording = false
        Log.d("CallRecorder", "Gravação finalizada")
    }
}
