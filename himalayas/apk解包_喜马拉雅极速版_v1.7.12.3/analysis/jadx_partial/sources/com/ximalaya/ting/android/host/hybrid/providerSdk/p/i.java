package com.ximalaya.ting.android.host.hybrid.providerSdk.p;

import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class i extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        boolean z;
        super.a(pVar, jSONObject, aVar, component, str);
        if (jSONObject.has("disable")) {
            try {
                z = jSONObject.getBoolean("disable");
            } catch (JSONException e) {
                e.printStackTrace();
                aVar.b(z.g(-1L, "参数错误"));
                return;
            }
        } else {
            z = true;
        }
        NativeHybridFragment nativeHybridFragment = (NativeHybridFragment) pVar.getAttachFragment();
        if (nativeHybridFragment.IG()) {
            nativeHybridFragment.cO(z ? false : true);
            nativeHybridFragment.setFullSlideAble(false);
            aVar.b(z.ajq());
            return;
        }
        aVar.b(z.g(-1L, "webview can not support slide"));
    }
}
