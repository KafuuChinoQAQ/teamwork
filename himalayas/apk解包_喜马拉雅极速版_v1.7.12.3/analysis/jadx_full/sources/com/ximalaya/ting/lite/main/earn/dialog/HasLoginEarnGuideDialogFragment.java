package com.ximalaya.ting.lite.main.earn.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.host.model.earn.HasLoginEarnGuideDataModel;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.math.BigDecimal;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes2.dex */
public class HasLoginEarnGuideDialogFragment extends BaseDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private boolean bGV = false;
    private boolean doN = false;
    private com.ximalaya.ting.android.host.b.h doO;
    private HasLoginEarnGuideDataModel doP;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HasLoginEarnGuideDialogFragment.java", HasLoginEarnGuideDialogFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 70);
    }

    public static Bundle b(HasLoginEarnGuideDataModel hasLoginEarnGuideDataModel) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("listen_earn_dialog_data_model", hasLoginEarnGuideDataModel);
        return bundle;
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.doP = (HasLoginEarnGuideDataModel) arguments.getParcelable("listen_earn_dialog_data_model");
        }
        if (this.doP == null) {
            this.doP = new HasLoginEarnGuideDataModel();
        }
        int i = com.ximalaya.ting.android.a.a.h.main_fra_dialog_has_login_earn_guide;
        View view = (View) com.ximalaya.a.c.Hm().a(new ag(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        ImageView imageView = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_guide_banner);
        View viewFindViewById = view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_close);
        TextView textView = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_earn_info);
        TextView textView2 = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_earn_info_unit);
        TextView textView3 = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_coin_to_money);
        textView.setText(this.doP.awardNumber);
        if (this.doP.awardType == 1) {
            textView2.setText("金币");
            try {
                textView3.setText(this.doP.awardNumber + "≈" + new BigDecimal(this.doP.awardNumber).divide(new BigDecimal("10000"), 2, RoundingMode.HALF_UP).toString() + "元");
                textView3.setVisibility(0);
            } catch (Exception unused) {
            }
        } else {
            textView2.setText("元");
            textView3.setVisibility(8);
        }
        imageView.setOnClickListener(new AnonymousClass1());
        viewFindViewById.setOnClickListener(new AnonymousClass2());
        AutoTraceHelper.a(view, "default", "");
        AutoTraceHelper.a(viewFindViewById, "default", "");
        new com.ximalaya.ting.android.xmtrace.g.j().nl(6192).mO("dialogView").bj("dialogTitle", "新人奖励").bj("coinCount", this.doP.awardNumber + "").bj("prizeType", this.doP.awardType == 1 ? "coin" : "cash").ath();
        return view;
    }

    static final View a(HasLoginEarnGuideDialogFragment hasLoginEarnGuideDialogFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.HasLoginEarnGuideDialogFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HasLoginEarnGuideDialogFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.HasLoginEarnGuideDialogFragment$1", "android.view.View", "v", "", "void"), 99);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            FragmentActivity fragmentActivityEY;
            if (!com.ximalaya.ting.android.framework.g.q.KC().cV(view) || (fragmentActivityEY = HasLoginEarnGuideDialogFragment.this.eY()) == null || fragmentActivityEY.isFinishing()) {
                return;
            }
            if (fragmentActivityEY instanceof MainActivity) {
                ((MainActivity) fragmentActivityEY).F((Bundle) null);
            } else {
                fragmentActivityEY.finish();
                Activity mainActivity = BaseApplication.getMainActivity();
                if (mainActivity instanceof MainActivity) {
                    ((MainActivity) mainActivity).F((Bundle) null);
                }
            }
            new com.ximalaya.ting.android.xmtrace.g.j().nl(6193).mO("dialogClick").bj("dialogTitle", "新人奖励").bj("coinCount", HasLoginEarnGuideDialogFragment.this.doP.awardNumber + "").bj("prizeType", HasLoginEarnGuideDialogFragment.this.doP.awardType == 1 ? "coin" : "cash").ath();
            HasLoginEarnGuideDialogFragment.this.doN = true;
            HasLoginEarnGuideDialogFragment.this.dismissAllowingStateLoss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new ae(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.HasLoginEarnGuideDialogFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HasLoginEarnGuideDialogFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.HasLoginEarnGuideDialogFragment$2", "android.view.View", "v", "", "void"), 132);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
                HasLoginEarnGuideDialogFragment.this.dismissAllowingStateLoss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new af(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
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
        com.ximalaya.ting.android.host.b.h hVar;
        super.onDismiss(dialogInterface);
        this.bGV = false;
        if (!this.doN && (hVar = this.doO) != null) {
            hVar.MI();
        }
        this.doN = false;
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
