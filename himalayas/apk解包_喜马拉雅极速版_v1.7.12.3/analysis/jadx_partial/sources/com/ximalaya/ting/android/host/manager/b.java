package com.ximalaya.ting.android.host.manager;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private final Executor mResponsePoster;

    public b(final Handler handler) {
        this.mResponsePoster = new Executor() { // from class: com.ximalaya.ting.android.host.manager.b.1
            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
    }
}
