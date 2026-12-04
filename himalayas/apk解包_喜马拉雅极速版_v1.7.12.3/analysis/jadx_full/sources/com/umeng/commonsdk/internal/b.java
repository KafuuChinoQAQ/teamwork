package com.umeng.commonsdk.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f4017b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4018a;
    private c c;

    private b(Context context) {
        this.f4018a = context;
        this.c = new c(context);
    }

    public static synchronized b a(Context context) {
        if (f4017b == null) {
            f4017b = new b(context.getApplicationContext());
        }
        return f4017b;
    }

    public c a() {
        return this.c;
    }
}
