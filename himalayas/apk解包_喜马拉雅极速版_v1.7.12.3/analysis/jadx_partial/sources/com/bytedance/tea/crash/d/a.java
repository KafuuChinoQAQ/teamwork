package com.bytedance.tea.crash.d;

import android.os.SystemClock;
import com.bytedance.tea.crash.e;
import com.bytedance.tea.crash.f;
import com.bytedance.tea.crash.g.j;
import com.bytedance.tea.crash.g.m;
import com.bytedance.tea.crash.h;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class a implements Thread.UncaughtExceptionHandler {
    private static a aGA;
    private Thread.UncaughtExceptionHandler aGB;
    private b aGC;
    private HashSet<Thread.UncaughtExceptionHandler> c = new HashSet<>();
    private long e = -1;

    private a() {
        c();
        b();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.tea.crash.d.a$1] */
    private void b() {
        try {
            new Thread() { // from class: com.bytedance.tea.crash.d.a.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    super.run();
                    try {
                        while (true) {
                            SystemClock.sleep(Math.abs(new Random().nextLong()) % 5000);
                            a.this.c();
                        }
                    } catch (Throwable unused) {
                    }
                }
            }.start();
        } catch (Throwable unused) {
        }
    }

    public static a vk() {
        if (aGA == null) {
            aGA = new a();
        }
        return aGA;
    }

    public void a(b bVar) {
        this.aGC = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != this) {
            Thread.setDefaultUncaughtExceptionHandler(this);
            if (this.aGB == null) {
                this.aGB = defaultUncaughtExceptionHandler;
            } else {
                this.c.add(defaultUncaughtExceptionHandler);
            }
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (SystemClock.uptimeMillis() - this.e < 20000) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                this.e = SystemClock.uptimeMillis();
                boolean zB = b(thread, th);
                if (zB) {
                    com.bytedance.tea.crash.c cVar = com.bytedance.tea.crash.c.JAVA;
                    c(thread, th);
                    if (zB && this.aGC != null && this.aGC.a(th)) {
                        this.aGC.a(jCurrentTimeMillis, thread, th);
                        j.a("[uncaughtException] mLaunchCrashDisposer " + th.toString());
                    }
                }
            } catch (Throwable th2) {
                j.a(th2);
            }
        } finally {
            d(thread, th);
        }
    }

    private boolean b(Thread thread, Throwable th) {
        f fVarVh = h.vw().vh();
        if (fVarVh == null) {
            return true;
        }
        try {
            return fVarVh.a(th, thread);
        } catch (Throwable unused) {
            return true;
        }
    }

    private void c(Thread thread, Throwable th) {
        List<e> listB = h.vw().b();
        com.bytedance.tea.crash.c cVar = com.bytedance.tea.crash.c.JAVA;
        Iterator<e> it = listB.iterator();
        while (it.hasNext()) {
            try {
                it.next().a(cVar, m.a(th), thread);
            } catch (Throwable th2) {
                j.h(th2);
            }
        }
    }

    private void d(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.aGB;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }
}
