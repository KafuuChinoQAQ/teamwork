package com.ximalaya.ting.android.host.hybrid.providerSdk.p;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.smtt.sdk.WebView;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        String strOptString = jSONObject.optString("phone");
        if (!TextUtils.isEmpty(strOptString)) {
            Intent intent = new Intent("android.intent.action.DIAL", Uri.parse(WebView.SCHEME_TEL + strOptString));
            intent.setFlags(268435456);
            if (pVar == null || pVar.getActivityContext() == null) {
                return;
            }
            pVar.n(intent);
            aVar.b(z.ajq());
            return;
        }
        aVar.b(z.g(-1L, "phone number is empty"));
    }
}
