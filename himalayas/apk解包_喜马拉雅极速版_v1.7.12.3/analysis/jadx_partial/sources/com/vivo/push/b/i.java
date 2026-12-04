package com.vivo.push.b;

/* JADX INFO: loaded from: classes.dex */
public final class i extends com.vivo.push.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4252a;

    public i() {
        super(2013);
    }

    public i(String str) {
        this();
        this.f4252a = str;
    }

    @Override // com.vivo.push.y
    protected final void c(com.vivo.push.a aVar) {
        aVar.a("MsgArriveCommand.MSG_TAG", this.f4252a);
    }

    @Override // com.vivo.push.y
    protected final void d(com.vivo.push.a aVar) {
        this.f4252a = aVar.a("MsgArriveCommand.MSG_TAG");
    }
}
