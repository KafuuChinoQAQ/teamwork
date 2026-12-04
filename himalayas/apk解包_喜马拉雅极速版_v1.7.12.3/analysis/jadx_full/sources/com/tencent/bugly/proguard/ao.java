package com.tencent.bugly.proguard;

/* JADX INFO: loaded from: classes.dex */
public final class ao extends k implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3458a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3459b = "";

    @Override // com.tencent.bugly.proguard.k
    public final void a(StringBuilder sb, int i) {
    }

    @Override // com.tencent.bugly.proguard.k
    public final void a(j jVar) {
        jVar.a(this.f3458a, 0);
        jVar.a(this.f3459b, 1);
    }

    @Override // com.tencent.bugly.proguard.k
    public final void a(i iVar) {
        this.f3458a = iVar.b(0, true);
        this.f3459b = iVar.b(1, true);
    }
}
