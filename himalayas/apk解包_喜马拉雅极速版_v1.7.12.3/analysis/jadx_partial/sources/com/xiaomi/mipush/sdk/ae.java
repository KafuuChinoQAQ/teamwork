package com.xiaomi.mipush.sdk;

/* JADX INFO: loaded from: classes.dex */
final class ae implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f4420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f4421b;

    ae(String str, String str2) {
        this.f4420a = str;
        this.f4421b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        MiPushClient.initialize(MiPushClient.sContext, this.f4420a, this.f4421b, null);
    }
}
