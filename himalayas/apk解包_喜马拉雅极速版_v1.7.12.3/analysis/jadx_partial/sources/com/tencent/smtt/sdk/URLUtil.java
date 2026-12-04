package com.tencent.smtt.sdk;

/* JADX INFO: loaded from: classes.dex */
public final class URLUtil {
    public static String composeSearchUrl(String str, String str2, String str3) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.URLUtil.composeSearchUrl(str, str2, str3) : caVarA.c().a(str, str2, str3);
    }

    public static byte[] decode(byte[] bArr) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.URLUtil.decode(bArr) : caVarA.c().a(bArr);
    }

    public static final String guessFileName(String str, String str2, String str3) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.URLUtil.guessFileName(str, str2, str3) : caVarA.c().b(str, str2, str3);
    }

    public static String guessUrl(String str) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.URLUtil.guessUrl(str) : caVarA.c().m(str);
    }

    public static boolean isAboutUrl(String str) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.URLUtil.isAboutUrl(str) : caVarA.c().q(str);
    }

    public static boolean isAssetUrl(String str) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.URLUtil.isAssetUrl(str) : caVarA.c().n(str);
    }

    public static boolean isContentUrl(String str) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.URLUtil.isContentUrl(str) : caVarA.c().w(str);
    }

    @Deprecated
    public static boolean isCookielessProxyUrl(String str) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.URLUtil.isCookielessProxyUrl(str) : caVarA.c().o(str);
    }

    public static boolean isDataUrl(String str) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.URLUtil.isDataUrl(str) : caVarA.c().r(str);
    }

    public static boolean isFileUrl(String str) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.URLUtil.isFileUrl(str) : caVarA.c().p(str);
    }

    public static boolean isHttpUrl(String str) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.URLUtil.isHttpUrl(str) : caVarA.c().t(str);
    }

    public static boolean isHttpsUrl(String str) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.URLUtil.isHttpsUrl(str) : caVarA.c().u(str);
    }

    public static boolean isJavaScriptUrl(String str) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.URLUtil.isJavaScriptUrl(str) : caVarA.c().s(str);
    }

    public static boolean isNetworkUrl(String str) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.URLUtil.isNetworkUrl(str) : caVarA.c().v(str);
    }

    public static boolean isValidUrl(String str) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.URLUtil.isValidUrl(str) : caVarA.c().x(str);
    }

    public static String stripAnchor(String str) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.URLUtil.stripAnchor(str) : caVarA.c().y(str);
    }
}
