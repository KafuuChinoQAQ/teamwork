package com.ximalaya.ting.android.player.soundbalance;

/* JADX INFO: loaded from: classes2.dex */
public class SoundBalance {
    private static SoundBalance cUa = null;
    public static boolean cXf = false;
    private long cXe;

    public final native long init();

    public final native byte[] processBytes(long j, byte[] bArr, int i);

    public final native void release(long j);

    public static SoundBalance arj() {
        if (cUa == null) {
            synchronized (SoundBalance.class) {
                if (cUa == null) {
                    cUa = new SoundBalance();
                }
            }
        }
        return cUa;
    }

    private SoundBalance() {
        this.cXe = 0L;
        if (cXf) {
            this.cXe = init();
        }
    }

    public synchronized byte[] x(byte[] bArr) {
        if (!cXf) {
            return bArr;
        }
        if (this.cXe == 0) {
            this.cXe = init();
        }
        if (bArr == null) {
            return null;
        }
        byte[] bArrProcessBytes = processBytes(this.cXe, bArr, bArr.length);
        return bArrProcessBytes == null ? bArr : bArrProcessBytes;
    }

    public static synchronized void release() {
        if (cXf && cUa != null) {
            cUa.release(cUa.cXe);
            cUa.cXe = 0L;
            cUa = null;
        }
    }

    static {
        try {
            System.loadLibrary("soundbalance");
            cXf = true;
        } catch (Throwable th) {
            th.printStackTrace();
            cXf = false;
        }
    }
}
