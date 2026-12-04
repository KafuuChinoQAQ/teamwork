package com.vivo.push.c;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class ac implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f4278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ List f4279b;
    final /* synthetic */ List c;
    final /* synthetic */ String d;
    final /* synthetic */ ab e;

    ac(ab abVar, int i, List list, List list2, String str) {
        this.e = abVar;
        this.f4278a = i;
        this.f4279b = list;
        this.c = list2;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.f4277b.onSetTags(this.e.f4386a, this.f4278a, this.f4279b, this.c, this.d);
    }
}
