package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import com.coloros.mcssdk.mode.Message;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.tencent.smtt.sdk.WebView;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f2298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f2299b;
    private static String c;

    public static String a(int i) {
        switch (i) {
            case 1:
                return "embeded_ad_landingpage";
            case 2:
                return "banner_ad_landingpage";
            case 3:
                return "interaction_landingpage";
            case 4:
                return "splash_ad_landingpage";
            case 5:
                return "fullscreen_interstitial_ad";
            case 6:
                return "draw_ad_landingpage";
            case 7:
                return "rewarded_video_landingpage";
            default:
                return null;
        }
    }

    public static String b(int i) {
        switch (i) {
            case 1:
                return "banner_ad";
            case 2:
                return "interaction";
            case 3:
            case 4:
                return "splash_ad";
            case 5:
            case 6:
            default:
                return "embeded_ad";
            case 7:
                return "rewarded_video";
            case 8:
                return "fullscreen_interstitial_ad";
            case 9:
                return "draw_ad";
        }
    }

    public static boolean a(Context context, String str) {
        Intent intentB;
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (!c(context, str) || (intentB = b(context, str)) == null) {
                return false;
            }
            intentB.putExtra("START_ONLY_FOR_ANDROID", true);
            b.a(context, intentB, null);
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    public static Intent b(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        if (!launchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(268435456);
        return launchIntentForPackage;
    }

    public static boolean c(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean a(Context context, Intent intent) {
        List<ResolveInfo> listQueryIntentActivities;
        return (intent == null || (listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536)) == null || listQueryIntentActivities.size() <= 0) ? false : true;
    }

    public static boolean d(Context context, String str) {
        return (com.bytedance.sdk.openadsdk.core.h.b() == null || com.bytedance.sdk.openadsdk.core.h.b().a()) ? false : true;
    }

    public static boolean e(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Intent intent = new Intent("android.intent.action.DIAL", Uri.parse(WebView.SCHEME_TEL + Uri.encode(str)));
            if (!(context instanceof Activity)) {
                intent.setFlags(268435456);
            }
            b.a(context, intent, null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    public static int a(String str) {
        switch (str) {
            case "embeded_ad":
                return 1;
            case "draw_ad":
                return 6;
            case "banner_ad":
                return 2;
            case "interaction":
                return 3;
            case "splash_ad":
            case "cache_splash_ad":
                return 4;
            case "fullscreen_interstitial_ad":
                return 5;
            case "rewarded_video":
                return 7;
            default:
                return 1;
        }
    }

    public static JSONObject b(String str) {
        if (str != null) {
            try {
                return new JSONObject(str);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static boolean a(com.bytedance.sdk.openadsdk.core.e.k kVar) {
        return kVar != null && c(kVar.M()) == 9;
    }

    public static boolean b(com.bytedance.sdk.openadsdk.core.e.k kVar) {
        if (kVar != null) {
            return c(kVar.M()) == 3 || c(kVar.M()) == 4;
        }
        return false;
    }

    public static boolean c(com.bytedance.sdk.openadsdk.core.e.k kVar) {
        return kVar != null && c(kVar.M()) == 7;
    }

    public static boolean d(com.bytedance.sdk.openadsdk.core.e.k kVar) {
        return kVar != null && c(kVar.M()) == 8;
    }

    public static boolean e(com.bytedance.sdk.openadsdk.core.e.k kVar) {
        return (kVar == null || kVar.L() == null || TextUtils.isEmpty(kVar.L().a())) ? false : true;
    }

    public static String f(com.bytedance.sdk.openadsdk.core.e.k kVar) {
        return e(kVar) ? "deeplink_fail" : "installed";
    }

    public static int c(String str) {
        JSONObject jSONObjectB = b(str);
        if (jSONObjectB != null) {
            return jSONObjectB.optInt("ad_slot_type", 0);
        }
        return 0;
    }

    public static int d(String str) {
        JSONObject jSONObjectB = b(str);
        if (jSONObjectB != null) {
            return jSONObjectB.optInt("rit", 0);
        }
        return 0;
    }

    public static long e(String str) {
        JSONObject jSONObjectB = b(str);
        if (jSONObjectB != null) {
            return jSONObjectB.optLong(Oauth2AccessToken.KEY_UID, 0L);
        }
        return 0L;
    }

    public static int f(String str) {
        JSONObject jSONObjectB = b(str);
        if (jSONObjectB != null) {
            return jSONObjectB.optInt("ut", 0);
        }
        return 0;
    }

    public static double g(String str) {
        JSONObject jSONObjectB = b(str);
        if (jSONObjectB != null) {
            return jSONObjectB.optDouble("pack_time", 0.0d);
        }
        return 0.0d;
    }

    public static String h(String str) {
        JSONObject jSONObjectB = b(str);
        return jSONObjectB != null ? jSONObjectB.optString("req_id", "") : "";
    }

    public static String g(com.bytedance.sdk.openadsdk.core.e.k kVar) {
        if (kVar == null || kVar.K() == null || TextUtils.isEmpty(kVar.K().b())) {
            return null;
        }
        return kVar.K().b();
    }

    public static void a(final com.bytedance.sdk.openadsdk.core.e.k kVar, final View view) {
        new Thread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.ah.1
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObjectB = ah.b(kVar.M());
                if (jSONObjectB != null) {
                    com.bytedance.sdk.openadsdk.core.n.f().a(jSONObjectB.optInt("rit", 0), jSONObjectB.optString("req_id", ""), kVar.J(), ai.b(view.getRootView(), 1048576));
                }
            }
        }).run();
    }

    public static String a() {
        String strConcat;
        try {
            strConcat = System.getProperty("http.agent");
        } catch (Exception unused) {
            strConcat = "unKnow";
        }
        StringBuilder sb = new StringBuilder();
        if (strConcat == null) {
            return "";
        }
        int iLastIndexOf = strConcat.lastIndexOf(";");
        if (iLastIndexOf != -1 && strConcat.length() > iLastIndexOf) {
            int i = iLastIndexOf + 1;
            String strSubstring = strConcat.substring(0, i);
            strConcat = strSubstring.concat(" " + Locale.getDefault().getLanguage() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + Locale.getDefault().getCountry() + ";").concat(strConcat.substring(i));
        }
        int length = strConcat.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = strConcat.charAt(i2);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static String b() {
        return UUID.randomUUID().toString();
    }

    public static String c() {
        try {
            byte[] bArr = new byte[8];
            new SecureRandom().nextBytes(bArr);
            return j.a(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static synchronized String d() {
        if (TextUtils.isEmpty(f2298a) && com.bytedance.sdk.openadsdk.core.n.a() != null) {
            try {
                f2298a = com.bytedance.sdk.openadsdk.core.n.a().getPackageName();
            } catch (Throwable th) {
                t.c("ToolUtils", "ToolUtils getPackageName throws exception :", th);
            }
        }
        return f2298a;
    }

    public static synchronized String e() {
        if (TextUtils.isEmpty(f2299b) && com.bytedance.sdk.openadsdk.core.n.a() != null) {
            try {
                PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.n.a().getPackageManager().getPackageInfo(d(), 0);
                f2299b = String.valueOf(packageInfo.versionCode);
                c = packageInfo.versionName;
            } catch (Throwable th) {
                t.c("ToolUtils", "ToolUtils getVersionCode throws exception :", th);
            }
        }
        return f2299b;
    }

    public static synchronized String f() {
        if (TextUtils.isEmpty(c) && com.bytedance.sdk.openadsdk.core.n.a() != null) {
            try {
                PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.n.a().getPackageManager().getPackageInfo(d(), 0);
                f2299b = String.valueOf(packageInfo.versionCode);
                c = packageInfo.versionName;
            } catch (Throwable th) {
                t.c("ToolUtils", "ToolUtils getVersionName throws exception :", th);
            }
        }
        return c;
    }

    public static String a(Context context) throws Throwable {
        String strB = com.bytedance.sdk.openadsdk.core.d.a(context).b("total_memory", (String) null);
        if (strB != null) {
            return strB;
        }
        String strF = f(context, "MemTotal");
        com.bytedance.sdk.openadsdk.core.d.a(context).a("total_memory", strF);
        return strF;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static String f(Context context, String str) throws Throwable {
        FileReader fileReader;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        String line;
        try {
            try {
                fileReader = new FileReader("/proc/meminfo");
                try {
                    bufferedReader = new BufferedReader(fileReader, Message.MESSAGE_BASE);
                    do {
                        try {
                            line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                        } catch (Throwable th) {
                            th = th;
                            th.printStackTrace();
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused) {
                                }
                            }
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (Exception unused2) {
                                }
                            }
                            return null;
                        }
                    } while (!line.contains(str));
                    if (line == null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception unused3) {
                        }
                        try {
                            fileReader.close();
                        } catch (Exception unused4) {
                        }
                        return null;
                    }
                    String[] strArrSplit = line.split("\\s+");
                    t.b("ToolUtils", "getTotalMemory = " + strArrSplit[1]);
                    String str2 = strArrSplit[1];
                    try {
                        bufferedReader.close();
                    } catch (Exception unused5) {
                    }
                    try {
                        fileReader.close();
                    } catch (Exception unused6) {
                    }
                    return str2;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = null;
                }
            } catch (Throwable th3) {
                th = th3;
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                }
                if (fileReader != null) {
                    throw th;
                }
                fileReader.close();
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            fileReader = null;
            bufferedReader = null;
        }
    }

    public static Map<String, Object> a(long j, com.bytedance.sdk.openadsdk.core.e.k kVar, com.bytedance.sdk.openadsdk.core.video.c.d dVar) {
        HashMap map = new HashMap();
        map.put("video_start_duration", Long.valueOf(j));
        if (kVar != null) {
            if (!TextUtils.isEmpty(kVar.J())) {
                map.put("creative_id", kVar.J());
            }
            com.bytedance.sdk.openadsdk.core.e.r rVarW = kVar.w();
            if (rVarW != null) {
                map.put("video_resolution", rVarW.e());
                map.put("video_size", Long.valueOf(rVarW.c()));
            }
        }
        a(map, dVar);
        return map;
    }

    public static Map<String, Object> a(boolean z, com.bytedance.sdk.openadsdk.core.e.k kVar, long j, long j2, String str) {
        HashMap map = new HashMap();
        map.put("creative_id", kVar.J());
        map.put("load_time", Long.valueOf(j));
        com.bytedance.sdk.openadsdk.core.e.r rVarW = kVar.w();
        if (rVarW != null) {
            map.put("video_size", Long.valueOf(rVarW.c()));
            map.put("video_resolution", rVarW.e());
        }
        if (!z) {
            map.put("error_code", Long.valueOf(j2));
            if (TextUtils.isEmpty(str)) {
                str = "unknown";
            }
            map.put(PushMessageHelper.ERROR_MESSAGE, str);
        }
        return map;
    }

    public static Map<String, Object> b(boolean z, com.bytedance.sdk.openadsdk.core.e.k kVar, long j, long j2, String str) {
        HashMap map = new HashMap();
        map.put("creative_id", kVar.J());
        map.put("load_time", Long.valueOf(j));
        if (!z) {
            map.put("error_code", Long.valueOf(j2));
            if (TextUtils.isEmpty(str)) {
                str = "unknown";
            }
            map.put(PushMessageHelper.ERROR_MESSAGE, str);
        }
        return map;
    }

    public static Map<String, Object> a(com.bytedance.sdk.openadsdk.core.e.k kVar, int i, int i2, com.bytedance.sdk.openadsdk.core.video.c.d dVar) {
        HashMap map = new HashMap();
        map.put("creative_id", kVar.J());
        map.put("error_code", Integer.valueOf(i));
        map.put("extra_error_code", Integer.valueOf(i2));
        com.bytedance.sdk.openadsdk.core.e.r rVarW = kVar.w();
        if (rVarW != null) {
            map.put("video_size", Long.valueOf(rVarW.c()));
            map.put("video_resolution", rVarW.e());
        }
        a(map, dVar);
        return map;
    }

    public static Map<String, Object> a(com.bytedance.sdk.openadsdk.core.e.k kVar, long j, com.bytedance.sdk.openadsdk.core.video.c.d dVar) {
        HashMap map = new HashMap();
        map.put("creative_id", kVar.J());
        map.put("buffers_time", Long.valueOf(j));
        com.bytedance.sdk.openadsdk.core.e.r rVarW = kVar.w();
        if (rVarW != null) {
            map.put("video_size", Long.valueOf(rVarW.c()));
            map.put("video_resolution", rVarW.e());
        }
        a(map, dVar);
        return map;
    }

    private static void a(Map<String, Object> map, com.bytedance.sdk.openadsdk.core.video.c.d dVar) {
        if (map.containsKey("video_resolution") || dVar == null) {
            return;
        }
        try {
            if (dVar.a() != null) {
                map.put("video_resolution", String.format(Locale.getDefault(), "%d×%d", Integer.valueOf(dVar.a().getVideoWidth()), Integer.valueOf(dVar.a().getVideoHeight())));
            }
        } catch (Throwable unused) {
        }
    }

    public static byte[] i(String str) throws IOException {
        if (str == null || str.length() == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(str.getBytes());
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            t.b(e.toString());
            return null;
        } finally {
            try {
                gZIPOutputStream.close();
            } catch (Exception e2) {
                t.b(e2.toString());
            }
        }
    }

    public static boolean j(String str) {
        try {
            return Pattern.compile("[一-龥]").matcher(str).find();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String b(Context context) {
        Locale locale;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                locale = context.getResources().getConfiguration().getLocales().get(0);
            } else {
                locale = Locale.getDefault();
            }
            return locale.getLanguage();
        } catch (Exception e) {
            t.e("ToolUtils", e.toString());
            return "";
        }
    }

    public static int a(com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar, boolean z) {
        if (cVar == null || cVar.t() == null || !cVar.t().g()) {
            return 3;
        }
        return !z ? 1 : 0;
    }

    public static JSONObject a(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject2;
        }
        try {
            try {
                String strA = com.bytedance.sdk.openadsdk.core.a.a();
                String str = 2 + strA + com.bytedance.sdk.openadsdk.core.a.a(jSONObject.toString(), com.bytedance.sdk.openadsdk.core.a.a(strA));
                if (!TextUtils.isEmpty(str)) {
                    jSONObject2.put(Message.MESSAGE, str);
                    jSONObject2.put("cypher", 2);
                } else {
                    jSONObject2.put(Message.MESSAGE, jSONObject.toString());
                    jSONObject2.put("cypher", 0);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            jSONObject2.put(Message.MESSAGE, jSONObject.toString());
            jSONObject2.put("cypher", 0);
        }
        return jSONObject2;
    }

    public static String k(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 17) {
            return str;
        }
        return com.bytedance.sdk.openadsdk.core.a.b(str.substring(17), q(str.substring(1, 17)));
    }

    private static String q(String str) {
        String strA = com.bytedance.sdk.openadsdk.core.a.a(str);
        if (str != null) {
            return strA;
        }
        String strA2 = com.bytedance.sdk.openadsdk.core.b.a();
        return strA2.concat(strA2).substring(8, 24);
    }

    public static JSONObject a(Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                return jSONObject;
            } catch (Exception unused) {
                return jSONObject;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    public static boolean l(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return m(str) || n(str);
    }

    public static boolean m(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.matches("([1-9]|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])(\\.(\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])){3}", str);
    }

    public static boolean n(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return o(str) || p(str);
    }

    public static boolean o(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.matches("^(?:[0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$", str);
    }

    public static boolean p(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.matches("^((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)::((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)$", str);
    }

    public static void a(com.bytedance.sdk.openadsdk.core.e.k kVar, String str) {
        if (kVar != null) {
            try {
                String strB = kVar.B();
                String strB2 = (!TextUtils.isEmpty(strB) || kVar.L() == null || kVar.L().c() != 1 || TextUtils.isEmpty(kVar.L().b())) ? strB : kVar.L().b();
                if (TextUtils.isEmpty(strB2)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.y.a(com.bytedance.sdk.openadsdk.core.n.a(), strB2, kVar, a(str), str, false);
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean h(com.bytedance.sdk.openadsdk.core.e.k kVar) {
        if (kVar == null) {
            return true;
        }
        switch (com.bytedance.sdk.openadsdk.core.n.h().c(d(kVar.M()))) {
            case 1:
                return w.d(com.bytedance.sdk.openadsdk.core.n.a());
            case 2:
                return w.e(com.bytedance.sdk.openadsdk.core.n.a()) || w.d(com.bytedance.sdk.openadsdk.core.n.a());
            case 3:
                return false;
            case 4:
                return true;
            default:
                return true;
        }
    }
}
