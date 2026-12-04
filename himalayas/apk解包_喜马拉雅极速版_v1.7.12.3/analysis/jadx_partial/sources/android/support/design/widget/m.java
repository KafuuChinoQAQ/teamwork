package android.support.design.widget;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class m {
    private static m qU;
    private final Object bc = new Object();
    private final Handler mHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: android.support.design.widget.m.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            m.this.b((b) message.obj);
            return true;
        }
    });
    private b qV;
    private b qW;

    interface a {
        void aF(int i);

        void show();
    }

    static m dD() {
        if (qU == null) {
            qU = new m();
        }
        return qU;
    }

    private m() {
    }

    public void a(a aVar, int i) {
        synchronized (this.bc) {
            if (f(aVar)) {
                a(this.qV, i);
            } else if (g(aVar)) {
                a(this.qW, i);
            }
        }
    }

    public void a(a aVar) {
        synchronized (this.bc) {
            if (f(aVar)) {
                this.qV = null;
                if (this.qW != null) {
                    dE();
                }
            }
        }
    }

    public void b(a aVar) {
        synchronized (this.bc) {
            if (f(aVar)) {
                a(this.qV);
            }
        }
    }

    public void c(a aVar) {
        synchronized (this.bc) {
            if (f(aVar) && !this.qV.qZ) {
                this.qV.qZ = true;
                this.mHandler.removeCallbacksAndMessages(this.qV);
            }
        }
    }

    public void d(a aVar) {
        synchronized (this.bc) {
            if (f(aVar) && this.qV.qZ) {
                this.qV.qZ = false;
                a(this.qV);
            }
        }
    }

    public boolean e(a aVar) {
        boolean z;
        synchronized (this.bc) {
            z = f(aVar) || g(aVar);
        }
        return z;
    }

    private static class b {
        int duration;
        final WeakReference<a> qY;
        boolean qZ;

        boolean h(a aVar) {
            return aVar != null && this.qY.get() == aVar;
        }
    }

    private void dE() {
        b bVar = this.qW;
        if (bVar != null) {
            this.qV = bVar;
            this.qW = null;
            a aVar = this.qV.qY.get();
            if (aVar != null) {
                aVar.show();
            } else {
                this.qV = null;
            }
        }
    }

    private boolean a(b bVar, int i) {
        a aVar = bVar.qY.get();
        if (aVar == null) {
            return false;
        }
        this.mHandler.removeCallbacksAndMessages(bVar);
        aVar.aF(i);
        return true;
    }

    private boolean f(a aVar) {
        b bVar = this.qV;
        return bVar != null && bVar.h(aVar);
    }

    private boolean g(a aVar) {
        b bVar = this.qW;
        return bVar != null && bVar.h(aVar);
    }

    private void a(b bVar) {
        if (bVar.duration == -2) {
            return;
        }
        int i = 2750;
        if (bVar.duration > 0) {
            i = bVar.duration;
        } else if (bVar.duration == -1) {
            i = 1500;
        }
        this.mHandler.removeCallbacksAndMessages(bVar);
        Handler handler = this.mHandler;
        handler.sendMessageDelayed(Message.obtain(handler, 0, bVar), i);
    }

    void b(b bVar) {
        synchronized (this.bc) {
            if (this.qV == bVar || this.qW == bVar) {
                a(bVar, 2);
            }
        }
    }
}
