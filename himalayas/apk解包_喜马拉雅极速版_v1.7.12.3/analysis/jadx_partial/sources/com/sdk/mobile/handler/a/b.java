package com.sdk.mobile.handler.a;

import org.json.JSONObject;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
final class b<T> implements com.sdk.base.framework.c.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private /* synthetic */ int f3088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private /* synthetic */ a f3089b;

    b(a aVar, int i) {
        this.f3089b = aVar;
        this.f3088a = i;
    }

    @Override // com.sdk.base.framework.c.a
    public final void a(int i, int i2, String str) {
        this.f3089b.a(i, i2, str);
    }

    @Override // com.sdk.base.framework.c.a
    public final void a(int i, String str, int i2, T t, String str2) {
        com.sdk.base.framework.g.j.b.b(this.f3089b.d);
        if (i == 0) {
            try {
                com.sdk.base.framework.b.a.a.a(this.f3089b.d, this.f3088a, com.sdk.base.framework.b.a.a.a(t, str2));
                t = (T) com.sdk.base.framework.g.l.a.a(this.f3089b.d, String.valueOf(t));
                if (t == null) {
                    this.f3089b.a(1, "SDK解密异常", 302001, t, str2);
                    return;
                }
                JSONObject jSONObject = new JSONObject(String.valueOf(t));
                if (this.f3088a == 1) {
                    jSONObject.remove("fakeMobile");
                    t = (T) jSONObject.toString();
                }
            } catch (Exception e) {
                com.sdk.base.framework.b.a.c.b(a.f3086a, e.toString(), a.f3087b);
            }
        }
        this.f3089b.a(i, str, i2, t, str2);
    }
}
