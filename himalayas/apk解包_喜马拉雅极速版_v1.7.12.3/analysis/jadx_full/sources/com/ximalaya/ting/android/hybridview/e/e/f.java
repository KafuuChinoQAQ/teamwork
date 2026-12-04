package com.ximalaya.ting.android.hybridview.e.e;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.h.g;
import com.ximalaya.ting.android.hybridview.p;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f extends a {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, final JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        if (pVar.aiU()) {
            final String strA = a(component, str);
            g.execute(new Runnable() { // from class: com.ximalaya.ting.android.hybridview.e.e.f.1
                @Override // java.lang.Runnable
                public void run() {
                    f.this.a(jSONObject, aVar, strA);
                }
            });
        }
    }
}
