package com.ximalaya.ting.android.host.hybrid.providerSdk.g;

import android.net.Uri;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.e.d;
import com.ximalaya.ting.android.hybridview.p;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.ximalaya.ting.android.host.hybrid.provider.h.c.b {
    @Override // com.ximalaya.ting.android.host.hybrid.provider.h.c.b, com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.hybrid.provider.h.a, com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        Uri uri = Uri.parse(pVar.getWebViewLastLoadUrl());
        boolean z = false;
        if (!((uri == null || uri.getScheme() == null || !uri.getScheme().contains("file")) ? false : true) || component == null) {
            String host = uri != null ? uri.getHost() : "";
            if (!(host != null && (host.contains("ximalaya.com") || "component.xm".equals(host)))) {
                z = true;
            }
        }
        a(pVar, jSONObject, aVar, z);
    }
}
