package com.ximalaya.ting.lite.main.play.fragment;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.bugly.Bugly;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.view.TopSlideView1;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.album.SubordinatedAlbum;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNew;
import com.ximalaya.ting.lite.main.model.play.OneKeyMetadatasModel;
import com.ximalaya.ting.lite.main.play.dialog.OneKeyChooseTypeDialogFragment;
import com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class OneKeyPlayNewPlusFragment extends BaseFragment2 implements View.OnClickListener, com.ximalaya.ting.android.opensdk.player.service.c {
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private TopSlideView1 djQ;
    private LinearLayout dxI;
    private TextView dxJ;
    private View dxK;
    private TextView dxL;
    private TextView dxM;
    private TextView dxN;
    private ImageView dxO;
    private LinearLayout dxP;
    private ImageView dxQ;
    private ImageView dxR;
    private ImageView dxS;
    private ImageView dxT;
    private TextView dxU;
    private com.ximalaya.ting.android.opensdk.player.service.c dxV;
    private com.ximalaya.ting.android.opensdk.util.m dxW;
    private PlanTerminateFragment dxX;
    private ScheduledExecutorService dxY;
    private long leftTime;
    private OneKeyChooseTypeDialogFragment dxZ = null;
    private long dya = -1;
    private boolean dyb = false;
    private long dyc = -1;
    private String TAG = "OneKeyPlayNewPlusFragment";

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("OneKeyPlayNewPlusFragment.java", OneKeyPlayNewPlusFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_AVAILABLE);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 524);
        aJs = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.play.dialog.OneKeyChooseTypeDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 574);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean LN() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Np() {
        return true;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public boolean a(XmPlayerException xmPlayerException) {
        return false;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void bK(int i, int i2) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void jp(int i) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
    }

    public static void a(BaseFragment2 baseFragment2, long j) {
        if (baseFragment2 == null) {
            return;
        }
        baseFragment2.d(bM(j), com.ximalaya.ting.android.a.a.C0184a.host_dialog_push_in, com.ximalaya.ting.android.a.a.C0184a.host_dialog_push_out);
    }

    public static void a(MainActivity mainActivity, long j) {
        if (mainActivity == null) {
            return;
        }
        mainActivity.d(bM(j), com.ximalaya.ting.android.a.a.C0184a.host_dialog_push_in, com.ximalaya.ting.android.a.a.C0184a.host_dialog_push_out);
    }

    public static OneKeyPlayNewPlusFragment bM(long j) {
        OneKeyPlayNewPlusFragment oneKeyPlayNewPlusFragment = new OneKeyPlayNewPlusFragment();
        Bundle bundle = new Bundle();
        bundle.putLong("key_channel_id", j);
        oneKeyPlayNewPlusFragment.setArguments(bundle);
        return oneKeyPlayNewPlusFragment;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return getClass().getSimpleName();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.dya = arguments.getLong("key_channel_id", -1L);
        }
        this.dxW = com.ximalaya.ting.android.opensdk.util.m.fr(BaseApplication.getMyApplicationContext());
        this.dxK = findViewById(com.ximalaya.ting.android.a.a.f.main_onekey_title_bar);
        this.dxN = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_current_track_name);
        this.dxO = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_current_track_arrow);
        this.djQ = (TopSlideView1) findViewById(com.ximalaya.ting.android.a.a.f.main_one_key_top_slid_view);
        this.dxL = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_onekey_chanel);
        this.dxM = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_timer_close);
        this.dxP = (LinearLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_ll_timer_close);
        this.dxQ = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_onekey_previous);
        this.dxR = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_onekey_next);
        this.dxS = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_iv_back);
        this.dxT = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_iv_onekey_background_image);
        this.dxU = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_onekey_audio_action);
        this.dxI = (LinearLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_ll_choose_xiqu);
        this.dxJ = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_choose_xiqu);
        if (com.ximalaya.ting.android.framework.c.m.but) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.dxK.getLayoutParams();
            layoutParams.topMargin += com.ximalaya.ting.android.framework.g.b.cq(this.mContext);
            this.dxK.setLayoutParams(layoutParams);
        }
        ayC();
        this.dxR.setAlpha(0.5f);
        this.dxQ.setAlpha(0.5f);
        ayB();
        LM().b(this);
        int i = this.dxW.getInt("delay_minutes_index", -1);
        if (this.dxW.getBoolean("isOnForPlan") && i != -1) {
            Ak();
        } else {
            this.dxM.setText("定时关闭");
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ba  */
    private void ayB() {
        boolean z = false;
        if (ayL()) {
            this.dyc = this.dxW.getLong("xiqu_category_has_choose_id", -1L);
            String string = this.dxW.getString("xiqu_category_has_choose_name");
            if (!TextUtils.isEmpty(string)) {
                this.dxJ.setText(string);
            }
            if (this.dyc <= 0) {
                gk(true);
                return;
            } else {
                gk(false);
                this.dxI.setVisibility(0);
            }
        } else {
            this.dxI.setVisibility(4);
        }
        Drawable drawableQ = com.ximalaya.ting.lite.main.play.manager.a.azw().q(this.dya, this.dyc);
        if (drawableQ != null) {
            this.dxT.setImageDrawable(drawableQ);
        }
        PlayableModel playableModelAlh = LM().alh();
        if (playableModelAlh instanceof Track) {
            Track track = (Track) playableModelAlh;
            if (track.getPlaySource() == 31 && track.getChannelId() == this.dya) {
                if (!LM().isPlaying()) {
                    com.ximalaya.ting.android.host.util.c.d.dD(this.mContext);
                }
                this.dxN.setText("正在播放：" + track.getTrackTitle());
                this.dxO.setVisibility(0);
                this.dxL.setText(track.getChannelName());
                nx(track.getChannelCoverPlay());
                ayF();
                ayD();
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        if (z) {
            com.ximalaya.ting.android.host.util.c.d.dC(this.mContext);
            ayG();
            gj(true);
        }
    }

    private void ayC() {
        this.dxU.setOnClickListener(this);
        AutoTraceHelper.a(this.dxU, "default", "");
        this.dxQ.setOnClickListener(this);
        AutoTraceHelper.a(this.dxQ, "default", "");
        this.dxR.setOnClickListener(this);
        AutoTraceHelper.a(this.dxR, "default", "");
        this.dxS.setOnClickListener(this);
        AutoTraceHelper.a(this.dxS, "default", "");
        this.dxP.setOnClickListener(this);
        AutoTraceHelper.a(this.dxP, "default", "");
        this.dxN.setOnClickListener(this);
        AutoTraceHelper.a(this.dxN, "default", "");
        this.dxI.setOnClickListener(this);
        AutoTraceHelper.a(this.dxI, "default", "");
        this.djQ.setOnFinishListener(new a());
        this.djQ.setSlideListener(new b());
    }

    void gj(boolean z) {
        if (this.dyb) {
            return;
        }
        HashMap map = new HashMap();
        map.put("isFirst", "true");
        map.put("unfinished", Bugly.SDK_IS_DEV);
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.CHANNEL_ID, this.dya + "");
        if (ayL()) {
            map.put("subChannelId", this.dyc + "");
        } else {
            map.put("subChannelId", "-1");
        }
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, "-1");
        map.put("ratio", "-1");
        map.put("duration", "-1");
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, "-1");
        map.put("index", "-1");
        map.put("length", "-1");
        this.dyb = true;
        com.ximalaya.ting.lite.main.d.a.p(map, new AnonymousClass1(z));
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment$1, reason: invalid class name */
    class AnonymousClass1 implements com.ximalaya.ting.android.opensdk.b.c<List<com.ximalaya.ting.lite.main.model.play.b>> {
        final /* synthetic */ boolean dyd;

        AnonymousClass1(boolean z) {
            this.dyd = z;
        }

        @Override // com.ximalaya.ting.android.opensdk.b.c
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public void onSuccess(final List<com.ximalaya.ting.lite.main.model.play.b> list) {
            OneKeyPlayNewPlusFragment.this.dyb = false;
            if (OneKeyPlayNewPlusFragment.this.IX()) {
                OneKeyPlayNewPlusFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment.1.1
                    @Override // com.ximalaya.ting.android.framework.a.a
                    public void onReady() {
                        List list2;
                        com.ximalaya.ting.lite.main.model.play.b bVar;
                        if (OneKeyPlayNewPlusFragment.this.IX() && (list2 = list) != null) {
                            if (list2.size() != 0 && (bVar = (com.ximalaya.ting.lite.main.model.play.b) list.get(0)) != null && bVar.trackResult != null) {
                                OneKeyPlayNewPlusFragment.this.nx(bVar.trackResult.getChannelCoverPlay());
                            }
                            com.ximalaya.ting.android.host.manager.q.c.Xx().a(OneKeyPlayNewPlusFragment.this.dya, new com.ximalaya.ting.android.host.manager.q.c.a<Track>() { // from class: com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment.1.1.1
                                @Override // com.ximalaya.ting.android.host.manager.q.c.a
                                /* JADX INFO: renamed from: ag, reason: merged with bridge method [inline-methods] */
                                public void bn(Track track) {
                                    if (OneKeyPlayNewPlusFragment.this.IX()) {
                                        ArrayList arrayList = new ArrayList();
                                        if (track != null && AnonymousClass1.this.dyd) {
                                            arrayList.add(track);
                                        }
                                        for (int i = 0; i < list.size(); i++) {
                                            com.ximalaya.ting.lite.main.model.play.b bVar2 = (com.ximalaya.ting.lite.main.model.play.b) list.get(i);
                                            if (bVar2 != null && bVar2.trackResult != null) {
                                                arrayList.add(bVar2.trackResult);
                                            }
                                        }
                                        com.ximalaya.ting.android.host.util.c.d.a(OneKeyPlayNewPlusFragment.this.mContext, (com.ximalaya.ting.android.opensdk.model.track.a<Track>) OneKeyPlayNewPlusFragment.this.aU(arrayList), 0, false, (View) null);
                                    }
                                }
                            });
                        }
                    }
                });
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.b.c
        public void onError(int i, String str) {
            OneKeyPlayNewPlusFragment.this.dyb = false;
            com.ximalaya.ting.android.framework.g.g.fz(str);
        }
    }

    private void ayD() {
        List<Track> listAlo = LM().alo();
        Track trackEI = com.ximalaya.ting.android.host.util.c.d.eI(this.mContext);
        if (listAlo == null || trackEI == null) {
            return;
        }
        int iIndexOf = listAlo.indexOf(trackEI);
        if (iIndexOf < 0) {
            this.dxQ.setAlpha(0.5f);
            this.dxR.setAlpha(0.5f);
        } else if (iIndexOf == 0) {
            this.dxQ.setAlpha(0.5f);
            this.dxR.setAlpha(1.0f);
        } else if (iIndexOf == listAlo.size() - 1) {
            this.dxQ.setAlpha(1.0f);
            this.dxR.setAlpha(0.5f);
        } else {
            this.dxQ.setAlpha(1.0f);
            this.dxR.setAlpha(1.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.ximalaya.ting.android.opensdk.model.track.a aU(List<Track> list) {
        com.ximalaya.ting.android.opensdk.model.track.c cVar = new com.ximalaya.ting.android.opensdk.model.track.c();
        cVar.setTotalPage(100);
        cVar.setTotalCount(0);
        cVar.setTracks(list);
        HashMap map = new HashMap();
        cVar.setRepeatless(true);
        map.put("page", String.valueOf(0));
        map.put("total_page", "100");
        map.put("channel_id", this.dya + "");
        if (ayL()) {
            map.put("sub_channel_id", this.dyc + "");
        } else {
            map.put("sub_channel_id", "-1");
        }
        map.put("track_base_url", com.ximalaya.ting.android.host.util.b.e.aad().afq());
        cVar.setParams(map);
        return cVar;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
    }

    static final void a(OneKeyPlayNewPlusFragment oneKeyPlayNewPlusFragment, View view, org.a.a.a aVar) {
        if (q.KC().cV(view)) {
            int id = view.getId();
            if (oneKeyPlayNewPlusFragment.nU(id)) {
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_iv_back) {
                oneKeyPlayNewPlusFragment.ID();
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_onekey_audio_action) {
                com.ximalaya.ting.android.host.util.c.d.eM(oneKeyPlayNewPlusFragment.mContext);
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_onekey_previous) {
                com.ximalaya.ting.android.host.util.c.d.eK(oneKeyPlayNewPlusFragment.mActivity);
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_onekey_next) {
                com.ximalaya.ting.android.host.util.c.d.eL(oneKeyPlayNewPlusFragment.mActivity);
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_ll_timer_close) {
                oneKeyPlayNewPlusFragment.ayE();
            } else if (id == com.ximalaya.ting.android.a.a.f.main_tv_current_track_name) {
                oneKeyPlayNewPlusFragment.ep(view);
            } else if (id == com.ximalaya.ting.android.a.a.f.main_ll_choose_xiqu) {
                oneKeyPlayNewPlusFragment.gk(true);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private boolean nU(int i) {
        if (i != com.ximalaya.ting.android.a.a.f.main_onekey_audio_action && i != com.ximalaya.ting.android.a.a.f.main_onekey_previous && i != com.ximalaya.ting.android.a.a.f.main_onekey_next) {
            return false;
        }
        if (ayL() && this.dyc <= 0) {
            gk(true);
            return true;
        }
        PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).alh();
        if (!(playableModelAlh instanceof Track) || ((Track) playableModelAlh).getChannelId() == this.dya) {
            return false;
        }
        if (!com.ximalaya.ting.android.host.util.c.c.eB(this.mContext)) {
            com.ximalaya.ting.android.framework.g.g.fz("目前网络差，请稍后操作～");
        } else {
            gj(true);
        }
        return true;
    }

    private void ep(View view) {
        SubordinatedAlbum album;
        PlayableModel playableModelAlh = LM().alh();
        if (!(playableModelAlh instanceof Track) || (album = ((Track) playableModelAlh).getAlbum()) == null) {
            return;
        }
        AlbumFragmentNew albumFragmentNewA = AlbumFragmentNew.a(album.getAlbumTitle(), album.getAlbumId(), 10, 24);
        ID();
        a(albumFragmentNewA, view);
    }

    private void ayE() {
        if (this.dxX == null && fa() != null) {
            Fragment fragmentZ = fa().Z("PlanTerminateFragment");
            if (fragmentZ instanceof PlanTerminateFragment) {
                this.dxX = (PlanTerminateFragment) fragmentZ;
            }
        }
        if (this.dxX == null) {
            this.dxX = new PlanTerminateFragment();
        }
        if (this.dxX.isAdded()) {
            return;
        }
        PlanTerminateFragment planTerminateFragment = this.dxX;
        android.support.v4.app.j jVarFa = fa();
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, planTerminateFragment, jVarFa, "PlanTerminateFragment");
        try {
            planTerminateFragment.a(jVarFa, "PlanTerminateFragment");
            PluginAgent.aspectOf().afterDFShow(aVarA);
            this.dxX.a(new PlanTerminateFragment.a() { // from class: com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment.5
                @Override // com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment.a
                public void gl(boolean z) {
                    if (z) {
                        OneKeyPlayNewPlusFragment.this.KK();
                        if (OneKeyPlayNewPlusFragment.this.dxY != null) {
                            OneKeyPlayNewPlusFragment.this.bP(-1L);
                        }
                        if (OneKeyPlayNewPlusFragment.this.dxV != null) {
                            OneKeyPlayNewPlusFragment.this.LM().c(OneKeyPlayNewPlusFragment.this.dxV);
                            OneKeyPlayNewPlusFragment.this.dxV = null;
                        }
                    }
                }

                @Override // com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment.a
                public void k(long j, int i) {
                    if (!com.ximalaya.ting.android.opensdk.util.m.fr(OneKeyPlayNewPlusFragment.this.mContext).getBoolean("isOnForPlan", true)) {
                        OneKeyPlayNewPlusFragment.this.KK();
                        if (OneKeyPlayNewPlusFragment.this.dxV != null) {
                            OneKeyPlayNewPlusFragment.this.LM().c(OneKeyPlayNewPlusFragment.this.dxV);
                            OneKeyPlayNewPlusFragment.this.dxV = null;
                            return;
                        }
                        return;
                    }
                    if (i == 2) {
                        OneKeyPlayNewPlusFragment.this.ayJ();
                    } else if (i == 3) {
                        OneKeyPlayNewPlusFragment.this.bO(j);
                    } else if (i == 1) {
                        OneKeyPlayNewPlusFragment.this.bP(j);
                    }
                }
            });
        } catch (Throwable th) {
            PluginAgent.aspectOf().afterDFShow(aVarA);
            throw th;
        }
    }

    private void gk(boolean z) {
        OneKeyChooseTypeDialogFragment oneKeyChooseTypeDialogFragment = this.dxZ;
        if (oneKeyChooseTypeDialogFragment != null) {
            if (oneKeyChooseTypeDialogFragment.isShowing() || !z) {
                return;
            }
            OneKeyChooseTypeDialogFragment oneKeyChooseTypeDialogFragment2 = this.dxZ;
            android.support.v4.app.j jVarEZ = eZ();
            org.a.a.a aVarA = org.a.b.b.b.a(aJs, this, oneKeyChooseTypeDialogFragment2, jVarEZ, "choose xiqu");
            try {
                oneKeyChooseTypeDialogFragment2.a(jVarEZ, "choose xiqu");
                return;
            } finally {
                PluginAgent.aspectOf().afterDFShow(aVarA);
            }
        }
        if (z) {
            a(BaseFragment.a.LOADING);
        }
        HashMap map = new HashMap();
        map.put("categoryId", this.dya + "");
        com.ximalaya.ting.lite.main.d.a.j(map, new AnonymousClass6(z));
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment$6, reason: invalid class name */
    class AnonymousClass6 implements com.ximalaya.ting.android.opensdk.b.c<ArrayList<OneKeyMetadatasModel>> {
        final /* synthetic */ boolean dyj;

        AnonymousClass6(boolean z) {
            this.dyj = z;
        }

        @Override // com.ximalaya.ting.android.opensdk.b.c
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void onSuccess(final ArrayList<OneKeyMetadatasModel> arrayList) {
            if (!OneKeyPlayNewPlusFragment.this.IX() || arrayList == null || arrayList.size() == 0) {
                return;
            }
            OneKeyPlayNewPlusFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment.6.1
                private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

                static {
                    ajc$preClinit();
                }

                private static void ajc$preClinit() {
                    org.a.b.b.b bVar = new org.a.b.b.b("OneKeyPlayNewPlusFragment.java", AnonymousClass1.class);
                    ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.play.dialog.OneKeyChooseTypeDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 626);
                }

                @Override // com.ximalaya.ting.android.framework.a.a
                public void onReady() {
                    if (OneKeyPlayNewPlusFragment.this.IX()) {
                        OneKeyPlayNewPlusFragment.this.a(BaseFragment.a.OK);
                        OneKeyPlayNewPlusFragment.this.dxZ = new OneKeyChooseTypeDialogFragment();
                        Bundle bundle = new Bundle();
                        bundle.putParcelableArrayList("key_metadatas_model_list", arrayList);
                        OneKeyPlayNewPlusFragment.this.dxZ.setArguments(bundle);
                        OneKeyPlayNewPlusFragment.this.dxZ.bL(OneKeyPlayNewPlusFragment.this.dyc);
                        OneKeyPlayNewPlusFragment.this.dxZ.a(new OneKeyChooseTypeDialogFragment.a() { // from class: com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment.6.1.1
                            @Override // com.ximalaya.ting.lite.main.play.dialog.OneKeyChooseTypeDialogFragment.a
                            public void a(OneKeyMetadatasModel oneKeyMetadatasModel) {
                                if (oneKeyMetadatasModel == null) {
                                    return;
                                }
                                OneKeyPlayNewPlusFragment.this.dyc = oneKeyMetadatasModel.id;
                                OneKeyPlayNewPlusFragment.this.dxW.j("xiqu_category_has_choose_id", oneKeyMetadatasModel.id);
                                OneKeyPlayNewPlusFragment.this.dxW.av("xiqu_category_has_choose_name", oneKeyMetadatasModel.name);
                                OneKeyPlayNewPlusFragment.this.dxJ.setText(oneKeyMetadatasModel.name);
                                OneKeyPlayNewPlusFragment.this.gj(false);
                            }
                        });
                        if (AnonymousClass6.this.dyj) {
                            OneKeyChooseTypeDialogFragment oneKeyChooseTypeDialogFragment = OneKeyPlayNewPlusFragment.this.dxZ;
                            android.support.v4.app.j jVarEZ = OneKeyPlayNewPlusFragment.this.eZ();
                            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, oneKeyChooseTypeDialogFragment, jVarEZ, "choose xiqu");
                            try {
                                oneKeyChooseTypeDialogFragment.a(jVarEZ, "choose xiqu");
                            } finally {
                                PluginAgent.aspectOf().afterDFShow(aVarA);
                            }
                        }
                    }
                }
            });
        }

        @Override // com.ximalaya.ting.android.opensdk.b.c
        public void onError(int i, final String str) {
            if (OneKeyPlayNewPlusFragment.this.IX()) {
                OneKeyPlayNewPlusFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment.6.2
                    @Override // com.ximalaya.ting.android.framework.a.a
                    public void onReady() {
                        if (OneKeyPlayNewPlusFragment.this.IX()) {
                            OneKeyPlayNewPlusFragment.this.a(BaseFragment.a.OK);
                            com.ximalaya.ting.android.framework.g.g.fz(str);
                        }
                    }
                });
            }
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_one_key_play_new_plus;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_onekey_title_bar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.ximalaya.ting.android.opensdk.player.a LM() {
        return com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext);
    }

    protected void ayF() {
        if (eY() == null || !IX()) {
            return;
        }
        com.ximalaya.ting.android.host.util.d.a.dl(this.dxU);
        this.dxU.setContentDescription("播放");
        this.dxU.setBackgroundResource(com.ximalaya.ting.android.a.a.e.main_onekey_pause);
        this.dxU.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ayG() {
        if (eY() == null || !IX()) {
            return;
        }
        com.ximalaya.ting.android.host.util.d.a.dl(this.dxU);
        this.dxU.setContentDescription("暂停");
        this.dxU.setBackgroundResource(com.ximalaya.ting.android.a.a.e.main_onekey_play);
        this.dxU.setVisibility(0);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kh() {
        com.ximalaya.ting.android.xmutil.d.d("OneKeyPlayNewPlusFragment==", "一键听--onPlayStart");
        ayF();
        ayD();
        PlayableModel playableModelAlh = LM().alh();
        if (playableModelAlh instanceof Track) {
            TextView textView = this.dxN;
            StringBuilder sb = new StringBuilder();
            sb.append("正在播放：");
            Track track = (Track) playableModelAlh;
            sb.append(track.getTrackTitle());
            textView.setText(sb.toString());
            this.dxO.setVisibility(0);
            this.dxL.setText(track.getChannelName());
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Ki() {
        com.ximalaya.ting.android.xmutil.d.d("OneKeyPlayNewPlusFragment==", "一键听--onPlayPause");
        ayG();
        ayD();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kj() {
        com.ximalaya.ting.android.xmutil.d.d("OneKeyPlayNewPlusFragment==", "一键听--onPlayStop");
        ayG();
        ayD();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kk() {
        com.ximalaya.ting.android.xmutil.d.d("OneKeyPlayNewPlusFragment==", "一键听--onSoundPlayComplete");
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kl() {
        com.ximalaya.ting.android.xmutil.d.d("OneKeyPlayNewPlusFragment==", "一键听--onSoundPrepared");
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void a(PlayableModel playableModel, PlayableModel playableModel2) {
        com.ximalaya.ting.android.xmutil.d.d("OneKeyPlayNewPlusFragment==", "一键听--onSoundSwitch");
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Km() {
        com.ximalaya.ting.android.xmutil.d.d("OneKeyPlayNewPlusFragment==", "一键听--onBufferingStart");
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kn() {
        com.ximalaya.ting.android.xmutil.d.d("OneKeyPlayNewPlusFragment==", "一键听--onBufferingStop");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void KK() {
        ayI();
        if (this.dxV != null) {
            com.ximalaya.ting.android.opensdk.player.a.eS(getContext()).c(this.dxV);
            this.dxV = null;
        }
    }

    private void Ak() {
        KK();
        final int i = this.dxW.getInt("delay_minutes_index", -1);
        if (i == 1) {
            com.ximalaya.ting.android.opensdk.player.a aVarLM = LM();
            if (aVarLM != null) {
                bN((aVarLM.getDuration() - aVarLM.alj()) / 1000);
                if (this.dxV == null) {
                    this.dxV = new com.ximalaya.ting.android.host.b.f.a() { // from class: com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment.7
                        @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
                        public void bK(int i2, int i3) {
                            OneKeyPlayNewPlusFragment.this.bN((i3 - i2) / 1000);
                        }

                        @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
                        public void Kk() {
                            super.Kk();
                            OneKeyPlayNewPlusFragment.this.bN(0L);
                            if (i == 1) {
                                OneKeyPlayNewPlusFragment.this.ayH();
                            }
                        }
                    };
                }
                aVarLM.b(this.dxV);
                return;
            }
            return;
        }
        if (i == 2 || i == 3) {
            com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(getContext());
            if (aVarES != null) {
                if (this.dxV == null) {
                    this.dxV = new com.ximalaya.ting.android.host.b.f.a() { // from class: com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment.8
                        @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
                        public void bK(int i2, int i3) {
                            switch (com.ximalaya.ting.android.host.service.a.clo) {
                                case 1:
                                    OneKeyPlayNewPlusFragment.this.bN((i3 - i2) / 1000);
                                    break;
                                case 2:
                                    OneKeyPlayNewPlusFragment.this.bN(((com.ximalaya.ting.android.host.service.a.clp + i3) - i2) / 1000);
                                    break;
                                case 3:
                                    OneKeyPlayNewPlusFragment.this.bN((((com.ximalaya.ting.android.host.service.a.clq + com.ximalaya.ting.android.host.service.a.clp) + i3) - i2) / 1000);
                                    break;
                            }
                        }
                    };
                }
                aVarES.b(this.dxV);
                return;
            }
            return;
        }
        ayK();
        this.dxY.scheduleAtFixedRate(new Runnable() { // from class: com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment.9
            @Override // java.lang.Runnable
            public void run() {
                if (OneKeyPlayNewPlusFragment.this.eY() != null && OneKeyPlayNewPlusFragment.this.eY().isFinishing()) {
                    OneKeyPlayNewPlusFragment.this.KK();
                    return;
                }
                try {
                    long timeLeft = OneKeyPlayNewPlusFragment.this.getTimeLeft();
                    OneKeyPlayNewPlusFragment.this.bN(timeLeft);
                    if (timeLeft <= 0) {
                        OneKeyPlayNewPlusFragment.this.KK();
                    }
                } catch (Exception e) {
                    com.ximalaya.ting.android.xmutil.d.e(OneKeyPlayNewPlusFragment.this.TAG, e.getMessage());
                    com.ximalaya.ting.android.xmutil.d.e(e);
                }
            }
        }, 0L, 1000L, TimeUnit.MILLISECONDS);
    }

    public long getTimeLeft() {
        com.ximalaya.ting.android.opensdk.util.m mVar = this.dxW;
        long j = mVar != null ? mVar.getLong("plan_play_stop_time") : 0L;
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.ximalaya.ting.android.xmutil.d.e("dl_alarm", "getTimeLeft:" + x.ax(j) + ", now is " + x.ax(jCurrentTimeMillis));
        com.ximalaya.ting.android.opensdk.util.m mVar2 = this.dxW;
        if (mVar2 == null || !mVar2.contains("plan_play_stop_time") || j <= jCurrentTimeMillis) {
            return 0L;
        }
        return (j - jCurrentTimeMillis) / 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ayH() {
        KK();
        com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).bd(0L);
        PlanTerminateFragment.dt(BaseApplication.getMyApplicationContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bN(final long j) {
        j(new Runnable() { // from class: com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment.10
            @Override // java.lang.Runnable
            public void run() {
                if (OneKeyPlayNewPlusFragment.this.IX() && OneKeyPlayNewPlusFragment.this.dxM != null) {
                    if (j > 0) {
                        OneKeyPlayNewPlusFragment.this.dxM.setText(com.ximalaya.ting.android.host.util.a.k.n(j));
                        return;
                    }
                    OneKeyPlayNewPlusFragment.this.dxM.setText("定时关闭");
                    if (com.ximalaya.ting.android.opensdk.player.a.eS(OneKeyPlayNewPlusFragment.this.mActivity).isPlaying()) {
                        return;
                    }
                    OneKeyPlayNewPlusFragment.this.ayG();
                }
            }
        });
    }

    private void ayI() {
        ScheduledExecutorService scheduledExecutorService = this.dxY;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            return;
        }
        this.dxY.shutdown();
        try {
            this.dxY.awaitTermination(0L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            com.ximalaya.ting.android.xmutil.d.e(this.TAG, e.getMessage());
            com.ximalaya.ting.android.xmutil.d.e(e);
        }
        this.dxY.shutdownNow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ayJ() {
        KK();
        if (this.dxV == null) {
            this.dxV = new com.ximalaya.ting.android.host.b.f.a() { // from class: com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment.11
                @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
                public void Kk() {
                    OneKeyPlayNewPlusFragment.this.bN(0L);
                    if (OneKeyPlayNewPlusFragment.this.dxV != null) {
                        OneKeyPlayNewPlusFragment.this.LM().c(OneKeyPlayNewPlusFragment.this.dxV);
                    }
                }

                @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
                public void a(PlayableModel playableModel, PlayableModel playableModel2) {
                    super.a(playableModel, playableModel2);
                    if (OneKeyPlayNewPlusFragment.this.LM().ali()) {
                        com.ximalaya.ting.android.player.m.d("123456789", "isDLNAState in ");
                        boolean z = com.ximalaya.ting.android.opensdk.util.m.fr(OneKeyPlayNewPlusFragment.this.mContext).getBoolean("isOnForPlan", true);
                        com.ximalaya.ting.android.player.m.d("123456789", "isDLNAState isStopTiming 3 " + z);
                        if (!z) {
                            com.ximalaya.ting.android.player.m.d("123456789", "isDLNAState if in 3 ");
                            if (OneKeyPlayNewPlusFragment.this.dxV != null) {
                                OneKeyPlayNewPlusFragment.this.LM().c(OneKeyPlayNewPlusFragment.this.dxV);
                            }
                            OneKeyPlayNewPlusFragment.this.bN(0L);
                            com.ximalaya.ting.android.player.m.d("123456789", "isDLNAState if out 3 ");
                        }
                        com.ximalaya.ting.android.player.m.d("", "isDLNAState out ");
                    }
                }

                @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
                public void bK(int i, int i2) {
                    OneKeyPlayNewPlusFragment.this.bN((long) (((i2 * 1.0f) - i) / 1000.0f));
                }
            };
            LM().b(this.dxV);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bO(long j) {
        if (this.dxV == null) {
            this.dxV = new com.ximalaya.ting.android.host.b.f.a() { // from class: com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment.12
                @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
                public void a(PlayableModel playableModel, PlayableModel playableModel2) {
                    super.a(playableModel, playableModel2);
                    if (OneKeyPlayNewPlusFragment.this.LM().ali() && !com.ximalaya.ting.android.opensdk.util.m.fr(OneKeyPlayNewPlusFragment.this.mContext).getBoolean("isOnForPlan", true)) {
                        if (OneKeyPlayNewPlusFragment.this.dxV != null) {
                            OneKeyPlayNewPlusFragment.this.LM().c(OneKeyPlayNewPlusFragment.this.dxV);
                        }
                        OneKeyPlayNewPlusFragment.this.bN(0L);
                    }
                    if (com.ximalaya.ting.android.host.service.a.clo <= 0) {
                        OneKeyPlayNewPlusFragment.this.bN(0L);
                        if (OneKeyPlayNewPlusFragment.this.dxV != null) {
                            OneKeyPlayNewPlusFragment.this.LM().c(OneKeyPlayNewPlusFragment.this.dxV);
                        }
                    }
                }

                @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
                public void Kk() {
                    super.Kk();
                    if (com.ximalaya.ting.android.host.service.a.clo <= 0) {
                        OneKeyPlayNewPlusFragment.this.bN(0L);
                        if (OneKeyPlayNewPlusFragment.this.dxV != null) {
                            OneKeyPlayNewPlusFragment.this.LM().c(OneKeyPlayNewPlusFragment.this.dxV);
                        }
                    }
                }

                @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
                public void bK(int i, int i2) {
                    int i3;
                    switch (com.ximalaya.ting.android.host.service.a.clo) {
                        case 1:
                            i3 = i2 - i;
                            break;
                        case 2:
                            i3 = (com.ximalaya.ting.android.host.service.a.clp + i2) - i;
                            break;
                        case 3:
                            i3 = ((com.ximalaya.ting.android.host.service.a.clq + com.ximalaya.ting.android.host.service.a.clp) + i2) - i;
                            break;
                        default:
                            i3 = 0;
                            break;
                    }
                    OneKeyPlayNewPlusFragment.this.bN(i3 / 1000);
                }
            };
            LM().b(this.dxV);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bP(long j) {
        if (this.dxV != null) {
            LM().c(this.dxV);
            this.dxV = null;
        }
        this.leftTime = (j * 1000) + System.currentTimeMillis();
        KK();
        ayK();
        this.dxY.scheduleAtFixedRate(new AnonymousClass2(), 0L, 1000L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment$2, reason: invalid class name */
    class AnonymousClass2 implements Runnable {
        AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (new Object()) {
                if (OneKeyPlayNewPlusFragment.this.eY() == null) {
                    return;
                }
                if (OneKeyPlayNewPlusFragment.this.eY().isFinishing()) {
                    return;
                }
                OneKeyPlayNewPlusFragment.this.eY().runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (OneKeyPlayNewPlusFragment.this.eY() == null) {
                            return;
                        }
                        if (OneKeyPlayNewPlusFragment.this.eY().isFinishing()) {
                            OneKeyPlayNewPlusFragment.this.KK();
                        } else if (OneKeyPlayNewPlusFragment.this.leftTime - System.currentTimeMillis() <= 0) {
                            OneKeyPlayNewPlusFragment.this.bN(0L);
                            OneKeyPlayNewPlusFragment.this.KK();
                        } else {
                            OneKeyPlayNewPlusFragment.this.j(new Runnable() { // from class: com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment.2.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    OneKeyPlayNewPlusFragment.this.dxM.setText(com.ximalaya.ting.android.host.util.a.j.jw(((int) (OneKeyPlayNewPlusFragment.this.leftTime - System.currentTimeMillis())) / 1000));
                                }
                            });
                        }
                    }
                });
            }
        }
    }

    private void ayK() {
        ScheduledExecutorService scheduledExecutorService = this.dxY;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            this.dxY = new ScheduledThreadPoolExecutor(1, new ThreadFactory() { // from class: com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment.3
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    return new Thread(runnable, "PlayFragmentManageTimerThread");
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nx(String str) {
        if (this.dxT == null || !IX() || TextUtils.isEmpty(str)) {
            return;
        }
        com.ximalaya.ting.android.framework.c.h.bZ(this.mContext).a(str, new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment.4
            @Override // com.ximalaya.ting.android.framework.c.h.a
            public void e(String str2, Bitmap bitmap) {
                if (bitmap != null) {
                    OneKeyPlayNewPlusFragment.this.dxT.setImageBitmap(bitmap);
                }
            }
        });
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        com.ximalaya.ting.android.xmutil.d.d("OneKeyPlayNewPlusFragment", "onDestroyView");
        Drawable drawable = this.dxT.getDrawable();
        if (drawable != null) {
            com.ximalaya.ting.lite.main.play.manager.a.azw().a(this.dya, ayL() ? this.dyc : -1L, drawable);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.ximalaya.ting.android.xmutil.d.d("OneKeyPlayNewPlusFragment", "onDestroy");
    }

    private boolean ayL() {
        return this.dya == com.ximalaya.ting.lite.main.b.a.ayd();
    }

    class a implements SlideView.a {
        private boolean djS;

        a() {
        }

        @Override // com.ximalaya.ting.android.framework.view.SlideView.a
        public boolean IF() {
            if (!this.djS) {
                this.djS = true;
                OneKeyPlayNewPlusFragment.this.ID();
            }
            return true;
        }
    }

    class b implements SlideView.b {
        @Override // com.ximalaya.ting.android.framework.view.SlideView.b
        public void KZ() {
        }

        @Override // com.ximalaya.ting.android.framework.view.SlideView.b
        public void La() {
        }

        b() {
        }

        @Override // com.ximalaya.ting.android.framework.view.SlideView.b
        public void KY() {
            OneKeyPlayNewPlusFragment.this.j(false, true);
        }
    }
}
