package com.ximalaya.ting.android.host.c;

import android.app.Activity;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.tencent.smtt.utils.TbsLog;
import com.ximalaya.ting.android.encryptservice.EncryptUtil;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.earn.FuliBallDialogDataModel;
import com.ximalaya.ting.android.host.model.earn.FulliCoinRewardReqModel;
import com.ximalaya.ting.android.host.model.earn.SignInDialogDataModel;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class n {
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private static volatile n bTY;
    private static final org.a.a.a.InterfaceC0333a bsq = null;
    private boolean bTD = false;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ListenEarnCoinDialogManager.java", n.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 978);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), TbsLog.TBSLOG_CODE_SDK_SELF_MODE);
        aJs = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 1015);
        bsq = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 1062);
    }

    private n() {
    }

    public static n Ry() {
        if (bTY == null) {
            synchronized (n.class) {
                if (bTY == null) {
                    bTY = new n();
                }
            }
        }
        return bTY;
    }

    public void a(final String str, final String str2, final com.ximalaya.ting.android.host.c.a.d dVar) {
        boolean z = false;
        if (!"toutiao_feed_gold_popup".equals(str2) && !"toutiao_time_award_full_popup".equals(str2) && !"toutiao_time_award_part_popup".equals(str2) && !"toutiao_general_popup_large".equals(str2) && !"toutiao_welfare_treasure_popup".equals(str2)) {
            z = true;
        }
        if (!z) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            a(str, str2, (Advertis) null, new com.ximalaya.ting.android.host.c.a.d() { // from class: com.ximalaya.ting.android.host.c.n.1
                @Override // com.ximalaya.ting.android.host.c.a.d
                public void a(com.ximalaya.ting.android.host.model.ad.e eVar) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    new com.ximalaya.ting.android.xmtrace.g.j().nl(10049).mO("adQuery").bj("queryDuration", jCurrentTimeMillis2 + "").ath();
                    com.ximalaya.ting.android.host.c.a.d dVar2 = dVar;
                    if (dVar2 != null) {
                        dVar2.a(eVar);
                    }
                }

                @Override // com.ximalaya.ting.android.host.c.a.d
                public void v(int i, String str3) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    new com.ximalaya.ting.android.xmtrace.g.j().nl(10049).mO("adQuery").bj("queryDuration", jCurrentTimeMillis2 + "").ath();
                    com.ximalaya.ting.android.host.c.a.d dVar2 = dVar;
                    if (dVar2 != null) {
                        dVar2.v(i, str3);
                    }
                }
            });
        } else {
            com.ximalaya.ting.android.host.manager.c.b.a(str2, new com.ximalaya.ting.android.opensdk.b.c<List<Advertis>>() { // from class: com.ximalaya.ting.android.host.c.n.6
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
                public void onSuccess(List<Advertis> list) {
                    if (dVar == null) {
                        return;
                    }
                    if (list == null || list.size() == 0) {
                        dVar.v(-1, "数据错误");
                        return;
                    }
                    Advertis advertis = list.get(0);
                    if (advertis == null) {
                        dVar.v(-1, "数据错误");
                        return;
                    }
                    if (advertis.getAdtype() != 10014) {
                        if (advertis.getAdtype() == 0) {
                            dVar.a(new com.ximalaya.ting.android.host.model.ad.e(advertis));
                            return;
                        } else {
                            dVar.v(-1, "广告类型不匹配");
                            return;
                        }
                    }
                    final long jCurrentTimeMillis2 = System.currentTimeMillis();
                    n.this.a(str, str2, advertis, new com.ximalaya.ting.android.host.c.a.d() { // from class: com.ximalaya.ting.android.host.c.n.6.1
                        @Override // com.ximalaya.ting.android.host.c.a.d
                        public void a(com.ximalaya.ting.android.host.model.ad.e eVar) {
                            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                            new com.ximalaya.ting.android.xmtrace.g.j().nl(10049).mO("adQuery").bj("queryDuration", jCurrentTimeMillis3 + "").ath();
                            if (dVar != null) {
                                dVar.a(eVar);
                            }
                        }

                        @Override // com.ximalaya.ting.android.host.c.a.d
                        public void v(int i, String str3) {
                            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                            new com.ximalaya.ting.android.xmtrace.g.j().nl(10049).mO("adQuery").bj("queryDuration", jCurrentTimeMillis3 + "").ath();
                            if (dVar != null) {
                                dVar.v(i, str3);
                            }
                        }
                    });
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str3) {
                    com.ximalaya.ting.android.host.c.a.d dVar2 = dVar;
                    if (dVar2 == null) {
                        return;
                    }
                    dVar2.v(i, str3);
                }
            });
        }
    }

    @Deprecated
    public void a(final com.ximalaya.ting.android.host.c.a.d dVar) {
        AdSlot adSlotBuild = new AdSlot.Builder().setCodeId(com.ximalaya.ting.android.host.manager.c.a.b.TM().s("sub_listen_award", Advertis.AD_SOURCE_CSJ)).setSupportDeepLink(false).setImageAcceptedSize(640, 360).setAdCount(1).build();
        e.log("请求广告====start");
        TTAdSdk.getAdManager().createAdNative(BaseApplication.getMyApplicationContext()).loadFeedAd(adSlotBuild, new TTAdNative.FeedAdListener() { // from class: com.ximalaya.ting.android.host.c.n.7
            @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener, com.bytedance.sdk.openadsdk.a.b
            public void onError(int i, String str) {
                e.log("请求广告失败===code=" + i + "   " + str);
                com.ximalaya.ting.android.host.manager.c.p.p("sub_listen_award", Advertis.AD_SOURCE_CSJ);
                com.ximalaya.ting.android.host.c.a.d dVar2 = dVar;
                if (dVar2 == null) {
                    return;
                }
                dVar2.v(i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener
            public void onFeedAdLoad(List<TTFeedAd> list) {
                if (com.ximalaya.ting.android.host.util.a.l.c(list)) {
                    com.ximalaya.ting.android.host.manager.c.p.p("sub_listen_award", Advertis.AD_SOURCE_CSJ);
                }
                e.log("请求广告====成功");
                if (dVar == null) {
                    return;
                }
                if (list == null || list.size() == 0) {
                    dVar.v(-1, "数据错误");
                    return;
                }
                TTFeedAd tTFeedAd = list.get(0);
                if (tTFeedAd == null) {
                    dVar.v(-1, "数据错误");
                } else {
                    dVar.a(new com.ximalaya.ting.android.host.model.ad.e(tTFeedAd));
                }
            }
        });
    }

    public void a(String str, final String str2, final Advertis advertis, final com.ximalaya.ting.android.host.c.a.d dVar) {
        com.ximalaya.ting.android.host.manager.c.b.n(str2, Advertis.AD_SOURCE_CSJ);
        AdSlot adSlotBuild = new AdSlot.Builder().setCodeId(str).setSupportDeepLink(false).setImageAcceptedSize(780, 382).setAdCount(1).build();
        e.log("请求广告====start");
        TTAdSdk.getAdManager().createAdNative(BaseApplication.getMyApplicationContext()).loadFeedAd(adSlotBuild, new TTAdNative.FeedAdListener() { // from class: com.ximalaya.ting.android.host.c.n.8
            @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener, com.bytedance.sdk.openadsdk.a.b
            public void onError(int i, String str3) {
                e.log("请求广告失败===code=" + i + "   " + str3);
                com.ximalaya.ting.android.host.manager.c.p.p(str2, Advertis.AD_SOURCE_CSJ);
                com.ximalaya.ting.android.host.c.a.d dVar2 = dVar;
                if (dVar2 == null) {
                    return;
                }
                dVar2.v(i, str3);
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener
            public void onFeedAdLoad(List<TTFeedAd> list) {
                if (com.ximalaya.ting.android.host.util.a.l.c(list)) {
                    com.ximalaya.ting.android.host.manager.c.p.p(str2, Advertis.AD_SOURCE_CSJ);
                }
                e.log("请求广告====成功");
                if (dVar == null) {
                    return;
                }
                if (list == null || list.size() == 0) {
                    dVar.v(-1, "数据错误");
                    return;
                }
                TTFeedAd tTFeedAd = list.get(0);
                if (tTFeedAd == null) {
                    dVar.v(-1, "数据错误");
                } else {
                    com.ximalaya.ting.android.host.manager.c.b.o(str2, Advertis.AD_SOURCE_CSJ);
                    dVar.a(new com.ximalaya.ting.android.host.model.ad.e(advertis, tTFeedAd));
                }
            }
        });
    }

    public void a(final FulliCoinRewardReqModel fulliCoinRewardReqModel, final String str, final com.ximalaya.ting.android.host.c.a.c cVar, String str2) {
        Activity topActivity = BaseApplication.getTopActivity();
        if (topActivity instanceof FragmentActivity) {
            JSONObject jSONObject = new JSONObject();
            String strS = com.ximalaya.ting.android.host.manager.c.a.b.TM().s(str2, Advertis.AD_SOURCE_CSJ);
            e.log("气泡奖励----加载视频广告---");
            com.ximalaya.ting.android.host.manager.c.p.Tc().a(topActivity, strS, jSONObject, new com.ximalaya.ting.android.host.manager.c.p.b() { // from class: com.ximalaya.ting.android.host.c.n.9
                @Override // com.ximalaya.ting.android.host.manager.c.p.b
                public void Qr() {
                    e.log("气泡奖励----视频广告加载完成---");
                    n.this.a(fulliCoinRewardReqModel, str, cVar);
                }
            }, str2);
        }
    }

    public void a(final com.ximalaya.ting.android.host.c.a.c cVar) {
        Activity topActivity = BaseApplication.getTopActivity();
        if (topActivity instanceof FragmentActivity) {
            JSONObject jSONObject = new JSONObject();
            String strS = com.ximalaya.ting.android.host.manager.c.a.b.TM().s("toutiaoSighAwardVideo", Advertis.AD_SOURCE_CSJ);
            e.log("气泡奖励----加载视频广告---");
            com.ximalaya.ting.android.host.manager.c.p.Tc().a(topActivity, strS, jSONObject, new com.ximalaya.ting.android.host.manager.c.p.b() { // from class: com.ximalaya.ting.android.host.c.n.10
                @Override // com.ximalaya.ting.android.host.manager.c.p.b
                public void Qr() {
                    e.log("气泡奖励----视频广告加载完成---");
                    n.this.b(cVar);
                }
            }, "toutiaoSighAwardVideo");
        }
    }

    public void a(final FulliCoinRewardReqModel fulliCoinRewardReqModel, final com.ximalaya.ting.android.host.c.a.c cVar) {
        if (!com.ximalaya.ting.android.host.util.c.c.eB(BaseApplication.getMyApplicationContext())) {
            com.ximalaya.ting.android.framework.g.g.fz("目前网络差，请稍后操作～");
            if (cVar != null) {
                cVar.a(-2, "数据异常", null);
                return;
            }
            return;
        }
        Activity topActivity = BaseApplication.getTopActivity();
        if (topActivity instanceof FragmentActivity) {
            com.ximalaya.ting.android.host.manager.c.p.Tc().a(topActivity, "945058253", new JSONObject(), new com.ximalaya.ting.android.host.manager.c.p.c() { // from class: com.ximalaya.ting.android.host.c.n.11
                @Override // com.ximalaya.ting.android.host.manager.c.p.c
                public void RA() {
                    com.ximalaya.ting.android.host.c.a.c cVar2 = cVar;
                    if (cVar2 != null) {
                        cVar2.a(-1, "视频播放错误", null);
                    }
                }

                @Override // com.ximalaya.ting.android.host.manager.c.p.b
                public void Qr() {
                    n.this.c(fulliCoinRewardReqModel, cVar);
                }
            }, "toutiao_welfare_treasure_award_video");
        } else if (cVar != null) {
            cVar.a(-2, "数据异常", null);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.c.n$12, reason: invalid class name */
    class AnonymousClass12 implements com.ximalaya.ting.android.opensdk.b.c<String> {
        final /* synthetic */ com.ximalaya.ting.android.host.c.a.c bUc;

        AnonymousClass12(com.ximalaya.ting.android.host.c.a.c cVar) {
            this.bUc = cVar;
        }

        @Override // com.ximalaya.ting.android.opensdk.b.c
        public void onSuccess(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.d> cVar = new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.d>() { // from class: com.ximalaya.ting.android.host.c.n.12.1
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(final com.ximalaya.ting.android.host.model.earn.d dVar) {
                    if (dVar != null && dVar.isValid) {
                        final String str2 = "sub_sign_popup_large";
                        final String strS = com.ximalaya.ting.android.host.manager.c.a.b.TM().s("sub_sign_popup_large", Advertis.AD_SOURCE_CSJ);
                        n.this.a(strS, "sub_sign_popup_large", new com.ximalaya.ting.android.host.c.a.d() { // from class: com.ximalaya.ting.android.host.c.n.12.1.1
                            @Override // com.ximalaya.ting.android.host.c.a.d
                            public void a(com.ximalaya.ting.android.host.model.ad.e eVar) {
                                if (AnonymousClass12.this.bUc != null) {
                                    AnonymousClass12.this.bUc.a(-1, null);
                                }
                                FuliBallDialogDataModel fuliBallDialogDataModel = new FuliBallDialogDataModel(4, 1);
                                fuliBallDialogDataModel.amount = dVar.coin;
                                fuliBallDialogDataModel.myCoinBalance = dVar.totalCoin;
                                fuliBallDialogDataModel.adPositionName = str2;
                                fuliBallDialogDataModel.adCSJCode = strS;
                                n.this.a(fuliBallDialogDataModel, eVar, AnonymousClass12.this.bUc);
                            }

                            @Override // com.ximalaya.ting.android.host.c.a.d
                            public void v(int i, String str3) {
                                if (AnonymousClass12.this.bUc != null) {
                                    AnonymousClass12.this.bUc.a(-1, null);
                                }
                                FuliBallDialogDataModel fuliBallDialogDataModel = new FuliBallDialogDataModel(4, 1);
                                fuliBallDialogDataModel.amount = dVar.coin;
                                fuliBallDialogDataModel.myCoinBalance = dVar.totalCoin;
                                fuliBallDialogDataModel.adPositionName = str2;
                                fuliBallDialogDataModel.adCSJCode = strS;
                                n.this.a(fuliBallDialogDataModel, (com.ximalaya.ting.android.host.model.ad.e) null, AnonymousClass12.this.bUc);
                            }
                        });
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str2) {
                    if (AnonymousClass12.this.bUc != null) {
                        AnonymousClass12.this.bUc.a(100, str2, null);
                    }
                    com.ximalaya.ting.android.framework.g.g.fz("网络异常，请重试");
                }
            };
            Context myApplicationContext = BaseApplication.getMyApplicationContext();
            if (myApplicationContext == null) {
                return;
            }
            String str2 = r.RM().type + "";
            HashMap map = new HashMap();
            map.put("token", str);
            map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
            map.put("businessType", str2);
            String strD = EncryptUtil.bH(myApplicationContext).d(myApplicationContext, map);
            com.google.gson.n nVar = new com.google.gson.n();
            nVar.r("businessType", str2);
            nVar.r("sign", strD);
            CommonRequestM.getTaskCenterAdScore(nVar, cVar);
        }

        @Override // com.ximalaya.ting.android.opensdk.b.c
        public void onError(int i, String str) {
            com.ximalaya.ting.android.host.c.a.c cVar = this.bUc;
            if (cVar != null) {
                cVar.a(100, str, null);
            }
            com.ximalaya.ting.android.framework.g.g.fz("网络异常，请重试");
        }
    }

    public void b(com.ximalaya.ting.android.host.c.a.c cVar) {
        CommonRequestM.getTaskCenterAdToken(new HashMap(), new AnonymousClass12(cVar));
    }

    public void b(final FulliCoinRewardReqModel fulliCoinRewardReqModel, final com.ximalaya.ting.android.host.c.a.c cVar) {
        Activity topActivity = BaseApplication.getTopActivity();
        if (topActivity instanceof FragmentActivity) {
            JSONObject jSONObject = new JSONObject();
            String strS = com.ximalaya.ting.android.host.manager.c.a.b.TM().s("toutiaoTimeExchangeAward", Advertis.AD_SOURCE_CSJ);
            e.log("气泡奖励----加载视频广告---");
            com.ximalaya.ting.android.host.manager.c.p.Tc().a(topActivity, strS, jSONObject, new com.ximalaya.ting.android.host.manager.c.p.b() { // from class: com.ximalaya.ting.android.host.c.n.13
                @Override // com.ximalaya.ting.android.host.manager.c.p.b
                public void Qr() {
                    e.log("气泡奖励----视频广告加载完成---");
                    FulliCoinRewardReqModel fulliCoinRewardReqModel2 = fulliCoinRewardReqModel;
                    if (fulliCoinRewardReqModel2 == null || fulliCoinRewardReqModel2.ballAward == null) {
                        return;
                    }
                    fulliCoinRewardReqModel.ballAward.isAdListeLimitFinish = true;
                    n.this.c(fulliCoinRewardReqModel, cVar);
                }
            }, "toutiaoTimeExchangeAward");
        }
    }

    public void c(final FulliCoinRewardReqModel fulliCoinRewardReqModel, final com.ximalaya.ting.android.host.c.a.c cVar) {
        if (!com.ximalaya.ting.android.host.util.c.c.eB(BaseApplication.getMyApplicationContext())) {
            com.ximalaya.ting.android.framework.g.g.fz("目前网络差，请稍后操作～");
            if (cVar != null) {
                cVar.a(-2, "数据异常", null);
                return;
            }
            return;
        }
        if (fulliCoinRewardReqModel == null) {
            if (cVar != null) {
                cVar.a(-2, "数据异常", null);
                return;
            }
            return;
        }
        if (this.bTD) {
            return;
        }
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        if (myApplicationContext == null) {
            if (cVar != null) {
                cVar.a(-2, "数据异常", null);
                return;
            }
            return;
        }
        this.bTD = true;
        showLoading();
        HashMap map = new HashMap();
        String str = j.Re().cR(myApplicationContext) + "";
        EncryptUtil encryptUtilBH = EncryptUtil.bH(myApplicationContext);
        if (fulliCoinRewardReqModel.ballType == 2) {
            map.put("currentTimeMillis", str);
            String str2 = p.RD().cV(myApplicationContext) + "";
            map.put("listenTime", str2);
            map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
            String strD = encryptUtilBH.d(myApplicationContext, map);
            map.put("activtyId", "listenSegAward");
            map.put("nativeListenTime", str2);
            map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, strD);
        } else if (fulliCoinRewardReqModel.ballAward != null && fulliCoinRewardReqModel.ballType == 1) {
            map.put("currentTimeMillis", str);
            map.put("ballKey", fulliCoinRewardReqModel.ballAward.key);
            map.put("activtyId", "listenAward");
            if (fulliCoinRewardReqModel.ballAward.isAdListeLimitFinish) {
                HashMap map2 = new HashMap();
                map2.put("currentTimeMillis", str);
                map2.put("ballKey", fulliCoinRewardReqModel.ballAward.key);
                map.put("sawVideoSignature", encryptUtilBH.d(myApplicationContext, map2));
            }
        } else if (fulliCoinRewardReqModel.ballAward != null && fulliCoinRewardReqModel.ballType == 3) {
            map.put("currentTimeMillis", str);
            map.put("ballKey", fulliCoinRewardReqModel.ballAward.key);
            map.put("activtyId", "listenLuckAward");
        } else if (fulliCoinRewardReqModel.ballAward != null && fulliCoinRewardReqModel.ballType == 8) {
            map.put("currentTimeMillis", str);
            map.put("ballKey", fulliCoinRewardReqModel.ballAward.key);
            map.put("activtyId", "listenLuckAward");
        } else if (fulliCoinRewardReqModel.ballType == 6) {
            map.put("currentTimeMillis", str);
            map.put("ballKey", com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
            map.put("sawVideoSignature", encryptUtilBH.d(myApplicationContext, map));
            map.put("activtyId", "indexSegAward");
            map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, "2");
        } else if (fulliCoinRewardReqModel.ballType == 7) {
            map.put("currentTimeMillis", str);
            map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
            map.put("sourceSignature", encryptUtilBH.d(myApplicationContext, map));
            map.put("activtyId", "hourAward");
        }
        CommonRequestM.getCoinReward(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.n>() { // from class: com.ximalaya.ting.android.host.c.n.2
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final com.ximalaya.ting.android.host.model.earn.n nVar) {
                final String strKf;
                final String strS;
                n.this.bTD = false;
                if (nVar == null) {
                    n.this.Rz();
                    com.ximalaya.ting.android.host.c.a.c cVar2 = cVar;
                    if (cVar2 != null) {
                        cVar2.a(-2, "数据异常", null);
                    }
                    com.ximalaya.ting.android.framework.g.g.fz("网络异常，请重试");
                    return;
                }
                if (nVar.hasApiError()) {
                    n.this.Rz();
                    com.ximalaya.ting.android.host.c.a.c cVar3 = cVar;
                    if (cVar3 != null) {
                        cVar3.a(-2, "数据异常", null);
                    }
                    com.ximalaya.ting.android.framework.g.g.fz("网络异常，请重试");
                    return;
                }
                if (nVar.hasMaxLimit()) {
                    n.this.Rz();
                    com.ximalaya.ting.android.host.c.a.c cVar4 = cVar;
                    if (cVar4 != null) {
                        cVar4.a(101, "今日领取金币已经达到上限", nVar);
                    }
                    l.Ri().dN(false);
                    com.ximalaya.ting.android.framework.g.g.fz("今日领取金币已经达到上限");
                    return;
                }
                if (nVar.hasObtainRewardError()) {
                    n.this.Rz();
                    com.ximalaya.ting.android.host.c.a.c cVar5 = cVar;
                    if (cVar5 != null) {
                        cVar5.a(1, nVar);
                    }
                    com.ximalaya.ting.android.framework.g.g.fz("该金币您已经领取过");
                    return;
                }
                if (nVar.hasListenRewardMaxLimit()) {
                    n.this.Rz();
                    if (fulliCoinRewardReqModel.ballType == 1 && fulliCoinRewardReqModel.ballAward != null && !fulliCoinRewardReqModel.ballAward.isAdListeLimitFinish) {
                        FuliBallDialogDataModel fuliBallDialogDataModel = new FuliBallDialogDataModel(fulliCoinRewardReqModel.ballType, 0);
                        fuliBallDialogDataModel.fulliCoinRewardReqModel = fulliCoinRewardReqModel;
                        fuliBallDialogDataModel.myCoinBalance = nVar.myCoinBalance;
                        fuliBallDialogDataModel.awardDesc = nVar.awardDesc;
                        n.this.a(fuliBallDialogDataModel, cVar);
                    }
                    com.ximalaya.ting.android.host.c.a.c cVar6 = cVar;
                    if (cVar6 != null) {
                        cVar6.a(102, "", nVar);
                        return;
                    }
                    return;
                }
                if (nVar.hasNoGetError() && fulliCoinRewardReqModel.ballType == 7) {
                    n.this.Rz();
                    m.Rs().hn(nVar.awardDesc);
                    m.Rs().Ru();
                    com.ximalaya.ting.android.host.c.a.c cVar7 = cVar;
                    if (cVar7 != null) {
                        cVar7.a(103, nVar.awardDesc, nVar);
                        return;
                    }
                    return;
                }
                if (nVar.queryGoldIcon != null && fulliCoinRewardReqModel.ballType == 1 && !nVar.queryGoldIcon.showBall) {
                    l.Ri().dN(false);
                }
                if (nVar.amount == 0) {
                    n.this.Rz();
                    com.ximalaya.ting.android.host.c.a.c cVar8 = cVar;
                    if (cVar8 != null) {
                        cVar8.a(1, nVar);
                    }
                    com.ximalaya.ting.android.framework.g.g.fz("该金币您已经领取过");
                    return;
                }
                if (!nVar.adShow && fulliCoinRewardReqModel.ballType == 7) {
                    n.this.Rz();
                    com.ximalaya.ting.android.host.c.a.c cVar9 = cVar;
                    if (cVar9 != null) {
                        cVar9.a(-1, nVar);
                    }
                    FuliBallDialogDataModel fuliBallDialogDataModel2 = new FuliBallDialogDataModel(fulliCoinRewardReqModel.ballType, 0);
                    fuliBallDialogDataModel2.fulliCoinRewardReqModel = fulliCoinRewardReqModel;
                    fuliBallDialogDataModel2.awardDesc = nVar.awardDesc;
                    fuliBallDialogDataModel2.amount = nVar.amount;
                    fuliBallDialogDataModel2.myCoinBalance = nVar.myCoinBalance;
                    n.this.a(fuliBallDialogDataModel2);
                    return;
                }
                if (fulliCoinRewardReqModel.ballType == 8) {
                    strKf = "toutiao_welfare_treasure_popup";
                    strS = "945032706";
                } else {
                    strKf = n.this.kf(fulliCoinRewardReqModel.ballType);
                    strS = com.ximalaya.ting.android.host.manager.c.a.b.TM().s(strKf, Advertis.AD_SOURCE_CSJ);
                }
                n.this.a(strS, strKf, new com.ximalaya.ting.android.host.c.a.d() { // from class: com.ximalaya.ting.android.host.c.n.2.1
                    @Override // com.ximalaya.ting.android.host.c.a.d
                    public void a(com.ximalaya.ting.android.host.model.ad.e eVar) {
                        n.this.Rz();
                        if (cVar != null) {
                            cVar.a(-1, nVar);
                        }
                        FuliBallDialogDataModel fuliBallDialogDataModel3 = new FuliBallDialogDataModel(fulliCoinRewardReqModel.ballType, 0);
                        fuliBallDialogDataModel3.fulliCoinRewardReqModel = fulliCoinRewardReqModel;
                        fuliBallDialogDataModel3.awardDesc = nVar.awardDesc;
                        fuliBallDialogDataModel3.amount = nVar.amount;
                        fuliBallDialogDataModel3.myCoinBalance = nVar.myCoinBalance;
                        fuliBallDialogDataModel3.awardReceiveId = nVar.awardReceiveId;
                        fuliBallDialogDataModel3.awardSubTile = nVar.awardSubTile;
                        fuliBallDialogDataModel3.adPositionName = strKf;
                        fuliBallDialogDataModel3.adCSJCode = strS;
                        n.this.a(fuliBallDialogDataModel3, eVar, cVar);
                    }

                    @Override // com.ximalaya.ting.android.host.c.a.d
                    public void v(int i, String str3) {
                        n.this.Rz();
                        if (cVar != null) {
                            cVar.a(-1, nVar);
                        }
                        FuliBallDialogDataModel fuliBallDialogDataModel3 = new FuliBallDialogDataModel(fulliCoinRewardReqModel.ballType, 0);
                        fuliBallDialogDataModel3.fulliCoinRewardReqModel = fulliCoinRewardReqModel;
                        fuliBallDialogDataModel3.awardDesc = nVar.awardDesc;
                        fuliBallDialogDataModel3.amount = nVar.amount;
                        fuliBallDialogDataModel3.myCoinBalance = nVar.myCoinBalance;
                        fuliBallDialogDataModel3.awardReceiveId = nVar.awardReceiveId;
                        fuliBallDialogDataModel3.awardSubTile = nVar.awardSubTile;
                        fuliBallDialogDataModel3.adPositionName = strKf;
                        fuliBallDialogDataModel3.adCSJCode = strS;
                        n.this.a(fuliBallDialogDataModel3, (com.ximalaya.ting.android.host.model.ad.e) null, cVar);
                    }
                });
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str3) {
                n.this.bTD = false;
                n.this.Rz();
                com.ximalaya.ting.android.host.c.a.c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.a(100, str3, null);
                }
                if (fulliCoinRewardReqModel.ballType != 6 || TextUtils.isEmpty(str3) || i != 3) {
                    str3 = "网络异常，请重试";
                }
                com.ximalaya.ting.android.framework.g.g.fz(str3);
            }
        });
    }

    public void a(com.ximalaya.ting.android.host.model.earn.g gVar, final com.ximalaya.ting.android.host.c.a.c cVar) {
        if (gVar == null) {
            if (cVar != null) {
                cVar.a(-2, "数据异常", null);
                return;
            }
            return;
        }
        showLoading();
        final FuliBallDialogDataModel fuliBallDialogDataModel = new FuliBallDialogDataModel(5, 0);
        fuliBallDialogDataModel.awardDesc = gVar.awardDesc;
        fuliBallDialogDataModel.myCoinBalance = gVar.scoreSummary;
        fuliBallDialogDataModel.adPositionName = kf(fuliBallDialogDataModel.ballType);
        fuliBallDialogDataModel.adCSJCode = com.ximalaya.ting.android.host.manager.c.a.b.TM().s(fuliBallDialogDataModel.adPositionName, Advertis.AD_SOURCE_CSJ);
        a(fuliBallDialogDataModel.adCSJCode, fuliBallDialogDataModel.adPositionName, new com.ximalaya.ting.android.host.c.a.d() { // from class: com.ximalaya.ting.android.host.c.n.3
            @Override // com.ximalaya.ting.android.host.c.a.d
            public void a(com.ximalaya.ting.android.host.model.ad.e eVar) {
                n.this.Rz();
                com.ximalaya.ting.android.host.c.a.c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.a(-1, null);
                }
                n.this.a(fuliBallDialogDataModel, eVar, cVar);
            }

            @Override // com.ximalaya.ting.android.host.c.a.d
            public void v(int i, String str) {
                n.this.Rz();
                com.ximalaya.ting.android.host.c.a.c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.a(-1, null);
                }
                n.this.a(fuliBallDialogDataModel, (com.ximalaya.ting.android.host.model.ad.e) null, cVar);
            }
        });
    }

    public void a(final FulliCoinRewardReqModel fulliCoinRewardReqModel, String str, final com.ximalaya.ting.android.host.c.a.c cVar) {
        if (fulliCoinRewardReqModel == null || TextUtils.isEmpty(str)) {
            return;
        }
        HashMap map = new HashMap();
        if (fulliCoinRewardReqModel.ballType == 3) {
            map.put("activtyId", "listenLuckAward");
            map.put("awardReceiveId", str);
        } else {
            if (fulliCoinRewardReqModel.ballType != 6) {
                return;
            }
            map.put("activtyId", "indexSegAward");
            map.put("awardReceiveId", str);
        }
        this.bTD = true;
        CommonRequestM.getCoinMultiReward(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.n>() { // from class: com.ximalaya.ting.android.host.c.n.4
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final com.ximalaya.ting.android.host.model.earn.n nVar) {
                n.this.bTD = false;
                if (nVar == null) {
                    com.ximalaya.ting.android.framework.g.g.fz("网络异常，请重试");
                    return;
                }
                if (nVar.hasApiError()) {
                    com.ximalaya.ting.android.framework.g.g.fz("网络异常，请重试");
                    return;
                }
                if (nVar.hasObtainRewardError()) {
                    com.ximalaya.ting.android.framework.g.g.fz("该金币您已经领取过");
                    return;
                }
                if (nVar.hasMaxLimit()) {
                    com.ximalaya.ting.android.framework.g.g.fz("今日领取金币已经达到上限");
                } else {
                    if (nVar.amount != 0) {
                        final String strKf = n.this.kf(fulliCoinRewardReqModel.ballType);
                        final String strS = com.ximalaya.ting.android.host.manager.c.a.b.TM().s(strKf, Advertis.AD_SOURCE_CSJ);
                        n.this.a(strS, strKf, new com.ximalaya.ting.android.host.c.a.d() { // from class: com.ximalaya.ting.android.host.c.n.4.1
                            @Override // com.ximalaya.ting.android.host.c.a.d
                            public void a(com.ximalaya.ting.android.host.model.ad.e eVar) {
                                n.this.Rz();
                                if (cVar != null) {
                                    cVar.a(-1, nVar);
                                }
                                FuliBallDialogDataModel fuliBallDialogDataModel = new FuliBallDialogDataModel(fulliCoinRewardReqModel.ballType, 1);
                                fuliBallDialogDataModel.awardDesc = nVar.awardDesc;
                                fuliBallDialogDataModel.amount = nVar.amount;
                                fuliBallDialogDataModel.myCoinBalance = nVar.myCoinBalance;
                                fuliBallDialogDataModel.awardSubTile = nVar.awardSubTile;
                                fuliBallDialogDataModel.adPositionName = strKf;
                                fuliBallDialogDataModel.adCSJCode = strS;
                                n.this.a(fuliBallDialogDataModel, eVar, cVar);
                            }

                            @Override // com.ximalaya.ting.android.host.c.a.d
                            public void v(int i, String str2) {
                                n.this.Rz();
                                if (cVar != null) {
                                    cVar.a(-1, nVar);
                                }
                                FuliBallDialogDataModel fuliBallDialogDataModel = new FuliBallDialogDataModel(fulliCoinRewardReqModel.ballType, 1);
                                fuliBallDialogDataModel.awardDesc = nVar.awardDesc;
                                fuliBallDialogDataModel.amount = nVar.amount;
                                fuliBallDialogDataModel.myCoinBalance = nVar.myCoinBalance;
                                fuliBallDialogDataModel.awardSubTile = nVar.awardSubTile;
                                fuliBallDialogDataModel.adPositionName = strKf;
                                fuliBallDialogDataModel.adCSJCode = strS;
                                n.this.a(fuliBallDialogDataModel, (com.ximalaya.ting.android.host.model.ad.e) null, cVar);
                            }
                        });
                        return;
                    }
                    com.ximalaya.ting.android.framework.g.g.fz("该金币您已经领取过");
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str2) {
                n.this.bTD = false;
                com.ximalaya.ting.android.framework.g.g.fz("网络异常，请重试");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(FuliBallDialogDataModel fuliBallDialogDataModel, com.ximalaya.ting.android.host.model.ad.e eVar, com.ximalaya.ting.android.host.c.a.c cVar) {
        BaseDialogFragment baseDialogFragmentB;
        Activity topActivity = BaseApplication.getTopActivity();
        if (topActivity instanceof FragmentActivity) {
            String str = fuliBallDialogDataModel.adPositionName;
            FragmentActivity fragmentActivity = (FragmentActivity) topActivity;
            try {
                com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.b bVarUE = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UE();
                if (fuliBallDialogDataModel.ballType == 7 && "toutiao_time_award_part_popup".equals(str) && eVar != null) {
                    baseDialogFragmentB = bVarUE.c(fuliBallDialogDataModel, eVar, cVar);
                } else {
                    baseDialogFragmentB = bVarUE.b(fuliBallDialogDataModel, eVar, cVar);
                }
                android.support.v4.app.j supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, baseDialogFragmentB, supportFragmentManager, "");
                try {
                    baseDialogFragmentB.a(supportFragmentManager, "");
                } finally {
                    PluginAgent.aspectOf().afterDFShow(aVarA);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(FuliBallDialogDataModel fuliBallDialogDataModel) {
        Activity topActivity = BaseApplication.getTopActivity();
        if (topActivity instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) topActivity;
            try {
                BaseDialogFragment baseDialogFragmentB = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UE().b(fuliBallDialogDataModel);
                android.support.v4.app.j supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, baseDialogFragmentB, supportFragmentManager, "");
                try {
                    baseDialogFragmentB.a(supportFragmentManager, "");
                } finally {
                    PluginAgent.aspectOf().afterDFShow(aVarA);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(FuliBallDialogDataModel fuliBallDialogDataModel, com.ximalaya.ting.android.host.c.a.c cVar) {
        Activity topActivity = BaseApplication.getTopActivity();
        if (topActivity instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) topActivity;
            try {
                BaseDialogFragment baseDialogFragmentB = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UE().b(fuliBallDialogDataModel, cVar);
                android.support.v4.app.j supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                org.a.a.a aVarA = org.a.b.b.b.a(aJs, this, baseDialogFragmentB, supportFragmentManager, "");
                try {
                    baseDialogFragmentB.a(supportFragmentManager, "");
                } finally {
                    PluginAgent.aspectOf().afterDFShow(aVarA);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void a(final SignInDialogDataModel signInDialogDataModel, final com.ximalaya.ting.android.host.c.a.c cVar) {
        a(com.ximalaya.ting.android.host.manager.c.a.b.TM().s("sub_sign_popup_large", Advertis.AD_SOURCE_CSJ), "sub_sign_popup_large", new com.ximalaya.ting.android.host.c.a.d() { // from class: com.ximalaya.ting.android.host.c.n.5
            @Override // com.ximalaya.ting.android.host.c.a.d
            public void a(com.ximalaya.ting.android.host.model.ad.e eVar) {
                n.this.Rz();
                n.this.a(signInDialogDataModel, eVar, cVar);
            }

            @Override // com.ximalaya.ting.android.host.c.a.d
            public void v(int i, String str) {
                n.this.Rz();
                n.this.a(signInDialogDataModel, (com.ximalaya.ting.android.host.model.ad.e) null, cVar);
            }
        });
    }

    public void a(SignInDialogDataModel signInDialogDataModel, com.ximalaya.ting.android.host.model.ad.e eVar, com.ximalaya.ting.android.host.c.a.c cVar) {
        Activity topActivity = BaseApplication.getTopActivity();
        if (!(topActivity instanceof FragmentActivity)) {
            if (cVar != null) {
                cVar.a(-2, "", null);
                return;
            }
            return;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) topActivity;
        try {
            BaseDialogFragment baseDialogFragmentB = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UE().b(signInDialogDataModel, eVar, cVar);
            android.support.v4.app.j supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            org.a.a.a aVarA = org.a.b.b.b.a(bsq, this, baseDialogFragmentB, supportFragmentManager, "");
            try {
                baseDialogFragmentB.a(supportFragmentManager, "");
            } finally {
                PluginAgent.aspectOf().afterDFShow(aVarA);
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (cVar != null) {
                cVar.a(-2, "", null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String kf(int i) {
        switch (i) {
            case 1:
                return "sub_listen_award";
            case 2:
                return "sub_gold_popup_large";
            case 3:
                return "sub_award_popup_large";
            case 4:
            default:
                return "sub_gold_popup_large";
            case 5:
                return "toutiao_general_popup_large";
            case 6:
                return "toutiao_feed_gold_popup";
            case 7:
                return com.ximalaya.ting.android.configurecenter.d.Hu().getBool("ximalaya_lite", "TimeRewardAd", true) ? "toutiao_time_award_full_popup" : "toutiao_time_award_part_popup";
        }
    }

    private void showLoading() {
        Activity topActivity = BaseApplication.getTopActivity();
        if (topActivity instanceof MainActivity) {
            ((MainActivity) topActivity).fW("正在加载...");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Rz() {
        Activity topActivity = BaseApplication.getTopActivity();
        if (topActivity instanceof MainActivity) {
            ((MainActivity) topActivity).MG();
        }
    }
}
