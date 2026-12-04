package cn.com.chinatelecom.account.api.b;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ExecutorService f1013a = Executors.newFixedThreadPool(3);

    public static abstract class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1014a = false;

        public void a(boolean z) {
            this.f1014a = z;
        }

        public boolean a() {
            return this.f1014a;
        }
    }

    public static void a(Runnable runnable) {
        f1013a.execute(runnable);
    }

    public static Future b(Runnable runnable) {
        return f1013a.submit(runnable);
    }
}
