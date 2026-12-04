package com.ximalaya.ting.lite.main.play.fragment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.AnimationDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.coloros.mcssdk.mode.Message;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.framework.g.z;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.view.TopSlideView1;
import com.ximalaya.ting.android.host.view.list.NotifyingScrollView;
import com.ximalaya.ting.android.opensdk.httputil.Config;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import com.ximalaya.ting.android.player.u;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNew;
import com.ximalaya.ting.lite.main.album.fragment.AlbumRecListFragment;
import com.ximalaya.ting.lite.main.play.dialog.PlayFunctionMoreDialogFragment;
import com.ximalaya.ting.lite.main.play.manager.TempoManager;
import com.ximalaya.ting.lite.main.play.view.RichSeekBar;
import com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PlayFragment extends BaseFragment2 implements View.OnClickListener, NotifyingScrollView.a, NotifyingScrollView.b, com.ximalaya.ting.android.opensdk.player.service.c, AutoTraceHelper.IDataProvider, com.ximalaya.ting.lite.main.play.a.a, com.ximalaya.ting.lite.main.play.a.b.a, com.ximalaya.ting.lite.main.play.a.c, RichSeekBar.b {
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private static final org.a.a.a.InterfaceC0333a bsq = null;
    protected TextView bIr;
    protected int bLR;
    protected ViewTreeObserver.OnGlobalLayoutListener cqU;
    private TextView dyA;
    private TextView dyB;
    protected RichSeekBar dyC;
    private TextView dyD;
    protected TextView dyE;
    private View dyF;
    private ImageView dyG;
    private ImageView dyH;
    private TextView dyI;
    public RelativeLayout dyJ;
    public ViewGroup dyK;
    public RelativeLayout dyL;
    public FrameLayout dyM;
    public FrameLayout dyN;
    protected ImageView dyO;
    protected ImageView dyP;
    protected ImageView dyQ;
    private ViewGroup dyR;
    private TextView dyS;
    private TextView dyT;
    private View dyU;
    public LinearLayout dyV;
    private View dyW;
    public com.ximalaya.ting.android.host.model.play.c dyX;
    private com.ximalaya.ting.lite.main.play.b.b dyp;
    private com.ximalaya.ting.lite.main.play.b.a dyq;
    public NotifyingScrollView dyu;
    private TopSlideView1 dyv;
    public ImageView dyw;
    public ImageButton dyx;
    public ImageButton dyy;
    public ImageView dyz;
    protected int dzb;
    public int dzc;
    private long dzf;
    private boolean dzh;
    private com.ximalaya.ting.lite.main.play.manager.b dzj;
    public com.ximalaya.ting.lite.main.play.view.f dyr = new com.ximalaya.ting.lite.main.play.view.f(this);
    public com.ximalaya.ting.lite.main.play.view.a dys = new com.ximalaya.ting.lite.main.play.view.a(this);
    private com.ximalaya.ting.lite.main.play.view.e dyt = new com.ximalaya.ting.lite.main.play.view.e(this, this);
    private List<Boolean> dyY = new ArrayList();
    public String dyZ = "版权方要求，该资源在该地区无法播放";
    protected int dza = 1;
    private int dzd = -1;
    private int dze = -1;
    private boolean dzg = false;
    private boolean dzi = false;
    private com.ximalaya.ting.lite.main.play.a dzk = new com.ximalaya.ting.lite.main.play.a(this);
    private final com.ximalaya.ting.android.routeservice.service.b.a.InterfaceC0287a bty = new com.ximalaya.ting.android.routeservice.service.b.a.InterfaceC0287a() { // from class: com.ximalaya.ting.lite.main.play.fragment.PlayFragment.1
        @Override // com.ximalaya.ting.android.routeservice.service.b.a.InterfaceC0287a
        public void a(boolean z, Config config) {
            if (PlayFragment.this.IX() && !z) {
                com.ximalaya.ting.android.framework.g.g.eQ("免流量播放");
            }
        }
    };
    BroadcastReceiver cOi = new BroadcastReceiver() { // from class: com.ximalaya.ting.lite.main.play.fragment.PlayFragment.11
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null || !"network_change_action".equals(intent.getAction())) {
                return;
            }
            PlayFragment.this.azt();
        }
    };
    private TempoManager.c dzl = new TempoManager.c() { // from class: com.ximalaya.ting.lite.main.play.fragment.PlayFragment.12
        @Override // com.ximalaya.ting.lite.main.play.manager.TempoManager.c
        public void b(float f, String str) {
            PlayFragment.this.a(f, str);
        }
    };
    private View.OnClickListener dzm = new AnonymousClass13();

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("PlayFragment.java", PlayFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.fragment.PlayFragment", "android.view.View", "v", "", "void"), 640);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.play.dialog.PlayFunctionMoreDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 694);
        aJs = bVar.a("method-execution", bVar.b("1", "onStopTrackingTouch", "com.ximalaya.ting.lite.main.play.fragment.PlayFragment", "android.widget.SeekBar", "seekBar", "", "void"), 1412);
        bsq = bVar.a("method-execution", bVar.b("1", "onStartTrackingTouch", "com.ximalaya.ting.lite.main.play.fragment.PlayFragment", "android.widget.SeekBar", "seekBar", "", "void"), 1419);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "play";
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return -1;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kl() {
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean LN() {
        return true;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nk() {
        return true;
    }

    @Override // com.ximalaya.ting.lite.main.play.a.c
    public BaseFragment2 ayN() {
        return this;
    }

    @Override // com.ximalaya.ting.lite.main.play.a.b.a
    public void azb() {
    }

    protected void azi() {
    }

    @Override // com.ximalaya.ting.android.xmtrace.AutoTraceHelper.IDataProvider
    public Object getModule() {
        return null;
    }

    @Override // com.ximalaya.ting.android.xmtrace.AutoTraceHelper.IDataProvider
    public String getModuleType() {
        return null;
    }

    @Override // com.ximalaya.ting.lite.main.play.a.b.a
    public void gm(boolean z) {
    }

    protected void nV(int i) {
    }

    public void ny(String str) {
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.fragment.PlayFragment$13, reason: invalid class name */
    class AnonymousClass13 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PlayFragment.java", AnonymousClass13.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.fragment.PlayFragment$4", "android.view.View", "v", "", "void"), 265);
        }

        AnonymousClass13() {
        }

        static final void a(AnonymousClass13 anonymousClass13, View view, org.a.a.a aVar) {
            com.ximalaya.ting.android.framework.g.g.fz(PlayFragment.this.dyZ);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new i(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        com.ximalaya.ting.android.xmutil.d.i("PlayFragmentLifeCycle", "onCreate");
        super.onCreate(bundle);
        TempoManager.azx().a(this.dzl);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        com.ximalaya.ting.android.xmutil.d.i("PlayFragmentLifeCycle", "onDestroy");
        super.onDestroy();
        TempoManager.azx().b(this.dzl);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        AutoTraceHelper.a(this, this);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        com.ximalaya.ting.android.xmutil.d.i("PlayFragmentLifeCycle", "onDestoryView");
        if (this.cqU != null && getView() != null) {
            com.ximalaya.ting.android.host.util.a.l.a(getView().getViewTreeObserver(), this.cqU);
            this.cqU = null;
        }
        com.ximalaya.ting.lite.main.play.view.e eVar = this.dyt;
        if (eVar != null) {
            eVar.release();
        }
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).c(this.dzk);
        super.onDestroyView();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        com.ximalaya.ting.android.xmutil.d.i("PlayFragmentLifeCycle", "onMyResume: " + azu());
        this.dyv.agE();
        azj();
        if (azu() != this.dzf) {
            ayM();
        }
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).eY(true);
        this.bGy = 38543;
        this.bGv = false;
        super.IJ();
        if (this.dyq != null && aza() == null && (com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).alh() instanceof Track)) {
            this.dyq.ai((Track) com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).alh());
        }
        if (this.dyq == null || aza() == null || this.dyq.azA().getDataId() <= 0) {
            com.ximalaya.ting.android.framework.g.g.fz(jm(com.ximalaya.ting.android.a.a.i.main_play_source_err));
            finish();
            return;
        }
        PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).alh();
        if (playableModelAlh != null && !this.dyq.azA().equals(playableModelAlh)) {
            a(this.dyq.azA(), playableModelAlh);
            azn();
            azl();
        }
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).b(this);
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).c(this.dzk);
        azl();
        a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.play.fragment.PlayFragment.14
            @Override // com.ximalaya.ting.android.framework.a.a
            public void onReady() {
                if (PlayFragment.this.IX()) {
                    PlayFragment playFragment = PlayFragment.this;
                    playFragment.dp(com.ximalaya.ting.android.opensdk.player.a.eS(playFragment.mContext).isPlaying());
                    PlayFragment.this.azp();
                    PlayFragment.this.azt();
                    com.ximalaya.ting.android.framework.c.m.c(PlayFragment.this.getWindow(), false);
                    if (com.ximalaya.ting.android.opensdk.player.a.eS(PlayFragment.this.mContext).alT() && PlayFragment.this.getView() != null) {
                        PlayFragment.this.getView().postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.main.play.fragment.PlayFragment.14.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (com.ximalaya.ting.android.opensdk.player.a.eS(PlayFragment.this.mContext).alT()) {
                                    PlayFragment.this.azm();
                                } else {
                                    PlayFragment.this.azl();
                                }
                            }
                        }, 500L);
                    }
                    Bundle arguments = PlayFragment.this.getArguments();
                    if (arguments != null && arguments.containsKey("show_play_list") && arguments.getBoolean("show_play_list")) {
                        arguments.putBoolean("show_play_list", false);
                        if (PlayFragment.this.dyp != null) {
                            PlayFragment.this.dyp.b(null, null);
                        }
                    } else if (arguments != null && arguments.containsKey("show_timing") && arguments.getBoolean("show_timing", false)) {
                        arguments.putBoolean("show_timing", false);
                        if (PlayFragment.this.dyp != null) {
                            PlayFragment.this.dyp.a(new WeakReference<>(PlayFragment.this.dyB), (Advertis) null);
                        }
                    }
                    if (arguments != null) {
                        int i = arguments.getInt("channel_play_fragment");
                        com.ximalaya.ting.android.xmutil.d.i("CloudHistory", "进入播放页");
                        if (i != -1) {
                            if (PlayFragment.this.azu() > 0) {
                                com.ximalaya.ting.android.xmutil.d.i("CloudHistory", "已有声音信息: " + PlayFragment.this.azu());
                                if (i == 1) {
                                    com.ximalaya.ting.android.xmutil.d.i("CloudHistory", "来自肚脐眼");
                                    PlayFragment.this.dyq.azC();
                                }
                            }
                            PlayFragment.this.dze = i;
                        }
                        arguments.putInt("channel_play_fragment", -1);
                    }
                    if (PlayFragment.this.dyR.getVisibility() == 0) {
                        com.ximalaya.ting.lite.main.play.c.a.b(PlayFragment.this.dyT, PlayFragment.this.aza());
                    }
                }
            }
        });
        com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
        if (aVarAkW != null) {
            aVarAkW.a(this.bty);
        }
        android.support.v4.content.c.N(this.mContext).a(this.cOi, new IntentFilter("network_change_action"));
        boolean z = com.ximalaya.ting.android.opensdk.util.m.fr(this.mContext).getBoolean("isOnForPlan", false);
        long j = com.ximalaya.ting.android.opensdk.util.m.fr(this.mContext).getLong("plan_play_stop_time");
        boolean z2 = com.ximalaya.ting.android.opensdk.util.m.fr(this.mContext).getBoolean("is_from_menu_tab", false);
        com.ximalaya.ting.lite.main.play.b.b bVar = this.dyp;
        if (bVar != null && z) {
            if (z2) {
                bVar.e(new WeakReference<>(this.dyB));
                this.dyp.azE();
                com.ximalaya.ting.android.opensdk.util.m.fr(this.mContext).j("is_from_menu_tab", false);
            } else {
                bVar.e(new WeakReference<>(this.dyB));
                int iFV = PlanTerminateFragment.fV(this.mContext);
                if (iFV == 1 && j > 0 && System.currentTimeMillis() < j) {
                    this.dyp.b(PlanTerminateFragment.fW(this.mContext), iFV, new WeakReference<>(this.dyB));
                } else if (iFV == 3 || iFV == 2) {
                    this.dyp.b(-1L, iFV, new WeakReference<>(this.dyB));
                }
            }
        }
        com.ximalaya.ting.lite.main.play.view.a aVar = this.dys;
        if (aVar != null) {
            aVar.IJ();
        }
        com.ximalaya.ting.lite.main.play.view.f fVar = this.dyr;
        if (fVar != null) {
            fVar.IJ();
        }
        if (aza() != null && !aza().isHasCopyRight()) {
            com.ximalaya.ting.android.host.util.c.d.dC(this.mContext);
        }
        Track trackEI = com.ximalaya.ting.android.host.util.c.d.eI(this.mContext);
        if (trackEI != null && trackEI.equals(aza())) {
            bK(trackEI.getLastPlayedMills(), trackEI.getDuration() * 1000);
        }
        if (aza() != null) {
            setTrackTitle(aza().getTrackTitle());
        }
        com.ximalaya.ting.lite.main.play.manager.b bVar2 = this.dzj;
        if (bVar2 != null) {
            bVar2.b(this.dyM, this.dyN);
        }
    }

    private void ayM() {
        this.dyC.azP();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        com.ximalaya.ting.android.xmutil.d.i("PlayFragmentLifeCycle", "onPause: " + azu());
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).c(this);
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).b(this.dzk);
        com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
        if (aVarAkW != null) {
            aVarAkW.b(this.bty);
        }
        android.support.v4.content.c.N(this.mContext).unregisterReceiver(this.cOi);
        com.ximalaya.ting.lite.main.play.b.b bVar = this.dyp;
        if (bVar != null) {
            bVar.azD();
        }
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).eY(false);
        com.ximalaya.ting.lite.main.play.manager.b bVar2 = this.dzj;
        if (bVar2 != null) {
            bVar2.b(this.dyN);
        }
        super.onPause();
        this.dzf = azu();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        com.ximalaya.ting.android.xmutil.d.i("PlayFragmentLifeCycle", "initUi");
        this.mContext = eY();
        if (this.mContext == null) {
            this.mContext = MainApplication.getMyApplicationContext();
        }
        this.dyq = new com.ximalaya.ting.lite.main.play.b.a(this);
        this.dyq.ai(com.ximalaya.ting.android.host.util.c.d.eI(this.mContext));
        this.dyp = new com.ximalaya.ting.lite.main.play.b.b(this);
        this.dyu = (NotifyingScrollView) findViewById(com.ximalaya.ting.android.a.a.f.main_scroll_view);
        this.dyv = (TopSlideView1) findViewById(com.ximalaya.ting.android.a.a.f.main_slide_view);
        this.dyv.setOnFinishListener(new a());
        this.dyv.setSlideListener(new b());
        this.dyv.setInnerScrollView(this.dyu);
        this.dyO = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_sound_cover);
        this.dyP = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_sound_cover_vip_border);
        this.dyQ = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_sound_cover_tag);
        this.bIr = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_track_title);
        this.dyE = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_tempo_tips);
        this.dyR = (ViewGroup) findViewById(com.ximalaya.ting.android.a.a.f.main_layout_play_audition_finish);
        this.dyS = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_audition_finish_open_vip_title);
        this.dyT = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_audition_finish_open_vip_btn);
        this.dyU = findViewById(com.ximalaya.ting.android.a.a.f.main_vip_paid_open_shade);
        this.dzc = (int) (Ja().getDimension(com.ximalaya.ting.android.a.a.d.host_title_bar_height) + (com.ximalaya.ting.android.framework.c.m.but ? com.ximalaya.ting.android.framework.g.b.cq(this.mContext) : 0));
        this.dyJ = (RelativeLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_view_stub_cover);
        this.dyJ.setClipToPadding(false);
        this.dyF = ((ViewStub) findViewById(com.ximalaya.ting.android.a.a.f.main_layout_play_status)).inflate();
        this.dyF.setVisibility(8);
        this.dyH = (ImageView) this.dyF.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_play_status_rhythm);
        this.dyG = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_iv_play_status);
        this.dyI = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_play_status);
        this.dyL = (RelativeLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_container_cover_setting);
        this.dyV = (LinearLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_player_linlay);
        z.n(this.dyV, this.dzc, 2);
        this.dyK = (ViewGroup) findViewById(com.ximalaya.ting.android.a.a.f.main_sound_cover_container);
        this.dyM = (FrameLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_play_ad_lay);
        this.dyN = (FrameLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_play_ad_bottom_lay);
        if (com.ximalaya.ting.android.framework.c.m.but) {
            this.dyF.setLayoutParams((RelativeLayout.LayoutParams) this.dyF.getLayoutParams());
            View view = this.dyF;
            view.setPadding(view.getPaddingLeft(), this.dyF.getPaddingTop() + com.ximalaya.ting.android.framework.g.b.cq(this.mContext), this.dyF.getPaddingRight(), this.dyF.getPaddingBottom());
        }
        azi();
        azc();
        azd();
        int i = com.ximalaya.ting.android.opensdk.util.m.fr(eY()).getInt("play_mode", com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_LIST.ordinal());
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).a(com.ximalaya.ting.android.opensdk.player.service.f.a.mz(i));
        nS(i);
        a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.play.fragment.PlayFragment.15
            @Override // com.ximalaya.ting.android.framework.a.a
            public void onReady() {
                PlayFragment.this.nV(0);
            }
        });
        TempoManager tempoManagerAzx = TempoManager.azx();
        a(tempoManagerAzx.azy(), tempoManagerAzx.azz());
        this.dzj = new com.ximalaya.ting.lite.main.play.manager.b(this.mActivity);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void a(com.ximalaya.ting.android.host.util.e.f fVar) throws Exception {
        super.a(fVar);
        fVar.agc().getBackground().mutate();
        fVar.agc().getBackground().setAlpha(0);
        fVar.jY(Message.TITLE);
        fVar.a(new com.ximalaya.ting.android.host.util.e.f.a("more", 1, 0, ayX(), ayZ(), 0, ImageView.class, 0, 8).bT(com.ximalaya.ting.android.framework.g.b.d(this.mContext, 30.0f), com.ximalaya.ting.android.framework.g.b.d(this.mContext, 30.0f)), new AnonymousClass16()).update();
        fVar.jX("more").setContentDescription("更多");
        ((ImageView) fVar.agd()).setImageResource(ayW());
        fVar.agd().setContentDescription("返回");
        fVar.agd().setOnClickListener(new AnonymousClass17());
        AutoTraceHelper.a(fVar.agd(), this);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.fragment.PlayFragment$16, reason: invalid class name */
    class AnonymousClass16 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PlayFragment.java", AnonymousClass16.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.fragment.PlayFragment$7", "android.view.View", "v", "", "void"), 590);
        }

        AnonymousClass16() {
        }

        static final void a(AnonymousClass16 anonymousClass16, View view, org.a.a.a aVar) {
            Track trackAza;
            if (q.KC().cV(view) && (trackAza = PlayFragment.this.aza()) != null) {
                com.ximalaya.ting.lite.main.e.b.a(PlayFragment.this.mActivity, trackAza, 11);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new j(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.fragment.PlayFragment$17, reason: invalid class name */
    class AnonymousClass17 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PlayFragment.java", AnonymousClass17.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.fragment.PlayFragment$8", "android.view.View", "v", "", "void"), 606);
        }

        AnonymousClass17() {
        }

        static final void a(AnonymousClass17 anonymousClass17, View view, org.a.a.a aVar) {
            if (q.KC().cV(view)) {
                PlayFragment.this.ID();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new k(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        com.ximalaya.ting.android.xmutil.d.i("PlayFragmentLifeCycle", "loadData");
        com.ximalaya.ting.lite.main.play.b.a aVar = this.dyq;
        if (aVar != null) {
            aVar.loadData();
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }

    static final void a(PlayFragment playFragment, View view, org.a.a.a aVar) {
        Track trackAzA;
        if (q.KC().cV(view) && playFragment.dyq != null) {
            int id = view.getId();
            if (id == com.ximalaya.ting.android.a.a.f.main_next) {
                playFragment.azq();
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_previous) {
                playFragment.azr();
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_iv_play_status || id == com.ximalaya.ting.android.a.a.f.main_play_pause) {
                playFragment.azs();
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_playlist) {
                playFragment.eu(view);
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_header_owner_name) {
                playFragment.et(view);
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_time_off) {
                playFragment.ayO();
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_reload_info) {
                playFragment.loadData();
                return;
            }
            if (id != com.ximalaya.ting.android.a.a.f.main_more_recommend_album || (trackAzA = playFragment.dyq.azA()) == null) {
                return;
            }
            Bundle bundleBC = AlbumRecListFragment.bC(trackAzA.getDataId());
            AlbumRecListFragment albumRecListFragment = new AlbumRecListFragment();
            albumRecListFragment.setArguments(bundleBC);
            playFragment.F(albumRecListFragment);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new m(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private void ayO() {
        PlayFunctionMoreDialogFragment playFunctionMoreDialogFragment = new PlayFunctionMoreDialogFragment();
        playFunctionMoreDialogFragment.a(this);
        android.support.v4.app.j jVarEZ = eZ();
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, playFunctionMoreDialogFragment, jVarEZ, "");
        try {
            playFunctionMoreDialogFragment.a(jVarEZ, "");
            PluginAgent.aspectOf().afterDFShow(aVarA);
            new com.ximalaya.ting.android.xmtrace.g.j().no(11506).bj("currPage", "playPage").ath();
        } catch (Throwable th) {
            PluginAgent.aspectOf().afterDFShow(aVarA);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eq(View view) {
        com.ximalaya.ting.android.host.model.play.e eVar;
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            com.ximalaya.ting.android.host.manager.a.c.dd(getContext());
            return;
        }
        com.ximalaya.ting.android.host.model.play.c cVar = this.dyX;
        if (cVar == null || cVar.vipResourceTrackPlayEndBtns == null || this.dyX.vipResourceTrackPlayEndBtns.size() == 0 || (eVar = this.dyX.vipResourceTrackPlayEndBtns.get(0)) == null || TextUtils.isEmpty(eVar.url)) {
            return;
        }
        com.ximalaya.ting.android.host.util.a.l.a(this, eVar.url, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void er(View view) {
        com.ximalaya.ting.android.host.model.play.e eVar;
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            com.ximalaya.ting.android.host.manager.a.c.dd(getContext());
            return;
        }
        com.ximalaya.ting.android.host.model.play.c cVar = this.dyX;
        if (cVar == null || (eVar = cVar.vipResourceVipFirstContentBtn) == null || TextUtils.isEmpty(eVar.url)) {
            return;
        }
        com.ximalaya.ting.android.host.util.a.l.a(this, eVar.url, view);
    }

    private boolean ayP() {
        com.ximalaya.ting.android.host.c.e.log("播放页=checkShowVipAuditionFinishLayout===");
        Track trackAza = aza();
        if (trackAza == null || !trackAza.isVipTrack() || trackAza.getSampleDuration() <= 0 || trackAza.isFree() || trackAza.isAuthorized()) {
            com.ximalaya.ting.android.host.c.e.log("播放页==checkShowVipAuditionFinishLayout更新声音贴片信息=数据错误==1");
            this.dyR.setVisibility(8);
            this.dyU.setVisibility(8);
            this.dyK.setVisibility(0);
            return false;
        }
        com.ximalaya.ting.android.host.model.play.c cVar = this.dyX;
        if (cVar == null || cVar.vipResourceTrackPlayEndBtns == null || this.dyX.vipResourceTrackPlayEndBtns.size() == 0) {
            com.ximalaya.ting.android.host.c.e.log("播放页=checkShowVipAuditionFinishLayout===数据为空=1");
            this.dyR.setVisibility(8);
            this.dyU.setVisibility(8);
            this.dyK.setVisibility(0);
            return false;
        }
        com.ximalaya.ting.android.host.model.play.e eVar = this.dyX.vipResourceTrackPlayEndBtns.get(0);
        if (eVar == null || TextUtils.isEmpty(eVar.url) || TextUtils.isEmpty(eVar.buttonContent) || TextUtils.isEmpty(eVar.intro)) {
            com.ximalaya.ting.android.host.c.e.log("播放页=checkShowVipAuditionFinishLayout===数据为空=2");
            this.dyR.setVisibility(8);
            this.dyU.setVisibility(8);
            this.dyK.setVisibility(0);
            return false;
        }
        this.dyR.setVisibility(0);
        this.dyU.setVisibility(0);
        this.dyK.setVisibility(8);
        this.dyT.setText(eVar.buttonContent);
        this.dyS.setText(eVar.intro);
        com.ximalaya.ting.lite.main.play.c.a.b(2, this.dyT, aza());
        this.dyT.setOnClickListener(new AnonymousClass18());
        com.ximalaya.ting.android.host.c.e.log("播放页=checkShowVipAuditionFinishLayout===数据为空=3");
        return true;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.fragment.PlayFragment$18, reason: invalid class name */
    class AnonymousClass18 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PlayFragment.java", AnonymousClass18.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.fragment.PlayFragment$9", "android.view.View", "v", "", "void"), 813);
        }

        AnonymousClass18() {
        }

        static final void a(AnonymousClass18 anonymousClass18, View view, org.a.a.a aVar) {
            if (q.KC().cV(view)) {
                com.ximalaya.ting.lite.main.play.c.a.a(PlayFragment.this.dyT, PlayFragment.this.aza());
                PlayFragment.this.eq(view);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new l(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private boolean ayQ() {
        Track trackAza = aza();
        if (trackAza == null || trackAza.isVipTrack() || trackAza.isFree() || !trackAza.isPaid()) {
            this.dyR.setVisibility(8);
            this.dyU.setVisibility(8);
            this.dyK.setVisibility(0);
            com.ximalaya.ting.android.host.c.e.log("播放页=checkShowPaidAuditionFinishLayout===数据为空=1");
            return false;
        }
        if (trackAza.isAuthorized()) {
            this.dyR.setVisibility(8);
            this.dyU.setVisibility(8);
            this.dyK.setVisibility(0);
            com.ximalaya.ting.android.host.c.e.log("播放页=checkShowPaidAuditionFinishLayout===数据为空=2");
            return false;
        }
        if (trackAza.getSampleDuration() <= 0) {
            this.dyR.setVisibility(8);
            this.dyU.setVisibility(8);
            this.dyK.setVisibility(0);
            com.ximalaya.ting.android.host.c.e.log("播放页=checkShowPaidAuditionFinishLayout===数据为空=3");
            return false;
        }
        this.dyR.setVisibility(0);
        this.dyU.setVisibility(0);
        this.dyK.setVisibility(8);
        if (com.ximalaya.ting.android.host.util.a.h.eq(this.mActivity)) {
            this.dyT.setText("打开喜马拉雅完整版");
        } else {
            this.dyT.setText("下载喜马拉雅完整版");
        }
        this.dyS.setText("本节目仅限喜马拉雅完整版内收听");
        com.ximalaya.ting.lite.main.play.c.a.b(3, this.dyT, aza());
        this.dyT.setOnClickListener(new AnonymousClass2());
        com.ximalaya.ting.android.host.c.e.log("播放页=checkShowPaidAuditionFinishLayout===数据为空=3");
        return true;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.fragment.PlayFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PlayFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.fragment.PlayFragment$10", "android.view.View", "v", "", "void"), 882);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (q.KC().cV(view)) {
                com.ximalaya.ting.lite.main.play.c.a.a(PlayFragment.this.dyT, PlayFragment.this.aza());
                PlayFragment.this.es(view);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private boolean ayR() {
        com.ximalaya.ting.android.host.c.e.log("播放页==会员抢先听判断==templateUrl=");
        Track trackAza = aza();
        if (this.dyX == null || trackAza == null) {
            this.dyR.setVisibility(8);
            this.dyU.setVisibility(8);
            this.dyK.setVisibility(0);
            com.ximalaya.ting.android.host.c.e.log("播放页==checkShowVipFirstListenLayout会员抢先听判断==数据异常==1");
            return false;
        }
        if (!trackAza.isVipFirstListenTrack()) {
            this.dyR.setVisibility(8);
            this.dyU.setVisibility(8);
            this.dyK.setVisibility(0);
            com.ximalaya.ting.android.host.c.e.log("播放页==checkShowVipFirstListenLayout不是会员抢先听内容==数据异常==1");
            return false;
        }
        if (com.ximalaya.ting.android.host.manager.a.c.SO()) {
            this.dyR.setVisibility(8);
            this.dyU.setVisibility(8);
            this.dyK.setVisibility(0);
            com.ximalaya.ting.android.host.c.e.log("播放页==checkShowVipFirstListenLayout会员抢先听内容=已经是会员了==3");
            return false;
        }
        com.ximalaya.ting.android.host.model.play.e eVar = this.dyX.vipResourceVipFirstContentBtn;
        if (eVar == null || TextUtils.isEmpty(eVar.url) || TextUtils.isEmpty(eVar.buttonContent) || TextUtils.isEmpty(eVar.intro)) {
            this.dyR.setVisibility(8);
            this.dyU.setVisibility(8);
            this.dyK.setVisibility(0);
            com.ximalaya.ting.android.host.c.e.log("播放页==checkShowVipFirstListenLayout会员抢先听判断==数据异常==2");
            return false;
        }
        com.ximalaya.ting.android.host.c.e.log("播放页==checkShowVipFirstListenLayout会员抢先听判断==展示内容=3");
        this.dyR.setVisibility(0);
        this.dyU.setVisibility(0);
        this.dyK.setVisibility(8);
        this.dyT.setText(eVar.buttonContent);
        this.dyS.setText(eVar.intro);
        com.ximalaya.ting.lite.main.play.c.a.b(1, this.dyT, aza());
        this.dyT.setOnClickListener(new AnonymousClass3());
        com.ximalaya.ting.android.host.c.e.log("播放页==checkShowVipFirstListenLayout会员抢先听判断==数据异常==4");
        return true;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.fragment.PlayFragment$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PlayFragment.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.fragment.PlayFragment$11", "android.view.View", "v", "", "void"), 961);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            if (q.KC().cV(view)) {
                com.ximalaya.ting.lite.main.play.c.a.a(PlayFragment.this.dyT, PlayFragment.this.aza());
                PlayFragment.this.er(view);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new f(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private boolean ayS() {
        com.ximalaya.ting.android.host.c.e.log("播放页==checkShowNeedOnlyOpenVipCanListenLayout==templateUrl=");
        Track trackAza = aza();
        if (this.dyX == null || trackAza == null) {
            this.dyR.setVisibility(8);
            this.dyU.setVisibility(8);
            this.dyK.setVisibility(0);
            com.ximalaya.ting.android.host.c.e.log("播放页==checkShowNeedOnlyOpenVipCanListenLayout==数据异常==2");
            return false;
        }
        if (!trackAza.isVipTrack() || com.ximalaya.ting.android.host.manager.a.c.SO() || trackAza.getSampleDuration() > 0 || trackAza.isFree()) {
            this.dyR.setVisibility(8);
            this.dyU.setVisibility(8);
            this.dyK.setVisibility(0);
            com.ximalaya.ting.android.host.c.e.log("播放页==checkShowNeedOnlyOpenVipCanListenLayout==数据异常==3");
            return false;
        }
        com.ximalaya.ting.android.host.model.play.c cVar = this.dyX;
        if (cVar == null || cVar.vipResourceTrackPlayEndBtns == null || this.dyX.vipResourceTrackPlayEndBtns.size() == 0) {
            this.dyR.setVisibility(8);
            this.dyU.setVisibility(8);
            this.dyK.setVisibility(0);
            com.ximalaya.ting.android.host.c.e.log("播放页=checkShowAuditionFinishLayout===数据为空=4");
            return false;
        }
        com.ximalaya.ting.android.host.model.play.e eVar = this.dyX.vipResourceTrackPlayEndBtns.get(0);
        if (eVar == null || TextUtils.isEmpty(eVar.url) || TextUtils.isEmpty(eVar.buttonContent)) {
            this.dyR.setVisibility(8);
            this.dyU.setVisibility(8);
            this.dyK.setVisibility(0);
            com.ximalaya.ting.android.host.c.e.log("播放页=checkShowAuditionFinishLayout===数据为空=5");
            return false;
        }
        this.dyR.setVisibility(0);
        this.dyU.setVisibility(0);
        this.dyK.setVisibility(8);
        this.dyT.setText(eVar.buttonContent);
        this.dyS.setText("本条声音需开通会员才可收听哦");
        com.ximalaya.ting.lite.main.play.c.a.b(4, this.dyT, aza());
        this.dyT.setOnClickListener(new AnonymousClass4());
        com.ximalaya.ting.android.host.c.e.log("播放页=checkShowAuditionFinishLayout===数据为空=6");
        return true;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.fragment.PlayFragment$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PlayFragment.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.fragment.PlayFragment$12", "android.view.View", "v", "", "void"), 1046);
        }

        AnonymousClass4() {
        }

        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            if (q.KC().cV(view)) {
                com.ximalaya.ting.lite.main.play.c.a.a(PlayFragment.this.dyT, PlayFragment.this.aza());
                PlayFragment.this.eq(view);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new g(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private boolean ayT() {
        Track trackAza = aza();
        if (trackAza == null || trackAza.isVipTrack() || trackAza.isFree() || trackAza.getSampleDuration() > 0 || !trackAza.isPaid()) {
            this.dyR.setVisibility(8);
            this.dyU.setVisibility(8);
            this.dyK.setVisibility(0);
            com.ximalaya.ting.android.host.c.e.log("播放页=checkShowPaidAuthorizedLayout===数据为空=1");
            return false;
        }
        if (trackAza.isAuthorized()) {
            this.dyR.setVisibility(8);
            this.dyU.setVisibility(8);
            this.dyK.setVisibility(0);
            com.ximalaya.ting.android.host.c.e.log("播放页=checkShowPaidAuthorizedLayout===数据为空=3");
            return false;
        }
        this.dyR.setVisibility(0);
        this.dyU.setVisibility(0);
        this.dyK.setVisibility(8);
        if (com.ximalaya.ting.android.host.util.a.h.eq(this.mActivity)) {
            this.dyT.setText("打开喜马拉雅完整版");
        } else {
            this.dyT.setText("下载喜马拉雅完整版");
        }
        this.dyS.setText("本节目仅限喜马拉雅完整版内收听");
        com.ximalaya.ting.lite.main.play.c.a.b(5, this.dyT, aza());
        this.dyT.setOnClickListener(new AnonymousClass5());
        com.ximalaya.ting.android.host.c.e.log("播放页=checkShowPaidAuthorizedLayout===数据为空=4");
        return true;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.fragment.PlayFragment$5, reason: invalid class name */
    class AnonymousClass5 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PlayFragment.java", AnonymousClass5.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.fragment.PlayFragment$13", "android.view.View", "v", "", "void"), 1108);
        }

        AnonymousClass5() {
        }

        static final void a(AnonymousClass5 anonymousClass5, View view, org.a.a.a aVar) {
            if (q.KC().cV(view)) {
                com.ximalaya.ting.lite.main.play.c.a.a(PlayFragment.this.dyT, PlayFragment.this.aza());
                PlayFragment.this.es(view);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new h(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void es(View view) {
        String str;
        if (!com.ximalaya.ting.android.host.util.a.h.eq(this.mActivity)) {
            com.ximalaya.ting.android.host.manager.j.j.VG().VH();
            return;
        }
        long jAzu = azu();
        if (jAzu > 0) {
            str = "iting://open?msg_type=11&track_id=" + jAzu;
        } else {
            str = "iting://open";
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            com.ximalaya.ting.android.framework.g.g.fz("打开失败");
        }
    }

    private void ayU() {
        com.ximalaya.ting.android.host.model.play.c cVar;
        com.ximalaya.ting.android.host.model.play.e eVar;
        if (com.ximalaya.ting.android.opensdk.player.a.eS(getContext()).isPlaying() || (cVar = this.dyX) == null || (eVar = cVar.vipResourceVipFirstVoiceAlert) == null || TextUtils.isEmpty(eVar.buttonContent)) {
            return;
        }
        PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(getContext()).alh();
        if (playableModelAlh instanceof Track) {
            Track track = (Track) playableModelAlh;
            track.setTemplateId(-1);
            track.setTemplateUrl(eVar.buttonContent);
            com.ximalaya.ting.android.opensdk.player.a.eS(getContext()).C(track);
            com.ximalaya.ting.android.host.manager.t.d.a(getContext(), track, (u.c) null, (u.d) null);
        }
    }

    public void ayV() {
        com.ximalaya.ting.lite.main.play.b.a aVar = this.dyq;
        if (aVar == null) {
            return;
        }
        aVar.aj(aza());
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void cP(boolean z) {
        super.cP(z);
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).fb(com.ximalaya.ting.android.host.util.c.d.afY());
    }

    protected int ayW() {
        return com.ximalaya.ting.android.a.a.e.main_titlebar_back_down_new_selector;
    }

    protected int ayX() {
        return com.ximalaya.ting.android.a.a.e.main_ic_play_fragment_share_black_selector;
    }

    protected int ayY() {
        return com.ximalaya.ting.android.a.a.e.main_ic_back_down_light_selector;
    }

    protected int ayZ() {
        return com.ximalaya.ting.android.a.a.e.main_ic_play_fragment_share_light_selector;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kh() {
        com.ximalaya.ting.android.xmutil.d.i("PlayFragmentLifeCycle", "onPlayStart");
        if (IX()) {
            a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.play.fragment.PlayFragment.6
                @Override // com.ximalaya.ting.android.framework.a.a
                public void onReady() {
                    PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(PlayFragment.this.mContext).alh();
                    if (PlayFragment.this.aza() == null || playableModelAlh == null || playableModelAlh.equals(PlayFragment.this.aza())) {
                        if (PlayFragment.this.dzd == 2) {
                            PlayFragment.this.loadData();
                        }
                    } else {
                        PlayFragment playFragment = PlayFragment.this;
                        playFragment.a(playFragment.aza(), playableModelAlh);
                        PlayFragment.this.azn();
                    }
                    PlayFragment.this.dp(true);
                    PlayFragment.this.azp();
                    com.ximalaya.ting.android.host.manager.t.d.stop();
                    PlayFragment.this.azl();
                    PlayFragment.this.dyR.setVisibility(8);
                    PlayFragment.this.dyU.setVisibility(8);
                    PlayFragment.this.dyK.setVisibility(0);
                }
            });
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Ki() {
        com.ximalaya.ting.android.xmutil.d.i("PlayFragmentLifeCycle", "onPlayPause");
        if (IX()) {
            dp(false);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kj() {
        com.ximalaya.ting.android.xmutil.d.i("PlayFragmentLifeCycle", "onPlayStop");
        if (IX()) {
            dp(false);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kk() {
        com.ximalaya.ting.android.xmutil.d.i("PlayFragmentLifeCycle", "onSoundPlayComplete");
        if (IX()) {
            dp(false);
            com.ximalaya.ting.android.host.c.e.log("播放页=播放完成===");
            if (ayP()) {
                return;
            }
            ayQ();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void a(PlayableModel playableModel, PlayableModel playableModel2) {
        com.ximalaya.ting.android.xmutil.d.i("PlayFragmentLifeCycle", "onSoundSwitch");
        ayM();
        if (playableModel2 == null || !(playableModel2 instanceof Track)) {
            return;
        }
        com.ximalaya.ting.lite.main.play.b.a aVar = this.dyq;
        if (aVar != null) {
            aVar.ai((Track) playableModel2);
        }
        if (IX()) {
            azn();
            dp(com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).isPlaying());
            loadData();
            this.dyu.scrollTo(0, 0);
            if (aza() != null) {
                setTrackTitle(aza().getTrackTitle());
            }
            azf();
            com.ximalaya.ting.lite.main.play.manager.b bVar = this.dzj;
            if (bVar != null) {
                bVar.a(this.dyM, this.dyN);
            }
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Km() {
        if (IX()) {
            azm();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kn() {
        if (IX()) {
            if (com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).alg() == 0) {
                stopLoading();
            } else {
                if (com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).alP()) {
                    return;
                }
                azl();
            }
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void jp(int i) {
        if (IX()) {
            nX(i);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void bK(int i, int i2) {
        Track trackAza;
        if (IX() && (trackAza = aza()) != null && i2 > 0) {
            this.dyC.setMax(com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).getDuration());
            if (this.dyC.getMax() == 0) {
                this.dyC.setMax(100);
            }
            this.dyC.setProgress(i);
            if (trackAza.getSampleDuration() > 0 && !trackAza.isFree() && trackAza.isVipTrack() && !trackAza.isAuthorized()) {
                this.dyD.setText("试听" + trackAza.getSampleDuration() + "秒");
                if (this.dyD.isSelected()) {
                    return;
                }
                this.dyD.setSelected(true);
                return;
            }
            if (trackAza.getSampleDuration() > 0 && !trackAza.isFree() && !trackAza.isVipTrack() && !trackAza.isFree() && trackAza.isPaid() && !trackAza.isAuthorized()) {
                this.dyD.setText("试听" + trackAza.getSampleDuration() + "秒");
                if (this.dyD.isSelected()) {
                    return;
                }
                this.dyD.setSelected(true);
                return;
            }
            this.dyD.setText(com.ximalaya.ting.android.host.util.a.k.n(i / 1000.0f) + "/" + com.ximalaya.ting.android.host.util.a.k.n(i2 / 1000.0f));
            if (this.dyD.isSelected()) {
                this.dyD.setSelected(false);
            }
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public boolean a(XmPlayerException xmPlayerException) {
        if (xmPlayerException != null) {
            xmPlayerException.printStackTrace();
        }
        if (!IX()) {
            return false;
        }
        dp(false);
        return false;
    }

    @Override // com.ximalaya.ting.lite.main.play.view.RichSeekBar.b
    public void onStopTrackingTouch(SeekBar seekBar) {
        PluginAgent.aspectOf().seekBarStopTrack(org.a.b.b.b.a(aJs, this, this, seekBar));
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).seekTo((int) ((seekBar.getProgress() / seekBar.getMax()) * com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).getDuration()));
    }

    @Override // com.ximalaya.ting.lite.main.play.view.RichSeekBar.b
    public void onStartTrackingTouch(SeekBar seekBar) {
        PluginAgent.aspectOf().seekBarStartTrack(org.a.b.b.b.a(bsq, this, this, seekBar));
        if (this.dyC.aBc()) {
        }
    }

    @Override // com.ximalaya.ting.lite.main.play.view.RichSeekBar.b
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        int duration = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).getDuration();
        String strN = com.ximalaya.ting.android.host.util.a.k.n(i / 1000.0f);
        String strN2 = com.ximalaya.ting.android.host.util.a.k.n(duration / 1000.0f);
        this.dyD.setText(strN + "/" + strN2);
    }

    @Override // com.ximalaya.ting.android.host.view.list.NotifyingScrollView.a
    public void a(ScrollView scrollView, int i, int i2, int i3, int i4) {
        this.bLR = i2;
        nV(i2);
        nW(i2);
    }

    @Override // com.ximalaya.ting.android.host.view.list.NotifyingScrollView.b
    public void a(NotifyingScrollView notifyingScrollView, int i) {
        com.ximalaya.ting.lite.main.play.view.a aVar = this.dys;
        if (aVar != null) {
            aVar.b(notifyingScrollView, i);
        }
    }

    @Override // com.ximalaya.ting.lite.main.play.a.c
    public Track aza() {
        com.ximalaya.ting.lite.main.play.b.a aVar = this.dyq;
        if (aVar == null) {
            return null;
        }
        return aVar.azA();
    }

    private void azc() {
        this.dyC = (RichSeekBar) findViewById(com.ximalaya.ting.android.a.a.f.main_seek_bar);
        this.dyD = this.dyC.getSeekBarTime();
        this.dyw = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_play_pause);
        this.dyz = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_loading);
        this.dyx = (ImageButton) findViewById(com.ximalaya.ting.android.a.a.f.main_next);
        this.dyy = (ImageButton) findViewById(com.ximalaya.ting.android.a.a.f.main_previous);
        this.dyA = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_playlist);
        this.dyB = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_time_off);
        this.dyC.setOnSeekBarChangeListener(this);
        this.dyw.setOnClickListener(this);
        this.dyz.setOnClickListener(this);
        this.dyx.setOnClickListener(this);
        this.dyy.setOnClickListener(this);
        this.dyA.setOnClickListener(this);
        this.dyB.setOnClickListener(this);
        AutoTraceHelper.a(this.dyz, this);
        AutoTraceHelper.a(this.dyx, this);
        AutoTraceHelper.a(this.dyy, this);
        AutoTraceHelper.a(this.dyA, this);
        AutoTraceHelper.a(this.dyB, this);
        AutoTraceHelper.a(this.dyw, this);
    }

    private void azd() {
        this.brW.setOnTouchListener(new View.OnTouchListener() { // from class: com.ximalaya.ting.lite.main.play.fragment.PlayFragment.7
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        this.dyO.setOnClickListener(this);
        AutoTraceHelper.a(this.dyO, this);
        this.dyu.setOnScrollChangedListener(this);
        this.dyu.setOnScrollStateChangedListener(this);
        findViewById(com.ximalaya.ting.android.a.a.f.main_reload_info).setOnClickListener(this);
        this.dyG.setOnClickListener(this);
        this.dyJ.setOnClickListener(this);
        AutoTraceHelper.a(findViewById(com.ximalaya.ting.android.a.a.f.main_reload_info), this);
        AutoTraceHelper.a(this.dyG, this);
        AutoTraceHelper.a(this.dyJ, this);
    }

    public void aze() {
        com.ximalaya.ting.lite.main.play.view.e eVar = this.dyt;
        if (eVar != null) {
            eVar.aze();
        }
        com.ximalaya.ting.lite.main.play.view.a aVar = this.dys;
        if (aVar != null) {
            aVar.aze();
        }
        com.ximalaya.ting.lite.main.play.view.f fVar = this.dyr;
        if (fVar != null) {
            fVar.aze();
        }
    }

    private void gn(boolean z) {
        com.ximalaya.ting.lite.main.play.view.a aVar = this.dys;
        if (aVar != null) {
            if (z) {
                aVar.azI();
            } else {
                aVar.azH();
            }
        }
        com.ximalaya.ting.lite.main.play.view.e eVar = this.dyt;
        if (eVar != null) {
            if (z) {
                eVar.azI();
            } else {
                eVar.azH();
            }
        }
        com.ximalaya.ting.lite.main.play.view.f fVar = this.dyr;
        if (fVar != null) {
            if (z) {
                fVar.azI();
            } else {
                fVar.azH();
            }
        }
    }

    public void go(boolean z) {
        if (z) {
            if (this.dyW == null) {
                this.dyW = ((ViewStub) findViewById(com.ximalaya.ting.android.a.a.f.main_view_stub_taihe_copyright)).inflate();
            }
            this.dyW.setVisibility(0);
            return;
        }
        azf();
    }

    public void azf() {
        View view = this.dyW;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public void azg() {
        ((TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_copyright_alert)).setText(this.dyZ);
        findViewById(com.ximalaya.ting.android.a.a.f.main_copyright_alert).setVisibility(0);
        this.dyw.setOnClickListener(this.dzm);
        this.dyB.setOnClickListener(this.dzm);
        this.dyA.setOnClickListener(this.dzm);
        this.dyx.setOnClickListener(this.dzm);
        this.dyy.setOnClickListener(this.dzm);
        AutoTraceHelper.a(this.dyB, this);
        AutoTraceHelper.a(this.dyA, this);
        AutoTraceHelper.a(this.dyx, this);
        AutoTraceHelper.a(this.dyy, this);
        AutoTraceHelper.a(this.dyw, this);
        this.dyC.setCanSeek(false);
    }

    public void azh() {
        findViewById(com.ximalaya.ting.android.a.a.f.main_copyright_alert).setVisibility(8);
        this.dyw.setOnClickListener(this);
        this.dyB.setOnClickListener(this);
        this.dyA.setOnClickListener(this);
        this.dyx.setOnClickListener(this);
        this.dyy.setOnClickListener(this);
        AutoTraceHelper.a(this.dyw, this);
        AutoTraceHelper.a(this.dyB, this);
        AutoTraceHelper.a(this.dyA, this);
        AutoTraceHelper.a(this.dyx, this);
        AutoTraceHelper.a(this.dyy, this);
        this.dyC.setCanSeek(true);
    }

    public void setTrackTitle(String str) {
        this.bIr.setText(str);
    }

    private void azj() {
        if (this.dyK.getVisibility() == 0) {
            this.dyK.startAnimation(AnimationUtils.loadAnimation(this.mContext, com.ximalaya.ting.android.a.a.C0184a.main_play_fra_album_anim));
        }
    }

    public void b(com.ximalaya.ting.android.host.model.play.c cVar) {
        com.ximalaya.ting.android.host.model.play.c.f countInfo;
        com.ximalaya.ting.android.xmutil.d.i("PlayFragmentLifeCycle", "setSoundDetail");
        com.ximalaya.ting.android.xmutil.d.log("PlayFragment渲染框架测试取到数据");
        if (!IX() || cVar == null || aza() == null) {
            return;
        }
        this.dyt.a(this);
        this.dys.a(this);
        this.dyr.a(this);
        Long l = null;
        if (cVar.noCacheInfo != null) {
            countInfo = cVar.noCacheInfo.getCountInfo();
            if (cVar.noCacheInfo != null) {
                a(cVar.noCacheInfo.recAlbumsPanelTitle, cVar.noCacheInfo.associationAlbumsInfo, countInfo);
                com.ximalaya.ting.lite.main.play.view.a aVar = this.dys;
                if (aVar != null) {
                    aVar.a(cVar.noCacheInfo.getAlbumTags(), cVar.trackInfo.categoryId, cVar.trackInfo.categoryName);
                }
            }
        } else {
            this.dys.azH();
            countInfo = null;
        }
        this.dyr.h(cVar);
        if (cVar.albumInfo != null && cVar.trackInfo != null) {
            if (countInfo != null && countInfo.albumSubscribes != null) {
                l = countInfo.albumSubscribes.get(String.valueOf(cVar.albumInfo.albumId));
            }
            this.dyt.a(com.ximalaya.ting.android.host.model.play.c.a.toAlbumM(cVar), l != null ? l.longValue() : 0L);
            this.dyt.b(cVar.trackInfo.shortRichIntro, cVar.backgroundMusicInfos, true);
        }
        ((TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_play_count)).setText(com.ximalaya.ting.android.host.util.a.j.jv(aza().getPlayCount()));
        d(cVar);
        c(cVar);
        if (ayR()) {
            com.ximalaya.ting.android.host.c.e.log("播放页==会员抢先听判断==是=播放声音");
            ayU();
        } else if (ayS()) {
            com.ximalaya.ting.android.host.c.e.log("播放页==必须开通VIP才可以收听==");
        } else if (ayT()) {
            com.ximalaya.ting.android.host.c.e.log("播放页==引导到主app==");
        }
        azk();
    }

    private void azk() {
        com.ximalaya.ting.android.host.model.play.c cVar;
        com.ximalaya.ting.android.host.c.e.log("播放页==更新声音贴片信息==");
        Track trackAza = aza();
        if (trackAza == null) {
            com.ximalaya.ting.android.host.c.e.log("播放页==更新声音贴片信息=数据错误==1");
            return;
        }
        if (!trackAza.isVipTrack() || trackAza.getSampleDuration() <= 0 || trackAza.isFree() || (cVar = this.dyX) == null || cVar.albumInfo == null) {
            return;
        }
        com.ximalaya.ting.android.host.model.play.c.k kVar = this.dyX.albumInfo.paidVoiceAlertTemplate;
        if (kVar == null || TextUtils.isEmpty(kVar.templateUrl)) {
            com.ximalaya.ting.android.host.c.e.log("播放页==更新声音贴片信息=数据错误==2");
            return;
        }
        PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).alh();
        if (playableModelAlh instanceof Track) {
            Track track = (Track) playableModelAlh;
            track.setTemplateId(kVar.templateId);
            track.setTemplateName(kVar.templateName);
            track.setTemplateUrl(kVar.templateUrl);
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).C(track);
            com.ximalaya.ting.android.host.manager.t.d.a(this.mContext, track);
            com.ximalaya.ting.android.host.c.e.log("播放页==更新声音贴片信息成功==templateUrl=" + kVar.templateUrl);
        }
    }

    private void c(com.ximalaya.ting.android.host.model.play.c cVar) {
        if (cVar == null || cVar.albumInfo == null) {
            this.dyQ.setVisibility(8);
            this.dyP.setVisibility(8);
        } else if (cVar.albumInfo.isVipTrack()) {
            this.dyQ.setVisibility(0);
            this.dyP.setVisibility(0);
        } else {
            this.dyQ.setVisibility(8);
            this.dyP.setVisibility(8);
        }
    }

    private void nW(int i) {
        int i2;
        if (this.dzi) {
            this.dzi = false;
            return;
        }
        int i3 = this.dza;
        if (i > i3) {
            i = i3;
        }
        int i4 = this.dza;
        if (i4 == 0) {
            i2 = 0;
        } else {
            i2 = i / i4 > 1 ? 255 : (i * 255) / i4;
        }
        View view = this.dyF;
        if (view != null) {
            view.setVisibility(i2 != 255 ? 4 : 0);
        }
    }

    public void azl() {
        stopLoading();
        if (this.dyC != null) {
            if (!com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).alP()) {
                this.dyC.setCanSeek(true);
            } else {
                this.dyC.setCanSeek(false);
            }
        }
    }

    public void azm() {
        startLoading();
        RichSeekBar richSeekBar = this.dyC;
        if (richSeekBar != null) {
            richSeekBar.setCanSeek(false);
        }
    }

    public void azn() {
        RichSeekBar richSeekBar = this.dyC;
        if (richSeekBar != null) {
            richSeekBar.setMax(100);
            this.dyC.setProgress(0);
            this.dyC.setCanSeek(false);
        }
        Track trackAza = aza();
        if (trackAza != null && trackAza.getSampleDuration() > 0 && !trackAza.isFree() && trackAza.isVipTrack() && !trackAza.isAuthorized()) {
            this.dyD.setText("试听" + trackAza.getSampleDuration() + "秒");
            this.dyD.setSelected(true);
            com.ximalaya.ting.android.host.c.e.log("播放页===设置颜色==+VIP试听==");
            return;
        }
        if (trackAza != null && trackAza.getSampleDuration() > 0 && !trackAza.isFree() && !trackAza.isVipTrack() && trackAza.isPaid() && !trackAza.isAuthorized()) {
            com.ximalaya.ting.android.host.c.e.log("播放页===设置颜色==+精品试听==");
            this.dyD.setText("试听" + trackAza.getSampleDuration() + "秒");
            this.dyD.setSelected(true);
            return;
        }
        com.ximalaya.ting.android.host.c.e.log("播放页===设置颜色==+正常颜色==");
        long duration = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).getDuration();
        this.dyD.setText("00:00/" + com.ximalaya.ting.android.host.util.a.k.n(duration / 1000));
        this.dyD.setSelected(false);
    }

    private synchronized void nX(int i) {
        if (this.dyq == null) {
            return;
        }
        if (!com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).alq()) {
            i = 100;
        }
        if (this.dyC != null && this.dyq.azA() != null) {
            int duration = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).getDuration();
            if (duration != 0) {
                if (this.dyC.getMax() != duration) {
                    this.dyC.setMax(duration);
                }
            } else {
                this.dyC.setMax(100);
            }
            this.dyC.setSecondaryProgress((i * this.dyC.getMax()) / 100);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float f, String str) {
        if (IX()) {
            this.dyE.setVisibility(0);
            this.dyE.setText(str);
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).ak(f);
        }
    }

    public void nS(int i) {
        if (IX()) {
            azp();
            boolean z = true;
            if (com.ximalaya.ting.android.host.service.a.clo > 1) {
                boolean z2 = com.ximalaya.ting.android.opensdk.util.m.fr(eY()).getBoolean("isOnForPlan", false);
                int i2 = com.ximalaya.ting.android.opensdk.util.m.fr(eY()).getInt("delay_minutes_index", -1);
                if (!z2 || (i2 != 2 && i2 != 3)) {
                    z = false;
                }
                if (z) {
                    com.ximalaya.ting.lite.main.play.b.b bVar = this.dyp;
                    if (bVar != null && bVar.azG() != null) {
                        com.ximalaya.ting.android.opensdk.player.a.eS(eY()).c(this.dyp.azG());
                    }
                    PlanTerminateFragment.dt(eY());
                    TextView textView = this.dyB;
                    if (textView != null) {
                        textView.setText("更多功能");
                    }
                }
            }
        }
    }

    public void azo() {
        com.ximalaya.ting.lite.main.play.b.b bVar = this.dyp;
        if (bVar == null) {
            return;
        }
        bVar.a(new WeakReference<>(this.dyB), (Advertis) null);
    }

    public void a(com.ximalaya.ting.android.host.model.h.b bVar) {
        if (bVar == null || bVar.getCloudTrack() == null || aza() == null || this.dze != 1 || !IX()) {
            return;
        }
        com.ximalaya.ting.android.host.manager.p.a.Xs().post(new Runnable() { // from class: com.ximalaya.ting.lite.main.play.fragment.PlayFragment.8
            @Override // java.lang.Runnable
            public void run() {
                com.ximalaya.ting.android.opensdk.player.e.d dVarG;
                if (PlayFragment.this.aza() == null || (dVarG = com.ximalaya.ting.android.opensdk.player.e.f.apk().g(1, PlayFragment.this.aza())) == null) {
                    return;
                }
                dVarG.apg();
            }
        });
    }

    private void d(com.ximalaya.ting.android.host.model.play.c cVar) {
        if (cVar.noCacheInfo == null || cVar.noCacheInfo.trackMarks == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int duration = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).getDuration();
        for (com.ximalaya.ting.android.host.model.play.c.o oVar : cVar.noCacheInfo.trackMarks) {
            RichSeekBar.a aVar = new RichSeekBar.a();
            aVar.id = oVar.markId;
            aVar.atN = (oVar.markTime * 1000) / duration;
            arrayList.add(aVar);
        }
        this.dyC.setKeyPoints(arrayList);
    }

    private void startLoading() {
        if (IX()) {
            this.dyz.setVisibility(0);
            com.ximalaya.ting.android.host.util.d.a.f(this.mContext, this.dyz);
            this.dyG.setImageResource(com.ximalaya.ting.android.a.a.e.host_playpage_icon_loading);
            com.ximalaya.ting.android.host.util.d.a.f(this.mContext, this.dyG);
        }
    }

    private void stopLoading() {
        ImageView imageView = this.dyz;
        if (imageView != null) {
            com.ximalaya.ting.android.host.util.d.a.dl(imageView);
            this.dyz.setVisibility(8);
        }
        ImageView imageView2 = this.dyG;
        if (imageView2 != null) {
            com.ximalaya.ting.android.host.util.d.a.dl(imageView2);
            this.dyG.setImageResource(com.ximalaya.ting.android.a.a.e.host_icon_play_status);
        }
    }

    public void nY(int i) {
        if (this.dzd == i) {
            return;
        }
        View viewFindViewById = findViewById(com.ximalaya.ting.android.a.a.f.main_pb_loading);
        View viewFindViewById2 = findViewById(com.ximalaya.ting.android.a.a.f.main_reload_info);
        this.dzd = i;
        boolean z = (com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).alq() || com.ximalaya.ting.android.xmutil.f.fN(this.mContext)) ? false : true;
        if (i == 1) {
            viewFindViewById.setVisibility(0);
            viewFindViewById2.setVisibility(8);
            gn(false);
        } else if (i == 2) {
            viewFindViewById.setVisibility(8);
            viewFindViewById2.setVisibility(0);
            gn(false);
        } else if (z || i == 0) {
            viewFindViewById.setVisibility(8);
            viewFindViewById2.setVisibility(8);
            gn(true);
        }
    }

    public void dp(boolean z) {
        com.ximalaya.ting.android.xmutil.d.i("PlayFragment", "setPlayPauseBtnStatus invoked");
        if (IX()) {
            if (z) {
                gp(true);
                this.dyw.setContentDescription("暂停");
            } else {
                gp(false);
                this.dyw.setContentDescription("开始播放");
            }
            ImageView imageView = this.dyG;
            if (imageView != null) {
                imageView.setSelected(z);
                this.dyI.setText(z ? "播放中" : "已暂停");
                this.dyH.setImageResource(com.ximalaya.ting.android.a.a.e.host_anim_play_flag_black);
                if (z && (this.dyH.getDrawable() instanceof AnimationDrawable)) {
                    final AnimationDrawable animationDrawable = (AnimationDrawable) this.dyH.getDrawable();
                    this.dyH.post(new Runnable() { // from class: com.ximalaya.ting.lite.main.play.fragment.PlayFragment.9
                        @Override // java.lang.Runnable
                        public void run() {
                            AnimationDrawable animationDrawable2 = animationDrawable;
                            if (animationDrawable2 == null || animationDrawable2.isRunning()) {
                                return;
                            }
                            animationDrawable.start();
                        }
                    });
                } else {
                    this.dyH.setImageResource(com.ximalaya.ting.android.a.a.e.host_playpage_icon_dynamic_rhythm_p1);
                }
            }
        }
    }

    public void azp() {
        boolean zAls = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).als();
        boolean zAlr = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).alr();
        boolean z = true;
        if (com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).alm() == com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_LIST_LOOP && !com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).alo().isEmpty()) {
            zAlr = true;
        } else if (!LQ()) {
            z = zAls;
        }
        ImageButton imageButton = this.dyx;
        if (imageButton == null || this.dyy == null) {
            return;
        }
        imageButton.setEnabled(z);
        this.dyy.setEnabled(zAlr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gp(boolean z) {
        com.ximalaya.ting.android.xmutil.d.i("PlayFragment", "updatePlayButton invoked");
        if (z == this.dzh) {
            return;
        }
        if (this.dzg) {
            this.dyY.clear();
            this.dyY.add(Boolean.valueOf(z));
            return;
        }
        this.dzg = true;
        this.dzh = z;
        this.dyw.setImageResource(z ? com.ximalaya.ting.android.a.a.e.main_play_to_pause : com.ximalaya.ting.android.a.a.e.main_pause_to_play);
        if (this.dyw.getDrawable() instanceof AnimationDrawable) {
            ((AnimationDrawable) this.dyw.getDrawable()).start();
        }
        this.dyw.postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.main.play.fragment.PlayFragment.10
            @Override // java.lang.Runnable
            public void run() {
                PlayFragment.this.dzg = false;
                if (com.ximalaya.ting.android.host.util.a.l.c(PlayFragment.this.dyY)) {
                    return;
                }
                boolean zBooleanValue = ((Boolean) PlayFragment.this.dyY.get(0)).booleanValue();
                PlayFragment.this.dyY.clear();
                PlayFragment.this.gp(zBooleanValue);
            }
        }, 300L);
    }

    private void azq() {
        com.ximalaya.ting.android.host.util.c.d.eL(this.mContext);
        if (com.ximalaya.ting.android.host.service.a.clo <= 0 || !com.ximalaya.ting.android.opensdk.util.m.fr(this.mContext).getBoolean("isOnForPlan", false)) {
            return;
        }
        com.ximalaya.ting.android.framework.g.g.eQ(com.ximalaya.ting.android.host.service.a.clo + "集后关闭");
    }

    private void azr() {
        com.ximalaya.ting.android.host.util.c.d.eK(this.mContext);
        if (com.ximalaya.ting.android.host.service.a.clo <= 0 || !com.ximalaya.ting.android.opensdk.util.m.fr(this.mContext).getBoolean("isOnForPlan", false)) {
            return;
        }
        com.ximalaya.ting.android.framework.g.g.eQ(com.ximalaya.ting.android.host.service.a.clo + "集后关闭");
    }

    private void azs() {
        if (!com.ximalaya.ting.android.host.manager.i.a.Vp()) {
            if (this.dyw.getContentDescription().equals(jm(com.ximalaya.ting.android.a.a.i.main_pause))) {
                com.ximalaya.ting.android.host.manager.i.a.dC(this.mContext);
                dp(false);
            } else {
                com.ximalaya.ting.android.host.manager.i.a.dD(this.mContext);
                dp(true);
            }
        }
        if (!com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).isPlaying()) {
            Track trackAza = aza();
            if (trackAza != null && trackAza.isVipFirstListenTrack() && !com.ximalaya.ting.android.host.manager.a.c.SO()) {
                com.ximalaya.ting.android.framework.g.g.fz("开通会员即可抢先收听哦");
                return;
            }
            if (trackAza != null && trackAza.isVipTrack() && trackAza.getSampleDuration() <= 0 && !trackAza.isFree() && !com.ximalaya.ting.android.host.manager.a.c.SO()) {
                com.ximalaya.ting.android.framework.g.g.fz("开通会员即可收听哦");
                return;
            } else if (trackAza != null && trackAza.isPaid() && !trackAza.isVipTrack() && !trackAza.isFree() && trackAza.getSampleDuration() <= 0 && !trackAza.isAuthorized()) {
                com.ximalaya.ting.android.framework.g.g.fz("请使用喜马拉雅完整版播放本节目");
            }
        }
        com.ximalaya.ting.android.host.util.c.d.eM(this.mContext);
    }

    private void a(String str, com.ximalaya.ting.android.host.model.play.c.b[] bVarArr, com.ximalaya.ting.android.host.model.play.c.f fVar) {
        Long l;
        Long l2;
        ArrayList arrayList = new ArrayList();
        if (bVarArr != null) {
            for (int i = 0; i < Math.min(bVarArr.length, 6); i++) {
                if (bVarArr[i] != null) {
                    AlbumM albumMConver = bVarArr[i].conver();
                    long jLongValue = 0;
                    long jLongValue2 = (fVar == null || fVar.albumPlays == null || (l2 = fVar.albumPlays.get(String.valueOf(albumMConver.getId()))) == null) ? 0L : l2.longValue();
                    if (fVar != null && fVar.albumTracks != null && (l = fVar.albumTracks.get(String.valueOf(albumMConver.getId()))) != null) {
                        jLongValue = l.longValue();
                    }
                    albumMConver.setPlayCount(jLongValue2);
                    albumMConver.setIncludeTrackCount(jLongValue);
                    arrayList.add(albumMConver);
                }
            }
        }
        com.ximalaya.ting.lite.main.play.view.a aVar = this.dys;
        if (aVar != null) {
            aVar.setList(arrayList);
            this.dys.setTitle(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void azt() {
        com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
        if (aVarAkW != null) {
            if (!((aVarAkW.Xk() && com.ximalaya.ting.android.xmutil.f.fP(this.mContext) && (com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).alh() == null || com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).alq())) ? false : true) && aVarAkW.Xd()) {
                com.ximalaya.ting.android.framework.g.g.eQ("免流量播放");
            }
        }
    }

    private boolean LQ() {
        PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(eY()).alh();
        return playableModelAlh != null && "track".equals(playableModelAlh.getKind()) && ((Track) playableModelAlh).getPlaySource() == 31;
    }

    private void et(View view) {
        com.ximalaya.ting.android.host.model.play.c cVar = this.dyX;
        if (cVar == null || cVar.albumInfo == null) {
            return;
        }
        com.ximalaya.ting.android.host.model.play.c.a aVar = this.dyX.albumInfo;
        a(AlbumFragmentNew.a(aVar.title, aVar.albumId, 10, 24), view);
    }

    private void eu(View view) {
        com.ximalaya.ting.lite.main.play.b.b bVar = this.dyp;
        if (bVar != null) {
            bVar.b(view, null);
        }
    }

    public long azu() {
        com.ximalaya.ting.lite.main.play.b.a aVar = this.dyq;
        if (aVar == null) {
            return 0L;
        }
        if (aVar.azA() != null) {
            return this.dyq.azA().getDataId();
        }
        com.ximalaya.ting.android.host.model.play.c cVar = this.dyX;
        if (cVar == null || cVar.trackInfo == null) {
            return 0L;
        }
        return this.dyX.trackInfo.trackId;
    }

    public void ah(Track track) {
        com.ximalaya.ting.lite.main.play.b.a aVar = this.dyq;
        if (aVar != null) {
            aVar.ai(track);
        }
    }

    public void e(com.ximalaya.ting.android.host.model.play.c cVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("播放页=保存PlayingSoundInfo===setSoundInfo=isNull");
        sb.append(cVar == null);
        com.ximalaya.ting.android.host.c.e.log(sb.toString());
        this.dyX = cVar;
    }

    class a implements SlideView.a {
        a() {
        }

        @Override // com.ximalaya.ting.android.framework.view.SlideView.a
        public boolean IF() {
            PlayFragment.this.j(true, false);
            FragmentActivity fragmentActivityEY = PlayFragment.this.eY();
            if (fragmentActivityEY instanceof MainActivity) {
                ((MainActivity) fragmentActivityEY).I(PlayFragment.this);
            }
            return true;
        }
    }

    class b implements SlideView.b {
        @Override // com.ximalaya.ting.android.framework.view.SlideView.b
        public void KZ() {
        }

        b() {
        }

        @Override // com.ximalaya.ting.android.framework.view.SlideView.b
        public void KY() {
            PlayFragment.this.j(true, true);
        }

        @Override // com.ximalaya.ting.android.framework.view.SlideView.b
        public void La() {
            PlayFragment.this.k(true, true);
        }
    }

    @Override // com.ximalaya.ting.android.xmtrace.AutoTraceHelper.IDataProvider
    public Object getData() {
        com.ximalaya.ting.lite.main.play.b.a aVar = this.dyq;
        if (aVar != null) {
            return aVar.azA();
        }
        return null;
    }
}
