package com.xiaomi.push;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.SystemClock;
import com.xiaomi.push.service.XMJobService;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(21)
public class ey implements ew.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    JobScheduler f4644a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    Context f351a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f352a = false;

    ey(Context context) {
        this.f351a = context;
        this.f4644a = (JobScheduler) context.getSystemService("jobscheduler");
    }

    @Override // com.xiaomi.push.ew.a
    /* JADX INFO: renamed from: a */
    public void mo287a() {
        this.f352a = false;
        this.f4644a.cancel(1);
    }

    void a(long j) {
        JobInfo.Builder builder = new JobInfo.Builder(1, new ComponentName(this.f351a.getPackageName(), XMJobService.class.getName()));
        builder.setMinimumLatency(j);
        builder.setOverrideDeadline(j);
        builder.setRequiredNetworkType(1);
        builder.setPersisted(false);
        com.xiaomi.channel.commonutils.logger.b.c("schedule Job = " + builder.build().getId() + " in " + j);
        this.f4644a.schedule(builder.build());
    }

    @Override // com.xiaomi.push.ew.a
    public void a(boolean z) {
        if (z || this.f352a) {
            long jB = fs.b();
            if (z) {
                mo287a();
                jB -= SystemClock.elapsedRealtime() % jB;
            }
            this.f352a = true;
            a(jB);
        }
    }

    @Override // com.xiaomi.push.ew.a
    /* JADX INFO: renamed from: a */
    public boolean mo286a() {
        return this.f352a;
    }
}
