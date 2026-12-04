package com.vivo.push;

/* JADX INFO: loaded from: classes.dex */
final class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f4357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ p f4358b;

    u(p pVar, String str) {
        this.f4358b = pVar;
        this.f4357a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p.a aVarC = this.f4358b.c(this.f4357a);
        if (aVarC != null) {
            aVarC.a(1003, new Object[0]);
        }
    }
}
