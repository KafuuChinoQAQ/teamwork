package com.ximalaya.ting.lite.main.play.view;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.play.fragment.PlayFragment;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class f implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private ViewGroup dAJ;
    private TextView dAK;
    private TextView dAL;
    private com.ximalaya.ting.android.host.model.play.e dAM;
    private boolean dAf = true;
    private boolean dAg = true;
    private final PlayFragment dzZ;
    private boolean hasInit;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("VipTipsView.java", f.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.view.VipTipsView", "android.view.View", "v", "", "void"), 159);
    }

    public f(PlayFragment playFragment) {
        this.dzZ = playFragment;
    }

    public void a(com.ximalaya.ting.lite.main.play.a.a aVar) {
        if (this.hasInit) {
            return;
        }
        ((ViewStub) aVar.findViewById(com.ximalaya.ting.android.a.a.f.main_view_stub_vip_tips)).inflate();
        this.hasInit = true;
        this.dAJ = (ViewGroup) aVar.findViewById(com.ximalaya.ting.android.a.a.f.main_layout_vip_tips_all);
        this.dAK = (TextView) aVar.findViewById(com.ximalaya.ting.android.a.a.f.main_play_vip_tips_title);
        this.dAL = (TextView) aVar.findViewById(com.ximalaya.ting.android.a.a.f.main_play_vip_tips_intro);
        this.dAJ.setOnClickListener(this);
    }

    public void azH() {
        if (this.dzZ.IX() && this.hasInit) {
            this.dAJ.setVisibility(8);
        }
    }

    public void azI() {
        if (azJ()) {
            this.dAJ.setVisibility(0);
        }
    }

    public boolean azJ() {
        return this.dzZ.IX() && this.dAg && this.hasInit;
    }

    public void aze() {
        if (this.dAf) {
            com.ximalaya.ting.android.xmutil.d.log("PlayFragment渲染框架测试通知渲染专辑模块");
        }
    }

    public void IJ() {
        if (this.dzZ != null && azJ()) {
            this.dzZ.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.play.view.f.1
                @Override // com.ximalaya.ting.android.framework.a.a
                public void onReady() {
                    if (f.this.azJ() && f.this.dAJ.getVisibility() == 0) {
                        f.this.azT();
                    }
                }
            });
        }
    }

    static final void a(f fVar, View view, org.a.a.a aVar) {
        if (q.KC().cV(view) && view.getId() == com.ximalaya.ting.android.a.a.f.main_layout_vip_tips_all) {
            fVar.ew(view);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new g(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private void ew(View view) {
        azS();
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            com.ximalaya.ting.android.host.manager.a.c.dd(this.dzZ.getContext());
            return;
        }
        com.ximalaya.ting.android.host.model.play.e eVar = this.dAM;
        if (eVar != null) {
            l.a(this.dzZ, eVar.url, view);
        }
    }

    public void h(com.ximalaya.ting.android.host.model.play.c cVar) {
        if (!azJ()) {
            this.dAf = true;
            com.ximalaya.ting.android.xmutil.d.log("PlayFragment渲染框架测试——推荐专辑模块等待通知渲染");
            return;
        }
        this.dAf = false;
        com.ximalaya.ting.android.xmutil.d.log("PlayFragment渲染框架测试——推荐专辑模块执行渲染");
        if (cVar == null || cVar.albumInfo == null) {
            this.dAM = null;
            azH();
            return;
        }
        if (!cVar.albumInfo.isVipTrack()) {
            this.dAM = null;
            azH();
            return;
        }
        if (com.ximalaya.ting.android.host.manager.a.c.SO()) {
            this.dAM = null;
            azH();
            return;
        }
        List<com.ximalaya.ting.android.host.model.play.e> list = cVar.vipResourceTrackBtns;
        if (list == null || list.size() == 0) {
            this.dAM = null;
            azH();
            return;
        }
        this.dAM = list.get(0);
        com.ximalaya.ting.android.host.model.play.e eVar = this.dAM;
        if (eVar == null) {
            azH();
            return;
        }
        if (TextUtils.isEmpty(eVar.buttonContent) || TextUtils.isEmpty(this.dAM.url)) {
            azH();
            return;
        }
        azT();
        azI();
        this.dAK.setText(this.dAM.buttonContent);
        if (!TextUtils.isEmpty(this.dAM.intro)) {
            this.dAL.setVisibility(0);
            this.dAL.setText(this.dAM.intro);
        } else {
            this.dAL.setVisibility(8);
            this.dAL.setText("");
        }
    }

    private void azS() {
        long dataId;
        Track trackAza = this.dzZ.aza();
        long albumId = 0;
        if (trackAza != null) {
            dataId = trackAza.getDataId();
            if (trackAza.getAlbum() != null) {
                albumId = trackAza.getAlbum().getAlbumId();
            }
        } else {
            dataId = 0;
        }
        new com.ximalaya.ting.android.xmtrace.g.j().K(12846, "vipTips").bj("currPage", "playPage").bj(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, dataId + "").bj(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, albumId + "").ath();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void azT() {
        long dataId;
        Track trackAza = this.dzZ.aza();
        long albumId = 0;
        if (trackAza != null) {
            dataId = trackAza.getDataId();
            if (trackAza.getAlbum() != null) {
                albumId = trackAza.getAlbum().getAlbumId();
            }
        } else {
            dataId = 0;
        }
        new com.ximalaya.ting.android.xmtrace.g.j().nl(12847).mO("exposure").bj(com.ximalaya.ting.android.host.xdcs.a.b.MODULE_TYPE, "vipTips").bj(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, dataId + "").bj(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, albumId + "").ath();
    }
}
