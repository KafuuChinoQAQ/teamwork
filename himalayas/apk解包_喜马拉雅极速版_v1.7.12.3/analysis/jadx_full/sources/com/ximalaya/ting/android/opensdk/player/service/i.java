package com.ximalaya.ting.android.opensdk.player.service;

import android.content.Context;
import android.text.TextUtils;
import com.ximalaya.ting.android.opensdk.httputil.Config;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.player.XMediaplayerJNI;
import com.ximalaya.ting.android.player.u;
import com.ximalaya.ting.android.player.x;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    public static float cOI;
    public static long cOJ;
    public static long cjd;
    private int Ls;
    private Context cKH;
    private Config cKo;
    private u.f cOA;
    private c cOB;
    private String cOD;
    private a cOH;
    private int cOK;
    private x cOs;
    private u.c cOt;
    private u.h cOu;
    private u.i cOv;
    private u.d cOw;
    private u.e cOx;
    private u.b cOy;
    private u.g cOz;
    private int mDuration;
    private volatile int mE;
    private boolean cOC = true;
    private boolean cOE = false;
    private boolean cOF = false;
    private boolean cOG = false;
    private boolean cOL = false;
    private PlayableModel cOM = null;
    private int cON = 0;
    private volatile boolean cOO = true;
    private float cOP = 1.0f;
    private float cOQ = 0.0f;
    private float cOR = 1.0f;

    public interface a {
        void kE(int i);
    }

    public void fg(boolean z) {
        this.cOF = z;
    }

    public boolean ali() {
        return this.cOF;
    }

    public i(Context context) {
        this.cKH = context.getApplicationContext();
    }

    public void d(Config config) {
        com.ximalaya.ting.android.xmutil.d.d("XmPlayerControl", "setProxy " + config);
        this.cKo = config;
        x xVar = this.cOs;
        if (xVar != null) {
            xVar.a(com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.b(config));
        }
    }

    public static void anG() {
        cjd = 0L;
        cOI = 0.0f;
    }

    public void setVolume(float f, float f2) {
        x xVar = this.cOs;
        if (xVar == null) {
            return;
        }
        xVar.setVolume(f, f2);
    }

    public int anH() {
        switch (this.mE) {
            case 3:
            case 4:
            case 5:
            case 6:
                return this.cOs.getCurrentPosition();
            default:
                return 0;
        }
    }

    public String amT() {
        return this.cOD;
    }

    public void ln(String str) {
        this.cOD = str;
    }

    public synchronized boolean alq() {
        return !TextUtils.isEmpty(this.cOD) && this.cOD.contains("http://");
    }

    public boolean v(String str, int i) {
        this.cOC = false;
        return w(str, i);
    }

    public void fp(boolean z) {
        this.cOC = z;
    }

    public boolean w(String str, int i) {
        com.ximalaya.ting.android.xmutil.d.logToSd("PlayerControl init 17:" + System.currentTimeMillis());
        this.cOG = false;
        if (TextUtils.isEmpty(str) || "null".equals(str)) {
            this.cOD = null;
            x xVar = this.cOs;
            if (xVar != null) {
                xVar.reset();
                this.mE = 0;
                this.mDuration = 0;
                this.cON = 0;
            }
            if (XmPlayerService.anZ() != null && XmPlayerService.anZ().cPe != null) {
                this.cOM = XmPlayerService.anZ().cPe.anp();
            }
            PlayableModel playableModel = this.cOM;
            if (playableModel instanceof Track) {
                Track track = (Track) playableModel;
                if (this.cOB != null && track.canPlayTrack() && track.getType() != 4) {
                    if (track.getPlayInfoErrorResponseInfo() != null && track.getPlayInfoErrorResponseInfo().getCode() == 726) {
                        this.cOB.a(new XmPlayerException(track.getPlayInfoErrorResponseInfo().getCode(), track.getPlayInfoErrorResponseInfo().getMessage()));
                    } else {
                        this.cOB.a(new XmPlayerException(612, "播放地址为空"));
                    }
                }
            }
            return false;
        }
        com.ximalaya.ting.android.xmutil.d.logToSd("PlayerControl init 18:" + System.currentTimeMillis());
        this.Ls = i;
        if (!TextUtils.isEmpty(this.cOD) && str.equals(this.cOD)) {
            com.ximalaya.ting.android.xmutil.d.logToSd("PlayerControl init 18-1 State:" + this.mE + " " + System.currentTimeMillis());
            switch (this.mE) {
                case 0:
                case 4:
                case 7:
                case 8:
                    anK();
                    return true;
                case 1:
                    this.cOs.prepareAsync();
                    this.mE = 9;
                    return true;
                case 2:
                case 3:
                case 6:
                default:
                    return true;
                case 5:
                    play();
                    return true;
            }
        }
        com.ximalaya.ting.android.xmutil.d.logToSd("PlayerControl init 18-2 State:" + this.mE + " " + System.currentTimeMillis());
        this.cOD = str;
        anK();
        return true;
    }

    public PlayableModel anI() {
        return this.cOM;
    }

    public void anJ() {
        x xVar = this.cOs;
        if (xVar != null) {
            xVar.reset();
            this.mE = 1;
            this.cOD = null;
            this.cON = 0;
        }
    }

    private void anK() throws Throwable {
        com.ximalaya.ting.android.xmutil.d.logToSd("PlayerControl initPlayerDataSource:" + System.currentTimeMillis());
        x xVar = this.cOs;
        if (xVar == null) {
            this.cOs = anR();
        } else {
            xVar.reset();
            anN();
        }
        this.cOs.setDataSource(this.cOD);
        this.mE = 1;
        this.cOs.prepareAsync();
        this.mE = 9;
        c cVar = this.cOB;
        if (cVar != null) {
            cVar.Km();
        }
        this.mDuration = 0;
        this.cON = 0;
        if (XmPlayerService.anZ() == null || XmPlayerService.anZ().cPe == null) {
            return;
        }
        this.cOM = XmPlayerService.anZ().cPe.anp();
    }

    public int anL() {
        return this.cON;
    }

    private void anM() {
        x xVar = this.cOs;
        if (xVar == null) {
            return;
        }
        xVar.a((u.b) null);
        this.cOs.a((u.c) null);
        this.cOs.a((u.h) null);
        this.cOs.a((u.i) null);
        this.cOs.a((u.d) null);
        this.cOs.a((u.e) null);
        this.cOs.a((u.g) null);
        this.cOs.a((u.f) null);
    }

    private void anN() {
        x xVar = this.cOs;
        if (xVar == null) {
            return;
        }
        xVar.a(this.cOy);
        this.cOs.a(this.cOt);
        this.cOs.a(this.cOu);
        this.cOs.a(this.cOv);
        this.cOs.a(this.cOw);
        this.cOs.a(this.cOx);
        this.cOs.a(this.cOz);
        this.cOs.a(this.cOA);
    }

    public boolean x(String str, int i) {
        this.cOC = true;
        return w(str, i);
    }

    public boolean play() {
        return fq(false);
    }

    public boolean fq(boolean z) {
        XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
        if (xmPlayerServiceAnZ == null || this.cOs == null) {
            return false;
        }
        if (z) {
            xmPlayerServiceAnZ.fu(false);
        }
        int i = this.mE;
        if (i == 9) {
            fp(true);
            return true;
        }
        switch (i) {
            case 1:
                this.cOs.prepareAsync();
                this.mE = 9;
                return true;
            case 2:
            case 5:
            case 6:
                if (xmPlayerServiceAnZ.aod()) {
                    xmPlayerServiceAnZ.fu(false);
                    return true;
                }
                xmPlayerServiceAnZ.aoc();
                if (!this.cOF) {
                    this.cOs.start();
                }
                int i2 = this.Ls;
                if (i2 > 0) {
                    this.cOs.seekTo(i2);
                    this.Ls = 0;
                }
                this.mE = 3;
                c cVar = this.cOB;
                if (cVar == null) {
                    return true;
                }
                cVar.Kh();
                return true;
            case 3:
                return true;
            case 4:
                return false;
            default:
                return false;
        }
    }

    public boolean pause() {
        return fr(true);
    }

    public boolean fr(boolean z) {
        if (this.mE != 3) {
            return false;
        }
        this.cOs.pause();
        this.mE = 5;
        c cVar = this.cOB;
        if (cVar != null) {
            if (z) {
                cVar.Ki();
            }
            if (!this.cOs.isPlaying()) {
                this.cOB.Kn();
            }
        }
        return true;
    }

    public boolean anO() {
        switch (this.mE) {
            case 1:
            case 9:
                return true;
            case 2:
            case 3:
            case 5:
            case 6:
                this.cOs.stop();
                this.mE = 4;
                c cVar = this.cOB;
                if (cVar == null) {
                    return true;
                }
                cVar.Kj();
                return true;
            case 4:
            case 7:
            case 8:
            default:
                return false;
        }
    }

    public void release() {
        this.mE = 8;
        anQ();
        this.cOP = 1.0f;
        this.cOQ = 0.0f;
        this.cOR = 1.0f;
    }

    public int getDuration() {
        return this.mDuration;
    }

    public boolean mr(int i) {
        Track track = (Track) this.cOM;
        if (track.isAudition() && i >= track.getSampleDuration() * 1000) {
            pause();
            this.cOz.b(this.cOs, track.getSampleDuration() * 1000);
            this.cOt.b(this.cOs);
            return false;
        }
        this.cOK = i;
        this.cOL = true;
        switch (this.mE) {
            case 0:
                if (this.cOG) {
                    this.cOG = false;
                    int playState = this.cOs.getPlayState();
                    if (playState == 3 || playState == 7 || playState == 4 || playState == 5 || playState == 11) {
                        this.mE = 6;
                        play();
                        this.cOs.seekTo(i);
                    }
                    return true;
                }
                break;
            case 1:
            case 4:
            case 7:
            case 8:
            default:
                return false;
            case 2:
            case 3:
            case 5:
                this.cOs.seekTo(i);
                return true;
            case 6:
                this.cOs.start();
                c cVar = this.cOB;
                if (cVar != null) {
                    cVar.Kh();
                }
                this.cOs.seekTo(i);
                return true;
            case 9:
                break;
        }
        this.Ls = i;
        return true;
    }

    public int anP() {
        return this.mE;
    }

    public void d(c cVar) {
        this.cOB = cVar;
    }

    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(Unknown Source)
    	at java.base/java.util.HashMap.getNode(Unknown Source)
    	at java.base/java.util.HashMap.containsKey(Unknown Source)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    private void anQ() {
        if (this.cOs == null) {
            return;
        }
        try {
            try {
                anM();
                this.cOs.stop();
                try {
                    this.cOs.release();
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                }
            } catch (IllegalStateException e2) {
                e2.printStackTrace();
                try {
                    this.cOs.release();
                } catch (Exception e3) {
                    e = e3;
                    e.printStackTrace();
                }
            }
            this.cOs = null;
        } catch (Throwable th) {
            try {
                this.cOs.release();
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            this.cOs = null;
            throw th;
        }
    }

    private x anR() {
        this.cOs = e.fd(this.cKH);
        anS();
        anN();
        this.cOs.a(com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.b(this.cKo));
        this.cOs.k(this.cOP, this.cOQ, this.cOR);
        return this.cOs;
    }

    private void anS() {
        if (this.cOt == null) {
            this.cOt = new u.c() { // from class: com.ximalaya.ting.android.opensdk.player.service.i.1
                @Override // com.ximalaya.ting.android.player.u.c
                public void b(x xVar) throws Throwable {
                    com.ximalaya.ting.android.xmutil.d.logToSd("XmPlayerControl onCompletion:" + System.currentTimeMillis());
                    if (i.this.anP() != 5 || XmPlayerService.anZ() == null || XmPlayerService.anZ().aoe() == null || !XmPlayerService.anZ().aoe().amh()) {
                        if (i.this.cOM != null) {
                            Track track = (Track) i.this.cOM;
                            com.ximalaya.ting.android.xmutil.d.logToSd("XmPlayerControl onCompletion track:" + track.toString());
                            if (track.isAudition()) {
                                i.this.mE = 0;
                                i.this.cOG = true;
                            } else {
                                i.this.mE = 6;
                            }
                        } else {
                            i.this.mE = 6;
                        }
                        if (i.this.cOB != null) {
                            i.this.cOB.Kk();
                        }
                    }
                }
            };
        }
        if (this.cOu == null) {
            this.cOu = new u.h() { // from class: com.ximalaya.ting.android.opensdk.player.service.i.2
                @Override // com.ximalaya.ting.android.player.u.h
                public void a(x xVar) throws Throwable {
                    com.ximalaya.ting.android.xmutil.d.logToSd("XmPlayerControl onPrepared:" + System.currentTimeMillis());
                    if (i.this.cOM != null) {
                        com.ximalaya.ting.android.xmutil.d.logToSd("XmPlayerControl onPrepared track:" + ((Track) i.this.cOM).toString());
                    }
                    i.this.mE = 2;
                    i.this.mDuration = xVar.getDuration();
                    if (i.this.cOB != null) {
                        i.this.cOB.Kl();
                    }
                    if (!i.this.cOC) {
                        i.this.cOC = true;
                    } else {
                        i.this.play();
                    }
                    i.this.anT();
                }
            };
        }
        if (this.cOv == null) {
            this.cOv = new u.i() { // from class: com.ximalaya.ting.android.opensdk.player.service.i.3
                @Override // com.ximalaya.ting.android.player.u.i
                public void c(x xVar) {
                    int unused = i.this.mE;
                    if (i.this.cOL) {
                        i.cOJ = i.this.cOK;
                        if (i.this.cOH != null) {
                            i.this.cOH.kE(i.this.cOK);
                        }
                        i.this.cOL = false;
                    }
                }
            };
        }
        if (this.cOw == null) {
            this.cOw = new u.d() { // from class: com.ximalaya.ting.android.opensdk.player.service.i.4
                @Override // com.ximalaya.ting.android.player.u.d
                public boolean a(x xVar, int i, int i2, String str) throws Throwable {
                    com.ximalaya.ting.android.xmutil.d.logToSd("XmPlayerControl onError what:" + i + " extra:" + i2 + " time:" + System.currentTimeMillis());
                    if (i.this.cOM != null) {
                        com.ximalaya.ting.android.xmutil.d.logToSd("XmPlayerControl onError track:" + ((Track) i.this.cOM).toString());
                    }
                    i.this.mE = 7;
                    if (i.this.cOC && i.this.cOB != null) {
                        if (TextUtils.isEmpty(str)) {
                            i.this.cOB.a(new XmPlayerException(i, i2));
                        } else {
                            i.this.cOB.a(new XmPlayerException(i, str));
                        }
                    }
                    return true;
                }
            };
        }
        if (this.cOx == null) {
            this.cOx = new u.e() { // from class: com.ximalaya.ting.android.opensdk.player.service.i.5
                @Override // com.ximalaya.ting.android.player.u.e
                public boolean a(x xVar, int i, int i2) {
                    boolean z = true;
                    if (i == 701) {
                        i.this.cOE = true;
                    } else if (i == 702) {
                        i.this.cOE = false;
                    } else {
                        z = false;
                    }
                    if (i.this.cOB != null) {
                        if (i.this.cOE) {
                            i.this.cOB.Km();
                        } else {
                            i.this.cOB.Kn();
                        }
                    }
                    return z;
                }
            };
        }
        if (this.cOy == null) {
            this.cOy = new u.b() { // from class: com.ximalaya.ting.android.opensdk.player.service.i.6
                @Override // com.ximalaya.ting.android.player.u.b
                public void a(x xVar, int i) {
                    i.this.cON = i;
                    if (i.this.cOB != null) {
                        i.this.cOB.jp(i);
                    }
                }
            };
        }
        if (this.cOz == null) {
            this.cOz = new u.g() { // from class: com.ximalaya.ting.android.opensdk.player.service.i.7
                @Override // com.ximalaya.ting.android.player.u.g
                public void b(x xVar, int i) {
                    if (!xVar.aqE().equals(XMediaplayerJNI.a.HLS_FILE)) {
                        int duration = xVar.getDuration();
                        if (duration <= 0 || i.this.cOB == null) {
                            return;
                        }
                        int i2 = i - ((int) i.cOJ);
                        if (i2 > 0 && i2 <= 4000) {
                            i.cjd = (i.cjd + ((long) i)) - ((long) ((int) i.cOJ));
                            i.cOI += i2 / i.this.cOP;
                        }
                        i.cOJ = i;
                        com.ximalaya.ting.android.opensdk.player.e.i.apu().a(i.cjd, i.cOI);
                        i.this.cOB.bK(i, duration);
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis() - i.cOJ;
                    if (jCurrentTimeMillis > 0) {
                        i.cjd += jCurrentTimeMillis;
                        i.cOI += jCurrentTimeMillis / i.this.cOP;
                        com.ximalaya.ting.android.opensdk.player.e.i.apu().a(i.cjd, i.cOI);
                        i.cOJ = System.currentTimeMillis();
                    }
                    i.this.cOB.bK(0, 0);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void anT() {
        Track trackAnn;
        if (XmPlayerService.anZ() == null || XmPlayerService.anZ().cPe == null || (trackAnn = XmPlayerService.anZ().cPe.ann()) == null || !TextUtils.isEmpty(XmPlayerService.anZ().J(trackAnn))) {
            return;
        }
        if (trackAnn.isPaid()) {
            if (this.cOO) {
                this.cOO = false;
                com.ximalaya.ting.android.opensdk.b.b.updateTrackForPlay(new HashMap(), new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.opensdk.player.service.i.8
                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onSuccess(String str) {
                        i.this.cOO = true;
                        i.this.cOs.lZ(str);
                    }

                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onError(int i, String str) {
                        i.this.cOO = true;
                    }
                }, trackAnn);
                return;
            }
            return;
        }
        this.cOs.lZ(XmPlayerService.anZ().K(trackAnn));
    }

    public void k(float f, float f2, float f3) {
        this.cOP = f;
        this.cOQ = f2;
        this.cOR = f3;
        if (this.cOs != null) {
            com.ximalaya.ting.android.xmutil.d.log("setSoundTouchAllParams2 tempo:" + f + " pitch:" + f2 + " rate:" + f3);
            this.cOs.k(f, f2, f3);
        }
    }

    public boolean alS() {
        return this.cOE;
    }

    public void a(u.f fVar) {
        x xVar = this.cOs;
        if (xVar != null) {
            xVar.a(fVar);
        }
        this.cOA = fVar;
    }

    public boolean anU() {
        return this.cOs != null && XMediaplayerJNI.a.HLS_FILE.equals(this.cOs.aqE());
    }

    public void fi(boolean z) {
        x xVar = this.cOs;
        if (xVar != null) {
            xVar.fz(z);
        }
    }

    public void a(a aVar) {
        this.cOH = aVar;
    }
}
