package com.pgl.a.a;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f2946a = 255;

    public static String a() {
        int i = f2946a;
        if (i == 0) {
            return "https://bds.snssdk.com";
        }
        switch (i) {
            case 2:
                return "https://bds-sg.byteoversea.com";
            case 3:
                return "https://bds-va.byteoversea.com";
            default:
                return "";
        }
    }

    public static synchronized void a(int i) {
        f2946a = i;
    }

    public static String b() {
        int i = f2946a;
        if (i == 0) {
            return "https://sdfp.snssdk.com";
        }
        switch (i) {
            case 2:
                return "https://sdfp-sg.byteoversea.com";
            case 3:
                return "https://sdfp-va.byteoversea.com";
            default:
                return "";
        }
    }
}
