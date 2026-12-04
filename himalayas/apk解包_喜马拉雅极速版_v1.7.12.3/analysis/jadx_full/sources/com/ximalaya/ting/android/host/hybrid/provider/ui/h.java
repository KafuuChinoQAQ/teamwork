package com.ximalaya.ting.android.host.hybrid.provider.ui;

import android.app.AlertDialog;
import android.content.DialogInterface;
import com.coloros.mcssdk.mode.Message;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class h extends com.ximalaya.ting.android.hybridview.e.c {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ShowModalAction.java", h.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.AlertDialog", "", "", "", "void"), 56);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        try {
            String string = jSONObject.getString(Message.TITLE);
            String string2 = jSONObject.getString("content");
            boolean zOptBoolean = jSONObject.optBoolean("showCancel", true);
            String strOptString = jSONObject.optString("cancelText", "取消");
            String strOptString2 = jSONObject.optString("confirmText", "确定");
            AlertDialog.Builder message = new AlertDialog.Builder(pVar.getActivityContext()).setTitle(string).setMessage(string2);
            if (zOptBoolean) {
                message.setNegativeButton(strOptString, new DialogInterface.OnClickListener() { // from class: com.ximalaya.ting.android.host.hybrid.provider.ui.h.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        aVar.b(z.ajr());
                    }
                });
            }
            AlertDialog alertDialogCreate = message.setPositiveButton(strOptString2, new DialogInterface.OnClickListener() { // from class: com.ximalaya.ting.android.host.hybrid.provider.ui.h.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    aVar.b(z.ajq());
                }
            }).create();
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, alertDialogCreate);
            try {
                alertDialogCreate.show();
            } finally {
                PluginAgent.aspectOf().afterDialogShow(aVarA);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
