package com.ximalaya.ting.android.host.hybrid.providerSdk.i;

import android.content.DialogInterface;
import android.text.TextUtils;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.hybrid.provider.ui.fadetitle.DefaultFadeTitleView;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.l;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.q;
import com.ximalaya.ting.android.hybridview.view.h;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d extends com.ximalaya.ting.android.host.hybrid.provider.i.a.a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.c bRf;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("SetMenuAction.java", d.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.hybrid.providerSdk.ui.dialog.JsSdkActionSheetDialog", "", "", "", "void"), 212);
    }

    @Override // com.ximalaya.ting.android.host.hybrid.provider.i.a.a, com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(final p pVar, final JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, final Component component, final String str) throws JSONException {
        String str2;
        final String str3;
        String str4;
        String str5;
        String strA;
        String string;
        String string2;
        super.a(pVar, jSONObject, aVar, component, str);
        super.a(pVar, jSONObject, aVar, component, str);
        if (pVar.getTitleView() == null) {
            if (com.ximalaya.ting.android.hybridview.f.isDebug()) {
                com.ximalaya.ting.android.framework.g.a.c.a(pVar.getActivityContext(), "titleView is null!!", 0).show();
            }
            aVar.b(z.g(-1L, "titleView is null!!"));
            return;
        }
        boolean z = pVar.getTitleView() instanceof DefaultFadeTitleView;
        final h titleView = pVar.getTitleView();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
        if (jSONArrayOptJSONArray == null) {
            aVar.b(z.g(-1L, "items is empty"));
            return;
        }
        NativeHybridFragment nativeHybridFragment = (NativeHybridFragment) pVar.getAttachFragment();
        if (nativeHybridFragment.Pl() != null) {
            nativeHybridFragment.Pl().jS(3);
        }
        try {
            titleView.Qj();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (jSONArrayOptJSONArray.length() == 0) {
            com.ximalaya.ting.android.xmutil.d.d("ShareButtonHandler", "setMenu clear all icon ");
            aVar.b(z.ajq());
            return;
        }
        if (jSONArrayOptJSONArray.length() == 1) {
            str2 = null;
            try {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(0);
                string2 = jSONObject2.getString("id");
                String string3 = jSONObject2.getString("icon");
                string = jSONObject2.getString("text");
                str2 = string3;
            } catch (JSONException e2) {
                e2.printStackTrace();
                string = null;
                string2 = null;
            }
            if (TextUtils.isEmpty(string2)) {
                aVar.b(z.g(-1L, "id is empty"));
                return;
            } else {
                try {
                    titleView.gU("default_more");
                } catch (Exception unused) {
                }
                str4 = string;
                str3 = string2;
            }
        } else {
            str2 = "more";
            str3 = "default_more";
            str4 = com.ximalaya.ting.android.hybridview.e.a.ACTION;
        }
        if (str2.startsWith("http") || str2.startsWith("https")) {
            str5 = str2;
        } else {
            if (z) {
                strA = b(str2, component, pVar.getActivityContext());
            } else {
                strA = a(str2, component, pVar.getActivityContext());
            }
            if (!TextUtils.isEmpty(strA) && com.ximalaya.ting.android.hybridview.f.aC(strA, "drawable") <= 0 && !com.ximalaya.ting.android.host.hybrid.b.d.hj(strA)) {
                return;
            } else {
                str5 = strA;
            }
        }
        final String str6 = str3;
        titleView.a(new com.ximalaya.ting.android.hybridview.view.c(str3, str4, str5, -1, new com.ximalaya.ting.android.hybridview.view.c.a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.i.d.1
            @Override // com.ximalaya.ting.android.hybridview.view.c.a
            public void NT() {
                if ("default_more".equals(str6)) {
                    d.this.a(pVar, jSONObject, component, str, aVar);
                    return;
                }
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("id", str6);
                    aVar.b(z.bp(jSONObject3));
                } catch (JSONException e3) {
                    e3.printStackTrace();
                }
            }
        }));
        titleView.Qk();
        pVar.a(new q.a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.i.d.2
            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void b(l lVar) {
                titleView.gU(str3);
            }
        });
        com.ximalaya.ting.android.host.hybrid.providerSdk.b.c(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(p pVar, JSONObject jSONObject, Component component, String str, com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        try {
            ArrayList arrayList = new ArrayList();
            if (jSONObject != null && pVar.aiU() && jSONObject.optJSONArray("items") != null) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    String strOptString = jSONObject2.optString("text");
                    String strOptString2 = jSONObject2.optString("id");
                    String strOptString3 = jSONObject2.optString("icon");
                    if (!TextUtils.isEmpty(strOptString3)) {
                        if (strOptString3.startsWith("http") || strOptString3.startsWith("https")) {
                            jSONObject2.put("icon", strOptString3);
                        } else {
                            jSONObject2.put("icon", a(strOptString3, component, pVar.getActivityContext()));
                        }
                    }
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                        arrayList.add(jSONObject2);
                    }
                }
            }
            if (arrayList.size() == 0) {
                return;
            }
            if (this.bRf == null || !this.bRf.isShowing()) {
                this.bRf = new com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.c(pVar.getActivityContext());
                this.bRf.T(arrayList).d(aVar).dL(true).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.i.d.3
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialogInterface) {
                        d.this.bRf = null;
                    }
                });
                com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.c cVar = this.bRf;
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, cVar);
                try {
                    cVar.show();
                } finally {
                    PluginAgent.aspectOf().afterDialogShow(aVarA);
                }
            }
        } catch (Exception unused) {
            aVar.b(z.ajr());
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) {
        QA();
        super.b(pVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar) {
        QA();
        super.a(pVar);
    }

    private void QA() {
        com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.c cVar = this.bRf;
        if (cVar == null || !cVar.isShowing()) {
            return;
        }
        this.bRf.dismiss();
        this.bRf = null;
    }
}
