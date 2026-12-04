package com.sdk.mobile.handler.a;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
final class c<T> implements com.sdk.base.framework.c.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private /* synthetic */ String f3090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private /* synthetic */ a f3091b;

    c(a aVar, String str) {
        this.f3091b = aVar;
        this.f3090a = str;
    }

    @Override // com.sdk.base.framework.c.a
    public final void a(int i, int i2, String str) {
        this.f3091b.a(i, i2, str);
    }

    @Override // com.sdk.base.framework.c.a
    public final void a(int i, String str, int i2, T t, String str2) {
        Object obj;
        if (i == 0 && com.sdk.base.framework.b.a.c.a(this.f3090a).booleanValue()) {
            String strA = com.sdk.base.framework.g.l.a.a(this.f3091b.d, String.valueOf(t));
            if (strA == null) {
                this.f3091b.a(1, "SDK解密异常", 302001, strA, str2);
                return;
            }
            obj = strA;
        } else {
            obj = t;
        }
        this.f3091b.a(i, str, i2, obj, str2);
    }
}
