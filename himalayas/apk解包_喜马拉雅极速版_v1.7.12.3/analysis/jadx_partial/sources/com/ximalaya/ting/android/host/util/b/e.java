package com.ximalaya.ting.android.host.util.b;

import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.loginservice.ConstantsForLogin;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static String cnG = "http://xdcs-collector.ximalaya.com/";
    public static String cnH = "http://adbehavior.ximalaya.com/";
    public static String cnI = "track";
    public static String cnJ = "album";
    public static String cnK = "user";
    public static String cnL = "member";
    public static String cnM = "activity";
    public static String cnN = "activity/vote";
    public static String cnO = "activity/track";
    public static String cnP = "special";
    public static String cnQ = "link";
    public static String cnR = "rank";
    public static String cnS = "personallive";
    public static String cnT = "http://3rd.ximalaya.com/point-thirdparty/duiba/url/create";
    private static volatile e cnU;
    private final String cnV = "http://pns.ximalaya.com/";
    private final String cnW = "http://pns.ximalaya.com/";
    private final String cnX = "http://mobile.ximalaya.com/";
    private final String SERVER_NET_ADDRESS_S = "https://mobile.ximalaya.com/";
    private final String cnY = "http://m.ximalaya.com/";
    private final String cnZ = "https://m.ximalaya.com/";
    private final String coa = "http://adse.ximalaya.com/";
    private final String cob = "http://ad.ximalaya.com/";
    private final String coc = "http://activity.ximalaya.com/";
    private final String cod = "http://hybrid.ximalaya.com/";
    private final String coe = "http://hybrid.uat.ximalaya.com/";
    private final String cof = "http://upload.ximalaya.com/";
    private final String cog = "http://zhubo.ximalaya.com/";
    private final String coh = "https://api.ximalaya.com/";
    private final String coi = "http://mcd.ximalaya.com/";
    private final String coj = "https://passport.ximalaya.com/";
    private final String cok = "http://passport.ximalaya.com/";
    private final String col = "http://search.ximalaya.com/";

    /* JADX INFO: renamed from: com, reason: collision with root package name */
    private final String f4965com = "http://location.ximalaya.com/";
    private final String con = "http://192.168.1.173:92/";
    private final String coo = "http://ar.ximalaya.com/";
    private final String cop = "http://ar.uat.ximalaya.com/";
    private final String coq = "http://www.ximalaya.com/";
    private final String cor = "http://mp.ximalaya.com/";
    private final String cos = "http://adwelfare.ximalaya.com/";
    private final String cot = "http://hotline.ximalaya.com/";
    private final String cou = "http://ifm.ximalaya.com/recsys-stream-query/";
    private final String cov = "http://ifm.uat.ximalaya.com/recsys-stream-query/";
    private final String cow = "http://ifm.ximalaya.com/recsys-negative-service/";
    private final String cox = "http://ifm.test.ximalaya.com/recsys-negative-service/";
    private final String coy = "http://live.ximalaya.com/live-web/v1/";
    private final String coz = "http://live.test.ximalaya.com/live-web/v1/";
    private final String coA = "http://live.ximalaya.com/live-web/v2/";
    private final String coB = "http://live.test.ximalaya.com/live-web/v2/";
    private final String coC = "http://live.ximalaya.com/live-web/v4/";
    private final String coD = "http://live.test.ximalaya.com/live-web/v4/";
    private final String coE = "http://zhubo.test.ximalaya.com/";
    private final String coF = "http://m.test.ximalaya.com/";
    private final String coG = "http://teambition.ximalaya.com/";
    private final String coH = "http://teambitionfile.ximalaya.com/";
    private final String MEIZU_TOKEN_URL = "https://open-api.flyme.cn/oauth/token?";

    public String ach() {
        return "http://mobile.ximalaya.com/persona-web/addTags";
    }

    public String adi() {
        return "https://open-api.flyme.cn/oauth/token?";
    }

    public static e aad() {
        if (cnU == null) {
            synchronized (e.class) {
                if (cnU == null) {
                    cnU = new e();
                }
            }
        }
        return cnU;
    }

    public static String aae() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("https://mpay.ximalaya.com/mobile/track/pay/", "http://mpay.dev.test.ximalaya.com/mobile/track/pay/", "https://mpay.uat.ximalaya.com/mobile/track/pay/");
    }

    public static String aaf() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("https://mpay.ximalaya.com/mobile/track/pay/download/", "http://mpay.dev.test.ximalaya.com/mobile/track/pay/download/", "https://mpay.uat.ximalaya.com/mobile/track/pay/download/");
    }

    public String aag() {
        return aai() + "discovery-firstpage/headline/trackItems/ts-";
    }

    public static String aah() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://audio.pay.xmcdn.com/download/");
    }

    public void kX(int i) {
        c.environmentId = i;
        com.sina.util.dnscache.a.environmentId = i;
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(BaseApplication.getMyApplicationContext())) {
            com.ximalaya.ting.android.opensdk.player.a.mh(c.environmentId);
        }
        if (i == 1) {
            com.ximalaya.ting.android.configurecenter.d.Hu().switchEnvironment(BaseApplication.getMyApplicationContext(), 1);
            com.ximalaya.ting.android.firework.b.HU().setEnvironment(1);
        } else {
            com.ximalaya.ting.android.configurecenter.d.Hu().switchEnvironment(BaseApplication.getMyApplicationContext(), 4);
            com.ximalaya.ting.android.firework.b.HU().setEnvironment(4);
        }
        if (i == 1) {
            ConstantsForLogin.environmentId = 1;
        } else if (i == 4) {
            ConstantsForLogin.environmentId = 2;
        } else if (i == 6) {
            ConstantsForLogin.environmentId = 3;
        }
        com.ximalaya.ting.android.host.manager.ad.c.YK();
    }

    public String aai() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://mobile.ximalaya.com/");
    }

    public String getServerNetSAddressHost() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("https://mobile.ximalaya.com/");
    }

    public String aaj() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://ops.ximalaya.com/");
    }

    public String aak() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://hybrid.ximalaya.com/", "http://m.test.ximalaya.com/", "http://hybrid.uat.ximalaya.com/");
    }

    public String aal() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://pns.ximalaya.com/");
    }

    public String aam() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://adse.ximalaya.com/");
    }

    public String aan() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://ad.ximalaya.com/");
    }

    public String aao() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://upload.ximalaya.com/");
    }

    public String aap() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://activity.ximalaya.com/");
    }

    public String aaq() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://hybrid.ximalaya.com/");
    }

    public String aar() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("https://api.ximalaya.com/app/check_js_api");
    }

    public String aas() {
        return adf() + "live-web/v1/";
    }

    public String aat() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://location.ximalaya.com/location-web/");
    }

    public String aau() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://search.ximalaya.com/");
    }

    public String aav() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://m.ximalaya.com/");
    }

    public String aaw() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl(cnG);
    }

    public String aax() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl(cnH);
    }

    public String aay() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("https://passport.ximalaya.com/");
    }

    public String aaz() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://mp.ximalaya.com/");
    }

    public String aaA() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://hotline.ximalaya.com/");
    }

    public String aaB() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://mp.ximalaya.com/");
    }

    public String aaC() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://ifm.ximalaya.com/recsys-stream-query/", "http://ifm.ximalaya.com/recsys-stream-query/", "http://ifm.uat.ximalaya.com/recsys-stream-query/");
    }

    public String aaD() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://ifm.ximalaya.com/recsys-negative-service/");
    }

    public String aaE() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("https://passport.ximalaya.com/");
    }

    public String aaF() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://adwelfare.ximalaya.com/");
    }

    public String aaG() {
        return adf() + "live-web/v2/";
    }

    public String aaH() {
        return adf() + "live-web/v5/";
    }

    public String aaI() {
        String strAaj = aaj();
        if (com.ximalaya.ting.android.opensdk.a.a.environmentId == 1) {
            strAaj = aai();
        }
        return strAaj + "butler-portal/versionCheck/ts-" + System.currentTimeMillis();
    }

    public String getLocation() {
        return aat() + "location";
    }

    public String aaJ() {
        return aai() + "mobile/api1/point/query";
    }

    public String aaK() {
        return aaq() + "mobile/album/subscribe/batch";
    }

    public String aaL() {
        return aai() + "mobile/api1/point/config";
    }

    public String aaM() {
        return aai() + "mobile/others/ca/album/track";
    }

    public String aaN() {
        return aai() + "mobile/others/album/track";
    }

    public String aaO() {
        return aai() + "mobile/my/album/track";
    }

    public String aaP() {
        return aap() + "activity-web/activity";
    }

    public String aaQ() {
        return aau() + "front/v1";
    }

    public String aaR() {
        return aas() + "getTopRadiosList";
    }

    public String aaS() {
        return aas() + "getRadiosListByType";
    }

    public String aaT() {
        return aas() + "getProvinceList";
    }

    public String aaU() {
        return aas() + "getHomePageRadiosList";
    }

    public String aaV() {
        return aai() + "mobile/track/baseInfo/list/" + System.currentTimeMillis();
    }

    public String aaW() {
        return aav() + "vip/check/user/ts-" + System.currentTimeMillis();
    }

    public String aaX() {
        return aai() + "v1/track/baseInfo";
    }

    public String aaY() {
        return aai() + "mobile/discovery/v2/rankingList/group";
    }

    public String aaZ() {
        return aai() + "mobile/discovery/v2/rankingList/track";
    }

    public String aba() {
        return aai() + "mobile/discovery/v3/rankingList/track";
    }

    public String abb() {
        return aai() + "mobile/discovery/v1/rank/album";
    }

    public String abc() {
        return aai() + "mobile/discovery/v3/rankingList/album";
    }

    public String abd() {
        return aai() + "mobile/v1/artist/tracks";
    }

    public String abe() {
        return aai() + "mobile/others/ca/homePage";
    }

    public String abf() {
        return aai() + "mobile/others/live";
    }

    public String abg() {
        return aai() + "mobile/v1/artist/albums";
    }

    public String abh() {
        return aai() + "mobile/v1/my/albums";
    }

    public String abi() {
        return aai() + "mobile/v1/artist/favorites/track";
    }

    public String abj() {
        return aai() + "subscribe/album/subscribe/create";
    }

    public String abk() {
        return aai() + "subscribe/album/subscribe/batch";
    }

    public String abl() {
        return aai() + "subscribe/album/subscribe/delete";
    }

    public String abm() {
        return aai() + "mobile/follow";
    }

    public String abn() {
        return aai() + "mobile/sync/get";
    }

    public String abo() {
        return aai() + "mobile/follow";
    }

    public String abp() {
        return aai() + "subscribe/v3/subscribe/list";
    }

    public String abq() {
        return aai() + "mobile-driving-mode/mobile/drivingMode/match";
    }

    public String abr() {
        return aai() + "mobile-driving-mode/mobile/drivingMode/record";
    }

    public String abs() {
        return aaC() + "recsys/onekey/rec/scene/query";
    }

    public String abt() {
        return aai() + "mobile-album/album/video";
    }

    public String abu() {
        return aai() + "mobile/sync/";
    }

    public String abv() {
        return aai() + "mobile/favorite/track";
    }

    public String abw() {
        return aai() + "mobile/v1/share/client/stat";
    }

    public String abx() {
        return aai() + "thirdparty-share/share/stat";
    }

    public String jS(String str) {
        if (cnR.equalsIgnoreCase(str)) {
            return acJ();
        }
        if (cnL.equals(str)) {
            return acK();
        }
        if (cnS.equalsIgnoreCase(str)) {
            return acL();
        }
        return aai() + "mobile/v1/" + str + "/share/content";
    }

    public String aby() {
        return aai() + "mobile/api1/point/query/multi/earn/rest";
    }

    public String abz() {
        return aai() + "mobile/track";
    }

    public String abA() {
        return aai() + "m/follow_status";
    }

    public String abB() {
        return aai() + "m/prelisten";
    }

    public String abC() {
        return aai() + "discovery-firstpage/guessYouLike/list";
    }

    public String abD() {
        return aas() + "getProgramSchedules";
    }

    public String abE() {
        return aai() + "mobile/auth/bindStatus";
    }

    public String abF() {
        return aai() + "mobile/logout";
    }

    public String abG() {
        return aai() + "passport/mobile/security/modifyPwd";
    }

    public String abH() {
        return aai() + "mobile/track/relation";
    }

    public String abI() {
        return aai() + "mobile/api1/upload/albums";
    }

    public String abJ() {
        return aai() + "mobile/report/content/query";
    }

    public String abK() {
        return aai() + "mobile/report/track/create";
    }

    public String abL() {
        return aai() + "mobile/report/album/create";
    }

    public String abM() {
        return aai() + "passport/mobile/getVerifyCode";
    }

    public String abN() {
        return aai() + "mobile/user/account";
    }

    public String abO() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://3rd.ximalaya.com/point-thirdparty/duiba/url/create", "http://3rd.ximalaya.com/point-thirdparty/duiba/url/create", "http://3rd.uat.ximalaya.com/point-thirdparty/duiba/url/create");
    }

    public String abP() {
        return aai() + "mobile/category/upload";
    }

    public String abQ() {
        return aai() + "mobile/v1/auth/invite";
    }

    public String abR() {
        return aai() + "mobile/message/invite/content";
    }

    public String abS() {
        return aai() + "mobile/friendship/unregister";
    }

    public String abT() {
        return aai() + "mobile/user/profile";
    }

    public String abU() {
        return aai() + "mobile/pns/cb";
    }

    public String abV() {
        return aaw() + "api/v1/statistics";
    }

    public String abW() {
        return aaw() + "api/v1/cdnAndroid";
    }

    public String abX() {
        return aaw() + "api/v1/endata";
    }

    public String abY() {
        return aax() + "api/v1/adRealTime";
    }

    public String abZ() {
        return aaw() + "api/v1/realtime";
    }

    public String aca() {
        return aaw() + "api/info/registerFlow";
    }

    public String acb() {
        return aaw() + "nyx/v1/offline/track/statistic/android";
    }

    public String acc() {
        return aaw() + "api/info/traffic";
    }

    public String acd() {
        return aai() + "mobile/header/upload";
    }

    public String ace() {
        return aai() + "mobile/appBackground/upload";
    }

    public String acf() {
        return aaE() + "friendship-mobile/v1/contacts/upload";
    }

    public String acg() {
        return aam() + "ting/loading";
    }

    public String aci() {
        return aai() + "csrv/coldboot/v1/posted";
    }

    public String acj() {
        return aai() + "mobile/switch/app_set";
    }

    public String ack() {
        return aai() + "mobile/resume";
    }

    public String acl() {
        return aai() + "m/explore_track_list";
    }

    public String acm() {
        return adh() + "appskin/skinUrl";
    }

    public String acn() {
        return aai() + "mobile/anchor_backend";
    }

    public String aco() {
        return aai() + "m/album_subscribe_status";
    }

    public String acp() {
        return aai() + "mobile/playlist/album";
    }

    public String acq() {
        return aai() + "subscribe/v3/subscribe/list";
    }

    public String acr() {
        return aai() + "subscribe/v6/subscribe/list";
    }

    public String acs() {
        return aai() + "feed/v1/feed/event/delete";
    }

    public String act() {
        return aal() + "pns-portal/push/receive";
    }

    public String acu() {
        return aal() + "pns-portal/push/click";
    }

    public String acv() {
        return aai() + "m/explore_album_list";
    }

    public String acw() {
        return aam() + "soundPatch";
    }

    public String acx() {
        return aai() + "mobile/discovery/v1/recommend/bulletArea";
    }

    public String acy() {
        return aai() + "mobile/discovery/v2/tabs";
    }

    public String acz() {
        return aai() + "discovery-category/customCategories/";
    }

    public String acA() {
        return aai() + "passport/token/login";
    }

    public String acB() {
        return aai() + "mobile/v1/download/record";
    }

    public String acC() {
        return aai() + "mobile/track/delete";
    }

    public String acD() {
        return aai() + "fmobile-album/playlist/album/page";
    }

    public String acE() {
        return aaB() + "xmacc/mysubaccount/v1";
    }

    public String acF() {
        return aaB() + "xmacc/help/index/android";
    }

    public String acG() {
        return aaB() + "payable/order/placeorder/v1";
    }

    public String acH() {
        return aaB() + "payable/order/placeorder/album/v2";
    }

    public String acI() {
        return aai() + "mobile/discovery/v2/category/metadatas";
    }

    public String acJ() {
        return aai() + "mobile/discovery/v3/rankingList/shareContent";
    }

    public String acK() {
        return aai() + "thirdparty-portal/v1/document/memberFind";
    }

    public String acL() {
        return aai() + "thirdparty-portal/v1/document/liveFind";
    }

    public String acM() {
        return aai() + "mobile/user/infos";
    }

    public String acN() {
        return aai() + "mobile/report/album/commentAndReply";
    }

    public String acO() {
        return aas() + PlayableModel.KIND_RADIO;
    }

    public String acP() {
        return aai() + "lamia/v1/recommend/radio";
    }

    public String acQ() {
        return aaF() + "syncpromo";
    }

    public String acR() {
        return aaB() + "payable/order/placeorder/whole/album/v3";
    }

    public String acS() {
        return aaH() + "homepage";
    }

    public String acT() {
        return aaG() + "radio/hot";
    }

    public String acU() {
        return aai() + "mobile/track/images";
    }

    public String acV() {
        return aai() + "mobile/discovery/v3/recommend/guessYouLike/unlogin";
    }

    public String acW() {
        return aai() + "fmobile-track/track/extendInfo";
    }

    public String acX() {
        return aai() + "mobile/discovery/v3/category/keyword/albums";
    }

    public String acY() {
        return aai() + "m/subject_detail";
    }

    public String acZ() {
        return aaG() + "radio/category";
    }

    public String ada() {
        return aas() + "radio/local";
    }

    public String adb() {
        return aaG() + "radio/favoritelist";
    }

    public String adc() {
        return aaG() + "radio/national";
    }

    public String add() {
        return aaG() + "radio/province";
    }

    public String ade() {
        return aaG() + "radio/network";
    }

    public String adf() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://live.ximalaya.com/");
    }

    public final String adg() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://play.ximalaya.com");
    }

    public String adh() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://mobile.ximalaya.com/");
    }

    public String adj() {
        return aai() + "product/v9/album/rich";
    }

    public String adk() {
        return aai() + "product/v9/album/rich";
    }

    public String adl() {
        return aai() + "mobile/album/paid/info";
    }

    public String adm() {
        return aai() + "mobile/v1/album/info";
    }

    public String adn() {
        return aai() + "mobile/studio/album/update";
    }

    public String ado() {
        return aai() + "mobile/nonce/app";
    }

    public String adp() {
        return aay() + "xthirdparty-toolkit-web/nonce/";
    }

    public String adq() {
        return aay() + "xthirdparty-toolkit-web/weixin/10/sendMessage";
    }

    public String adr() {
        return aai() + "mobile/v1/no_read";
    }

    public String ads() {
        return aaz() + "membership/order/placeorder/v1";
    }

    public String adt() {
        return aai() + "thirdparty-portal/v1/document/inviteFind";
    }

    public String adu() {
        return aaB() + "xmacc/xipay";
    }

    public String adv() {
        return aaC() + "recsys/stream/load";
    }

    public String adw() {
        return aaC() + "recsys/stream/query";
    }

    public String adx() {
        return aaC() + "recsys/stream/feed";
    }

    public String ady() {
        return aaC() + "recsys/stream/dislike";
    }

    public String adz() {
        return aai() + "mobile/download/v1/album/paid";
    }

    public String adA() {
        return aai() + "fmobile-download/download/album/";
    }

    public String ay(String str, String str2) {
        return aai() + "fmobile-download/download/" + str + "/track/" + str2 + "/ts-" + System.currentTimeMillis();
    }

    public String adB() {
        return aai() + "mobile/download/v2/order/sync/ts-" + System.currentTimeMillis();
    }

    public String adC() {
        return aan() + "adrecord/nonce/active";
    }

    public String adD() {
        return aan() + "adrecord/signature/channel";
    }

    public String adE() {
        return aam() + "ting/quit";
    }

    public String adF() {
        return aai() + "thirdparty-portal/v1/document/coupon/album";
    }

    public String adG() {
        return aai() + "thirdparty-portal/v1/document/coupon/activity";
    }

    public String adH() {
        return aai() + "thirdparty-share/share";
    }

    public String adI() {
        return aai() + "nyx/v1/history/query/android";
    }

    public String adJ() {
        return aaw() + "nyx/v1/history/merge/android";
    }

    public String adK() {
        return aaw() + "nyx/v1/history/delete/android";
    }

    public String adL() {
        return aaw() + "nyx/v1/history/batchDelete/android";
    }

    public String adM() {
        return aaw() + "nyx/v1/history/clear/android";
    }

    public String adN() {
        return aaw() + "nyx/v1/history/offlineAdd/android";
    }

    public String adO() {
        return aaw() + "nyx/v1/track/count/android";
    }

    public String adP() {
        return aaw() + "nyx/v2/track/count/android";
    }

    public String adQ() {
        return aaw() + "nyx/v3/track/count/android";
    }

    public String adR() {
        return aaw() + "nyx/v1/track/statistic/android";
    }

    public String adS() {
        return aaw() + "nyx/v2/track/statistic/android";
    }

    public String adT() {
        return aaw() + "nyx/v1/anchorlive/statistic/android";
    }

    public String adU() {
        return aaw() + "nyx/v2/anchorlive/statistic/android";
    }

    public String adV() {
        return aaw() + "nyx/v1/radio/count/android";
    }

    public String adW() {
        return aaw() + "nyx/v2/radio/count/android";
    }

    public String adX() {
        return aaw() + "nyx/v1/radio/statistic/android";
    }

    public String adY() {
        return aaw() + "nyx/v2/radio/statistic/android";
    }

    public String adZ() {
        return aaw() + "nyx/v1/video/statistic/android";
    }

    public String aea() {
        return aaw() + "nyx/v2/video/statistic/android";
    }

    public String aeb() {
        return aaw() + "nyx/v1/show/statistic/android";
    }

    public String aec() {
        return aaw() + "nyx/v2/show/statistic/android";
    }

    public String aed() {
        return aaw() + "nyx/v1/activitylive/count/android";
    }

    public String aee() {
        return aaw() + "nyx/v2/activitylive/count/android";
    }

    public String aef() {
        return aaw() + "nyx/v1/activitylive/statistic/android";
    }

    public String aeg() {
        return aaw() + "nyx/v2/activitylive/statistic/android";
    }

    public String aeh() {
        return aai() + "mobile/discovery/v1/rankGroup/info";
    }

    public String aei() {
        return aai() + "mobile/discovery/v1/rank/album";
    }

    public String aej() {
        return aai() + "discovery-category/aggregateRankList/v2/AggregateRankListTabs";
    }

    public String aek() {
        return aai() + "discovery-category/aggregateRankList/concreteRankList";
    }

    public String ael() {
        return aai() + "mobile/user/infos";
    }

    public String aem() {
        return aai() + "mobile/chatlist/infos";
    }

    public String aen() {
        return aaB() + "payable/wiretap";
    }

    public String aeo() {
        return aai() + "thirdparty-portal/v1/document/query";
    }

    public String aep() {
        return aaB() + "rfd/order/{merchantOrderNo}/refund";
    }

    public String aeq() {
        return aaB() + "rfd/refund/{refundId}/cancel";
    }

    public String aer() {
        return aat() + "v1/locateCallNum";
    }

    public String aes() {
        return aai() + "subscribe/v3/subscribe/paylike/statcount";
    }

    public String aet() {
        return aau() + "front/v1/abtest";
    }

    public String aeu() {
        return aau() + "hotWordBillboard/tab/abTest";
    }

    public String aev() {
        return aai() + "nuwa-portal/check/h5/" + System.currentTimeMillis();
    }

    public String aew() {
        return aai() + "thirdparty-share/transfer";
    }

    public String aex() {
        return aai() + "thirdparty-portal/v1/youzan/initToken";
    }

    public String aey() {
        return aai() + "thirdparty-portal/v1/youzan/login";
    }

    public String aez() {
        return aai() + "thirdparty-portal/v1/youzan/logout";
    }

    public String aeA() {
        return aam() + "focusPicture";
    }

    public String aeB() {
        return aai() + "chaos-notice-web/v1/message/preview/list";
    }

    public String aeC() {
        return aai() + "mobile/user/official/list";
    }

    public String aeD() {
        return aai() + "persona/queryInterestCard";
    }

    public String aeE() {
        return aav() + "grade-web/views/grade";
    }

    public String aeF() {
        return aaq() + "hybrid/api/layout/addv/entry";
    }

    public String getAccessToken() {
        return aai() + "thirdparty-portal/v1/xm/auth/login";
    }

    public String aeG() {
        return c.environmentId == 1 ? "http://live.ximalaya.com/xchat-login/queryaddr" : "http://live.test.ximalaya.com/xchat-login/queryaddr";
    }

    public String aeH() {
        return aak() + "music-web/client/useOrDownMusic";
    }

    public String aeI() {
        return 1 == c.environmentId ? "http://mpay.weike.ximalaya.com/weikemsg-web/v1/audio/queryaddr" : "http://mpay.dev.test.ximalaya.com/weikemsg-web/v1/audio/queryaddr";
    }

    public String aeJ() {
        return aai() + "thirdparty-share/share";
    }

    public String aU(long j) {
        return aae() + "video/" + j + "/ts-" + System.currentTimeMillis();
    }

    public String aeK() {
        return aai() + "freeflow/unicom/query";
    }

    public String aeL() {
        StringBuffer stringBuffer = new StringBuffer(aeN());
        stringBuffer.append("dub/query/hotMaterialDetails/ts-");
        stringBuffer.append(System.currentTimeMillis());
        return stringBuffer.toString();
    }

    public String aeM() {
        StringBuffer stringBuffer = new StringBuffer(aeN());
        stringBuffer.append("dub/query/materialInfosByType/ts-");
        stringBuffer.append(System.currentTimeMillis());
        return stringBuffer.toString();
    }

    private String aeN() {
        return com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("http://hybrid.ximalaya.com/dub-web/");
    }

    public String aeO() {
        return aai() + "thirdparty-share/share";
    }

    public String aeP() {
        return aai() + "thirdparty-share/share/content";
    }

    public String aeQ() {
        return aai() + "mobile/album/recommend/list/user";
    }

    private String aeR() {
        return aai() + "microlesson-web/v1/";
    }

    public String g(long j, int i) {
        if (i == 1) {
            return aeR() + "cps/series/" + j;
        }
        return aeR() + "cps/lesson/" + j;
    }

    public String aeS() {
        return aai() + "thirdparty-share/shareCommand";
    }

    public String aeT() {
        return aav() + "vip/alipay/callback";
    }

    public String aeU() {
        if (1 == com.ximalaya.ting.android.opensdk.a.a.environmentId) {
            return "https://ximalaya.com/xmcaptcha-service/getCaptcha/ts-" + System.currentTimeMillis();
        }
        return "https://test.ximalaya.com/xmcaptcha-service/getCaptcha/ts-" + System.currentTimeMillis();
    }

    public String aeV() {
        return 1 == com.ximalaya.ting.android.opensdk.a.a.environmentId ? "https://ximalaya.com/xmcaptcha-service/captchaImg/" : "https://test.ximalaya.com/xmcaptcha-service/captchaImg/";
    }

    public String aeW() {
        if (1 == com.ximalaya.ting.android.opensdk.a.a.environmentId) {
            return "https://ximalaya.com/xmcaptcha-service/checkCaptcha/ts-" + System.currentTimeMillis();
        }
        return "https://test.ximalaya.com/xmcaptcha-service/checkCaptcha/ts-" + System.currentTimeMillis();
    }

    public String aeX() {
        return aai() + "mobile/privacy/policy/agree";
    }

    public String aeY() {
        return aai() + "mobile/privacy/policy/query/";
    }

    public String aeZ() {
        return aau() + "hotWordBillboard";
    }

    public String afa() {
        return aai() + "discovery-category/aggregateRankList/playPageRankList";
    }

    public String afb() {
        return aai() + "mobile/listenlist/playlist/page";
    }

    public String afc() {
        return aai() + "mobile-album/playlist/recommend";
    }

    public String getActivityUrl() {
        return aai() + "thirdparty-share/queryActivityUrl";
    }

    public String afd() {
        return aai() + "freeflow/chinaMobile/flowPkgInfo/query";
    }

    public String afe() {
        return aaq() + "dub-web/theme/getRecentTrack";
    }

    public String aff() {
        return aaq() + "dub-web/theme/queryTemplate";
    }

    public String afg() {
        return aai() + "mobile-dub-track/dubTrack/query/myworks";
    }

    public String afh() {
        return aaq() + "dub-web/square/query/rankData/ts-" + System.currentTimeMillis();
    }

    public String afi() {
        return aai() + "mobile/settings/skipsegment/get/";
    }

    public String afj() {
        return aai() + "mobile/settings/skipsegment/set/";
    }

    public String afk() {
        return aaq() + "hybrid/api/newUserCheckIn/saveAppOpenTime";
    }

    public String afl() {
        return aai() + "mobile/settings/switch/get/ts-" + System.currentTimeMillis();
    }

    public String afm() {
        return aai() + "mobile/settings/switch/set";
    }

    public String afn() {
        return aaE() + "friendship-mobile/nonce";
    }

    public String afo() {
        return aai() + "thirdparty-share/share/friend";
    }

    public String afp() {
        return aai() + "mobile/settings/set";
    }

    public String afq() {
        return aaC() + "recsys/onekey/rec/new/query";
    }

    public static String afr() {
        return aad().aau() + "speed/hotword/list";
    }

    public String afs() {
        return aai() + "fmobile-album/album/page";
    }

    public String aft() {
        return aai() + "fmobile-album/album/track";
    }

    public String afu() {
        return afs();
    }

    public String afv() {
        return aai() + "fmobile-track/fmobile/track/baseInfo/" + System.currentTimeMillis();
    }

    public String afw() {
        return aaD() + "recsys/dislike";
    }

    public String jT(String str) {
        return aav() + "explore/subject_detail?id=" + str + "&_slide=1";
    }

    public String afx() {
        return aai() + "discovery-category/keyword/metadatas";
    }

    public String afy() {
        return aai() + "pizza-category/category/categoryFeed";
    }

    public String afz() {
        return aav() + "starwar/task/listen/serverTime";
    }

    public String afA() {
        return aav() + "speed/web-earn/account/newer";
    }

    public String afB() {
        return aav() + "speed/web-earn/task/fast-withdraw";
    }

    public String afC() {
        return aav() + "speed/task-center/task/finish";
    }

    public String afD() {
        return getServerNetSAddressHost() + "pizza-category/activity/querySetting";
    }

    public String afE() {
        return getServerNetSAddressHost() + "pizza-category/activity/getAward";
    }

    public String afF() {
        return getServerNetSAddressHost() + "pizza-category/ball/generateBall";
    }

    public String afG() {
        return getServerNetSAddressHost() + "pizza-category/activity/awardMultiple";
    }

    public String afH() {
        return getServerNetSAddressHost() + "pizza-category/ball/saveListenTime";
    }

    public String afI() {
        return aai() + "pizza-category/user/queryTrait";
    }

    public String afJ() {
        return aav() + "speed/task-center/ad/token";
    }

    public String afK() {
        return aav() + "speed/task-center/ad/score";
    }

    public String afL() {
        return aai() + "pizza-category/activity/getAward";
    }

    public String afM() {
        return aai() + "pizza-category/activity/querySetting";
    }

    public String afN() {
        return aan() + "ad-channel/v1/query/iting";
    }

    public String afO() {
        return aav() + "business-vip-presale-web/speed/product/page/" + System.currentTimeMillis() + "?orderSource=speed_VipNoAd_SoundPage_VipNoAdTips";
    }

    public String afP() {
        return aai() + "pizza-category/lite/index/football2?key=speedBootTip";
    }
}
