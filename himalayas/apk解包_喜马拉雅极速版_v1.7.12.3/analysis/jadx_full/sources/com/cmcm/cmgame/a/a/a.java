package com.cmcm.cmgame.a.a;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.cmcm.cmgame.utils.ac;
import com.cmcm.cmgame.utils.o;
import com.cmcm.cmgame.utils.t;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2538a;
    private TTAdNative aMd;
    private ViewGroup aMe;
    private Activity aMf;
    private AdSlot aMg;
    private View aMh;
    private int c;
    private int d;
    private TTNativeExpressAd.ExpressAdInteractionListener f;
    private String j;
    private String k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2539b = 3;
    private List<TTNativeExpressAd> g = new ArrayList();

    public a(Activity activity) {
        this.c = (int) o.a(activity, 142.0f);
        this.d = (int) o.a(activity, 121.0f);
        this.aMf = activity;
    }

    public void a(ViewGroup viewGroup) {
        this.aMe = viewGroup;
    }

    private void d() {
        a(this.f2538a, this.j, this.k);
    }

    public void a(String str, String str2, String str3) {
        int iXU;
        int iXV;
        if (TextUtils.isEmpty(str)) {
            Log.d("gamesdk_ExpressBanner", "loadBannerAd codeId is empty");
            return;
        }
        Log.d("gamesdk_ExpressBanner", "loadBannerAd mNativeBannerId:" + str);
        if (com.cmcm.cmgame.gamedata.c.yg() != null) {
            iXU = com.cmcm.cmgame.gamedata.c.yg().xU();
            iXV = com.cmcm.cmgame.gamedata.c.yg().xV();
        } else {
            iXU = 320;
            iXV = 0;
        }
        if (this.aMg == null || !this.f2538a.equals(str)) {
            this.aMg = new AdSlot.Builder().setCodeId(str).setExpressViewAcceptedSize(iXU, iXV).setImageAcceptedSize(640, 320).setSupportDeepLink(true).setAdCount(1).build();
        }
        this.f2538a = str;
        this.j = str2;
        this.k = str3;
        if (this.aMd == null) {
            try {
                this.aMd = TTAdSdk.getAdManager().createAdNative(this.aMf);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        TTAdNative tTAdNative = this.aMd;
        if (tTAdNative == null) {
            return;
        }
        tTAdNative.loadBannerExpressAd(this.aMg, new TTAdNative.NativeExpressAdListener() { // from class: com.cmcm.cmgame.a.a.a.1
            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener, com.bytedance.sdk.openadsdk.a.b
            public void onError(int i, String str4) {
                Log.d("gamesdk_ExpressBanner", "loadExpressBannerAd  onError - " + str4);
                a.this.a((byte) 21);
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
            public void onNativeExpressAdLoad(List<TTNativeExpressAd> list) {
                if (list.isEmpty()) {
                    return;
                }
                a.this.g.addAll(list);
                ac.a("gamesdk_ExpressBanner", "load success express banner : " + list.size());
                a.this.a(list);
                list.get(0).render();
                list.remove(0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<TTNativeExpressAd> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (this.f == null) {
            e();
        }
        TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback = new TTAdDislike.DislikeInteractionCallback() { // from class: com.cmcm.cmgame.a.a.a.2
            @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
            public void onCancel() {
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
            public void onSelected(int i, String str) {
                ac.a("gamesdk_ExpressBanner", "express banner dislike:" + str);
                a.this.aMe.removeAllViews();
            }
        };
        for (TTNativeExpressAd tTNativeExpressAd : list) {
            tTNativeExpressAd.setExpressInteractionListener(this.f);
            tTNativeExpressAd.setDislikeCallback(this.aMf, dislikeInteractionCallback);
        }
    }

    private void e() {
        this.f = new TTNativeExpressAd.ExpressAdInteractionListener() { // from class: com.cmcm.cmgame.a.a.a.3
            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onAdClicked(View view, int i) {
                a.this.a((byte) 2);
                t.e(a.this.k, 7, 2);
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onAdShow(View view, int i) {
                a.this.a((byte) 1);
                t.e(a.this.k, 7, 1);
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onRenderFail(View view, String str, int i) {
                a.this.a((byte) 40);
                ac.a("gamesdk_ExpressBanner", "express banner onRenderFail:" + i + Constants.COLON_SEPARATOR + str);
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onRenderSuccess(View view, float f, float f2) {
                a.this.aMh = view;
                if (a.this.f2539b == 2) {
                    a aVar = a.this;
                    aVar.a(aVar.aMf);
                }
            }
        };
    }

    public void a() {
        ViewGroup viewGroup = this.aMe;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
            this.f2539b = 3;
        }
    }

    public boolean b() {
        if (this.aMe == null) {
            return false;
        }
        return a(this.aMf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(Activity activity) {
        ViewGroup viewGroup = this.aMe;
        if (viewGroup == null) {
            this.f2539b = 3;
            return false;
        }
        if (this.aMh == null) {
            this.f2539b = 2;
            d();
            return false;
        }
        try {
            this.f2539b = 1;
            viewGroup.removeAllViews();
            this.aMe.addView(this.aMh);
            this.aMe.setVisibility(0);
            d();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void c() {
        this.aMf = null;
        this.g.clear();
        this.f = null;
        this.aMd = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(byte b2) {
        com.cmcm.cmgame.report.e eVar = new com.cmcm.cmgame.report.e();
        String str = this.j;
        eVar.a(str, this.f2538a, "", b2, "模板banner", str, "模板banner", "今日头条");
    }
}
