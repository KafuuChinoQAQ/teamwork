package com.ximalaya.ting.android.host.manager.statistic;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
public class BatteryBroadcast extends BroadcastReceiver {
    public static int ciX;
    private int ciY;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
            int intExtra = intent.getIntExtra("level", 0);
            ciX = this.ciY - intExtra;
            this.ciY = intExtra;
            if (ciX < 0) {
                ciX = 0;
            }
        }
    }
}
