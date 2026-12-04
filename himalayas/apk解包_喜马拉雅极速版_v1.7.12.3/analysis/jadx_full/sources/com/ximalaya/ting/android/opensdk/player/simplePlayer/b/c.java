package com.ximalaya.ting.android.opensdk.player.simplePlayer.b;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class c implements com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a {
    private static int cQK = 1000;
    private com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a cQL;
    private String cQM;
    private boolean cQN;
    private int cQP;
    private int cQQ;
    private long cQR;
    private int cQS;
    private boolean cQU;
    private boolean cQV;
    private boolean cQW;
    private com.ximalaya.ting.android.opensdk.player.simplePlayer.a cQX;
    private a cQY;
    private String cfi;
    private boolean zn;
    private int mE = 0;
    private int cQO = 0;
    private int cQT = 0;

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
    public void Kn() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
    public void lw(String str) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
    public void ly(String str) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
    public void lz(String str) {
    }

    class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 0) {
                return;
            }
            aoT();
        }

        private boolean cu(int i, int i2) {
            return i > 0 && Math.abs(i - i2) < c.cQK;
        }

        private void aoT() {
            if (c.this.aoV() == null || c.this.aoX() != 3) {
                c.this.apf();
                return;
            }
            int duration = (int) c.this.getDuration();
            int iAou = (int) c.this.aou();
            if (c.this.cQN || !cu(duration, iAou)) {
                c.this.cQT = 0;
            } else {
                Log.d("SimplePlayerService", "handleProgressUpdate: checkLastCount ==> mLastCount = mLastCount + 1;");
                c.this.cQT++;
            }
            if (!c.this.apb()) {
                c.this.cQX.ct(iAou, duration);
                return;
            }
            if (c.this.aoX() == 3) {
                c.this.reset();
            }
            c.this.cQX.b(c.this.aoV());
            c.this.cQT = 0;
        }
    }

    private c() {
    }

    public static com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a aoY() {
        return new c();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a
    public com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aoV() {
        return this.cQL;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a
    public void aoW() {
        if (this.cQX == null) {
            this.cQX = new com.ximalaya.ting.android.opensdk.player.simplePlayer.a(this);
        }
        c((b) this);
        this.cQY = new a(Looper.getMainLooper());
        this.cQN = false;
    }

    private void setState(int i) {
        this.mE = i;
    }

    private com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aoZ() {
        reset();
        com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVarAov = com.ximalaya.ting.android.opensdk.player.simplePlayer.a.b.INS.aov();
        e(aVarAov);
        aVarAov.setLooping(false);
        setState(0);
        return aVarAov;
    }

    private void e(com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVar) {
        if (aVar != null) {
            aVar.a((com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.InterfaceC0279a) this.cQX);
            aVar.a((com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.e) this.cQX);
            aVar.a((com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.d) this.cQX);
            aVar.a((com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.b) this.cQX);
            aVar.a((com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.c) this.cQX);
            aVar.a((com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.f) this.cQX);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a
    public long aou() {
        com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVar = this.cQL;
        if (aVar != null) {
            return aVar.aou();
        }
        return 0L;
    }

    public String PW() {
        return this.cfi;
    }

    public long getDuration() {
        com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVar = this.cQL;
        if (aVar == null) {
            return 0L;
        }
        long duration = aVar.getDuration();
        if (duration > 0) {
            this.cQR = duration;
        }
        return this.cQR;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a
    public int aoX() {
        return this.mE;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a
    public boolean isPlaying() {
        com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVar = this.cQL;
        return aVar != null && aVar.isPlaying();
    }

    public boolean isPaused() {
        return this.zn;
    }

    public boolean apa() {
        return this.mE == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean apb() {
        return this.cQT > 10;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a
    public void pause() {
        Log.i("SimplePlayerService", "pause: begin -- url " + this.cQM);
        com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVar = this.cQL;
        if (aVar != null) {
            try {
                aVar.pause();
                this.zn = true;
            } catch (Throwable th) {
                Log.e("SimplePlayerService", "pause: " + th.getMessage());
            }
        }
        if (this.mE == 1) {
            this.cQV = true;
        } else {
            this.cQV = false;
        }
        this.cQO = this.mE;
        setState(6);
        this.cQX.lu(PW());
        Log.i("SimplePlayerService", "pause: end -- url " + this.cQM);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a
    public void mD(int i) {
        cQK = i;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a
    public void reset() {
        Log.i("SimplePlayerService", "reset: begin -- url " + PW());
        this.cQP = 0;
        this.cQR = 0L;
        this.cQW = false;
        setState(0);
        this.cQV = false;
        this.zn = false;
        com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVar = this.cQL;
        if (aVar != null) {
            aVar.reset();
            this.cQL.release();
            this.cQL = null;
        }
        Log.i("SimplePlayerService", "reset: end -- url " + PW());
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a
    public void seekTo(int i) {
        com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVar = this.cQL;
        if (aVar != null) {
            aVar.seekTo(i);
            setState(9);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a
    public void setDataSource(String str) {
        e(str, new Bundle());
    }

    public void e(String str, Bundle bundle) {
        this.cfi = str;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a
    public void setLooping(boolean z) {
        this.cQN = z;
        com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVar = this.cQL;
        if (aVar != null) {
            aVar.setLooping(this.cQN);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a
    public boolean isLooping() {
        return this.cQN;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a
    public void setSpeed(float f) {
        com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVar = this.cQL;
        if (aVar != null) {
            aVar.setSpeed(f);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a
    public void setStartPosition(int i) {
        Log.i("SimplePlayerService", "setStartPosition: " + i);
        this.cQP = i;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a
    public void setVolume(float f, float f2) {
        Log.i("SimplePlayerService", "setVolume: l " + f + " r " + f2);
        com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVar = this.cQL;
        if (aVar != null) {
            aVar.setVolume(f, f2);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a
    public void start() {
        Log.i("SimplePlayerService", "start: begin url " + PW());
        this.cQW = false;
        this.cQV = false;
        if (!TextUtils.isEmpty(this.cfi)) {
            if (apa() && this.cQL != null && TextUtils.equals(this.cfi, this.cQM)) {
                Log.w("SimplePlayerService", "start: play the same url " + this.cQM);
            } else if ((isPaused() || this.cQU) && !TextUtils.isEmpty(this.cfi) && this.cQL != null && TextUtils.equals(this.cfi, this.cQM)) {
                Log.w("SimplePlayerService", "start: resume play after seek complete");
                this.cQX.lt(this.cfi);
                this.cQL.start();
                if (this.cQO == 4) {
                    setState(4);
                    this.cQO = 0;
                } else {
                    setState(3);
                }
                apf();
                this.zn = false;
            } else {
                this.cQQ = -1;
                apc();
            }
        }
        Log.i("SimplePlayerService", "start: end url " + PW());
    }

    private void apc() {
        this.cQR = 0L;
        this.cQL = aoZ();
        setState(1);
        this.cQM = this.cfi;
        com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVar = this.cQL;
        if (aVar != null) {
            try {
                aVar.setDataSource(this.cQM);
                if (Build.VERSION.SDK_INT == 19) {
                    try {
                        this.cQL.prepareAsync();
                    } catch (Exception e) {
                        this.cQX.H(-1, e.getMessage());
                    }
                } else {
                    this.cQL.prepareAsync();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                setState(11);
                this.cQX.H(-1, e2.getMessage());
            }
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a
    public void stop() {
        Log.i("SimplePlayerService", "stop: stop start");
        this.cQR = 0L;
        this.cQQ = 0;
        this.cQW = false;
        this.zn = false;
        ape();
        reset();
        setState(7);
        this.cQX.lv(PW());
        Log.i("SimplePlayerService", "stop: stop end");
    }

    private void mE(int i) {
        this.cQQ = i;
        if (apd() && this.cQL != null) {
            setState(9);
            this.cQL.seekTo(i);
        } else if (this.mE == 1 && this.cQL != null) {
            Log.i("SimplePlayerService", "seekToInner: state is preparing");
        } else {
            this.cQX.H(-1, "seekToInner error");
        }
    }

    private boolean apd() {
        int i = this.mE;
        return (i == 1 || i == 11 || i == 7 || i == 0) ? false : true;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
    public void lx(String str) {
        this.zn = false;
        int i = this.mE;
        if (i == 1 || i == 3 || i == 5 || i == 4) {
            int i2 = this.mE;
            setState(2);
            if (this.cQP > 0) {
                long duration = getDuration();
                int i3 = this.cQP;
                if (i3 <= duration) {
                    duration = i3;
                }
                mE((int) duration);
                this.cQP = 0;
            } else if (this.cQQ > 0) {
                long duration2 = getDuration();
                int i4 = this.cQQ;
                if (i4 <= duration2) {
                    duration2 = i4;
                }
                mE((int) duration2);
            }
            if (this.cQL != null) {
                com.ximalaya.ting.android.opensdk.player.simplePlayer.a aVar = this.cQX;
                if (aVar != null) {
                    aVar.lt(PW());
                }
                this.cQL.start();
                setState(3);
                apf();
            }
            if (i2 == 6) {
                stop();
                return;
            }
            return;
        }
        Log.i("SimplePlayerService", "onPrepared: onPrepared stop");
        stop();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
    public void lA(String str) {
        setState(7);
        this.cQV = false;
        this.cQW = false;
    }

    private void ape() {
        this.cQY.removeMessages(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void apf() {
        this.cQY.sendEmptyMessageDelayed(0, cQK);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
    public void lB(String str) {
        this.zn = false;
        this.cQV = false;
        setState(8);
        ape();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
    public void jp(int i) {
        this.cQS = i;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
    public void bK(int i, int i2) {
        ape();
        if (isPlaying()) {
            apf();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
    public void aoS() {
        if (this.mE == 9) {
            try {
                if (!isPlaying()) {
                    this.cQU = true;
                    start();
                    this.cQU = false;
                }
                this.cQV = false;
                setState(3);
            } catch (Throwable unused) {
                setState(11);
            }
        } else if (isPlaying()) {
            setState(3);
        } else if (isPaused()) {
            if (this.mE == 1) {
                this.cQV = true;
            } else {
                this.cQV = false;
            }
            setState(6);
        } else if (this.mE != 1) {
            setState(10);
        }
        Log.w("SimplePlayerService", "onSeekComplete: " + this.mE);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
    public boolean I(int i, String str) {
        if (!this.cQV) {
            this.cQQ = 0;
            this.zn = false;
            this.cQW = false;
            ape();
            setState(11);
            this.cQV = false;
            Log.e("SimplePlayerService", "onError: i: " + i + " msg: " + str);
        }
        return false;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a
    public void c(b bVar) {
        com.ximalaya.ting.android.opensdk.player.simplePlayer.a aVar = this.cQX;
        if (aVar != null) {
            aVar.a(bVar);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a
    public void b(b bVar) {
        com.ximalaya.ting.android.opensdk.player.simplePlayer.a aVar = this.cQX;
        if (aVar != null) {
            aVar.b(bVar);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a
    public boolean b(com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVar, int i, int i2) {
        switch (i) {
            case 701:
                if (!isPaused()) {
                    setState(4);
                    this.cQX.lr(PW());
                }
                this.cQV = false;
                break;
            case 702:
                if (isPaused()) {
                    setState(5);
                    this.cQX.ls(PW());
                } else {
                    setState(3);
                }
                this.cQV = false;
                break;
        }
        return true;
    }
}
