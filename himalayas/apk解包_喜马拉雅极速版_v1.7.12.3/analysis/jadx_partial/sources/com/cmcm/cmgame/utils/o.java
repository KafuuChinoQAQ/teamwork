package com.cmcm.cmgame.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f2623a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f2624b = null;
    private static String c = "";
    private static String d = "";

    public static String a() {
        if (TextUtils.isEmpty(f2623a)) {
            f2623a = a("ro.product.brand", "unknow");
        }
        return f2623a;
    }

    public static String b() {
        if (TextUtils.isEmpty(f2624b)) {
            f2624b = a("ro.product.model", "unknow");
        }
        return f2624b;
    }

    private static String a(String str, String str2) {
        String str3 = SystemProperties.get(str);
        if (TextUtils.isEmpty(str3)) {
            str3 = Build.MODEL;
        }
        return !TextUtils.isEmpty(str3) ? str3 : str2;
    }

    @SuppressLint({"HardwareIds"})
    public static String a(Context context) {
        if (context == null) {
            return "";
        }
        if (TextUtils.isEmpty(d)) {
            try {
                d = Settings.Secure.getString(context.getContentResolver(), "android_id");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return d;
    }

    public static float a(Context context, float f) {
        return TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public static void a(Activity activity) {
        if (Build.VERSION.SDK_INT < 19 || !c(activity)) {
            return;
        }
        activity.getWindow().getDecorView().setSystemUiVisibility(5894);
    }

    private static boolean c(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
        boolean z = identifier > 0 ? resources.getBoolean(identifier) : false;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getMethod("get", String.class).invoke(cls, "qemu.hw.mainkeys");
            if ("1".equals(str)) {
                return false;
            }
            if (com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(str)) {
                return true;
            }
            return z;
        } catch (Exception unused) {
            return z;
        }
    }

    public static int b(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static int c() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static a yL() {
        String str = SystemProperties.get("ro.miui.ui.version.name", "UNKNOWN");
        if (str != null && !"UNKNOWN".equals(str)) {
            return new a("MIUI", str);
        }
        String str2 = SystemProperties.get("ro.build.version.emui", "UNKNOWN");
        if (str2 != null && !"UNKNOWN".equals(str2)) {
            return new a("EMUI", str2);
        }
        String str3 = SystemProperties.get("ro.build.version.opporom", "UNKNOWN");
        if (str3 != null && !"UNKNOWN".equals(str3)) {
            return new a("OPPO", str3);
        }
        String str4 = SystemProperties.get("ro.yunos.version", "UNKNOWN");
        if (str4 != null && !"UNKNOWN".equals(str4)) {
            return new a("YunOS", str4);
        }
        String str5 = SystemProperties.get("ro.vivo.os.build.display.id", "UNKNOWN");
        if (str5 != null && !"UNKNOWN".equals(str5)) {
            return new a("VIVO", str5);
        }
        String str6 = SystemProperties.get("ro.letv.release.version", "UNKNOWN");
        if (str6 != null && !"UNKNOWN".equals(str6)) {
            return new a("letv", str6);
        }
        String str7 = SystemProperties.get("ro.coolpad.ui.theme", "UNKNOWN");
        if (str7 != null && !"UNKNOWN".equals(str7)) {
            return new a("Coolpad", str7);
        }
        String str8 = SystemProperties.get("ro.build.nubia.rom.code", "UNKNOWN");
        if (str8 != null && !"UNKNOWN".equals(str8)) {
            return new a("nubia", str8);
        }
        String str9 = SystemProperties.get("ro.build.display.id", "UNKNOWN");
        if (str9 != null && !"UNKNOWN".equals(str9)) {
            String lowerCase = str9.toLowerCase();
            if (lowerCase.contains("amigo")) {
                return new a("GiONEE", str9);
            }
            if (lowerCase.contains("flyme")) {
                return new a("Flyme", str9);
            }
        }
        String lowerCase2 = "";
        try {
            lowerCase2 = Build.FINGERPRINT.toLowerCase();
            if (lowerCase2.contains("flyme")) {
                return new a("FLYME", str9);
            }
        } catch (Exception unused) {
        }
        if (!lowerCase2.isEmpty()) {
            int iIndexOf = lowerCase2.indexOf("/");
            if (iIndexOf == -1) {
                return new a(str9, "");
            }
            return new a(lowerCase2.substring(0, iIndexOf), SystemProperties.get("ro.build.version.incremental", "UNKNOWN"));
        }
        return new a(str9, "");
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f2626b;

        private a(String str, String str2) {
            this.f2625a = str;
            this.f2626b = str2;
        }

        public String a() {
            return this.f2625a;
        }

        public String b() {
            return this.f2626b;
        }
    }
}
