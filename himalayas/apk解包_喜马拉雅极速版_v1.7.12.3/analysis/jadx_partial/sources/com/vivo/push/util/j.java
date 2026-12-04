package com.vivo.push.util;

import android.os.Build;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f4368a = y.b("ro.vivo.product.overseas", "no").equals("yes");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f4369b;
    public static final boolean c;
    public static final boolean d;
    public static final boolean e;
    public static final boolean f;
    public static final boolean g;
    public static final boolean h;
    private static Method i;
    private static String j;
    private static String k;
    private static String l;
    private static String m;

    /* JADX WARN: Code duplicated, block: B:13:0x0085 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:15:0x0087 A[Catch: all -> 0x0097, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0008, B:8:0x000c, B:10:0x0053, B:11:0x005a, B:15:0x0087), top: B:24:0x0003, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0093 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:19:0x0095 A[DONT_GENERATE] */
    /* JADX WARN: Instruction removed from duplicated block: B:13:0x0085, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:17:0x0093, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x0095, please report this as an issue */
    public static synchronized String a() {
        String strA;
        String strA2;
        if (j == null && k == null) {
            try {
                Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class, String.class);
                i = declaredMethod;
                declaredMethod.setAccessible(true);
                j = (String) i.invoke(null, "ro.vivo.rom", "@><@");
                k = (String) i.invoke(null, "ro.vivo.rom.version", "@><@");
            } catch (Exception unused) {
                o.b("Device", "getRomCode error");
            }
            o.d("Device", "sRomProperty1 : " + j + " ; sRomProperty2 : " + k);
            strA = a(j);
            if (!TextUtils.isEmpty(strA)) {
                return strA;
            }
            strA2 = a(k);
            if (TextUtils.isEmpty(strA2)) {
                return null;
            }
            return strA2;
        }
        o.d("Device", "sRomProperty1 : " + j + " ; sRomProperty2 : " + k);
        strA = a(j);
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        strA2 = a(k);
        if (TextUtils.isEmpty(strA2)) {
            return strA2;
        }
        return null;
        throw th;
    }

    private static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = Pattern.compile("rom_([\\d]*).?([\\d]*)", 2).matcher(str);
        if (!matcher.find()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(matcher.group(1));
        sb.append(TextUtils.isEmpty(matcher.group(2)) ? com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT : matcher.group(2).substring(0, 1));
        return sb.toString();
    }

    private static boolean b(String str) {
        String strB = y.b("ro.vivo.rom", "");
        String strB2 = y.b("ro.vivo.rom.version", "");
        o.d("Device", "ro.vivo.rom = " + strB + " ; ro.vivo.rom.version = " + strB2);
        if (strB == null || !strB.contains(str)) {
            return strB2 != null && strB2.contains(str);
        }
        return true;
    }

    public static boolean b() {
        if (TextUtils.isEmpty(Build.MANUFACTURER)) {
            o.d("Device", "Build.MANUFACTURER is null");
            return false;
        }
        o.d("Device", "Build.MANUFACTURER is " + Build.MANUFACTURER);
        return Build.MANUFACTURER.toLowerCase().contains("bbk") || Build.MANUFACTURER.toLowerCase().startsWith("vivo");
    }

    public static boolean c() {
        if (TextUtils.isEmpty(Build.MANUFACTURER)) {
            o.d("Device", "Build.MANUFACTURER is null");
            return false;
        }
        o.d("Device", "Build.MANUFACTURER is " + Build.MANUFACTURER);
        return Build.MANUFACTURER.toLowerCase().contains("oppo");
    }

    static {
        String strB;
        if (Build.VERSION.SDK_INT >= 26) {
            strB = y.b("ro.product.country.region", "N");
        } else {
            strB = y.b("ro.product.customize.bbk", "N");
        }
        f4369b = strB;
        c = "RU".equals(f4369b);
        d = "IN".equals(f4369b);
        e = b("rom_1.0");
        f = b("rom_2.0");
        g = b("rom_2.5");
        h = b("rom_3.0");
        j = null;
        k = null;
        l = "";
        m = "";
    }
}
