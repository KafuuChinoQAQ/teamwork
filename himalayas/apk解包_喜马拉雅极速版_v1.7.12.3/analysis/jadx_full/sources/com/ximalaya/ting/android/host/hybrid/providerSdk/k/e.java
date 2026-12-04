package com.ximalaya.ting.android.host.hybrid.providerSdk.k;

import android.graphics.Color;
import android.text.TextUtils;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.hybridview.HybridView;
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
    public void a(p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        boolean zOptBoolean = jSONObject.optBoolean("disable", true);
        NativeHybridFragment nativeHybridFragment = (NativeHybridFragment) pVar.getAttachFragment();
        if (nativeHybridFragment == null || nativeHybridFragment.Ps() == null) {
            aVar.b(z.g(-1L, "PullToRefreshHybridView is null"));
            return;
        }
        int color = -1;
        if (!zOptBoolean) {
            nativeHybridFragment.Ps().onRefreshComplete();
            String strOptString = jSONObject.optString("icon");
            String strOptString2 = jSONObject.optString("bgColor");
            boolean zEquals = "wave-white".equals(strOptString);
            if (!TextUtils.isEmpty(strOptString2)) {
                try {
                    color = Color.parseColor(strOptString2);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            nativeHybridFragment.a(true, zEquals, color);
            nativeHybridFragment.Ps().setOnRefreshListener(new PullToRefreshBase.OnRefreshListener<HybridView>() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.k.e.1
                @Override // com.handmark.pulltorefresh.library.PullToRefreshBase.OnRefreshListener
                public void onRefresh(PullToRefreshBase<HybridView> pullToRefreshBase) {
                    aVar.b(z.ajq());
                }
            });
            com.ximalaya.ting.android.host.hybrid.providerSdk.b.c(aVar);
            return;
        }
        nativeHybridFragment.a(false, false, -1);
        aVar.b(z.ajq());
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) {
        q(pVar);
        super.b(pVar);
    }

    private void q(p pVar) {
        NativeHybridFragment nativeHybridFragment = (NativeHybridFragment) pVar.getAttachFragment();
        if (nativeHybridFragment == null || nativeHybridFragment.Ps() == null) {
            return;
        }
        nativeHybridFragment.a(false, false, -1);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar) {
        q(pVar);
        super.a(pVar);
    }
}
