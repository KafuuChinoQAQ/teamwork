package com.ximalaya.ting.android.host.hybrid.providerSdk.f;

import android.text.TextUtils;
import com.ximalaya.ting.android.host.util.a.h;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.e.d;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.ximalaya.ting.android.host.hybrid.provider.f.a {
    @Override // com.ximalaya.ting.android.host.hybrid.provider.f.a, com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.hybrid.provider.f.a, com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        String strOptString = jSONObject.optString("app");
        if (TextUtils.isEmpty(strOptString)) {
            aVar.b(z.g(-1L, "params app is empty"));
            return;
        }
        if (h.ar(pVar.getActivityContext(), strOptString)) {
            try {
                h.g(pVar.getActivityContext(), strOptString);
                aVar.b(z.ajq());
                return;
            } catch (Exception e) {
                e.printStackTrace();
                aVar.b(z.g(-1L, e.getMessage()));
                return;
            }
        }
        aVar.b(z.g(-1L, "app is not install"));
    }
}
