package com.ximalaya.ting.android.host.hybrid.provider.a;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f extends b {
    @Override // com.ximalaya.ting.android.host.hybrid.provider.a.b, com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            com.ximalaya.ting.android.host.manager.a.c.H(pVar.getActivityContext(), 1);
            aVar.b(z.ajq());
        } else {
            com.ximalaya.ting.android.framework.g.g.jr(com.ximalaya.ting.android.host.a.h.host_text_register_but_logined_fail);
            aVar.b(z.bp("当前已登录"));
        }
    }
}
