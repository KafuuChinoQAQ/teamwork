package com.bytedance.sdk.a.e;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private a aFS;
    private b aFT;

    public enum a {
        DEBUG,
        INFO,
        ERROR,
        OFF
    }

    public interface b {
        void a(String str, String str2);

        void b(String str, String str2);
    }

    private d() {
        this.aFS = a.OFF;
        this.aFT = new com.bytedance.sdk.a.e.a();
    }

    private static class c {
        private static final d aFY = new d();
    }

    public static void a(a aVar) {
        synchronized (d.class) {
            c.aFY.aFS = aVar;
        }
    }

    public static void a(String str, String str2) {
        if (c.aFY.aFS.compareTo(a.ERROR) <= 0) {
            c.aFY.aFT.a(str, str2);
        }
    }

    public static void b(String str, String str2) {
        if (c.aFY.aFS.compareTo(a.DEBUG) <= 0) {
            c.aFY.aFT.b(str, str2);
        }
    }
}
