package com.bytedance.embedapplog.b;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class a extends c {
    private final h aEb;
    private final Context e;

    a(Context context, h hVar) {
        super(true, false);
        this.e = context;
        this.aEb = hVar;
    }

    @Override // com.bytedance.embedapplog.b.c
    protected boolean q(JSONObject jSONObject) throws JSONException {
        if (!TextUtils.isEmpty(this.aEb.M())) {
            jSONObject.put("ab_client", this.aEb.M());
        }
        if (!TextUtils.isEmpty(this.aEb.w())) {
            if (com.bytedance.embedapplog.util.h.f1236b) {
                com.bytedance.embedapplog.util.h.a("init config has abversion:" + this.aEb.w(), null);
            }
            jSONObject.put("ab_version", this.aEb.w());
        }
        if (!TextUtils.isEmpty(this.aEb.N())) {
            jSONObject.put("ab_group", this.aEb.N());
        }
        if (TextUtils.isEmpty(this.aEb.O())) {
            return true;
        }
        jSONObject.put("ab_feature", this.aEb.O());
        return true;
    }
}
