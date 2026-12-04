package com.ximalaya.ting.android.host.hybrid.providerSdk.o;

import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.ximalaya.ting.android.hybridview.e.c {
    private com.ximalaya.ting.android.framework.view.dialog.a bRH;

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(com.ximalaya.ting.android.hybridview.p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        String strOptString = jSONObject.optString(Message.MESSAGE);
        String strOptString2 = jSONObject.optString(Message.TITLE);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("buttonLabels");
        if (TextUtils.isEmpty(strOptString) || jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() > 3) {
            aVar.b(z.g(-1L, "params error"));
        }
        QD();
        this.bRH = new com.ximalaya.ting.android.framework.view.dialog.a(pVar.getActivityContext());
        this.bRH.D(strOptString);
        if (!TextUtils.isEmpty(strOptString2)) {
            this.bRH.fM(strOptString2);
        } else {
            this.bRH.cX(false);
        }
        a(aVar, this.bRH, jSONArrayOptJSONArray);
    }

    private void a(final com.ximalaya.ting.android.hybridview.e.d.a aVar, com.ximalaya.ting.android.framework.view.dialog.a aVar2, JSONArray jSONArray) {
        int length = jSONArray.length();
        for (final int i = 0; i < length; i++) {
            String strOptString = jSONArray.optString(i);
            if (TextUtils.isEmpty(strOptString)) {
                aVar.b(z.g(-1L, "button labels error"));
            } else if (i == 0) {
                aVar2.a(strOptString, new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.o.c.1
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                        c.this.a(aVar, i);
                    }
                });
            } else if (i == jSONArray.length() - 1) {
                aVar2.c(strOptString, new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.o.c.2
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                        c.this.a(aVar, i);
                    }
                });
            } else {
                aVar2.b(strOptString, new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.o.c.3
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                        c.this.a(aVar, i);
                    }
                });
            }
        }
        if (length == 1) {
            aVar2.cY(false);
            aVar2.Lc();
        } else if (length == 2) {
            aVar2.da(false);
            aVar2.c(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.o.c.4
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                    aVar.b(z.g(-1L, "用户取消"));
                }
            });
            aVar2.Ld();
        } else if (length == 3) {
            aVar2.da(false);
            aVar2.c(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.o.c.5
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                    aVar.b(z.g(-1L, "用户取消"));
                }
            });
            aVar2.Le();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ximalaya.ting.android.hybridview.e.d.a aVar, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("buttonIndex", i);
            aVar.b(z.bp(jSONObject));
        } catch (JSONException e) {
            e.printStackTrace();
        }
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
        com.ximalaya.ting.android.framework.view.dialog.a aVar = this.bRH;
        if (aVar != null && aVar.isShowing()) {
            this.bRH.dismiss();
        }
        this.bRH = null;
    }
}
