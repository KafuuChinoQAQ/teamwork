package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.SparseArray;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ai f4494a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SharedPreferences f137a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ScheduledThreadPoolExecutor f140a = new ScheduledThreadPoolExecutor(1);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SparseArray<ScheduledFuture> f138a = new SparseArray<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Object f139a = new Object();

    public static abstract class a implements Runnable {
        /* JADX INFO: renamed from: a */
        public abstract int mo127a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        a f4495a;

        public b(a aVar) {
            this.f4495a = aVar;
        }

        void a() {
        }

        void b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a();
            this.f4495a.run();
            b();
        }
    }

    private ai(Context context) {
        this.f137a = context.getSharedPreferences("mipush_extra", 0);
    }

    public static ai a(Context context) {
        if (f4494a == null) {
            synchronized (ai.class) {
                if (f4494a == null) {
                    f4494a = new ai(context);
                }
            }
        }
        return f4494a;
    }

    private static String a(int i) {
        return "last_job_time" + i;
    }

    private ScheduledFuture a(a aVar) {
        ScheduledFuture scheduledFuture;
        synchronized (this.f139a) {
            scheduledFuture = this.f138a.get(aVar.mo127a());
        }
        return scheduledFuture;
    }

    public void a(Runnable runnable) {
        a(runnable, 0);
    }

    public void a(Runnable runnable, int i) {
        this.f140a.schedule(runnable, i, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m97a(int i) {
        synchronized (this.f139a) {
            ScheduledFuture scheduledFuture = this.f138a.get(i);
            if (scheduledFuture == null) {
                return false;
            }
            this.f138a.remove(i);
            return scheduledFuture.cancel(false);
        }
    }

    public boolean a(a aVar, int i) {
        return a(aVar, i, 0);
    }

    public boolean a(a aVar, int i, int i2) {
        if (aVar == null || a(aVar) != null) {
            return false;
        }
        String strA = a(aVar.mo127a());
        aj ajVar = new aj(this, aVar, strA);
        long jAbs = Math.abs(System.currentTimeMillis() - this.f137a.getLong(strA, 0L)) / 1000;
        if (jAbs < i - i2) {
            i2 = (int) (((long) i) - jAbs);
        }
        ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = this.f140a.scheduleAtFixedRate(ajVar, i2, i, TimeUnit.SECONDS);
        synchronized (this.f139a) {
            this.f138a.put(aVar.mo127a(), scheduledFutureScheduleAtFixedRate);
        }
        return true;
    }

    public boolean b(a aVar, int i) {
        if (aVar == null || a(aVar) != null) {
            return false;
        }
        ScheduledFuture<?> scheduledFutureSchedule = this.f140a.schedule(new ak(this, aVar), i, TimeUnit.SECONDS);
        synchronized (this.f139a) {
            this.f138a.put(aVar.mo127a(), scheduledFutureSchedule);
        }
        return true;
    }
}
