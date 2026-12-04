package pl.droidsonroids.gif;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes2.dex */
final class e extends ScheduledThreadPoolExecutor {

    private static final class a {
        private static final e dUp = new e();
    }

    static e aGT() {
        return a.dUp;
    }

    private e() {
        super(1, new ThreadPoolExecutor.DiscardPolicy());
    }
}
