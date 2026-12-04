package com.cmic.sso.sdk.utils;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f2763b;
    private static String c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f2762a = u.a();
    private static long d = 0;

    private static int a(String str) {
        String strB;
        if (TextUtils.isEmpty(c)) {
            strB = q.b("pre_sim_key", "");
            c = strB;
        } else {
            strB = c;
        }
        if (TextUtils.isEmpty(strB)) {
            return 0;
        }
        return strB.equals(str) ? 1 : 2;
    }

    public static String a(Context context) {
        if (!TextUtils.isEmpty(f2763b)) {
            return f2763b;
        }
        String strB = q.b("phonescripcache", "");
        if (TextUtils.isEmpty(strB)) {
            g.a("PhoneScripUtils", "null");
            return null;
        }
        String strB2 = f.b(context, strB);
        f2763b = strB2;
        return strB2;
    }

    public static void a(final Context context, final String str, final long j, final String str2) {
        f2763b = str;
        d = j;
        c = str2;
        if (f2762a || TextUtils.isEmpty(str2)) {
            return;
        }
        w.a(new w.a() { // from class: com.cmic.sso.sdk.utils.m.1
            @Override // com.cmic.sso.sdk.utils.w.a
            protected void a() {
                g.b("PhoneScripUtils", "start save scrip to sp in sub thread");
                m.c(context, str, j, str2);
            }
        });
    }

    public static void a(boolean z) {
        q.a("phonescripcache");
        q.a("phonescripstarttime");
        q.a("pre_sim_key");
        if (z) {
            f2763b = null;
            c = null;
            d = 0L;
        }
    }

    public static boolean a() {
        return f2762a;
    }

    private static boolean a(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        g.b("PhoneScripUtils", j + "");
        g.b("PhoneScripUtils", jCurrentTimeMillis + "");
        return j - jCurrentTimeMillis > 120000;
    }

    public static boolean a(Bundle bundle) {
        int iA = a(bundle.getString(!bundle.getBoolean("keyIsSimKeyICCID", false) ? "imsi" : com.umeng.commonsdk.proguard.e.Y));
        bundle.putString("imsiState", iA + "");
        g.b("PhoneScripUtils", "simState = " + iA);
        if (iA != 1) {
            return false;
        }
        if (f2762a) {
            g.b("PhoneScripUtils", "phone is root");
            a(false);
        }
        return b();
    }

    private static boolean b() {
        g.b("PhoneScripUtils", f2763b + " " + c + " " + d);
        if (TextUtils.isEmpty(f2763b)) {
            return !TextUtils.isEmpty(q.b("phonescripcache", "")) && a(q.b("phonescripstarttime", 0L));
        }
        return a(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, String str, long j, String str2) {
        String strA = f.a(context, str);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        q.a("phonescripcache", strA);
        q.a("phonescripstarttime", j);
        q.a("pre_sim_key", str2);
    }
}
