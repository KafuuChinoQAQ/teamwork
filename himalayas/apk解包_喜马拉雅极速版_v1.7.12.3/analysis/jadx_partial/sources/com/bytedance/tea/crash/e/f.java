package com.bytedance.tea.crash.e;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Printer;
import android.util.SparseArray;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f implements Handler.Callback {
    private static Printer aGO;
    private static f aGP;
    private static final Printer aGR = new Printer() { // from class: com.bytedance.tea.crash.e.f.1
        @Override // android.util.Printer
        public void println(String str) {
            if (str == null) {
                return;
            }
            if (str.startsWith(">>>>> Dispatching")) {
                f.vp().a(str);
            } else if (str.startsWith("<<<<< Finished")) {
                f.vp().b(str);
            }
            if (f.aGO == null || f.aGO == f.aGR) {
                return;
            }
            f.aGO.println(str);
        }
    };
    private long e;
    private long f;
    private boolean l;
    private int d = 0;
    private final SparseArray<List<Runnable>> aGQ = new SparseArray<>();
    private final List<Printer> h = new LinkedList();
    private final List<Printer> i = new LinkedList();
    private boolean k = false;
    private Handler c = new Handler(h.vt().getLooper(), this);

    private f() {
        b();
    }

    public static f vp() {
        if (aGP == null) {
            synchronized (f.class) {
                if (aGP == null) {
                    aGP = new f();
                }
            }
        }
        return aGP;
    }

    public void b() {
        if (this.k) {
            return;
        }
        this.k = true;
        aGO = vq();
        if (aGO == aGR) {
            aGO = null;
        }
        Looper.getMainLooper().setMessageLogging(aGR);
    }

    private Printer vq() {
        try {
            Field declaredField = Class.forName("android.os.Looper").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            return (Printer) declaredField.get(Looper.getMainLooper());
        } catch (Exception e) {
            com.bytedance.tea.crash.g.j.h(e);
            return null;
        }
    }

    public void a(long j, Runnable runnable) {
        a(j, runnable, 1, 0L);
    }

    public void a(long j, Runnable runnable, int i, long j2) {
        if (j < 0) {
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = (int) j;
            List<Runnable> linkedList = this.aGQ.get(i3);
            if (linkedList == null) {
                synchronized (this.aGQ) {
                    linkedList = this.aGQ.get(i3);
                    if (linkedList == null) {
                        linkedList = new LinkedList<>();
                        this.aGQ.put(i3, linkedList);
                    }
                }
            }
            linkedList.add(runnable);
            j += j2;
        }
    }

    public void a(Printer printer) {
        this.i.add(printer);
    }

    public synchronized void b(Printer printer) {
        this.h.add(printer);
    }

    void a(String str) {
        if (!this.l) {
            g.a(32L);
            this.l = true;
        }
        this.e = SystemClock.uptimeMillis();
        try {
            a(this.h, str);
            this.c.sendEmptyMessage(0);
        } catch (Exception e) {
            com.bytedance.tea.crash.g.j.a(e);
        }
    }

    void b(String str) {
        this.f = SystemClock.uptimeMillis();
        try {
            this.c.removeMessages(2);
            a(this.i, str);
            this.c.sendEmptyMessage(1);
        } catch (Exception e) {
            com.bytedance.tea.crash.g.j.h(e);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.c.hasMessages(0)) {
            return true;
        }
        switch (message.what) {
            case 0:
                this.d = 0;
                if (this.aGQ.size() != 0 && this.aGQ.keyAt(0) == 0) {
                    a(this.aGQ.valueAt(0));
                    this.d++;
                }
                break;
            case 1:
                this.c.removeMessages(2);
                if (this.aGQ.size() != 0) {
                    SparseArray<List<Runnable>> sparseArray = this.aGQ;
                    if (sparseArray.keyAt(sparseArray.size() - 1) == 0) {
                        a(this.aGQ.get(Integer.MAX_VALUE));
                    }
                }
                return true;
            case 2:
                a(this.aGQ.valueAt(this.d));
                this.d++;
                break;
        }
        if (this.d >= this.aGQ.size()) {
            return true;
        }
        long jKeyAt = this.aGQ.keyAt(this.d);
        if (jKeyAt != 2147483647L) {
            this.c.sendEmptyMessageAtTime(2, this.e + jKeyAt);
        }
        return true;
    }

    private static void a(List<? extends Runnable> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            Iterator<? extends Runnable> it = list.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        } catch (Exception e) {
            com.bytedance.tea.crash.g.j.a(e);
        }
    }

    private synchronized void a(List<? extends Printer> list, String str) {
        if (list != null) {
            if (!list.isEmpty()) {
                try {
                    Iterator<? extends Printer> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().println(str);
                    }
                } catch (Exception e) {
                    com.bytedance.tea.crash.g.j.a(e);
                }
            }
        }
    }
}
