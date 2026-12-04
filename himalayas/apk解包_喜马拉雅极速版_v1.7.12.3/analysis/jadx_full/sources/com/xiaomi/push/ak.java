package com.xiaomi.push;

/* JADX INFO: loaded from: classes.dex */
class ak extends ai.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ai f4497a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ak(ai aiVar, ai.a aVar) {
        super(aVar);
        this.f4497a = aiVar;
    }

    @Override // com.xiaomi.push.ai.b
    void b() {
        synchronized (this.f4497a.f139a) {
            this.f4497a.f138a.remove(this.f4495a.mo127a());
        }
    }
}
