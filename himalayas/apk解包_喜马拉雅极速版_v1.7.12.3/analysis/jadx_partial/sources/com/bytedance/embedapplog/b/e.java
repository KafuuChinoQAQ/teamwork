package com.bytedance.embedapplog.b;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class e extends c {
    private final h aDL;

    e(Context context, h hVar) {
        super(true, false);
        this.aDL = hVar;
    }

    @Override // com.bytedance.embedapplog.b.c
    protected boolean q(JSONObject jSONObject) throws JSONException {
        String strA = com.bytedance.embed_device_register.b.a(this.aDL.d());
        if (TextUtils.isEmpty(strA)) {
            return false;
        }
        jSONObject.put("cdid", strA);
        return true;
    }
}
