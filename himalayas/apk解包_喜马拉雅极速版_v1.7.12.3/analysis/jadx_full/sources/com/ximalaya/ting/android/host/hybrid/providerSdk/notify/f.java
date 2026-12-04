package com.ximalaya.ting.android.host.hybrid.providerSdk.notify;

import android.annotation.SuppressLint;
import android.os.Vibrator;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f extends com.ximalaya.ting.android.hybridview.e.c {
    public static final int bRl = 5000;

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    @SuppressLint({"MissingPermission"})
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        int iOptInt = jSONObject.optInt("duration", 0);
        if (iOptInt == 0) {
            aVar.b(z.g(-1L, "params duration is empty"));
        } else if (iOptInt > 5000) {
            aVar.b(z.g(-1L, "duration must less then 5000 "));
        } else {
            ((Vibrator) MainApplication.getMyApplicationContext().getSystemService("vibrator")).vibrate(iOptInt);
            aVar.b(z.ajq());
        }
    }
}
