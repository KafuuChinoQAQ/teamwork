package com.ss.android.a.a.d;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static long d(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return 0L;
        }
        try {
            return Long.valueOf(jSONObject.optString(str)).longValue();
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }
}
