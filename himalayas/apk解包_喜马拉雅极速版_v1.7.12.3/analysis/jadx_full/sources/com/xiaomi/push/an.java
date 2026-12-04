package com.xiaomi.push;

/* JADX INFO: loaded from: classes.dex */
class an implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ al.b f4502a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ al f147a;

    an(al alVar, al.b bVar) {
        this.f147a = alVar;
        this.f4502a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f147a.a(this.f4502a);
    }
}
