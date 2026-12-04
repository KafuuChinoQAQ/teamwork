package com.tencent.smtt.sdk;

import android.os.HandlerThread;

/* JADX INFO: loaded from: classes.dex */
class ap extends HandlerThread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ap f3721a;

    public ap(String str) {
        super(str);
    }

    public static synchronized ap a() {
        if (f3721a == null) {
            f3721a = new ap("TbsHandlerThread");
            f3721a.start();
        }
        return f3721a;
    }
}
