package com.ximalaya.ting.android.host.manager.c;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdConfig;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class p {
    private int bXJ;
    private final Set<Integer> bXK;
    private boolean isNewUser;
    private boolean isRequesting;

    public interface b {
        void Qr();
    }

    public interface c extends b {
        void RA();
    }

    static /* synthetic */ int a(p pVar) {
        int i = pVar.bXJ;
        pVar.bXJ = i + 1;
        return i;
    }

    private p() {
        this.isNewUser = false;
        this.isRequesting = false;
        this.bXK = new HashSet();
    }

    private static class a {
        private static p bXQ = new p();
    }

    public static p Tc() {
        return a.bXQ;
    }

    public void init(Context context) {
        com.ximalaya.ting.android.host.util.k.log("CSJAdManager init");
        String string = com.ximalaya.ting.android.opensdk.util.m.fr(context).getString("key_user_trait");
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.optInt("ret") == 0) {
                    com.ximalaya.ting.android.host.model.v.f fVar = new com.ximalaya.ting.android.host.model.v.f();
                    fVar.setAgeRange(jSONObject.optString("ageRange"));
                    fVar.setGender(jSONObject.optInt("gender"));
                    fVar.setIsNewUser(jSONObject.optBoolean(com.ximalaya.ting.android.host.xdcs.a.b.IS_NEW_USER));
                    this.isNewUser = fVar.isIsNewUser();
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        com.ximalaya.ting.android.host.util.k.log("CSJAdManager init  1");
        TTAdConfig.Builder builderSupportMultiProcess = new TTAdConfig.Builder().appId("5029027").useTextureView(true).appName("喜马拉雅极速版_android").titleBarTheme(1).allowShowNotify(true).allowShowPageWhenScreenLock(false).debug(com.ximalaya.ting.android.opensdk.a.b.isDebug).directDownloadNetworkType(4, 1).supportMultiProcess(false);
        com.ximalaya.ting.android.host.util.k.log("CSJAdManager init  2");
        TTAdSdk.init(context, builderSupportMultiProcess.build());
        com.ximalaya.ting.android.host.util.k.log("CSJAdManager init  3");
        dh(context);
        com.ximalaya.ting.android.host.util.k.log("CSJAdManager init  4");
        com.ximalaya.ting.android.host.manager.a.c.SH().a(new com.ximalaya.ting.android.host.b.i() { // from class: com.ximalaya.ting.android.host.manager.c.p.1
            @Override // com.ximalaya.ting.android.host.b.i
            public void a(LoginInfoModelNew loginInfoModelNew) {
            }

            @Override // com.ximalaya.ting.android.host.b.i
            public void a(LoginInfoModelNew loginInfoModelNew, LoginInfoModelNew loginInfoModelNew2) {
            }

            @Override // com.ximalaya.ting.android.host.b.i
            public void b(LoginInfoModelNew loginInfoModelNew) {
                p.this.i(MainApplication.getMyApplicationContext(), false);
            }
        });
    }

    private static String Td() {
        return new SimpleDateFormat("yyyy:MM:dd", Locale.getDefault()).format(Long.valueOf(System.currentTimeMillis()));
    }

    public void dh(Context context) {
        i(context, true);
    }

    public void i(final Context context, boolean z) {
        String string = com.ximalaya.ting.android.opensdk.util.m.fr(context).getString("update_trait_time");
        final String strTd = Td();
        if ((strTd.equals(string) && z) || this.isRequesting) {
            return;
        }
        this.isRequesting = true;
        CommonRequestM.queryTrait(new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.v.f>() { // from class: com.ximalaya.ting.android.host.manager.c.p.2
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(com.ximalaya.ting.android.host.model.v.f fVar) {
                p.this.isRequesting = false;
                com.ximalaya.ting.android.opensdk.util.m.fr(context).av("update_trait_time", strTd);
                if (fVar != null) {
                    p.this.isNewUser = fVar.isIsNewUser();
                    com.ximalaya.ting.android.opensdk.util.m.fr(context).av("key_user_trait", fVar.getResultStr());
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                p.this.isRequesting = false;
                p.a(p.this);
                if (p.this.bXJ > 3) {
                    p.this.bXJ = 0;
                    com.ximalaya.ting.android.opensdk.util.m.fr(context).av("update_trait_time", strTd);
                }
            }
        });
    }

    public TTNativeAd.AdInteractionListener b(Advertis advertis, String str) {
        return a(advertis, str, null);
    }

    public TTNativeAd.AdInteractionListener a(final Advertis advertis, final String str, final View.OnClickListener onClickListener) {
        return new TTNativeAd.AdInteractionListener() { // from class: com.ximalaya.ting.android.host.manager.c.p.3
            @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
            public void onAdClicked(View view, TTNativeAd tTNativeAd) {
                View.OnClickListener onClickListener2 = onClickListener;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view);
                }
                com.ximalaya.ting.android.xmutil.d.log("CSJAdManager : NativeAdInteractionListener onAdClick positionName " + str);
                if (advertis != null) {
                    com.ximalaya.ting.android.host.manager.c.a.c(MainApplication.getMyApplicationContext(), advertis, com.ximalaya.ting.android.host.model.ad.d.newBuilder("tingClick", str).ignoreTarget(true).build());
                } else {
                    CommonRequestM.statOnlineAd(new com.ximalaya.ting.android.host.model.ad.c(str, com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
            public void onAdCreativeClick(View view, TTNativeAd tTNativeAd) {
                View.OnClickListener onClickListener2 = onClickListener;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view);
                }
                if (advertis != null) {
                    com.ximalaya.ting.android.xmutil.d.log("CSJAdManager : NativeAdInteractionListener onAdCreativeClick positionName " + str);
                    com.ximalaya.ting.android.host.manager.c.a.c(MainApplication.getMyApplicationContext(), advertis, com.ximalaya.ting.android.host.model.ad.d.newBuilder("tingClick", str).ignoreTarget(true).build());
                    return;
                }
                CommonRequestM.statOnlineAd(new com.ximalaya.ting.android.host.model.ad.c(str, com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK));
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
            public void onAdShow(TTNativeAd tTNativeAd) {
                com.ximalaya.ting.android.xmutil.d.log("CSJAdManager : NativeAdInteractionListener onAdShow positionName " + str);
                if (tTNativeAd != null) {
                    if (p.this.bXK.contains(Integer.valueOf(tTNativeAd.hashCode()))) {
                        return;
                    } else {
                        p.this.bXK.add(Integer.valueOf(tTNativeAd.hashCode()));
                    }
                }
                if (advertis != null) {
                    com.ximalaya.ting.android.host.manager.c.a.a(MainApplication.getMyApplicationContext(), advertis, "tingShow", str);
                } else {
                    CommonRequestM.statOnlineAd(new com.ximalaya.ting.android.host.model.ad.c(str, com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW));
                }
            }
        };
    }

    public void a(final Activity activity, final String str, JSONObject jSONObject, final b bVar, final String str2) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.ximalaya.ting.android.xmutil.d.log("CSJAdManager : mediaExtra " + jSONObject.toString());
        boolean zIsPlaying = com.ximalaya.ting.android.opensdk.player.a.eS(activity).isPlaying();
        new com.ximalaya.ting.android.xmtrace.g.j().nl(10144).mO("videoPlaying").bj("isTrackPlayed", zIsPlaying + "").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, str).ath();
        com.ximalaya.ting.android.host.manager.c.b.n(str2, Advertis.AD_SOURCE_CSJ);
        AdSlot adSlotBuild = new AdSlot.Builder().setCodeId(str).setSupportDeepLink(true).setImageAcceptedSize(com.ximalaya.ting.android.framework.g.b.cm(MainApplication.getMyApplicationContext()), com.ximalaya.ting.android.framework.g.b.cn(MainApplication.getMyApplicationContext())).setUserID(com.ximalaya.ting.android.host.manager.a.c.getUid() + "").setOrientation(1).setMediaExtra(jSONObject.toString()).build();
        com.ximalaya.ting.android.host.model.ad.i iVarR = r.Ti().r(str2, Advertis.AD_SOURCE_CSJ);
        if (iVarR != null && (iVarR.getThirdAd() instanceof TTRewardVideoAd)) {
            a((TTRewardVideoAd) iVarR.getThirdAd(), str2, bVar, str, activity);
        } else {
            TTAdSdk.getAdManager().createAdNative(MainApplication.getMyApplicationContext()).loadRewardVideoAd(adSlotBuild, new TTAdNative.RewardVideoAdListener() { // from class: com.ximalaya.ting.android.host.manager.c.p.4
                @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
                public void onRewardVideoCached() {
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener, com.bytedance.sdk.openadsdk.a.b
                public void onError(int i, String str3) {
                    p.p(str2, Advertis.AD_SOURCE_CSJ);
                    b bVar2 = bVar;
                    if (bVar2 instanceof c) {
                        ((c) bVar2).RA();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
                public void onRewardVideoAdLoad(TTRewardVideoAd tTRewardVideoAd) {
                    if (tTRewardVideoAd == null) {
                        p.p(str2, Advertis.AD_SOURCE_CSJ);
                    } else if (com.ximalaya.ting.android.host.util.a.l.Q(activity)) {
                        p.this.a(tTRewardVideoAd, str2, bVar, str, activity);
                    } else {
                        new com.ximalaya.ting.android.host.model.ad.i().setThirdAd(tTRewardVideoAd);
                        r.Ti().a(str2, Advertis.AD_SOURCE_CSJ, p.bk(tTRewardVideoAd));
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(TTRewardVideoAd tTRewardVideoAd, final String str, final b bVar, final String str2, Activity activity) {
        tTRewardVideoAd.setRewardAdInteractionListener(new TTRewardVideoAd.RewardAdInteractionListener() { // from class: com.ximalaya.ting.android.host.manager.c.p.5
            @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
            public void onRewardVerify(boolean z, int i, String str3) {
            }

            @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
            public void onSkippedVideo() {
            }

            @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
            public void onAdShow() {
                CommonRequestM.statOnlineAd(new com.ximalaya.ting.android.host.model.ad.c(str, com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW));
                q.Tf().Tg();
            }

            @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
            public void onAdVideoBarClick() {
                CommonRequestM.statOnlineAd(new com.ximalaya.ting.android.host.model.ad.c(str, com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK));
            }

            @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
            public void onAdClose() {
                b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.Qr();
                }
                q.Tf().Th();
            }

            @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
            public void onVideoComplete() {
                new com.ximalaya.ting.android.xmtrace.g.j().nl(10048).mO("adPlayed").bj(com.ximalaya.ting.android.host.xdcs.a.b.adId, str2).ath();
            }

            @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
            public void onVideoError() {
                q.Tf().Th();
                b bVar2 = bVar;
                if (bVar2 instanceof c) {
                    ((c) bVar2).RA();
                }
            }
        });
        tTRewardVideoAd.showRewardVideoAd(activity);
        com.ximalaya.ting.android.host.manager.c.b.o(str, Advertis.AD_SOURCE_CSJ);
    }

    public static void p(String str, int i) {
        CommonRequestM.statOnlineAd(new com.ximalaya.ting.android.host.model.ad.c(str, com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_NO_AD, i));
    }

    public static List<com.ximalaya.ting.android.host.model.ad.i> bk(Object obj) {
        if (obj == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (obj instanceof List) {
            for (Object obj2 : (List) obj) {
                com.ximalaya.ting.android.host.model.ad.i iVar = new com.ximalaya.ting.android.host.model.ad.i();
                iVar.setThirdAd(obj2);
                arrayList.add(iVar);
            }
        } else {
            com.ximalaya.ting.android.host.model.ad.i iVar2 = new com.ximalaya.ting.android.host.model.ad.i();
            iVar2.setThirdAd(obj);
            arrayList.add(iVar2);
        }
        return arrayList;
    }

    public static void b(Bitmap bitmap, ImageView imageView) {
        if (bitmap == null || imageView == null) {
            return;
        }
        imageView.setImageBitmap(bitmap);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            int iD = com.ximalaya.ting.android.framework.g.b.d(imageView.getContext(), 20.0f);
            layoutParams.width = iD;
            layoutParams.height = iD;
            imageView.setLayoutParams(layoutParams);
        }
    }
}
