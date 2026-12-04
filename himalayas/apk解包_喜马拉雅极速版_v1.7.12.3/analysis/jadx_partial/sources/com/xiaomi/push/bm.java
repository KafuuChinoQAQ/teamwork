package com.xiaomi.push;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class bm extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bk f4530a;

    bm(bk bkVar) {
        this.f4530a = bkVar;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public int mo127a() {
        return 10054;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.channel.commonutils.logger.b.c("exec== DbSizeControlJob");
        bw.a(this.f4530a.f170a).a(new bp(this.f4530a.c(), new WeakReference(this.f4530a.f170a)));
        this.f4530a.b("check_time");
    }
}
