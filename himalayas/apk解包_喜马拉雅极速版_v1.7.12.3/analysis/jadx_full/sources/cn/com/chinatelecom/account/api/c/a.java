package cn.com.chinatelecom.account.api.c;

import android.content.Context;
import android.net.Network;
import android.os.Build;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.CtAuth;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1015a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HashMap<String, String> f1016b = new HashMap<>();

    public static long a(Context context) {
        return c.b(context, "key_difference_time", 0L);
    }

    public static cn.com.chinatelecom.account.api.b.c a(Context context, HttpURLConnection httpURLConnection, boolean z) {
        if (!z) {
            return null;
        }
        cn.com.chinatelecom.account.api.b.c cVar = new cn.com.chinatelecom.account.api.b.c();
        try {
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            List<String> list = headerFields.get(com.umeng.commonsdk.proguard.e.ao);
            if (list != null && list.size() > 0) {
                String str = list.get(0);
                CtAuth.info(f1015a, "request protocol : " + str);
                cVar.f1003b = a(context, str);
            }
            List<String> list2 = headerFields.get("Set-Cookie");
            if (list2 != null && list2.size() > 0) {
                for (int i = 0; i < list2.size(); i++) {
                    String str2 = list2.get(0);
                    if (!TextUtils.isEmpty(str2) && str2.contains("gw_auth")) {
                        cVar.f1002a = a(str2, "gw_auth");
                        break;
                    }
                }
            }
            List<String> list3 = headerFields.get("Log-Level");
            if (list3 != null && !list3.isEmpty()) {
                for (int i2 = 0; i2 < list3.size(); i2++) {
                    String str3 = list3.get(0);
                    if (!TextUtils.isEmpty(str3)) {
                        f.a(context, str3);
                    }
                }
            }
            List<String> list4 = headerFields.get("p-reset");
            if (list4 != null && !list4.isEmpty()) {
                String str4 = list4.get(0);
                if (!TextUtils.isEmpty(str4)) {
                    b(context, str4);
                }
            }
            List<String> list5 = headerFields.get("p-ikgx");
            if (list5 != null && !list5.isEmpty()) {
                String str5 = list5.get(0);
                if (!TextUtils.isEmpty(str5)) {
                    cVar.c = str5;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return cVar;
    }

    public static cn.com.chinatelecom.account.api.b.c a(HttpURLConnection httpURLConnection) {
        cn.com.chinatelecom.account.api.b.c cVar = new cn.com.chinatelecom.account.api.b.c();
        try {
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            List<String> list = headerFields.get("rdt_allow");
            if (list != null && list.size() > 0) {
                cVar.d = list.get(0);
                CtAuth.info(f1015a, "request method : " + cVar.d);
            }
            List<String> list2 = headerFields.get("p-ikgx");
            if (list2 != null && !list2.isEmpty()) {
                String str = list2.get(0);
                if (!TextUtils.isEmpty(str)) {
                    cVar.c = str;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return cVar;
    }

    public static String a(Context context, cn.com.chinatelecom.account.api.b.f fVar, String str, Network network, boolean z, String str2) {
        if (fVar == null || TextUtils.isEmpty(fVar.f1012b)) {
            return j.b();
        }
        if (fVar.f1011a == -1) {
            return fVar.f1012b;
        }
        try {
            JSONObject jSONObject = new JSONObject(fVar.f1012b);
            int iOptInt = jSONObject.optInt("result");
            String strOptString = jSONObject.optString("data");
            if ((iOptInt == 0 || iOptInt == 30002) && !TextUtils.isEmpty(strOptString)) {
                String strA = h.a(strOptString, str);
                if (!TextUtils.isEmpty(strA)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(strA);
                        jSONObject.put("data", jSONObject2);
                        jSONObject2.put("gwAuth", fVar.d);
                    } catch (JSONException e) {
                        e.printStackTrace();
                        jSONObject.put("data", (Object) null);
                    }
                    if (iOptInt != 30002 || !z) {
                        return jSONObject.toString();
                    }
                    JSONObject jSONObject3 = (JSONObject) jSONObject.opt("data");
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("urls");
                    if (jSONArrayOptJSONArray != null) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            arrayList.add(jSONArrayOptJSONArray.getString(i));
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return null;
                    }
                    return a(context, arrayList, str, network, str2);
                }
            } else if (iOptInt == -10009 || iOptInt == -30001) {
                long jOptLong = jSONObject.optLong("timeStamp", -1L);
                if (jOptLong == -1) {
                    d(context);
                } else {
                    a(context, jOptLong);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return fVar.f1012b;
    }

    private static String a(Context context, List<String> list, String str, Network network, String str2) {
        for (int i = 0; i < list.size(); i++) {
            try {
                String str3 = list.get(i);
                if (!TextUtils.isEmpty(str3)) {
                    if (Build.VERSION.SDK_INT < 21) {
                        cn.com.chinatelecom.account.api.b.d.a(context, str3);
                    }
                    String strA = a(context, cn.com.chinatelecom.account.api.b.d.a(context, str3, network, str2), str, network, false, str2);
                    try {
                        if (new JSONObject(strA).optInt("result") == 0) {
                            return strA;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return j.a(80001, "请求网络异常- redirect 30002 ");
    }

    private static String a(String str, String str2) {
        try {
            String[] strArrSplit = str.split(";");
            for (int i = 0; i < strArrSplit.length; i++) {
                if (strArrSplit[i].contains(str2)) {
                    return strArrSplit[i].split("=")[1];
                }
            }
            return "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private static synchronized void a(Context context, int i) {
        try {
            c.a(context, "key_p_a_p_v3.7.0", i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void a(Context context, long j) {
        if (j > 0) {
            c.a(context, "key_difference_time", j - System.currentTimeMillis());
        }
    }

    public static synchronized boolean a(Context context, String str) {
        if (str == null) {
            return false;
        }
        try {
            if (!"http".equals(str.toLowerCase()) && !"https".equals(str.toLowerCase())) {
                return false;
            }
            if ((e(context) == 1 ? "https" : "http").equals(str.toLowerCase())) {
                return false;
            }
            a(context, str.toLowerCase().equals("https") ? 1 : 0);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        throw th;
    }

    private static void b(Context context, String str) {
        c.a(context, "key_p_rset_v3.7.0", str);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized boolean b(Context context) {
        boolean z;
        try {
            z = e(context) == 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return z;
    }

    public static synchronized String c(Context context) {
        return b(context) ? "pe" : "presdk";
    }

    private static void d(Context context) {
        String str = cn.com.chinatelecom.account.api.b.d.a(context, "https://open.e.189.cn/openapi/special/getTimeStamp.do", "", null, null, false, 0, "reqTimestamp", d.a(), false, false).f1012b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject = null;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (jSONObject != null) {
            a(context, jSONObject.optLong("msg", -1L));
        }
    }

    private static synchronized int e(Context context) {
        return c.b(context, "key_p_a_p_v3.7.0", 1);
    }
}
