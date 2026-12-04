package com.ximalaya.ting.android.host.hybrid.provider.ui;

import android.content.DialogInterface;
import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f extends com.ximalaya.ting.android.hybridview.e.c {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private com.ximalaya.ting.android.host.hybrid.provider.ui.a.a bPv;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ShowActionSheetAction.java", f.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.hybrid.provider.ui.actionsheet.ActionSheetDialog", "", "", "", "void"), 74);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        try {
            HashMap map = new HashMap();
            if (jSONObject != null && pVar.aiU() && jSONObject.optJSONArray("itemList") != null) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("itemList");
                if (jSONArrayOptJSONArray.length() > 6) {
                    aVar.b(z.ajr());
                    return;
                }
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    String strOptString = jSONObject2.optString("text");
                    String strOptString2 = jSONObject2.optString(com.ximalaya.ting.android.hybridview.e.a.KEY);
                    jSONObject2.optString("icon");
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                        map.put(strOptString, strOptString2);
                    }
                }
            }
            if (map.size() == 0) {
                aVar.b(z.g(-1L, "actionsheet数据为空"));
                return;
            }
            if (this.bPv != null && this.bPv.isShowing()) {
                aVar.b(z.g(-1L, "当前已经有显示actionsheet"));
                return;
            }
            this.bPv = new com.ximalaya.ting.android.host.hybrid.provider.ui.a.a(pVar.getActivityContext());
            this.bPv.x(map).b(aVar).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.ximalaya.ting.android.host.hybrid.provider.ui.f.1
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    f.this.bPv = null;
                }
            });
            com.ximalaya.ting.android.host.hybrid.provider.ui.a.a aVar2 = this.bPv;
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, aVar2);
            try {
                aVar2.show();
            } finally {
                PluginAgent.aspectOf().afterDialogShow(aVarA);
            }
        } catch (Exception unused) {
            aVar.b(z.ajr());
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) {
        super.b(pVar);
        a(pVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar) {
        super.a(pVar);
        com.ximalaya.ting.android.host.hybrid.provider.ui.a.a aVar = this.bPv;
        if (aVar == null || !aVar.isShowing()) {
            return;
        }
        this.bPv.dismiss();
        this.bPv = null;
    }
}
