package com.xiaomi.push;

/* JADX INFO: loaded from: classes.dex */
class fl extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fk f4664a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    fl(fk fkVar, String str) {
        super(str);
        this.f4664a = fkVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            this.f4664a.f4663a.m301a();
        } catch (Exception e) {
            this.f4664a.c(9, e);
        }
    }
}
