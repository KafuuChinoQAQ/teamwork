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
public class CMGameRewardCoinErrorDialogFragment extends BaseDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private boolean bGV = false;
    private int dog = 0;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("CMGameRewardCoinErrorDialogFragment.java", CMGameRewardCoinErrorDialogFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 52);
    }

    public static Bundle nJ(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("argument_key_error_type", i);
        return bundle;
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.dog = arguments.getInt("argument_key_error_type", 0);
        }
        int i = com.ximalaya.ting.android.a.a.h.main_fra_dialog_cm_game_reward_coin_error;
        View view = (View) com.ximalaya.a.c.Hm().a(new f(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        View viewFindViewById = view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_close);
        TextView textView = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_hint_info);
        TextView textView2 = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_game_error);
        String str = "网络连接失败";
        String str2 = "点击重试";
        if (this.dog == com.ximalaya.ting.android.host.manager.l.a.cbU) {
            str = "今日金币已领完";
            str2 = "知道了";
        }
        textView.setText(str);
        textView2.setText(str2);
        viewFindViewById.setAlpha(0.5f);
        viewFindViewById.setOnClickListener(new AnonymousClass1());
        textView2.setOnClickListener(new AnonymousClass2());
        AutoTraceHelper.a(viewFindViewById, "default", "");
        AutoTraceHelper.a(textView2, "default", "");
        awO();
        return view;
    }

    static final View a(CMGameRewardCoinErrorDialogFragment cMGameRewardCoinErrorDialogFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.CMGameRewardCoinErrorDialogFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("CMGameRewardCoinErrorDialogFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.CMGameRewardCoinErrorDialogFragment$1", "android.view.View", "v", "", "void"), 69);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
                CMGameRewardCoinErrorDialogFragment.this.dismissAllowingStateLoss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.CMGameRewardCoinErrorDialogFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("CMGameRewardCoinErrorDialogFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.CMGameRewardCoinErrorDialogFragment$2", "android.view.View", "view", "", "void"), 78);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
                CMGameRewardCoinErrorDialogFragment.this.dismissAllowingStateLoss();
                if (CMGameRewardCoinErrorDialogFragment.this.dog == com.ximalaya.ting.android.host.manager.l.a.cbT) {
                    com.ximalaya.ting.android.host.manager.l.a.a(CMGameRewardCoinErrorDialogFragment.this.eY(), null);
                }
                CMGameRewardCoinErrorDialogFragment.this.awP();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void awO() {
        if (this.dog == com.ximalaya.ting.android.host.manager.l.a.cbU) {
            new com.ximalaya.ting.android.xmtrace.g.j().nl(6244).mO("dialogView").bj("dialogTitle", "游戏奖励超限").ath();
        } else {
            new com.ximalaya.ting.android.xmtrace.g.j().nl(6242).mO("dialogView").bj("dialogTitle", "游戏奖励错误").ath();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void awP() {
        if (this.dog == com.ximalaya.ting.android.host.manager.l.a.cbU) {
            return;
        }
        new com.ximalaya.ting.android.xmtrace.g.j().nl(6243).mO("dialogClick").bj("dialogTitle", "游戏奖励错误弹框").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "重试").ath();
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
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment
    public void a(android.support.v4.app.j jVar, String str) {
        if (this.bGV) {
            return;
        }
        this.bGV = true;
        super.a(jVar, str);
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, android.support.v4.app.DialogFragment
    public void dismiss() {
        super.dismiss();
    }
}
