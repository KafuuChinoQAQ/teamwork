package com.bytedance.tea.crash.a;

import android.os.FileObserver;
import android.os.SystemClock;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class a extends FileObserver {
    private final c aGb;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2355b;
    private volatile boolean c;

    public a(c cVar, String str, int i) {
        super(str, i);
        this.f2355b = 5000;
        this.c = true;
        if (cVar == null || TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("params is not right path is null or ANRManager is null");
        }
        this.aGb = cVar;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i, String str) {
        c cVar;
        if (this.c && i == 8 && !TextUtils.isEmpty(str) && str.contains("trace") && (cVar = this.aGb) != null) {
            this.c = false;
            cVar.a(200, "/data/anr/" + str, 80);
            getClass();
            new C0078a(5000).start();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.tea.crash.a.a$a, reason: collision with other inner class name */
    private final class C0078a extends Thread {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f2356b;

        C0078a(int i) {
            this.f2356b = i;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            SystemClock.sleep(this.f2356b);
            a.this.c = true;
        }
    }
}
