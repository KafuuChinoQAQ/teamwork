package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import android.text.TextUtils;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class ac {
    private static final CharSequence c = "sony";
    private static final CharSequence d = "amigo";
    private static final CharSequence e = "funtouch";
    private static ExecutorService f = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f2291a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f2292b = false;

    public static String a() {
        if (o()) {
            return p();
        }
        if (e()) {
            return l();
        }
        if (b()) {
            return q();
        }
        if (r()) {
            return s();
        }
        String strM = m();
        if (!TextUtils.isEmpty(strM)) {
            return strM;
        }
        if (g()) {
            return f();
        }
        if (h()) {
            return i();
        }
        if (d()) {
            return c();
        }
        String strJ = j();
        return !TextUtils.isEmpty(strJ) ? strJ : Build.DISPLAY;
    }

    public static boolean b() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    public static String c() {
        return d("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    public static boolean d() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    public static boolean e() {
        if (!f2292b) {
            try {
                if (Class.forName("miui.os.Build") != null) {
                    f2291a = true;
                    f2292b = true;
                    return f2291a;
                }
            } catch (Exception unused) {
            }
            f2292b = true;
        }
        return f2291a;
    }

    public static String f() {
        return d("ro.vivo.os.build.display.id") + "_" + d("ro.vivo.product.version");
    }

    public static boolean g() {
        String strD = d("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(strD) && strD.toLowerCase().contains(e);
    }

    public static boolean h() {
        return !TextUtils.isEmpty(Build.DISPLAY) && Build.DISPLAY.toLowerCase().contains(d);
    }

    public static String i() {
        return Build.DISPLAY + "_" + d("ro.gn.sv.version");
    }

    public static String j() {
        if (!k()) {
            return "";
        }
        return "eui_" + d("ro.letv.release.version") + "_" + Build.DISPLAY;
    }

    public static boolean k() {
        return !TextUtils.isEmpty(d("ro.letv.release.version"));
    }

    public static String l() {
        if (!e()) {
            return "";
        }
        return "miui_" + d("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
    }

    public static String m() {
        String strN = n();
        if (strN == null || !strN.toLowerCase().contains("emotionui")) {
            return "";
        }
        return strN + "_" + Build.DISPLAY;
    }

    public static String n() {
        return d("ro.build.version.emui");
    }

    public static boolean o() {
        return "smartisan".equalsIgnoreCase(Build.MANUFACTURER) || "smartisan".equalsIgnoreCase(Build.BRAND);
    }

    public static String p() {
        if (o()) {
            try {
                return "smartisan_" + d("ro.smartisan.version");
            } catch (Throwable unused) {
            }
        }
        return Build.DISPLAY;
    }

    public static String q() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    public static boolean r() {
        String str = Build.MANUFACTURER;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains("oppo");
    }

    public static String s() {
        if (!r()) {
            return "";
        }
        return "coloros_" + d("ro.build.version.opporom") + "_" + Build.DISPLAY;
    }

    public static boolean t() {
        try {
            return (!TextUtils.isEmpty(Build.BRAND) && Build.BRAND.toLowerCase().startsWith("huawei")) || (!TextUtils.isEmpty(Build.MANUFACTURER) && Build.MANUFACTURER.toLowerCase().startsWith("huawei"));
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = n();
        }
        return (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("emotionui")) || t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String c(String str) throws Throwable {
        String line = "";
        BufferedReader bufferedReader = null;
        try {
            try {
                Process processExec = Runtime.getRuntime().exec("getprop " + str);
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(processExec.getInputStream()), WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
                try {
                    line = bufferedReader2.readLine();
                    processExec.destroy();
                    try {
                        bufferedReader2.close();
                    } catch (IOException e2) {
                        t.c("ToolUtils", "Exception while closing InputStream", e2);
                    }
                    return line;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    t.c("ToolUtils", "Unable to read sysprop " + str, th);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e3) {
                            t.c("ToolUtils", "Exception while closing InputStream", e3);
                        }
                    }
                    return line;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static String d(String str) {
        String str2;
        String strU = "";
        try {
            strU = u();
            if (TextUtils.isEmpty(strU)) {
                FutureTask futureTask = new FutureTask(new a(str));
                f.execute(futureTask);
                str2 = (String) futureTask.get(1L, TimeUnit.SECONDS);
            } else {
                str2 = strU;
            }
        } catch (Throwable unused) {
            str2 = strU;
        }
        return str2 == null ? "" : str2;
    }

    public static class a implements Callable<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2293a;

        public a(String str) {
            this.f2293a = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String call() throws Exception {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strC = ac.c(this.f2293a);
            t.b("RomUtils", "property:" + strC + ",getSystemProperty use time :" + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (!TextUtils.isEmpty(strC)) {
                try {
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        t.d("RomUtils", "SPMultiHelper-getPropertyFromSPMultiHelper:" + strC);
                        com.bytedance.sdk.openadsdk.multipro.d.a.a("rom_info", "rom_property_info", strC);
                    } else {
                        t.d("RomUtils", "SP-getPropertyFromSP:" + strC);
                        ad.a("rom_info", com.bytedance.sdk.openadsdk.core.n.a()).a("rom_property_info", strC);
                    }
                } catch (Throwable unused) {
                }
            }
            return strC;
        }
    }

    private static String u() {
        try {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                String strB = com.bytedance.sdk.openadsdk.multipro.d.a.b("rom_info", "rom_property_info", "");
                t.c("RomUtils", "get Property From SPMultiHelper..." + strB);
                return strB;
            }
            String strB2 = ad.a("rom_info", com.bytedance.sdk.openadsdk.core.n.a()).b("rom_property_info", "");
            t.c("RomUtils", "get Property From SP...=" + strB2);
            return strB2;
        } catch (Throwable unused) {
            return "";
        }
    }
}
