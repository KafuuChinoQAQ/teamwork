package com.cmcm.cmgame.a.a;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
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
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2540a;
    private TTAdNative aMd;
    private Activity aMj;
    private AdSlot aMk;
    private TTNativeExpressAd aMl;
    private int c;
    private int d;
    private TTNativeExpressAd.ExpressAdInteractionListener f;
    private String i;
    private String j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2541b = 3;
    private List<TTNativeExpressAd> g = new ArrayList();

    public b(Activity activity) {
        this.c = (int) o.a(activity, 142.0f);
        this.d = (int) o.a(activity, 121.0f);
        this.aMj = activity;
    }

    private void c() {
        a(this.f2540a, this.i, this.j);
    }

    public void a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            Log.d("gamesdk_ExpressInterac", "loadBannerAd codeId is empty");
            return;
        }
        Log.d("gamesdk_ExpressInterac", "loadBannerAd mNativeBannerId:" + str);
        float fXU = 320.0f;
        float fXV = 0.0f;
        if (com.cmcm.cmgame.gamedata.c.yf() != null) {
            fXV = com.cmcm.cmgame.gamedata.c.yf().xV();
            fXU = com.cmcm.cmgame.gamedata.c.yf().xU();
        }
        if (this.aMk == null || !this.f2540a.equals(str)) {
            this.aMk = new AdSlot.Builder().setCodeId(str).setExpressViewAcceptedSize(fXU, fXV).setImageAcceptedSize(640, 320).setSupportDeepLink(true).setAdCount(1).build();
        }
        this.f2540a = str;
        this.i = str2;
        this.j = str3;
        if (this.aMd == null) {
            try {
                this.aMd = TTAdSdk.getAdManager().createAdNative(this.aMj);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        TTAdNative tTAdNative = this.aMd;
        if (tTAdNative == null) {
            return;
        }
        tTAdNative.loadInteractionExpressAd(this.aMk, new TTAdNative.NativeExpressAdListener() { // from class: com.cmcm.cmgame.a.a.b.1
            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener, com.bytedance.sdk.openadsdk.a.b
            public void onError(int i, String str4) {
                Log.d("gamesdk_ExpressInterac", "loadExpressBannerAd  onError - " + str4);
                b.this.a((byte) 21);
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
            public void onNativeExpressAdLoad(List<TTNativeExpressAd> list) {
                if (list.isEmpty()) {
                    return;
                }
                b.this.g.addAll(list);
                ac.a("gamesdk_ExpressInterac", "load success express banner : " + list.size());
                b.this.a(list);
                b.this.aMl = list.get(0);
                b.this.aMl.render();
                list.clear();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<TTNativeExpressAd> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (this.f == null) {
            d();
        }
        TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback = new TTAdDislike.DislikeInteractionCallback() { // from class: com.cmcm.cmgame.a.a.b.2
            @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
            public void onCancel() {
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
            public void onSelected(int i, String str) {
                ac.a("gamesdk_ExpressInterac", "express banner dislike:" + str);
            }
        };
        for (TTNativeExpressAd tTNativeExpressAd : list) {
            tTNativeExpressAd.setExpressInteractionListener(this.f);
            tTNativeExpressAd.setDislikeCallback(this.aMj, dislikeInteractionCallback);
        }
    }

    private void d() {
        this.f = new TTNativeExpressAd.ExpressAdInteractionListener() { // from class: com.cmcm.cmgame.a.a.b.3
            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onAdClicked(View view, int i) {
                b.this.a((byte) 2);
                t.e(b.this.j, 8, 2);
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onAdShow(View view, int i) {
                b.this.a((byte) 1);
                t.e(b.this.j, 8, 1);
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onRenderFail(View view, String str, int i) {
                b.this.a((byte) 40);
                ac.a("gamesdk_ExpressInterac", "express banner onRenderFail:" + i + Constants.COLON_SEPARATOR + str);
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onRenderSuccess(View view, float f, float f2) {
                if (b.this.f2541b == 2) {
                    b bVar = b.this;
                    bVar.a(bVar.aMj);
                }
            }
        };
    }

    public boolean a() {
        return a(this.aMj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(Activity activity) {
        ac.a("gamesdk_ExpressInterac", "bindAd");
        TTNativeExpressAd tTNativeExpressAd = this.aMl;
        if (tTNativeExpressAd == null) {
            this.f2541b = 2;
            c();
            return false;
        }
        try {
            this.f2541b = 1;
            tTNativeExpressAd.showInteractionExpressAd(activity);
            c();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void b() {
        this.aMj = null;
        this.g.clear();
        this.f = null;
        this.aMd = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(byte b2) {
        com.cmcm.cmgame.report.e eVar = new com.cmcm.cmgame.report.e();
        String str = this.i;
        eVar.a(str, this.f2540a, "", b2, "模板插屏", str, "模板插屏", "今日头条");
    }
}
