package com.ximalaya.ting.android.host.hybrid.providerSdk.b;

import android.content.Context;
import android.text.TextUtils;
import com.ximalaya.ting.android.host.manager.c.ab;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.ximalaya.ting.android.hybridview.e.c {
    private boolean bKd = false;

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(final p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        final String strOptString = jSONObject.optString("accessToken");
        if (TextUtils.isEmpty(strOptString)) {
            aVar.b(z.g(-1L, "accessToken is empty"));
            return;
        }
        try {
            com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.g(new com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.b.a.1
                @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.a
                public void a(com.ximalaya.ting.android.host.manager.bundleframework.model.a aVar2) {
                    com.ximalaya.ting.android.xmutil.d.i("AliVerifyFaceAction", "onInstallSuccess invoked");
                    if (com.ximalaya.ting.android.host.manager.bundleframework.a.bZD.bundleName.equals(aVar2.bundleName)) {
                        com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.a(this);
                        a.this.a(pVar.getActivityContext(), strOptString, aVar);
                    }
                }
            });
        } catch (Exception e) {
            com.ximalaya.ting.android.xmutil.d.i("AliVerifyFaceAction", "exception occured");
            aVar.b(z.g(-1L, "aliAuthBundle is not installed"));
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, final com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        if (!this.bKd) {
            try {
                com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UV().Ut().dv(context);
                this.bKd = true;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        ab.bYh = false;
        try {
            com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UV().Ut().a(str, context, new com.ximalaya.ting.android.host.manager.bundleframework.route.action.f.a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.b.a.2
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
