package com.ss.android.downloadlib.d;

import android.os.Build;
import android.text.TextUtils;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f3200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f3201b;
    private static String c;

    public static boolean a() {
        return a("EMUI");
    }

    public static boolean b() {
        return a("VIVO");
    }

    public static boolean c() {
        return a("OPPO");
    }

    public static String d() throws Throwable {
        if (f3200a == null) {
            a("");
        }
        return f3200a;
    }

    public static boolean a(String str) throws Throwable {
        String str2 = f3201b;
        if (str2 != null) {
            return str2.equals(str);
        }
        String strB = b("ro.miui.ui.version.name");
        c = strB;
        if (!TextUtils.isEmpty(strB)) {
            f3201b = "MIUI";
            f3200a = "com.xiaomi.market";
        } else {
            String strB2 = b("ro.build.version.emui");
            c = strB2;
            if (!TextUtils.isEmpty(strB2)) {
                f3201b = "EMUI";
                f3200a = "com.huawei.appmarket";
            } else {
                String strB3 = b("ro.build.version.opporom");
                c = strB3;
                if (!TextUtils.isEmpty(strB3)) {
                    f3201b = "OPPO";
                    f3200a = "com.oppo.market";
                } else {
                    String strB4 = b("ro.vivo.os.version");
                    c = strB4;
                    if (!TextUtils.isEmpty(strB4)) {
                        f3201b = "VIVO";
                        f3200a = "com.bbk.appstore";
                    } else {
                        String strB5 = b("ro.smartisan.version");
                        c = strB5;
                        if (!TextUtils.isEmpty(strB5)) {
                            f3201b = "SMARTISAN";
                            f3200a = "com.smartisanos.appstore";
                        } else {
                            String strB6 = b("ro.gn.sv.version");
                            c = strB6;
                            if (!TextUtils.isEmpty(strB6)) {
                                f3201b = "QIONEE";
                                f3200a = "com.gionee.aora.market";
                            } else {
                                String strB7 = b("ro.lenovo.lvp.version");
                                c = strB7;
                                if (!TextUtils.isEmpty(strB7)) {
                                    f3201b = "LENOVO";
                                    f3200a = "com.lenovo.leos.appstore";
                                } else if (e().toUpperCase().contains("SAMSUNG")) {
                                    f3201b = "SAMSUNG";
                                    f3200a = "com.sec.android.app.samsungapps";
                                } else if (e().toUpperCase().contains("ZTE")) {
                                    f3201b = "ZTE";
                                    f3200a = "zte.com.market";
                                } else if (e().toLowerCase().contains("NUBIA")) {
                                    f3201b = "NUBIA";
                                    f3200a = "cn.nubia.neostore";
                                } else {
                                    c = Build.DISPLAY;
                                    if (c.toUpperCase().contains("MEIZU")) {
                                        f3201b = "MEIZU";
                                        f3200a = "com.meizu.mstore";
                                    } else {
                                        c = "unknown";
                                        f3201b = Build.MANUFACTURER.toUpperCase();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return f3201b.equals(str);
    }

    public static String b(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                try {
                    bufferedReader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                return line;
            } catch (IOException unused) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException unused2) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static final String e() {
        return Build.MANUFACTURER == null ? "" : Build.MANUFACTURER.trim();
    }
}
