package com.bytedance.embed_device_register;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f1182a;
    private static DrLogWriter aDd;

    static {
        a(2);
        a(new DrLogWriter.a());
    }

    public static void a(DrLogWriter drLogWriter) {
        aDd = drLogWriter;
    }

    public static void a(int i) {
        f1182a = i;
    }

    public static void a(String str, String str2) {
        a(str, str2, null);
    }

    public static void a(String str, String str2, Throwable th) {
        DrLogWriter drLogWriter = aDd;
        if (drLogWriter == null || f1182a > 3) {
            return;
        }
        drLogWriter.logD(str, str2, th);
    }

    public static void b(String str, String str2, Throwable th) {
        DrLogWriter drLogWriter = aDd;
        if (drLogWriter == null || f1182a > 6) {
            return;
        }
        drLogWriter.logE(str, str2, th);
    }
}
