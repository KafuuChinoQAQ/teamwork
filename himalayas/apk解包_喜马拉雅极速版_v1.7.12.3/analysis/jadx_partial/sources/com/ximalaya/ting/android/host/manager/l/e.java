package com.ximalaya.ting.android.host.manager.l;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.framework.view.image.RoundImageView;
import com.ximalaya.ting.android.host.view.bar.RoundProgressBar;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class e implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private RoundImageView bJd;
    private RoundProgressBar bJh;
    private View cch;
    private View cci;
    private View ccj;
    private View cck;
    private View ccl;
    private ImageView ccm;
    private boolean ccg = false;
    private Context mContext = BaseApplication.getMyApplicationContext();

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("CmGameTopViewHolder.java", e.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 51);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.earn.CmGameTopViewHolder", "android.view.View", "view", "", "void"), TbsListener.ErrorCode.UNZIP_DIR_ERROR);
    }

    public e() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        int i = com.ximalaya.ting.android.host.a.f.host_cm_game_floating_play_bar;
        this.cch = (View) com.ximalaya.a.c.Hm().a(new f(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.cci = this.cch.findViewById(com.ximalaya.ting.android.host.a.e.host_cmgame_layout_play_bar_content);
        this.bJd = (RoundImageView) this.cch.findViewById(com.ximalaya.ting.android.host.a.e.host_cmgame_sound_cover_img);
        this.bJh = (RoundProgressBar) this.cch.findViewById(com.ximalaya.ting.android.host.a.e.host_cmgame_round_progressbar_play_progress);
        this.ccm = (ImageView) this.cch.findViewById(com.ximalaya.ting.android.host.a.e.host_cmgame_iv_play_or_pause);
        this.ccj = this.cch.findViewById(com.ximalaya.ting.android.host.a.e.host_cmgame_layout_play_pre);
        this.cck = this.cch.findViewById(com.ximalaya.ting.android.host.a.e.host_cmgame_layout_play_next);
        this.ccl = this.cch.findViewById(com.ximalaya.ting.android.host.a.e.host_cmgame_layout_play_pause);
        this.ccj.setOnClickListener(this);
        this.cck.setOnClickListener(this);
        this.ccl.setOnClickListener(this);
        AutoTraceHelper.a(this.ccj, "default", "");
        AutoTraceHelper.a(this.cck, "default", "");
        AutoTraceHelper.a(this.ccl, "default", "");
    }

    static final View a(e eVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    public void VX() {
        this.ccg = false;
        dw(com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).isPlaying());
        Od();
    }

    public void Od() {
        com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext);
        dw(aVarES.isPlaying());
        PlayableModel playableModelAlh = aVarES.alh();
        if (playableModelAlh == null) {
            bN(0, 100);
            return;
        }
        if ("track".equals(playableModelAlh.getKind())) {
            int iAlj = aVarES.alj();
            if (iAlj == 0) {
                iAlj = aVarES.aN(playableModelAlh.getDataId());
            }
            bN(iAlj, aVarES.getDuration());
        } else {
            bN(0, 100);
        }
        if (playableModelAlh instanceof Track) {
            Track track = (Track) playableModelAlh;
            com.ximalaya.ting.android.framework.c.h.bZ(this.mContext).a(this.bJd, com.ximalaya.ting.android.host.util.a.j.H(track.getCoverUrlSmall()) ? track.getCoverUrlMiddle() : track.getCoverUrlSmall(), com.ximalaya.ting.android.host.a.d.host_default_album_145);
        }
    }

    public void dw(boolean z) {
        Wb();
    }

    public void bN(int i, int i2) {
        if (i < 0 || i2 <= 0) {
            return;
        }
        this.bJh.setMax(i2);
        this.bJh.setProgress(i);
    }

    View VY() {
        return this.cch;
    }

    void b(com.cmcm.cmgame.view.a aVar) {
        if (aVar == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParamsYP = aVar.yP();
        if (layoutParamsYP == null) {
            layoutParamsYP = new FrameLayout.LayoutParams(-2, -2);
        }
        layoutParamsYP.gravity = 8388613;
        layoutParamsYP.rightMargin = 0;
        layoutParamsYP.topMargin = com.ximalaya.ting.android.framework.g.b.d(this.mContext, 150.0f);
        this.ccg = false;
        this.cci.setVisibility(8);
        layoutParamsYP.width = com.ximalaya.ting.android.framework.g.b.d(BaseApplication.getMyApplicationContext(), 48.0f);
        aVar.a(layoutParamsYP);
    }

    void c(com.cmcm.cmgame.view.a aVar) {
        if (aVar == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParamsYP = aVar.yP();
        if (layoutParamsYP == null) {
            layoutParamsYP = new FrameLayout.LayoutParams(-2, -2);
        }
        layoutParamsYP.gravity = 8388613;
        layoutParamsYP.rightMargin = 0;
        if (this.ccg) {
            this.ccg = false;
            this.cci.setVisibility(8);
            layoutParamsYP.width = com.ximalaya.ting.android.framework.g.b.d(BaseApplication.getMyApplicationContext(), 48.0f);
        } else {
            this.ccg = true;
            this.cci.setVisibility(0);
            layoutParamsYP.width = com.ximalaya.ting.android.framework.g.b.d(BaseApplication.getMyApplicationContext(), 183.0f);
        }
        aVar.a(layoutParamsYP);
    }

    void a(com.cmcm.cmgame.view.a aVar, boolean z) {
        if (z) {
            if (this.ccg) {
                return;
            }
            c(aVar);
        } else if (this.ccg) {
            c(aVar);
        }
    }

    static final void a(e eVar, View view, org.a.a.a aVar) {
        if (q.KC().cV(view)) {
            int id = view.getId();
            if (id == com.ximalaya.ting.android.host.a.e.host_cmgame_layout_play_pre) {
                com.ximalaya.ting.android.opensdk.player.a.eS(eVar.mContext).alk();
                eVar.VZ();
                return;
            }
            if (id == com.ximalaya.ting.android.host.a.e.host_cmgame_layout_play_next) {
                com.ximalaya.ting.android.opensdk.player.a.eS(eVar.mContext).all();
                eVar.VZ();
            } else if (id == com.ximalaya.ting.android.host.a.e.host_cmgame_layout_play_pause) {
                com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(eVar.mContext);
                if (aVarES.isPlaying()) {
                    aVarES.pause();
                } else {
                    aVarES.play();
                }
                eVar.Wa();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new g(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private void VZ() {
        List<Track> listAlo = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).alo();
        if (listAlo == null || listAlo.isEmpty()) {
            com.ximalaya.ting.android.framework.g.g.fz("未选择要播放的节目");
            return;
        }
        Track trackEI = com.ximalaya.ting.android.host.util.c.d.eI(this.mContext);
        if (trackEI == null) {
            return;
        }
        int iIndexOf = listAlo.indexOf(trackEI);
        if (iIndexOf == 0 || iIndexOf == listAlo.size() - 1) {
            com.ximalaya.ting.android.framework.g.g.fz("当前节目已播完");
        }
    }

    private void Wa() {
        List<Track> listAlo = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).alo();
        if (listAlo == null || listAlo.isEmpty()) {
            com.ximalaya.ting.android.framework.g.g.fz("未选择要播放的节目");
        }
    }

    private void Wb() {
        com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext);
        if (aVarES.isPlaying()) {
            this.ccm.setImageResource(com.ximalaya.ting.android.host.a.d.host_cmgame_play_bar_pause);
        } else {
            this.ccm.setImageResource(com.ximalaya.ting.android.host.a.d.host_cmgame_play_bar_play);
        }
        List<Track> listAlo = aVarES.alo();
        if (listAlo == null || listAlo.isEmpty()) {
            this.ccj.setAlpha(0.5f);
            this.cck.setAlpha(0.5f);
            this.ccm.setAlpha(0.5f);
            return;
        }
        Track trackEI = com.ximalaya.ting.android.host.util.c.d.eI(this.mContext);
        if (trackEI == null) {
            return;
        }
        this.ccm.setAlpha(1.0f);
        int iIndexOf = listAlo.indexOf(trackEI);
        if (iIndexOf < 0) {
            this.ccj.setAlpha(0.5f);
            this.cck.setAlpha(0.5f);
        } else if (iIndexOf == 0) {
            this.ccj.setAlpha(0.5f);
            this.cck.setAlpha(1.0f);
        } else if (iIndexOf == listAlo.size() - 1) {
            this.ccj.setAlpha(1.0f);
            this.cck.setAlpha(0.5f);
        } else {
            this.ccj.setAlpha(1.0f);
            this.cck.setAlpha(1.0f);
        }
    }
}
