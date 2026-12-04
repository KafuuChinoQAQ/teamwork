package com.ss.android.socialbase.appdownloader;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f3221a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f3222b = false;

    public static boolean a() {
        if (!f3222b) {
            try {
                if (Class.forName("miui.os.Build") != null) {
                    f3221a = true;
                }
            } catch (Exception unused) {
            }
            f3222b = true;
        }
        return f3221a;
    }
}
