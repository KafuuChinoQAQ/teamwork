package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.proguard.e;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.utils.UMUtils;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f4210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4211b;
    private String c;

    private a() {
        this.f4211b = null;
        this.c = null;
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.internal.a$a, reason: collision with other inner class name */
    private static class C0175a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f4212a = new a();

        private C0175a() {
        }
    }

    public static a a(Context context) {
        if (f4210a == null && context != null) {
            f4210a = context.getApplicationContext();
        }
        return C0175a.f4212a;
    }

    public boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(e.al);
    }

    public boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(e.ar);
    }

    public void c(String str) {
        String strSubstring = str.substring(0, str.indexOf(95));
        e(strSubstring);
        d(strSubstring);
    }

    private void d(String str) {
        try {
            this.f4211b = str.replaceAll("&=", " ").replaceAll("&&", " ").replaceAll("==", "/") + "/Android/" + Build.DISPLAY + "/" + Build.MODEL + "/" + Build.VERSION.RELEASE + " " + HelperUtils.getUmengMD5(UMUtils.getAppkey(f4210a));
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f4210a, th);
        }
    }

    private void e(String str) {
        try {
            String str2 = str.split("&&")[0];
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            String[] strArrSplit = str2.split("&=");
            StringBuilder sb = new StringBuilder();
            sb.append(e.ax);
            for (String str3 : strArrSplit) {
                if (!TextUtils.isEmpty(str3)) {
                    String strSubstring = str3.substring(0, 2);
                    if (strSubstring.endsWith("=")) {
                        strSubstring = strSubstring.replace("=", "");
                    }
                    sb.append(strSubstring);
                }
            }
            this.c = sb.toString();
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f4210a, th);
        }
    }

    public String a() {
        return this.c;
    }

    public String b() {
        return this.f4211b;
    }
}
