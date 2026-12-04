package com.cm.base.infoc.base;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.AsyncTask;
import android.os.Build;
import com.cm.base.infoc.e.h;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(21)
public class MyJobService extends JobService {
    private a aKB;

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        h.a("onStartJob");
        this.aKB = new a(this, (byte) 0);
        this.aKB.execute(jobParameters);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        h.a("onStopJob");
        a aVar = this.aKB;
        if (aVar != null) {
            aVar.cancel(true);
        }
        return true;
    }

    class a extends AsyncTask<JobParameters, Void, Void> {
        private a() {
        }

        /* synthetic */ a(MyJobService myJobService, byte b2) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(final JobParameters... jobParametersArr) {
            final c cVarXa = c.xa();
            if (cVarXa.f2504a == null) {
                h.b("初始化失败，关闭jobschedule");
                MyJobService.this.jobFinished(jobParametersArr[0], true);
                return null;
            }
            h.a("jobschedule事件检查缓存数据");
            cVarXa.b(new com.cm.base.infoc.b.b() { // from class: com.cm.base.infoc.base.MyJobService.a.1
                @Override // com.cm.base.infoc.b.b
                public final void a() {
                    h.a("jobschedule执行上报完成");
                    if (Build.VERSION.SDK_INT >= 24) {
                        MyJobService.this.jobFinished(jobParametersArr[0], true);
                        cVarXa.b();
                    } else {
                        MyJobService.this.jobFinished(jobParametersArr[0], false);
                    }
                }
            });
            return null;
        }
    }
}
