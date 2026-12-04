package com.ximalaya.ting.android.player;

/* JADX INFO: loaded from: classes2.dex */
public class MediadataCrytoUtil {
    private static MediadataCrytoUtil cUH = null;
    public static int cUI = 1024;
    private long cUJ = initLogistic();

    private native byte[] decryptData(long j, byte[] bArr, int i);

    private native void destroyEncryptCtx(long j);

    private native byte[] encryptData(long j, byte[] bArr, int i);

    private native long initLogistic();

    private MediadataCrytoUtil() {
    }

    public static synchronized MediadataCrytoUtil aqy() {
        if (cUH == null) {
            cUH = new MediadataCrytoUtil();
        }
        return cUH;
    }

    public byte[] u(byte[] bArr) {
        return encryptData(this.cUJ, bArr, bArr.length);
    }

    public byte[] v(byte[] bArr) {
        return decryptData(this.cUJ, bArr, bArr.length);
    }

    public static void release() {
        MediadataCrytoUtil mediadataCrytoUtil = cUH;
        if (mediadataCrytoUtil != null) {
            mediadataCrytoUtil.destroyEncryptCtx(mediadataCrytoUtil.cUJ);
            cUH = null;
        }
    }

    static {
        try {
            System.loadLibrary("mediadatacryto");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
