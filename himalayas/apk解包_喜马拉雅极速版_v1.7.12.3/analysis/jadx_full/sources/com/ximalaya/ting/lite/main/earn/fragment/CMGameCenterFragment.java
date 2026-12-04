package com.ximalaya.ting.lite.main.earn.fragment;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cmcm.cmgame.GameView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.host.c.c;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.manager.l.a.g;
import com.ximalaya.ting.android.host.model.earn.e;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import org.a.b.b.b;

/* JADX INFO: loaded from: classes2.dex */
public class CMGameCenterFragment extends BaseFragment2 implements View.OnClickListener, g {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private TextView doW;
    private View doX;
    private View doY;
    private View doZ;
    private View dpa;
    private TextView dpb;
    private TextView dpc;
    private TextView dpd;
    private TextView dpe;
    private TextView dpf;
    private TextView dpg;
    private ImageView dph;
    private ImageView dpi;
    private ImageView dpj;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        b bVar = new b("CMGameCenterFragment.java", CMGameCenterFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.fragment.CMGameCenterFragment", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.STARTDOWNLOAD_9);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "CMGameCenterFragment";
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return true;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nj() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
    }

    public CMGameCenterFragment() {
        super(true, null);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    @SuppressLint({"SetTextI18n"})
    protected void B(Bundle bundle) {
        setTitle("边听边玩赚金币");
        this.doW = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_cm_game_play_time);
        this.doX = findViewById(com.ximalaya.ting.android.a.a.f.main_layout_cm_game_page_content);
        this.doY = findViewById(com.ximalaya.ting.android.a.a.f.main_cm_game_step1card);
        this.doZ = findViewById(com.ximalaya.ting.android.a.a.f.main_cm_game_step2card);
        this.dpa = findViewById(com.ximalaya.ting.android.a.a.f.main_cm_game_step3card);
        this.dpb = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_cm_game_step1reward);
        this.dpc = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_cm_game_step2reward);
        this.dpd = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_cm_game_step3reward);
        this.dpe = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_cm_game_step1time);
        this.dpf = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_cm_game_step2time);
        this.dpg = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_cm_game_step3time);
        this.dph = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_cm_game_play_has1get);
        this.dpi = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_cm_game_play_has2get);
        this.dpj = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_cm_game_play_has3get);
        a(BaseFragment.a.LOADING);
        a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.earn.fragment.CMGameCenterFragment.1
            @Override // com.ximalaya.ting.android.framework.a.a
            public void onReady() {
                if (CMGameCenterFragment.this.IX()) {
                    com.ximalaya.ting.android.host.manager.o.a.xl();
                    ((GameView) CMGameCenterFragment.this.findViewById(com.ximalaya.ting.android.a.a.f.main_cm_game_layout)).l(CMGameCenterFragment.this.mActivity);
                    CMGameCenterFragment.this.doX.setVisibility(0);
                    CMGameCenterFragment.this.a(BaseFragment.a.OK);
                }
            }
        });
        com.ximalaya.ting.android.host.manager.l.b.VT().a(this);
        this.doY.setOnClickListener(this);
        this.doZ.setOnClickListener(this);
        this.dpa.setOnClickListener(this);
        AutoTraceHelper.a(this.doY, "default", "");
        AutoTraceHelper.a(this.doZ, "default", "");
        AutoTraceHelper.a(this.dpa, "default", "");
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    @SuppressLint({"SetTextI18n"})
    public void IJ() {
        super.IJ();
        awW();
        com.ximalaya.ting.android.host.manager.l.a.a.Wx().Wy();
    }

    @SuppressLint({"SetTextI18n"})
    private void awW() {
        if (IX()) {
            String strCM = c.QT().cM(this.mContext);
            this.doW.setText("今日已玩游戏：" + strCM);
            e eVarWz = com.ximalaya.ting.android.host.manager.l.a.a.Wx().Wz();
            this.dpb.setText("+" + eVarWz.step1Reward + "金币");
            this.dpc.setText("+" + eVarWz.step2Reward + "金币");
            this.dpd.setText("+" + eVarWz.step3Reward + "金币");
            this.dpe.setText("玩" + eVarWz.step1Time + "分钟");
            this.dpf.setText("玩" + eVarWz.step2Time + "分钟");
            this.dpg.setText("玩" + eVarWz.step3Time + "分钟");
            int iDG = com.ximalaya.ting.android.host.manager.l.a.dG(this.mActivity);
            this.dph.setVisibility(iDG >= 1 ? 0 : 4);
            this.dpi.setVisibility(iDG >= 2 ? 0 : 4);
            this.dpj.setVisibility(iDG < 3 ? 4 : 0);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fre_lite_cm_game_center;
    }

    static final void a(CMGameCenterFragment cMGameCenterFragment, View view, org.a.a.a aVar) {
        if (q.KC().cV(view)) {
            int iDG = com.ximalaya.ting.android.host.manager.l.a.dG(cMGameCenterFragment.mActivity);
            int id = view.getId();
            if (id == com.ximalaya.ting.android.a.a.f.main_cm_game_step1card) {
                cMGameCenterFragment.gb(iDG >= 1);
            } else if (id == com.ximalaya.ting.android.a.a.f.main_cm_game_step2card) {
                cMGameCenterFragment.gb(iDG >= 2);
            } else if (id == com.ximalaya.ting.android.a.a.f.main_cm_game_step3card) {
                cMGameCenterFragment.gb(iDG >= 3);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        f.Hn().b(new a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private void gb(boolean z) {
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            if (com.ximalaya.ting.android.host.manager.l.a.c(eY())) {
                return;
            }
            com.ximalaya.ting.android.framework.g.g.fA("再玩一会儿即可领取金币哦");
            return;
        }
        if (z) {
            com.ximalaya.ting.android.framework.g.g.fA("本阶段金币已领取哦");
            return;
        }
        int iDG = com.ximalaya.ting.android.host.manager.l.a.dG(eY());
        int iCN = c.QT().cN(BaseApplication.getMyApplicationContext());
        e eVarWz = com.ximalaya.ting.android.host.manager.l.a.a.Wx().Wz();
        boolean z2 = false;
        if (iDG == 0 && iCN >= eVarWz.step1Time) {
            z2 = true;
        }
        if (iDG == 1 && iCN >= eVarWz.step2Time) {
            z2 = true;
        }
        if (iDG == 2 && iCN >= eVarWz.step3Time) {
            z2 = true;
        }
        if (z2) {
            com.ximalaya.ting.android.host.manager.l.a.a(eY(), null);
        } else {
            com.ximalaya.ting.android.framework.g.g.fA("再玩一会儿即可领取金币哦");
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.ximalaya.ting.android.host.manager.l.b.VT().b(this);
    }

    @Override // com.ximalaya.ting.android.host.manager.l.a.g
    public void VU() {
        if (IX()) {
            awW();
        }
    }

    @Override // com.ximalaya.ting.android.host.manager.l.a.g
    public void kt(int i) {
        if (IX() && i == 1) {
            awW();
        }
    }
}
