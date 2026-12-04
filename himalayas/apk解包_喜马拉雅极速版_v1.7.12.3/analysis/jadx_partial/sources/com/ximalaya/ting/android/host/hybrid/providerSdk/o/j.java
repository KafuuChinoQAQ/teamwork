package com.ximalaya.ting.android.host.hybrid.providerSdk.o;

import android.content.DialogInterface;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j extends com.ximalaya.ting.android.hybridview.e.c {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.i bRR;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("PromptAction.java", j.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.hybrid.providerSdk.ui.dialog.PromptDialog", "", "", "", "void"), 105);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(com.ximalaya.ting.android.hybridview.p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        String string;
        super.a(pVar, jSONObject, aVar, component, str);
        String strOptString = jSONObject.optString(Message.MESSAGE);
        String strOptString2 = jSONObject.optString(Message.TITLE);
        String strOptString3 = jSONObject.optString("defaultValue");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("buttonLabels");
        if (TextUtils.isEmpty(strOptString) || jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() < 2) {
            aVar.b(z.g(-1L, "params error"));
        }
        com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.i iVar = this.bRR;
        String string2 = null;
        if (iVar != null && iVar.isShowing()) {
            this.bRR.dismiss();
            this.bRR = null;
        }
        this.bRR = new com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.i(pVar.getActivityContext());
        this.bRR.setMessage(strOptString);
        if (!TextUtils.isEmpty(strOptString2)) {
            this.bRR.setTitle(strOptString2);
        }
        if (!TextUtils.isEmpty(strOptString3)) {
            this.bRR.hd(strOptString3);
        }
        try {
            string = jSONArrayOptJSONArray.getString(0);
            try {
                string2 = jSONArrayOptJSONArray.getString(1);
            } catch (JSONException e) {
                e = e;
                e.printStackTrace();
            }
        } catch (JSONException e2) {
            e = e2;
            string = null;
        }
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
            this.bRR.a(string, new com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.i.a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.o.j.1
                @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.i.a
                public void ha(String str2) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("buttonIndex", 0);
                        jSONObject2.put("value", str2);
                        aVar.b(z.bp(jSONObject2));
                    } catch (JSONException e3) {
                        e3.printStackTrace();
                    }
                }
            });
            this.bRR.b(string2, new com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.i.a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.o.j.2
                @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.i.a
                public void ha(String str2) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("buttonIndex", 1);
                        jSONObject2.put("value", str2);
                        aVar.b(z.bp(jSONObject2));
                    } catch (JSONException e3) {
                        e3.printStackTrace();
                    }
                }
            });
            this.bRR.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.o.j.3
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    aVar.b(z.g(-1L, "用户取消"));
                }
            });
            com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.i iVar2 = this.bRR;
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, iVar2);
            try {
                iVar2.show();
                return;
            } finally {
                PluginAgent.aspectOf().afterDialogShow(aVarA);
            }
        }
        aVar.b(z.g(-1L, "button labels error"));
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(com.ximalaya.ting.android.hybridview.p pVar) {
        super.b(pVar);
        QD();
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(com.ximalaya.ting.android.hybridview.p pVar) {
        QD();
        super.a(pVar);
    }

    private void QD() {
        com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.i iVar = this.bRR;
        if (iVar != null && iVar.isShowing()) {
            this.bRR.dismiss();
        }
        this.bRR = null;
    }
}
