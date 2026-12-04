package com.cmic.sso.sdk.auth;

import android.os.Bundle;
import android.util.Log;
import com.cmic.sso.sdk.utils.g;
import com.ximalaya.ting.android.xmtrace.model.Event;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class c {
    public static JSONObject a(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("resultCode", str);
            jSONObject.put("resultDesc", str2);
        } catch (JSONException e) {
            Log.e("AuthnResult", "JSONException", e);
        }
        return jSONObject;
    }

    static JSONObject a(String str, String str2, Bundle bundle, JSONObject jSONObject) {
        String str3;
        String str4;
        String str5;
        JSONObject jSONObject2 = new JSONObject();
        try {
            int iIntValue = Integer.valueOf(bundle.getString("authtype", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT)).intValue();
            int i = bundle.getInt("networkType");
            switch (iIntValue) {
                case 2:
                    str3 = "7";
                    str4 = "短信验证码";
                    break;
                case 3:
                    if (i != 3) {
                        str4 = "网关鉴权";
                        str3 = "2";
                    } else {
                        str4 = "WIFI下网关鉴权";
                        str3 = "1";
                    }
                    break;
                case 4:
                    str3 = Event.VALUE_TYPE_SOURCE_MODULE;
                    str4 = "短信上行";
                    break;
                default:
                    str3 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                    str4 = "其他";
                    break;
            }
            jSONObject2.put("resultCode", str);
            jSONObject2.put("authType", str3 + "");
            jSONObject2.put("authTypeDes", str4);
            if ("103000".equals(str)) {
                if (1 == bundle.getInt("logintype", 0)) {
                    jSONObject2.put("openId", bundle.getString("openId"));
                }
                str5 = "token";
                str2 = jSONObject.optString("token");
            } else {
                str5 = "resultDesc";
            }
            jSONObject2.put(str5, str2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        g.b("AuthnResult", "返回参数:" + jSONObject2.toString());
        return jSONObject2;
    }
}
