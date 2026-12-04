package com.ximalaya.ting.android.host.hybrid.providerSdk.p;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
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
        String strOptString = jSONObject.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
        if (TextUtils.isEmpty(strOptString)) {
            aVar.b(z.g(-1L, "params error"));
            return;
        }
        try {
            pVar.getActivityContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)));
            aVar.b(z.ajq());
        } catch (Exception e) {
            e.printStackTrace();
            aVar.b(z.g(-1L, "open browser fail"));
        }
    }
}
