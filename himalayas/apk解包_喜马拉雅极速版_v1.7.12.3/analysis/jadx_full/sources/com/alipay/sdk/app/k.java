package com.alipay.sdk.app;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f1145a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f1146b;

    public static void a(String str) {
        f1146b = str;
    }

    public static String a() {
        return f1146b;
    }

    public static boolean b() {
        return f1145a;
    }

    public static void a(boolean z) {
        f1145a = z;
    }

    public static String c() {
        l lVarFe = l.fe(l.CANCELED.a());
        return a(lVarFe.a(), lVarFe.b(), "");
    }

    public static String d() {
        l lVarFe = l.fe(l.DOUBLE_REQUEST.a());
        return a(lVarFe.a(), lVarFe.b(), "");
    }

    public static String e() {
        l lVarFe = l.fe(l.PARAMS_ERROR.a());
        return a(lVarFe.a(), lVarFe.b(), "");
    }

    public static String a(int i, String str, String str2) {
        return "resultStatus={" + i + "};memo={" + str + "};result={" + str2 + "}";
    }
}
