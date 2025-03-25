package com.example.test

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Settings

class ReceiverSystem : BroadcastReceiver() {
    override fun onReceive(p0: Context?, p1: Intent?) {
        val intent = Intent("AIRPLANE_MODE_CHANGED")
        if(ConnectivityHelper.isAirplaneModeOn(p0!!)){
            intent.putExtra("message", "Airplane mode is on!")
        }
        p0.sendBroadcast(intent)
    }
}