package com.ximalaya.ting.android.player;

import android.media.MediaPlayer;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.io.FileDescriptor;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class s implements Handler.Callback, x {
    private u.g cOz;
    private Handler cUS;
    private final HandlerThread cUT;
    private int cdz;
    private String cfi;
    private final Handler mHandler;
    private boolean cUU = false;
    private boolean cUV = false;
    private boolean cUW = false;
    private int ajT = 0;
    private int mDuration = 0;
    private long time = System.currentTimeMillis();
    private boolean cUX = false;
    private XMediaplayerJNI.a cUY = XMediaplayerJNI.a.NORMAL_FILE;
    private boolean cUZ = false;
    private Runnable aVv = new Runnable() { // from class: com.ximalaya.ting.android.player.s.7
        @Override // java.lang.Runnable
        public void run() {
            if (s.this.cOz == null) {
                return;
            }
            if (s.this.cdz == 4 && !s.this.cUV && !s.this.cUU) {
                u.g gVar = s.this.cOz;
                s sVar = s.this;
                gVar.b(sVar, sVar.getCurrentPosition());
            }
            s.this.cUS.postDelayed(s.this.aVv, 1000L);
        }
    };
    public MediaPlayer cPW = new MediaPlayer();

    @Override // com.ximalaya.ting.android.player.x
    public void a(u.f fVar) {
    }

    @Override // com.ximalaya.ting.android.player.x
    public void fz(boolean z) {
    }

    @Override // com.ximalaya.ting.android.player.x
    public void k(float f, float f2, float f3) {
    }

    @Override // com.ximalaya.ting.android.player.x
    public void lZ(String str) {
    }

    public s() {
        this.cPW.setAudioStreamType(3);
        this.cUS = new Handler(Looper.myLooper());
        this.cdz = 1;
        this.cUT = new q(getClass().getSimpleName() + ":Handler", -16);
        this.cUT.start();
        this.mHandler = new Handler(this.cUT.getLooper(), this);
    }

    @Override // com.ximalaya.ting.android.player.x
    public int getPlayState() {
        return this.cdz;
    }

    @Override // com.ximalaya.ting.android.player.x
    public XMediaplayerJNI.a aqE() {
        return this.cUY;
    }

    @Override // com.ximalaya.ting.android.player.x
    public int getCurrentPosition() {
        if (!this.cUU && !this.cUV && !this.cUW && !this.cUX) {
            this.ajT = this.cPW.getCurrentPosition();
        }
        return this.ajT;
    }

    @Override // com.ximalaya.ting.android.player.x
    public int getDuration() {
        int i = this.mDuration;
        if (i != 0) {
            return i;
        }
        if (!this.cUU && !this.cUV && !this.cUW && !this.cUX) {
            this.mDuration = this.cPW.getDuration();
        }
        return this.mDuration;
    }

    @Override // com.ximalaya.ting.android.player.x
    public boolean isPlaying() {
        if (this.cUU || this.cUV || this.cUW || this.cUX) {
            return false;
        }
        return this.cPW.isPlaying();
    }

    @Override // com.ximalaya.ting.android.player.x
    public void pause() {
        this.mHandler.obtainMessage(3).sendToTarget();
    }

    @Override // com.ximalaya.ting.android.player.x
    public void prepareAsync() throws Throwable {
        this.cUW = true;
        mg("prepareAsync");
        this.mHandler.obtainMessage(1).sendToTarget();
    }

    @Override // com.ximalaya.ting.android.player.x
    public void start() throws Throwable {
        mg("start");
        int i = this.cdz;
        if (i == 5 || i == 3) {
            this.mHandler.obtainMessage(0).sendToTarget();
        }
    }

    @Override // com.ximalaya.ting.android.player.x
    public void stop() {
        this.mHandler.obtainMessage(4).sendToTarget();
    }

    @Override // com.ximalaya.ting.android.player.x
    public void release() throws Throwable {
        mg("release");
        resetState();
        this.cUX = true;
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.obtainMessage(5).sendToTarget();
        }
        this.cOz = null;
        if (this.cUT.getLooper() != null) {
            this.cUT.getLooper().quit();
            this.cUT.interrupt();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mg(String str) throws Throwable {
        m.f(u.ckV, str + " nowtime:" + System.currentTimeMillis() + "long:" + (System.currentTimeMillis() - this.time));
        this.time = System.currentTimeMillis();
    }

    @Override // com.ximalaya.ting.android.player.x
    public void reset() throws Throwable {
        this.mDuration = 0;
        if (this.cUZ) {
            mg("reset");
            this.mHandler.obtainMessage(7).sendToTarget();
        }
    }

    @Override // com.ximalaya.ting.android.player.x
    public void seekTo(int i) {
        this.cUU = true;
        this.mHandler.obtainMessage(6, Integer.valueOf(i)).sendToTarget();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        try {
            switch (message.what) {
                case 0:
                    this.cdz = 4;
                    mg("MSG_START start");
                    this.cPW.start();
                    mg("MSG_START end");
                    return true;
                case 1:
                    this.cdz = 2;
                    mg("MSG_PREPARE start");
                    this.cPW.prepareAsync();
                    mg("MSG_PREPARE end");
                    return true;
                case 2:
                default:
                    return false;
                case 3:
                    this.cdz = 5;
                    this.cPW.pause();
                    return true;
                case 4:
                    this.cdz = 6;
                    this.cPW.stop();
                    return true;
                case 5:
                    this.cdz = 9;
                    mg("MSG_RELEASE start");
                    this.cPW.release();
                    mg("MSG_RELEASE end");
                    return true;
                case 6:
                    this.cPW.seekTo(((Integer) message.obj).intValue());
                    return true;
                case 7:
                    this.cdz = 0;
                    mg("MSG_RESET start");
                    this.cPW.reset();
                    resetState();
                    mg("MSG_RESET end");
                    return true;
                case 8:
                    mg("MSG_SET_DATA_SOURCE start");
                    if (message.obj != null) {
                        try {
                            try {
                                this.cPW.setDataSource(message.obj.toString());
                            } catch (IllegalStateException e) {
                                e.printStackTrace();
                            } catch (SecurityException e2) {
                                e2.printStackTrace();
                            }
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        } catch (IllegalArgumentException e4) {
                            e4.printStackTrace();
                        }
                        break;
                    }
                    mg("MSG_SET_DATA_SOURCE end");
                    return true;
            }
        } catch (Exception unused) {
            return true;
        }
    }

    public String getPlayUrl() {
        return this.cfi;
    }

    @Override // com.ximalaya.ting.android.player.x
    public void setDataSource(String str) throws Throwable {
        mg("setDataSource");
        this.mDuration = 0;
        if (str.contains("m3u8")) {
            this.cUY = XMediaplayerJNI.a.M3U8_FILE;
        } else {
            this.cUY = XMediaplayerJNI.a.NORMAL_FILE;
        }
        this.cUZ = true;
        this.mHandler.obtainMessage(8, str).sendToTarget();
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(final u.b bVar) {
        this.cPW.setOnBufferingUpdateListener(new MediaPlayer.OnBufferingUpdateListener() { // from class: com.ximalaya.ting.android.player.s.1
            @Override // android.media.MediaPlayer.OnBufferingUpdateListener
            public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
                u.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.a(s.this, i);
                }
            }
        });
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(final u.c cVar) {
        this.cPW.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.ximalaya.ting.android.player.s.2
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                s.this.cdz = 11;
                u.c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.b(s.this);
                }
            }
        });
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(final u.d dVar) {
        this.cPW.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.ximalaya.ting.android.player.s.3
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                s.this.resetState();
                u.d dVar2 = dVar;
                if (dVar2 == null) {
                    return false;
                }
                boolean zA = dVar2.a(s.this, i, i2, "");
                if (!zA) {
                    s.this.cdz = 8;
                }
                return zA;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetState() {
        this.cUU = false;
        this.cUV = false;
        this.cUW = false;
        this.mDuration = 0;
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(final u.e eVar) throws Throwable {
        m.f(XMediaplayerJNI.ckV, "SMediaPlayer setOnInfoListener");
        this.cPW.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: com.ximalaya.ting.android.player.s.4
            @Override // android.media.MediaPlayer.OnInfoListener
            public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) throws Throwable {
                m.f(XMediaplayerJNI.ckV, "SMediaPlayer OnInfoListener:" + i + "extra:" + i2);
                switch (i) {
                    case 701:
                        s.this.cUV = true;
                        break;
                    case 702:
                        s.this.cUV = false;
                        break;
                }
                u.e eVar2 = eVar;
                if (eVar2 != null) {
                    return eVar2.a(s.this, 10, i);
                }
                return false;
            }
        });
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(final u.h hVar) {
        this.cPW.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.ximalaya.ting.android.player.s.5
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) throws Throwable {
                s.this.mg("onPrepared");
                s.this.cdz = 3;
                s.this.cUW = false;
                s sVar = s.this;
                sVar.mDuration = sVar.cPW.getDuration();
                s sVar2 = s.this;
                sVar2.ajT = sVar2.cPW.getCurrentPosition();
                u.h hVar2 = hVar;
                if (hVar2 != null) {
                    hVar2.a(s.this);
                }
            }
        });
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(final u.i iVar) {
        this.cPW.setOnSeekCompleteListener(new MediaPlayer.OnSeekCompleteListener() { // from class: com.ximalaya.ting.android.player.s.6
            @Override // android.media.MediaPlayer.OnSeekCompleteListener
            public void onSeekComplete(MediaPlayer mediaPlayer) {
                s.this.cUU = false;
                u.i iVar2 = iVar;
                if (iVar2 != null) {
                    iVar2.c(s.this);
                }
            }
        });
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(u.g gVar) {
        this.cOz = gVar;
        if (this.cOz != null) {
            this.cUS.postDelayed(this.aVv, 1000L);
        }
    }

    @Override // com.ximalaya.ting.android.player.x
    public void setVolume(float f, float f2) {
        this.cPW.setVolume(f, f2);
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(FileDescriptor fileDescriptor, String str) {
        this.cUZ = true;
        try {
            this.cPW.setDataSource(fileDescriptor);
        } catch (IOException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        } catch (IllegalStateException e3) {
            e3.printStackTrace();
        }
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(com.ximalaya.ting.android.player.model.a aVar) {
        t.b(aVar);
    }
}
