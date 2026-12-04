package com.cmcm.cmgame.activity;

import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.cmcm.cmgame.l;
import com.cmcm.cmgame.utils.m;
import com.cmcm.cmgame.utils.o;
import com.cmcm.cmgame.utils.t;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2551a;
    private TTAdNative aNq;
    private ViewGroup aNr;
    private AdSlot aNs;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f2552b;
    private ImageView c;
    private TextView d;
    private TextView e;
    private ImageView f;
    private String l;
    private String m;
    private String o;
    private List<TTNativeAd> j = new ArrayList();
    private boolean p = false;
    private int g = (int) o.a(m.a(), 142.0f);
    private int h = (int) o.a(m.a(), 121.0f);

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("IndTTNativeBannerAD.java", f.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), TbsListener.ErrorCode.NEEDDOWNLOAD_5);
    }

    public void a(ViewGroup viewGroup) {
        this.aNr = viewGroup;
    }

    private void d() {
        a(this.f2551a, this.l, this.m);
    }

    public void a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            Log.d("gamesdk_ttBannerAd", "loadBannerAd codeId is empty");
            return;
        }
        Log.d("gamesdk_ttBannerAd", "loadBannerAd mNativeBannerId:" + str);
        if (this.aNs == null || !this.f2551a.equals(str)) {
            this.aNs = new AdSlot.Builder().setCodeId(str).setSupportDeepLink(true).setImageAcceptedSize(TbsListener.ErrorCode.INCR_ERROR_DETAIL, 150).setNativeAdType(1).setAdCount(1).build();
        }
        this.f2551a = str;
        this.l = str2;
        this.m = str3;
        if (this.aNq == null) {
            try {
                this.aNq = TTAdSdk.getAdManager().createAdNative(m.a());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        TTAdNative tTAdNative = this.aNq;
        if (tTAdNative == null) {
            return;
        }
        tTAdNative.loadNativeAd(this.aNs, new TTAdNative.NativeAdListener() { // from class: com.cmcm.cmgame.activity.f.1
            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeAdListener, com.bytedance.sdk.openadsdk.a.b
            public void onError(int i, String str4) {
                Log.d("gamesdk_ttBannerAd", "loadBannerAd mNativeBannerId onError code: " + i + " msg: " + str4);
                f.this.a((byte) 21);
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeAdListener
            public void onNativeAdLoad(List<TTNativeAd> list) {
                if (list.isEmpty()) {
                    return;
                }
                for (TTNativeAd tTNativeAd : list) {
                    Log.d("gamesdk_ttBannerAd", "loadBannerAd onNativeAdLoad:" + tTNativeAd.getTitle() + Constants.ACCEPT_TIME_SEPARATOR_SP + tTNativeAd.getImageMode());
                }
                f.this.j.addAll(list);
            }
        });
    }

    public void a() {
        View view = this.f2552b;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public boolean b() {
        if (this.aNr == null) {
            return false;
        }
        if (this.f2552b == null) {
            e();
        }
        this.f2552b.setVisibility(0);
        this.aNr.setVisibility(0);
        return f();
    }

    static final View a(f fVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    private void e() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.aNr.getContext());
        int i = l.e.native_banner_layout;
        this.f2552b = (View) com.ximalaya.a.c.Hm().a(new g(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), null, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i), null, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.c = (ImageView) this.f2552b.findViewById(l.d.image);
        this.d = (TextView) this.f2552b.findViewById(l.d.desc_tx);
        this.e = (TextView) this.f2552b.findViewById(l.d.desc_tx2);
        this.f = (ImageView) this.f2552b.findViewById(l.d.ad_logo);
    }

    private void a(int i) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams.width = i;
        this.c.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f.getLayoutParams();
        layoutParams2.leftMargin = (int) (i - o.a(this.f.getContext(), 15.0f));
        this.f.setLayoutParams(layoutParams2);
    }

    private boolean f() {
        if (this.j.isEmpty()) {
            d();
            return false;
        }
        try {
            this.p = false;
            TTNativeAd tTNativeAd = this.j.get(0);
            if (tTNativeAd.getImageMode() != 3) {
                a(this.h);
            } else {
                a(this.g);
            }
            com.cmcm.cmgame.d.a.a(m.a(), tTNativeAd.getImageList().get(0).getImageUrl(), this.c);
            this.f.setImageBitmap(tTNativeAd.getAdLogo());
            this.o = tTNativeAd.getTitle();
            this.d.setText(this.o);
            this.e.setText(tTNativeAd.getDescription());
            this.j.remove(0);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f2552b);
            this.aNr.removeAllViews();
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.width = (int) o.a(this.aNr.getContext(), 320.0f);
            this.aNr.addView(this.f2552b, layoutParams);
            tTNativeAd.registerViewForInteraction(this.aNr, arrayList, arrayList, new TTNativeAd.AdInteractionListener() { // from class: com.cmcm.cmgame.activity.f.2
                @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
                public void onAdClicked(View view, TTNativeAd tTNativeAd2) {
                    Log.d("gamesdk_ttBannerAd", "NativeBanner  onAdClicked");
                    f.this.a((byte) 2);
                    t.e(f.this.m, 3, 2);
                }

                @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
                public void onAdCreativeClick(View view, TTNativeAd tTNativeAd2) {
                    Log.d("gamesdk_ttBannerAd", "NativeBanner  onAdCreativeClick");
                    f.this.a((byte) 2);
                    t.e(f.this.m, 3, 2);
                }

                @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
                public void onAdShow(TTNativeAd tTNativeAd2) {
                    if (!f.this.p) {
                        f.this.p = true;
                        Log.d("gamesdk_ttBannerAd", "NativeBanner onAdShow");
                        f.this.a((byte) 1);
                        t.e(f.this.m, 3, 1);
                        return;
                    }
                    Log.d("gamesdk_ttBannerAd", "NativeBanner onAdShow and not report");
                }
            });
            d();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void c() {
        this.aNr = null;
        this.f2552b = null;
        this.e = null;
        this.d = null;
        this.j.clear();
        this.aNq = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(byte b2) {
        com.cmcm.cmgame.report.e eVar = new com.cmcm.cmgame.report.e();
        String str = this.l;
        eVar.a(str, this.f2551a, this.o, b2, "原生banner", str, "原生banner", "今日头条");
    }
}
