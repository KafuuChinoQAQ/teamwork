package com.ximalaya.ting.android.host.hybrid.provider.a;

import com.ximalaya.ting.android.host.b.i;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.q;
import com.ximalaya.ting.android.hybridview.z;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d extends b {
    private WeakHashMap<p, i> bNh = new WeakHashMap<>();

    @Override // com.ximalaya.ting.android.host.hybrid.provider.a.b, com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            com.ximalaya.ting.android.host.manager.a.c.de(pVar.getActivityContext());
        }
        a(pVar, jSONObject, aVar);
    }

    private void a(final p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        i iVar = this.bNh.get(pVar);
        if (iVar == null) {
            iVar = new i() { // from class: com.ximalaya.ting.android.host.hybrid.provider.a.d.1
                @Override // com.ximalaya.ting.android.host.b.i
                public void a(LoginInfoModelNew loginInfoModelNew) {
                }

                @Override // com.ximalaya.ting.android.host.b.i
                public void a(LoginInfoModelNew loginInfoModelNew, LoginInfoModelNew loginInfoModelNew2) {
                }

                @Override // com.ximalaya.ting.android.host.b.i
                public void b(LoginInfoModelNew loginInfoModelNew) {
                    aVar.b(z.bp(d.this.c(loginInfoModelNew)));
                    com.ximalaya.ting.android.host.manager.a.c.SH().b(this);
                    d.this.bNh.remove(pVar);
                }
            };
            this.bNh.put(pVar, iVar);
        }
        com.ximalaya.ting.android.host.manager.a.c.dd(pVar.getActivityContext());
        com.ximalaya.ting.android.host.manager.a.c.SH().a(iVar);
        pVar.a(new q.a() { // from class: com.ximalaya.ting.android.host.hybrid.provider.a.d.2
            private boolean bsd;

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void onResume() {
                super.onResume();
                if (this.bsd) {
                    if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
                        aVar.b(z.ajr());
                    } else {
                        aVar.b(z.bp(d.this.c(com.ximalaya.ting.android.host.manager.a.c.SH().SL())));
                    }
                    com.ximalaya.ting.android.host.manager.a.c.SH().b((i) d.this.bNh.remove(pVar));
                    this.bsd = false;
                }
            }

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void onPause() {
                this.bsd = true;
                super.onPause();
            }
        });
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar) {
        super.a(pVar);
        if (this.bNh.get(pVar) != null) {
            com.ximalaya.ting.android.host.manager.a.c.SH().b(this.bNh.remove(pVar));
        }
    }
}
