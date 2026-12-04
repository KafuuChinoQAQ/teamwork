package com.ximalaya.ting.android.host;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;

/* JADX INFO: loaded from: classes2.dex */
public class XiMaLaYaService extends Service {
    private Intent Ji;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT < 18) {
            startForeground(3233, new Notification());
        } else if (Build.VERSION.SDK_INT < 24) {
            startForeground(3233, new Notification());
            this.Ji = new Intent(this, (Class<?>) AssistService.class);
            startService(this.Ji);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        if (Build.VERSION.SDK_INT < 24 && Build.VERSION.SDK_INT >= 18) {
            stopService(this.Ji);
        }
        stopForeground(true);
    }
}
