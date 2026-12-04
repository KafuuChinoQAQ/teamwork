package com.vivo.push.b;

/* JADX INFO: loaded from: classes.dex */
public final class aa extends com.vivo.push.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4245a;

    @Override // com.vivo.push.y
    public final String toString() {
        return "StopServiceCommand";
    }

    public aa(String str) {
        super(2008);
        this.f4245a = str;
    }

    public aa() {
        super(2008);
    }

    @Override // com.vivo.push.y
    protected final void c(com.vivo.push.a aVar) {
        aVar.a("package_name", this.f4245a);
    }

    @Override // com.vivo.push.y
    protected final void d(com.vivo.push.a aVar) {
        this.f4245a = aVar.a("package_name");
    }
}
