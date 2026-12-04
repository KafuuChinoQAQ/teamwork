package com.ximalaya.ting.android.host.hybrid.provider.page.broadcast;

import android.content.Intent;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.CommandMessage;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        String strOptString = jSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.ACTION);
        if (TextUtils.isEmpty(strOptString)) {
            aVar.b(z.g(-1L, "action不能为空"));
            return;
        }
        String strOptString2 = jSONObject.optString(CommandMessage.PARAMS);
        Intent intent = new Intent(strOptString);
        intent.putExtra("data", strOptString2);
        android.support.v4.content.c.N(pVar.getAttachFragment().getContext()).f(intent);
        aVar.b(z.ajq());
    }
}
