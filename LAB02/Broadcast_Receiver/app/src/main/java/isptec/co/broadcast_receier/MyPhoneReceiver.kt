package isptec.co.broadcast_receier

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.TelephonyManager
import android.util.Log

class MyPhoneReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        // Verifica se a intenção é de mudança no estado do telefone
        if (intent.action == "android.intent.action.PHONE_STATE") {
            val state = intent.getStringExtra(TelephonyManager.EXTRA_STATE)
            val incomingNumber = intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER)

            when (state) {
                TelephonyManager.EXTRA_STATE_RINGING -> {
                    Log.i("MyPhoneReceiver", "Chamada recebida de: $incomingNumber")
                }
                TelephonyManager.EXTRA_STATE_OFFHOOK -> {
                    Log.i("MyPhoneReceiver", "Chamada atendida.")
                }
                TelephonyManager.EXTRA_STATE_IDLE -> {
                    Log.i("MyPhoneReceiver", "Sem chamadas ativas.")
                }
            }
        }
    }
}
