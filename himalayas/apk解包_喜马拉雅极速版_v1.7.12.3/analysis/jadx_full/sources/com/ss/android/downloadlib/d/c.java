package com.ss.android.downloadlib.d;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static String a(String str, long j, int i, String str2, boolean z, JSONObject jSONObject, String str3, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("extra", str);
            jSONObject3.put("ext_value", j);
            jSONObject3.put("position", i);
            jSONObject3.put("log_extra", str2);
            jSONObject3.put("is_enable_backdialog", z);
            if (jSONObject != null) {
                jSONObject3.put("extra_json", jSONObject.toString());
            }
            if (!TextUtils.isEmpty(str3)) {
                jSONObject3.put("notification_jump_url", str3);
            }
            if (jSONObject2 != null) {
                jSONObject3.put("download_settings_json", jSONObject2.toString());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject3.toString();
    }

    public static com.ss.android.downloadlib.a.c.b n(com.ss.android.socialbase.downloader.f.c cVar) {
        long jD;
        long jD2;
        String strY = cVar.y();
        String strOptString = "";
        long j = 0;
        boolean zOptBoolean = false;
        try {
            if (TextUtils.isEmpty(strY)) {
                jD2 = 0;
            } else {
                JSONObject jSONObject = new JSONObject(strY);
                jD = h.d(jSONObject, "extra");
                try {
                    strOptString = jSONObject.optString("log_extra");
                    zOptBoolean = jSONObject.optBoolean("is_enable_backdialog");
                    j = jD;
                    jD2 = h.d(jSONObject, "ext_value");
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    j = jD;
                    jD2 = 0;
                }
            }
        } catch (Exception e2) {
            e = e2;
            jD = 0;
        }
        return new com.ss.android.downloadlib.a.c.b.a().S(j).dO(strOptString).bN(zOptBoolean).T(jD2).Cx();
    }
}
