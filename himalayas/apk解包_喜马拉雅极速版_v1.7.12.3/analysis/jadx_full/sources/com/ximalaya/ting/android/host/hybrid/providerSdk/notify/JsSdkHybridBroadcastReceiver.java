package com.ximalaya.ting.android.host.hybrid.providerSdk.notify;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class JsSdkHybridBroadcastReceiver extends BroadcastReceiver {
    private com.ximalaya.ting.android.hybridview.e.d.a bOO;

    public JsSdkHybridBroadcastReceiver(com.ximalaya.ting.android.hybridview.e.d.a aVar) {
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
            return;
        }
        try {
            String stringExtra = intent.getStringExtra("data");
            if (stringExtra != null) {
                this.bOO.b(z.bp(new JSONObject(stringExtra)));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
