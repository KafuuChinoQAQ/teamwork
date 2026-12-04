package com.ximalaya.ting.android.host.manager.c;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.encryptservice.EncryptUtil;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.activity.web.WebActivity;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.ad.AnchorAlbumAd;
import com.ximalaya.ting.android.host.model.ad.BannerModel;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.advertis.AdShareDataForOpenSDK;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static LinkedBlockingQueue<Runnable> bXb;
    private static AtomicBoolean bXc;
    private static final LinkedHashMap<com.ximalaya.ting.android.host.model.ad.b, String> bXd;
    private static long bXe;
    public static boolean bXf;
    public static boolean bXg;
    public static Set<String> bXh;
    public static com.ximalaya.ting.android.host.manager.z.a.f bXi;
    private static Rect nh;

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.c.a$a, reason: collision with other inner class name */
    public interface InterfaceC0230a {
        boolean a(Advertis advertis, String str);
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("AdManager.java", a.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.Dialog", "", "", "", "void"), 1244);
    }

    public static <T> boolean b(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<T> cVar) {
        return false;
    }

    static {
        ajc$preClinit();
        bXb = new LinkedBlockingQueue<>();
        bXc = new AtomicBoolean(false);
        bXd = new LinkedHashMap<com.ximalaya.ting.android.host.model.ad.b, String>(200, 0.75f, true) { // from class: com.ximalaya.ting.android.host.manager.c.a.1
            @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<com.ximalaya.ting.android.host.model.ad.b, String> entry) {
                return size() > 200;
            }
        };
        bXe = System.currentTimeMillis();
        nh = new Rect();
        bXf = true;
        bXg = true;
        bXh = new HashSet();
        bXi = new com.ximalaya.ting.android.host.manager.z.a.f() { // from class: com.ximalaya.ting.android.host.manager.c.a.3
            @Override // com.ximalaya.ting.android.host.manager.z.a.f
            public void e(Album album) {
                if (album instanceof AlbumM) {
                    AnchorAlbumAd adInfo = ((AlbumM) album).getAdInfo();
                    if (a.a(adInfo)) {
                        a.c(MainApplication.getMyApplicationContext(), adInfo, adInfo.createAdReportModel("tingClick", 0).ignoreTarget(true).build());
                    }
                }
            }
        };
    }

    public static com.ximalaya.ting.android.host.model.ad.b a(Context context, Advertis advertis, com.ximalaya.ting.android.host.model.ad.d dVar) {
        PlayableModel playableModelAop;
        if (context == null || advertis == null || dVar == null) {
            return null;
        }
        com.ximalaya.ting.android.host.model.ad.b bVarCreateAdCollectData = dVar.createAdCollectData();
        if (advertis.getAdpr() == null) {
            bVarCreateAdCollectData.setAdpr("");
        } else {
            bVarCreateAdCollectData.setAdpr(advertis.getAdpr());
        }
        if (dVar.getAdid() != 0) {
            bVarCreateAdCollectData.setAdItemId(dVar.getAdid() + "");
        } else {
            bVarCreateAdCollectData.setAdItemId(advertis.getAdid() + "");
        }
        bVarCreateAdCollectData.setAdSource("" + advertis.getAdtype());
        bVarCreateAdCollectData.setAndroidId(com.ximalaya.ting.android.framework.g.u.getAndroidId(context));
        bVarCreateAdCollectData.setResponseId(advertis.getResponseId() + "");
        bVarCreateAdCollectData.setTime("" + System.currentTimeMillis());
        if (com.ximalaya.ting.android.opensdk.util.c.fk(context)) {
            XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
            if (xmPlayerServiceAnZ != null && (playableModelAop = xmPlayerServiceAnZ.aop()) != null) {
                if ("track".equals(playableModelAop.getKind())) {
                    if (advertis.getTrackId() > 0) {
                        bVarCreateAdCollectData.setTrackId("" + advertis.getTrackId());
                    } else {
                        bVarCreateAdCollectData.setTrackId("" + playableModelAop.getDataId());
                    }
                } else if (advertis.getRadioId() > 0) {
                    bVarCreateAdCollectData.setTrackId("" + advertis.getRadioId());
                } else {
                    bVarCreateAdCollectData.setTrackId("" + playableModelAop.getDataId());
                }
            }
        } else {
            PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(context).alh();
            if (playableModelAlh != null) {
                if ("track".equals(playableModelAlh.getKind())) {
                    if (advertis.getTrackId() > 0) {
                        bVarCreateAdCollectData.setTrackId("" + advertis.getTrackId());
                    } else {
                        bVarCreateAdCollectData.setTrackId("" + playableModelAlh.getDataId());
                    }
                } else if (advertis.getRadioId() > 0) {
                    bVarCreateAdCollectData.setTrackId("" + advertis.getRadioId());
                } else {
                    bVarCreateAdCollectData.setTrackId("" + playableModelAlh.getDataId());
                }
            }
        }
        bVarCreateAdCollectData.setShowToken(aa(advertis.getShowTokens()));
        bVarCreateAdCollectData.setRecSrc(advertis.getRecSrc());
        bVarCreateAdCollectData.setRecTrack(advertis.getRecTrack());
        bVarCreateAdCollectData.setBucketIds(advertis.getBucketIds());
        bVarCreateAdCollectData.setAdBucketIds(advertis.getAdBucketIds());
        bVarCreateAdCollectData.setPopupId(advertis.getPopupId());
        if ("my_cooperation".equals(dVar.getPositionName()) || "brocaster_cooperation".equals(dVar.getPositionName())) {
            bVarCreateAdCollectData.setRealLink(advertis.getRealLink() == null ? "" : advertis.getRealLink());
        }
        bVarCreateAdCollectData.setToutiaoType(com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW);
        return bVarCreateAdCollectData;
    }

    public static void a(final Context context, List<? extends Advertis> list, final com.ximalaya.ting.android.host.model.ad.d dVar) {
        if (context == null || list == null || list.isEmpty() || dVar == null) {
            return;
        }
        final ArrayList arrayList = new ArrayList(list);
        Runnable runnable = new Runnable() { // from class: com.ximalaya.ting.android.host.manager.c.a.4
            @Override // java.lang.Runnable
            public void run() {
                if (com.ximalaya.ting.android.xmutil.f.fN(context)) {
                    a.a(dVar);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int i = 0;
                    for (Advertis advertis : arrayList) {
                        if (advertis != null && (!(advertis instanceof BannerModel) || ((BannerModel) advertis).getNewUserBannerModel() == null)) {
                            if (!"soundComplete".equals(dVar.getLogType()) && !"tingClose".equals(dVar.getLogType()) && !"videoComplete".equals(dVar.getLogType())) {
                                if (dVar.isProductManagerStyle() || !advertis.isTrueExposure()) {
                                    if (!dVar.isProductManagerStyle() || advertis.isTrueExposure()) {
                                        if (advertis.getShowUrls() != null) {
                                            for (String str : advertis.getShowUrls()) {
                                                if (advertis.getAdtype() == 5) {
                                                    CommonRequestM.pingInmobi(str, com.ximalaya.ting.android.host.util.a.c.ek(context));
                                                } else {
                                                    y.di(context).hC(str);
                                                }
                                            }
                                        }
                                        if (advertis.getThirdShowStatUrls() != null) {
                                            Iterator<String> it = advertis.getThirdShowStatUrls().iterator();
                                            while (it.hasNext()) {
                                                y.di(context).hC(it.next());
                                            }
                                        }
                                        a.a(advertis);
                                        y.di(context).hC(advertis.getThirdStatUrl());
                                    } else {
                                        dVar.setAdid(advertis.getAdid() * (-1));
                                        dVar.setPositionName(dVar.getPositionName() + "_new");
                                    }
                                }
                            }
                            if (dVar.getFrames() <= 0) {
                                dVar.setFrames(i);
                            }
                            linkedHashMap.put(a.a(context, advertis, dVar), "");
                            dVar.setFrames(0);
                            if (!"cate_list".equals(dVar.getPositionName())) {
                                i++;
                            }
                        }
                    }
                    CommonRequestM.statOnlineAd(linkedHashMap.keySet(), null);
                }
            }
        };
        if (bXc.get()) {
            bXb.offer(runnable);
            return;
        }
        bXc.set(true);
        bXb.offer(runnable);
        com.ximalaya.ting.android.opensdk.util.j.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.c.a.5
            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    Runnable runnable2 = (Runnable) a.bXb.poll();
                    if (runnable2 == null) {
                        a.bXc.set(false);
                        return;
                    }
                    runnable2.run();
                }
            }
        });
    }

    public static void a(Context context, Advertis advertis, String str, String str2) {
        b(context, advertis, new com.ximalaya.ting.android.host.model.ad.d.a(str, str2).build());
    }

    public static void b(Context context, final Advertis advertis, com.ximalaya.ting.android.host.model.ad.d dVar) {
        if (advertis == null) {
            return;
        }
        a(context, new ArrayList<Advertis>() { // from class: com.ximalaya.ting.android.host.manager.c.a.6
            {
                add(advertis);
            }
        }, dVar);
    }

    public static void a(Context context, Advertis advertis, InterfaceC0230a interfaceC0230a, com.ximalaya.ting.android.host.model.ad.d dVar) {
        if (context == null || advertis == null || dVar == null) {
            return;
        }
        String strB = b(advertis);
        if (!TextUtils.isEmpty(strB)) {
            com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmAdResource();
            com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmAdContent(strB, System.currentTimeMillis());
        }
        if (c(advertis)) {
            a(context, advertis, interfaceC0230a, dVar, false);
        }
    }

    private static void a(final Context context, Advertis advertis, InterfaceC0230a interfaceC0230a, com.ximalaya.ting.android.host.model.ad.d dVar, boolean z) {
        String strA;
        a(dVar);
        if (advertis.getClickUrls() != null) {
            for (String str : advertis.getClickUrls()) {
                if (advertis.getAdtype() == 5) {
                    CommonRequestM.pingInmobi(str, com.ximalaya.ting.android.host.util.a.c.ek(context));
                } else {
                    y.di(context).hC(str);
                }
            }
        }
        if (advertis.getThirdClickStatUrls() != null) {
            for (String str2 : advertis.getThirdClickStatUrls()) {
                if (!TextUtils.isEmpty(str2) && (str2.startsWith("http://ad.ximalaya.com/adrecord/thirdAdRecord") || str2.startsWith("http://ad.test.ximalaya.com/adrecord/thirdAdRecord"))) {
                    CommonRequestM.pingUrl(y.di(context).a(str2, advertis, dVar));
                } else {
                    y.di(context).hC(str2);
                }
            }
        }
        int linkType = advertis.getLinkType();
        String strA2 = null;
        if (!TextUtils.isEmpty(advertis.getRealLink())) {
            String strA3 = y.di(context).a(advertis.getRealLink(), false, false);
            strA = strA3;
            strA2 = y.di(context).a(advertis.getLinkUrl(), advertis, dVar);
        } else {
            strA = y.di(context).a(advertis.getLinkUrl(), advertis, dVar);
        }
        if (!TextUtils.isEmpty(strA2)) {
            CommonRequestM.pingUrl(strA2);
        } else if (d(advertis)) {
            CommonRequestM.pingUrl(strA);
        }
        if (d(advertis) || dVar.isIgnoreTarget()) {
            return;
        }
        if ("brand_feature".equals(dVar.getPositionName()) && dVar.getAlbumId() > 0) {
            if (TextUtils.isEmpty(dVar.getRealUrl())) {
                return;
            } else {
                strA = dVar.getRealUrl();
            }
        }
        if (!TextUtils.isEmpty(advertis.getDpRealLink())) {
            final Intent intent = new Intent("android.intent.action.VIEW");
            intent.setFlags(268435456);
            intent.setData(Uri.parse(advertis.getDpRealLink()));
            if (context == null) {
                context = MainApplication.getMyApplicationContext();
            }
            try {
                if (intent.resolveActivity(context.getPackageManager()) != null) {
                    com.ximalaya.ting.android.host.manager.p.a.k(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.c.a.7
                        @Override // java.lang.Runnable
                        public void run() {
                            context.startActivity(intent);
                        }
                    });
                    if (TextUtils.isEmpty(com.ximalaya.ting.android.host.util.a.l.ZY())) {
                        return;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (z) {
            int clickType = advertis.getClickType();
            if (clickType == 1) {
                a(context, strA, advertis);
                return;
            } else if (clickType == 3) {
                aq(context, strA);
                return;
            } else {
                if (clickType != 7) {
                    return;
                }
                android.support.v4.content.c.N(context).f(new Intent("goto_ad_action"));
                return;
            }
        }
        if (linkType != 1 && linkType != 0) {
            if (linkType == 2) {
                ht(strA);
            }
        } else if (advertis.getOpenlinkType() == 1) {
            aq(context, strA);
        } else {
            if (interfaceC0230a != null) {
                if (interfaceC0230a.a(advertis, strA)) {
                    a(context, strA, advertis);
                    return;
                }
                return;
            }
            a(context, strA, advertis);
        }
    }

    public static void a(Context context, Advertis advertis, String str) {
        a(context, advertis, (InterfaceC0230a) null, new com.ximalaya.ting.android.host.model.ad.d.a("tingClick", str).build());
    }

    public static void c(Context context, Advertis advertis, com.ximalaya.ting.android.host.model.ad.d dVar) {
        a(context, advertis, (InterfaceC0230a) null, dVar);
    }

    private static void aq(final Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.c.a.8
            @Override // java.lang.Runnable
            public void run() {
                com.ximalaya.ting.android.host.util.a.l.j(context, intent);
            }
        });
    }

    private static void a(Context context, String str, Advertis advertis) {
        if (advertis == null) {
            return;
        }
        AdShareDataForOpenSDK shareData = advertis.isShareFlag() ? advertis.getShareData() : null;
        boolean zIsLandScape = advertis.isLandScape();
        Activity topActivity = MainApplication.getTopActivity();
        if (!TextUtils.isEmpty(str)) {
            if (str.contains("jt=")) {
                String queryParameter = Uri.parse(str).getQueryParameter("jt");
                if (queryParameter != null && queryParameter.startsWith("iting://")) {
                    CommonRequestM.pingUrl(str);
                    try {
                        com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().a(topActivity, Uri.parse(queryParameter));
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
            } else if (str.startsWith("iting://")) {
                try {
                    com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().a(topActivity, Uri.parse(str));
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            }
        }
        Intent intent = new Intent(MainApplication.getMyApplicationContext(), (Class<?>) WebActivity.class);
        intent.putExtra("extra_url", str);
        intent.putExtra("is_landscape", zIsLandScape);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (advertis.getIsInternal() != -1) {
            intent.putExtra("is_external_url", advertis.getIsInternal() == 0);
        }
        if (shareData != null) {
            a(intent, shareData, advertis.getIsInternal() == -1);
        }
        context.startActivity(intent);
    }

    private static void ht(String str) {
        com.ximalaya.ting.android.host.manager.k.a.VM().hM(str);
    }

    public static void a(Advertis advertis) {
        if (advertis != null && advertis.getAdid() <= 0) {
            String strB = b(advertis);
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            try {
                advertis.setAdid(Integer.valueOf(strB).intValue());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static String b(Advertis advertis) {
        if (advertis == null) {
            return null;
        }
        return hu(advertis.getLinkUrl());
    }

    public static String hu(String str) {
        if (TextUtils.isEmpty(str) || !str.contains("ad")) {
            return null;
        }
        String strSubstring = str.substring(str.indexOf(63) + 1);
        if (TextUtils.isEmpty(strSubstring)) {
            return null;
        }
        for (String str2 : strSubstring.split("&")) {
            String[] strArrSplit = str2.split("=");
            if ("ad".equals(strArrSplit[0])) {
                return strArrSplit[1];
            }
        }
        return null;
    }

    public static void a(String str, int i, int i2, String str2, com.ximalaya.ting.android.opensdk.b.c<List<Advertis>> cVar) {
        HashMap map = new HashMap();
        map.put("adspaceid", str);
        map.put("width", i + "");
        map.put("height", i2 + "");
        map.put("apitype", str2);
        try {
            com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().e(map, cVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Intent a(Intent intent, AdShareDataForOpenSDK adShareDataForOpenSDK, boolean z) {
        if (intent == null || adShareDataForOpenSDK == null) {
            return null;
        }
        intent.putExtra("show_share_btn", true);
        intent.putExtra("share_cover_path", adShareDataForOpenSDK.getLinkCoverPath());
        intent.putExtra("share_content", adShareDataForOpenSDK.getLinkContent());
        intent.putExtra("share_title", adShareDataForOpenSDK.getLinkTitle());
        intent.putExtra("share_url", adShareDataForOpenSDK.getLinkUrl());
        if (z) {
            intent.putExtra("is_external_url", adShareDataForOpenSDK.isExternalUrl());
        }
        return intent;
    }

    public static List<Advertis> hv(String str) throws Exception {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        long jOptLong = jSONObject.optLong("responseId");
        String strOptString = jSONObject.optString("data");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        List<Advertis> list = (List) new Gson().fromJson(strOptString, new com.google.gson.c.a<List<Advertis>>() { // from class: com.ximalaya.ting.android.host.manager.c.a.9
        }.getType());
        if (!com.ximalaya.ting.android.host.util.a.l.c(list)) {
            Iterator<Advertis> it = list.iterator();
            while (it.hasNext()) {
                it.next().setResponseId(jOptLong);
            }
        }
        return list;
    }

    public static String aa(List<String> list) {
        return com.ximalaya.ting.android.host.util.a.l.c(list) ? "" : hw(list.remove(0));
    }

    public static String hw(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return EncryptUtil.bH(MainApplication.getMyApplicationContext()).decryptByPublicKey3(MainApplication.getMyApplicationContext(), str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return str;
    }

    public static boolean a(AnchorAlbumAd anchorAlbumAd) {
        if (anchorAlbumAd == null) {
            return false;
        }
        return (TextUtils.isEmpty(anchorAlbumAd.getRealLink()) && TextUtils.isEmpty(anchorAlbumAd.getLinkUrl())) ? false : true;
    }

    public static void a(com.ximalaya.ting.android.host.model.ad.d dVar) {
        if (dVar == null) {
            return;
        }
        if ("home_guess_you_like".equals(dVar.getPositionName()) || "home_recommend_for_you".equals(dVar.getPositionName()) || "guess_you_like".equals(dVar.getPositionName()) || "album_detail_relative_recommend".equals(dVar.getPositionName()) || "track_detail_relative_recommend".equals(dVar.getPositionName()) || "search_result_relative_recommend".equals(dVar.getPositionName())) {
            dVar.setCategoryId(0);
            dVar.setSubcategoryId(0);
            dVar.setKeywordId(null);
        } else if ("home_category_card".equals(dVar.getPositionName())) {
            dVar.setKeywordId(null);
        } else if ("category_recommend".equals(dVar.getPositionName()) || "payable_recommend".equals(dVar.getPositionName()) || "category_keyword".equals(dVar.getPositionName()) || "payable_keyword".equals(dVar.getPositionName())) {
            dVar.setSubcategoryId(0);
        }
    }

    public static void SS() {
        if (com.ximalaya.ting.android.host.util.a.l.J(bXd) || System.currentTimeMillis() - bXe <= 60000 || !com.ximalaya.ting.android.xmutil.f.fN(MainApplication.getMyApplicationContext())) {
            return;
        }
        bXe = System.currentTimeMillis();
        final LinkedHashMap linkedHashMap = new LinkedHashMap(bXd);
        CommonRequestM.statOnlineAd(linkedHashMap.keySet(), new com.ximalaya.ting.android.opensdk.b.c() { // from class: com.ximalaya.ting.android.host.manager.c.a.2
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(Object obj) {
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                a.bXd.putAll(linkedHashMap);
            }
        });
        bXd.clear();
    }

    public static boolean c(Advertis advertis) {
        return (advertis == null || advertis.getClickType() == 2) ? false : true;
    }

    public static String addTsToUrl(String str) {
        if (!bXf || TextUtils.isEmpty(str)) {
            return str;
        }
        if (str.endsWith("/")) {
            return str + "ts-" + System.currentTimeMillis();
        }
        return str + "/ts-" + System.currentTimeMillis();
    }

    public static boolean hx(String str) {
        if (str != null) {
            return str.equals("adse.ximalaya.com") || str.equals("adse.test.ximalaya.com");
        }
        return false;
    }

    public static String an(String str, String str2) {
        if (!bXg) {
            return str;
        }
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("&key=KIxLswbHwd2uzczYUcZm4w*+");
        return str2.equals(com.ximalaya.ting.android.player.n.jr(sb.toString())) ? str : "";
    }

    private static boolean d(Advertis advertis) {
        if (advertis != null) {
            return advertis.getAdtype() == 4 || advertis.getAdtype() == 8 || advertis.getAdtype() == 10014;
        }
        return false;
    }
}
