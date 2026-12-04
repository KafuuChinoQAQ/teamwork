package com.ximalaya.ting.android.host.hybrid.providerSdk.notify;

import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        String strOptString = jSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.ACTION);
        if (TextUtils.isEmpty(strOptString)) {
            aVar.b(z.g(-1L, "action不能为空"));
            return;
        }
        JsSdkHybridBroadcastReceiver jsSdkHybridBroadcastReceiver = (JsSdkHybridBroadcastReceiver) com.ximalaya.ting.android.host.hybrid.provider.page.broadcast.a.c(pVar, strOptString);
        if (jsSdkHybridBroadcastReceiver == null) {
            com.ximalaya.ting.android.host.hybrid.provider.page.broadcast.a.a(pVar, new JsSdkHybridBroadcastReceiver(aVar), strOptString);
        } else {
            jsSdkHybridBroadcastReceiver.a(aVar);
        }
        com.ximalaya.ting.android.host.hybrid.providerSdk.b.c(aVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar) {
        super.a(pVar);
        e(pVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) {
        super.b(pVar);
        e(pVar);
    }

    private void e(p pVar) {
        com.ximalaya.ting.android.host.hybrid.provider.page.broadcast.a.k(pVar);
    }
}
