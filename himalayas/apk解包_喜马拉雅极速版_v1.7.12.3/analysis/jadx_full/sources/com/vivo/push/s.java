package com.vivo.push;

/* JADX INFO: loaded from: classes.dex */
final class s implements IPushActionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p f4347a;

    s(p pVar) {
        this.f4347a = pVar;
    }

    @Override // com.vivo.push.IPushActionListener
    public final void onStateChanged(int i) {
        if (i == 0) {
            this.f4347a.l = "";
            this.f4347a.k.a("APP_TOKEN", "");
            this.f4347a.u();
            this.f4347a.k.c("APP_TAGS");
            return;
        }
        this.f4347a.l = null;
        this.f4347a.k.c("APP_TOKEN");
    }
}
