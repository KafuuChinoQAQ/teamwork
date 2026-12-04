package com.ximalaya.ting.lite.main.earn.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.host.model.earn.ListenEarnDialogDataModel;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes2.dex */
public class ListenEarnCoinNoLoginDialogFragment extends BaseDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private boolean bGV = false;
    private TextView doA;
    private View doC;
    private ListenEarnDialogDataModel doR;
    private TextView don;
    private TextView doz;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ListenEarnCoinNoLoginDialogFragment.java", ListenEarnCoinNoLoginDialogFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 69);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.doR = (ListenEarnDialogDataModel) arguments.getParcelable("listen_earn_dialog_data_model");
        }
        if (this.doR == null) {
            this.doR = new ListenEarnDialogDataModel();
        }
        int i = com.ximalaya.ting.android.a.a.h.main_fra_dialog_listen_earn_coin_coin_no_login;
        View view = (View) com.ximalaya.a.c.Hm().a(new aj(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.doC = view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_close);
        this.don = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_coin_number);
        this.doz = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_earn_listen_time);
        this.doA = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_coin_earn_more);
        this.don.setText(this.doR.amount + "");
        this.doC.setAlpha(0.4f);
        String str = this.doR.exchangeListenTime + "";
        String str2 = this.doR.amount + "";
        String str3 = "您已收听" + str + "分钟，可兑换" + str2 + "金币";
        int iIndexOf = str3.indexOf(str);
        int iLastIndexOf = str3.lastIndexOf(str2);
        SpannableString spannableString = new SpannableString(str3);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#E83F46")), iIndexOf, str.length() + iIndexOf, 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#E83F46")), iLastIndexOf, str2.length() + iLastIndexOf, 33);
        this.doz.setText(spannableString);
        this.doC.setOnClickListener(new AnonymousClass1());
        this.doA.setOnClickListener(new AnonymousClass2());
        AutoTraceHelper.a(this.doC, "default", "");
        AutoTraceHelper.a(this.doA, "default", "");
        return view;
    }

    static final View a(ListenEarnCoinNoLoginDialogFragment listenEarnCoinNoLoginDialogFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.ListenEarnCoinNoLoginDialogFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ListenEarnCoinNoLoginDialogFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.ListenEarnCoinNoLoginDialogFragment$1", "android.view.View", "view", "", "void"), 94);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            ListenEarnCoinNoLoginDialogFragment.this.dismissAllowingStateLoss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new ah(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.ListenEarnCoinNoLoginDialogFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ListenEarnCoinNoLoginDialogFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.ListenEarnCoinNoLoginDialogFragment$2", "android.view.View", "view", "", "void"), 100);
        }

        AnonymousClass2() {
        }

        /* JADX WARN: Failed to analyze thrown exceptions
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
        	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
         */
        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
                new com.ximalaya.ting.android.xmtrace.g.j().nl(6275).mO("dialogClick").bj("dialogContent", "awardPopup").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "登录领取").ath();
                if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
                    ListenEarnCoinNoLoginDialogFragment.this.dismissAllowingStateLoss();
                    return;
                }
                com.ximalaya.ting.android.host.manager.a.c.a(ListenEarnCoinNoLoginDialogFragment.this.getContext(), 1, com.ximalaya.ting.android.host.manager.login.b.b(new Bundle(), 2));
                ListenEarnCoinNoLoginDialogFragment.this.dismissAllowingStateLoss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new ai(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.requestWindowFeature(1);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setCancelable(false);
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

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        com.ximalaya.ting.android.host.c.e.log("未登录弹框露出了==");
        new com.ximalaya.ting.android.xmtrace.g.j().nl(6274).mO("dialogView").bj("dialogContent", "awardPopup").ath();
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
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
