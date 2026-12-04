package com.ximalaya.ting.android.player;

import android.annotation.TargetApi;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import com.ximalaya.ting.android.player.soundbalance.SoundBalance;
import com.ximalaya.ting.android.player.soundtouch.SoundTouch;
import com.ximalaya.ting.android.player.soundtouch.SoundTouchDataModel;

/* JADX INFO: loaded from: classes2.dex */
public class c extends Thread {
    private static int cTS = 8192;
    private static int cTT = 16384;
    private static int cTU = -2;
    private XMediaplayerJNI cTJ;
    private volatile boolean cTR;
    private volatile AudioTrack cTV;
    private int cTW;
    private byte[] cTX;
    private Object cTY;
    private volatile boolean cTZ;
    private SoundBalance cUa;
    private boolean cUb;
    private SoundTouch cUc;
    private boolean cUd;
    private byte[] cUe;
    private float csU;
    private volatile boolean isPlaying;
    private boolean isRunning;
    private long lastUpdateTime;
    private int trackId;

    public c(XMediaplayerJNI xMediaplayerJNI) throws Throwable {
        super("AudioTrackPlayThreadForPlayer");
        this.cTR = false;
        this.isRunning = false;
        this.cTY = new Object();
        this.cTZ = false;
        this.lastUpdateTime = 0L;
        this.cUa = null;
        this.cUb = false;
        this.cUc = null;
        this.trackId = 0;
        this.cUd = false;
        this.isPlaying = false;
        this.cTJ = xMediaplayerJNI;
        setPriority(10);
        aqd();
    }

    private void aqd() throws Throwable {
        m.f(XMediaplayerJNI.ckV, "initAudioTrack");
        int minBufferSize = AudioTrack.getMinBufferSize(44100, 12, 2);
        this.cTW = minBufferSize * 4;
        int i = cTS;
        if (minBufferSize < i) {
            this.cTW = i;
        } else {
            int i2 = cTT;
            if (minBufferSize > i2) {
                this.cTW = i2;
            } else {
                this.cTW = minBufferSize;
            }
        }
        this.cTV = new AudioTrack(3, 44100, 12, 2, this.cTW, 1);
        this.cTX = new byte[this.cTW];
    }

    public synchronized void fz(boolean z) {
        this.cUb = z;
        if (z && this.cUa == null) {
            this.cUa = SoundBalance.arj();
        }
    }

