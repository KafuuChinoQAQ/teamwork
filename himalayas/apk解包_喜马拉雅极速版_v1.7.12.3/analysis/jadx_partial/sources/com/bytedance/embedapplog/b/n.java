package com.bytedance.embedapplog.b;

import android.content.Context;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class n extends c {
    private final h aEb;
    private final Context e;

    n(Context context, h hVar) {
        super(true, false);
        this.e = context;
        this.aEb = hVar;
    }

    @Override // com.bytedance.embedapplog.b.c
    protected boolean q(JSONObject jSONObject) throws JSONException {
        Map<String, String> mapB = com.bytedance.embed_device_register.b.b(this.e, this.aEb.d());
        if (mapB == null) {
            return false;
        }
        jSONObject.put("oaid", new JSONObject(mapB));
        return true;
    }
}
