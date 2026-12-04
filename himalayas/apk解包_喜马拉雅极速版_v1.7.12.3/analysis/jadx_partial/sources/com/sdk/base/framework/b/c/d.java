package com.sdk.base.framework.b.c;

import android.os.Process;

/* JADX INFO: Add missing generic type declarations: [Params, Result] */
/* JADX INFO: loaded from: classes.dex */
final class d<Params, Result> extends h<Params, Result> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private /* synthetic */ c f2991b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    d(c cVar) {
        super((byte) 0);
        this.f2991b = cVar;
    }

    @Override // java.util.concurrent.Callable
    public final Result call() {
        this.f2991b.g.set(true);
        Process.setThreadPriority(10);
        c cVar = this.f2991b;
        return (Result) cVar.a(cVar.b(this.f2995a));
    }
}
