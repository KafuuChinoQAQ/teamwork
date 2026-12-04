package com.xiaomi.push;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
class ex implements ew.a {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Context f350a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private PendingIntent f349a = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile long f4643a = 0;

    public ex(Context context) {
        this.f350a = null;
        this.f350a = context;
    }

    private void a(AlarmManager alarmManager, long j, PendingIntent pendingIntent) {
        try {
            AlarmManager.class.getMethod("setExact", Integer.TYPE, Long.TYPE, PendingIntent.class).invoke(alarmManager, 0, Long.valueOf(j), pendingIntent);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    long a() {
        return fs.b();
    }

    @Override // com.xiaomi.push.ew.a
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo287a() {
        if (this.f349a != null) {
            try {
                ((AlarmManager) this.f350a.getSystemService("alarm")).cancel(this.f349a);
            } catch (Exception unused) {
            } finally {
                this.f349a = null;
                com.xiaomi.channel.commonutils.logger.b.c("unregister timer");
                this.f4643a = 0L;
            }
        }
        this.f4643a = 0L;
    }

    public void a(Intent intent, long j) {
        AlarmManager alarmManager = (AlarmManager) this.f350a.getSystemService("alarm");
        this.f349a = PendingIntent.getBroadcast(this.f350a, 0, intent, 0);
        if (Build.VERSION.SDK_INT >= 23) {
            at.a(alarmManager, "setExactAndAllowWhileIdle", 0, Long.valueOf(j), this.f349a);
        } else if (Build.VERSION.SDK_INT >= 19) {
            a(alarmManager, j, this.f349a);
        } else {
            alarmManager.set(0, j, this.f349a);
        }
        com.xiaomi.channel.commonutils.logger.b.c("register timer " + j);
    }

    @Override // com.xiaomi.push.ew.a
    public void a(boolean z) {
        long jA = a();
        if (z || this.f4643a != 0) {
            if (z) {
                mo287a();
            }
            if (!z && this.f4643a != 0) {
                this.f4643a += jA;
                if (this.f4643a < System.currentTimeMillis()) {
                }
                Intent intent = new Intent(com.xiaomi.push.service.ap.o);
                intent.setPackage(this.f350a.getPackageName());
                a(intent, this.f4643a);
            }
            jA -= SystemClock.elapsedRealtime() % jA;
            this.f4643a = System.currentTimeMillis() + jA;
            Intent intent2 = new Intent(com.xiaomi.push.service.ap.o);
            intent2.setPackage(this.f350a.getPackageName());
            a(intent2, this.f4643a);
        }
    }

    @Override // com.xiaomi.push.ew.a
    /* JADX INFO: renamed from: a */
    public boolean mo286a() {
        return this.f4643a != 0;
    }
}
