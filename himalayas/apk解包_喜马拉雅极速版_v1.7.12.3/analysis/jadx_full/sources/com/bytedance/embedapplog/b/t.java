package com.bytedance.embedapplog.b;

import android.content.Context;
import android.telephony.TelephonyManager;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class t extends c {
    private final Context e;

    t(Context context) {
        super(true, false);
        this.e = context;
    }

    @Override // com.bytedance.embedapplog.b.c
    protected boolean q(JSONObject jSONObject) throws JSONException {
        i.a(jSONObject, "sim_region", ((TelephonyManager) this.e.getSystemService("phone")).getSimCountryIso());
        return true;
    }
}
