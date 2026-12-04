package com.cmcm.cmgame.utils;

import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class v {
    private static final okhttp3.v aPD = okhttp3.v.ot("application/json; charset=utf-8");

    public interface a {
        void a(String str);

        void a(Throwable th);
    }

    public static String b(String str, Map<String, Object> map, String str2) {
        return a(str, map, str2, null);
    }

    public static String a(String str, Map<String, Object> map, String str2, String str3) {
        if (map != null) {
            str = c(map, str);
        }
        Log.d("gamesdk_HttpUtil", "post: url=" + str + " json=" + str2);
        okhttp3.x xVar = new okhttp3.x();
        okhttp3.aa.a aVar = new okhttp3.aa.a();
        if (!TextUtils.isEmpty(str2)) {
            aVar.b(okhttp3.ab.a(aPD, str2));
        }
        if (!TextUtils.isEmpty(str3)) {
            aVar.bA("Authorization", str3);
        }
        okhttp3.ac acVarACb = xVar.g(aVar.ox(str).aDB()).aCb();
        return (acVarACb == null || acVarACb.aDE() == null) ? "" : acVarACb.aDE().string();
    }

    public static void a(String str, String str2, final a aVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Log.d("gamesdk_HttpUtil", "post: url=" + str + "  json:" + str2);
        af.yN().yp().g(new okhttp3.aa.a().ox(str).b(okhttp3.ab.a(aPD, str2)).aDB()).a(new okhttp3.f() { // from class: com.cmcm.cmgame.utils.v.1
            @Override // okhttp3.f
            public void a(okhttp3.e eVar, IOException iOException) {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(iOException);
                }
            }

            @Override // okhttp3.f
            public void a(okhttp3.e eVar, okhttp3.ac acVar) {
                okhttp3.ad adVarADE;
                if (!acVar.isSuccessful()) {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.a(new IOException(acVar.message()));
                    }
                    Log.e("gamesdk_HttpUtil", "failure " + acVar.message());
                    return;
                }
                if (aVar == null || (adVarADE = acVar.aDE()) == null) {
                    return;
                }
                aVar.a(adVarADE.string());
            }
        });
    }

    public static <T> T a(String str, Map<String, Object> map, Class<T> cls) throws IOException {
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("Url can not be null.");
        }
        if (map != null) {
            str = c(map, str);
        }
        Log.d("gamesdk_HttpUtil", "get: " + str);
        okhttp3.ac acVarACb = af.yN().yp().g(new okhttp3.aa.a().ox(str).aDz().bz("Content-Type", "application/json").aDB()).aCb();
        if (!acVarACb.isSuccessful()) {
            throw new RuntimeException("Request failed. Http code = " + acVarACb.aDD());
        }
        okhttp3.ad adVarADE = acVarACb.aDE();
        if (adVarADE == null) {
            return null;
        }
        String strString = adVarADE.string();
        Log.d("gamesdk_HttpUtil", "code:" + acVarACb.aDD() + "  url:" + str + "  responseBody: " + strString);
        if (TextUtils.isEmpty(strString)) {
            return null;
        }
        return (T) new Gson().fromJson(strString, (Class) cls);
    }

    private static String c(Map<String, Object> map, String str) {
        if (map == null || map.isEmpty() || TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("?");
        Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Object> next = it.next();
            Object value = next.getValue();
            sb.append((Object) next.getKey());
            sb.append("=");
            sb.append(value);
            if (it.hasNext()) {
                sb.append("&");
            }
        }
        return sb.toString();
    }
}
