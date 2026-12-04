package com.xiaomi.push;

import android.content.Context;
import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes.dex */
public class gx implements fp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4716a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    fm f459a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    XMPushService f460a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Exception f461a;
    private long e;
    private long f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f458a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f4717b = 0;
    private long c = 0;
    private long d = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f462a = "";

    gx(XMPushService xMPushService) {
        this.e = 0L;
        this.f = 0L;
        this.f460a = xMPushService;
        b();
        int iMyUid = Process.myUid();
        this.f = TrafficStats.getUidRxBytes(iMyUid);
        this.e = TrafficStats.getUidTxBytes(iMyUid);
    }

    private void b() {
        this.f4717b = 0L;
        this.d = 0L;
        this.f458a = 0L;
        this.c = 0L;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (as.b(this.f460a)) {
            this.f458a = jElapsedRealtime;
        }
        if (this.f460a.m534c()) {
            this.c = jElapsedRealtime;
        }
    }

    private synchronized void c() {
        com.xiaomi.channel.commonutils.logger.b.c("stat connpt = " + this.f462a + " netDuration = " + this.f4717b + " ChannelDuration = " + this.d + " channelConnectedTime = " + this.c);
        fc fcVar = new fc();
        fcVar.f358a = (byte) 0;
        fcVar.a(fb.CHANNEL_ONLINE_RATE.a());
        fcVar.a(this.f462a);
        fcVar.d((int) (System.currentTimeMillis() / 1000));
        fcVar.b((int) (this.f4717b / 1000));
        fcVar.c((int) (this.d / 1000));
        gy.m350a().a(fcVar);
        b();
    }

    Exception a() {
        return this.f461a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m349a() {
        if (this.f460a == null) {
            return;
        }
        String strM102a = as.m102a((Context) this.f460a);
        boolean zB = as.b(this.f460a);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f458a > 0) {
            this.f4717b += jElapsedRealtime - this.f458a;
            this.f458a = 0L;
        }
        if (this.c != 0) {
            this.d += jElapsedRealtime - this.c;
            this.c = 0L;
        }
        if (zB) {
            if ((!TextUtils.equals(this.f462a, strM102a) && this.f4717b > com.umeng.commonsdk.proguard.c.d) || this.f4717b > 5400000) {
                c();
            }
            this.f462a = strM102a;
            if (this.f458a == 0) {
                this.f458a = jElapsedRealtime;
            }
            if (this.f460a.m534c()) {
                this.c = jElapsedRealtime;
            }
        }
    }

    @Override // com.xiaomi.push.fp
    public void a(fm fmVar) {
        m349a();
        this.c = SystemClock.elapsedRealtime();
        ha.a(0, fb.CONN_SUCCESS.a(), fmVar.mo308a(), fmVar.a());
    }

    @Override // com.xiaomi.push.fp
    public void a(fm fmVar, int i, Exception exc) {
        if (this.f4716a == 0 && this.f461a == null) {
            this.f4716a = i;
            this.f461a = exc;
            ha.b(fmVar.mo308a(), exc);
        }
        if (i == 22 && this.c != 0) {
            long jM306a = fmVar.m306a() - this.c;
            if (jM306a < 0) {
                jM306a = 0;
            }
            this.d += jM306a + ((long) (fs.b() / 2));
            this.c = 0L;
        }
        m349a();
        int iMyUid = Process.myUid();
        long uidRxBytes = TrafficStats.getUidRxBytes(iMyUid);
        long uidTxBytes = TrafficStats.getUidTxBytes(iMyUid);
        com.xiaomi.channel.commonutils.logger.b.c("Stats rx=" + (uidRxBytes - this.f) + ", tx=" + (uidTxBytes - this.e));
        this.f = uidRxBytes;
        this.e = uidTxBytes;
    }

    @Override // com.xiaomi.push.fp
    public void a(fm fmVar, Exception exc) {
        ha.a(0, fb.CHANNEL_CON_FAIL.a(), 1, fmVar.mo308a(), as.b(this.f460a) ? 1 : 0);
        m349a();
    }

    @Override // com.xiaomi.push.fp
    public void b(fm fmVar) {
        this.f4716a = 0;
        this.f461a = null;
        this.f459a = fmVar;
        this.f462a = as.m102a((Context) this.f460a);
        ha.a(0, fb.CONN_SUCCESS.a());
    }
}
