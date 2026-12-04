package com.alipay.sdk.i;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.alipay.android.app.IAlixPay;

/* JADX INFO: loaded from: classes.dex */
class g implements ServiceConnection {
    final /* synthetic */ f aCr;

    g(f fVar) {
        this.aCr = fVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.aCr.aCn = null;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.aCr.e) {
            this.aCr.aCn = IAlixPay.Stub.asInterface(iBinder);
            this.aCr.e.notify();
        }
    }
}
