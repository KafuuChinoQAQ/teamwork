package com.ximalaya.ting.lite.main.earn.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.host.model.earn.FuliBallDialogDataModel;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.math.BigDecimal;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes2.dex */
public class FuliListenMaxLimitFragment extends BaseDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private boolean bGV = false;
    private com.ximalaya.ting.android.host.c.a.c doG;
    private FuliBallDialogDataModel dov;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("FuliListenMaxLimitFragment.java", FuliListenMaxLimitFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 67);
    }

    public static Bundle c(FuliBallDialogDataModel fuliBallDialogDataModel) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("listen_earn_dialog_data_model", fuliBallDialogDataModel);
        return bundle;
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.dov = (FuliBallDialogDataModel) arguments.getParcelable("listen_earn_dialog_data_model");
        }
        if (this.dov == null) {
            this.dov = new FuliBallDialogDataModel(0, 0);
        }
        int i = com.ximalaya.ting.android.a.a.h.main_fra_dialog_fuli_listen_max_limit;
        View view = (View) com.ximalaya.a.c.Hm().a(new z(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        View viewFindViewById = view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_close);
        TextView textView = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_coin_earn_more);
        TextView textView2 = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_my_balance_exchange);
        TextView textView3 = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_cancel_exchange);
        ((TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_earn_listen_time)).setText(this.dov.awardDesc);
        viewFindViewById.setAlpha(0.4f);
        String str = this.dov.myCoinBalance + "";
        String strNr = nr(str);
        SpannableString spannableString = new SpannableString(strNr + "≈" + new BigDecimal(str).divide(new BigDecimal("10000"), 2, RoundingMode.HALF_UP).toString() + "元");
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#66ffffff")), 0, strNr.length(), 33);
        textView2.setText(spannableString);
        viewFindViewById.setOnClickListener(new AnonymousClass1());
        textView3.setOnClickListener(new AnonymousClass2());
        textView.setOnClickListener(new AnonymousClass3());
        AutoTraceHelper.a(textView3, "default", "");
        AutoTraceHelper.a(viewFindViewById, "default", "");
        AutoTraceHelper.a(textView, "default", "");
        new com.ximalaya.ting.android.xmtrace.g.j().nl(10040).mO("dialogView").bj("dialogType", "listenOverruned").ath();
        return view;
    }

    static final View a(FuliListenMaxLimitFragment fuliListenMaxLimitFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.FuliListenMaxLimitFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("FuliListenMaxLimitFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.FuliListenMaxLimitFragment$1", "android.view.View", "view", "", "void"), 93);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            FuliListenMaxLimitFragment.this.dismissAllowingStateLoss();
            new com.ximalaya.ting.android.xmtrace.g.j().nl(10043).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "关闭").bj("dialogType", "listenOverruned").ath();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new w(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.FuliListenMaxLimitFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("FuliListenMaxLimitFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.FuliListenMaxLimitFragment$2", "android.view.View", "view", "", "void"), 105);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            FuliListenMaxLimitFragment.this.dismissAllowingStateLoss();
            new com.ximalaya.ting.android.xmtrace.g.j().nl(10042).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "放弃兑换").bj("dialogType", "listenOverruned").ath();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new x(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.FuliListenMaxLimitFragment$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("FuliListenMaxLimitFragment.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.FuliListenMaxLimitFragment$3", "android.view.View", "view", "", "void"), 117);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
                com.ximalaya.ting.android.host.c.n.Ry().b(FuliListenMaxLimitFragment.this.dov.fulliCoinRewardReqModel, FuliListenMaxLimitFragment.this.doG);
                FuliListenMaxLimitFragment.this.dismissAllowingStateLoss();
                new com.ximalaya.ting.android.xmtrace.g.j().nl(10041).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "看视频继续兑换").bj("dialogType", "listenOverruned").ath();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new y(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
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
    }

    public void c(com.ximalaya.ting.android.host.c.a.c cVar) {
        this.doG = cVar;
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment
    public void a(android.support.v4.app.j jVar, String str) {
        if (this.bGV) {
            return;
        }
        this.bGV = true;
        super.a(jVar, str);
    }

    private String nr(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
        }
        if (str.length() <= 3) {
            return str;
        }
        try {
            StringBuilder sbReverse = new StringBuilder(str).reverse();
            if (sbReverse.length() <= 6) {
                sbReverse.insert(3, Constants.ACCEPT_TIME_SEPARATOR_SP);
                return sbReverse.reverse().toString();
            }
            if (sbReverse.length() <= 9) {
                sbReverse.insert(3, Constants.ACCEPT_TIME_SEPARATOR_SP);
                sbReverse.insert(7, Constants.ACCEPT_TIME_SEPARATOR_SP);
                return sbReverse.reverse().toString();
            }
            if (sbReverse.length() <= 12) {
                sbReverse.insert(3, Constants.ACCEPT_TIME_SEPARATOR_SP);
                sbReverse.insert(7, Constants.ACCEPT_TIME_SEPARATOR_SP);
                sbReverse.insert(11, Constants.ACCEPT_TIME_SEPARATOR_SP);
                return sbReverse.reverse().toString();
            }
            return str;
        } catch (Exception unused) {
        }
    }
}
