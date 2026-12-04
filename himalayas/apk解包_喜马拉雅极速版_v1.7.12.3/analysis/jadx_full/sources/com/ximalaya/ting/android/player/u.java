package com.ximalaya.ting.android.player;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import java.io.FileDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public class u extends XMediaplayerJNI implements Handler.Callback {
    private c cOt;
    private h cOu;
    private i cOv;
    private d cOw;
    private e cOx;
    private b cOy;
    private HandlerThread cUT;
    private PowerManager.WakeLock cVm;
    private boolean cVn;
    private a cVo;
    private long cVp;
    private g cVq;
    private volatile int cdz;
    private Context mContext;
    private Handler mHandler;

    public interface b {
        void a(x xVar, int i);
    }

    public interface c {
        void b(x xVar);
    }

    public interface d {
        boolean a(x xVar, int i, int i2, String str);
    }

    public interface e {
        boolean a(x xVar, int i, int i2);
    }

    public interface f {
        void w(byte[] bArr);
    }

    public interface g {
        void b(x xVar, int i);
    }

    public interface h {
        void a(x xVar);
    }

    public interface i {
        void c(x xVar);
    }

    public u(Context context, boolean z) {
        super(context, z);
        this.cVm = null;
        this.cVp = System.currentTimeMillis();
        this.mContext = context.getApplicationContext();
        init();
    }

    private void init() {
        this.cdz = 1;
        this.cUT = new q(getClass().getSimpleName() + ":HandlerForPlayer", -19);
        this.cUT.start();
        this.mHandler = new Handler(this.cUT.getLooper(), this);
        this.mHandler.obtainMessage(10).sendToTarget();
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            this.cVo = new a(this, looperMyLooper);
        } else {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                this.cVo = new a(this, mainLooper);
            } else {
                this.cVo = null;
            }
        }
        m.log("Mediaplayer XMediaPlayer init()");
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI, com.ximalaya.ting.android.player.x
    public void setDataSource(String str) {
        this.mHandler.obtainMessage(8, str).sendToTarget();
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI, com.ximalaya.ting.android.player.x
    public void lZ(String str) {
        this.mHandler.obtainMessage(11, str).sendToTarget();
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI, com.ximalaya.ting.android.player.x
    public void prepareAsync() {
        this.mHandler.obtainMessage(1).sendToTarget();
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI, com.ximalaya.ting.android.player.x
    public void start() {
        fA(true);
        this.mHandler.removeMessages(3);
        this.mHandler.removeMessages(0);
        this.mHandler.obtainMessage(0).sendToTarget();
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI, com.ximalaya.ting.android.player.x
    public void stop() {
        fA(false);
        this.mHandler.removeMessages(3);
        this.mHandler.removeMessages(0);
        this.mHandler.removeMessages(6);
        this.mHandler.obtainMessage(4).sendToTarget();
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI, com.ximalaya.ting.android.player.x
    public void pause() {
        fA(false);
        this.mHandler.removeMessages(3);
        this.mHandler.removeMessages(0);
        this.mHandler.obtainMessage(3).sendToTarget();
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI, com.ximalaya.ting.android.player.x
    public void release() {
        fA(false);
        this.mHandler.removeCallbacksAndMessages(null);
        this.cVo.removeCallbacksAndMessages(null);
        this.cOu = null;
        this.cOy = null;
        this.cOt = null;
        this.cOv = null;
        this.cOw = null;
        this.cOx = null;
        this.cVq = null;
        this.mHandler.obtainMessage(5).sendToTarget();
    }

    private void fA(boolean z) {
        PowerManager.WakeLock wakeLock = this.cVm;
        if (wakeLock != null) {
            if (z && !wakeLock.isHeld()) {
                this.cVm.acquire();
            } else if (!z && this.cVm.isHeld()) {
                this.cVm.release();
            }
        }
        this.cVn = z;
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(FileDescriptor fileDescriptor, String str) {
        setDataSource(str);
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI, com.ximalaya.ting.android.player.x
    public int getCurrentPosition() {
        if (this.cdz == 12) {
            return 0;
        }
        return super.getCurrentPosition();
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI, com.ximalaya.ting.android.player.x
    public int getDuration() {
        if (this.cdz == 12) {
            return 0;
        }
        return super.getDuration();
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI, com.ximalaya.ting.android.player.x
    public boolean isPlaying() {
        return this.cdz != 12 && this.cdz != 3 && super.isPlaying() && this.cdz == 4;
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI, com.ximalaya.ting.android.player.x
    public void reset() throws Throwable {
        fA(false);
        m.f(XMediaplayerJNI.ckV, "handleMessage00 MSG_RESET start send");
        this.mHandler.removeCallbacksAndMessages(null);
        this.cVo.removeCallbacksAndMessages(null);
        this.mHandler.obtainMessage(7).sendToTarget();
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI, com.ximalaya.ting.android.player.x
    public void seekTo(int i2) {
        this.mHandler.removeMessages(6);
        this.mHandler.obtainMessage(6, Integer.valueOf(i2)).sendToTarget();
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI, com.ximalaya.ting.android.player.x
    public void setVolume(float f2, float f3) {
        super.setVolume(f2, f3);
    }

    @Override // com.ximalaya.ting.android.player.x
    public int getPlayState() {
        return this.cdz;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        if (this.cdz == 12) {
            m.f(XMediaplayerJNI.ckV, "handleMessage00 mPlayState NOT_ARCH_SUPPORT");
            return true;
        }
        m.f(XMediaplayerJNI.ckV, "handleMessage00 mPlayState:" + this.cdz);
        try {
            switch (message.what) {
                case 0:
                    m.f(XMediaplayerJNI.ckV, "handleMessage00 STARTED start");
                    this.cdz = 4;
                    super.start();
                    m.f(XMediaplayerJNI.ckV, "handleMessage00 STARTED end");
                    return true;
                case 1:
                    m.f(XMediaplayerJNI.ckV, "handleMessage00 MSG_PREPARE start");
                    this.cdz = 2;
                    super.prepareAsync();
                    m.f(XMediaplayerJNI.ckV, "handleMessage00 MSG_PREPARE end");
                    return true;
                case 2:
                default:
                    return false;
                case 3:
                    if (this.cdz != 8) {
                        m.f(XMediaplayerJNI.ckV, "handleMessage00 MSG_PAUSE start");
                        this.cdz = 5;
                        super.pause();
                        m.f(XMediaplayerJNI.ckV, "handleMessage00 MSG_PAUSE end");
                    }
                    return true;
                case 4:
                    m.f(XMediaplayerJNI.ckV, "handleMessage00 MSG_STOP start");
                    this.cdz = 6;
                    super.stop();
                    m.f(XMediaplayerJNI.ckV, "handleMessage00 MSG_STOP end");
                    return true;
                case 5:
                    m.f(XMediaplayerJNI.ckV, "handleMessage00 MSG_RELEASE start");
                    this.cdz = 9;
                    super.release();
                    this.cUT.getLooper().quit();
                    this.cUT.interrupt();
                    m.f(XMediaplayerJNI.ckV, "handleMessage00 MSG_RELEASE end");
                    return true;
                case 6:
                    m.f(XMediaplayerJNI.ckV, "handleMessage00 MSG_SEEK_TO start");
                    super.seekTo(((Integer) message.obj).intValue());
                    m.f(XMediaplayerJNI.ckV, "handleMessage00 MSG_SEEK_TO end");
                    return true;
                case 7:
                    m.f(XMediaplayerJNI.ckV, "handleMessage00 MSG_RESET start");
                    this.cdz = 0;
                    super.reset();
                    m.f(XMediaplayerJNI.ckV, "handleMessage00 MSG_RESET end");
                    this.cdz = 0;
                    return true;
                case 8:
                    if (message.obj != null) {
                        super.setDataSource(message.obj.toString());
                    }
                    return true;
                case 9:
                    m.f(XMediaplayerJNI.ckV, "handleMessage00 MSG_COMPLETE start");
                    this.cdz = 11;
                    super.aqI();
                    m.f(XMediaplayerJNI.ckV, "handleMessage00 MSG_COMPLETE end");
                    return true;
                case 10:
                    m.f(XMediaplayerJNI.ckV, "Mediaplayer handleMessage00 MSG_INIT start");
                    aqJ();
                    m.f(XMediaplayerJNI.ckV, "Mediaplayer handleMessage00 MSG_INIT end");
                    return true;
                case 11:
                    if (message.obj != null) {
                        super.lZ(message.obj.toString());
                    }
                    return true;
            }
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI
    public final void aqF() throws Throwable {
        super.aqF();
        this.cdz = 3;
        a aVar = this.cVo;
        if (aVar != null) {
            aVar.obtainMessage(1).sendToTarget();
        }
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI
    public final void aqG() throws Throwable {
        m.f(ckV, "onSeekCompletedInner");
        a aVar = this.cVo;
        if (aVar != null) {
            aVar.obtainMessage(4).sendToTarget();
        }
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI
    public final void mK(int i2) {
        if (this.cdz == 4 || this.cdz == 2) {
            if (i2 == 701) {
                this.cVJ = true;
            } else if (i2 == 702) {
                this.cVJ = false;
            }
            a aVar = this.cVo;
            if (aVar != null) {
                aVar.obtainMessage(200, i2, i2).sendToTarget();
            }
        }
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI
    public void h(int i2, int i3, String str) throws Throwable {
        if (i3 == -1011) {
            this.cdz = 12;
            m.f(XMediaplayerJNI.ckV, "onErrorInner mPlayState NOT_ARCH_SUPPORT");
        } else {
            m.f(XMediaplayerJNI.ckV, "onErrorInner errorCode:" + i2 + "extra:" + i3);
            this.cdz = 8;
        }
        super.h(i2, i3, str);
        fA(false);
        a aVar = this.cVo;
        if (aVar != null) {
            aVar.obtainMessage(100, i2, i3, str).sendToTarget();
        }
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI
    public final void cw(int i2, int i3) throws Throwable {
        if (i3 == -1011) {
            this.cdz = 12;
            m.f(XMediaplayerJNI.ckV, "onErrorInner mPlayState NOT_ARCH_SUPPORT");
        } else {
            m.f(XMediaplayerJNI.ckV, "onErrorInner errorCode:" + i2 + "extra:" + i3);
            this.cdz = 8;
        }
        super.cw(i2, i3);
        fA(false);
        a aVar = this.cVo;
        if (aVar != null) {
            aVar.obtainMessage(100, i2, i3).sendToTarget();
        }
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI
    public final void aqH() {
        a aVar = this.cVo;
        if (aVar != null) {
            aVar.removeMessages(TbsListener.ErrorCode.APK_PATH_ERROR);
            this.cVo.obtainMessage(TbsListener.ErrorCode.APK_PATH_ERROR).sendToTarget();
        }
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI
    public final void aqI() {
        fA(false);
        this.mHandler.obtainMessage(9).sendToTarget();
        a aVar = this.cVo;
        if (aVar != null) {
            aVar.obtainMessage(2).sendToTarget();
        }
    }

    @Override // com.ximalaya.ting.android.player.XMediaplayerJNI
    public final void mL(int i2) {
        if (this.cVo == null || System.currentTimeMillis() - this.cVp < 1000) {
            return;
        }
        this.cVp = System.currentTimeMillis();
        this.cVo.removeMessages(3);
        this.cVo.obtainMessage(3, i2, 0).sendToTarget();
    }

    private class a extends Handler {
        private u cVr;

        public a(u uVar, Looper looper) {
            super(looper);
            this.cVr = uVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws Throwable {
            if (u.this.cdz == 12 && message.what != 100) {
                m.f(XMediaplayerJNI.ckV, "handleMessage11 mPlayState NOT_ARCH_SUPPORT");
            }
            m.f(XMediaplayerJNI.ckV, "handleMessage11 mPlayState:" + u.this.cdz + " msg.what:" + message.what);
            int i = message.what;
            switch (i) {
                case 0:
                    break;
                case 1:
                    if (u.this.cOu != null) {
                        u.this.cOu.a(this.cVr);
                    }
                    break;
                case 2:
                    if (u.this.cOt != null) {
                        u.this.cOt.b(this.cVr);
                    }
                    break;
                case 3:
                    if (u.this.cOy != null) {
                        u.this.cOy.a(this.cVr, message.arg1);
                    }
                    break;
                case 4:
                    if (u.this.cOv != null) {
                        u.this.cOv.c(this.cVr);
                    }
                    break;
                default:
                    switch (i) {
                        case 6:
                        case 7:
                        case 8:
                            break;
                        case 9:
                            break;
                        default:
                            switch (i) {
                                case 99:
                                    break;
                                case 100:
                                    m.f(XMediaplayerJNI.ckV, "Error (" + message.arg1 + Constants.ACCEPT_TIME_SEPARATOR_SP + message.arg2 + ")");
                                    boolean zA = false;
                                    if (u.this.cOw != null) {
                                        zA = u.this.cOw.a(this.cVr, message.arg1, message.arg2, message.obj instanceof String ? (String) message.obj : "");
                                    }
                                    if (u.this.cOt != null && !zA) {
                                        u.this.cOt.b(this.cVr);
                                        break;
                                    }
                                    break;
                                default:
                                    switch (i) {
                                        case 200:
                                            if (u.this.cOx != null) {
                                                u.this.cOx.a(this.cVr, message.arg1, message.arg2);
                                            }
                                            break;
                                        case TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM /* 201 */:
                                            break;
                                        case TbsListener.ErrorCode.APK_PATH_ERROR /* 202 */:
                                            if (u.this.cVq != null && !u.this.aqL()) {
                                                g gVar = u.this.cVq;
                                                u uVar = this.cVr;
                                                gVar.b(uVar, uVar.getCurrentPosition());
                                                break;
                                            }
                                            break;
                                        default:
                                            m.f(XMediaplayerJNI.ckV, "Unknown message type " + message.what);
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(h hVar) {
        this.cOu = hVar;
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(c cVar) {
        this.cOt = cVar;
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(b bVar) {
        this.cOy = bVar;
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(i iVar) {
        this.cOv = iVar;
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(d dVar) {
        this.cOw = dVar;
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(e eVar) {
        this.cOx = eVar;
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(g gVar) {
        this.cVq = gVar;
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(com.ximalaya.ting.android.player.model.a aVar) {
        t.b(aVar);
    }
}
