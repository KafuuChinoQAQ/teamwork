package com.ximalaya.ting.android.hybridview.e.e;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.h.g;
import com.ximalaya.ting.android.hybridview.p;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e extends a {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, final JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        if (pVar.aiU()) {
            super.a(pVar, jSONObject, aVar, component, str);
            final String strA = a(component, str);
            g.execute(new Runnable() { // from class: com.ximalaya.ting.android.hybridview.e.e.e.1
                @Override // java.lang.Runnable
                public void run() {
                    e.this.c(jSONObject, aVar, strA);
                }
            });
        }
    }
}
