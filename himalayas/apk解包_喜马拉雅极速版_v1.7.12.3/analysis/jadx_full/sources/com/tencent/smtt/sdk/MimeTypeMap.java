package com.tencent.smtt.sdk;

/* JADX INFO: loaded from: classes.dex */
public class MimeTypeMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static MimeTypeMap f3597a;

    private MimeTypeMap() {
    }

    public static String getFileExtensionFromUrl(String str) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.MimeTypeMap.getFileExtensionFromUrl(str) : caVarA.c().h(str);
    }

    public static synchronized MimeTypeMap getSingleton() {
        if (f3597a == null) {
            f3597a = new MimeTypeMap();
        }
        return f3597a;
    }

    public String getExtensionFromMimeType(String str) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.MimeTypeMap.getSingleton().getExtensionFromMimeType(str) : caVarA.c().l(str);
    }

    public String getMimeTypeFromExtension(String str) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.MimeTypeMap.getSingleton().getMimeTypeFromExtension(str) : caVarA.c().j(str);
    }

    public boolean hasExtension(String str) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.MimeTypeMap.getSingleton().hasExtension(str) : caVarA.c().k(str);
    }

    public boolean hasMimeType(String str) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.MimeTypeMap.getSingleton().hasMimeType(str) : caVarA.c().i(str);
    }
}
