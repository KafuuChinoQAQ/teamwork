package com.vivo.push.c;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f4288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ List f4289b;
    final /* synthetic */ List c;
    final /* synthetic */ String d;
    final /* synthetic */ h e;

    j(h hVar, int i, List list, List list2, String str) {
        this.e = hVar;
        this.f4288a = i;
        this.f4289b = list;
        this.c = list2;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.f4277b.onDelAlias(this.e.f4386a, this.f4288a, this.f4289b, this.c, this.d);
    }
}
