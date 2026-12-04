package okhttp3.internal.c;

/* JADX INFO: loaded from: classes2.dex */
public final class f {
    public static boolean oO(String str) {
        return str.equals("POST") || str.equals("PATCH") || str.equals("PUT") || str.equals("DELETE") || str.equals("MOVE");
    }

    public static boolean oP(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT");
    }

    public static boolean oQ(String str) {
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    public static boolean oR(String str) {
        return str.equals("PROPFIND");
    }

    public static boolean oS(String str) {
        return !str.equals("PROPFIND");
    }
}
