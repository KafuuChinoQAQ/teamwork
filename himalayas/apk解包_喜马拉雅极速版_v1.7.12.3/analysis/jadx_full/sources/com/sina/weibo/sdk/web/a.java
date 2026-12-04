package com.sina.weibo.sdk.web;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private String aYh;
    private int code = -2;

    private a() {
    }

    public int getCode() {
        return this.code;
    }

    public String AU() {
        return this.aYh;
    }

    public static a cN(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        a aVar = new a();
        try {
            JSONObject jSONObject = new JSONObject(str);
            aVar.code = jSONObject.optInt("code", -2);
            aVar.aYh = jSONObject.optString("data", "");
        } catch (JSONException unused) {
        }
        return aVar;
    }
}
