package com.ximalaya.ting.android.hybridview.e.e;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.h.g;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b extends a {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        g.execute(new Runnable() { // from class: com.ximalaya.ting.android.hybridview.e.e.b.1
            @Override // java.lang.Runnable
            public void run() {
                com.ximalaya.ting.android.hybridview.g.a.akr().clear();
            }
        });
        if (!pVar.aiU() || aVar == null) {
            return;
        }
        aVar.b(z.ajq());
    }
}
