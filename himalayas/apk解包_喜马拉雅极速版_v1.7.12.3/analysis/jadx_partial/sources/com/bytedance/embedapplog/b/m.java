package com.bytedance.embedapplog.b;

import android.annotation.SuppressLint;
import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class m extends c {
    private final Context e;

    m(Context context) {
        super(true, true);
        this.e = context;
    }

    @Override // com.bytedance.embedapplog.b.c
    @SuppressLint({"MissingPermission"})
    protected boolean q(JSONObject jSONObject) throws JSONException {
        i.a(jSONObject, com.umeng.commonsdk.proguard.e.P, com.bytedance.embedapplog.util.d.c(this.e));
        return true;
    }
}
