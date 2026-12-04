package com.ximalaya.ting.android.host.manager.p;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.opensdk.a.b;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static ConcurrentMap<WeakReference<Object>, CopyOnWriteArrayList<WeakReference<Runnable>>> cer;
    private static Handler ces;

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.p.a$a, reason: collision with other inner class name */
    private static class C0240a {
        private static final Handler cet = new Handler(Looper.getMainLooper());
    }

    public static Handler Xs() {
        return C0240a.cet;
    }

    private static Handler Xt() {
        if (ces == null) {
            synchronized (Handler.class) {
                if (ces == null) {
                    HandlerThread handlerThread = new HandlerThread("background-handler-thread");
                    handlerThread.start();
                    ces = new Handler(handlerThread.getLooper());
                }
            }
        }
        return ces;
    }

    public static void k(Runnable runnable) {
        Xs().post(runnable);
    }

    public static void d(Runnable runnable, long j) {
        Xs().postDelayed(runnable, j);
    }

    public static void l(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            Xs().post(runnable);
        }
    }

    private static WeakReference bl(Object obj) {
        ConcurrentMap<WeakReference<Object>, CopyOnWriteArrayList<WeakReference<Runnable>>> concurrentMap = cer;
        if (concurrentMap == null || concurrentMap.size() == 0) {
            return null;
        }
        for (WeakReference<Object> weakReference : cer.keySet()) {
            Object obj2 = weakReference.get();
            if (obj2 != null && obj2.equals(obj)) {
                return weakReference;
            }
        }
        return null;
    }

    private static void a(Object obj, Runnable runnable) {
        CopyOnWriteArrayList<WeakReference<Runnable>> copyOnWriteArrayList;
        WeakReference<Object> weakReferenceBl = bl(obj);
        if (weakReferenceBl == null) {
            weakReferenceBl = new WeakReference<>(obj);
        }
        if (cer == null) {
            cer = new ConcurrentHashMap();
        }
        if (cer.get(weakReferenceBl) == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        } else {
            copyOnWriteArrayList = cer.get(weakReferenceBl);
        }
        copyOnWriteArrayList.add(new WeakReference<>(runnable));
        cer.put(weakReferenceBl, copyOnWriteArrayList);
    }

    public static void b(Object obj, Runnable runnable) {
        if (obj == null || runnable == null) {
            if (b.isDebug) {
                g.fz("runnable为空，或者tag为空！");
            }
        } else {
            a(obj, runnable);
            Xs().post(runnable);
        }
    }

    public static void a(Object obj, Runnable runnable, long j) {
        if (obj == null || runnable == null) {
            if (b.isDebug) {
                g.fz("runnable为空，或者tag为空！");
            }
        } else {
            a(obj, runnable);
            Xs().postDelayed(runnable, j);
        }
    }

    public static void bm(Object obj) {
        WeakReference weakReferenceBl;
        CopyOnWriteArrayList<WeakReference<Runnable>> copyOnWriteArrayList;
        if (obj == null || (weakReferenceBl = bl(obj)) == null || (copyOnWriteArrayList = cer.get(weakReferenceBl)) == null || copyOnWriteArrayList.size() == 0) {
            return;
        }
        for (WeakReference<Runnable> weakReference : copyOnWriteArrayList) {
            if (weakReference != null && weakReference.get() != null) {
                Xs().removeCallbacks(weakReference.get());
            }
        }
        cer.remove(weakReferenceBl);
    }

    public static void e(Runnable runnable, long j) {
        if (runnable == null) {
            return;
        }
        Xt().postDelayed(runnable, j);
    }

    public static void removeCallbacks(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        Xs().removeCallbacks(runnable);
    }
}
