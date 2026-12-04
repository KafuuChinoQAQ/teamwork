package com.ximalaya.ting.android.xmlogmanager.uploadlog;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import com.ximalaya.ting.android.xmlog.XmLogger;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(21)
public class UploadService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        XmLogger.manualFlushFile();
        return false;
    }
}
