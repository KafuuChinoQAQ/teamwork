package com.xiaomi.mipush.sdk;

/* JADX INFO: loaded from: classes.dex */
class am implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ MiTinyDataClient.a.C0181a f4425a;

    am(MiTinyDataClient.a.C0181a c0181a) {
        this.f4425a = c0181a;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f4425a.f50a.size() != 0) {
            this.f4425a.b();
        } else if (this.f4425a.f51a != null) {
            this.f4425a.f51a.cancel(false);
            this.f4425a.f51a = null;
        }
    }
}
