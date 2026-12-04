package com.chuanglan.shanyan_sdk.c;

import android.content.Context;
import android.content.Intent;
import com.chuanglan.shanyan_sdk.view.ShanYanOneKeyActivity;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static String a(String str) {
        try {
            return new JSONObject(str).optString("msg");
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static void a(Context context, String str, String str2, String str3, String str4, String str5, boolean z, long j, long j2, long j3) {
        Intent intent = new Intent(context, (Class<?>) ShanYanOneKeyActivity.class);
        intent.putExtra("accessCode", str);
        intent.putExtra("number", str2);
        intent.putExtra("gwAuth", str3);
        intent.putExtra("operatorAppId", str4);
        intent.putExtra("operatorAppKey", str5);
        intent.putExtra("isFinish", z);
        intent.putExtra("time", j);
        intent.putExtra("stepTime", j2);
        intent.putExtra("beginTime", j3);
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    public static String p(JSONObject jSONObject) {
        if (jSONObject == null) {
            return "";
        }
        try {
            return jSONObject.has("resultDesc") ? jSONObject.optString("resultDesc") : jSONObject.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return jSONObject.toString();
        }
    }

    public static String v(JSONObject jSONObject) {
        String str;
        if (jSONObject == null) {
            return "";
        }
        try {
            if (jSONObject.has("resultDesc")) {
                str = "resultDesc";
            } else {
                if (!jSONObject.has("desc")) {
                    return jSONObject.toString();
                }
                str = "desc";
            }
            return jSONObject.optString(str);
        } catch (Exception e) {
            e.printStackTrace();
            return jSONObject.toString();
        }
    }
}
