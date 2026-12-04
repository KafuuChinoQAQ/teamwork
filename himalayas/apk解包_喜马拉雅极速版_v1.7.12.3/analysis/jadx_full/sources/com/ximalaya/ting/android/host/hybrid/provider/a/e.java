package com.ximalaya.ting.android.host.hybrid.provider.a;

import com.ximalaya.ting.android.host.b.i;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e extends b {
    private WeakHashMap<p, i> bNh = new WeakHashMap<>();

    @Override // com.ximalaya.ting.android.host.hybrid.provider.a.b, com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(final p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            i iVar = this.bNh.get(pVar);
            if (iVar == null) {
                iVar = new i() { // from class: com.ximalaya.ting.android.host.hybrid.provider.a.e.1
                    @Override // com.ximalaya.ting.android.host.b.i
                    public void a(LoginInfoModelNew loginInfoModelNew, LoginInfoModelNew loginInfoModelNew2) {
                    }

                    @Override // com.ximalaya.ting.android.host.b.i
                    public void b(LoginInfoModelNew loginInfoModelNew) {
                    }

                    @Override // com.ximalaya.ting.android.host.b.i
                    public void a(LoginInfoModelNew loginInfoModelNew) {
                        aVar.b(z.bp(e.this.c(loginInfoModelNew)));
                        com.ximalaya.ting.android.host.manager.a.c.SH().b(this);
                        e.this.bNh.remove(pVar);
                    }
                };
                this.bNh.put(pVar, iVar);
            }
            com.ximalaya.ting.android.host.manager.a.c.SH().a(iVar);
            com.ximalaya.ting.android.host.manager.a.c.de(pVar.getActivityContext());
            return;
        }
        com.ximalaya.ting.android.framework.g.g.jr(com.ximalaya.ting.android.host.a.h.host_text_unlogin_hint);
        aVar.b(z.ajq());
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar) {
        super.a(pVar);
        if (this.bNh.get(pVar) != null) {
            com.ximalaya.ting.android.host.manager.a.c.SH().b(this.bNh.remove(pVar));
        }
    }
}
