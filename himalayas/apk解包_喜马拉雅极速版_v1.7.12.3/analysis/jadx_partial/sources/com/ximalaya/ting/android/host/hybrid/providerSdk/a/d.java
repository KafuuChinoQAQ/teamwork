package com.ximalaya.ting.android.host.hybrid.providerSdk.a;

import com.ximalaya.ting.android.host.b.i;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.q;
import com.ximalaya.ting.android.hybridview.z;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d extends a {
    private WeakHashMap<p, i> bNh = new WeakHashMap<>();
    private boolean bPS;

    @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.a.a, com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            a(pVar, aVar, false);
        } else {
            a(pVar, jSONObject, aVar);
        }
    }

    private void a(final p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        NativeHybridFragment nativeHybridFragment;
        i iVar = this.bNh.get(pVar);
        if (iVar == null) {
            iVar = new i() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.a.d.1
                @Override // com.ximalaya.ting.android.host.b.i
                public void a(LoginInfoModelNew loginInfoModelNew) {
                }

                @Override // com.ximalaya.ting.android.host.b.i
                public void a(LoginInfoModelNew loginInfoModelNew, LoginInfoModelNew loginInfoModelNew2) {
                }

                @Override // com.ximalaya.ting.android.host.b.i
                public void b(LoginInfoModelNew loginInfoModelNew) {
                    com.ximalaya.ting.android.host.manager.a.c.SH().b(this);
                    d.this.bNh.remove(pVar);
                }
            };
            this.bNh.put(pVar, iVar);
        }
        boolean zOptBoolean = jSONObject.optBoolean("halfScreen", false);
        final boolean zOptBoolean2 = jSONObject.optBoolean("control", false);
        if (zOptBoolean2 && (nativeHybridFragment = (NativeHybridFragment) pVar.getAttachFragment()) != null) {
            nativeHybridFragment.dC(true);
        }
        this.bPS = false;
        if (pVar != null) {
            com.ximalaya.ting.android.host.manager.a.c.bWQ = pVar.getWebViewLoadedUrl();
            com.ximalaya.ting.android.host.manager.a.c.H(pVar.getActivityContext(), !zOptBoolean ? 1 : 0);
            com.ximalaya.ting.android.host.manager.a.c.SH().a(iVar);
            pVar.a(new q.a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.a.d.2
                private boolean bsd;

                @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
                public void onResume() {
                    super.onResume();
                    if (this.bsd) {
                        if (zOptBoolean2 && !d.this.bPS) {
                            d.this.bPS = true;
                            if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
                                aVar.b(z.g(-1L, "用户取消登录"));
                            } else {
                                d.this.a(pVar, aVar, false);
                            }
                        }
                        i iVar2 = (i) d.this.bNh.remove(pVar);
                        if (iVar2 != null) {
                            com.ximalaya.ting.android.host.manager.a.c.SH().b(iVar2);
                        }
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
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) {
        NativeHybridFragment nativeHybridFragment = (NativeHybridFragment) pVar.getAttachFragment();
        if (nativeHybridFragment != null) {
            nativeHybridFragment.dC(false);
        }
        super.b(pVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar) {
        super.a(pVar);
        if (this.bNh.get(pVar) != null) {
            com.ximalaya.ting.android.host.manager.a.c.SH().b(this.bNh.remove(pVar));
        }
    }
}
