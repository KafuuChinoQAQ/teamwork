package com.bytedance.embedapplog.b;

import android.content.SharedPreferences;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class r extends c {
    private final h aDL;

    r(h hVar) {
        super(true, false, false);
        this.aDL = hVar;
    }

    @Override // com.bytedance.embedapplog.b.c
    protected boolean q(JSONObject jSONObject) throws JSONException {
        SharedPreferences sharedPreferencesD = this.aDL.d();
        String string = sharedPreferencesD.getString("install_id", null);
        String string2 = sharedPreferencesD.getString("device_id", null);
        String string3 = sharedPreferencesD.getString("ssid", null);
        i.a(jSONObject, "install_id", string);
        i.a(jSONObject, "device_id", string2);
        i.a(jSONObject, "ssid", string3);
        long j = 0;
        long j2 = sharedPreferencesD.getLong("register_time", 0L);
        if ((i.e(string) && i.e(string2)) || j2 == 0) {
            j = j2;
        } else {
            sharedPreferencesD.edit().putLong("register_time", 0L).apply();
        }
        jSONObject.put("register_time", j);
        return true;
    }
}
