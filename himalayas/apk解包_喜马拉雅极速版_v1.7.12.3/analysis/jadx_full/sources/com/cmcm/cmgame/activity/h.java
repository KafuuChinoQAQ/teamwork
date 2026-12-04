package com.cmcm.cmgame.activity;

import android.os.CountDownTimer;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.cmcm.cmgame.l;
import com.cmcm.cmgame.utils.m;
import com.cmcm.cmgame.utils.t;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class h {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2553a;
    private List<TTNativeAd> aFP = new ArrayList();
    private ViewGroup aIZ;
    private TextView aML;
    private LinearLayout aNu;
    private TTAdNative aNv;
    private AdSlot aNw;
    private CountDownTimer aNx;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f2554b;
    private FrameLayout c;
    private ImageView e;
    private TextView f;
    private TextView g;
    private ImageView i;
    private String m;
    private String n;
    private String p;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("LoadingTTNativeAD.java", h.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 155);
    }

    public h(String str) {
        this.f2553a = str;
    }

    public void a(ViewGroup viewGroup, String str, String str2) {
        Log.d("gamesdk_ttNativeAd", "loadAndShowAd mCodeId:" + this.f2553a);
        this.aIZ = viewGroup;
        this.m = str;
        this.n = str2;
        a(true);
    }

    public void a() {
        a(false);
    }

    public void a(final boolean z) {
        Log.d("gamesdk_ttNativeAd", "loadNativeAd mCodeId:" + this.f2553a);
        if (this.aNw == null) {
            this.aNw = new AdSlot.Builder().setCodeId(this.f2553a).setSupportDeepLink(true).setImageAcceptedSize(720, 380).setNativeAdType(2).setAdCount(1).setUserID("user123").build();
        }
        if (this.aNv == null) {
            try {
                this.aNv = TTAdSdk.getAdManager().createAdNative(m.a());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        TTAdNative tTAdNative = this.aNv;
        if (tTAdNative == null) {
            return;
        }
        tTAdNative.loadNativeAd(this.aNw, new TTAdNative.NativeAdListener() { // from class: com.cmcm.cmgame.activity.h.1
            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeAdListener, com.bytedance.sdk.openadsdk.a.b
            public void onError(int i, String str) {
                Log.d("gamesdk_ttNativeAd", "loadNativeAd onError code: " + i + " onError: " + str);
                h.this.a((byte) 21);
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeAdListener
            public void onNativeAdLoad(List<TTNativeAd> list) {
                if (list.isEmpty()) {
                    return;
                }
                for (TTNativeAd tTNativeAd : list) {
                    Log.d("gamesdk_ttNativeAd", "loadNativeAd onNativeAdLoad title:" + tTNativeAd.getTitle() + " imageMode: " + tTNativeAd.getImageMode());
                }
                h.this.aFP.addAll(list);
                if (z) {
                    h hVar = h.this;
                    hVar.b(hVar.aIZ, h.this.m, h.this.n);
                }
            }
        });
    }

    public void b() {
        if (this.f2554b != null) {
            Log.d("gamesdk_ttNativeAd", "dismissAd");
            this.f2554b.setVisibility(8);
            this.aIZ.setVisibility(8);
            this.aIZ.removeView(this.f2554b);
            this.i = null;
            this.c = null;
            this.aNu = null;
            this.e = null;
            this.f = null;
            this.g = null;
            this.aML = null;
            this.aIZ = null;
            this.f2554b = null;
        }
        CountDownTimer countDownTimer = this.aNx;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.aNx = null;
        }
    }

    public boolean b(ViewGroup viewGroup, String str, String str2) {
        this.aIZ = viewGroup;
        this.m = str;
        this.n = str2;
        if (this.f2554b == null) {
            c();
        }
        return d();
    }

    static final View a(h hVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    private void c() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.aIZ.getContext());
        int i = l.e.cmgame_sdk_loading_interaction_ad_layout;
        this.f2554b = (View) com.ximalaya.a.c.Hm().a(new i(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), null, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i), null, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.c = (FrameLayout) this.f2554b.findViewById(l.d.ad_image_lay);
        this.aNu = (LinearLayout) this.f2554b.findViewById(l.d.ad_title_lay);
        this.e = (ImageView) this.f2554b.findViewById(l.d.image_view_ad);
        this.f = (TextView) this.f2554b.findViewById(l.d.ad_title);
        this.g = (TextView) this.f2554b.findViewById(l.d.ad_desc);
        this.aML = (TextView) this.f2554b.findViewById(l.d.auto_close_tip);
        this.i = (ImageView) this.f2554b.findViewById(l.d.ad_logo);
    }

    private boolean d() {
        if (this.aFP.isEmpty()) {
            Log.d("gamesdk_ttNativeAd", "bindAd ad is empty");
            a();
            this.f2554b.setVisibility(8);
            this.aIZ.setVisibility(8);
            return false;
        }
        try {
            Log.d("gamesdk_ttNativeAd", "bindAd showAd");
            e();
            TTNativeAd tTNativeAd = this.aFP.get(0);
            com.cmcm.cmgame.d.a.a(m.a(), tTNativeAd.getImageList().get(0).getImageUrl(), this.e);
            this.p = tTNativeAd.getTitle();
            this.f.setText("[" + this.p + "]");
            this.g.setText(tTNativeAd.getDescription());
            this.i.setImageBitmap(tTNativeAd.getAdLogo());
            this.aFP.remove(0);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.c);
            arrayList.add(this.aNu);
            this.f2554b.setVisibility(0);
            this.aIZ.removeView(this.f2554b);
            this.aIZ.addView(this.f2554b);
            this.aIZ.setVisibility(0);
            tTNativeAd.registerViewForInteraction(this.aIZ, arrayList, arrayList, new TTNativeAd.AdInteractionListener() { // from class: com.cmcm.cmgame.activity.h.2
                @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
                public void onAdClicked(View view, TTNativeAd tTNativeAd2) {
                    Log.d("gamesdk_ttNativeAd", "bindAd onAdClicked");
                    h.this.a((byte) 2);
                    t.e(h.this.n, 6, 2);
                }

                @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
                public void onAdCreativeClick(View view, TTNativeAd tTNativeAd2) {
                    Log.d("gamesdk_ttNativeAd", "bindAd onAdCreativeClick");
                    h.this.a((byte) 2);
                    t.e(h.this.n, 6, 2);
                }

                @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
                public void onAdShow(TTNativeAd tTNativeAd2) {
                    Log.d("gamesdk_ttNativeAd", "bindAd onAdShow");
                    h.this.a((byte) 1);
                    t.e(h.this.n, 6, 1);
                }
            });
            a();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private void e() {
        if (this.aNx == null) {
            this.aNx = new CountDownTimer(t.a(this.m, "loading_ad_countdown_time", 5) * 1000, 500L) { // from class: com.cmcm.cmgame.activity.h.3
                @Override // android.os.CountDownTimer
                public void onTick(long j) {
                    h.this.aML.setText(m.a().getString(l.g.business_interstitial_countdown_pattern, Integer.valueOf(((int) (j / 1000)) + 1)));
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    Log.d("gamesdk_ttNativeAd", "startCountDown onFinish");
                    h.this.f2554b.setVisibility(8);
                    h.this.aIZ.setVisibility(8);
                    h.this.aIZ.removeView(h.this.f2554b);
                }
            };
        }
        this.aNx.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(byte b2) {
        new com.cmcm.cmgame.report.e().a(this.m, this.f2553a, this.p, b2, "开屏大卡", "开屏大卡", "大卡", "今日头条");
    }
}
