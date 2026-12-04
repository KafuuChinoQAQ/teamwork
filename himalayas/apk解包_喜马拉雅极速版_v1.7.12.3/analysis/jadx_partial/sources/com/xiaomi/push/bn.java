package com.xiaomi.push;

/* JADX INFO: loaded from: classes.dex */
class bn extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bk f4531a;

    bn(bk bkVar) {
        this.f4531a = bkVar;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public int mo127a() {
        return 10053;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f4531a.f173a != null) {
            this.f4531a.f173a.b(this.f4531a.f170a);
            this.f4531a.b("delete_time");
        }
    }
}
