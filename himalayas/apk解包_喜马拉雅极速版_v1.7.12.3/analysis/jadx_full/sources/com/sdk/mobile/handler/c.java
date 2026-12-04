package com.sdk.mobile.handler;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
final class c<T> implements com.sdk.base.framework.c.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private /* synthetic */ a f3101a;

    c(a aVar) {
        this.f3101a = aVar;
    }

    @Override // com.sdk.base.framework.c.a
    public final void a(int i, int i2, String str) {
        this.f3101a.a(i, i2, str);
    }

    @Override // com.sdk.base.framework.c.a
    public final void a(int i, String str, int i2, T t, String str2) {
        this.f3101a.a(i, str, i2, t, str2);
    }
}
