package com.ximalaya.ting.android.host.hybrid.providerSdk.k;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.ximalaya.ting.android.hybridview.e.f.a {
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
        boolean zBooleanValue = false;
        if (jSONObject.has("fullscreen")) {
            try {
                Object obj = jSONObject.get("fullscreen");
                if (obj != null && (obj instanceof Integer)) {
                    if (((Integer) obj).intValue() == 1) {
                        zBooleanValue = true;
                    }
                } else if (obj != null && (obj instanceof Boolean)) {
                    zBooleanValue = ((Boolean) obj).booleanValue();
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        String strOptString3 = jSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.KEY, "");
        Intent intent = new Intent();
        intent.setData(Uri.parse(strOptString));
        intent.putExtra("fullscreen", zBooleanValue);
        intent.putExtra(com.ximalaya.ting.android.hybridview.e.a.KEY, strOptString3);
        intent.putExtra("overlay", strOptString2);
        String strOptString4 = jSONObject.optString("direction");
        if (!TextUtils.isEmpty(strOptString4)) {
            intent.putExtra("direction", strOptString4);
        }
        aVar.b(pVar.n(intent));
    }
}
