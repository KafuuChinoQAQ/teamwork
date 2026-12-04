package com.tencent.smtt.sdk;

import android.content.ContentResolver;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class WebIconDatabase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WebIconDatabase f3659a;

    @Deprecated
    public interface a {
        void a(String str, Bitmap bitmap);
    }

    private WebIconDatabase() {
    }

    private static synchronized WebIconDatabase a() {
        if (f3659a == null) {
            f3659a = new WebIconDatabase();
        }
        return f3659a;
    }

    public static WebIconDatabase getInstance() {
        return a();
    }

    public void bulkRequestIconForPageUrl(ContentResolver contentResolver, String str, a aVar) {
    }

    public void close() {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.WebIconDatabase.getInstance().close();
        } else {
            caVarA.c().m();
        }
    }

    public void open(String str) {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.WebIconDatabase.getInstance().open(str);
        } else {
            caVarA.c().b(str);
        }
    }

    public void releaseIconForPageUrl(String str) {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.WebIconDatabase.getInstance().releaseIconForPageUrl(str);
        } else {
            caVarA.c().d(str);
        }
    }

    public void removeAllIcons() {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.WebIconDatabase.getInstance().removeAllIcons();
        } else {
            caVarA.c().l();
        }
    }

    public void requestIconForPageUrl(String str, a aVar) {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.WebIconDatabase.getInstance().requestIconForPageUrl(str, new bq(this, aVar));
        } else {
            caVarA.c().a(str, new bp(this, aVar));
        }
    }

    public void retainIconForPageUrl(String str) {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.WebIconDatabase.getInstance().retainIconForPageUrl(str);
        } else {
            caVarA.c().c(str);
        }
    }
}
