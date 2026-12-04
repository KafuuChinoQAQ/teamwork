package cn.com.chinatelecom.account.api.b;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Executor f997b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f998a = new Handler(Looper.getMainLooper());

    public static void a(Runnable runnable) {
        f997b.execute(runnable);
    }
}
