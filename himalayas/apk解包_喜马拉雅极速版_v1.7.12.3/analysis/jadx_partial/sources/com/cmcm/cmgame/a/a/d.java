package com.cmcm.cmgame.a.a;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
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
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private ImageView aKc;
    private ViewGroup aMs;
    private TTAdNative aMt;
    private AdSlot aMu;
    private TTAdNative.NativeAdListener aMv;
    private TTAdNative.InteractionAdListener aMw;
    private Button aMx;
    private TextView aMy;
    private Button aMz;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f2544b;
    private String f;
    private ImageView l;
    private TextView m;
    private String s;
    private String t;
    private boolean e = false;
    private List<String> g = new ArrayList();
    private int n = 0;
    private boolean o = false;
    private List<TTNativeAd> r = new ArrayList();

    static /* synthetic */ int e(d dVar) {
        int i = dVar.n;
        dVar.n = i + 1;
        return i;
    }

    public d(ViewGroup viewGroup) {
        this.aMs = viewGroup;
        Log.d("gamesdk_InterAD", "mGameName - " + this.s);
        d();
        e();
    }

    public void a(String str, String str2, String str3) {
        this.f = str;
        this.s = str2;
        this.t = str3;
        g();
    }

    private boolean c() {
        List<String> list = this.g;
        return (list == null || list.isEmpty()) ? false : true;
    }

    private void d() {
        if (this.g.isEmpty()) {
            this.g.add("key_ad_tt");
            Log.d("gamesdk_InterAD", "initAdPriority default ad：key_ad_tt");
        }
    }

    private void e() {
        this.f2544b = (ImageView) this.aMs.findViewById(l.d.image_view_ad);
        this.l = (ImageView) this.aMs.findViewById(l.d.icon_ad);
        this.aMy = (TextView) this.aMs.findViewById(l.d.ad_title);
        this.m = (TextView) this.aMs.findViewById(l.d.text_ad);
        this.aMx = (Button) this.aMs.findViewById(l.d.button_ad_download);
        this.aMz = (Button) this.aMs.findViewById(l.d.button_ad_detail);
        this.aKc = (ImageView) this.aMs.findViewById(l.d.old_interaction_ad_logo);
        ((RelativeLayout) this.aMs.findViewById(l.d.close_button_area)).setOnClickListener(new AnonymousClass1());
        f();
    }

    /* JADX INFO: renamed from: com.cmcm.cmgame.a.a.d$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("H5GameInteractionAD.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.cmcm.cmgame.a.a.d$1", "android.view.View", "arg0", "", "void"), 106);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (d.this.aMs != null) {
                d.this.aMs.setVisibility(4);
                d.this.i();
                TTAdNative.InteractionAdListener unused = d.this.aMw;
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void f() {
        double dB = o.b(m.a());
        Double.isNaN(dB);
        int i = (int) (dB * 0.527d);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f2544b.getLayoutParams();
        layoutParams.height = i;
        this.f2544b.setLayoutParams(layoutParams);
        int iA = (int) (i - o.a(m.a(), 30.0f));
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.aKc.getLayoutParams();
        layoutParams2.topMargin = iA;
        this.aKc.setLayoutParams(layoutParams2);
    }

    private void g() {
        this.r.clear();
        this.aMu = null;
        h();
    }

    private void h() {
        if (this.f.isEmpty()) {
            return;
        }
        if (this.aMt == null || this.aMu == null) {
            try {
                this.aMt = TTAdSdk.getAdManager().createAdNative(m.a());
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.aMu = new AdSlot.Builder().setCodeId(this.f).setSupportDeepLink(true).setNativeAdType(2).setImageAcceptedSize(720, 380).setRewardName("金币").setRewardAmount(3).setAdCount(1).setUserID("user123").build();
            Log.d("gamesdk_InterAD", "initAd mTTPosId: " + this.f);
        }
        this.aMv = new TTAdNative.NativeAdListener() { // from class: com.cmcm.cmgame.a.a.d.2
            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeAdListener, com.bytedance.sdk.openadsdk.a.b
            public void onError(int i, String str) {
                Log.d("gamesdk_InterAD", "onError: " + str);
                if (d.this.n >= 4) {
                    d.this.e = false;
                    d.this.a((byte) 21);
                } else {
                    d.e(d.this);
                    if (d.this.aMt != null) {
                        d.this.aMt.loadNativeAd(d.this.aMu, d.this.aMv);
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeAdListener
            public void onNativeAdLoad(List<TTNativeAd> list) {
                if (list == null || list.size() <= 0) {
                    d.this.e = false;
                    return;
                }
                d.this.r.addAll(list);
                Iterator it = d.this.r.iterator();
                while (it.hasNext()) {
                    Log.d("gamesdk_InterAD", "头条：onNativeAdLoad mTTPosId: " + d.this.f + " size: " + ((TTNativeAd) it.next()).getTitle());
                }
                d.this.i();
            }
        };
        TTAdNative tTAdNative = this.aMt;
        if (tTAdNative != null) {
            tTAdNative.loadNativeAd(this.aMu, this.aMv);
        }
        this.n = 0;
    }

    private void a(TTNativeAd tTNativeAd) {
        this.o = false;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f2544b);
        arrayList.add(this.aMx);
        arrayList.add(this.aMz);
        arrayList.add(this.l);
        arrayList.add(this.aMy);
        arrayList.add(this.m);
        tTNativeAd.registerViewForInteraction(this.aMs, arrayList, arrayList, new TTNativeAd.AdInteractionListener() { // from class: com.cmcm.cmgame.a.a.d.3
            @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
            public void onAdClicked(View view, TTNativeAd tTNativeAd2) {
                Log.d("gamesdk_InterAD", "onAdClicked");
                d.this.b((byte) 2, tTNativeAd2 != null ? tTNativeAd2.getTitle() : "");
                t.e(d.this.t, 5, 2);
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
            public void onAdCreativeClick(View view, TTNativeAd tTNativeAd2) {
                Log.d("gamesdk_InterAD", "onAdCreativeClick");
                d.this.b((byte) 2, tTNativeAd2 != null ? tTNativeAd2.getTitle() : "");
                t.e(d.this.t, 5, 2);
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
            public void onAdShow(TTNativeAd tTNativeAd2) {
                String title = tTNativeAd2 != null ? tTNativeAd2.getTitle() : "";
                if (!d.this.o) {
                    d.this.o = true;
                    Log.d("gamesdk_InterAD", "onAdShow mTTPosId: " + d.this.f);
                    d.this.b((byte) 1, title);
                    t.e(d.this.t, 5, 1);
                    return;
                }
                Log.d("gamesdk_InterAD", "onAdShow and not report");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(byte b2) {
        b(b2, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(byte b2, String str) {
        com.cmcm.cmgame.report.e eVar = new com.cmcm.cmgame.report.e();
        String str2 = this.s;
        eVar.a(str2, this.f, str, b2, "游戏内插屏", str2, "插屏", "今日头条");
    }

    private void b(TTNativeAd tTNativeAd) {
        if (tTNativeAd == null) {
            return;
        }
        try {
            Log.d("gamesdk_InterAD", "bindTouTiaoAd mTTPosId: " + this.f);
            if (tTNativeAd.getIcon() != null && !TextUtils.isEmpty(tTNativeAd.getIcon().getImageUrl())) {
                com.cmcm.cmgame.d.a.a(m.a(), tTNativeAd.getIcon().getImageUrl(), this.l);
            }
            if (tTNativeAd.getImageList() != null && tTNativeAd.getImageList().size() > 0 && !TextUtils.isEmpty(tTNativeAd.getImageList().get(0).getImageUrl())) {
                com.cmcm.cmgame.d.a.a(m.a(), tTNativeAd.getImageList().get(0).getImageUrl(), this.f2544b);
            }
            this.m.setText(tTNativeAd.getDescription());
            this.aMy.setText(tTNativeAd.getTitle());
            this.aKc.setImageBitmap(tTNativeAd.getAdLogo());
            if (tTNativeAd.getInteractionType() == 4) {
                this.aMx.setVisibility(0);
                this.aMz.setVisibility(8);
            } else {
                this.aMx.setVisibility(8);
                this.aMz.setVisibility(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean a(Activity activity) {
        if (c()) {
            return b(activity);
        }
        return false;
    }

    private boolean b(Activity activity) {
        this.aMs.setVisibility(this.e ? 0 : 8);
        if (!this.e) {
            a((byte) 4);
        }
        return this.e;
    }

    public boolean a() {
        ViewGroup viewGroup = this.aMs;
        if (viewGroup == null || viewGroup.getVisibility() != 0) {
            return false;
        }
        this.aMs.setVisibility(4);
        i();
        TTAdNative.InteractionAdListener interactionAdListener = this.aMw;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        try {
            if (this.r != null && this.r.size() > 0) {
                this.e = true;
                TTNativeAd tTNativeAd = this.r.get(0);
                b(tTNativeAd);
                a(tTNativeAd);
                this.r.remove(tTNativeAd);
                this.n = 0;
                return;
            }
            this.e = false;
            if (this.aMt != null && this.aMu != null && this.aMv != null) {
                this.aMt.loadNativeAd(this.aMu, this.aMv);
                this.n = 0;
            } else {
                h();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void b() {
        this.aMu = null;
        this.aMt = null;
        this.aMv = null;
        this.aMw = null;
    }
}
