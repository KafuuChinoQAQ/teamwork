package com.ximalaya.ting.android.host.service;

import android.app.IntentService;
import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import com.ximalaya.ting.android.host.util.a.c;

/* JADX INFO: loaded from: classes2.dex */
public class DeviceIntentService extends IntentService {
    private static final String TAG = "DeviceIntentService";

    public DeviceIntentService() {
        super(TAG);
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        BluetoothDevice bluetoothDevice;
        if (intent == null || !"android.bluetooth.device.action.ACL_CONNECTED".equals(intent.getAction()) || (bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE")) == null) {
            return;
        }
        c.a(getApplicationContext(), bluetoothDevice, true);
    }

    @Override // android.app.IntentService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }
}
