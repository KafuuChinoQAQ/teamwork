package com.tencent.smtt.sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class WebViewDatabase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WebViewDatabase f3671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f3672b;

    protected WebViewDatabase(Context context) {
        this.f3672b = context;
    }

    private static synchronized WebViewDatabase a(Context context) {
        if (f3671a == null) {
            f3671a = new WebViewDatabase(context);
        }
        return f3671a;
    }

    public static WebViewDatabase getInstance(Context context) {
        return a(context);
    }

    public void clearFormData() {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.WebViewDatabase.getInstance(this.f3672b).clearFormData();
        } else {
            caVarA.c().g(this.f3672b);
        }
    }

    public void clearHttpAuthUsernamePassword() {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.WebViewDatabase.getInstance(this.f3672b).clearHttpAuthUsernamePassword();
        } else {
            caVarA.c().e(this.f3672b);
        }
    }

    @Deprecated
    public void clearUsernamePassword() {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.WebViewDatabase.getInstance(this.f3672b).clearUsernamePassword();
        } else {
            caVarA.c().c(this.f3672b);
        }
    }

    public boolean hasFormData() {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.WebViewDatabase.getInstance(this.f3672b).hasFormData() : caVarA.c().f(this.f3672b);
    }

    public boolean hasHttpAuthUsernamePassword() {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.WebViewDatabase.getInstance(this.f3672b).hasHttpAuthUsernamePassword() : caVarA.c().d(this.f3672b);
    }

    @Deprecated
    public boolean hasUsernamePassword() {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.WebViewDatabase.getInstance(this.f3672b).hasUsernamePassword() : caVarA.c().b(this.f3672b);
    }
}
