package com.bytedance.embedapplog.b;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class f extends c {
    private final Context e;

    f(Context context) {
        super(false, false);
        this.e = context;
    }

    @Override // com.bytedance.embedapplog.b.c
    protected boolean q(JSONObject jSONObject) throws JSONException {
        SharedPreferences sharedPreferences = this.e.getSharedPreferences("snssdk_openudid", 0);
        String string = sharedPreferences.getString("clientudid", null);
        if (!i.d(string)) {
            try {
                string = a("clientudid.dat", UUID.randomUUID().toString());
            } catch (Exception unused) {
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("clientudid", string);
            editorEdit.apply();
        }
        jSONObject.put("clientudid", string);
        return true;
    }
}
