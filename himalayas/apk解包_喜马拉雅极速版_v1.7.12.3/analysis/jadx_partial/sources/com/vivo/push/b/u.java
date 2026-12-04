package com.vivo.push.b;

/* JADX INFO: loaded from: classes.dex */
public final class u extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f4269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4270b;

    @Override // com.vivo.push.b.s, com.vivo.push.y
    public final String toString() {
        return "OnUndoMsgCommand";
    }

    public u() {
        super(20);
        this.f4269a = -1L;
    }

    public final long d() {
        return this.f4269a;
    }

    @Override // com.vivo.push.b.v, com.vivo.push.b.s, com.vivo.push.y
    protected final void c(com.vivo.push.a aVar) {
        super.c(aVar);
        aVar.a("undo_msg_v1", this.f4269a);
        aVar.a("undo_msg_type_v1", this.f4270b);
    }

    @Override // com.vivo.push.b.v, com.vivo.push.b.s, com.vivo.push.y
    protected final void d(com.vivo.push.a aVar) {
        super.d(aVar);
        this.f4269a = aVar.b("undo_msg_v1", this.f4269a);
        this.f4270b = aVar.b("undo_msg_type_v1", 0);
    }

    public final String e() {
        long j = this.f4269a;
        if (j != -1) {
            return String.valueOf(j);
        }
        return null;
    }
}
