package com.vivo.push.b;

/* JADX INFO: loaded from: classes.dex */
public final class x extends com.vivo.push.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4273a;

    @Override // com.vivo.push.y
    public final boolean c() {
        return true;
    }

    @Override // com.vivo.push.y
    public final String toString() {
        return "PushModeCommand";
    }

    public x() {
        super(2011);
        this.f4273a = 0;
    }

    public final int d() {
        return this.f4273a;
    }

    public final void a(int i) {
        this.f4273a = i;
    }

    @Override // com.vivo.push.y
    protected final void c(com.vivo.push.a aVar) {
        aVar.a("com.bbk.push.ikey.MODE_TYPE", this.f4273a);
    }

    @Override // com.vivo.push.y
    protected final void d(com.vivo.push.a aVar) {
        this.f4273a = aVar.b("com.bbk.push.ikey.MODE_TYPE", 0);
    }
}
