package com.ximalaya.ting.lite.main.earn.dialog;

import android.animation.Animator;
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
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.bytedance.sdk.openadsdk.TTImage;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.host.model.earn.FuliBallDialogDataModel;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FuliCoinBallDialogFragment extends BaseDialogFragment implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private TextView doA;
    private TextView doB;
    private View doC;
    private TextView doD;
    private com.ximalaya.ting.android.host.util.e doE;
    private LottieAnimationView doF;
    private com.ximalaya.ting.android.host.c.a.c doG;
    private TextView don;
    private ImageView doo;
    private ViewGroup doq;
    private TextView dor;
    private ImageView dos;
    private FrameLayout dot;
    private FuliBallDialogDataModel dov;
    private ImageView dow;
    private LinearLayout doy;
    private TextView doz;
    private boolean bGV = false;
    private com.ximalaya.ting.android.host.model.ad.e dou = null;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("FuliCoinBallDialogFragment.java", FuliCoinBallDialogFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 117);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogFragment", "android.view.View", "view", "", "void"), 765);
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
        int i = com.ximalaya.ting.android.a.a.h.main_fra_dialog_fuli_coin_ball;
        View view = (View) com.ximalaya.a.c.Hm().a(new r(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.doC = view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_close);
        this.don = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_coin_number);
        this.doy = (LinearLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_layout_coin_number);
        this.doB = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_close_countdown_time);
        this.doz = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_earn_listen_time);
        this.doA = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_coin_earn_more);
        this.doo = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_coin_icon);
        this.doD = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_my_balance_exchange);
        this.doF = (LottieAnimationView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_lottie_bottom_ad_anim);
        this.doq = (ViewGroup) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ad_listen_earn_dialog_bottom_content);
        this.dor = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ad_title);
        this.dos = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ad_image);
        this.dot = (FrameLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ad_video_layout);
        this.dow = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_ad_tag);
        if (this.dou != null) {
            this.doq.setVisibility(0);
        } else {
            this.doq.setVisibility(8);
        }
        this.doC.setAlpha(0.4f);
        this.doC.setVisibility(8);
        this.doB.setVisibility(0);
        this.doC.setOnClickListener(new AnonymousClass1());
        AutoTraceHelper.a(this.doC, "default", "");
        if (!TextUtils.isEmpty(this.dov.awardDesc)) {
            this.don.setText(this.dov.awardDesc);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(this.dov.awardType == 1 ? "恭喜再获得" : "恭喜获得");
            sb.append(this.dov.amount);
            sb.append("金币");
            this.don.setText(sb.toString());
        }
        String str = this.dov.myCoinBalance + "";
        String strNr = nr(str);
        SpannableString spannableString = new SpannableString(strNr + "≈" + new BigDecimal(str).divide(new BigDecimal("10000"), 2, RoundingMode.HALF_UP).toString() + "元");
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#66ffffff")), 0, strNr.length(), 33);
        this.doD.setText(spannableString);
        if (this.dov.awardType == 1) {
            ViewGroup.LayoutParams layoutParams = this.doo.getLayoutParams();
            if (layoutParams != null && (this.doy.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
                layoutParams.height = com.ximalaya.ting.android.framework.g.b.d(eY(), 128.0f);
                layoutParams.width = com.ximalaya.ting.android.framework.g.b.d(eY(), 146.0f);
                this.doo.setLayoutParams(layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.doy.getLayoutParams();
                layoutParams2.topMargin = com.ximalaya.ting.android.framework.g.b.d(eY(), 80.0f);
                this.doy.setLayoutParams(layoutParams2);
            }
            this.doo.setImageResource(com.ximalaya.ting.android.a.a.e.main_listen_award_dialog_top_double);
        } else {
            int i2 = this.dov.ballType;
            if (i2 == 1) {
                this.doz.setVisibility(0);
                this.doz.setText(this.dov.awardSubTile);
            } else if (i2 == 3 || i2 == 6) {
                this.doA.setVisibility(0);
                this.doA.setOnClickListener(this);
                AutoTraceHelper.a(this.doA, "default", "");
            }
        }
        Ak();
        if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            this.doF.a(new Animator.AnimatorListener() { // from class: com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogFragment.2
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    com.ximalaya.ting.android.host.c.e.log("广告边框--动画--onAnimationStart");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    com.ximalaya.ting.android.host.c.e.log("广告边框--动画--onAnimationEnd");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    com.ximalaya.ting.android.host.c.e.log("广告边框--动画--onAnimationCancel");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                    com.ximalaya.ting.android.host.c.e.log("广告边框--动画--onAnimationRepeat");
                }
            });
        }
        awT();
        awQ();
        return view;
    }

    static final View a(FuliCoinBallDialogFragment fuliCoinBallDialogFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("FuliCoinBallDialogFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogFragment$1", "android.view.View", "view", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_9);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            FuliCoinBallDialogFragment.this.awV();
            FuliCoinBallDialogFragment.this.dismissAllowingStateLoss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new p(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void awQ() {
        if (this.dov.awardType == 1) {
            int i = this.dov.ballType;
            if (i != 6) {
                switch (i) {
                    case 3:
                        new com.ximalaya.ting.android.xmtrace.g.j().nl(10034).mO("dialogView").bj("coincount", this.dov.amount + "").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).bj("dialogType", "doubleAward").ath();
                        break;
                    case 4:
                        new com.ximalaya.ting.android.xmtrace.g.j().nl(10135).mO("dialogView").bj("coincount", this.dov.amount + "").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).bj("dialogType", "doubleSignAward").ath();
                        break;
                }
            }
            new com.ximalaya.ting.android.xmtrace.g.j().nl(12462).mO("dialogView").bj("coinCount", "" + this.dov.amount).bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).ath();
            return;
        }
        switch (this.dov.ballType) {
            case 1:
                boolean z = false;
                if (this.dov.fulliCoinRewardReqModel != null && this.dov.fulliCoinRewardReqModel.ballAward != null) {
                    z = this.dov.fulliCoinRewardReqModel.ballAward.isAdListeLimitFinish;
                }
                new com.ximalaya.ting.android.xmtrace.g.j().nl(10037).mO("dialogView").bj("coincount", this.dov.amount + "").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).bj("dialogType", "listenAward").bj("dialogSeq", z ? "2" : "1").ath();
                break;
            case 2:
                new com.ximalaya.ting.android.xmtrace.g.j().nl(10044).mO("dialogView").bj("coincount", this.dov.amount + "").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).bj("dialogType", "getAward").ath();
                break;
            case 3:
                new com.ximalaya.ting.android.xmtrace.g.j().nl(10030).mO("dialogView").bj("coincount", this.dov.amount + "").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).bj("dialogType", "LuckAward").ath();
                break;
            case 5:
                new com.ximalaya.ting.android.xmtrace.g.j().nl(10739).mO("dialogView").bj("coincount", this.dov.amount + "").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).bj("dialogType", "commonAdPopup").ath();
                break;
            case 6:
                new com.ximalaya.ting.android.xmtrace.g.j().nl(12461).mO("dialogView").bj("coinCount", "" + this.dov.amount).bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).ath();
                break;
            case 7:
                new com.ximalaya.ting.android.xmtrace.g.j().nl(11698).mO("dialogView").bj(com.ximalaya.ting.android.host.xdcs.a.b.AB_TEST, "testA").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).bj("coincount", this.dov.amount + "").ath();
                break;
            case 8:
                new com.ximalaya.ting.android.xmtrace.g.j().nl(12407).mO("dialogView").bj("dialogTitle", "金币奖励").bj("coinCount", this.dov.amount + "").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).ath();
                break;
        }
    }

    private void awU() {
        int i = this.dov.ballType;
        if (i != 6) {
            switch (i) {
                case 3:
                    new com.ximalaya.ting.android.xmtrace.g.j().nl(10031).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "金币翻倍").bj("dialogType", "LuckAward").ath();
                    break;
            }
        } else {
            com.ximalaya.ting.android.xmtrace.g.j jVarBj = new com.ximalaya.ting.android.xmtrace.g.j().nl(12464).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "金币翻倍");
            StringBuilder sb = new StringBuilder();
            sb.append("");
            FuliBallDialogDataModel fuliBallDialogDataModel = this.dov;
            sb.append(fuliBallDialogDataModel != null ? fuliBallDialogDataModel.amount : 0);
            jVarBj.bj("coinCount", sb.toString()).bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).ath();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void awV() {
        boolean z = false;
        z = false;
        if (this.dov.awardType == 1) {
            int i = this.dov.ballType;
            if (i != 6) {
                switch (i) {
                    case 3:
                        new com.ximalaya.ting.android.xmtrace.g.j().nl(10035).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "关闭").bj("dialogType", "doubleAward").ath();
                        break;
                    case 4:
                        new com.ximalaya.ting.android.xmtrace.g.j().nl(10136).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "关闭").bj("dialogType", "doubleSignAward").ath();
                        break;
                }
            }
            com.ximalaya.ting.android.xmtrace.g.j jVarBj = new com.ximalaya.ting.android.xmtrace.g.j().nl(12465).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "关闭");
            StringBuilder sb = new StringBuilder();
            sb.append("");
            FuliBallDialogDataModel fuliBallDialogDataModel = this.dov;
            sb.append(fuliBallDialogDataModel != null ? fuliBallDialogDataModel.amount : 0);
            jVarBj.bj("coinCount", sb.toString()).bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).ath();
            return;
        }
        switch (this.dov.ballType) {
            case 1:
                if (this.dov.fulliCoinRewardReqModel != null && this.dov.fulliCoinRewardReqModel.ballAward != null) {
                    z = this.dov.fulliCoinRewardReqModel.ballAward.isAdListeLimitFinish;
                }
                new com.ximalaya.ting.android.xmtrace.g.j().nl(10038).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "关闭").bj("dialogType", "listenAward").bj("dialogSeq", z ? "2" : "1").ath();
                break;
            case 2:
                new com.ximalaya.ting.android.xmtrace.g.j().nl(10045).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "关闭").bj("dialogType", "getAward").ath();
                break;
            case 3:
                new com.ximalaya.ting.android.xmtrace.g.j().nl(10032).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "关闭").bj("dialogType", "LuckAward").ath();
                break;
            case 5:
                new com.ximalaya.ting.android.xmtrace.g.j().nl(10740).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "关闭").bj("dialogType", "commonAdPopup").ath();
                break;
            case 6:
                com.ximalaya.ting.android.xmtrace.g.j jVarBj2 = new com.ximalaya.ting.android.xmtrace.g.j().nl(12463).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "关闭");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("");
                FuliBallDialogDataModel fuliBallDialogDataModel2 = this.dov;
                sb2.append(fuliBallDialogDataModel2 != null ? fuliBallDialogDataModel2.amount : 0);
                jVarBj2.bj("coinCount", sb2.toString()).bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).ath();
                break;
            case 7:
                new com.ximalaya.ting.android.xmtrace.g.j().nl(11700).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "close").bj(com.ximalaya.ting.android.host.xdcs.a.b.AB_TEST, "testA").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).bj("coincount", "" + this.dov.amount).ath();
                break;
            case 8:
                new com.ximalaya.ting.android.xmtrace.g.j().nl(12408).mO("dialogClick").bj("dialogTitle", "金币奖励").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "关闭").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, awS()).ath();
                break;
        }
    }

    private String awS() {
        if (this.doF == null) {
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
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogFragment.3
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return (FuliCoinBallDialogFragment.this.doC == null || FuliCoinBallDialogFragment.this.doC.getVisibility() != 0) && i == 4;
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

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        com.ximalaya.ting.android.host.c.e.log("领金币弹框===onResume===");
        if (this.doF == null || this.doq.getVisibility() != 0) {
            return;
        }
        this.doF.rm();
    }

    @Override // android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        LottieAnimationView lottieAnimationView = this.doF;
        if (lottieAnimationView != null) {
            lottieAnimationView.ro();
        }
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
            this.doF.rm();
            this.dor.setText(tTFeedAd.getDescription());
            this.doq.setOnClickListener(null);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.doq);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(this.doq);
            tTFeedAd.registerViewForInteraction(this.doq, arrayList, arrayList2, com.ximalaya.ting.android.host.manager.c.p.Tc().b(this.dou.getAdvertis(), this.dov.adPositionName));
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
        this.doq.setOnClickListener(new AnonymousClass4(advertis));
        com.ximalaya.ting.android.framework.c.h.bZ(eY()).a(this.dos, advertis.getImageUrl(), -1);
        this.dot.setVisibility(8);
        if (this.dov != null) {
            com.ximalaya.ting.android.host.manager.c.a.a(MainApplication.getMyApplicationContext(), advertis, "tingShow", this.dov.adPositionName);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogFragment$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ Advertis bUr;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("FuliCoinBallDialogFragment.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogFragment$4", "android.view.View", "view", "", "void"), 680);
        }

        AnonymousClass4(Advertis advertis) {
            this.bUr = advertis;
        }

        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            com.ximalaya.ting.android.host.manager.c.a.a(MainApplication.getMyApplicationContext(), anonymousClass4.bUr, FuliCoinBallDialogFragment.this.dov.adPositionName);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new q(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void Ak() {
        if (this.doE == null) {
            this.doE = new com.ximalaya.ting.android.host.util.e(4000L, 1000L) { // from class: com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogFragment.5
                @Override // com.ximalaya.ting.android.host.util.e
                public void onTick(long j) {
                    FuliCoinBallDialogFragment.this.doB.setText((j / 1000) + "");
                }

                @Override // com.ximalaya.ting.android.host.util.e
                public void onFinish() {
                    FuliCoinBallDialogFragment.this.doB.setVisibility(8);
                    FuliCoinBallDialogFragment.this.doC.setVisibility(0);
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

    public void b(com.ximalaya.ting.android.host.model.ad.e eVar) {
        this.dou = eVar;
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, android.support.v4.app.DialogFragment
    public void dismiss() {
        super.dismiss();
    }

    public void c(com.ximalaya.ting.android.host.c.a.c cVar) {
        this.doG = cVar;
    }

    static final void a(FuliCoinBallDialogFragment fuliCoinBallDialogFragment, View view, org.a.a.a aVar) {
        if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
            fuliCoinBallDialogFragment.awU();
            if (view.getId() == com.ximalaya.ting.android.a.a.f.main_tv_coin_earn_more) {
                com.ximalaya.ting.android.host.c.n.Ry().a(fuliCoinBallDialogFragment.dov.fulliCoinRewardReqModel, fuliCoinBallDialogFragment.dov.awardReceiveId, fuliCoinBallDialogFragment.doG, 6 == fuliCoinBallDialogFragment.dov.ballType ? "toutiao_feed_award_video" : "toutiaoGoldAwardVideo");
                fuliCoinBallDialogFragment.dismissAllowingStateLoss();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new s(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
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
