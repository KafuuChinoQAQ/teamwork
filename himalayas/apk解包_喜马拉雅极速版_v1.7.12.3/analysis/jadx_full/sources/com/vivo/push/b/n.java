package com.vivo.push.b;

/* JADX INFO: loaded from: classes.dex */
public final class n extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4259b;
    private boolean c;

    @Override // com.vivo.push.b.s, com.vivo.push.y
    public final String toString() {
        return "OnLogCommand";
    }

    public n() {
        super(7);
        this.f4259b = 0;
        this.c = false;
    }

    public final String d() {
        return this.f4258a;
    }

    public final void b(String str) {
        this.f4258a = str;
    }

    public final int e() {
        return this.f4259b;
    }

    public final void a(int i) {
        this.f4259b = i;
    }

    public final boolean f() {
        return this.c;
    }

    public final void a(boolean z) {
        this.c = z;
    }

    @Override // com.vivo.push.b.s, com.vivo.push.y
    protected final void c(com.vivo.push.a aVar) {
        super.c(aVar);
        aVar.a("content", this.f4258a);
        aVar.a("log_level", this.f4259b);
        aVar.a("is_server_log", this.c);
    }

    @Override // com.vivo.push.b.s, com.vivo.push.y
    protected final void d(com.vivo.push.a aVar) {
        super.d(aVar);
        this.f4258a = aVar.a("content");
        this.f4259b = aVar.b("log_level", 0);
        this.c = aVar.d("is_server_log");
    }
}
