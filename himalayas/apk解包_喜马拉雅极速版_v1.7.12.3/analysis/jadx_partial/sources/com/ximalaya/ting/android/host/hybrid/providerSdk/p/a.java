package com.ximalaya.ting.android.host.hybrid.providerSdk.p;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        super.a(pVar, jSONObject, aVar, component, str);
        String strTrim = (jSONObject == null ? "" : jSONObject.optString("text")).trim();
        if (TextUtils.isEmpty(strTrim)) {
            aVar.b(z.ajr());
        } else {
            ((ClipboardManager) pVar.getActivityContext().getApplicationContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, strTrim));
            aVar.b(z.ajq());
        }
    }
}
