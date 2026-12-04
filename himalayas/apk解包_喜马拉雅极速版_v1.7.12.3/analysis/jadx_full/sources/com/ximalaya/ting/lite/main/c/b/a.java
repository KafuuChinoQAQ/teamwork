package com.ximalaya.ting.lite.main.c.b;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.gson.Gson;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.configurecenter.d;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.g;
import com.ximalaya.ting.lite.main.model.a.c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private RelativeLayout dwA;
    private RelativeLayout dwB;
    private RelativeLayout dwC;
    private RelativeLayout dwD;
    private ImageView dwE;
    private ImageView dwF;
    private ImageView dwG;
    private ImageView dwH;
    private TextView dwI;
    private TextView dwJ;
    private TextView dwK;
    private TextView dwL;
    private TextView dwM;
    private TextView dwN;
    private TextView dwO;
    private TextView dwP;
    private List<c> dwQ = new ArrayList();
    private ViewStub dwx;
    private View dwy;
    private com.ximalaya.ting.lite.main.c.a.InterfaceC0304a dwz;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("NetEarnEntranceView.java", a.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.mine.view.NetEarnEntranceView", "android.view.View", "view", "", "void"), TbsListener.ErrorCode.INCR_UPDATE_ERROR);
    }

    public a(com.ximalaya.ting.lite.main.c.a.InterfaceC0304a interfaceC0304a) {
        this.dwz = interfaceC0304a;
    }

    public void LH() {
        com.ximalaya.ting.lite.main.c.a.InterfaceC0304a interfaceC0304a = this.dwz;
        if (interfaceC0304a == null) {
            return;
        }
        this.dwx = (ViewStub) interfaceC0304a.findViewById(com.ximalaya.ting.android.a.a.f.main_mine_net_earn_entrances_stub);
    }

    public void ayn() {
        c cVar;
        c cVar2;
        c cVar3;
        if (this.dwx == null) {
            return;
        }
        ayo();
        if (!ayp()) {
            View view = this.dwy;
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            this.dwy.setVisibility(8);
            return;
        }
        if (this.dwy == null && this.dwx.getParent() != null) {
            this.dwy = this.dwx.inflate();
            this.dwA = (RelativeLayout) this.dwy.findViewById(com.ximalaya.ting.android.a.a.f.main_rl_net_earn_entrance_item0);
            this.dwB = (RelativeLayout) this.dwy.findViewById(com.ximalaya.ting.android.a.a.f.main_rl_net_earn_entrance_item1);
            this.dwC = (RelativeLayout) this.dwy.findViewById(com.ximalaya.ting.android.a.a.f.main_rl_net_earn_entrance_item2);
            this.dwD = (RelativeLayout) this.dwy.findViewById(com.ximalaya.ting.android.a.a.f.main_rl_net_earn_entrance_item3);
            this.dwE = (ImageView) this.dwy.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_net_earn_entrance_icon0);
            this.dwF = (ImageView) this.dwy.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_net_earn_entrance_icon1);
            this.dwG = (ImageView) this.dwy.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_net_earn_entrance_icon2);
            this.dwH = (ImageView) this.dwy.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_net_earn_entrance_icon3);
            this.dwI = (TextView) this.dwy.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_net_earn_entrance_title0);
            this.dwJ = (TextView) this.dwy.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_net_earn_entrance_title1);
            this.dwK = (TextView) this.dwy.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_net_earn_entrance_title2);
            this.dwL = (TextView) this.dwy.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_net_earn_entrance_title3);
            this.dwM = (TextView) this.dwy.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_label0);
            this.dwN = (TextView) this.dwy.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_label1);
            this.dwO = (TextView) this.dwy.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_label2);
            this.dwP = (TextView) this.dwy.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_label3);
        }
        if (this.dwy == null) {
            return;
        }
        c cVar4 = null;
        if (this.dwQ.size() >= 4) {
            cVar4 = this.dwQ.get(0);
            cVar = this.dwQ.get(1);
            cVar2 = this.dwQ.get(2);
            cVar3 = this.dwQ.get(3);
        } else {
            cVar = null;
            cVar2 = null;
            cVar3 = null;
        }
        if (cVar4 == null || cVar == null || cVar2 == null || cVar3 == null) {
            return;
        }
        this.dwy.setVisibility(0);
        h.bZ(this.dwz.getContext()).a(this.dwE, cVar4.icon, -1, true);
        h.bZ(this.dwz.getContext()).a(this.dwF, cVar.icon, -1, true);
        h.bZ(this.dwz.getContext()).a(this.dwG, cVar2.icon, -1, true);
        h.bZ(this.dwz.getContext()).a(this.dwH, cVar3.icon, -1, true);
        this.dwI.setText(cVar4.title);
        this.dwJ.setText(cVar.title);
        this.dwK.setText(cVar2.title);
        this.dwL.setText(cVar3.title);
        this.dwM.setVisibility(cVar4.isShowLabel() ? 0 : 8);
        this.dwN.setVisibility(cVar.isShowLabel() ? 0 : 8);
        this.dwO.setVisibility(cVar2.isShowLabel() ? 0 : 8);
        this.dwP.setVisibility(cVar3.isShowLabel() ? 0 : 8);
        this.dwM.setText(cVar4.labelText);
        this.dwN.setText(cVar.labelText);
        this.dwO.setText(cVar2.labelText);
        this.dwP.setText(cVar3.labelText);
        this.dwA.setOnClickListener(this);
        this.dwB.setOnClickListener(this);
        this.dwC.setOnClickListener(this);
        this.dwD.setOnClickListener(this);
        AutoTraceHelper.a(this.dwA, "default", cVar4);
        AutoTraceHelper.a(this.dwB, "default", cVar);
        AutoTraceHelper.a(this.dwC, "default", cVar2);
        AutoTraceHelper.a(this.dwD, "default", cVar3);
    }

    private void ayo() {
        String string = d.Hu().getString("ximalaya_lite", "mineNetEarnEntrances", "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        List<c> list = null;
        try {
            com.ximalaya.ting.lite.main.model.a.b bVar = (com.ximalaya.ting.lite.main.model.a.b) new Gson().fromJson(string, com.ximalaya.ting.lite.main.model.a.b.class);
            if (bVar != null) {
                list = bVar.enter;
            }
        } catch (Exception unused) {
        }
        if (list == null || list.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            c cVar = list.get(i);
            if (cVar != null) {
                if (!cVar.checkParams()) {
                    return;
                } else {
                    arrayList.add(cVar);
                }
            }
        }
        if (arrayList.size() >= 4) {
            this.dwQ.clear();
            this.dwQ.addAll(arrayList);
        }
    }

    private boolean ayp() {
        return this.dwQ.size() >= 4;
    }

    static final void a(a aVar, View view, org.a.a.a aVar2) {
        if (q.KC().cV(view)) {
            int id = view.getId();
            if (id == com.ximalaya.ting.android.a.a.f.main_rl_net_earn_entrance_item0) {
                aVar.T(view, 0);
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_rl_net_earn_entrance_item1) {
                aVar.T(view, 1);
            } else if (id == com.ximalaya.ting.android.a.a.f.main_rl_net_earn_entrance_item2) {
                aVar.T(view, 2);
            } else if (id == com.ximalaya.ting.android.a.a.f.main_rl_net_earn_entrance_item3) {
                aVar.T(view, 3);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private void T(View view, int i) {
        c cVar;
        if (i >= 0 && this.dwQ.size() > i && (cVar = this.dwQ.get(i)) != null) {
            new g.j().nl(10086).mO(com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK).bj("currPage", "navMe").bj("currItem", com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).bj("currItemId", cVar.title).bj("cardUrl", cVar.getTrackUrl()).bj("currPosition", (i + 1) + "").ath();
            if (!com.ximalaya.ting.android.host.manager.a.c.SI() && cVar.isEnterNeedLogin) {
                Bundle bundle = new Bundle();
                com.ximalaya.ting.android.host.manager.login.b.f(bundle, "要想富，先登录");
                com.ximalaya.ting.android.host.manager.a.c.a(this.dwz.getContext(), 0, bundle);
                return;
            }
            l.a(this.dwz.No(), cVar.getLinkUrl(), view);
        }
    }
}
