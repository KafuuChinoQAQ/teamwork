package com.bytedance.embedapplog.b;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class g extends c {
    private final h aEb;
    private final Context e;

    g(Context context, h hVar) {
        super(false, false);
        this.e = context;
        this.aEb = hVar;
    }

    @Override // com.bytedance.embedapplog.b.c
    protected boolean q(JSONObject jSONObject) throws JSONException {
        jSONObject.put("sdk_version", 336);
        jSONObject.put("sdk_version_name", "3.3.8-rc.11-embed");
        jSONObject.put("channel", this.aEb.n());
        i.a(jSONObject, "aid", this.aEb.m());
        i.a(jSONObject, "release_build", this.aEb.D());
        i.a(jSONObject, "app_region", this.aEb.q());
        i.a(jSONObject, "app_language", this.aEb.p());
        i.a(jSONObject, "user_agent", this.aEb.uG());
        i.a(jSONObject, "ab_sdk_version", this.aEb.s());
        i.a(jSONObject, "ab_version", this.aEb.w());
        i.a(jSONObject, "aliyun_uuid", this.aEb.a());
        String strO = this.aEb.o();
        if (TextUtils.isEmpty(strO)) {
            strO = com.bytedance.embedapplog.util.c.a(this.e, this.aEb);
        }
        if (!TextUtils.isEmpty(strO)) {
            i.a(jSONObject, "google_aid", strO);
        }
        String strUo = this.aEb.uo();
        if (!TextUtils.isEmpty(strUo)) {
            try {
                jSONObject.put("app_track", new JSONObject(strUo));
            } catch (Throwable th) {
                com.bytedance.embedapplog.util.h.a(th);
            }
        }
        String strR = this.aEb.r();
        if (strR != null && strR.length() > 0) {
            jSONObject.put("custom", new JSONObject(strR));
        }
        i.a(jSONObject, "user_unique_id", this.aEb.t());
        return true;
    }
}
