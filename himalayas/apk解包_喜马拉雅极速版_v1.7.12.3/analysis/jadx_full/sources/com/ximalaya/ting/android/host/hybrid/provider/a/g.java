package com.ximalaya.ting.android.host.hybrid.provider.a;

import com.ximalaya.ting.android.host.b.i;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g extends b {
    private WeakHashMap<p, i> bNh = new WeakHashMap<>();

    @Override // com.ximalaya.ting.android.host.hybrid.provider.a.b, com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        i iVar = this.bNh.get(pVar);
        if (iVar == null) {
            iVar = new i() { // from class: com.ximalaya.ting.android.host.hybrid.provider.a.g.1
                @Override // com.ximalaya.ting.android.host.b.i
                public void a(LoginInfoModelNew loginInfoModelNew) {
                    aVar.b(z.bp(g.this.c(null)));
                }

                @Override // com.ximalaya.ting.android.host.b.i
                public void b(LoginInfoModelNew loginInfoModelNew) {
                    aVar.b(z.bp(g.this.c(loginInfoModelNew)));
                }

                @Override // com.ximalaya.ting.android.host.b.i
                public void a(LoginInfoModelNew loginInfoModelNew, LoginInfoModelNew loginInfoModelNew2) {
                    if (loginInfoModelNew2 != null) {
                        aVar.b(z.bp(g.this.c(loginInfoModelNew2)));
                    } else {
                        aVar.b(z.bp(g.this.c(null)));
                    }
                }
            };
            this.bNh.put(pVar, iVar);
        }
        com.ximalaya.ting.android.host.manager.a.c.SH().a(iVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar) {
        super.a(pVar);
        if (this.bNh.get(pVar) != null) {
            com.ximalaya.ting.android.host.manager.a.c.SH().b(this.bNh.remove(pVar));
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) {
        super.b(pVar);
        if (this.bNh.get(pVar) != null) {
            com.ximalaya.ting.android.host.manager.a.c.SH().b(this.bNh.remove(pVar));
        }
    }
}
