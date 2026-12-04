package com.vivo.push.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class v extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f4272b;

    public v(int i) {
        super(i);
    }

    public final long f() {
        return this.f4272b;
    }

    public final String i() {
        return this.f4271a;
    }

    @Override // com.vivo.push.b.s, com.vivo.push.y
    protected void c(com.vivo.push.a aVar) {
        super.c(aVar);
        aVar.a("OnVerifyCallBackCommand.EXTRA_SECURITY_CONTENT", this.f4271a);
        aVar.a("notify_id", this.f4272b);
    }

    @Override // com.vivo.push.b.s, com.vivo.push.y
    protected void d(com.vivo.push.a aVar) {
        super.d(aVar);
        this.f4271a = aVar.a("OnVerifyCallBackCommand.EXTRA_SECURITY_CONTENT");
        this.f4272b = aVar.b("notify_id", -1L);
    }
}
