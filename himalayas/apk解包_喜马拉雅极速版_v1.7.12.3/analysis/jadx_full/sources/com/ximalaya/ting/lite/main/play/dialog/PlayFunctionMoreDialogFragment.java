package com.ximalaya.ting.lite.main.play.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ximalaya.ting.android.host.fragment.BaseFullScreenDialogFragment;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.play.fragment.PlayFragment;
import com.ximalaya.ting.lite.main.play.manager.TempoManager;

/* JADX INFO: loaded from: classes2.dex */
public class PlayFunctionMoreDialogFragment extends BaseFullScreenDialogFragment implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private TextView dop;
    private PlayFragment dxm;
    private ViewGroup dxn;
    private ViewGroup dxo;
    private ViewGroup dxp;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("PlayFunctionMoreDialogFragment.java", PlayFunctionMoreDialogFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 38);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.dialog.PlayFunctionMoreDialogFragment", "android.view.View", "view", "", "void"), 94);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFullScreenDialogFragment
    public boolean NA() {
        return true;
    }

    static final View a(PlayFunctionMoreDialogFragment playFunctionMoreDialogFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = com.ximalaya.ting.android.a.a.h.main_fra_play_function_more_dialog;
        View view = (View) com.ximalaya.a.c.Hm().a(new j(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflater, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.dop = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_cancel);
        this.dxn = (ViewGroup) view.findViewById(com.ximalaya.ting.android.a.a.f.main_fun_download);
        this.dxo = (ViewGroup) view.findViewById(com.ximalaya.ting.android.a.a.f.main_fun_timer);
        this.dxp = (ViewGroup) view.findViewById(com.ximalaya.ting.android.a.a.f.main_fun_multi_play);
        view.setOnClickListener(new AnonymousClass1());
        this.dop.setOnClickListener(new AnonymousClass2());
        this.dxo.setOnClickListener(this);
        this.dxn.setOnClickListener(this);
        this.dxp.setOnClickListener(this);
        AutoTraceHelper.a(this.dop, "default", "");
        AutoTraceHelper.a(view, "default", "");
        AutoTraceHelper.a(this.dxo, "default", "");
        AutoTraceHelper.a(this.dxn, "default", "");
        AutoTraceHelper.a(this.dxp, "default", "");
        return view;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.dialog.PlayFunctionMoreDialogFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PlayFunctionMoreDialogFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.dialog.PlayFunctionMoreDialogFragment$1", "android.view.View", "v", "", "void"), 47);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            PlayFunctionMoreDialogFragment.this.dismissAllowingStateLoss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new h(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.dialog.PlayFunctionMoreDialogFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PlayFunctionMoreDialogFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.dialog.PlayFunctionMoreDialogFragment$2", "android.view.View", "v", "", "void"), 53);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            PlayFunctionMoreDialogFragment.this.dismissAllowingStateLoss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new i(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public void a(PlayFragment playFragment) {
        this.dxm = playFragment;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFullScreenDialogFragment, com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment
    public void a(android.support.v4.app.j jVar, String str) {
        super.a(jVar, str);
    }

    static final void a(PlayFunctionMoreDialogFragment playFunctionMoreDialogFragment, View view, org.a.a.a aVar) {
        if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
            int id = view.getId();
            if (id == com.ximalaya.ting.android.a.a.f.main_fun_timer) {
                playFunctionMoreDialogFragment.em(view);
            } else if (id == com.ximalaya.ting.android.a.a.f.main_fun_download) {
                playFunctionMoreDialogFragment.en(view);
            } else if (id == com.ximalaya.ting.android.a.a.f.main_fun_multi_play) {
                playFunctionMoreDialogFragment.eo(view);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new k(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private void em(View view) {
        PlayFragment playFragment = this.dxm;
        if (playFragment == null) {
            return;
        }
        playFragment.azo();
        dismissAllowingStateLoss();
        new com.ximalaya.ting.android.xmtrace.g.j().nl(11508).mO("dialogClick").bj("currPage", "playPage").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "定时关闭").ath();
    }

    private void en(View view) {
        PlayFragment playFragment = this.dxm;
        if (playFragment == null) {
            return;
        }
        playFragment.ayV();
        dismissAllowingStateLoss();
        new com.ximalaya.ting.android.xmtrace.g.j().nl(11508).mO("dialogClick").bj("currPage", "playPage").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "下载").ath();
    }

    private void eo(View view) {
        TempoManager.azx().fU(eY());
        dismissAllowingStateLoss();
        new com.ximalaya.ting.android.xmtrace.g.j().nl(11508).mO("dialogClick").bj("currPage", "playPage").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "播放倍速").ath();
    }
}
