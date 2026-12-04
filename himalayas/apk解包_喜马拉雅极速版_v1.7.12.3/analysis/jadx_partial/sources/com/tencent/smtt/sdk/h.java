package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
final class h extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f3795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f3796b;
    final /* synthetic */ ValueCallback c;

    h(Context context, String str, ValueCallback valueCallback) {
        this.f3795a = context;
        this.f3796b = str;
        this.c = valueCallback;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        ca caVarA = ca.a();
        caVarA.a(this.f3795a);
        new Handler(Looper.getMainLooper()).post(new i(this, caVarA.b() ? caVarA.c().a(this.f3795a, this.f3796b) : false));
    }
}
