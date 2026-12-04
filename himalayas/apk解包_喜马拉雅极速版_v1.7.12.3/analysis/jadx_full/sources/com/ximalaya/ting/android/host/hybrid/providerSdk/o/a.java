package com.ximalaya.ting.android.host.hybrid.providerSdk.o;

import android.content.DialogInterface;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.ximalaya.ting.android.hybridview.e.c {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.c bRf;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ActionSheetAction.java", a.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.hybrid.providerSdk.ui.dialog.JsSdkActionSheetDialog", "", "", "", "void"), 94);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(com.ximalaya.ting.android.hybridview.p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        String strOptString = jSONObject.optString(Message.TITLE);
        String strOptString2 = jSONObject.optString("cancelButtonLabel");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("buttonLabels");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            aVar.b(z.g(-1L, "error no buttonLabels"));
            return;
        }
        if (jSONArrayOptJSONArray.length() > 6) {
            aVar.b(z.g(-1L, "actionsheet buttonLabels must less then 7"));
            return;
        }
        com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.c cVar = this.bRf;
        if (cVar != null && cVar.isShowing()) {
            this.bRf.dismiss();
            this.bRf = null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("id", String.valueOf(i));
                jSONObject2.put("text", jSONArrayOptJSONArray.optString(i));
            } catch (JSONException e) {
                e.printStackTrace();
            }
            arrayList.add(jSONObject2);
        }
        try {
            this.bRf = new com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.c(pVar.getActivityContext());
            if (!TextUtils.isEmpty(strOptString)) {
                this.bRf.hf(strOptString);
            }
            if (!TextUtils.isEmpty(strOptString2)) {
                this.bRf.he(strOptString2);
            }
            this.bRf.T(arrayList).d(aVar);
            this.bRf.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.1
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("buttonIndex", "-1");
                        aVar.b(z.bp(jSONObject3));
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                }
            });
            com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.c cVar2 = this.bRf;
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, cVar2);
            try {
                cVar2.show();
            } finally {
                PluginAgent.aspectOf().afterDialogShow(aVarA);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(com.ximalaya.ting.android.hybridview.p pVar) {
        super.b(pVar);
        a(pVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(com.ximalaya.ting.android.hybridview.p pVar) {
        super.a(pVar);
        com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.c cVar = this.bRf;
        if (cVar != null && cVar.isShowing()) {
            this.bRf.dismiss();
        }
        this.bRf = null;
    }
}
