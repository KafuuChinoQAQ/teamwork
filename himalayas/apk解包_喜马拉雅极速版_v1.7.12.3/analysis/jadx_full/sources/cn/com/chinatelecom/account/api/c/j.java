package cn.com.chinatelecom.account.api.c;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class j {
    public static String a() {
        return a(80003, "无网络连接");
    }

    public static String a(int i, String str) {
        return a(i, str, null);
    }

    public static String a(int i, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", i);
            jSONObject.put("msg", str);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("reqId", str2);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    public static String b() {
        return a(80001, "请求网络异常");
    }

    public static String c() {
        return a(80000, "请求超时");
    }

    public static String d() {
        return a(80004, "移动网络未开启");
    }

    public static String e() {
        return a(80103, "请先初始化SDK");
    }

    public static String f() {
        return a(80800, "WIFI切换超时");
    }

    public static String g() {
        return a(80102, "预登录异常");
    }
}
