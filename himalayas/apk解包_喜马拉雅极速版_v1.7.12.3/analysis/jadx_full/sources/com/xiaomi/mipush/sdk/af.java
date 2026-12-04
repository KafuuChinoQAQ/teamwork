package com.xiaomi.mipush.sdk;

import com.xiaomi.push.dm;

/* JADX INFO: loaded from: classes.dex */
final class af implements Runnable {
    af() {
    }

    @Override // java.lang.Runnable
    public void run() {
        dm.a(MiPushClient.sContext);
    }
}
