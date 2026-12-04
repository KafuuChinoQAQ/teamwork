package com.tencent.smtt.utils;

import android.widget.Toast;

/* JADX INFO: loaded from: classes.dex */
class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f3847a;

    h(e eVar) {
        this.f3847a = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Toast.makeText(this.f3847a.f3843b, "下载失败，请检查网络", 0).show();
    }
}
