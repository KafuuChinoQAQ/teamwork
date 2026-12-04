package com.cmcm.cmgame;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import com.cmcm.cmgame.utils.ad;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    private static Runnable aLV;
    private static long c;
    private static long d;
    private static int i;
    public static final m aLW = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f2602b = TimeUnit.MINUTES.toMillis(1);
    private static String e = "";
    private static String f = "";
    private static final Handler g = new Handler(Looper.getMainLooper());

    private m() {
    }

    public static final /* synthetic */ String a(m mVar) {
        return f;
    }

    public static final /* synthetic */ int b(m mVar) {
        return i;
    }

    public static final synchronized void q(MotionEvent motionEvent) {
        a.b.b.c.i(motionEvent, com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT);
        int action = motionEvent.getAction();
        if (action == 0 || action == 2) {
            aLW.c();
        }
    }

    private final void c() {
        if (TextUtils.isEmpty(f)) {
            Log.e("gamesdk_playstat", "missed info " + f);
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = jUptimeMillis - c;
        if (j < f2602b) {
            d += j;
        }
        c = jUptimeMillis;
        if (d < 5000) {
            return;
        }
        g.removeCallbacks(aLV);
        aLV = new b(new a(e, f, (int) (d / ((long) 1000))));
        g.postDelayed(aLV, com.umeng.commonsdk.proguard.c.d);
    }

    static final class b implements Runnable {
        final /* synthetic */ a aLX;

        b(a aVar) {
            this.aLX = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = this.aLX;
            if (TextUtils.equals(m.a(m.aLW), aVar.b())) {
                m mVar = m.aLW;
                m.c = 0L;
                m mVar2 = m.aLW;
                m.d = 0L;
                m mVar3 = m.aLW;
                m.aLV = (Runnable) null;
            }
            Log.i("gamesdk_playstat", "report[" + aVar.b() + "] play time " + aVar.c() + 's');
            new com.cmcm.cmgame.report.d().bq("20191008165935").br(ad.b(aVar.a())).bs(aVar.b()).fI(aVar.c()).yv();
            s.aNW.a(aVar.b(), aVar.c());
            m.i = m.b(m.aLW) + aVar.c();
        }
    }

    public static final synchronized int a() {
        return (int) (((long) i) + (d / ((long) 1000)));
    }

    public static final synchronized void b() {
        Runnable runnable = aLV;
        if (runnable != null) {
            Log.i("gamesdk_playstat", "report now");
            g.removeCallbacks(runnable);
            runnable.run();
        }
    }

    public static final synchronized void a(String str, String str2) {
        Log.i("gamesdk_playstat", "start play " + str2);
        e = str;
        f = str2;
        d = 0L;
        c = 0L;
        i = 0;
    }

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f2604b;
        private int c;

        public a(String str, String str2, int i) {
            this.f2603a = str;
            this.f2604b = str2;
            this.c = i;
        }

        public final String a() {
            return this.f2603a;
        }

        public final String b() {
            return this.f2604b;
        }

        public final int c() {
            return this.c;
        }
    }
}
