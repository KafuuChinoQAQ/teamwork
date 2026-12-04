package com.alipay.apmobilesecuritysdk.f;

import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f1099a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Thread f1100b = null;
    private LinkedList<Runnable> c = new LinkedList<>();

    public static b a() {
        return f1099a;
    }

    static /* synthetic */ Thread b(b bVar) {
        bVar.f1100b = null;
        return null;
    }

    public final synchronized void a(Runnable runnable) {
        this.c.add(runnable);
        if (this.f1100b == null) {
            this.f1100b = new Thread(new c(this));
            this.f1100b.start();
        }
    }
}
