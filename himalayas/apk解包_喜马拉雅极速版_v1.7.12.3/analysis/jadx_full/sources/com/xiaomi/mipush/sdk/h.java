package com.xiaomi.mipush.sdk;

import com.xiaomi.push.hl;

/* JADX INFO: loaded from: classes.dex */
class h extends com.xiaomi.push.service.ag.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f4453a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    h(g gVar, int i, String str) {
        super(i, str);
        this.f4453a = gVar;
    }

    @Override // com.xiaomi.push.service.ag.a
    protected void a() {
        boolean zA = com.xiaomi.push.service.ag.a(this.f4453a.f90a).a(hl.AggregatePushSwitch.a(), true);
        if (this.f4453a.f93a != zA) {
            this.f4453a.f93a = zA;
            j.b(this.f4453a.f90a);
        }
    }
}
