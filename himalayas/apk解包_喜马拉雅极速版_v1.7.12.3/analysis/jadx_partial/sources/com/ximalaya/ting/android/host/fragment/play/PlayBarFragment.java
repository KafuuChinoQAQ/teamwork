package com.ximalaya.ting.android.host.fragment.play;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.framework.view.image.RoundImageView;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.c.e;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.util.a.j;
import com.ximalaya.ting.android.host.view.bar.RoundProgressBar;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.live.radio.Radio;
import com.ximalaya.ting.android.opensdk.model.live.schedule.Schedule;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.e.d;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import com.ximalaya.ting.android.opensdk.player.service.c;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.HashMap;
import java.util.Map;
import org.a.b.b.b;

/* JADX INFO: loaded from: classes2.dex */
public class PlayBarFragment extends BaseFragment2 implements View.OnClickListener, com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a, com.ximalaya.ting.android.opensdk.player.service.a, c {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private RoundImageView bJd;
    private ImageView bJe;
    private RoundProgressBar bJf;
    private TextView bJg;
    private RoundProgressBar bJh;
    private Animation bJi;
    private Runnable bJl;
    private Handler bJm;
    private long bJn;
    private FrameLayout bJo;
    private boolean bJp;
    private boolean bJj = false;
    private int bJk = Integer.MAX_VALUE;
    private Map<Double, d> bJq = new HashMap();
    private Map<Double, d> bJr = new HashMap();

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        b bVar = new b("PlayBarFragment.java", PlayBarFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.play.PlayBarFragment", "android.view.View", "v", "", "void"), 285);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "播放条";
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected View IR() {
        return null;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected View IS() {
        return null;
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

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nm() {
        return true;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nq() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void dc(View view) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void f(String str, int i, String str2) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void jp(int i) {
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected View wI() {
        return null;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.bJo = (FrameLayout) findViewById(com.ximalaya.ting.android.host.a.e.main_fragment_playbar);
        this.bJd = (RoundImageView) this.bJo.findViewById(com.ximalaya.ting.android.host.a.e.main_sound_cover_img);
        this.bJe = (ImageView) this.bJo.findViewById(com.ximalaya.ting.android.host.a.e.main_play_icon_img);
        jU(0);
        this.bJd.setOnClickListener(this);
        AutoTraceHelper.d(this.bJd, com.ximalaya.ting.android.host.util.c.d.eI(this.mContext));
        this.bJi = AnimationUtils.loadAnimation(this.mContext, com.ximalaya.ting.android.host.a.C0195a.host_play_rotate);
        this.bJf = (RoundProgressBar) findViewById(com.ximalaya.ting.android.host.a.e.main_round_progressbar);
        this.bJh = (RoundProgressBar) findViewById(com.ximalaya.ting.android.host.a.e.host_round_progressbar_play_progress);
        this.bJg = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.tips);
        this.bJg.setMaxWidth((com.ximalaya.ting.android.framework.g.b.cm(this.mContext) * 3) / 4);
        this.bJg.setOnClickListener(this);
        AutoTraceHelper.d(this.bJg, com.ximalaya.ting.android.host.util.c.d.eI(this.mContext));
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        this.bGy = 38542;
        this.bGv = false;
        super.IJ();
    }

    public void dw(boolean z) {
        boolean zMp;
        boolean zMx;
        if (IX()) {
            if (eY() instanceof MainActivity) {
                zMp = ((MainActivity) eY()).Mp();
                zMx = ((MainActivity) eY()).Mx();
            } else {
                zMp = false;
                zMx = false;
            }
            RoundImageView roundImageView = this.bJd;
            if (roundImageView != null) {
                if (z && zMp && !zMx) {
                    roundImageView.clearAnimation();
                    this.bJd.startAnimation(this.bJi);
                } else {
                    this.bJd.clearAnimation();
                }
            }
            if (eY() != null && com.ximalaya.ting.android.opensdk.player.a.eS(eY().getApplicationContext()).alh() == null && com.ximalaya.ting.android.opensdk.player.a.eS(eY().getApplicationContext()).alK() == null) {
                jU(0);
            } else {
                jU(1);
            }
            ImageView imageView = this.bJe;
            if (imageView != null) {
                imageView.setVisibility(z ? 8 : 0);
            }
        }
    }

    public void Od() {
        if (IX()) {
            com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(eY().getApplicationContext());
            dw(aVarES.isPlaying());
            PlayableModel playableModelAlh = aVarES.alh();
            if (playableModelAlh == null) {
                this.bJp = false;
                bN(0, 100);
                return;
            }
            if ("track".equals(playableModelAlh.getKind())) {
                this.bJp = true;
                int iAlj = aVarES.alj();
                if (iAlj == 0) {
                    iAlj = aVarES.aN(playableModelAlh.getDataId());
                }
                bN(iAlj, aVarES.getDuration());
            } else {
                this.bJp = false;
                bN(0, 100);
            }
            if (playableModelAlh instanceof Track) {
                q((Track) playableModelAlh);
                return;
            }
            if (playableModelAlh instanceof Radio) {
                c((Radio) playableModelAlh);
            } else if (playableModelAlh instanceof Schedule) {
                a((Schedule) playableModelAlh);
            } else {
                g.fz("还未处理的歌曲类型");
            }
        }
    }

    private void a(Schedule schedule) {
        h.bZ(eY().getApplicationContext()).a(this.bJd, schedule.getRelatedProgram().getBackPicUrl(), com.ximalaya.ting.android.host.a.d.host_default_album_145);
    }

    private void q(Track track) {
        if (track == null) {
            return;
        }
        h.bZ(eY().getApplicationContext()).a(this.bJd, j.H(track.getCoverUrlSmall()) ? track.getCoverUrlMiddle() : track.getCoverUrlSmall(), com.ximalaya.ting.android.host.a.d.host_default_album_145);
    }

    private void c(Radio radio) {
        if (radio == null) {
            return;
        }
        h.bZ(eY().getApplicationContext()).a(this.bJd, j.H(radio.getCoverUrlSmall()) ? radio.getCoverUrlSmall() : radio.getCoverUrlLarge(), com.ximalaya.ting.android.host.a.d.host_default_album_145);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext);
        aVarES.a((com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a) this);
        if (aVarES.isConnected()) {
            Od();
        } else {
            aVarES.eS(false);
            aVarES.init(true);
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        com.ximalaya.ting.android.opensdk.player.a.eS(eY()).b((c) this);
        com.ximalaya.ting.android.opensdk.player.a.eS(eY()).a((com.ximalaya.ting.android.opensdk.player.service.a) this);
        dw(com.ximalaya.ting.android.opensdk.player.a.eS(eY()).isPlaying());
        loadData();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        com.ximalaya.ting.android.opensdk.player.a.eS(eY()).c(this);
        com.ximalaya.ting.android.opensdk.player.a.eS(eY()).b((com.ximalaya.ting.android.opensdk.player.service.a) this);
        RoundImageView roundImageView = this.bJd;
        if (roundImageView != null) {
            roundImageView.clearAnimation();
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        RoundImageView roundImageView = this.bJd;
        if (roundImageView != null) {
            roundImageView.clearAnimation();
        }
        com.ximalaya.ting.android.opensdk.player.a.eS(eY()).b((com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a) this);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.host.a.f.host_fra_play_bar;
    }

    static final void a(PlayBarFragment playBarFragment, View view, org.a.a.a aVar) {
        if (q.KC().cV(view)) {
            if (view.getId() == com.ximalaya.ting.android.host.a.e.main_sound_cover_img || view.getId() == com.ximalaya.ting.android.host.a.e.tips) {
                playBarFragment.Oe();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        f.Hn().b(new a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    protected void Oe() {
        com.ximalaya.ting.android.xmutil.d.d("PlayBarFragment==", "handlePlayButtonClick");
        if (LQ()) {
            try {
                com.ximalaya.ting.android.xmutil.d.d("PlayBarFragment==", "跳转一键听");
                PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(eY()).alh();
                if (playableModelAlh instanceof Track) {
                    i.UU().UF().b(eY(), Uri.parse("iting://open?msg_type=74&listen_channel_id=" + ((Track) playableModelAlh).getChannelId()));
                    return;
                }
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        Of();
    }

    private void Of() {
        Og();
    }

    private boolean LQ() {
        PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(eY()).alh();
        return playableModelAlh != null && "track".equals(playableModelAlh.getKind()) && ((Track) playableModelAlh).getPlaySource() == 31;
    }

    @Override // android.support.v4.app.Fragment
    public LayoutInflater g(Bundle bundle) {
        return eY().getLayoutInflater();
    }

    private void Og() {
        this.bJj = false;
        final com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(eY());
        if (aVarES.isConnected()) {
            if (aVarES.alp() == 0) {
                String string = com.ximalaya.ting.android.configurecenter.d.Hu().getString("ximalaya_lite", "emptyPlayerV2", "uting://open?msg_type=38&type=cluster&clusterId=278");
                e.log("肚脐眼点击==" + string);
                try {
                    i.UU().UF().b(this.mActivity, Uri.parse(string));
                    return;
                } catch (Exception e) {
                    g.eQ("暂无播放内容");
                    e.printStackTrace();
                    return;
                }
            }
            a(aVarES);
            p(IU(), 1, 4);
            return;
        }
        aVarES.a(new com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a() { // from class: com.ximalaya.ting.android.host.fragment.play.PlayBarFragment.1
            @Override // com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a
            public void onConnected() {
                aVarES.b(this);
                com.ximalaya.ting.android.opensdk.util.f.b(PlayBarFragment.this.mContext, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.opensdk.model.track.a<Track>>() { // from class: com.ximalaya.ting.android.host.fragment.play.PlayBarFragment.1.1
                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onError(int i, String str) {
                    }

                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(com.ximalaya.ting.android.opensdk.model.track.a<Track> aVar) {
                        if (aVar != null) {
                            com.ximalaya.ting.android.opensdk.player.a.eS(PlayBarFragment.this.mContext).b(aVar, aVar.getPlayIndex());
                            if (aVarES.alp() != 0) {
                                PlayBarFragment.this.a(aVarES);
                                PlayBarFragment.this.p(PlayBarFragment.this.IU(), 1, 4);
                            } else {
                                com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmContent("playShortcut", "", "");
                                PlayBarFragment.this.Ms();
                            }
                        }
                    }
                });
            }
        });
        aVarES.init(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ximalaya.ting.android.opensdk.player.a aVar) {
        com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmPlayResourceForPlayBar();
        if (aVar.isPlaying()) {
            return;
        }
        PlayableModel playableModelAlh = aVar.alh();
        if (playableModelAlh instanceof Track) {
            Track track = (Track) playableModelAlh;
            if ((track.isAudition() && aVar.alg() == 0) || TextUtils.equals(track.getKind(), PlayableModel.KIND_KSONG_FLV)) {
                return;
            }
            if (track.getType() == 4 && track.isVideo()) {
                return;
            }
            com.ximalaya.ting.android.host.util.c.d.dD(this.mContext);
            return;
        }
        com.ximalaya.ting.android.host.util.c.d.dD(this.mContext);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kh() {
        Od();
        dw(true);
        com.ximalaya.ting.android.host.util.a.i.er(this.mContext);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Ki() {
        dw(false);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kj() {
        dw(false);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kk() {
        dw(false);
        if (com.ximalaya.ting.android.host.util.c.d.eN(this.mContext)) {
            G("当前播放列表已播完");
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void a(PlayableModel playableModel, PlayableModel playableModel2) {
        Od();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void bK(int i, int i2) {
        if (this.bJh == null || !this.bJp) {
            return;
        }
        if (this.mContext == null || com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).alK() == null) {
            bN(i, i2);
        }
    }

    private void bN(int i, int i2) {
        RoundProgressBar roundProgressBar = this.bJh;
        if (roundProgressBar == null || i < 0 || i2 <= 0) {
            return;
        }
        roundProgressBar.setMax(i2);
        this.bJh.setProgress(i);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public boolean a(XmPlayerException xmPlayerException) {
        Od();
        if (eY() != null) {
            Track trackEI = com.ximalaya.ting.android.host.util.c.d.eI(eY());
            if (com.ximalaya.ting.android.host.util.c.d.i(trackEI) || com.ximalaya.ting.android.host.util.c.d.h(trackEI)) {
                return false;
            }
            if (xmPlayerException != null && ((xmPlayerException.anV() == 2010 || xmPlayerException.anV() == 2011) && com.ximalaya.ting.android.host.util.c.d.k(trackEI))) {
                if (TextUtils.isEmpty(xmPlayerException.getMessage())) {
                    g.jr(com.ximalaya.ting.android.host.a.h.host_broadcast_play_fail);
                } else {
                    g.eQ(xmPlayerException.getMessage());
                }
            } else if (trackEI == null || !trackEI.isPaid()) {
                if (com.ximalaya.ting.android.host.util.c.c.eB(eY())) {
                    if (xmPlayerException != null && xmPlayerException.anV() == 726 && !TextUtils.isEmpty(xmPlayerException.getMessage())) {
                        g.fz(xmPlayerException.getMessage());
                    } else {
                        g.jt(com.ximalaya.ting.android.host.a.h.host_play_fail);
                    }
                } else {
                    g.jt(com.ximalaya.ting.android.host.a.h.host_net_error);
                }
            }
        }
        return false;
    }

    public void Oh() {
        if (com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).isConnected()) {
            Og();
        } else {
            this.bJj = true;
        }
    }

    public void F(CharSequence charSequence) {
        e(charSequence, 5000);
    }

    public void e(CharSequence charSequence, int i) {
        if (i <= 0) {
            i = 5000;
        }
        Oi();
        if (charSequence != null) {
            G(charSequence);
        }
        if (this.bJm == null) {
            this.bJm = new Handler(Looper.getMainLooper());
        }
        if (i != Integer.MAX_VALUE) {
            if (this.bJl == null) {
                this.bJl = new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.play.PlayBarFragment.2
                    @Override // java.lang.Runnable
                    public void run() {
                        PlayBarFragment.this.G(null);
                    }
                };
            }
            this.bJm.postDelayed(this.bJl, i);
        }
    }

    public void dx(boolean z) {
        FrameLayout frameLayout = this.bJo;
        if (frameLayout == null) {
            return;
        }
        if (z) {
            if (frameLayout.getBackground() == null) {
                this.bJo.setBackgroundResource(com.ximalaya.ting.android.host.a.d.host_theme_global_play_bg);
            }
        } else if (frameLayout.getBackground() != null) {
            this.bJo.setBackground(null);
        }
    }

    private void Oi() {
        Runnable runnable;
        Handler handler = this.bJm;
        if (handler == null || (runnable = this.bJl) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(CharSequence charSequence) {
        if (!IX() || this.bJg == null) {
            return;
        }
        final boolean zH = j.H(charSequence);
        if (!zH && System.currentTimeMillis() - this.bJn < 1500) {
            this.bJg.setText(charSequence);
            this.bJg.setAlpha(1.0f);
            this.bJg.setVisibility(0);
        } else {
            if (!zH) {
                this.bJg.setText(charSequence);
                this.bJg.setVisibility(0);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(zH ? new float[]{1.0f, 0.0f} : new float[]{0.0f, 1.0f});
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ximalaya.ting.android.host.fragment.play.PlayBarFragment.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (PlayBarFragment.this.bJg == null || j.H(PlayBarFragment.this.bJg.getText())) {
                        return;
                    }
                    PlayBarFragment.this.bJg.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            valueAnimatorOfFloat.setDuration(500L);
            animatorSet.play(valueAnimatorOfFloat);
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.ximalaya.ting.android.host.fragment.play.PlayBarFragment.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    PlayBarFragment.this.bJg.setVisibility(zH ? 8 : 0);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    if (zH) {
                        return;
                    }
                    PlayBarFragment.this.bJg.setVisibility(0);
                }
            });
            animatorSet.start();
        }
        if (zH) {
            return;
        }
        this.bJn = System.currentTimeMillis();
    }

    public void jU(int i) {
        ImageView imageView = this.bJe;
        if (imageView != null) {
            if (imageView.getDrawable() == null) {
                this.bJe.setImageResource(com.ximalaya.ting.android.host.a.d.host_theme_global_play_level_list);
            }
            if (this.bJe.getDrawable() != null) {
                this.bJe.getDrawable().setLevel(i);
            }
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a
    public void onConnected() {
        if (IX()) {
            if (this.bJj) {
                Og();
            }
            Od();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void LT() {
        Od();
        dw(true);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void LU() {
        dw(false);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void LV() {
        dw(false);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void LW() {
        dw(false);
        bN(0, 100);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void jM(int i) {
        if (this.bJh == null || !this.bJp) {
            return;
        }
        com.ximalaya.ting.android.xmutil.d.i("PlayBarFragment", "onMixProgressUpdate -> current mix track play percent is " + i);
        if (i == -1 || i == -2) {
            bN(0, 100);
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i > 100) {
            i = 100;
        }
        bN(100 - i, 100);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void a(double d, boolean z) {
        d dVarG;
        Map<String, Long> mapL = l(d);
        if (mapL == null || mapL.size() <= 1) {
            Log.w("PlayBarFragment", "onMixStatusChanged: getMixRecordParams trackId albumId is empty ");
            return;
        }
        if (!this.bJq.containsKey(Double.valueOf(d))) {
            dVarG = com.ximalaya.ting.android.opensdk.player.e.f.apk().g(15, mapL);
            this.bJq.put(Double.valueOf(d), dVarG);
        } else {
            dVarG = this.bJq.get(Double.valueOf(d));
        }
        if (dVarG != null) {
            if (z) {
                dVarG.j(4, null);
                return;
            }
            long jR = com.ximalaya.ting.android.opensdk.player.a.eS(getContext()).r(d) / 1000;
            dVarG.j(5, Long.valueOf(jR));
            dVarG.j(7, Integer.valueOf((int) jR));
            dVarG.apg();
            this.bJq.remove(Double.valueOf(d));
            d dVarG2 = com.ximalaya.ting.android.opensdk.player.e.f.apk().g(16, mapL);
            if (dVarG2 != null) {
                dVarG2.apg();
            }
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void k(double d) {
        Log.i("PlayBarFragment", "onMixSoundComplete: ---  key " + d);
        Map<String, Long> mapL = l(d);
        if (mapL == null || mapL.size() <= 1) {
            Log.w("PlayBarFragment", "onMixStatusChanged: getMixRecordParams trackId albumId is empty ");
            return;
        }
        d dVarG = com.ximalaya.ting.android.opensdk.player.e.f.apk().g(16, mapL);
        if (dVarG != null) {
            dVarG.apg();
        }
    }

    private Map<String, Long> l(double d) {
        Map<String, Object> mapQ = com.ximalaya.ting.android.opensdk.player.a.eS(getContext()).q(d);
        HashMap map = new HashMap();
        if (mapQ == null) {
            Log.e("PlayBarFragment", "onMixStatusChanged: map == null ");
            return null;
        }
        if (mapQ.containsKey(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID)) {
            Object obj = mapQ.get(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID);
            if (obj instanceof Long) {
                map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, (Long) obj);
            }
        }
        if (mapQ.containsKey(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID)) {
            Object obj2 = mapQ.get(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID);
            if (obj2 instanceof Long) {
                map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, (Long) obj2);
            }
        }
        map.put("playSource", 3002L);
        return map;
    }
}
