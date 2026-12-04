package com.ximalaya.ting.android.hybridview.e.f;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f extends a {
    @Override // com.ximalaya.ting.android.hybridview.e.f.a
    protected void e(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        boolean zEquals = "_blank".equals(jSONObject.optString("target", ""));
        String strOptString = jSONObject.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, "");
        String strOptString2 = jSONObject.optString("overlay", "");
        Uri uri = Uri.parse(strOptString);
        String scheme = uri.getScheme();
        String host = uri.getHost();
        if (!zEquals && ("http".equals(scheme) || "https".equals(scheme) || "component.xm".equals(host))) {
            pVar.kq(strOptString);
            aVar.b(z.ajq());
            return;
        }
        int iOptInt = jSONObject.optInt("fullscreen", 0);
        String strOptString3 = jSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.KEY, "");
        Intent intent = new Intent();
        intent.setData(Uri.parse(strOptString));
        intent.putExtra("fullscreen", iOptInt == 1);
        intent.putExtra(com.ximalaya.ting.android.hybridview.e.a.KEY, strOptString3);
        intent.putExtra("overlay", strOptString2);
        String strOptString4 = jSONObject.optString("direction");
        if (!TextUtils.isEmpty(strOptString4)) {
            intent.putExtra("direction", strOptString4);
        }
        aVar.b(pVar.n(intent));
    }
}
