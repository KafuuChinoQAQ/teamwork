package com.bytedance.tea.crash.g;

import android.text.TextUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static void a(com.bytedance.tea.crash.c.a aVar, com.bytedance.tea.crash.c.b bVar, com.bytedance.tea.crash.c cVar) {
        if (aVar == null || aVar.a() == null || cVar == null) {
            return;
        }
        JSONObject jSONObjectA = aVar.a();
        long jOptLong = jSONObjectA.optLong("crash_time");
        int iB = b(a("aid"));
        String strA = com.bytedance.tea.crash.h.vx().a();
        if (jOptLong <= 0 || iB <= 0 || TextUtils.isEmpty(strA) || com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(strA) || TextUtils.isEmpty(cVar.a())) {
            return;
        }
        try {
            String str = "android_" + iB + "_" + strA + "_" + jOptLong + "_" + cVar;
            if (bVar != null) {
                JSONObject jSONObjectA2 = bVar.a();
                if (jSONObjectA2 != null) {
                    jSONObjectA2.put("unique_key", str);
                }
            } else {
                jSONObjectA.put("unique_key", str);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static String a(String str) {
        Map<String, Object> mapA;
        if (com.bytedance.tea.crash.h.vv() == null || (mapA = com.bytedance.tea.crash.h.vv().a()) == null) {
            return null;
        }
        Object obj = mapA.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static int b(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            j.h(e);
            return 0;
        }
    }
}
