package com.ximalaya.ting.android.host.hybrid.providerSdk.n;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c extends a {
    @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.n.a, com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        final String strA = a(component, str);
        com.ximalaya.ting.android.hybridview.h.g.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.n.c.1
            @Override // java.lang.Runnable
            public void run() {
                e.QB().gZ(strA);
                aVar.b(z.ajq());
            }
        });
    }
}