    public synchronized void k(float f, float f2, float f3) {
        if (!this.cTR && SoundTouch.cXh) {
            if (this.cUc == null) {
                this.cUc = SoundTouch.ark();
            }
            this.cUd = true;
            this.cUc.ak(f);
            this.cUc.am(f2);
            this.cUc.an(f3);
            if (f == 1.0f && f2 == 0.0f && f3 == 1.0f) {
                this.cUd = false;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        int iD;
        Process.setThreadPriority(-19);
        this.isRunning = true;
        while (!this.cTR) {
            try {
                synchronized (this.cTY) {
                    if (!this.cTR) {
                        if (this.cUe != null) {
                            System.arraycopy(this.cUe, 0, this.cTX, 0, this.cUe.length);
                            iD = this.cUe.length;
                            this.cUe = null;
                        } else {
                            iD = this.cTJ.d(this.cTX, this.cTX.length);
                        }
                        int iC = -1;
                        if (iD > 0) {
                            while (iD < this.cTW && !this.cTR) {
                                byte[] bArr = new byte[this.cTW - iD];
                                if (!this.cTR) {
                                    int iD2 = this.cTJ.d(bArr, bArr.length);
                                    if (iD2 != cTU) {
                                        if (iD2 != -1) {
                                            if (iD2 <= 0) {
                                                if (iD2 != 0) {
                                                    iD = -1;
                                                    break;
                                                }
                                                this.cTZ = true;
                                                m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread mAudioTrack wait0");
                                                this.cTJ.aqN();
                                                if (!this.cTJ.cVJ && this.cTJ.getPlayState() == 4) {
                                                    this.cTJ.mK(701);
                                                }
                                                this.cTY.wait(com.umeng.commonsdk.proguard.c.d);
                                                this.cTZ = false;
                                            } else {
                                                System.arraycopy(bArr, 0, this.cTX, iD, iD2);
                                                iD += iD2;
                                            }
                                        } else {
                                            iD = -1;
                                            break;
                                        }
                                    } else {
                                        iD = cTU;
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                        if (!this.cTR) {
                            if (iD == cTU) {
                                m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread decode over");
                                if (this.cTJ.cVJ) {
                                    this.cTJ.mK(702);
                                }
                                aqe();
                                this.cTV.stop();
                                this.cTJ.aqI();
                            } else {
                                if (iD != -1) {
                                    if (iD == 0) {
                                        this.cTZ = true;
                                        m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread wait");
                                        this.cTJ.aqN();
                                        if (!this.cTJ.cVJ && this.cTJ.getPlayState() == 4) {
                                            this.cTJ.mK(701);
                                        }
                                        this.cTY.wait(com.umeng.commonsdk.proguard.c.d);
                                        this.cTZ = false;
                                        iC = iD;
                                    } else if (iD > 0) {
                                        if (this.cTJ.cVJ) {
                                            this.cTJ.mK(702);
                                        }
                                        iC = c(this.cTX, iD);
                                        if (System.currentTimeMillis() - this.lastUpdateTime >= 1000) {
                                            this.lastUpdateTime = System.currentTimeMillis();
                                            this.cTJ.aqH();
                                        }
                                    }
                                }
                                if (iC < 0) {
                                    this.cTJ.cw(8, 1);
                                } else {
                                    while (!this.isPlaying && !this.cTR) {
                                        this.cTZ = true;
                                        this.cTY.wait(com.umeng.commonsdk.proguard.c.d);
                                        this.cTZ = false;
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        this.isRunning = false;
        amc();
        aql();
    }

    private void aqe() {
        if (this.cUc != null && this.cUd && this.cTJ.aqE().equals(XMediaplayerJNI.a.NORMAL_FILE)) {
            m.log("flushAllDataInSoundTouch 0");
            SoundTouchDataModel soundTouchDataModel = new SoundTouchDataModel();
            int iA = this.cUc.a(soundTouchDataModel);
            byte[] bArr = soundTouchDataModel.outputDataBuf;
            if (iA == 0 || bArr == null || bArr.length == 0) {
                m.log("flushAllDataInSoundTouch 1");
                return;
            }
            int i = 0;
            if (this.cTV != null && this.cTV.getPlayState() == 3) {
                while (iA > 0 && this.isPlaying && bArr != null && !this.cTR) {
                    if (this.cTV != null && this.cTV.getPlayState() == 3) {
                        int iWrite = this.cTV.write(bArr, i, iA);
                        if (iWrite <= 0) {
                            break;
                        }
                        i += iWrite;
                        iA -= iWrite;
                    }
                }
            }
            m.log("flushAllDataInSoundTouch 2");
        }
    }

    private int c(byte[] bArr, int i) {
        int i2;
        int i3;
        boolean z = true;
        if (this.cTJ.aqM() != this) {
            this.cTR = true;
            return 0;
        }
        if (this.cUc != null && this.cUd && this.cTJ.aqE().equals(XMediaplayerJNI.a.NORMAL_FILE)) {
            SoundTouchDataModel soundTouchDataModel = new SoundTouchDataModel(bArr, i);
            i = this.cUc.a(soundTouchDataModel);
            bArr = soundTouchDataModel.outputDataBuf;
            if (i == 0 || bArr == null || bArr.length == 0) {
                return 0;
            }
        } else {
            z = false;
        }
        if (this.cUa != null && this.cUb && this.cTJ.aqE().equals(XMediaplayerJNI.a.NORMAL_FILE)) {
            bArr = this.cUa.x(bArr);
            if (i == 0 || bArr == null || bArr.length == 0) {
                return 0;
            }
        }
        if (this.cTV == null || this.cTV.getPlayState() != 3) {
            i2 = 0;
            i3 = 0;
        } else {
            i2 = 0;
            i3 = 0;
            while (i > 0 && this.isPlaying && bArr != null && !this.cTR) {
                if (this.cTV != null && this.cTV.getPlayState() == 3) {
                    int iWrite = this.cTV.write(bArr, i2, i);
                    if (iWrite <= 0) {
                        break;
                    }
                    i3 += iWrite;
                    i2 += iWrite;
                    i -= iWrite;
                }
            }
        }
        if (i > 0 && !z) {
            this.cUe = new byte[i];
            System.arraycopy(bArr, i2, this.cUe, 0, i);
        }
        if (i3 > 0 && this.cTJ.cOA != null) {
            byte[] bArr2 = new byte[i3];
            System.arraycopy(bArr, 0, bArr2, 0, i3);
            this.cTJ.cOA.w(bArr2);
        }
        return i3;
    }

    public void aqf() {
        m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread dataReady");
        if (this.cTZ) {
            synchronized (this.cTY) {
                m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread notify");
                this.cTY.notify();
            }
        }
    }

    public synchronized void ama() {
        if (this.cTV == null) {
            return;
        }
        m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread startPlay0");
        if (this.cTV.getPlayState() != 3) {
            aqj();
            m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread startPlay1");
        }
        aqf();
        m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread startPlay isRunning0");
        if (!this.isRunning) {
            m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread startPlay isRunning1");
            this.isRunning = true;
            start();
        }
    }

    public synchronized void amb() {
        if (this.cTV == null) {
            return;
        }
        this.isPlaying = false;
        m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread pausePlay0");
        if (this.cTV.getPlayState() == 3) {
            this.cTV.pause();
            m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread pausePlay1");
        }
    }

    public void aqg() {
        synchronized (this.cTY) {
            this.cUe = null;
            if (this.cTV != null && !this.cTR) {
                this.cTV.flush();
            }
        }
    }

    public void aqh() {
        amb();
        aqg();
    }

    public synchronized void amc() {
        if (this.cTV == null) {
            return;
        }
        this.isPlaying = false;
        m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread stopPlay0");
        if (this.cTV.getPlayState() != 1) {
            this.cTV.stop();
            this.cTV.flush();
            m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread stopPlay1");
        }
    }

    public synchronized void aqi() {
        this.isPlaying = false;
        this.cTR = true;
        m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread releasePlay");
        interrupt();
        if (!this.isRunning) {
            aql();
        }
        synchronized (this.cTY) {
            m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread releasePlay notify");
            this.cTY.notify();
        }
    }

    private synchronized void aqj() {
        if (this.cTV == null) {
            return;
        }
        if (this.cTV.getState() == 1 && this.cTV.getPlayState() != 3) {
            m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread startPlay3");
            this.cTV.play();
            this.isPlaying = true;
            m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread startPlay4");
        } else if (this.cTV != null) {
            m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread startPlay5");
            this.cTV.release();
            aqd();
            this.cTV.play();
            this.isPlaying = true;
            m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread startPlay6");
        } else {
            m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread startPlay7");
            aqd();
            this.cTV.play();
            this.isPlaying = true;
            m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread startPlay8");
        }
    }

    public boolean aqk() {
        return this.cTR;
    }

    private synchronized void aql() {
        this.isPlaying = false;
        this.cTR = true;
        m.f(XMediaplayerJNI.ckV, "AudioTrackPlayThread audioTrackRelease");
        if (this.cTV != null) {
            this.cTV.release();
            this.cTV = null;
        }
        this.cUc = null;
        this.cUa = null;
    }

    public boolean isPlaying() {
        return this.cTV != null && this.cTV.getPlayState() == 3;
    }

    public synchronized void setVolume(float f) {
        this.csU = f;
        if (this.cTV != null && !this.cTR) {
            if (Build.VERSION.SDK_INT >= 21) {
                a(this.cTV, f);
            } else {
                b(this.cTV, f);
            }
        }
    }

    @TargetApi(21)
    private static void a(AudioTrack audioTrack, float f) {
        if (audioTrack != null) {
            audioTrack.setVolume(f * AudioTrack.getMaxVolume());
        }
    }

    private static void b(AudioTrack audioTrack, float f) {
        if (audioTrack == null) {
            return;
        }
        audioTrack.setStereoVolume(AudioTrack.getMaxVolume() * f, f * AudioTrack.getMaxVolume());
    }
}
