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
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.bytedance.sdk.openadsdk.TTImage;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.host.model.earn.SignInDialogDataModel;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FuliSignInDialogFragment extends BaseDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private TextView doA;
    private TextView doB;
    private View doC;
    private TextView doD;
    private com.ximalaya.ting.android.host.util.e doE;
    private com.ximalaya.ting.android.host.c.a.c doG;
    private LinearLayout doK;
    private SignInDialogDataModel doL;
    private TextView don;
    private ViewGroup doq;
    private TextView dor;
    private ImageView dos;
    private FrameLayout dot;
    private ImageView dow;
    private TextView doz;
    private boolean bGV = false;
    private com.ximalaya.ting.android.host.model.ad.e dou = null;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("FuliSignInDialogFragment.java", FuliSignInDialogFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 112);
    }

    public static Bundle a(SignInDialogDataModel signInDialogDataModel) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("sign_in_dialog_data_model", signInDialogDataModel);
        return bundle;
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.doL = (SignInDialogDataModel) arguments.getParcelable("sign_in_dialog_data_model");
        }
        if (this.doL == null) {
            this.doL = new SignInDialogDataModel();
        }
        int i = com.ximalaya.ting.android.a.a.h.main_fra_dialog_fuli_sign_in;
        View view = (View) com.ximalaya.a.c.Hm().a(new ad(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.doC = view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_close);
        this.don = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_coin_number);
        this.doB = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_close_countdown_time);
        this.doz = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_earn_listen_time);
        this.doD = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_my_balance_exchange);
        this.doK = (LinearLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ll_my_coin_balance);
        this.doA = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_coin_earn_more);
        this.dow = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_ad_tag);
        this.doq = (ViewGroup) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ad_listen_earn_dialog_bottom_content);
        this.dor = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ad_title);
        this.dos = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ad_image);
        this.dot = (FrameLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ad_video_layout);
        this.doA.setText(com.ximalaya.ting.android.host.c.r.RM().text);
        if (this.dou != null) {
            this.doq.setVisibility(0);
        } else {
            this.doq.setVisibility(8);
            if (this.doK.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.doK.getLayoutParams();
                layoutParams.bottomMargin = com.ximalaya.ting.android.framework.g.b.d(eY(), 12.0f);
                this.doK.setLayoutParams(layoutParams);
            }
        }
        if (TextUtils.isEmpty(this.doL.signInDay)) {
            this.doL.signInDay = "1";
        }
        String str = this.doL.signInDay;
        String str2 = this.doL.amount + "金币";
        String str3 = "已签到" + str + "天，获得" + str2;
        int iIndexOf = str3.indexOf(str);
        int iLastIndexOf = str3.lastIndexOf(str2);
        SpannableString spannableString = new SpannableString(str3);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#E83F46")), iIndexOf, str.length() + iIndexOf, 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#E83F46")), iLastIndexOf, str2.length() + iLastIndexOf, 33);
        this.don.setText(spannableString);
        String str4 = this.doL.myCoinBalance + "";
        String strNr = nr(str4);
        SpannableString spannableString2 = new SpannableString(strNr + "≈" + new BigDecimal(str4).divide(new BigDecimal("10000"), 2, RoundingMode.HALF_UP).toString() + "元");
        spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#666666")), 0, strNr.length(), 33);
        this.doD.setText(spannableString2);
        this.doC.setAlpha(0.4f);
        this.doC.setVisibility(8);
        this.doB.setVisibility(0);
        this.doC.setOnClickListener(new AnonymousClass1());
        this.doA.setOnClickListener(new AnonymousClass2());
        AutoTraceHelper.a(this.doC, "default", "");
        AutoTraceHelper.a(this.doA, "default", "");
        Ak();
        awT();
        new com.ximalaya.ting.android.xmtrace.g.j().nl(10152).mO("dialogView").bj("coincount", this.doL.amount + "").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).bj("dialogType", "signAward").ath();
        return view;
    }

    static final View a(FuliSignInDialogFragment fuliSignInDialogFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.FuliSignInDialogFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("FuliSignInDialogFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.FuliSignInDialogFragment$1", "android.view.View", "view", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_5);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            FuliSignInDialogFragment.this.dismissAllowingStateLoss();
            new com.ximalaya.ting.android.xmtrace.g.j().nl(10154).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, FuliSignInDialogFragment.this.awS()).bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "关闭").bj("dialogType", "signAward").ath();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new aa(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.FuliSignInDialogFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("FuliSignInDialogFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.FuliSignInDialogFragment$2", "android.view.View", "view", "", "void"), 188);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
                com.ximalaya.ting.android.host.c.n.Ry().a(FuliSignInDialogFragment.this.doG);
                FuliSignInDialogFragment.this.dismissAllowingStateLoss();
                new com.ximalaya.ting.android.xmtrace.g.j().nl(10160).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, FuliSignInDialogFragment.this.awS()).bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "金币翻倍").bj("dialogType", "signAward").ath();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new ab(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String awS() {
        return this.dou == null ? "null" : com.ximalaya.ting.android.host.manager.c.a.b.TM().s("sub_sign_popup_large", Advertis.AD_SOURCE_CSJ);
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.requestWindowFeature(1);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.ximalaya.ting.lite.main.earn.dialog.FuliSignInDialogFragment.3
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return (FuliSignInDialogFragment.this.doC == null || FuliSignInDialogFragment.this.doC.getVisibility() != 0) && i == 4;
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
        if (eVar != null) {
            if (eVar.getAdvertis() == null && this.dou.getTTFeedAd() == null) {
                return;
            }
            if (this.dou.getTTFeedAd() != null) {
                TTFeedAd tTFeedAd = this.dou.getTTFeedAd();
                this.doq.setVisibility(0);
                this.doq.setOnClickListener(null);
                this.dor.setText(tTFeedAd.getDescription());
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.doq);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(this.doq);
                tTFeedAd.registerViewForInteraction(this.doq, arrayList, arrayList2, com.ximalaya.ting.android.host.manager.c.p.Tc().b(this.dou.getAdvertis(), "sub_sign_popup_large"));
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
            this.doq.setOnClickListener(new AnonymousClass4(advertis));
            this.dor.setText(advertis.getName());
            com.ximalaya.ting.android.framework.c.h.bZ(eY()).a(this.dos, advertis.getImageUrl(), -1);
            this.dot.setVisibility(8);
            com.ximalaya.ting.android.host.manager.c.a.a(MainApplication.getMyApplicationContext(), advertis, "tingShow", "sub_sign_popup_large");
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.FuliSignInDialogFragment$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ Advertis bUr;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("FuliSignInDialogFragment.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.FuliSignInDialogFragment$4", "android.view.View", "view", "", "void"), 342);
        }

        AnonymousClass4(Advertis advertis) {
            this.bUr = advertis;
        }

        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            com.ximalaya.ting.android.host.manager.c.a.a(FuliSignInDialogFragment.this.getContext(), anonymousClass4.bUr, "sub_sign_popup_large");
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new ac(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void Ak() {
        if (this.doE == null) {
            this.doE = new com.ximalaya.ting.android.host.util.e(4000L, 1000L) { // from class: com.ximalaya.ting.lite.main.earn.dialog.FuliSignInDialogFragment.5
                @Override // com.ximalaya.ting.android.host.util.e
                public void onTick(long j) {
                    FuliSignInDialogFragment.this.doB.setText((j / 1000) + "");
                }

                @Override // com.ximalaya.ting.android.host.util.e
                public void onFinish() {
                    FuliSignInDialogFragment.this.doB.setVisibility(8);
                    FuliSignInDialogFragment.this.doC.setVisibility(0);
                }
            };
        }
        KK();
        this.doE.Zm();
    }

    private void KK() {
        com.ximalaya.ting.android.host.util.e eVar = this.doE;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        KK();
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment
    public void a(android.support.v4.app.j jVar, String str) {
        if (this.bGV) {
            return;
        }
        this.bGV = true;
        super.a(jVar, str);
    }

    public void c(com.ximalaya.ting.android.host.c.a.c cVar) {
        this.doG = cVar;
    }

    public void b(com.ximalaya.ting.android.host.model.ad.e eVar) {
        this.dou = eVar;
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, android.support.v4.app.DialogFragment
    public void dismiss() {
        super.dismiss();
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
