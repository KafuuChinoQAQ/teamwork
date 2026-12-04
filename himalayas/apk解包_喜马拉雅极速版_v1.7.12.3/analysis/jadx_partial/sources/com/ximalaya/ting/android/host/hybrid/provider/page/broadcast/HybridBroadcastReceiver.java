package com.ximalaya.ting.android.host.hybrid.provider.page.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.ximalaya.ting.android.hybridview.z;

/* JADX INFO: loaded from: classes2.dex */
public class HybridBroadcastReceiver extends BroadcastReceiver {
    private com.ximalaya.ting.android.hybridview.e.d.a bOO;

    public HybridBroadcastReceiver(com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        this.bOO = aVar;
    }

    public void a(com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        this.bOO = aVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        com.ximalaya.ting.android.hybridview.e.d.a aVar = this.bOO;
        if (aVar == null) {
            return;
        }
        if (intent == null) {
            aVar.b(z.ajr());
        } else {
            aVar.b(z.bp(intent.getStringExtra("data")));
        }
    }
}
