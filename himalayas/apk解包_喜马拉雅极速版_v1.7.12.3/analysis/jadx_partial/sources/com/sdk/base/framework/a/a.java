package com.sdk.base.framework.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class a implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f2972b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f2973a;
    private Context c;

    static {
        a.class.getSimpleName();
    }

    private a() {
    }

    public static a a() {
        if (f2972b == null) {
            synchronized (a.class) {
                if (f2972b == null) {
                    f2972b = new a();
                }
            }
        }
        return f2972b;
    }

    public final void a(Context context) {
        this.c = context;
        this.f2973a = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        System.out.println("----" + th);
        com.sdk.base.framework.g.g.a.a();
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f2973a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
