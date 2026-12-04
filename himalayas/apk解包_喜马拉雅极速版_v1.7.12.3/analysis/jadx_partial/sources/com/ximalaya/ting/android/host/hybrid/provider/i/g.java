package com.ximalaya.ting.android.host.hybrid.provider.i;

import com.coloros.mcssdk.mode.Message;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        com.ximalaya.ting.android.hybridview.view.h titleView = pVar.getTitleView();
        if (titleView == null) {
            return;
        }
        String strOptString = jSONObject.optString(Message.TITLE);
        if (titleView.Ql() != null) {
            titleView.Ql().setVisibility(0);
        }
        titleView.setTitle(strOptString);
        titleView.Ql().setTag(Message.TITLE);
        aVar.b(z.ajq());
    }
}
