package com.vivo.push.b;

/* JADX INFO: loaded from: classes.dex */
public class s extends com.vivo.push.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4266b;

    @Override // com.vivo.push.y
    public String toString() {
        return "OnReceiveCommand";
    }

    public s(int i) {
        super(i);
        this.f4265a = null;
        this.f4266b = 0;
    }

    public final String g() {
        return this.f4265a;
    }

    public final int h() {
        return this.f4266b;
    }

    @Override // com.vivo.push.y
    protected void c(com.vivo.push.a aVar) {
        aVar.a("req_id", this.f4265a);
        aVar.a("status_msg_code", this.f4266b);
    }

    @Override // com.vivo.push.y
    protected void d(com.vivo.push.a aVar) {
        this.f4265a = aVar.a("req_id");
        this.f4266b = aVar.b("status_msg_code", this.f4266b);
    }
}
