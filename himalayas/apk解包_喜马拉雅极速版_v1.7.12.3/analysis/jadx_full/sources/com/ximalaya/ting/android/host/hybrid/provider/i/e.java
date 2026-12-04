package com.ximalaya.ting.android.host.hybrid.provider.i;

import android.view.View;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        g(pVar, aVar);
    }

    private void g(p pVar, final com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        com.ximalaya.ting.android.hybridview.view.h titleView = pVar.getTitleView();
        if (titleView == null || titleView.Qn() == null) {
            return;
        }
        View viewQn = titleView.Qn();
        if (aVar == null) {
            viewQn.setTag(null);
        } else {
            viewQn.setTag(new com.ximalaya.ting.android.hybridview.view.h.a() { // from class: com.ximalaya.ting.android.host.hybrid.provider.i.e.1
                @Override // com.ximalaya.ting.android.hybridview.view.h.a
                public void Qh() {
                    aVar.b(z.ajq());
                }
            });
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) {
        super.b(pVar);
        g(pVar, null);
    }
}
