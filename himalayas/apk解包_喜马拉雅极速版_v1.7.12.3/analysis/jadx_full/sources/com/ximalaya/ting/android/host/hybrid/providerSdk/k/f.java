package com.ximalaya.ting.android.host.hybrid.providerSdk.k;

import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.ximalaya.ting.android.host.hybrid.HybridFragment;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        HybridFragment hybridFragment = (HybridFragment) pVar.getAttachFragment();
        if (hybridFragment != null && hybridFragment.Ps() != null) {
            if (hybridFragment.Ps().getMode() == PullToRefreshBase.Mode.PULL_FROM_START) {
                hybridFragment.Ps().onRefreshComplete();
                aVar.b(z.ajq());
                return;
            } else {
                aVar.b(z.g(-1L, "pullToRefresh function is not enable"));
                return;
            }
        }
        aVar.b(z.g(-1L, "pullToRefreshHybridView is null"));
    }
}
