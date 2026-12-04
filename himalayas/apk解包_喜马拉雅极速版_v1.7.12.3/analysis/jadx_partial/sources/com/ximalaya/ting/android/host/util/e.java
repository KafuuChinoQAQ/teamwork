package com.ximalaya.ting.android.host.util;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    private long cmb;
    private final long cmc;
    private long cmd;
    private boolean qh = false;

    @SuppressLint({"HandlerLeak"})
    private Handler mHandler = new Handler() { // from class: com.ximalaya.ting.android.host.util.e.1
        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            long j;
            synchronized (e.this) {
                if (e.this.qh) {
                    return;
                }
                long jElapsedRealtime = e.this.cmd - SystemClock.elapsedRealtime();
                if (jElapsedRealtime <= 0) {
                    e.this.onFinish();
                } else {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    e.this.onTick(jElapsedRealtime);
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                    if (jElapsedRealtime < e.this.cmc) {
                        j = jElapsedRealtime - jElapsedRealtime3;
                        if (j < 0) {
                            j = 0;
                        }
                    } else {
                        j = e.this.cmc - jElapsedRealtime3;
                        while (j < 0) {
                            j += e.this.cmc;
                        }
                    }
                    sendMessageDelayed(obtainMessage(1), j);
                }
            }
        }
    };

    public abstract void onFinish();

    public abstract void onTick(long j);

    public e(long j, long j2) {
        this.cmb = j;
        this.cmc = j2;
    }

    public final synchronized void cancel() {
        this.qh = true;
        this.mHandler.removeMessages(1);
    }

    public final synchronized void aR(long j) {
        this.cmb = j;
        cancel();
    }

    public final synchronized e Zm() {
        this.qh = false;
        if (this.cmb <= 0) {
            onFinish();
            return this;
        }
        this.cmd = SystemClock.elapsedRealtime() + this.cmb;
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1));
        return this;
    }
}
