package com.bytedance.sdk.openadsdk.core.c;

import android.content.Context;
import com.bytedance.sdk.a.b.h;
import com.bytedance.sdk.openadsdk.g.e;
import com.vivo.push.util.VivoPushException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static void a(Context context, String str, long j) {
        new h(1, "https://i.snssdk.com/api/ad/union/sdk/stats/", a(str, j), null).setRetryPolicy(e.b().fh(VivoPushException.REASON_CODE_ACCESS)).build(e.a(context).d());
    }

    private static JSONObject a(String str, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "over_freq");
            jSONObject.put("rit", str);
            jSONObject.put("ad_sdk_version", "2.8.0.2");
            jSONObject.put(com.ximalaya.ting.android.hybridview.e.a.a.cIf, j);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
