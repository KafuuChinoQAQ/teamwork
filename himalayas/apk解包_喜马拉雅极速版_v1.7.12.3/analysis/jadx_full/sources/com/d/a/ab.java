package com.d.a;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class ab {
    final d aZt;
    final HandlerThread bbF = new HandlerThread("Picasso-Stats", 10);
    long bbG;
    long bbH;
    long bbI;
    long bbJ;
    long bbK;
    long bbL;
    long bbM;
    long bbN;
    int bbO;
    int bbP;
    int downloadCount;
    final Handler handler;

    ab(d dVar) {
        this.aZt = dVar;
        this.bbF.start();
        ah.a(this.bbF.getLooper());
        this.handler = new a(this.bbF.getLooper(), this);
    }

    void h(Bitmap bitmap) {
        b(bitmap, 2);
    }

    void i(Bitmap bitmap) {
        b(bitmap, 3);
    }

    void L(long j) {
        Handler handler = this.handler;
        handler.sendMessage(handler.obtainMessage(4, Long.valueOf(j)));
    }

    void BW() {
        this.handler.sendEmptyMessage(0);
    }

    void BX() {
        this.handler.sendEmptyMessage(1);
    }

    void shutdown() {
        this.bbF.quit();
    }

    void BY() {
        this.bbG++;
    }

    void BZ() {
        this.bbH++;
    }

    void b(Long l) {
        this.downloadCount++;
        this.bbI += l.longValue();
        this.bbL = h(this.downloadCount, this.bbI);
    }

    void M(long j) {
        this.bbO++;
        this.bbJ += j;
        this.bbM = h(this.bbO, this.bbJ);
    }

    void N(long j) {
        this.bbP++;
        this.bbK += j;
        this.bbN = h(this.bbO, this.bbK);
    }

    ac Ca() {
        return new ac(this.aZt.maxSize(), this.aZt.size(), this.bbG, this.bbH, this.bbI, this.bbJ, this.bbK, this.bbL, this.bbM, this.bbN, this.downloadCount, this.bbO, this.bbP, System.currentTimeMillis());
    }

    private void b(Bitmap bitmap, int i) {
        int iK = ah.k(bitmap);
        Handler handler = this.handler;
        handler.sendMessage(handler.obtainMessage(i, iK, 0));
    }

    private static long h(int i, long j) {
        return j / ((long) i);
    }

    private static class a extends Handler {
        private final ab aZu;

        public a(Looper looper, ab abVar) {
            super(looper);
            this.aZu = abVar;
        }

        @Override // android.os.Handler
        public void handleMessage(final Message message) {
            switch (message.what) {
                case 0:
                    this.aZu.BY();
                    break;
                case 1:
                    this.aZu.BZ();
                    break;
                case 2:
                    this.aZu.M(message.arg1);
                    break;
                case 3:
                    this.aZu.N(message.arg1);
                    break;
                case 4:
                    this.aZu.b((Long) message.obj);
                    break;
                default:
                    u.baD.post(new Runnable() { // from class: com.d.a.ab.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new AssertionError("Unhandled stats message." + message.what);
                        }
                    });
                    break;
            }
        }
    }
}
