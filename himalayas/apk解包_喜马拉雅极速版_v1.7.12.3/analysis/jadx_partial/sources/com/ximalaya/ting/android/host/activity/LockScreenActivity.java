package com.ximalaya.ting.android.host.activity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.c.m;
import com.ximalaya.ting.android.framework.g.p;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import com.ximalaya.ting.android.opensdk.player.service.f;
import com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.MixTrack;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.g;
import com.ximalaya.ting.android.xmutil.d;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public class LockScreenActivity extends BaseFragmentActivity2 implements View.OnClickListener, com.ximalaya.ting.android.opensdk.player.service.a, com.ximalaya.ting.android.opensdk.player.service.c {
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private ImageView bCQ;
    private ImageView bCR;
    private ImageView bCS;
    private ImageView bCT;
    private TextView bCU;
    private View bCV;
    private TextView bCW;
    private TextView bCX;
    private h.a bCY = new h.a() { // from class: com.ximalaya.ting.android.host.activity.LockScreenActivity.1
        @Override // com.ximalaya.ting.android.framework.c.h.a
        public void e(String str, final Bitmap bitmap) {
            if (bitmap != null) {
                com.ximalaya.ting.android.host.util.e.b.a(LockScreenActivity.this.bCV, bitmap, new com.ximalaya.ting.android.host.util.e.b.a() { // from class: com.ximalaya.ting.android.host.activity.LockScreenActivity.1.1
                    @Override // com.ximalaya.ting.android.host.util.e.b.a
                    public void jN(int i) {
                        int iHSVToColor;
                        float[] fArr = new float[3];
                        if (i == -11908534) {
                            i = bitmap.getPixel(2, 2);
                        }
                        Color.colorToHSV(i, fArr);
                        if ((fArr[1] >= 0.1d || fArr[2] <= 0.9d) && ((fArr[1] >= 0.1d || fArr[2] >= 0.1d) && (fArr[1] <= 0.9d || fArr[2] >= 0.1d))) {
                            fArr[1] = 0.3f;
                            fArr[2] = 0.5f;
                            iHSVToColor = Color.HSVToColor(255, fArr);
                        } else {
                            iHSVToColor = -13816531;
                        }
                        LockScreenActivity.this.bCV.setBackgroundColor(iHSVToColor);
                    }
                });
            }
        }
    };
    private SlideView brV;

    static {
        ajc$preClinit();
    }

    private boolean LN() {
        return false;
    }

    private boolean LO() {
        return false;
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("LockScreenActivity.java", LockScreenActivity.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 73);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onBackPressed", "com.ximalaya.ting.android.host.activity.LockScreenActivity", "", "", "", "void"), 295);
        aJs = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.activity.LockScreenActivity", "android.view.View", "v", "", "void"), 431);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kl() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Km() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kn() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void a(double d, boolean z) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void bK(int i, int i2) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void jM(int i) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void jp(int i) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void k(double d) {
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        d.d("LockScreenActivity", getClass().getSimpleName() + ": onCreate" + System.currentTimeMillis());
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.addFlags(4718592);
            d(window);
            p.h(window, true);
        }
        this.brV = new SlideView(this, 0, com.ximalaya.ting.android.host.a.b.framework_transparent);
        this.brV.setFullSlideAble(true);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
        int i = com.ximalaya.ting.android.host.a.f.host_act_lockscreen;
        ViewGroup contentView = this.brV.getContentView();
        setContentView(this.brV);
        LH();
        AutoTraceHelper.U(this);
    }

    static final View a(LockScreenActivity lockScreenActivity, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    private void LH() {
        this.bCV = findViewById(com.ximalaya.ting.android.host.a.e.host_act_lockscreen_background);
        this.bCT = (ImageView) findViewById(com.ximalaya.ting.android.host.a.e.host_sound_cover);
        this.bCW = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.host_lock_screen_time);
        this.bCX = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.host_lock_screen_date);
        this.bCU = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.host_lock_screen_track_title);
        this.bCQ = (ImageView) findViewById(com.ximalaya.ting.android.host.a.e.host_lock_screen_play_pre);
        this.bCR = (ImageView) findViewById(com.ximalaya.ting.android.host.a.e.host_lock_screen_play_or_pause);
        this.bCS = (ImageView) findViewById(com.ximalaya.ting.android.host.a.e.host_lock_screen_play_next);
        if (IX()) {
            ImageView imageView = this.bCR;
            if (imageView != null) {
                imageView.setOnClickListener(this);
            }
            ImageView imageView2 = this.bCQ;
            if (imageView2 != null) {
                imageView2.setOnClickListener(this);
            }
            ImageView imageView3 = this.bCS;
            if (imageView3 != null) {
                imageView3.setOnClickListener(this);
            }
        }
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    private boolean LI() {
        com.ximalaya.ting.android.opensdk.player.a aVarLM = LM();
        if (aVarLM != null) {
            return aVarLM.isPlaying();
        }
        return false;
    }

    private void LJ() {
        if (LR() != null) {
            m596do(false);
            dn(false);
        } else if (LS() != null) {
            LK();
        }
    }

    private void LK() {
        com.ximalaya.ting.android.opensdk.player.a aVarLM = LM();
        if (aVarLM == null) {
            return;
        }
        boolean zAls = aVarLM.als();
        boolean zAlr = aVarLM.alr();
        if (aVarLM.alm() == f.a.PLAY_MODEL_LIST_LOOP && !aVarLM.alo().isEmpty()) {
            zAls = true;
            zAlr = true;
        }
        m596do(zAls);
        dn(zAlr);
    }

    private void dn(boolean z) {
        if (z) {
            this.bCQ.setImageResource(com.ximalaya.ting.android.host.a.d.host_ic_lock_screen_pre);
            this.bCQ.setClickable(true);
            this.bCQ.setOnClickListener(this);
        } else {
            this.bCQ.setImageResource(com.ximalaya.ting.android.host.a.d.host_ic_lock_screen_pre_disabled);
            this.bCQ.setClickable(false);
            this.bCQ.setOnClickListener(null);
        }
    }

    /* JADX INFO: renamed from: do, reason: not valid java name */
    private void m596do(boolean z) {
        if (z) {
            this.bCS.setImageResource(com.ximalaya.ting.android.host.a.d.host_ic_lock_screen_next);
            this.bCS.setClickable(true);
            this.bCS.setOnClickListener(this);
        } else {
            this.bCS.setImageResource(com.ximalaya.ting.android.host.a.d.host_ic_lock_screen_next_disabled);
            this.bCS.setClickable(false);
            this.bCS.setOnClickListener(null);
        }
    }

    private void LL() {
        MixTrack mixTrackLR = LR();
        if (mixTrackLR != null) {
            this.bCU.setText(mixTrackLR.getTitle());
            if (mixTrackLR.getCoverUrl() != null) {
                h.bZ(this).a(this.bCT, mixTrackLR.getCoverUrl(), com.ximalaya.ting.android.host.a.d.host_album_default_1_145, this.bCY);
                return;
            }
            return;
        }
        Track trackLS = LS();
        if (trackLS != null) {
            this.bCU.setText(trackLS.getTrackTitle());
            h.bZ(this).a(this.bCT, trackLS.getCoverUrlLarge(), com.ximalaya.ting.android.host.a.d.host_album_default_1_145, this.bCY);
        }
    }

    private com.ximalaya.ting.android.opensdk.player.a LM() {
        return com.ximalaya.ting.android.opensdk.player.a.eS(this);
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        d.d("LockScreenActivity", getClass().getSimpleName() + ": onResume");
        super.onResume();
        com.ximalaya.ting.android.opensdk.player.a.eS(this).b((com.ximalaya.ting.android.opensdk.player.service.c) this);
        com.ximalaya.ting.android.opensdk.player.a.eS(this).a(this);
        if (IX()) {
            this.bCW.setText("" + com.ximalaya.ting.android.host.util.a.b.f(System.currentTimeMillis(), "HH:mm"));
            this.bCX.setText(com.ximalaya.ting.android.host.util.a.b.f(System.currentTimeMillis(), "MM月dd日 ") + com.ximalaya.ting.android.host.util.a.b.b(new Date()));
            LL();
            LJ();
            dp(LI());
        }
        if (getIntent() != null && "android.intent.action.SCREEN_OFF".equals(getIntent().getStringExtra("INTENT_ACTION"))) {
            if (LQ()) {
                new com.ximalaya.ting.android.host.xdcs.a.b().setId(6250L).setTrackId(LP()).setPlayerType("channel").statIting("lockscreenPlayerView");
            } else {
                new com.ximalaya.ting.android.host.xdcs.a.b().setId(6250L).setTrackId(LP()).setPlayerType("track").statIting("lockscreenPlayerView");
            }
        }
        if (getWindow() != null) {
            p.h(getWindow(), true);
        }
        d.d("LockScreenActivity", getClass().getSimpleName() + " resume time is " + System.currentTimeMillis() + "");
        new g.j().J(10233, "lockScreenPlayer").bj("currPage", "lockScreenPlayer").ath();
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        com.ximalaya.ting.android.firework.a.HT().a(org.a.b.b.b.a(ajc$tjp_1, this, this));
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        d.d("LockScreenActivity", getClass().getSimpleName() + ": onPause");
        super.onPause();
        com.ximalaya.ting.android.opensdk.player.a.eS(this).c(this);
        com.ximalaya.ting.android.opensdk.player.a.eS(this).b((com.ximalaya.ting.android.opensdk.player.service.a) this);
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        d.d("LockScreenActivity", getClass().getSimpleName() + ": onStop");
        com.ximalaya.ting.android.opensdk.player.a.eS(this).c(this);
        com.ximalaya.ting.android.opensdk.player.a.eS(this).b((com.ximalaya.ting.android.opensdk.player.service.a) this);
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        d.d("LockScreenActivity", getClass().getSimpleName() + ": onDestroy");
        com.ximalaya.ting.android.opensdk.player.a.eS(this).c(this);
        com.ximalaya.ting.android.opensdk.player.a.eS(this).b((com.ximalaya.ting.android.opensdk.player.service.a) this);
        new g.j().nn(10234).bj("currPage", "lockScreenPlayer").ath();
    }

    private void d(Window window) {
        m.a(window);
        m.p(this);
        if (LO()) {
            m.b(window, true);
            return;
        }
        m.b(window, false);
        if (LN()) {
            m.c(window, true);
        } else {
            m.c(window, false);
        }
    }

    private boolean IX() {
        if (isFinishing()) {
            return false;
        }
        return Build.VERSION.SDK_INT < 17 || !isDestroyed();
    }

    private void dp(boolean z) {
        if (z) {
            this.bCR.setBackgroundResource(com.ximalaya.ting.android.host.a.d.host_ic_lock_screen_pause);
        } else {
            this.bCR.setBackgroundResource(com.ximalaya.ting.android.host.a.d.host_ic_lock_screen_play);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kh() {
        if (IX()) {
            LJ();
            dp(true);
            LL();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Ki() {
        if (IX()) {
            dp(false);
            LJ();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kj() {
        if (IX()) {
            dp(false);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kk() {
        if (IX()) {
            dp(false);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void a(PlayableModel playableModel, PlayableModel playableModel2) {
        if (IX()) {
            dp(com.ximalaya.ting.android.opensdk.player.a.eS(this).isPlaying());
            LJ();
            LL();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public boolean a(XmPlayerException xmPlayerException) {
        if (xmPlayerException != null) {
            xmPlayerException.printStackTrace();
        }
        if (IX()) {
            dp(false);
        }
        return false;
    }

    static final void a(LockScreenActivity lockScreenActivity, View view, org.a.a.a aVar) {
        int id = view.getId();
        com.ximalaya.ting.android.opensdk.player.a aVarLM = lockScreenActivity.LM();
        if (aVarLM == null) {
            return;
        }
        if (com.ximalaya.ting.android.host.a.e.host_lock_screen_play_pre == id) {
            aVarLM.alk();
            lockScreenActivity.fQ("previous");
            return;
        }
        if (com.ximalaya.ting.android.host.a.e.host_lock_screen_play_next == id) {
            aVarLM.all();
            lockScreenActivity.fQ("next");
            return;
        }
        if (com.ximalaya.ting.android.host.a.e.host_lock_screen_play_or_pause == id) {
            if (aVarLM.alK() != null) {
                if (aVarLM.alL()) {
                    aVarLM.alN();
                    lockScreenActivity.fQ("play");
                    return;
                } else {
                    aVarLM.alM();
                    lockScreenActivity.fQ("pause");
                    return;
                }
            }
            if (aVarLM.isPlaying()) {
                aVarLM.pause();
                lockScreenActivity.bCR.setBackgroundResource(com.ximalaya.ting.android.host.a.d.host_ic_lock_screen_play);
                lockScreenActivity.fQ("play");
            } else {
                aVarLM.play();
                lockScreenActivity.bCR.setBackgroundResource(com.ximalaya.ting.android.host.a.d.host_ic_lock_screen_pause);
                lockScreenActivity.fQ("pause");
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(aJs, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private void fQ(String str) {
        com.ximalaya.ting.android.host.xdcs.a.b trackId = new com.ximalaya.ting.android.host.xdcs.a.b().setId(6251L).setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId(str + "").setTrackId(LP());
        if (LQ()) {
            trackId.setPlayerType("channel");
        } else {
            trackId.setPlayerType("track");
        }
        trackId.statIting("lockscreenPlayerClick");
    }

    private long LP() {
        PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(this).alh();
        if (playableModelAlh == null) {
            return -1L;
        }
        return playableModelAlh.getDataId();
    }

    private boolean LQ() {
        PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(this).alh();
        return playableModelAlh != null && "track".equals(playableModelAlh.getKind()) && ((Track) playableModelAlh).getPlaySource() == 31;
    }

    private MixTrack LR() {
        if (LM() != null) {
            return LM().alK();
        }
        return null;
    }

    private Track LS() {
        if (LM() == null || !(LM().alh() instanceof Track)) {
            return null;
        }
        return (Track) LM().alh();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void LT() {
        if (IX()) {
            LJ();
            LL();
            dp(true);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void LU() {
        if (IX()) {
            dp(false);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void LV() {
        if (IX()) {
            dp(false);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void LW() {
        if (IX()) {
            dp(false);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void f(String str, int i, String str2) {
        if (IX()) {
            dp(false);
        }
    }
}
