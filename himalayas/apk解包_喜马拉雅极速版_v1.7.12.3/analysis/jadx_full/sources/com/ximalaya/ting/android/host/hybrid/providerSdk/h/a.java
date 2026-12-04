package com.ximalaya.ting.android.host.hybrid.providerSdk.h;

import android.media.AudioRecord;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final int bQO = AudioRecord.getMinBufferSize(8000, 1, 2);
    AudioRecord bQP;
    private volatile boolean bQQ;
    private com.ximalaya.ting.android.opensdk.b.c<Integer> bQR;
    private long bQS;
    InterfaceC0221a bQT;
    Object bc = new Object();

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.providerSdk.h.a$a, reason: collision with other inner class name */
    public interface InterfaceC0221a {
        void ka(int i);
    }

    public a(long j, InterfaceC0221a interfaceC0221a) {
        this.bQS = 0L;
        this.bQS = j;
        if (this.bQS < 100) {
            this.bQS = 100L;
        }
        this.bQT = interfaceC0221a;
    }

    public boolean Qx() {
        return this.bQQ;
    }

    public void a(final com.ximalaya.ting.android.opensdk.b.c<Integer> cVar) {
        if (this.bQQ) {
            Log.e("AudioVolumeReader", "还在录着呢");
            if (cVar != null) {
                cVar.onError(-1, "录音已经开始");
                return;
            }
            return;
        }
        this.bQP = new AudioRecord(1, 8000, 1, 2, bQO);
        if (this.bQP == null) {
            Log.e("AudioVolumeReader", "mAudioRecord初始化失败");
            if (cVar != null) {
                cVar.onError(-1, "AudioRecord初始化失败");
            }
        }
        this.bQQ = true;
        new Thread(new Runnable() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.h.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.bQP.startRecording();
                    if (cVar != null) {
                        cVar.onSuccess(0);
                    }
                    short[] sArr = new short[a.bQO];
                    while (a.this.bQQ) {
                        int i = a.this.bQP.read(sArr, 0, a.bQO);
                        long j = 0;
                        for (int i2 = 0; i2 < sArr.length; i2++) {
                            j += (long) (sArr[i2] * sArr[i2]);
                        }
                        double d = j;
                        double d2 = i;
                        Double.isNaN(d);
                        Double.isNaN(d2);
                        int iLog10 = (int) (Math.log10(d / d2) * 10.0d);
                        if (iLog10 > 100) {
                            iLog10 = 100;
                        }
                        Log.d("AudioVolumeReader", "分贝值:" + iLog10);
                        if (a.this.bQT != null) {
                            a.this.bQT.ka(iLog10);
                        }
                        synchronized (a.this.bc) {
                            try {
                                a.this.bc.wait(a.this.bQS);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                    a.this.bQP.stop();
                    a.this.bQP.release();
                    a.this.bQP = null;
                    if (a.this.bQR != null) {
                        a.this.bQR.onSuccess(0);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }, "audioVolume").start();
    }

    public void b(com.ximalaya.ting.android.opensdk.b.c<Integer> cVar) {
        if (this.bQQ) {
            this.bQQ = false;
            this.bQR = cVar;
        } else {
            cVar.onSuccess(0);
        }
    }
}
