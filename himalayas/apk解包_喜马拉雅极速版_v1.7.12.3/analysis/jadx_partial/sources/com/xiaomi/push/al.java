package com.xiaomi.push;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4498a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Handler f142a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f143a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile b f144a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile boolean f145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f4499b;

    private class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private final LinkedBlockingQueue<b> f146a;

        public a() {
            super("PackageProcessor");
            this.f146a = new LinkedBlockingQueue<>();
        }

        private void a(int i, b bVar) {
            al.this.f142a.sendMessage(al.this.f142a.obtainMessage(i, bVar));
        }

        public void a(b bVar) {
            try {
                this.f146a.add(bVar);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            long j = al.this.f4498a > 0 ? al.this.f4498a : Long.MAX_VALUE;
            while (!al.this.f145a) {
                try {
                    b bVarPoll = this.f146a.poll(j, TimeUnit.SECONDS);
                    al.this.f144a = bVarPoll;
                    if (bVarPoll != null) {
                        a(0, bVarPoll);
                        bVarPoll.b();
                        a(1, bVarPoll);
                    } else if (al.this.f4498a > 0) {
                        al.this.a();
                    }
                } catch (InterruptedException e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                }
            }
        }
    }

    public static abstract class b {
        public void a() {
        }

        public abstract void b();

        /* JADX INFO: renamed from: c */
        public void mo192c() {
        }
    }

    public al() {
        this(false);
    }

    public al(boolean z) {
        this(z, 0);
    }

    public al(boolean z, int i) {
        this.f142a = null;
        this.f145a = false;
        this.f4498a = 0;
        this.f142a = new am(this, Looper.getMainLooper());
        this.f4499b = z;
        this.f4498a = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a() {
        this.f143a = null;
        this.f145a = true;
    }

    public synchronized void a(b bVar) {
        if (this.f143a == null) {
            this.f143a = new a();
            this.f143a.setDaemon(this.f4499b);
            this.f145a = false;
            this.f143a.start();
        }
        this.f143a.a(bVar);
    }

    public void a(b bVar, long j) {
        this.f142a.postDelayed(new an(this, bVar), j);
    }
}
