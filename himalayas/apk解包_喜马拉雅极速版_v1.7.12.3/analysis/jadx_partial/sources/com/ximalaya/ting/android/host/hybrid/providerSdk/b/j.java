package com.ximalaya.ting.android.host.hybrid.providerSdk.b;

import com.ximalaya.ting.android.host.util.r;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j extends b {
    com.ximalaya.ting.android.host.manager.f.b bQd;

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.b.b, com.ximalaya.ting.android.hybridview.e.c
    public void a(final p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        String strOptString = jSONObject.optString("activityId");
        if (strOptString == null) {
            aVar.b(z.g(-1L, "参数错误"));
            return;
        }
        int i = Integer.parseInt(strOptString);
        if (i < 0) {
            aVar.b(z.g(-1L, "活动不存在"));
            return;
        }
        try {
            r.b(pVar.getActivityContext(), i, 14);
            this.bQd = new com.ximalaya.ting.android.host.manager.f.b() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.b.j.1
                @Override // com.ximalaya.ting.android.host.manager.f.b
                public void gB(String str2) {
                    aVar.b(z.ajq());
                    com.ximalaya.ting.android.host.manager.f.Sq().Sr();
                    j.this.o(pVar);
                }

                @Override // com.ximalaya.ting.android.host.manager.f.b
                public void gC(String str2) {
                    aVar.b(z.ajr());
                    com.ximalaya.ting.android.host.manager.f.Sq().Sr();
                    j.this.o(pVar);
                }
            };
            com.ximalaya.ting.android.host.manager.f.Sq().a(this.bQd);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.b.b, com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) {
        this.bQd = null;
        super.b(pVar);
    }

    @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.b.b, com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar) {
        this.bQd = null;
        super.a(pVar);
    }
}
