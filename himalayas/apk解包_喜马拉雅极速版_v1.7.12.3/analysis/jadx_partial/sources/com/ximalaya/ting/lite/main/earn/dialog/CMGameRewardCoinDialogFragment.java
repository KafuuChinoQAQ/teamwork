package com.ximalaya.ting.lite.main.earn.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes2.dex */
public class CMGameRewardCoinDialogFragment extends BaseDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private boolean bGV = false;
    private boolean dod = false;
    private com.ximalaya.ting.android.host.manager.l.a.f doe;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("CMGameRewardCoinDialogFragment.java", CMGameRewardCoinDialogFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 51);
    }

    public static Bundle nq(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("argument_key_reward_coin_number", str);
        return bundle;
    }

    static final View a(CMGameRewardCoinDialogFragment cMGameRewardCoinDialogFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = com.ximalaya.ting.android.a.a.h.main_fra_dialog_cm_game_reward_coin;
        View view = (View) com.ximalaya.a.c.Hm().a(new c(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        View viewFindViewById = view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_close);
        View viewFindViewById2 = view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_game_login);
        TextView textView = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_hint_info);
        TextView textView2 = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_reward_number);
        Bundle arguments = getArguments();
        if (arguments != null) {
            textView2.setText("+" + arguments.getString("argument_key_reward_coin_number", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT));
        }
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            viewFindViewById2.setVisibility(0);
            textView.setText("玩游戏得金币，1万金币＝1元");
        } else {
            viewFindViewById2.setVisibility(8);
            textView.setText("玩小游戏，奖励金币");
        }
        viewFindViewById.setOnClickListener(new AnonymousClass1());
        viewFindViewById2.setOnClickListener(new AnonymousClass2());
        AutoTraceHelper.a(viewFindViewById, "default", "");
        AutoTraceHelper.a(viewFindViewById2, "default", "");
        awO();
        return view;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.CMGameRewardCoinDialogFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("CMGameRewardCoinDialogFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.CMGameRewardCoinDialogFragment$1", "android.view.View", "v", "", "void"), 73);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
                CMGameRewardCoinDialogFragment.this.dismissAllowingStateLoss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.CMGameRewardCoinDialogFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("CMGameRewardCoinDialogFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.CMGameRewardCoinDialogFragment$2", "android.view.View", "view", "", "void"), 82);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
                new com.ximalaya.ting.android.xmtrace.g.j().nl(6240).mO("dialogClick").bj("dialogTitle", "未登录游戏奖励").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "登录").ath();
                CMGameRewardCoinDialogFragment.this.dismissAllowingStateLoss();
                if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
                    return;
                }
                CMGameRewardCoinDialogFragment.this.dod = true;
                com.ximalaya.ting.android.host.manager.a.c.a(CMGameRewardCoinDialogFragment.this.getContext(), 1, com.ximalaya.ting.android.host.manager.login.b.b(new Bundle(), 1));
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void awO() {
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            new com.ximalaya.ting.android.xmtrace.g.j().nl(6239).mO("dialogView").bj("dialogTitle", "未登录游戏奖励").ath();
        } else {
            new com.ximalaya.ting.android.xmtrace.g.j().nl(6241).mO("dialogView").bj("dialogTitle", "已登录游戏奖励").ath();
        }
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.requestWindowFeature(1);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
        return dialogOnCreateDialog;
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        this.bGV = false;
        com.ximalaya.ting.android.host.manager.l.a.f fVar = this.doe;
        if (fVar != null) {
            fVar.eg(this.dod);
        }
    }

    public void a(com.ximalaya.ting.android.host.manager.l.a.f fVar) {
        this.doe = fVar;
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment
    public void a(android.support.v4.app.j jVar, String str) {
        if (this.bGV) {
            return;
        }
        this.bGV = true;
        super.a(jVar, str);
    }
}
