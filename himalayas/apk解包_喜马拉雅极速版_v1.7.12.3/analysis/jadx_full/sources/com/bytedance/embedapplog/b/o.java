package com.bytedance.embedapplog.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class o extends c {
    private final Context e;

    o(Context context) {
        super(false, false);
        this.e = context;
    }

    @Override // com.bytedance.embedapplog.b.c
    protected boolean q(JSONObject jSONObject) throws JSONException {
        String string;
        String string2;
        try {
            string = Settings.Secure.getString(this.e.getContentResolver(), "android_id");
        } catch (Exception e) {
            com.bytedance.embedapplog.util.h.c("", e);
            string = null;
        }
        if (!i.d(string) || "9774d56d682e549c".equals(string)) {
            SharedPreferences sharedPreferences = this.e.getSharedPreferences("snssdk_openudid", 0);
            string2 = sharedPreferences.getString("openudid", null);
            if (!i.d(string2)) {
                String string3 = new BigInteger(64, new SecureRandom()).toString(16);
                if (string3.charAt(0) == '-') {
                    string3 = string3.substring(1);
                }
                int length = 13 - string3.length();
                if (length > 0) {
                    StringBuilder sb = new StringBuilder();
                    while (length > 0) {
                        sb.append('F');
                        length--;
                    }
                    sb.append(string3);
                    string3 = sb.toString();
                }
                string2 = a("openudid.dat", string3);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString("openudid", string2);
                editorEdit.apply();
            }
        } else {
            string2 = string;
        }
        jSONObject.put("openudid", string2);
        return true;
    }
}
