package com.vivo.push.b;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class c extends com.vivo.push.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4250b;
    private long c;
    private int d;
    private int e;
    private String f;

    @Override // com.vivo.push.y
    public String toString() {
        return "BaseAppCommand";
    }

    public c(int i, String str, String str2) {
        super(i);
        this.c = -1L;
        this.d = -1;
        this.f4249a = str;
        this.f4250b = str2;
    }

    public final int f() {
        return this.e;
    }

    public final void a(int i) {
        this.e = i;
    }

    public final void g() {
        this.f = null;
    }

    public final String h() {
        return this.f4249a;
    }

    public final void b(String str) {
        this.f4249a = str;
    }

    @Override // com.vivo.push.y
    protected void c(com.vivo.push.a aVar) {
        aVar.a("req_id", this.f4249a);
        aVar.a("package_name", this.f4250b);
        aVar.a("sdk_version", 270L);
        aVar.a("PUSH_APP_STATUS", this.d);
        if (TextUtils.isEmpty(this.f)) {
            return;
        }
        aVar.a("BaseAppCommand.EXTRA__HYBRIDVERSION", this.f);
    }

    @Override // com.vivo.push.y
    protected void d(com.vivo.push.a aVar) {
        this.f4249a = aVar.a("req_id");
        this.f4250b = aVar.a("package_name");
        this.c = aVar.b("sdk_version", 0L);
        this.d = aVar.b("PUSH_APP_STATUS", 0);
        this.f = aVar.a("BaseAppCommand.EXTRA__HYBRIDVERSION");
    }
}
