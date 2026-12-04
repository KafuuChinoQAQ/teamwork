package com.e.a.a.a.b;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private volatile int dGr = -1;
    private Lock dGs = new ReentrantLock();
    private final Condition dGt = this.dGs.newCondition();

    public void op(int i) {
        if (i < -1) {
            throw new IllegalArgumentException("x must be greater than 0");
        }
        this.dGs.lock();
        try {
            this.dGr = i > this.dGr ? i : this.dGr;
            if (i != -1) {
                this.dGt.signal();
            }
        } finally {
            this.dGs.unlock();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public int aBu() throws InterruptedException {
        this.dGs.lock();
        while (this.dGr == -1) {
            try {
                this.dGt.await();
            } catch (Throwable th) {
                this.dGs.unlock();
                throw th;
            }
        }
        int i = this.dGr;
        this.dGr = -1;
        this.dGs.unlock();
        return i;
    }
}
