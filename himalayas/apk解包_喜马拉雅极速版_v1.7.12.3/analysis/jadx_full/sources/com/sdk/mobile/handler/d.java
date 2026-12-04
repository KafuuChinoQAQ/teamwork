package com.sdk.mobile.handler;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
final class d<T> implements com.sdk.base.framework.c.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private /* synthetic */ a f3102a;

    d(a aVar) {
        this.f3102a = aVar;
    }

    @Override // com.sdk.base.framework.c.a
    public final void a(int i, int i2, String str) {
        this.f3102a.a(i, i2, str);
    }

    @Override // com.sdk.base.framework.c.a
    public final void a(int i, String str, int i2, T t, String str2) {
        Object obj;
        if (i == 0) {
            String strA = com.sdk.base.framework.g.l.a.a(this.f3102a.d, String.valueOf(t));
            if (strA == null) {
                this.f3102a.a(1, "SDK解密异常", 302001, strA, str2);
                return;
            }
            obj = strA;
        } else {
            obj = t;
        }
        this.f3102a.a(i, str, i2, obj, str2);
    }
}
