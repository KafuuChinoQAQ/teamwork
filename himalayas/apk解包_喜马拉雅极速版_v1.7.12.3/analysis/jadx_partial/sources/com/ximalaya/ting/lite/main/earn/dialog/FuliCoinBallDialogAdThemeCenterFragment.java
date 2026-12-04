package com.ximalaya.ting.lite.main.earn.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.bytedance.sdk.openadsdk.TTImage;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.host.model.earn.FuliBallDialogDataModel;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FuliCoinBallDialogAdThemeCenterFragment extends BaseDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private TextView bSc;
    private ImageView cYf;
    private ViewGroup dom;
    private TextView don;
    private ImageView doo;
    private TextView dop;
    private ViewGroup doq;
    private TextView dor;
    private ImageView dos;
    private FrameLayout dot;
    private FuliBallDialogDataModel dov;
    private ImageView dow;
    private boolean bGV = false;
    private com.ximalaya.ting.android.host.model.ad.e dou = null;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("FuliCoinBallDialogAdThemeCenterFragment.java", FuliCoinBallDialogAdThemeCenterFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 99);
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
        int i = com.ximalaya.ting.android.a.a.h.main_fra_dialog_fuli_coin_ball_theme_ad_center;
        View view = (View) com.ximalaya.a.c.Hm().a(new o(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.dom = (ViewGroup) view.findViewById(com.ximalaya.ting.android.a.a.f.main_layout_all_content);
        this.dop = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_cancel);
        this.cYf = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_close);
        this.bSc = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_ok);
        this.don = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_coin_number);
        this.doo = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_coin_icon);
        this.doq = (ViewGroup) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ad_listen_earn_dialog_bottom_content);
        this.dor = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ad_title);
        this.dos = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ad_image);
        this.dot = (FrameLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ad_video_layout);
        this.dow = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_ad_tag);
        this.cYf.setAlpha(0.4f);
        if (this.dou != null) {
            this.doq.setVisibility(0);
        } else {
            this.doq.setVisibility(8);
        }
        this.dop.setOnClickListener(new AnonymousClass1());
        this.cYf.setOnClickListener(new AnonymousClass2());
        AutoTraceHelper.a(this.dop, "default", "");
        AutoTraceHelper.a(this.cYf, "default", "");
        String str = this.dov.amount + "";
        String str2 = "恭喜获得" + str + "金币";
        int iIndexOf = str2.indexOf(str);
        SpannableString spannableString = new SpannableString(str2);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#E83F46")), iIndexOf, str2.length(), 33);
        this.don.setText(spannableString);
        awT();
        new com.ximalaya.ting.android.xmtrace.g.j().nl(11698).mO("dialogView").bj(com.ximalaya.ting.android.host.xdcs.a.b.AB_TEST, "testB").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).bj("coincount", this.dov.amount + "").ath();
        return view;
    }

    static final View a(FuliCoinBallDialogAdThemeCenterFragment fuliCoinBallDialogAdThemeCenterFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogAdThemeCenterFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("FuliCoinBallDialogAdThemeCenterFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogAdThemeCenterFragment$1", "android.view.View", "view", "", "void"), TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            FuliCoinBallDialogAdThemeCenterFragment.this.dismissAllowingStateLoss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new j(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogAdThemeCenterFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("FuliCoinBallDialogAdThemeCenterFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogAdThemeCenterFragment$2", "android.view.View", "v", "", "void"), 130);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            FuliCoinBallDialogAdThemeCenterFragment.this.dismissAllowingStateLoss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new k(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String awS() {
        com.ximalaya.ting.android.host.model.ad.e eVar = this.dou;
        if (eVar == null || eVar.getTTFeedAd() == null) {
            return "null";
        }
        FuliBallDialogDataModel fuliBallDialogDataModel = this.dov;
        return fuliBallDialogDataModel == null ? "" : fuliBallDialogDataModel.adCSJCode;
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.requestWindowFeature(1);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogAdThemeCenterFragment.3
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return i == 4;
            }
        });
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

    private void awT() {
        TTImage tTImage;
        com.ximalaya.ting.android.host.model.ad.e eVar = this.dou;
        if (eVar == null || (eVar.getAdvertis() == null && this.dou.getTTFeedAd() == null)) {
            this.doq.setVisibility(8);
            return;
        }
        if (this.dou.getTTFeedAd() != null) {
            TTFeedAd tTFeedAd = this.dou.getTTFeedAd();
            this.doq.setVisibility(0);
            this.dor.setText(tTFeedAd.getDescription());
            this.doq.setOnClickListener(null);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.doq);
            arrayList.add(this.bSc);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(this.doq);
            tTFeedAd.registerViewForInteraction(this.dom, arrayList, arrayList2, com.ximalaya.ting.android.host.manager.c.p.Tc().a(this.dou.getAdvertis(), this.dov.adPositionName, new AnonymousClass4()));
            List<TTImage> imageList = tTFeedAd.getImageList();
            if (imageList != null && imageList.size() > 0 && (tTImage = imageList.get(0)) != null) {
                com.ximalaya.ting.android.framework.c.h.bZ(eY()).a(this.dos, tTImage.getImageUrl(), -1);
            }
            if (tTFeedAd.getImageMode() == 5) {
                com.ximalaya.ting.android.host.c.e.log("有视频广告===");
                View adView = tTFeedAd.getAdView();
                if (adView != null) {
                    ViewParent parent = adView.getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(adView);
                    }
                    this.dot.removeAllViews();
                    this.dot.addView(adView);
                    this.dot.setVisibility(0);
                } else {
                    this.dot.setVisibility(8);
                }
            } else {
                com.ximalaya.ting.android.host.c.e.log("没有视频广告===");
                this.dot.setVisibility(8);
            }
            com.ximalaya.ting.android.host.manager.c.p.b(this.dou.getTTFeedAd().getAdLogo(), this.dow);
            return;
        }
        Advertis advertis = this.dou.getAdvertis();
        this.doq.setVisibility(0);
        this.dor.setText(advertis.getName());
        this.doq.setOnClickListener(new AnonymousClass5(advertis));
        this.bSc.setOnClickListener(new AnonymousClass6(advertis));
        com.ximalaya.ting.android.framework.c.h.bZ(eY()).a(this.dos, advertis.getImageUrl(), -1);
        this.dot.setVisibility(8);
        if (this.dov != null) {
            com.ximalaya.ting.android.host.manager.c.a.a(MainApplication.getMyApplicationContext(), advertis, "tingShow", this.dov.adPositionName);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogAdThemeCenterFragment$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("FuliCoinBallDialogAdThemeCenterFragment.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogAdThemeCenterFragment$4", "android.view.View", "v", "", "void"), 246);
        }

        AnonymousClass4() {
        }

        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            FuliCoinBallDialogAdThemeCenterFragment.this.dismissAllowingStateLoss();
            if (view != null && view.getId() == com.ximalaya.ting.android.a.a.f.main_tv_ok) {
                new com.ximalaya.ting.android.xmtrace.g.j().nl(11699).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.AB_TEST, "testB").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, FuliCoinBallDialogAdThemeCenterFragment.this.awS()).bj("coincount", FuliCoinBallDialogAdThemeCenterFragment.this.dov.amount + "").ath();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new l(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogAdThemeCenterFragment$5, reason: invalid class name */
    class AnonymousClass5 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ Advertis bUr;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("FuliCoinBallDialogAdThemeCenterFragment.java", AnonymousClass5.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogAdThemeCenterFragment$5", "android.view.View", "view", "", "void"), 299);
        }

        AnonymousClass5(Advertis advertis) {
            this.bUr = advertis;
        }

        static final void a(AnonymousClass5 anonymousClass5, View view, org.a.a.a aVar) {
            com.ximalaya.ting.android.host.manager.c.a.a(MainApplication.getMyApplicationContext(), anonymousClass5.bUr, FuliCoinBallDialogAdThemeCenterFragment.this.dov.adPositionName);
            FuliCoinBallDialogAdThemeCenterFragment.this.dismissAllowingStateLoss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new m(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogAdThemeCenterFragment$6, reason: invalid class name */
    class AnonymousClass6 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ Advertis bUr;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("FuliCoinBallDialogAdThemeCenterFragment.java", AnonymousClass6.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogAdThemeCenterFragment$6", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.THROWABLE_QBSDK_INIT);
        }

        AnonymousClass6(Advertis advertis) {
            this.bUr = advertis;
        }

        static final void a(AnonymousClass6 anonymousClass6, View view, org.a.a.a aVar) {
            new com.ximalaya.ting.android.xmtrace.g.j().nl(11699).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.AB_TEST, "testB").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, FuliCoinBallDialogAdThemeCenterFragment.this.awS()).bj("coincount", FuliCoinBallDialogAdThemeCenterFragment.this.dov.amount + "").ath();
            com.ximalaya.ting.android.host.manager.c.a.a(MainApplication.getMyApplicationContext(), anonymousClass6.bUr, FuliCoinBallDialogAdThemeCenterFragment.this.dov.adPositionName);
            FuliCoinBallDialogAdThemeCenterFragment.this.dismissAllowingStateLoss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new n(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment
    public void a(android.support.v4.app.j jVar, String str) {
        if (this.bGV) {
            return;
        }
        this.bGV = true;
        super.a(jVar, str);
    }

    public void b(com.ximalaya.ting.android.host.model.ad.e eVar) {
        this.dou = eVar;
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, android.support.v4.app.DialogFragment
    public void dismiss() {
        super.dismiss();
    }
}
