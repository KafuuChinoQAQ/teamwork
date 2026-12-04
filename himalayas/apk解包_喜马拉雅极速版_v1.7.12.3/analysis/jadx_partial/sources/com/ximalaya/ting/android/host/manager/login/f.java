package com.ximalaya.ting.android.host.manager.login;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private static final org.a.a.a.InterfaceC0333a bsq = null;
    private static boolean ceX;
    private static boolean ceY;
    public static boolean ceZ;

    public interface a {
        void SQ();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("QuickLoginManager.java", f.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), TbsListener.ErrorCode.STARTDOWNLOAD_3);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 181);
        aJs = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 248);
        bsq = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 268);
    }

    static {
        ajc$preClinit();
        ceX = false;
        ceY = false;
        ceZ = false;
    }

    public static boolean XB() {
        return ceY && com.ximalaya.ting.android.configurecenter.d.Hu().getBool("ximalaya_lite", "oneKeyLogin", false);
    }

    public static void dK(Context context) {
        e.log("initOneKeyLoginSDK");
        if (context == null) {
            return;
        }
        if (ceY) {
            ceZ = false;
            e.log("已经初始化过了");
            return;
        }
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            ceZ = false;
            e.log("已经登录，不发起初始化");
            return;
        }
        if (!com.ximalaya.ting.android.host.util.a.l.eu(context)) {
            ceZ = false;
            e.log("没有sim卡");
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        if (!com.ximalaya.ting.android.configurecenter.d.Hu().getBool("ximalaya_lite", "oneKeyLogin", false)) {
            e.log("配置中心false");
            ceZ = false;
        } else {
            if (ceX) {
                e.log("禁止发起多次请求");
                return;
            }
            e.log("开始初始化");
            ceX = true;
            com.ximalaya.ting.android.host.manager.p.a.l(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.login.f.1
                @Override // java.lang.Runnable
                public void run() {
                    HashMap map = new HashMap();
                    map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIc, "Gmvy6w03");
                    com.ximalaya.ting.android.quicklogin.c cVar = new com.ximalaya.ting.android.quicklogin.c() { // from class: com.ximalaya.ting.android.host.manager.login.f.1.1
                        @Override // com.ximalaya.ting.android.quicklogin.c
                        public void XC() {
                            boolean unused = f.ceX = false;
                            boolean unused2 = f.ceY = true;
                            f.ceZ = false;
                            e.log("initOneKeyLoginSDK===初始化成功==");
                        }

                        @Override // com.ximalaya.ting.android.quicklogin.c
                        public void B(int i, String str) {
                            boolean unused = f.ceX = false;
                            f.ceZ = true;
                            e.log("initOneKeyLoginSDK===初始化失败==code=" + i + "  message=" + str);
                        }
                    };
                    com.chuanglan.shanyan_sdk.a.vB().setDebug(com.ximalaya.ting.android.opensdk.a.b.isDebug);
                    com.ximalaya.ting.android.quicklogin.e.a(applicationContext, map, cVar);
                }
            });
        }
    }

    public static void a(Context context, LoginInfoModelNew loginInfoModelNew, int i, String str, boolean z) {
        com.ximalaya.ting.android.host.util.a.l.aab();
        com.ximalaya.ting.android.host.manager.a.c.SH().d(loginInfoModelNew);
        if (loginInfoModelNew.isFirst()) {
            new com.ximalaya.ting.android.host.util.database.a(context).o(new Void[0]);
        }
        com.ximalaya.ting.android.host.manager.a.b bVarDc = com.ximalaya.ting.android.host.manager.a.b.dc(context);
        if (bVarDc != null) {
            bVarDc.SD();
            bVarDc.SE();
        }
        com.ximalaya.ting.android.opensdk.util.m.fr(context).m("preloginway", i);
        com.ximalaya.ting.android.framework.g.g.fA("登录成功");
    }

    public static com.chuanglan.shanyan_sdk.e.a a(Context context, a aVar, Bundle bundle) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i = com.ximalaya.ting.android.host.a.f.host_quick_other_login;
        View view = (View) com.ximalaya.a.c.Hm().a(new i(new Object[]{layoutInflaterFrom, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(ajc$tjp_0, null, layoutInflaterFrom, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(16));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.topMargin = com.ximalaya.ting.android.framework.g.b.d(context, 233.0f);
        view.setLayoutParams(layoutParams);
        view.findViewById(com.ximalaya.ting.android.host.a.e.host_quick_other_login).setOnClickListener(new AnonymousClass2(aVar));
        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(context);
        int i2 = com.ximalaya.ting.android.host.a.f.host_view_progress;
        View view2 = (View) com.ximalaya.a.c.Hm().a(new j(new Object[]{layoutInflaterFrom2, org.a.b.a.b.pc(i2), null, org.a.b.b.b.a(ajc$tjp_1, null, layoutInflaterFrom2, org.a.b.a.b.pc(i2), null)}).linkClosureAndJoinPoint(16));
        view2.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        view2.setVisibility(8);
        return new com.chuanglan.shanyan_sdk.e.a.C0082a().fj(Color.parseColor("#ffffff")).fk(-16250872).bc(b.J(bundle)).A(android.support.v4.content.a.k(context, com.ximalaya.ting.android.host.a.d.host_arrow_orange_normal_left)).B(android.support.v4.content.a.k(context, com.ximalaya.ting.android.host.a.d.host_quick_login_bg)).fm(0).fq(0).fr(0).aV(false).fs(-13421773).ft(61).fu(30).bd("本机号码一键登录").fx(-1).C(android.support.v4.content.a.k(context, com.ximalaya.ting.android.host.a.d.host_quick_login_highlight_btn_bg)).fw(TbsListener.ErrorCode.STARTDOWNLOAD_3).fv(16).fy(275).fz(46).n("用户协议", m.XD()).o("隐私协议", m.XE()).bb(-6710887, -1711774654).fA(30).aW(true).fD(-6710887).fC(14).fB(108).aX(false).cP(view2).a(view, false, false, null).wJ();
    }

    static final View inflate_aroundBody0(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.login.f$2, reason: invalid class name */
    static class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ a cfc;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("QuickLoginManager.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.login.QuickLoginManager$2", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1);
        }

        AnonymousClass2(a aVar) {
            this.cfc = aVar;
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            a aVar2;
            if (q.KC().cV(view) && (aVar2 = anonymousClass2.cfc) != null) {
                aVar2.SQ();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new g(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    static final View a(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    static final View b(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    public static com.chuanglan.shanyan_sdk.e.a b(Context context, a aVar, Bundle bundle) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i = com.ximalaya.ting.android.host.a.f.host_quick_other_login;
        View view = (View) com.ximalaya.a.c.Hm().a(new k(new Object[]{layoutInflaterFrom, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(aJs, null, layoutInflaterFrom, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(16));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.topMargin = com.ximalaya.ting.android.framework.g.b.d(context, 114.0f);
        view.setLayoutParams(layoutParams);
        view.findViewById(com.ximalaya.ting.android.host.a.e.host_quick_other_login).setOnClickListener(new AnonymousClass3(aVar));
        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(context);
        int i2 = com.ximalaya.ting.android.host.a.f.host_view_progress;
        View view2 = (View) com.ximalaya.a.c.Hm().a(new l(new Object[]{layoutInflaterFrom2, org.a.b.a.b.pc(i2), null, org.a.b.b.b.a(bsq, null, layoutInflaterFrom2, org.a.b.a.b.pc(i2), null)}).linkClosureAndJoinPoint(16));
        view2.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        view2.setVisibility(8);
        String strJ = b.J(bundle);
        return new com.chuanglan.shanyan_sdk.e.a.C0082a().a(true, com.ximalaya.ting.android.host.manager.login.a.k(context, true), 288, 0, 0, true).fj(Color.parseColor("#ffffff")).bc(strJ).fk(-10066330).fl(15).A(context.getResources().getDrawable(com.ximalaya.ting.android.host.a.d.host_icon_quick_login_dialog_close)).fn(15).fo(15).fp(18).B(context.getResources().getDrawable(com.ximalaya.ting.android.host.a.d.host_quick_login_bg_dialog)).fm(0).fq(0).fr(0).aV(false).fs(-13421773).ft(12).fu(24).bd("本机号码一键登录").fx(-1).C(context.getResources().getDrawable(com.ximalaya.ting.android.host.a.d.host_quick_login_highlight_btn_bg)).fw(60).fv(16).fy(275).fz(46).n("用户协议", m.XD()).o("隐私协议", m.XE()).bb(-6710887, -1711774654).fA(13).aW(true).fD(-6710887).fB(104).fC(9).aX(true).cP(view2).a(view, false, false, null).wJ();
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.login.f$3, reason: invalid class name */
    static class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ a cfc;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("QuickLoginManager.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.login.QuickLoginManager$3", "android.view.View", "v", "", "void"), 257);
        }

        AnonymousClass3(a aVar) {
            this.cfc = aVar;
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            a aVar2;
            if (q.KC().cV(view) && (aVar2 = anonymousClass3.cfc) != null) {
                aVar2.SQ();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new h(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    static final View c(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }
}
