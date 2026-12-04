package com.chuanglan.shanyan_sdk.c;

import android.os.SystemClock;
import com.chuanglan.shanyan_sdk.e.u;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class r {
    private static Timer aIj;

    public static void a() {
        Timer timer = aIj;
        if (timer != null) {
            timer.cancel();
            aIj = null;
        }
    }

    public static void a(long j, final int i, final long j2, final long j3, final long j4) {
        if (aIj == null) {
            aIj = new Timer();
        }
        aIj.schedule(new TimerTask() { // from class: com.chuanglan.shanyan_sdk.c.r.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                u.wQ().a(1023, "超时", i, "1023", "超时", SystemClock.uptimeMillis() - j2, j3, j4, false);
            }
        }, j);
    }
}
