package com.tencent.smtt.utils;

import android.widget.Toast;

/* JADX INFO: loaded from: classes.dex */
class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f3844a;

    f(e eVar) {
        this.f3844a = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Toast.makeText(this.f3844a.f3843b, "下载成功", 0).show();
        this.f3844a.c.setVisibility(4);
        this.f3844a.f.a(this.f3844a.d, this.f3844a.f3842a, this.f3844a.f3843b, d.c);
    }
}
