package com.ximalaya.ting.android.host.hybrid.providerSdk.i;

import android.graphics.Color;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.l;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.q;
import com.ximalaya.ting.android.hybridview.view.h;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        int color;
        super.a(pVar, jSONObject, aVar, component, str);
        if (pVar.getTitleView() == null) {
            if (com.ximalaya.ting.android.hybridview.f.isDebug()) {
                com.ximalaya.ting.android.framework.g.a.c.a(pVar.getActivityContext(), "titleView is null!!", 0).show();
                return;
            }
            return;
        }
        NativeHybridFragment nativeHybridFragment = (NativeHybridFragment) pVar.getAttachFragment();
        if (nativeHybridFragment.Pl() != null) {
            nativeHybridFragment.Pl().jS(3);
        }
        final h titleView = pVar.getTitleView();
        String strOptString = jSONObject.optString("text");
        boolean zOptBoolean = jSONObject.optBoolean("disable", false);
        try {
            color = Color.parseColor(jSONObject.optString("color"));
        } catch (Exception e) {
            e.printStackTrace();
            color = -1;
        }
        try {
            titleView.Qj();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (zOptBoolean) {
            aVar.b(z.ajq());
        } else {
            com.ximalaya.ting.android.hybridview.view.c cVar = new com.ximalaya.ting.android.hybridview.view.c("right", strOptString, "", 1, new com.ximalaya.ting.android.hybridview.view.c.a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.i.e.1
                @Override // com.ximalaya.ting.android.hybridview.view.c.a
                public void NT() {
                    aVar.b(z.ajq());
                }
            });
            if (color != -1) {
                cVar.setTextColor(color);
            }
            titleView.a(cVar);
            titleView.Qk();
            com.ximalaya.ting.android.host.hybrid.providerSdk.b.c(aVar);
        }
        pVar.a(new q.a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.i.e.2
            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void b(l lVar) {
                titleView.gU("right");
            }
        });
    }
}
