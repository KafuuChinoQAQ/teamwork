package com.vivo.push.b;

/* JADX INFO: loaded from: classes.dex */
public final class k extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4256b;

    @Override // com.vivo.push.b.s, com.vivo.push.y
    public final String toString() {
        return "OnChangePushStatusCommand";
    }

    public k() {
        super(12);
        this.f4255a = -1;
        this.f4256b = -1;
    }

    public final int d() {
        return this.f4255a;
    }

    public final int e() {
        return this.f4256b;
    }

    @Override // com.vivo.push.b.s, com.vivo.push.y
    protected final void c(com.vivo.push.a aVar) {
        super.c(aVar);
        aVar.a("OnChangePushStatus.EXTRA_REQ_SERVICE_STATUS", this.f4255a);
        aVar.a("OnChangePushStatus.EXTRA_REQ_RECEIVER_STATUS", this.f4256b);
    }

    @Override // com.vivo.push.b.s, com.vivo.push.y
    protected final void d(com.vivo.push.a aVar) {
        super.d(aVar);
        this.f4255a = aVar.b("OnChangePushStatus.EXTRA_REQ_SERVICE_STATUS", this.f4255a);
        this.f4256b = aVar.b("OnChangePushStatus.EXTRA_REQ_RECEIVER_STATUS", this.f4256b);
    }
}
