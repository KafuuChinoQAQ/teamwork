package com.ximalaya.ting.android.host.hybrid.provider.page.broadcast;

import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d extends com.ximalaya.ting.android.hybridview.e.c {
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
        } else if (a.c(pVar, strOptString) == null) {
            aVar.b(z.g(-1L, "未注册广播接收器"));
        } else {
            a.d(pVar, strOptString);
            aVar.b(z.ajq());
        }
    }
}
