package com.vivo.push.c;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class ad implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f4280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ List f4281b;
    final /* synthetic */ List c;
    final /* synthetic */ String d;
    final /* synthetic */ ab e;

    ad(ab abVar, int i, List list, List list2, String str) {
        this.e = abVar;
        this.f4280a = i;
        this.f4281b = list;
        this.c = list2;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.f4277b.onSetAlias(this.e.f4386a, this.f4280a, this.f4281b, this.c, this.d);
    }
}
