package com.huawei.hms.support.b;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.c.g;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f2873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f2874b = new Object();

    public static a a() {
        a aVar;
        synchronized (f2874b) {
            if (f2873a == null) {
                f2873a = new a();
            }
            aVar = f2873a;
        }
        return aVar;
    }

    public void a(Context context, String str, Map<String, String> map) {
        if (b()) {
            return;
        }
        String strA = a(map);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        com.a.a.c.a.onEvent(context, str, strA);
    }

    private String a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        } catch (JSONException e) {
            com.huawei.hms.support.log.a.d("HiAnalyticsUtil", "AnalyticsHelper create json exception" + e.getMessage());
        }
        return jSONObject.toString();
    }

    public boolean b() {
        if (g.a()) {
            return false;
        }
        com.huawei.hms.support.log.a.a("HiAnalyticsUtil", "not ChinaROM ");
        return true;
    }
}
