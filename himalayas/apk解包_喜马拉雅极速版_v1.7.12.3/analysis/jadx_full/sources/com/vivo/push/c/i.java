package com.vivo.push.c;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f4286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ List f4287b;
    final /* synthetic */ List c;
    final /* synthetic */ String d;
    final /* synthetic */ h e;

    i(h hVar, int i, List list, List list2, String str) {
        this.e = hVar;
        this.f4286a = i;
        this.f4287b = list;
        this.c = list2;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.f4277b.onDelTags(this.e.f4386a, this.f4286a, this.f4287b, this.c, this.d);
    }
}
