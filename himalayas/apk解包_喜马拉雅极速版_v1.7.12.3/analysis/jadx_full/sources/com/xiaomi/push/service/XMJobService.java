package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.xiaomi.push.ew;

/* JADX INFO: loaded from: classes.dex */
public class XMJobService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Service f4834a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private IBinder f829a = null;

    @TargetApi(21)
    static class a extends JobService {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Binder f4835a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private Handler f830a;

        /* JADX INFO: renamed from: com.xiaomi.push.service.XMJobService$a$a, reason: collision with other inner class name */
        private static class HandlerC0182a extends Handler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            JobService f4836a;

            HandlerC0182a(JobService jobService) {
                super(jobService.getMainLooper());
                this.f4836a = jobService;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 1) {
                    return;
                }
                JobParameters jobParameters = (JobParameters) message.obj;
                com.xiaomi.channel.commonutils.logger.b.m17a("Job finished " + jobParameters.getJobId());
                this.f4836a.jobFinished(jobParameters, false);
                if (jobParameters.getJobId() == 1) {
                    ew.a(false);
                }
            }
        }

        a(Service service) {
            this.f4835a = null;
            this.f4835a = (Binder) com.xiaomi.push.at.a(this, "onBind", new Intent());
            com.xiaomi.push.at.a(this, "attachBaseContext", service);
        }

        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            com.xiaomi.channel.commonutils.logger.b.m17a("Job started " + jobParameters.getJobId());
            Intent intent = new Intent(this, (Class<?>) XMPushService.class);
            intent.setAction("com.xiaomi.push.timer");
            intent.setPackage(getPackageName());
            startService(intent);
            if (this.f830a == null) {
                this.f830a = new HandlerC0182a(this);
            }
            Handler handler = this.f830a;
            handler.sendMessage(Message.obtain(handler, 1, jobParameters));
            return true;
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            com.xiaomi.channel.commonutils.logger.b.m17a("Job stop " + jobParameters.getJobId());
            return false;
        }
    }

    static Service a() {
        return f4834a;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        IBinder iBinder = this.f829a;
        return iBinder != null ? iBinder : new Binder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 21) {
            this.f829a = new a(this).f4835a;
        }
        f4834a = this;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        f4834a = null;
    }
}
