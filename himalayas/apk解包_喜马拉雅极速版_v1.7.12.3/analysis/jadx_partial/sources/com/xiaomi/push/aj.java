package com.xiaomi.push;

/* JADX INFO: loaded from: classes.dex */
class aj extends ai.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ai f4496a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f141a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    aj(ai aiVar, ai.a aVar, String str) {
        super(aVar);
        this.f4496a = aiVar;
        this.f141a = str;
    }

    @Override // com.xiaomi.push.ai.b
    void a() {
        super.a();
    }

    @Override // com.xiaomi.push.ai.b
    void b() {
        this.f4496a.f137a.edit().putLong(this.f141a, System.currentTimeMillis()).commit();
    }
}
