package com.cm.base.infoc.base;

import com.cm.base.infoc.e.h;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public final class a<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f2500a;
    final b<E> aKG;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f2501b;
    Thread c;
    final Queue<E> d;

    public interface b<E> {
        void a(E e);
    }

    /* synthetic */ a(C0084a c0084a, byte b2) {
        this(c0084a);
    }

    /* JADX INFO: renamed from: com.cm.base.infoc.base.a$a, reason: collision with other inner class name */
    static class C0084a<E> {
        b<E> aKI = null;

        C0084a() {
        }
    }

    public final void a(E e) {
        if (e == null) {
            return;
        }
        synchronized (this.d) {
            this.d.offer(e);
            if (this.c == null) {
                this.c = new Thread() { // from class: com.cm.base.infoc.base.a.1
                    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                    @Override // java.lang.Thread, java.lang.Runnable
                    public final void run() {
                        E ePoll;
                        h.a("创建消费队列线程");
                        if (a.this.f2501b) {
                            a.this.f2501b = false;
                            try {
                                sleep(3000L);
                            } catch (InterruptedException e2) {
                                e2.printStackTrace();
                            }
                        }
                        while (true) {
                            synchronized (a.this.d) {
                                if (a.this.d.isEmpty()) {
                                    try {
                                        a.this.d.wait(a.this.f2500a);
                                        if (a.this.d.isEmpty()) {
                                            a.this.c = null;
                                            return;
                                        }
                                    } catch (InterruptedException unused) {
                                        a.this.c = null;
                                        return;
                                    }
                                }
                                ePoll = a.this.d.poll();
                            }
                            if (a.this.aKG != null) {
                                a.this.aKG.a(ePoll);
                            }
                        }
                    }
                };
                this.c.start();
            }
            this.d.notify();
        }
    }

    private a(C0084a<E> c0084a) {
        this.f2500a = 17000;
        this.f2501b = true;
        this.c = null;
        this.d = new LinkedList();
        this.aKG = c0084a.aKI;
    }
}
