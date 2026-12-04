package com.ximalaya.ting.android.host.hybrid.providerSdk.b;

import com.ximalaya.ting.android.host.util.r;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class m extends b {
    com.ximalaya.ting.android.host.manager.f.b bQd;

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.b.b, com.ximalaya.ting.android.hybridview.e.c
    public void a(final p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        int i;
        super.a(pVar, jSONObject, aVar, component, str);
        String strOptString = jSONObject.optString("soundId");
        String strOptString2 = jSONObject.optString("activityId");
        int i2 = -1;
        try {
            i = Integer.parseInt(strOptString);
            try {
                i2 = Integer.parseInt(strOptString2);
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e = e2;
            i = -1;
        }
        if (i2 < 0 || i < 0) {
            aVar.b(z.g(-1L, "活动不存在"));
            return;
        }
        r.a(pVar.getActivityContext(), i2, i, 15);
        this.bQd = new com.ximalaya.ting.android.host.manager.f.b() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.b.m.1
            @Override // com.ximalaya.ting.android.host.manager.f.b
            public void gB(String str2) {
                aVar.b(z.ajq());
                com.ximalaya.ting.android.host.manager.f.Sq().Sr();
                m.this.o(pVar);
            }

            @Override // com.ximalaya.ting.android.host.manager.f.b
            public void gC(String str2) {
                aVar.b(z.ajr());
                com.ximalaya.ting.android.host.manager.f.Sq().Sr();
                m.this.o(pVar);
            }
        };
        com.ximalaya.ting.android.host.manager.f.Sq().a(this.bQd);
    }

    @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.b.b, com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) {
        com.ximalaya.ting.android.host.manager.f.Sq().Sr();
        this.bQd = null;
        super.b(pVar);
    }

    @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.b.b, com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar) {
        com.ximalaya.ting.android.host.manager.f.Sq().Sr();
        this.bQd = null;
        super.a(pVar);
    }
}
