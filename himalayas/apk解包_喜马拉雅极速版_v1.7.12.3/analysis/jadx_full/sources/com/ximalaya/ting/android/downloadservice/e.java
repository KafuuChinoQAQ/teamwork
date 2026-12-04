package com.ximalaya.ting.android.downloadservice;

import android.os.Handler;
import com.ximalaya.ting.android.downloadservice.base.BaseDownloadTask;
import com.ximalaya.ting.android.downloadservice.base.IDownloadCallback;
import com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private final Executor mResponsePoster;

    public e(final Handler handler) {
        this.mResponsePoster = new Executor() { // from class: com.ximalaya.ting.android.downloadservice.e.1
            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
    }

    public void a(IDownloadCallback iDownloadCallback, Track track, int i) {
        this.mResponsePoster.execute(new b(iDownloadCallback, track, i));
    }

    public void a(IDownloadTaskCallback iDownloadTaskCallback, BaseDownloadTask baseDownloadTask, int i) {
        this.mResponsePoster.execute(new a(iDownloadTaskCallback, baseDownloadTask, i));
    }

    class b implements Runnable {
        private IDownloadCallback bpW;
        private int code;
        private Track track;

        public b(IDownloadCallback iDownloadCallback, Track track, int i) {
            this.bpW = iDownloadCallback;
            this.track = track;
            this.code = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            IDownloadCallback iDownloadCallback = this.bpW;
            if (iDownloadCallback == null) {
            }
            int i = this.code;
            if (i == 1) {
                iDownloadCallback.onDownloadProgress(this.track);
                return;
            }
            switch (i) {
                case 3:
                    iDownloadCallback.onStartNewTask(this.track);
                    break;
                case 4:
                    iDownloadCallback.onComplete(this.track);
                    break;
                case 5:
                    iDownloadCallback.onUpdateTrack(this.track);
                    break;
                case 6:
                    iDownloadCallback.onCancel(this.track);
                    break;
                case 7:
                    iDownloadCallback.onError(this.track);
                    break;
                case 8:
                    iDownloadCallback.onDelete();
                    break;
            }
        }
    }

    class a implements Runnable {
        private IDownloadTaskCallback bpU;
        private BaseDownloadTask bpV;
        private int code;

        public a(IDownloadTaskCallback iDownloadTaskCallback, BaseDownloadTask baseDownloadTask, int i) {
            this.bpU = iDownloadTaskCallback;
            this.bpV = baseDownloadTask;
            this.code = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            IDownloadTaskCallback iDownloadTaskCallback = this.bpU;
            if (iDownloadTaskCallback == null) {
            }
            int i = this.code;
            if (i == 1) {
                iDownloadTaskCallback.onDownloadProgress(this.bpV);
                return;
            }
            switch (i) {
                case 3:
                    iDownloadTaskCallback.onStartNewTask(this.bpV);
                    break;
                case 4:
                    iDownloadTaskCallback.onComplete(this.bpV);
                    break;
                case 5:
                    iDownloadTaskCallback.onUpdateTrack(this.bpV);
                    break;
                case 6:
                    iDownloadTaskCallback.onCancel(this.bpV);
                    break;
                case 7:
                    iDownloadTaskCallback.onError(this.bpV);
                    break;
                case 8:
                    iDownloadTaskCallback.onDelete();
                    break;
            }
        }
    }
}
