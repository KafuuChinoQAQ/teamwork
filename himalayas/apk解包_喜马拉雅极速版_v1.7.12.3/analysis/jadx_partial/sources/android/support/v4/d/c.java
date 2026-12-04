package android.support.v4.d;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private final int FE;
    private HandlerThread Kl;
    private final int Ko;
    private final String Kp;
    private Handler mHandler;
    private final Object bc = new Object();
    private Handler.Callback Kn = new Handler.Callback() { // from class: android.support.v4.d.c.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    c.this.hp();
                    break;
                case 1:
                    c.this.g((Runnable) message.obj);
                    break;
            }
            return true;
        }
    };
    private int Km = 0;

    public interface a<T> {
        void ao(T t);
    }

    public c(String str, int i, int i2) {
        this.Kp = str;
        this.FE = i;
        this.Ko = i2;
    }

    private void f(Runnable runnable) {
        synchronized (this.bc) {
            if (this.Kl == null) {
                this.Kl = new HandlerThread(this.Kp, this.FE);
                this.Kl.start();
                this.mHandler = new Handler(this.Kl.getLooper(), this.Kn);
                this.Km++;
            }
            this.mHandler.removeMessages(0);
            this.mHandler.sendMessage(this.mHandler.obtainMessage(1, runnable));
        }
    }

    public <T> void a(final Callable<T> callable, final a<T> aVar) {
        final Handler handler = new Handler();
        f(new Runnable() { // from class: android.support.v4.d.c.2
            @Override // java.lang.Runnable
            public void run() {
                final Object objCall;
                try {
                    objCall = callable.call();
                } catch (Exception unused) {
                    objCall = null;
                }
                handler.post(new Runnable() { // from class: android.support.v4.d.c.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        aVar.ao(objCall);
                    }
                });
            }
        });
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public <T> T a(final Callable<T> callable, int i) throws InterruptedException {
        final ReentrantLock reentrantLock = new ReentrantLock();
        final Condition conditionNewCondition = reentrantLock.newCondition();
        final AtomicReference atomicReference = new AtomicReference();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        f(new Runnable() { // from class: android.support.v4.d.c.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    atomicReference.set(callable.call());
                } catch (Exception unused) {
                }
                reentrantLock.lock();
                try {
                    atomicBoolean.set(false);
                    conditionNewCondition.signal();
                } finally {
                    reentrantLock.unlock();
                }
            }
        });
        reentrantLock.lock();
        try {
            if (!atomicBoolean.get()) {
                T t = (T) atomicReference.get();
                reentrantLock.unlock();
                return t;
            }
            long nanos = TimeUnit.MILLISECONDS.toNanos(i);
            do {
                try {
                    nanos = conditionNewCondition.awaitNanos(nanos);
                } catch (InterruptedException unused) {
                }
                if (!atomicBoolean.get()) {
                    T t2 = (T) atomicReference.get();
                    reentrantLock.unlock();
                    return t2;
                }
            } while (nanos > 0);
            throw new InterruptedException("timeout");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Runnable runnable) {
        runnable.run();
        synchronized (this.bc) {
            this.mHandler.removeMessages(0);
            this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(0), this.Ko);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hp() {
        synchronized (this.bc) {
            if (this.mHandler.hasMessages(1)) {
                return;
            }
            this.Kl.quit();
            this.Kl = null;
            this.mHandler = null;
        }
    }
}
