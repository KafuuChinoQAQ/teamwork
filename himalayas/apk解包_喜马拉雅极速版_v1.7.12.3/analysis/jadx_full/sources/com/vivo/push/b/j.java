package com.vivo.push.b;

import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public final class j extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4254b;
    private String c;

    @Override // com.vivo.push.b.s, com.vivo.push.y
    public final String toString() {
        return "OnBindCommand";
    }

    public j(int i) {
        super(i);
    }

    public final String d() {
        return this.f4253a;
    }

    public final String e() {
        return this.c;
    }

    @Override // com.vivo.push.b.s, com.vivo.push.y
    protected final void c(com.vivo.push.a aVar) {
        super.c(aVar);
        aVar.a(Constants.APP_ID, this.f4253a);
        aVar.a("client_id", this.f4254b);
        aVar.a("client_token", this.c);
    }

    @Override // com.vivo.push.b.s, com.vivo.push.y
    protected final void d(com.vivo.push.a aVar) {
        super.d(aVar);
        this.f4253a = aVar.a(Constants.APP_ID);
        this.f4254b = aVar.a("client_id");
        this.c = aVar.a("client_token");
    }
}
