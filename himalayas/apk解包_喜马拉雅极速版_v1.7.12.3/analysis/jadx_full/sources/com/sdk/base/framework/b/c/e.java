package com.sdk.base.framework.b.c;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: Add missing generic type declarations: [Result] */
/* JADX INFO: loaded from: classes.dex */
final class e<Result> extends FutureTask<Result> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private /* synthetic */ c f2992a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    e(c cVar, Callable callable) {
        super(callable);
        this.f2992a = cVar;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void done() {
        try {
            c.b(this.f2992a, super.get());
        } catch (Exception e) {
            c.b(this.f2992a, null);
            com.sdk.base.framework.b.a.c.b("PriorityAsyncTask", e.getMessage(), this.f2992a.f2990a);
        }
    }
}
