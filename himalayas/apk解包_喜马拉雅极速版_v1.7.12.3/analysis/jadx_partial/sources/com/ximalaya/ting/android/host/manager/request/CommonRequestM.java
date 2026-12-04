package com.ximalaya.ting.android.host.manager.request;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.support.v4.app.FragmentActivity;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import com.coloros.mcssdk.mode.CommandMessage;
import com.coloros.mcssdk.mode.Message;
import com.google.gson.Gson;
import com.google.gson.t;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.tencent.bugly.Bugly;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.umeng.analytics.MobclickAgent;
import com.umeng.commonsdk.UMConfigure;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.detect.PhoneGrade;
import com.ximalaya.ting.android.encryptservice.EncryptUtil;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.c.o;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.framework.g.u;
import com.ximalaya.ting.android.framework.g.y;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.activity.web.WebActivity;
import com.ximalaya.ting.android.host.data.model.live.RadioM;
import com.ximalaya.ting.android.host.data.model.live.ScheduleM;
import com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragment;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.host.model.ad.BannerModel;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.model.album.p;
import com.ximalaya.ting.android.host.model.album.w;
import com.ximalaya.ting.android.host.model.b.f;
import com.ximalaya.ting.android.host.model.b.k;
import com.ximalaya.ting.android.host.model.earn.r;
import com.ximalaya.ting.android.host.model.search.SearchHotList;
import com.ximalaya.ting.android.host.model.search.SearchHotWord;
import com.ximalaya.ting.android.host.model.search.h;
import com.ximalaya.ting.android.host.model.setting.InterestCardSwitchInfo;
import com.ximalaya.ting.android.host.model.track.OneKeyTrackNew;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.host.service.UpdateService;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.b.e;
import com.ximalaya.ting.android.host.util.v;
import com.ximalaya.ting.android.host.xdcs.i;
import com.ximalaya.ting.android.host.xdcs.j;
import com.ximalaya.ting.android.loginservice.LoginRequest;
import com.ximalaya.ting.android.loginservice.LoginService;
import com.ximalaya.ting.android.loginservice.LoginUrlConstants;
import com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin;
import com.ximalaya.ting.android.opensdk.httputil.Config;
import com.ximalaya.ting.android.opensdk.httputil.m;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.opensdk.model.advertis.AdvertisList;
import com.ximalaya.ting.android.opensdk.model.album.SubordinatedAlbum;
import com.ximalaya.ting.android.opensdk.model.live.program.Program;
import com.ximalaya.ting.android.opensdk.model.live.radio.Radio;
import com.ximalaya.ting.android.opensdk.model.live.schedule.Schedule;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerService;
import com.ximalaya.ting.android.player.n;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.zip.GZIPOutputStream;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.q;
import okhttp3.s;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CommonRequestM implements com.sina.util.dnscache.net.c.a {
    private static final int MAX_COOKIE_SIZE = 1024;
    public static String mAndroidId;
    protected static Context mContext;
    private static VerifyCodeDialogFragment verifyCodeDialogFragment;
    private long lastRequestLoginCheckTime;
    public static Handler mHandler = new Handler(Looper.getMainLooper());
    protected static com.ximalaya.ting.android.host.manager.request.a delivery = new com.ximalaya.ting.android.host.manager.request.a(mHandler);
    private static ExecutorService mExecutorService = y.fJ("commonrequest_pretreatment_thread");
    public static String dInfo = "";
    public static String UMID = "";
    private static int URL_MAX_LENGTH = Message.MESSAGE_BASE;
    private static volatile int mRetryActivateCount = 0;
    private String mVersionName = "";
    private String mUmengChannel = "";
    private String mPackageName = "";
    private String mMobileOperatorName = "";
    private String mMac = "";
    private String mNetWorkType = "";
    private String mUserAgent = "";

    /* JADX INFO: loaded from: classes2.dex */
    public interface b<T> {
        T success(String str) throws Exception;
    }

    private static void checkIsLogin(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Boolean> cVar) {
    }

    public static void getLocalUserInfo() {
    }

    public void getSkinInfo() {
    }

    static /* synthetic */ int access$1408() {
        int i = mRetryActivateCount;
        mRetryActivateCount = i + 1;
        return i;
    }

    protected CommonRequestM() {
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class a {
        private static final CommonRequestM chd = new CommonRequestM();
    }

    public static CommonRequestM getInstanse() {
        return a.chd;
    }

    public void init(Context context) {
        mContext = context.getApplicationContext();
    }

    public static void getSearchGuide(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<SearchHotWord>> cVar) {
        e.aad();
        baseGetRequest(e.afr(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<SearchHotWord>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.1
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<SearchHotWord> success(String str) {
                try {
                    com.ximalaya.ting.android.host.model.e.b<SearchHotWord> bVar = new com.ximalaya.ting.android.host.model.e.b<>(str, SearchHotWord.class, "hotWordList");
                    com.ximalaya.ting.android.host.model.e.b bVar2 = new com.ximalaya.ting.android.host.model.e.b(str, SearchHotWord.class, "liveWordList");
                    if (bVar.getList() != null && !l.c(bVar.getList()) && !l.c(bVar2.getList())) {
                        bVar.getList().addAll(bVar2.getList());
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has(com.ximalaya.ting.android.host.xdcs.a.b.IS_NEW_USER)) {
                        bVar.setExtraData(Boolean.valueOf(jSONObject.optBoolean(com.ximalaya.ting.android.host.xdcs.a.b.IS_NEW_USER)));
                    }
                    return bVar;
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }
        });
    }

    public static void getRankTrackList(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.q.b<TrackM>> cVar) {
        final Map<String, String> mapMainAppToOpenSDKParams = mainAppToOpenSDKParams(map, e.aad().aaZ());
        baseGetRequest(e.aad().aaZ(), map, cVar, new b<com.ximalaya.ting.android.host.model.q.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.112
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iv, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.q.b<TrackM> success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                com.ximalaya.ting.android.host.model.q.b<TrackM> bVar = new com.ximalaya.ting.android.host.model.q.b<>(str, TrackM.class, "list");
                mapMainAppToOpenSDKParams.put("total_page", String.valueOf(bVar.getMaxPageId()));
                bVar.setParams(mapMainAppToOpenSDKParams);
                return bVar;
            }
        });
    }

    public static void getSubjectDetail(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.data.model.g.a> cVar) {
        baseGetRequest(e.aad().acY(), map, cVar, new b<com.ximalaya.ting.android.host.data.model.g.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.187
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: jb, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.data.model.g.a success(String str) throws Exception {
                return (com.ximalaya.ting.android.host.data.model.g.a) new Gson().fromJson(str, new com.google.gson.c.a<com.ximalaya.ting.android.host.data.model.g.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.187.1
                }.getType());
            }
        });
    }

    public static void getShareContentNew(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.share.b> cVar) {
        baseGetRequest(e.aad().aeO(), map, cVar, new b<com.ximalaya.ting.android.host.model.share.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.198
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ii, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.share.b success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                return (com.ximalaya.ting.android.host.model.share.b) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.share.b.class);
            }
        });
    }

    public static void getShareContent(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.share.b> cVar) {
        baseGetRequest(e.aad().aeP(), map, cVar, new b<com.ximalaya.ting.android.host.model.share.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.209
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ii, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.share.b success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                return (com.ximalaya.ting.android.host.model.share.b) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.share.b.class);
            }
        });
    }

    @Override // com.sina.util.dnscache.net.c.a
    public String getCommonCookieInner() {
        try {
            return getCommonCookie(-1);
        } catch (Exception unused) {
            return "";
        }
    }

    public static void getRankTrackListV3(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.q.b> cVar) {
        final Map<String, String> mapMainAppToOpenSDKParams = mainAppToOpenSDKParams(map, e.aad().aba());
        baseGetRequest(e.aad().aba(), map, cVar, new b<com.ximalaya.ting.android.host.model.q.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.220
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iv, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.q.b<TrackM> success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                com.ximalaya.ting.android.host.model.q.b<TrackM> bVar = new com.ximalaya.ting.android.host.model.q.b<>(str, TrackM.class, "list");
                mapMainAppToOpenSDKParams.put("total_page", String.valueOf(bVar.getMaxPageId()));
                bVar.setParams(mapMainAppToOpenSDKParams);
                return bVar;
            }
        });
    }

    public static void getGuessYouLikeForCar(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.data.model.a.a> cVar, Boolean bool) {
        String strAcV;
        if (bool.booleanValue()) {
            strAcV = e.aad().abC();
        } else {
            strAcV = e.aad().acV();
        }
        baseGetRequest(strAcV, map, cVar, new b<com.ximalaya.ting.android.host.data.model.a.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.231
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: is, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.data.model.a.a success(String str) throws Exception {
                return new com.ximalaya.ting.android.host.data.model.a.a(str);
            }
        });
    }

    public static void getRankAlbumListV3(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.q.b> cVar) {
        baseGetRequest(e.aad().abc(), map, cVar, new b<com.ximalaya.ting.android.host.model.q.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.242
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iv, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.q.b<AlbumM> success(String str) throws Exception {
                return new com.ximalaya.ting.android.host.model.q.b<>(str, AlbumM.class, "list");
            }
        });
    }

    public static void getSoundCategories(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.data.model.b.b> cVar) {
        baseGetRequest(e.aad().abP(), map, cVar, new b<com.ximalaya.ting.android.host.data.model.b.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.253
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: jj, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.data.model.b.b success(String str) throws Exception {
                return new com.ximalaya.ting.android.host.data.model.b.b(str);
            }
        });
    }

    public static void getSubscribeAlbumList2(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.data.model.d.a> cVar) {
        baseGetRequest(e.aad().acr(), map, cVar, new b<com.ximalaya.ting.android.host.data.model.d.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.2
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ic, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.data.model.d.a success(String str) throws Exception {
                JSONObject jSONObjectOptJSONObject;
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("ret") != 0 || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
                    return null;
                }
                return (com.ximalaya.ting.android.host.data.model.d.a) new Gson().fromJson(jSONObjectOptJSONObject.toString(), com.ximalaya.ting.android.host.data.model.d.a.class);
            }
        });
    }

    public static void getRankList(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.q.c> cVar) {
        baseGetRequest(e.aad().aaY(), map, cVar, new b<com.ximalaya.ting.android.host.model.q.c>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.13
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: if, reason: not valid java name and merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.q.c success(String str) throws Exception {
                return new com.ximalaya.ting.android.host.model.q.c(str);
            }
        });
    }

    public static void getTransferQRCode(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        basePostRequest(e.aad().aew(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.24
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                return new JSONObject(str).optString("schema");
            }
        });
    }

    protected static <T> void baseGetRequest(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<T> cVar, b<T> bVar, String str2) {
        baseGetRequest(str, map, cVar, bVar, com.ximalaya.ting.android.opensdk.httputil.b.cJK, str2);
    }

    public static <T> void baseGetRequest(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<T> cVar, b<T> bVar) {
        baseGetRequest(str, map, cVar, bVar, com.ximalaya.ting.android.opensdk.httputil.b.cJK);
    }

    protected static <T> void baseGetRequest(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<T> cVar, b<T> bVar, int i) {
        baseGetRequest(str, map, cVar, bVar, i, null);
    }

    protected static <T> void baseGetRequest(final String str, final Map<String, String> map, final com.ximalaya.ting.android.opensdk.b.c<T> cVar, final b<T> bVar, final int i, final String str2) {
        if (checkUrlValid(str)) {
            mExecutorService.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.35
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        CommonRequestM.doAsync(CommonRequestM.getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.d(str, map), map, str).bH(str2).aDB(), str, map, cVar, bVar, i);
                    } catch (m e) {
                        if (cVar != null) {
                            CommonRequestM.delivery.a(e.getErrorCode(), e.getErrorMessage(), cVar);
                        }
                    }
                }
            });
        } else if (cVar != null) {
            delivery.a(1015, "请求失败，URL 超过" + com.ximalaya.ting.android.opensdk.httputil.a.URL_MAX_LENGTH + com.ximalaya.ting.android.host.manager.a.b.TAG, cVar);
        }
    }

    private static boolean checkUrlValid(String str) {
        if (str == null || str.length() <= com.ximalaya.ting.android.opensdk.httputil.a.URL_MAX_LENGTH) {
            return true;
        }
        g.fz("请求失败，URL 超过" + com.ximalaya.ting.android.opensdk.httputil.a.URL_MAX_LENGTH + com.ximalaya.ting.android.host.manager.a.b.TAG);
        return false;
    }

    public aa.a addHeader(aa.a aVar, Map<String, String> map, String str) throws m {
        aVar.bz("Cookie", getInstanse().getCommonCookie(com.ximalaya.ting.android.host.xdcs.a.c.isUrlMatchType(str))).bz("Cookie2", "$version=1").bz("Accept", "*/*").bz("user-agent", getInstanse().getUserAgent());
        if (com.ximalaya.ting.android.host.util.b.c.environmentId == 4) {
            String string = com.ximalaya.ting.android.opensdk.util.m.fr(getContext()).getString("setting_isolation_for_test");
            if (!TextUtils.isEmpty(string)) {
                aVar.bA("isolation", string);
            }
        }
        return aVar;
    }

    public aa.a addHeader(aa.a aVar, Map<String, String> map) throws m {
        return addHeader(aVar, map, null);
    }

    public aa.a addHeader(aa.a aVar) throws m {
        return addHeader(aVar, null, null);
    }

    @Deprecated
    public String getCommonCookie() throws m {
        return getCommonCookie(-1);
    }

    public String getCommonCookie(int i) throws m {
        return getCommonCookie(i, null);
    }

    public String getCommonCookie(int i, Uri uri) throws m {
        StringBuilder sb = new StringBuilder();
        sb.append(getCoreCookie());
        StringBuilder sb2 = new StringBuilder(getCommonCookies());
        StringBuilder sb3 = new StringBuilder();
        if (i == -1) {
            String abtestCookies = getAbtestCookies();
            if (!TextUtils.isEmpty(abtestCookies)) {
                sb3.append(abtestCookies);
            }
        } else if (i != 4 && i != 5 && i != 9) {
            if (i == 1) {
                String xmPlayResourceCookie = com.ximalaya.ting.android.host.xdcs.a.a.getInstance().getXmPlayResourceCookie();
                if (!TextUtils.isEmpty(xmPlayResourceCookie)) {
                    String xmTid = com.ximalaya.ting.android.host.xdcs.a.a.getInstance().getXmTid();
                    if (!TextUtils.isEmpty(xmTid)) {
                        sb3.append("x_xmly_tid=");
                        sb3.append(URLEncoder.encode(xmTid));
                        sb3.append(";");
                    }
                    sb3.append("x_xmly_ts=");
                    sb3.append(URLEncoder.encode(System.currentTimeMillis() + ""));
                    sb3.append(";");
                    if (xmPlayResourceCookie.endsWith(";")) {
                        sb3.append(xmPlayResourceCookie);
                    } else {
                        sb3.append(xmPlayResourceCookie);
                        sb3.append(";");
                    }
                }
                String xmResourceCookie = com.ximalaya.ting.android.host.xdcs.a.a.getInstance().getXmResourceCookie();
                if (!TextUtils.isEmpty(xmResourceCookie)) {
                    sb3.append(xmResourceCookie);
                }
            } else if (i == 2) {
                if (com.ximalaya.ting.android.host.xdcs.a.a.getInstance().isResourceMatch()) {
                    String xMAdResourceCookie = com.ximalaya.ting.android.host.xdcs.a.a.getInstance().getXMAdResourceCookie();
                    if (!TextUtils.isEmpty(xMAdResourceCookie)) {
                        if (xMAdResourceCookie.endsWith(";")) {
                            sb3.append(xMAdResourceCookie);
                        } else {
                            sb3.append(xMAdResourceCookie);
                            sb3.append(";");
                        }
                    }
                }
                String xmResourceCookie2 = com.ximalaya.ting.android.host.xdcs.a.a.getInstance().getXmResourceCookie();
                if (!TextUtils.isEmpty(xmResourceCookie2)) {
                    sb3.append(xmResourceCookie2);
                }
            } else if (i == 6) {
                String strEg = com.ximalaya.ting.android.host.util.a.c.eg(mContext);
                if (!TextUtils.isEmpty(strEg)) {
                    sb2.append("yzChannel=");
                    sb2.append(strEg);
                    sb2.append(";");
                }
                if (uri != null && uri.getPath() != null && uri.getPath().contains("abtest-jump")) {
                    String abtestCookies2 = getAbtestCookies();
                    if (!TextUtils.isEmpty(abtestCookies2)) {
                        sb3.append(abtestCookies2);
                    }
                }
            } else if (i != 7 && i != 8 && i == 3) {
                String xmResourceCookie3 = com.ximalaya.ting.android.host.xdcs.a.a.getInstance().getXmResourceCookie();
                if (!TextUtils.isEmpty(xmResourceCookie3)) {
                    sb3.append(xmResourceCookie3);
                }
            }
        }
        if (sb.length() + sb2.length() + sb3.length() > 1024) {
            if (sb.length() + sb2.length() <= 1024) {
                sb.append((CharSequence) sb2);
            }
        } else {
            sb.append((CharSequence) sb2);
            sb.append((CharSequence) sb3);
        }
        sb.append("domain=.ximalaya.com;");
        sb.append("path=/;");
        return sb.toString();
    }

    public String getCoreCookie() throws m {
        StringBuilder sb = new StringBuilder();
        sb.append(com.ximalaya.ting.android.host.util.b.c.environmentId);
        sb.append("&_device=");
        sb.append(com.ximalaya.ting.android.host.util.b.c.bzr ? "androidpad" : "android");
        sb.append("&");
        String deviceToken = com.ximalaya.ting.android.host.util.a.c.getDeviceToken(getApplication());
        if (!TextUtils.isEmpty(deviceToken)) {
            sb.append(deviceToken);
        }
        sb.append("&");
        String versionName = getVersionName();
        if (!TextUtils.isEmpty(versionName)) {
            sb.append(versionName);
        }
        sb.append(";");
        LoginInfoModelNew loginInfoModelNewSL = com.ximalaya.ting.android.host.manager.a.c.SH().SL();
        if (BaseApplication.getMyApplicationContext() != null && com.ximalaya.ting.android.host.manager.a.c.SI() && loginInfoModelNewSL != null) {
            sb.append(com.ximalaya.ting.android.host.util.b.c.environmentId);
            sb.append("&_token=");
            sb.append(loginInfoModelNewSL.getUid());
            sb.append("&");
            sb.append(loginInfoModelNewSL.getToken());
            sb.append(";");
        }
        sb.append("channel=");
        sb.append(getUmengChannel());
        sb.append(";");
        sb.append("impl=");
        sb.append(getPackageName());
        sb.append(";");
        sb.append("osversion=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(";");
        return sb.toString();
    }

    public String getCommonCookies() throws m {
        StringBuilder sb = new StringBuilder();
        try {
            String strEncode = URLEncoder.encode(Build.MODEL, "UTF-8");
            sb.append("device_model=");
            sb.append(strEncode);
            sb.append(";");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        sb.append("XUM=");
        try {
            String strEf = com.ximalaya.ting.android.host.util.a.c.ef(getApplication());
            if (!TextUtils.isEmpty(strEf)) {
                sb.append(strEf);
            }
            sb.append(";");
            sb.append("XIM=");
            try {
                String imei = u.getIMEI(getApplication());
                if (!TextUtils.isEmpty(imei)) {
                    sb.append(Long.toHexString(Long.valueOf(imei).longValue()));
                }
            } catch (Exception e2) {
                if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                    e2.printStackTrace();
                }
            }
            sb.append(";");
            sb.append("c-oper=");
            try {
                String mobileOperatorName = getMobileOperatorName();
                if (!TextUtils.isEmpty(mobileOperatorName)) {
                    sb.append(mobileOperatorName);
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            sb.append(";");
            String upperCase = com.ximalaya.ting.android.host.util.c.c.eE(mContext).toUpperCase();
            if (!TextUtils.isEmpty(upperCase)) {
                sb.append("net-mode=");
                sb.append(upperCase);
                sb.append(";");
            }
            sb.append("res=");
            String strEm = com.ximalaya.ting.android.host.util.a.c.em(mContext);
            if (!TextUtils.isEmpty(strEm)) {
                sb.append(strEm);
            }
            sb.append(";");
            sb.append("NSUP=");
            sb.append(";");
            sb.append("AID=");
            try {
                String androidId = getAndroidId(getApplication());
                if (!TextUtils.isEmpty(androidId)) {
                    sb.append(androidId);
                }
            } catch (m e4) {
                e4.printStackTrace();
            }
            sb.append(";");
            sb.append("manufacturer=");
            String manufacturer = com.ximalaya.ting.android.host.util.a.c.getManufacturer();
            if (!TextUtils.isEmpty(manufacturer)) {
                sb.append(manufacturer);
            }
            sb.append(";");
            String strReplaceAll = getDInfo(getApplication()).replaceAll("\n", "");
            sb.append("XD=");
            sb.append(strReplaceAll);
            sb.append(";");
            String umid = getUMID(getApplication());
            if (!TextUtils.isEmpty(umid)) {
                sb.append("umid=");
                sb.append(umid);
                sb.append(";");
            }
            sb.append("xm_grade=");
            sb.append(String.valueOf(PhoneGrade.HD().getDeviceType()));
            sb.append(";");
            if (!TextUtils.isEmpty(com.ximalaya.ting.android.host.util.a.c.eh(getContext()))) {
                sb.append("newChannelId=");
                sb.append(com.ximalaya.ting.android.host.util.a.c.eh(getContext()));
                sb.append(";");
            }
            return sb.toString();
        } catch (Exception unused) {
            throw new m(600, "UnsupportedEncodingException");
        }
    }

    private String getAbtestCookies() {
        StringBuilder sb = new StringBuilder();
        String xABTestBucketIds = com.ximalaya.ting.android.configurecenter.d.Hu().getXABTestBucketIds(getContext());
        if (!TextUtils.isEmpty(xABTestBucketIds)) {
            if (xABTestBucketIds.length() > 200) {
                com.ximalaya.ting.android.configurecenter.d.Hu().removeConfigSettings(getContext());
            } else {
                sb.append(xABTestBucketIds);
                sb.append(";");
            }
        }
        String abTestCookie = com.ximalaya.ting.android.configurecenter.d.Hu().getAbTestCookie(getContext());
        if (!TextUtils.isEmpty(abTestCookie)) {
            if (abTestCookie.length() > 200) {
                com.ximalaya.ting.android.configurecenter.d.Hu().removeConfigSettings(getContext());
            } else {
                sb.append(abTestCookie);
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static String getDInfo(Context context) {
        dInfo = EncryptUtil.bH(context).getDInfo(context);
        return dInfo;
    }

    public static String getUMID(Context context) {
        if (TextUtils.isEmpty(UMID)) {
            UMID = UMConfigure.getUMIDString(context);
        }
        return UMID;
    }

    public static void pingInmobi(String str, String str2) {
        com.ximalaya.ting.android.opensdk.httputil.b.akQ().a(new aa.a().oy("User-Agent").bA("User-Agent", URLEncoder.encode(str2)).ox(str).b(new q.a().aCq()).aDB(), (com.ximalaya.ting.android.opensdk.httputil.g) null);
    }

    public static <T> void getJsonData(String str, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(str, null, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.46
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str2) throws Exception {
                return str2;
            }
        });
    }

    public static <T> void getRecordFocusImage(String str, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(str, null, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.57
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str2) throws Exception {
                return str2;
            }
        });
    }

    public static ac requestDispatcherServer(String str) {
        try {
            return com.ximalaya.ting.android.opensdk.httputil.b.akQ().d(getInstanse().addHeader(new aa.a().ox(str), null).aDB());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String baseGetSync(String str, Map<String, String> map) {
        try {
            ac acVarD = com.ximalaya.ting.android.opensdk.httputil.b.akQ().d(getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.d(str, map), null, str).aDB());
            if (acVarD != null) {
                return new com.ximalaya.ting.android.opensdk.httputil.c(acVarD).akU();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static String baseGetSyncThrowXmErr(String str, Map<String, String> map) throws m {
        try {
            ac acVarD = com.ximalaya.ting.android.opensdk.httputil.b.akQ().d(getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.d(str, map), null, str).aDB());
            if (acVarD != null) {
                return new com.ximalaya.ting.android.opensdk.httputil.c(acVarD).akU();
            }
        } catch (m e) {
            throw e;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return null;
    }

    public static String baseGetSync(String str, Map<String, String> map, int i) {
        try {
            ac acVarA = com.ximalaya.ting.android.opensdk.httputil.b.akQ().a(getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.d(str, map), null, str).aDB(), i);
            if (acVarA != null) {
                return new com.ximalaya.ting.android.opensdk.httputil.c(acVarA).akU();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static <T> void basePutRequest(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<T> cVar, b<T> bVar) {
        try {
            doAsync(getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.n(str, map), map, str).aDB(), str, map, cVar, bVar, com.ximalaya.ting.android.opensdk.httputil.b.cJK);
        } catch (m e) {
            if (cVar != null) {
                cVar.onError(e.getErrorCode(), e.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void doAsync(aa aaVar, String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<T> cVar, b<T> bVar, int i) {
        doAsync(aaVar, str, map, cVar, bVar, null, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void doAsync(final aa aaVar, final String str, final Map<String, String> map, final com.ximalaya.ting.android.opensdk.b.c<T> cVar, final b<T> bVar, final String str2, int i) {
        com.ximalaya.ting.android.opensdk.httputil.b.akQ().b(aaVar, new com.ximalaya.ting.android.opensdk.httputil.g() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.68
            @Override // com.ximalaya.ting.android.opensdk.httputil.g
            public void a(ac acVar) {
                if (cVar == null) {
                    acVar.close();
                    return;
                }
                String strAkU = "";
                com.ximalaya.ting.android.opensdk.httputil.c cVar2 = new com.ximalaya.ting.android.opensdk.httputil.c(acVar);
                try {
                    if (aaVar.aBA() != null && com.ximalaya.ting.android.host.manager.c.a.hx(aaVar.aBA().aCE())) {
                        strAkU = com.ximalaya.ting.android.host.manager.c.a.an(cVar2.akU(), acVar.ov("x-ad-dg"));
                    } else {
                        strAkU = cVar2.akU();
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(strAkU);
                        if (!CommonRequestM.requestErrorDoSomething(jSONObject, str, map, cVar, bVar, true, str2)) {
                            int iOptInt = jSONObject.optInt("ret", -1);
                            if (jSONObject.has("ret") && iOptInt != 0) {
                                CommonRequestM.delivery.a(iOptInt, jSONObject.optString("msg", LoginRequest.NET_ERR_CONTENT), cVar);
                            } else if (bVar != null) {
                                CommonRequestM.delivery.a((com.ximalaya.ting.android.opensdk.b.c<Object>) cVar, bVar.success(strAkU), acVar.aDu());
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        CommonRequestM.delivery.a((com.ximalaya.ting.android.opensdk.b.c<Object>) cVar, bVar.success(strAkU), acVar.aDu());
                    }
                    CommonRequestM.saveAbTestCookie(acVar);
                } catch (Exception e2) {
                    com.ximalaya.ting.android.xmutil.d.d("XIMALAYASDK", "response json str:" + strAkU);
                    if (!TextUtils.isEmpty(e2.getMessage())) {
                        CommonRequestM.delivery.a(com.ximalaya.ting.android.opensdk.httputil.b.ERROR_CODE_DEFALUT, com.ximalaya.ting.android.opensdk.a.b.isDebug ? e2.getMessage() : "数据异常", cVar);
                    } else {
                        CommonRequestM.delivery.a(com.ximalaya.ting.android.opensdk.httputil.b.ERROR_CODE_DEFALUT, LoginRequest.NET_ERR_CONTENT, cVar);
                    }
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.httputil.g
            public void s(int i2, String str3) {
                CommonRequestM.onFailureHandle(i2, str3, str, map, cVar, bVar, true);
            }
        }, i);
    }

    private static <T> void doSync(final aa aaVar, final String str, final Map<String, String> map, final com.ximalaya.ting.android.opensdk.b.c<T> cVar, final b<T> bVar, final String str2, int i) {
        com.ximalaya.ting.android.opensdk.httputil.b.akQ().a(aaVar, new com.ximalaya.ting.android.opensdk.httputil.g() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.79
            @Override // com.ximalaya.ting.android.opensdk.httputil.g
            public void a(ac acVar) {
                if (cVar == null) {
                    acVar.close();
                    return;
                }
                String strAkU = "";
                com.ximalaya.ting.android.opensdk.httputil.c cVar2 = new com.ximalaya.ting.android.opensdk.httputil.c(acVar);
                try {
                    if (aaVar.aBA() != null && com.ximalaya.ting.android.host.manager.c.a.hx(aaVar.aBA().aCE())) {
                        strAkU = com.ximalaya.ting.android.host.manager.c.a.an(cVar2.akU(), acVar.ov("x-ad-dg"));
                    } else {
                        strAkU = cVar2.akU();
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(strAkU);
                        if (!CommonRequestM.requestErrorDoSomething(jSONObject, str, map, cVar, bVar, true, str2)) {
                            int iOptInt = jSONObject.optInt("ret", -1);
                            if (jSONObject.has("ret") && iOptInt != 0) {
                                CommonRequestM.delivery.a(iOptInt, jSONObject.optString("msg", LoginRequest.NET_ERR_CONTENT), cVar);
                            } else if (bVar != null) {
                                CommonRequestM.delivery.a((com.ximalaya.ting.android.opensdk.b.c<Object>) cVar, bVar.success(strAkU), acVar.aDu());
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        CommonRequestM.delivery.a((com.ximalaya.ting.android.opensdk.b.c<Object>) cVar, bVar.success(strAkU), acVar.aDu());
                    }
                    CommonRequestM.saveAbTestCookie(acVar);
                } catch (Exception e2) {
                    com.ximalaya.ting.android.xmutil.d.d("XIMALAYASDK", "response json str:" + strAkU);
                    if (!TextUtils.isEmpty(e2.getMessage())) {
                        CommonRequestM.delivery.a(com.ximalaya.ting.android.opensdk.httputil.b.ERROR_CODE_DEFALUT, com.ximalaya.ting.android.opensdk.a.b.isDebug ? e2.getMessage() : "数据异常", cVar);
                    } else {
                        CommonRequestM.delivery.a(com.ximalaya.ting.android.opensdk.httputil.b.ERROR_CODE_DEFALUT, LoginRequest.NET_ERR_CONTENT, cVar);
                    }
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.httputil.g
            public void s(int i2, String str3) {
                CommonRequestM.onFailureHandle(i2, str3, str, map, cVar, bVar, true);
            }
        }, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveAbTestCookie(ac acVar) {
        if (acVar != null) {
            com.ximalaya.ting.android.configurecenter.d.Hu().saveAbTestCookie(getContext(), acVar.ow("Set-Cookie"));
        }
    }

    public static <T> void onFailureHandle(int i, String str, String str2, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<T> cVar, b<T> bVar, boolean z) {
        if (TextUtils.isEmpty(str)) {
            delivery.a(i, LoginRequest.NET_ERR_CONTENT, cVar);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("ret") && !jSONObject.has("alert")) {
                delivery.a(i, str, cVar);
                return;
            }
            if (jSONObject.has("ret")) {
                i = jSONObject.optInt("ret", com.ximalaya.ting.android.opensdk.httputil.b.ERROR_CODE_DEFALUT);
            }
            try {
                if (requestErrorDoSomething(jSONObject, str2, map, cVar, bVar, z, null)) {
                    return;
                }
                delivery.a(i, jSONObject.optString("msg", LoginRequest.NET_ERR_CONTENT), cVar);
            } catch (Exception e) {
                delivery.a(i, jSONObject.optString("msg", LoginRequest.NET_ERR_CONTENT), cVar);
                e.printStackTrace();
            }
        } catch (JSONException unused) {
            delivery.a(i, str, cVar);
        }
    }

    public static <T> boolean requestErrorDoSomething(JSONObject jSONObject, String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<T> cVar, b<T> bVar, boolean z, String str2) throws Exception {
        final com.ximalaya.ting.android.host.data.model.e.b bVar2;
        final com.ximalaya.ting.android.host.data.model.e.b bVar3;
        if (jSONObject == null) {
            return false;
        }
        try {
            final Activity topActivity = MainApplication.getTopActivity();
            if (topActivity != null && !topActivity.isFinishing() && com.ximalaya.ting.android.framework.g.b.cr(topActivity)) {
                if (jSONObject.has("ret")) {
                    int iOptInt = jSONObject.optInt("ret");
                    if (300 == iOptInt) {
                        if (!jSONObject.has("alert")) {
                            if (!(topActivity instanceof MainActivity)) {
                                return false;
                            }
                            ((MainActivity) topActivity).MD().m(null, false);
                            return false;
                        }
                        try {
                            bVar3 = (com.ximalaya.ting.android.host.data.model.e.b) new Gson().fromJson(jSONObject.optString("alert"), (Class) com.ximalaya.ting.android.host.data.model.e.b.class);
                        } catch (t e) {
                            e.printStackTrace();
                            bVar3 = null;
                        }
                        topActivity.runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.90
                            @Override // java.lang.Runnable
                            public void run() {
                                if (bVar3 == null) {
                                    return;
                                }
                                com.ximalaya.ting.android.framework.view.dialog.a aVar = new com.ximalaya.ting.android.framework.view.dialog.a(topActivity);
                                if (!TextUtils.isEmpty(bVar3.getTitle())) {
                                    aVar.fM(bVar3.getTitle());
                                }
                                if (!TextUtils.isEmpty(bVar3.getDescription())) {
                                    aVar.D(bVar3.getDescription());
                                }
                                int i = 0;
                                if (!TextUtils.isEmpty(bVar3.getConfirmButtonText())) {
                                    final String str3 = topActivity.getResources().getString(com.ximalaya.ting.android.host.a.h.host_apk_name_prefix) + System.currentTimeMillis();
                                    aVar.a(bVar3.getConfirmButtonText(), new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.90.1
                                        @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                                        public void Li() {
                                            Intent intent = new Intent(topActivity, (Class<?>) UpdateService.class);
                                            intent.putExtra("apk_name", str3);
                                            intent.putExtra("download_url", bVar3.getUrl());
                                            topActivity.startService(intent);
                                        }
                                    });
                                    i = 1;
                                }
                                if (bVar3.isHasCancelButton() && !TextUtils.isEmpty(bVar3.getCancelButtonText())) {
                                    i++;
                                    aVar.c(bVar3.getCancelButtonText(), null);
                                }
                                if (i == 2) {
                                    aVar.Ld();
                                } else {
                                    aVar.Lc();
                                }
                            }
                        });
                        return false;
                    }
                    if (50 == iOptInt) {
                        if (!str.startsWith(LoginUrlConstants.getInstanse().checkIsLogin())) {
                            getInstanse().lastRequestLoginCheckTime = System.currentTimeMillis();
                            HashMap map2 = new HashMap();
                            map2.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, str);
                            LoginRequest.checkIsLogin(LoginService.getInstance().getRquestData(), map2, new IDataCallBackUseLogin<Boolean>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.101
                                @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
                                public void onError(int i, String str3) {
                                }

                                @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
                                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                                public void onSuccess(Boolean bool) {
                                    Activity activity;
                                    if (bool == null || bool.booleanValue() || (activity = topActivity) == null) {
                                        return;
                                    }
                                    activity.runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.101.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Activity topActivity2;
                                            if (com.ximalaya.ting.android.host.manager.a.c.bWO || com.ximalaya.ting.android.host.manager.a.c.bWP) {
                                                return;
                                            }
                                            if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
                                                com.ximalaya.ting.android.host.manager.a.c.de(topActivity);
                                            }
                                            if (System.currentTimeMillis() - CommonRequestM.getInstanse().lastRequestLoginCheckTime >= 3000 || (topActivity2 = MainApplication.getTopActivity()) == null || topActivity.isFinishing()) {
                                                return;
                                            }
                                            com.ximalaya.ting.android.host.manager.a.c.H(topActivity2, 1);
                                        }
                                    });
                                }
                            });
                        }
                        return false;
                    }
                    if (211 == iOptInt || 212 == iOptInt) {
                        if (!(topActivity instanceof FragmentActivity)) {
                            return true;
                        }
                        VerifyCodeDialogFragment.a((FragmentActivity) topActivity, jSONObject, str, map, cVar, bVar, z, str2);
                        return true;
                    }
                }
                if (jSONObject.has("alert")) {
                    try {
                        bVar2 = (com.ximalaya.ting.android.host.data.model.e.b) new Gson().fromJson(jSONObject.optString("alert"), (Class) com.ximalaya.ting.android.host.data.model.e.b.class);
                        try {
                            if (jSONObject.has("ret")) {
                                c.a(jSONObject.optInt("ret"), bVar2);
                            }
                        } catch (t e2) {
                            e = e2;
                            e.printStackTrace();
                        }
                    } catch (t e3) {
                        e = e3;
                        bVar2 = null;
                    }
                    if (bVar2 != null && !com.ximalaya.ting.android.host.data.model.e.b.TYPE_TOAST.equalsIgnoreCase(bVar2.getType())) {
                        if (com.ximalaya.ting.android.host.data.model.e.b.TYPE_ALERT.equalsIgnoreCase(bVar2.getType()) || com.ximalaya.ting.android.host.data.model.e.b.TYPE_CONFIRM.equals(bVar2.getType())) {
                            topActivity.runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.113
                                @Override // java.lang.Runnable
                                public void run() {
                                    com.ximalaya.ting.android.framework.view.dialog.a aVar = new com.ximalaya.ting.android.framework.view.dialog.a(topActivity);
                                    if (!TextUtils.isEmpty(bVar2.getTitle())) {
                                        aVar.fM(bVar2.getTitle());
                                    }
                                    if (!TextUtils.isEmpty(bVar2.getDescription())) {
                                        aVar.D(bVar2.getDescription());
                                    }
                                    int i = 0;
                                    if (!TextUtils.isEmpty(bVar2.getConfirmButtonText())) {
                                        aVar.a(bVar2.getConfirmButtonText(), new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.113.1
                                            @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                                            public void Li() {
                                                CommonRequestM.gotoByUrl(bVar2.getUrl());
                                            }
                                        });
                                        i = 1;
                                    }
                                    if (bVar2.isHasCancelButton() && !TextUtils.isEmpty(bVar2.getCancelButtonText())) {
                                        i++;
                                        aVar.c(bVar2.getCancelButtonText(), null);
                                    }
                                    if (i == 2) {
                                        aVar.Ld();
                                    } else {
                                        aVar.Lc();
                                    }
                                }
                            });
                        } else if ("page".equalsIgnoreCase(bVar2.getType())) {
                            gotoByUrl(bVar2.getUrl());
                        }
                    }
                    return false;
                }
                return false;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void gotoByUrl(String str) {
        Activity topActivity;
        if (TextUtils.isEmpty(str) || (topActivity = MainApplication.getTopActivity()) == null || topActivity.isFinishing()) {
            return;
        }
        if ("iting://".startsWith(str)) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            intent.addFlags(268435456);
            l.j(topActivity, intent);
            return;
        }
        Intent intent2 = new Intent(topActivity, (Class<?>) MainActivity.class);
        intent2.setFlags(67174400);
        Bundle bundle = new Bundle();
        bundle.putString("extra_url", str);
        intent2.putExtra(com.ximalaya.ting.android.host.util.b.c.cnF, bundle);
        intent2.putExtra(com.ximalaya.ting.android.host.util.b.c.cnD, WebActivity.class);
        topActivity.startActivity(intent2);
    }

    public static void getPlaydingSoundDetail(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().acW(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.124
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void loadFollowStatus(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Map<Long, Integer>> cVar) {
        baseGetRequest(e.aad().abA(), map, cVar, new b<Map<Long, Integer>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.135
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ie, reason: merged with bridge method [inline-methods] */
            public Map<Long, Integer> success(String str) throws Exception {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("ret", -1) != 0) {
                    return null;
                }
                return (Map) new Gson().fromJson(jSONObject.optString("status"), new com.google.gson.c.a<Map<Long, Integer>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.135.1
                }.getType());
            }
        });
    }

    public static void getRecommendAndTopRadio(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.data.model.live.c> cVar) {
        baseGetRequest(e.aad().aaU(), map, cVar, new b<com.ximalaya.ting.android.host.data.model.live.c>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.146
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iG, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.data.model.live.c success(String str) throws Exception {
                return new com.ximalaya.ting.android.host.data.model.live.c(str);
            }
        });
    }

    public static void getHomePageRadio(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.data.model.live.b> cVar) {
        baseGetRequest(e.aad().acS(), map, cVar, new b<com.ximalaya.ting.android.host.data.model.live.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.157
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iM, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.data.model.live.b success(String str) throws Exception {
                return new com.ximalaya.ting.android.host.data.model.live.b(str);
            }
        });
    }

    public static void getLocation(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.data.model.live.g> cVar) {
        baseGetRequest(e.aad().getLocation(), map, cVar, new b<com.ximalaya.ting.android.host.data.model.live.g>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.168
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iQ, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.data.model.live.g success(String str) throws Exception {
                return (com.ximalaya.ting.android.host.data.model.live.g) new Gson().fromJson(str, new com.google.gson.c.a<com.ximalaya.ting.android.host.data.model.live.g>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.168.1
                }.getType());
            }
        });
    }

    public static void getRadioRankList(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<RadioM>> cVar) {
        baseGetRequest(e.aad().aaR(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<RadioM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.179
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<RadioM> success(String str) throws Exception {
                return new com.ximalaya.ting.android.host.model.e.b<>(str, RadioM.class, "result");
            }
        });
    }

    public static void getRadioListRank(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<Radio>> cVar) {
        baseGetRequest(e.aad().acT(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<Radio>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.184
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<Radio> success(String str) throws Exception {
                return CommonRequestM.convertRaidoMToRadio(new com.ximalaya.ting.android.host.model.e.b(new JSONObject(str).optJSONObject("data").toString(), RadioM.class, "data"));
            }
        });
    }

    protected static com.ximalaya.ting.android.host.model.e.b<Radio> convertRaidoMToRadio(com.ximalaya.ting.android.host.model.e.b<RadioM> bVar) {
        if (bVar == null) {
            return null;
        }
        com.ximalaya.ting.android.host.model.e.b<Radio> bVar2 = new com.ximalaya.ting.android.host.model.e.b<>();
        ArrayList arrayList = new ArrayList();
        bVar2.setList(arrayList);
        bVar2.setCategoryId(bVar.getCategoryId());
        bVar2.setDown(bVar.isDown());
        bVar2.setParams(bVar.getParams());
        bVar2.setExtraData(bVar.getExtraData());
        bVar2.setMaxPageId(bVar.getMaxPageId());
        bVar2.setMsg(bVar.getMsg());
        bVar2.setPageId(bVar.getPageId());
        bVar2.setRet(bVar.getRet());
        bVar2.setTitle(bVar.getTitle());
        bVar2.setTotalCount(bVar.getTotalCount());
        bVar2.setPageSize(bVar.getPageSize());
        if (bVar.getList() == null || bVar.getList().size() == 0) {
            return bVar2;
        }
        Iterator<RadioM> it = bVar.getList().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return bVar2;
    }

    public static void getRadioListCategory(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<Radio>> cVar) {
        baseGetRequest(e.aad().acZ(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<Radio>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.185
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<Radio> success(String str) throws Exception {
                return CommonRequestM.convertRaidoMToRadio(new com.ximalaya.ting.android.host.model.e.b(new JSONObject(str).optJSONObject("data").toString(), RadioM.class, "data"));
            }
        });
    }

    public static void getRadioListReconmend(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<Radio>> cVar) {
        baseGetRequest(e.aad().ada(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<Radio>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.186
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<Radio> success(String str) throws Exception {
                return CommonRequestM.convertRaidoMToRadio(new com.ximalaya.ting.android.host.model.e.b(new JSONObject(str).optJSONObject("data").toString(), RadioM.class, "data"));
            }
        });
    }

    public static void getRadioListFavorite(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<Radio>> cVar) {
        baseGetRequest(e.aad().adb(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<Radio>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.188
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<Radio> success(String str) throws Exception {
                return CommonRequestM.convertRaidoMToRadio(new com.ximalaya.ting.android.host.model.e.b(new JSONObject(str).optJSONObject("data").toString(), RadioM.class, "data"));
            }
        });
    }

    public static void getRadioListNational(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<Radio>> cVar) {
        baseGetRequest(e.aad().adc(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<Radio>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.189
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<Radio> success(String str) throws Exception {
                return CommonRequestM.convertRaidoMToRadio(new com.ximalaya.ting.android.host.model.e.b(new JSONObject(str).optJSONObject("data").toString(), RadioM.class, "data"));
            }
        });
    }

    public static void getRadioListProvince(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<Radio>> cVar) {
        baseGetRequest(e.aad().add(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<Radio>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.190
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<Radio> success(String str) throws Exception {
                return CommonRequestM.convertRaidoMToRadio(new com.ximalaya.ting.android.host.model.e.b(new JSONObject(str).optJSONObject("data").toString(), RadioM.class, "data"));
            }
        });
    }

    public static void getRadioListNet(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<Radio>> cVar) {
        baseGetRequest(e.aad().ade(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<Radio>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.191
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<Radio> success(String str) throws Exception {
                return CommonRequestM.convertRaidoMToRadio(new com.ximalaya.ting.android.host.model.e.b(new JSONObject(str).optJSONObject("data").toString(), RadioM.class, "data"));
            }
        });
    }

    public static void getRadioListIting(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<Radio>> cVar) {
        baseGetRequest(str, map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<Radio>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.192
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<Radio> success(String str2) throws Exception {
                return CommonRequestM.convertRaidoMToRadio(new com.ximalaya.ting.android.host.model.e.b(new JSONObject(str2).optJSONObject("data").toString(), RadioM.class, "data"));
            }
        });
    }

    public static void getAnchorAlbums(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<AlbumM>> cVar, String str) {
        baseGetRequest(e.aad().abg() + "/ts-" + System.currentTimeMillis(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<AlbumM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.193
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<AlbumM> success(String str2) throws Exception {
                return new com.ximalaya.ting.android.host.model.e.b<>(str2, AlbumM.class, "list");
            }
        });
    }

    public static void getNewsTrackList(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>> cVar) {
        final Map<String, String> mapMainAppToOpenSDKParams = mainAppToOpenSDKParams(map, e.aad().aft());
        baseGetRequest(e.aad().aft(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.194
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<TrackM> success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has("data")) {
                        str = jSONObject.getString("data");
                    }
                    com.ximalaya.ting.android.host.model.e.b<TrackM> bVar = new com.ximalaya.ting.android.host.model.e.b<>(str, TrackM.class, "list");
                    mapMainAppToOpenSDKParams.put("total_page", String.valueOf(bVar.getMaxPageId()));
                    bVar.setParams(mapMainAppToOpenSDKParams);
                    return bVar;
                } catch (JSONException unused) {
                    return null;
                }
            }
        });
    }

    public static void getAnchorAllTrackListWithMicLesson(final Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<w> cVar) {
        String str = e.aad().abd() + "/ts-" + System.currentTimeMillis();
        map.put("track_base_url", e.aad().abd());
        baseGetRequest(str, map, cVar, new b<w>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.195
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: jc, reason: merged with bridge method [inline-methods] */
            public w success(String str2) throws Exception {
                w wVar = new w();
                com.ximalaya.ting.android.host.model.e.b<TrackM> bVar = new com.ximalaya.ting.android.host.model.e.b<>(str2, TrackM.class, "list");
                map.put("total_page", bVar.getMaxPageId() + "");
                map.put("page", bVar.getPageId() + "");
                bVar.setParams(map);
                String string = new JSONObject(str2).getString("microLessons");
                if (!TextUtils.isEmpty(string)) {
                    wVar.setMicroLessonList(new com.ximalaya.ting.android.host.model.e.b<>(string, p.class, "list"));
                }
                wVar.setTrackList(bVar);
                return wVar;
            }
        });
    }

    public static void getAnchorAllTrackList(final Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>> cVar) {
        String str = e.aad().abd() + "/ts-" + System.currentTimeMillis();
        map.put("track_base_url", e.aad().abd());
        baseGetRequest(str, map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.196
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<TrackM> success(String str2) throws Exception {
                com.ximalaya.ting.android.host.model.e.b<TrackM> bVar = new com.ximalaya.ting.android.host.model.e.b<>(str2, TrackM.class, "list");
                map.put("total_page", bVar.getMaxPageId() + "");
                map.put("page", bVar.getPageId() + "");
                bVar.setParams(map);
                return bVar;
            }
        });
    }

    public static void getRadioList(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<RadioM>> cVar) {
        baseGetRequest(e.aad().aaS(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<RadioM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.197
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<RadioM> success(String str) throws Exception {
                return new com.ximalaya.ting.android.host.model.e.b<>(str, RadioM.class, "result");
            }
        });
    }

    public static void getRadioProvinceList(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.data.model.live.d> cVar) {
        baseGetRequest(e.aad().aaT(), map, cVar, new b<com.ximalaya.ting.android.host.data.model.live.d>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.199
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: jd, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.data.model.live.d success(String str) throws Exception {
                return new com.ximalaya.ting.android.host.data.model.live.d(str);
            }
        });
    }

    public static void getAnchorDetail(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<f> cVar) {
        baseGetRequest(e.aad().abe(), map, cVar, new b<f>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.200
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: je, reason: merged with bridge method [inline-methods] */
            public f success(String str) throws Exception {
                return (f) new Gson().fromJson(str, f.class);
            }
        });
    }

    public static void getAnchorRadio(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<RadioM> cVar) {
        baseGetRequest(e.aad().abf(), map, cVar, new b<RadioM>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.201
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: jf, reason: merged with bridge method [inline-methods] */
            public RadioM success(String str) throws Exception {
                return new RadioM(str);
            }
        });
    }

    public static void getSimpleUserInfo(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<List<Object>> cVar) {
        baseGetRequest(e.aad().acM(), map, cVar, new b<List<Object>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.202
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
            public List<Object> success(String str) throws Exception {
                try {
                    return (List) new Gson().fromJson(new com.google.gson.p().bX(str).zc().bV("data"), new com.google.gson.c.a<List<Object>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.202.1
                    }.getType());
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }
        });
    }

    public static void getMyAllAlbum(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<AlbumM>> cVar) {
        baseGetRequest(e.aad().abh() + "/ts-" + System.currentTimeMillis(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<AlbumM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.203
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<AlbumM> success(String str) throws JSONException {
                return new com.ximalaya.ting.android.host.model.e.b<>(str, AlbumM.class, "list");
            }
        });
    }

    public static void getUserFavorTrack(final Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>> cVar) {
        String strAbi = e.aad().abi();
        map.put("track_base_url", strAbi);
        HashMap map2 = new HashMap();
        LoginInfoModelNew loginInfoModelNewSL = com.ximalaya.ting.android.host.manager.a.c.SH().SL();
        if (loginInfoModelNewSL != null) {
            map2.put("toUid", "" + loginInfoModelNewSL.getUid());
        }
        map2.put("device", "android");
        map2.put("pageSize", map.remove("pageSize"));
        map2.put("pageId", map.remove("page"));
        baseGetRequest(strAbi, map2, cVar, new b<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.204
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<TrackM> success(String str) throws JSONException {
                com.ximalaya.ting.android.host.model.e.b<TrackM> bVar = new com.ximalaya.ting.android.host.model.e.b<>(str, TrackM.class, "list");
                map.put("page", bVar.getPageId() + "");
                map.put("total_page", bVar.getMaxPageId() + "");
                bVar.setParams(map);
                return bVar;
            }
        });
    }

    public static void getAlbumData(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<AlbumM> cVar) {
        StringBuffer stringBuffer = new StringBuffer();
        String str = map.get("url_from");
        if (str != null && str.equals(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT)) {
            stringBuffer.append(e.aad().aaO());
            map.put("pageId", map.remove("page"));
            map.put("pageSize", map.remove("count"));
        } else if (str != null && str.equals("2")) {
            map.put("pageId", map.remove("page"));
            map.put("pageSize", map.remove("count"));
            stringBuffer.append(e.aad().aaN());
        } else {
            stringBuffer.append(e.aad().aaM());
            stringBuffer.append("/");
            stringBuffer.append(map.get(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID));
            stringBuffer.append("/");
            stringBuffer.append(map.get("isAsc"));
            stringBuffer.append("/");
            stringBuffer.append(map.get("page"));
            stringBuffer.append("/");
            stringBuffer.append(map.get("count"));
        }
        final HashMap map2 = new HashMap();
        map2.put("track_base_url", e.aad().aaM());
        map2.putAll(map);
        baseGetRequest(stringBuffer.toString(), map, cVar, new b<AlbumM>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.205
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ig, reason: merged with bridge method [inline-methods] */
            public AlbumM success(String str2) throws Exception {
                JSONObject jSONObject = new JSONObject(str2);
                AlbumM albumM = jSONObject.has("album") ? new AlbumM(jSONObject.optString("album")) : null;
                if (jSONObject.has("tracks") && albumM != null) {
                    albumM.parseTracks(jSONObject.optJSONObject("tracks"), false);
                    if (albumM.getCommonTrackList() != null) {
                        map2.put("total_page", String.valueOf(albumM.getCommonTrackList().getTotalPage()));
                        if (map2.containsKey("pageId")) {
                            Map map3 = map2;
                            map3.put("page", map3.remove("pageId"));
                            Map map4 = map2;
                            map4.put("count", map4.remove("pageSize"));
                        }
                        albumM.getCommonTrackList().setParams(map2);
                        TrackM.setTrackTypeInList(albumM.getCommonTrackList());
                    }
                }
                return albumM;
            }
        });
    }

    public static void getAlbumInfo(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<AlbumM> cVar) {
        if (map == null) {
            map = new HashMap<>();
        }
        String str = "";
        String strRemove = map.remove("url_from");
        if (TextUtils.isEmpty(strRemove)) {
            strRemove = "homepage";
        }
        final HashMap map2 = new HashMap();
        if (strRemove.equals("homepage")) {
            map.put("isQueryInvitationBrand", "true");
            str = e.aad().afs() + "/ts-" + System.currentTimeMillis();
            map2.put("track_base_url", e.aad().aaM());
            map2.putAll(map);
        } else if (strRemove.equals("tracklist")) {
            str = e.aad().aft() + "/ts-" + System.currentTimeMillis();
            map2.put("track_base_url", e.aad().aaM());
            map2.putAll(map);
        } else if (strRemove.equals("detail")) {
            str = e.aad().afu() + "/ts-" + System.currentTimeMillis();
        }
        if (TextUtils.isEmpty(str)) {
            com.ximalaya.ting.android.xmutil.d.e("getAlbumInfo", "error on an invalid url");
            return;
        }
        if (map.containsKey("page")) {
            map.put("pageId", map.remove("page"));
        }
        baseGetRequest(str, map, cVar, new b<AlbumM>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.206
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ig, reason: merged with bridge method [inline-methods] */
            public AlbumM success(String str2) throws Exception {
                JSONObject jSONObject = new JSONObject(str2);
                if (!jSONObject.has("ret")) {
                    return null;
                }
                int iOptInt = jSONObject.optInt("ret");
                AlbumM albumM = new AlbumM();
                if (iOptInt != 0) {
                    return albumM;
                }
                albumM.parseAlbumMNew(jSONObject);
                com.ximalaya.ting.android.opensdk.model.track.a<TrackM> commonTrackList = albumM.getCommonTrackList();
                if (commonTrackList == null) {
                    return albumM;
                }
                map2.put("total_page", String.valueOf(commonTrackList.getTotalPage()));
                if (map2.containsKey("pageId")) {
                    Map map3 = map2;
                    map3.put("page", map3.remove("pageId"));
                } else {
                    map2.put("page", String.valueOf(albumM.getPageId()));
                }
                commonTrackList.setParams(map2);
                return albumM;
            }
        });
    }

    public static void getScoreConfig(Map<String, String> map, final com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<k>> cVar) {
        try {
            com.ximalaya.ting.android.opensdk.httputil.b.akQ().a(getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.d(e.aad().aaL(), map), map).aDB(), new com.ximalaya.ting.android.opensdk.httputil.g() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.207
                @Override // com.ximalaya.ting.android.opensdk.httputil.g
                public void a(ac acVar) {
                    String strAkU = "";
                    try {
                        strAkU = new com.ximalaya.ting.android.opensdk.httputil.c(acVar).akU();
                        CommonRequestM.delivery.a((com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b>) cVar, new com.ximalaya.ting.android.host.model.e.b(strAkU, k.class, "data"), acVar.aDu());
                    } catch (Exception e) {
                        com.ximalaya.ting.android.xmutil.d.d("XIMALAYASDK", "response json str:" + strAkU);
                        if (!TextUtils.isEmpty(e.getMessage())) {
                            CommonRequestM.delivery.a(com.ximalaya.ting.android.opensdk.httputil.b.ERROR_CODE_DEFALUT, com.ximalaya.ting.android.opensdk.a.b.isDebug ? e.getMessage() : "数据异常", cVar);
                        } else {
                            CommonRequestM.delivery.a(com.ximalaya.ting.android.opensdk.httputil.b.ERROR_CODE_DEFALUT, LoginRequest.NET_ERR_CONTENT, cVar);
                        }
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.httputil.g
                public void s(int i, String str) {
                    CommonRequestM.delivery.a(i, str, cVar);
                }
            });
        } catch (m e) {
            cVar.onError(e.getErrorCode(), com.ximalaya.ting.android.opensdk.a.b.isDebug ? e.getMessage() : "数据异常");
        }
    }

    public static void getTrackInfoDetail(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<TrackM> cVar) {
        if (map == null) {
            map = new HashMap<>();
        }
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            map.put(Oauth2AccessToken.KEY_UID, "" + com.ximalaya.ting.android.host.manager.a.c.getUid());
        }
        baseGetRequest(e.aad().afv(), map, cVar, new b<TrackM>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.208
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: jg, reason: merged with bridge method [inline-methods] */
            public TrackM success(String str) throws Exception {
                JSONObject jSONObject = new JSONObject(str);
                TrackM trackM = new TrackM(jSONObject.optString("trackInfo"));
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("albumInfo");
                if (jSONObjectOptJSONObject != null) {
                    trackM.setAutoBuy(jSONObjectOptJSONObject.optBoolean("isAutoBuy"));
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("paidVoiceAlertTemplate");
                    trackM.setVipFreeType(jSONObjectOptJSONObject.optInt("vipFreeType"));
                    trackM.setAgeLevel(jSONObjectOptJSONObject.optInt("ageLevel"));
                    if (jSONObjectOptJSONObject2 != null) {
                        trackM.setTemplateId(jSONObjectOptJSONObject2.optInt("templateId", -1));
                        trackM.setTemplateName(jSONObjectOptJSONObject2.optString("templateName"));
                        trackM.setTemplateUrl(jSONObjectOptJSONObject2.optString("templateUrl"));
                    }
                }
                return trackM;
            }
        });
    }

    public static void getTrackInfoListDetail(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<List<Track>> cVar) {
        baseGetRequest(e.aad().aaV(), map, cVar, new b<List<Track>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.210
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
            public List<Track> success(String str) throws Exception {
                JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("trackInfos");
                ArrayList arrayList = new ArrayList();
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        arrayList.add(new TrackM(jSONArrayOptJSONArray.optString(i)));
                    }
                }
                return arrayList;
            }
        });
    }

    public static void getIsVip(com.ximalaya.ting.android.opensdk.b.c<Boolean> cVar) {
        baseGetRequest(e.aad().aaW(), new HashMap(), cVar, new b<Boolean>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.211
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public Boolean success(String str) throws Exception {
                try {
                    return Boolean.valueOf(new JSONObject(str).optJSONObject("data").optBoolean("isVip"));
                } catch (Exception e) {
                    e.printStackTrace();
                    return false;
                }
            }
        });
    }

    public static TrackM getTrackInfoDetailSync(Map<String, String> map) {
        if (map == null) {
            try {
                map = new HashMap<>();
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            map.put(Oauth2AccessToken.KEY_UID, "" + com.ximalaya.ting.android.host.manager.a.c.getUid());
        }
        JSONObject jSONObject = new JSONObject(new com.ximalaya.ting.android.opensdk.httputil.c(com.ximalaya.ting.android.opensdk.httputil.b.akQ().d(getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.d(e.aad().afv(), map), new HashMap()).aDB())).akU());
        TrackM trackM = new TrackM(jSONObject.optString("trackInfo"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("albumInfo");
        if (jSONObjectOptJSONObject != null) {
            trackM.setAgeLevel(jSONObjectOptJSONObject.optInt("ageLevel"));
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("paidVoiceAlertTemplate");
            if (jSONObjectOptJSONObject2 != null) {
                trackM.setTemplateId(jSONObjectOptJSONObject2.optInt("templateId", -1));
                trackM.setTemplateName(jSONObjectOptJSONObject2.optString("templateName"));
                trackM.setTemplateUrl(jSONObjectOptJSONObject2.optString("templateUrl"));
            }
        }
        return trackM;
    }

    public static void getTrackInfoDetailForCar(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<TrackM> cVar) {
        baseGetRequest(e.aad().aaX(), map, cVar, new b<TrackM>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.212
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: jg, reason: merged with bridge method [inline-methods] */
            public TrackM success(String str) throws Exception {
                return new TrackM(str);
            }
        });
    }

    public static void getLoginTokin(com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().acA(), null, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.213
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("ret") == 0) {
                    return jSONObject.optString("token");
                }
                return null;
            }
        });
    }

    public static ac postCollectAlbums(Map<String, String> map) throws Exception {
        return com.ximalaya.ting.android.opensdk.httputil.b.akQ().d(getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.m(e.aad().aaK(), map), map).aDB());
    }

    public static void queryPoints(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Integer> cVar) {
        baseGetRequest(e.aad().aaJ(), map, cVar, new b<Integer>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.214
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ik, reason: merged with bridge method [inline-methods] */
            public Integer success(String str) throws Exception {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("ret") == 0) {
                    return Integer.valueOf(jSONObject.optInt("point"));
                }
                return null;
            }
        });
    }

    private static String getDuiBaUrl(Map<String, String> map) throws Exception {
        return new JSONObject(new com.ximalaya.ting.android.opensdk.httputil.c(com.ximalaya.ting.android.opensdk.httputil.b.akQ().d(getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.d(e.cnT, map), map).aDB())).akU()).optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
    }

    public static void collectAlbumAddOrDel(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar, Boolean bool) {
        String strAbj;
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("sourceType", "1");
        if (bool.booleanValue()) {
            strAbj = e.aad().abl();
        } else {
            strAbj = e.aad().abj();
        }
        basePostRequest(strAbj, map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.215
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void batchCollectAlbum(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Integer> cVar) {
        basePostRequest(e.aad().abk(), map, cVar, new b<Integer>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.216
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ik, reason: merged with bridge method [inline-methods] */
            public Integer success(String str) throws Exception {
                return Integer.valueOf(new JSONObject(str).optInt("ret", -1));
            }
        });
    }

    public static void getShareSetting(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().abn(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.217
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void anchorFollow(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        basePostRequest(e.aad().abo(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.218
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("ret") == 0) {
                    return null;
                }
                return jSONObject.optString("msg");
            }
        });
    }

    public static void getTrackImages(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<List<String>> cVar) {
        baseGetRequest(e.aad().acU(), map, cVar, new b<List<String>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.219
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
            public List<String> success(String str) throws Exception {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("ret", -1) == 0) {
                    return (List) new Gson().fromJson(jSONObject.optString("data"), new com.google.gson.c.a<List<String>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.219.1
                    }.getType());
                }
                return null;
            }
        });
    }

    public static void postPushCallBackMessage(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Object> cVar) {
        basePostRequest(e.aad().abU(), map, cVar, null);
    }

    private static ac follow(Map<String, String> map) throws Exception {
        return com.ximalaya.ting.android.opensdk.httputil.b.akQ().d(getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.m(e.aad().abm(), map), map).aDB());
    }

    public static void getCollectionData(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<AlbumM>> cVar) {
        baseGetRequest(e.aad().abp(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<AlbumM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.221
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<AlbumM> success(String str) throws Exception {
                JSONObject jSONObjectOptJSONObject;
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("ret") != 0 || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
                    return null;
                }
                return new com.ximalaya.ting.android.host.model.e.b<>(jSONObjectOptJSONObject.optString("subscribeAlbumResult"), AlbumM.class, "list");
            }
        });
    }

    public static void syncTrackLikeOrUnLick(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Boolean> cVar) {
        basePostRequest(e.aad().abu() + str, map, cVar, new b<Boolean>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.222
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public Boolean success(String str2) throws Exception {
                return Boolean.valueOf(new JSONObject(str2).optInt("ret") == 0);
            }
        });
    }

    public static void likeSound(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Boolean> cVar) {
        basePostRequest(e.aad().abv(), map, cVar, new b<Boolean>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.223
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public Boolean success(String str) throws Exception {
                return Boolean.valueOf(new JSONObject(str).optInt("ret") == 0);
            }
        });
    }

    public static ac unCollectAlbum(Map<String, String> map) throws Exception {
        return com.ximalaya.ting.android.opensdk.httputil.b.akQ().d(getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.m(e.aad().abl(), map), map).aDB());
    }

    public static String genSignature(Context context, Map<String, String> map) {
        return com.ximalaya.ting.android.host.util.g.c(map, true);
    }

    public static void startShare(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Boolean> cVar) {
        basePostRequest(e.aad().abw(), map, cVar, new b<Boolean>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.224
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public Boolean success(String str) throws Exception {
                com.ximalaya.ting.android.xmutil.d.i("startShare", str);
                return true;
            }
        });
    }

    public static void startShareNew(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Boolean> cVar) {
        basePostRequest(e.aad().abx(), map, cVar, new b<Boolean>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.225
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public Boolean success(String str) throws Exception {
                com.ximalaya.ting.android.xmutil.d.i("startShare", str);
                return true;
            }
        });
    }

    public static void getImageBytesByUrl(String str, final com.ximalaya.ting.android.opensdk.b.c<byte[]> cVar) throws Exception {
        aa.a aVarD = com.ximalaya.ting.android.opensdk.httputil.a.d(str, null);
        aVarD.bz("user-agent", getInstanse().getUserAgent());
        com.ximalaya.ting.android.opensdk.httputil.b.akQ().a(aVarD.aDB(), new com.ximalaya.ting.android.opensdk.httputil.g() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.226
            @Override // com.ximalaya.ting.android.opensdk.httputil.g
            public void s(int i, String str2) {
                CommonRequestM.delivery.a(i, str2, cVar);
            }

            @Override // com.ximalaya.ting.android.opensdk.httputil.g
            public void a(ac acVar) {
                if (acVar != null) {
                    try {
                        CommonRequestM.delivery.a((com.ximalaya.ting.android.opensdk.b.c<byte[]>) cVar, acVar.aDE().aDM(), acVar.aDu());
                    } catch (Exception unused) {
                        CommonRequestM.delivery.a((com.ximalaya.ting.android.opensdk.b.c<Object>) cVar, (Object) null, acVar.aDu());
                    }
                }
            }
        });
    }

    public static void getShareContent(String str, final com.ximalaya.ting.android.host.model.share.b bVar, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.share.b> cVar) {
        baseGetRequest(e.aad().jS(str), map, cVar, new b<com.ximalaya.ting.android.host.model.share.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.227
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ii, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.share.b success(String str2) throws Exception {
                if (TextUtils.isEmpty(str2)) {
                    com.ximalaya.ting.android.host.model.share.b bVar2 = bVar;
                    bVar2.ret = -1;
                    bVar2.msg = "网络连接异常，请检查网络是否连接3";
                    return bVar2;
                }
                return (com.ximalaya.ting.android.host.model.share.b) new Gson().fromJson(str2, com.ximalaya.ting.android.host.model.share.b.class);
            }
        });
    }

    public static void shareApp(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.share.b> cVar) {
        baseGetRequest(e.aad().adt(), map, cVar, new b<com.ximalaya.ting.android.host.model.share.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.228
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ii, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.share.b success(String str) throws Exception {
                return (com.ximalaya.ting.android.host.model.share.b) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.share.b.class);
            }
        });
    }

    public static void earnIntegral(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().aby(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.229
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void getBatchTracks(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<TrackM> cVar) {
        baseGetRequest(e.aad().abz() + "/" + map.get(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID), map, cVar, new b<TrackM>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.230
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: jg, reason: merged with bridge method [inline-methods] */
            public TrackM success(String str) throws Exception {
                return new TrackM(str);
            }
        });
    }

    public static void getAnchorTempTracks(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>> cVar) {
        baseGetRequest(e.aad().abB(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.232
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<TrackM> success(String str) throws Exception {
                return new com.ximalaya.ting.android.host.model.e.b<>(str, TrackM.class, "list");
            }
        });
    }

    public static void getCurrentRadioProgram(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Program> cVar, final Radio radio) {
        baseGetRequest(e.aad().acO(), map, cVar, new b<Program>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.233
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: jh, reason: merged with bridge method [inline-methods] */
            public Program success(String str) throws Exception {
                JSONObject jSONObjectOptJSONObject;
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                Program program = new Program();
                try {
                    JSONObject jSONObjectOptJSONObject2 = new JSONObject(str).optJSONObject("data");
                    if (jSONObjectOptJSONObject2 == null) {
                        return program;
                    }
                    radio.setProgramId(jSONObjectOptJSONObject2.optLong("programId"));
                    radio.setProgramName(jSONObjectOptJSONObject2.optString("programName"));
                    radio.setCoverUrlLarge(jSONObjectOptJSONObject2.optString("coverLarge"));
                    radio.setCoverUrlSmall(jSONObjectOptJSONObject2.optString("coverSmall"));
                    radio.setRadioName(jSONObjectOptJSONObject2.optString("name"));
                    if (!jSONObjectOptJSONObject2.has("playUrl") || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("playUrl")) == null) {
                        return program;
                    }
                    radio.setRate24AacUrl(jSONObjectOptJSONObject.optString("aac24"));
                    radio.setRate24TsUrl(jSONObjectOptJSONObject.optString("ts24"));
                    radio.setRate64AacUrl(jSONObjectOptJSONObject.optString("aac64"));
                    radio.setRate64TsUrl(jSONObjectOptJSONObject.optString("ts64"));
                    return program;
                } catch (Exception e) {
                    e.printStackTrace();
                    return program;
                }
            }
        });
    }

    public static void getProgressSchedules(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Map<String, List<Schedule>>> cVar, final Radio radio) {
        baseGetRequest(e.aad().abD(), map, cVar, new b<Map<String, List<Schedule>>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.234
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ie, reason: merged with bridge method [inline-methods] */
            public Map<String, List<Schedule>> success(String str) throws Exception {
                JSONObject jSONObject = new JSONObject(str);
                if ("0000".equals(jSONObject.optString("ret"))) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
                    HashMap map2 = new HashMap();
                    String[] strArrApy = com.ximalaya.ting.android.opensdk.util.c.apy();
                    for (int i = 0; i < com.ximalaya.ting.android.host.util.b.c.cnw.length; i++) {
                        String str2 = com.ximalaya.ting.android.host.util.b.c.cnw[i];
                        if (jSONObjectOptJSONObject.has(str2)) {
                            ArrayList arrayList = new ArrayList();
                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(str2);
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                ScheduleM scheduleM = new ScheduleM(jSONArrayOptJSONArray.optString(i2));
                                scheduleM.setStartTime(strArrApy[i] + Constants.COLON_SEPARATOR + scheduleM.getStartTime());
                                scheduleM.setEndTime(strArrApy[i] + Constants.COLON_SEPARATOR + scheduleM.getEndTime());
                                Program relatedProgram = scheduleM.getRelatedProgram();
                                if (relatedProgram == null) {
                                    relatedProgram = new Program();
                                    scheduleM.setRelatedProgram(relatedProgram);
                                }
                                relatedProgram.setBackPicUrl(radio.getCoverUrlLarge());
                                scheduleM.setRadioId(radio.getDataId());
                                scheduleM.setRadioName(radio.getRadioName());
                                scheduleM.setRadioPlayCount(radio.getRadioPlayCount());
                                arrayList.add(scheduleM);
                            }
                            if ("todaySchedules".equals(str2)) {
                                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                    if (com.ximalaya.ting.android.opensdk.util.c.lE(((Schedule) arrayList.get(i3)).getStartTime() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + ((Schedule) arrayList.get(i3)).getEndTime()) == 0) {
                                        Program relatedProgram2 = ((Schedule) arrayList.get(i3)).getRelatedProgram();
                                        if (relatedProgram2 == null) {
                                            relatedProgram2 = new Program();
                                            ((Schedule) arrayList.get(i3)).setRelatedProgram(relatedProgram2);
                                        }
                                        relatedProgram2.setRate24AacUrl(radio.getRate24AacUrl());
                                        relatedProgram2.setRate24TsUrl(radio.getRate24TsUrl());
                                        relatedProgram2.setRate64AacUrl(radio.getRate64AacUrl());
                                        relatedProgram2.setRate64TsUrl(radio.getRate64TsUrl());
                                        break;
                                    }
                                }
                            }
                            map2.put(str2, arrayList);
                        }
                    }
                    return map2;
                }
                if (!"2002".equals(jSONObject.optString("ret"))) {
                    return null;
                }
                HashMap map3 = new HashMap();
                map3.put("ret", null);
                return map3;
            }
        });
    }

    public static void getRadioRecommentLiveList(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<List<Object>> cVar) {
        baseGetRequest(e.aad().acP(), map, cVar, new b<List<Object>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.235
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
            public List<Object> success(String str) throws Exception {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.optInt("ret") != 0) {
                        return null;
                    }
                    return (List) new Gson().fromJson(jSONObject.optString("data").toString(), new com.google.gson.c.a<List<Object>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.235.1
                    }.getType());
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }
        });
    }

    public static void logout() {
        HashMap map = new HashMap();
        map.put("ts", System.currentTimeMillis() + "");
        baseGetRequest(e.aad().abF(), map, null, null);
    }

    public static void checkVersionUpdate(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.v.b> cVar) {
        basePostRequestWithStr(e.aad().aaI(), new Gson().toJson(map), cVar, new b<com.ximalaya.ting.android.host.model.v.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.236
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ji, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.v.b success(String str) throws Exception {
                return (com.ximalaya.ting.android.host.model.v.b) new Gson().fromJson(new JSONObject(str).optString("data"), new com.google.gson.c.a<com.ximalaya.ting.android.host.model.v.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.236.1
                }.getType());
            }
        });
    }

    public static void modifyPsw(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Boolean> cVar) {
        basePostRequest(e.aad().abG(), map, cVar, new b<Boolean>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.237
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public Boolean success(String str) throws Exception {
                return Boolean.valueOf(new JSONObject(str).getInt("ret") == 0);
            }
        });
    }

    public static void getTracksIsLike(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Map<Long, Boolean[]>> cVar) {
        baseGetRequest(e.aad().abH(), map, cVar, new b<Map<Long, Boolean[]>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.238
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ie, reason: merged with bridge method [inline-methods] */
            public Map<Long, Boolean[]> success(String str) throws Exception {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.getInt("ret") != 0) {
                    return null;
                }
                JSONArray jSONArray = new JSONArray(jSONObject.optString("data"));
                HashMap map2 = new HashMap();
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    map2.put(Long.valueOf(jSONObjectOptJSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID)), new Boolean[]{Boolean.valueOf(jSONObjectOptJSONObject.optBoolean("isLike", false)), Boolean.valueOf(jSONObjectOptJSONObject.optBoolean("isRelay", false))});
                }
                return map2;
            }
        });
    }

    public static void getTrackUploadAlbums(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<AlbumM>> cVar) {
        baseGetRequest(e.aad().abI(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<AlbumM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.239
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<AlbumM> success(String str) throws Exception {
                return new com.ximalaya.ting.android.host.model.e.b<>(str, AlbumM.class, "list");
            }
        });
    }

    public static void VerifyIdentifyCode(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        doGetUploadToken(map, cVar);
    }

    public static void doGetUploadToken(final Map<String, String> map, final com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        getUploadToken(e.aad().aeU(), map, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.240
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(String str) {
                if (!TextUtils.isEmpty(str)) {
                    HashMap map2 = new HashMap();
                    map2.put("token", str);
                    CommonRequestM.getAndVerifyPicCode(e.aad().aeW(), e.aad().aeV() + str + ".jpg", map2, cVar);
                    return;
                }
                CommonRequestM.doGetUploadToken(map, cVar);
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                g.fz(str);
                CommonRequestM.doGetUploadToken(map, cVar);
            }
        });
    }

    public static void getAndVerifyPicCode(String str, String str2, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        Activity topActivity = MainApplication.getTopActivity();
        if (topActivity == null || topActivity.isFinishing() || !com.ximalaya.ting.android.framework.g.b.cr(topActivity)) {
            return;
        }
        topActivity.runOnUiThread(new AnonymousClass241(str2, cVar, map, str));
        verifyCodeDialogFragment.a(((FragmentActivity) topActivity).getSupportFragmentManager(), "from_other", str2);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.request.CommonRequestM$241, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static class AnonymousClass241 implements Runnable {
        final /* synthetic */ String cgV;
        final /* synthetic */ String cgW;
        final /* synthetic */ com.ximalaya.ting.android.opensdk.b.c val$callback;
        final /* synthetic */ Map val$specificParams;

        AnonymousClass241(String str, com.ximalaya.ting.android.opensdk.b.c cVar, Map map, String str2) {
            this.cgV = str;
            this.val$callback = cVar;
            this.val$specificParams = map;
            this.cgW = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (CommonRequestM.verifyCodeDialogFragment == null) {
                VerifyCodeDialogFragment unused = CommonRequestM.verifyCodeDialogFragment = new VerifyCodeDialogFragment("from_other", this.cgV, new VerifyCodeDialogFragment.a() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.241.1
                    @Override // com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragment.a
                    public void Oo() {
                        if (CommonRequestM.verifyCodeDialogFragment != null) {
                            CommonRequestM.verifyCodeDialogFragment.dismissAllowingStateLoss();
                            VerifyCodeDialogFragment unused2 = CommonRequestM.verifyCodeDialogFragment = null;
                        }
                        if (AnonymousClass241.this.val$callback != null) {
                            AnonymousClass241.this.val$callback.onError(-2, "取消验证");
                        }
                    }

                    @Override // com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragment.a
                    public void gq(String str) {
                        try {
                            HashMap map = new HashMap();
                            if (AnonymousClass241.this.val$specificParams != null) {
                                map.putAll(AnonymousClass241.this.val$specificParams);
                            }
                            map.put("checkCode", str);
                            CommonRequestM.baseGetRequest(AnonymousClass241.this.cgW, map, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.241.1.1
                                @Override // com.ximalaya.ting.android.opensdk.b.c
                                public void onSuccess(String str2) {
                                    if (AnonymousClass241.this.val$callback != null) {
                                        AnonymousClass241.this.val$callback.onSuccess(str2);
                                    }
                                }

                                @Override // com.ximalaya.ting.android.opensdk.b.c
                                public void onError(int i, String str2) {
                                    if (AnonymousClass241.this.val$callback != null) {
                                        AnonymousClass241.this.val$callback.onError(i, str2);
                                    }
                                }
                            }, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.241.1.2
                                @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
                                public String success(String str2) {
                                    try {
                                        JSONObject jSONObject = new JSONObject(str2);
                                        if (jSONObject.has("ret")) {
                                            return jSONObject.optString("ret");
                                        }
                                        return null;
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                        return null;
                                    }
                                }
                            });
                            if (CommonRequestM.verifyCodeDialogFragment != null) {
                                CommonRequestM.verifyCodeDialogFragment.dismissAllowingStateLoss();
                                VerifyCodeDialogFragment unused2 = CommonRequestM.verifyCodeDialogFragment = null;
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }
        }
    }

    public static void getUploadToken(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(str, map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.243
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str2) {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    if (jSONObject.has("ret") && jSONObject.optInt("ret") == 0 && jSONObject.has("token")) {
                        return jSONObject.optString("token");
                    }
                    return null;
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }
        });
    }

    public static String uploadFile(String str, Map<String, File> map, Map<String, String> map2, com.ximalaya.ting.android.opensdk.b.d dVar) {
        try {
            ac acVarD = com.ximalaya.ting.android.opensdk.httputil.b.akQ().d(getInstanse().addHeader(new aa.a().ox(e.aad().aao() + "dtres/" + str + "/upload").b(new com.ximalaya.ting.android.opensdk.b.a(com.ximalaya.ting.android.opensdk.httputil.a.d("application/octet-stream", map, map2), dVar)), null).aDB());
            if (acVarD.aDD() / 100 != 2 && dVar != null) {
                dVar.onError(acVarD.aDD(), "服务器返回code不是200");
            }
            return new com.ximalaya.ting.android.opensdk.httputil.c(acVarD).akU();
        } catch (IOException e) {
            if (dVar != null) {
                dVar.onError(601, com.ximalaya.ting.android.opensdk.a.b.isDebug ? e.getMessage() : "数据异常");
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            if (dVar != null) {
                dVar.onError(601, com.ximalaya.ting.android.opensdk.a.b.isDebug ? e2.getMessage() : "数据异常");
            }
            return null;
        }
    }

    public static void uploadFile(Map<String, File> map, Map<String, String> map2, String str, com.ximalaya.ting.android.opensdk.httputil.g gVar) {
        try {
            com.ximalaya.ting.android.opensdk.httputil.b.akQ().a(getInstanse().addHeader(new aa.a().ox(str).b(new com.ximalaya.ting.android.opensdk.b.a(com.ximalaya.ting.android.opensdk.httputil.a.d("application/octet-stream", map, map2), new com.ximalaya.ting.android.opensdk.b.d() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.244
                @Override // com.ximalaya.ting.android.opensdk.b.d
                public void f(long j, long j2) {
                }

                @Override // com.ximalaya.ting.android.opensdk.b.d
                public void onError(int i, String str2) {
                }

                @Override // com.ximalaya.ting.android.opensdk.b.d
                public void onSuccess() {
                }
            })), map2).aDB(), gVar);
        } catch (Exception e) {
            gVar.s(0, com.ximalaya.ting.android.opensdk.a.b.isDebug ? e.getMessage() : "数据异常");
        }
    }

    public static String uploadFileWithUrl(String str, Map<String, File> map, Map<String, String> map2, com.ximalaya.ting.android.opensdk.b.d dVar) {
        try {
            ac acVarD = com.ximalaya.ting.android.opensdk.httputil.b.akQ().d(getInstanse().addHeader(new aa.a().ox(str).b(new com.ximalaya.ting.android.opensdk.b.a(com.ximalaya.ting.android.opensdk.httputil.a.d("application/octet-stream", map, map2), dVar)), null).aDB());
            if (acVarD.aDD() / 100 != 2 && dVar != null) {
                dVar.onError(acVarD.aDD(), "服务器返回code不是200");
            }
            return new com.ximalaya.ting.android.opensdk.httputil.c(acVarD).akU();
        } catch (IOException e) {
            if (dVar != null) {
                dVar.onError(601, com.ximalaya.ting.android.opensdk.a.b.isDebug ? e.getMessage() : "数据异常");
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            if (dVar != null) {
                dVar.onError(601, com.ximalaya.ting.android.opensdk.a.b.isDebug ? e2.getMessage() : "数据异常");
            }
            return null;
        }
    }

    public static void loadReportProperty(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().abJ(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.245
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void report(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Boolean> cVar, Integer num) {
        String strAcN;
        if (num.intValue() == 1 || num.intValue() == 5) {
            strAcN = e.aad().abK();
        } else if (num.intValue() == 2) {
            strAcN = e.aad().abL();
        } else {
            strAcN = num.intValue() == 6 ? e.aad().acN() : null;
        }
        basePostRequest(strAcN, map, cVar, new b<Boolean>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.246
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public Boolean success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                return Boolean.valueOf(new JSONObject(str).optInt("ret") == 0);
            }
        });
    }

    public static void getVerifyCode(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.a> cVar) {
        basePostRequest(e.aad().abM(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.247
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iO, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.a success(String str) throws Exception {
                return (com.ximalaya.ting.android.host.model.e.a) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.e.a.class);
            }
        });
    }

    public static void changeAccountInfo(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.a> cVar) {
        basePostRequest(e.aad().abN(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.248
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iO, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.a success(String str) throws Exception {
                return (com.ximalaya.ting.android.host.model.e.a) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.e.a.class);
            }
        });
    }

    public static void getShareSettingNext(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().abn(), null, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.249
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void setShareSetting(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar, String str) {
        basePostRequest(str, map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.250
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str2) throws Exception {
                return str2;
            }
        });
    }

    public static void getoDuiBaMall(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().abO(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.251
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void setGroup(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        basePostRequest(e.aad().abm(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.252
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void findInviteThird(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        basePostRequest(e.aad().abQ(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.254
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void getContentMsg(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().abR(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.255
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void getUnRegister(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().abS(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.256
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void doModifyPersonalInfo(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        basePostRequest(e.aad().abT(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.257
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void getUserInfo(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().abT(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.258
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void statDownLoadCDN(com.ximalaya.ting.android.player.a.a aVar) {
        if (aVar == null) {
            return;
        }
        try {
            com.ximalaya.ting.android.host.xdcs.f fVar = new com.ximalaya.ting.android.host.xdcs.f();
            fVar.setType("CDN");
            fVar.setProps(aVar);
            fVar.setTs(System.currentTimeMillis());
            ArrayList arrayList = new ArrayList();
            arrayList.add(fVar);
            i iVar = new i();
            iVar.events = arrayList;
            String json = new Gson().toJson(iVar);
            com.ximalaya.ting.android.xmutil.d.e("", "DownloadCDN stat body =" + json);
            if (TextUtils.isEmpty(json)) {
                return;
            }
            postCDNOrOnlineAdOrError(1, json);
        } catch (Exception unused) {
        }
    }

    public static void statOnlineAd(com.ximalaya.ting.android.host.model.ad.g gVar) {
        if (gVar == null) {
            return;
        }
        com.ximalaya.ting.android.host.xdcs.a aVar = new com.ximalaya.ting.android.host.xdcs.a();
        aVar.setType("AD");
        aVar.setProps(gVar);
        aVar.setTs(System.currentTimeMillis());
        ArrayList arrayList = new ArrayList();
        arrayList.add(aVar);
        i iVar = new i();
        iVar.events = arrayList;
        new com.ximalaya.ting.android.opensdk.util.a().b(iVar, new com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.259
            @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
            public void j(Exception exc) {
            }

            @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
            /* JADX INFO: renamed from: fm, reason: merged with bridge method [inline-methods] */
            public void bg(String str) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                CommonRequestM.postCDNOrOnlineAdOrError(0, str);
            }
        });
    }

    public static void statOnlineAd(Collection<com.ximalaya.ting.android.host.model.ad.b> collection, final com.ximalaya.ting.android.opensdk.b.c cVar) {
        if (collection == null || collection.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (com.ximalaya.ting.android.host.model.ad.b gVar : collection) {
            com.ximalaya.ting.android.host.xdcs.a aVar = new com.ximalaya.ting.android.host.xdcs.a();
            aVar.setType("AD");
            if ("soundComplete".equals(gVar.getLogType())) {
                gVar = new com.ximalaya.ting.android.host.model.ad.g(gVar);
            }
            aVar.setProps(gVar);
            aVar.setTs(System.currentTimeMillis());
            arrayList.add(aVar);
        }
        i iVar = new i();
        iVar.events = arrayList;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            new com.ximalaya.ting.android.opensdk.util.a().b(iVar, new com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.260
                @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
                public void j(Exception exc) {
                }

                @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
                /* JADX INFO: renamed from: fm, reason: merged with bridge method [inline-methods] */
                public void bg(String str) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    CommonRequestM.postOnlineAd(str, cVar);
                }
            });
            return;
        }
        try {
            String json = new Gson().toJson(iVar);
            if (TextUtils.isEmpty(json)) {
                return;
            }
            postOnlineAd(json, cVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void statCollectRegisterFlow(String str) {
        com.ximalaya.ting.android.host.model.ad.k.a aVar = new com.ximalaya.ting.android.host.model.ad.k.a();
        aVar.setUrlType(str);
        com.ximalaya.ting.android.host.model.ad.k kVar = new com.ximalaya.ting.android.host.model.ad.k();
        kVar.setType("REGISTERFLOW");
        kVar.setTs(System.currentTimeMillis());
        kVar.setProps(aVar);
        ArrayList arrayList = new ArrayList();
        arrayList.add(kVar);
        i iVar = new i();
        iVar.events = arrayList;
        com.ximalaya.ting.android.host.util.a.g.a(iVar, new com.ximalaya.ting.android.host.util.a.g.a() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.261
            @Override // com.ximalaya.ting.android.host.util.a.g.a
            public void hs(String str2) {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                CommonRequestM.postCDNOrOnlineAdOrError(3, str2);
            }
        });
    }

    public static void statCollectBtCDN(int i, long j, long j2, long j3) {
        String str = j2 + "";
        com.ximalaya.ting.android.host.xdcs.d dVar = new com.ximalaya.ting.android.host.xdcs.d();
        dVar.setBattery_cost(i + "");
        dVar.setTraffic_cost(j + "");
        dVar.setStart_time(str);
        dVar.setEnd_time(j3 + "");
        com.ximalaya.ting.android.host.xdcs.g gVar = new com.ximalaya.ting.android.host.xdcs.g();
        gVar.setType("TRAFFIC");
        gVar.setTraceId(v.getTraceId());
        gVar.setProps(dVar);
        ArrayList arrayList = new ArrayList();
        arrayList.add(gVar);
        j jVar = new j();
        jVar.events = arrayList;
        jVar.setSendTime("" + System.currentTimeMillis());
        String json = new Gson().toJson(jVar);
        ConnectivityManager connectivityManager = (ConnectivityManager) MainApplication.getMyApplicationContext().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (connectivityManager == null || activeNetworkInfo == null || !activeNetworkInfo.isAvailable() || TextUtils.isEmpty(json)) {
            return;
        }
        postCDNOrOnlineAdOrError(1, json);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void postOnlineAd(String str, com.ximalaya.ting.android.opensdk.b.c cVar) {
        postCDNOrOnlineAdOrError(0, str, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void postCDNOrOnlineAdOrError(int i, String str) {
        postCDNOrOnlineAdOrError(i, str, null);
    }

    private static void postCDNOrOnlineAdOrError(int i, String str, final com.ximalaya.ting.android.opensdk.b.c cVar) {
        String strAca;
        com.ximalaya.ting.android.routeservice.service.f.b bVar;
        if (i == 1) {
            strAca = e.aad().abW();
        } else if (i == 0) {
            strAca = e.aad().abY();
        } else if (i == 2) {
            strAca = e.aad().abZ();
        } else {
            strAca = i == 3 ? e.aad().aca() : null;
        }
        if (TextUtils.isEmpty(strAca) || (bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class)) == null) {
            return;
        }
        bVar.a(strAca, str, new com.ximalaya.ting.android.routeservice.service.f.a<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.262
            @Override // com.ximalaya.ting.android.routeservice.service.f.a
            public void onSuccess(String str2) {
                com.ximalaya.ting.android.opensdk.b.c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.onSuccess(str2);
                }
            }

            @Override // com.ximalaya.ting.android.routeservice.service.f.a
            public void onError(int i2, String str2) {
                com.ximalaya.ting.android.opensdk.b.c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.onError(i2, str2);
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.request.CommonRequestM$263, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static class AnonymousClass263 extends com.ximalaya.ting.android.opensdk.util.j<Void, Void, Void> {
        final /* synthetic */ String aug;
        final /* synthetic */ boolean cha;
        final /* synthetic */ Context val$context;

        AnonymousClass263(Context context, boolean z, String str) {
            this.val$context = context;
            this.cha = z;
            this.aug = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            try {
                EncryptUtil encryptUtilBH = EncryptUtil.bH(MainApplication.getMyApplicationContext());
                synchronized (encryptUtilBH) {
                    try {
                        String strBI = encryptUtilBH.bI(MainApplication.getMyApplicationContext());
                        if (!TextUtils.isEmpty(strBI)) {
                            String strEncode = URLEncoder.encode(encryptUtilBH.encryptByRc6Native(strBI), "UTF-8");
                            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.val$context.getSystemService("connectivity")).getActiveNetworkInfo();
                            if ((activeNetworkInfo != null && activeNetworkInfo.getType() == 1) || this.cha) {
                                CommonRequestM.basePostRequestWithGzipedStrSync(e.aad().abX(), strEncode, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.263.1
                                    @Override // com.ximalaya.ting.android.opensdk.b.c
                                    public void onError(int i, String str) {
                                    }

                                    @Override // com.ximalaya.ting.android.opensdk.b.c
                                    public void onSuccess(String str) {
                                        com.ximalaya.ting.android.opensdk.util.j.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.263.1.1
                                            @Override // java.lang.Runnable
                                            public void run() throws Throwable {
                                                com.ximalaya.ting.android.framework.g.k.T(System.currentTimeMillis() + "", AnonymousClass263.this.aug);
                                            }
                                        });
                                    }
                                }, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.263.2
                                    @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
                                    public String success(String str) throws Exception {
                                        return str;
                                    }
                                });
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return null;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public static void collectInfoCDN(Context context, String str, boolean z) {
        new AnonymousClass263(context, z, str).o(new Void[0]);
    }

    public static String uploadPic(String str, Map<String, File> map, Map<String, String> map2, com.ximalaya.ting.android.opensdk.b.d dVar) {
        try {
            return new com.ximalaya.ting.android.opensdk.httputil.c(com.ximalaya.ting.android.opensdk.httputil.b.akQ().d(getInstanse().addHeader(new aa.a().ox(str).b(new com.ximalaya.ting.android.opensdk.b.a(com.ximalaya.ting.android.opensdk.httputil.a.d("application/octet-stream", map, map2), dVar)), null).aDB())).akU();
        } catch (IOException unused) {
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void sendGiuid(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        basePostRequest(e.aad().ach(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.3
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void pingUrl(String str) {
        baseGetRequest(str, null, null, null);
    }

    public static void isPostLikeTag(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        basePostRequest(e.aad().aci(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.4
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void updateAppConfig(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().acj(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.5
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void getSkinInfo(com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.setting.b> cVar) {
        baseGetRequest(e.aad().acm(), null, cVar, new b<com.ximalaya.ting.android.host.model.setting.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.6
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.setting.b success(String str) throws Exception {
                com.ximalaya.ting.android.xmutil.d.d("Skin", "Get skin info: " + str);
                return com.ximalaya.ting.android.host.model.setting.b.fromJsonStr(str);
            }
        });
    }

    public static void mobileResume(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        basePostRequest(e.aad().ack(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.7
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return null;
            }
        });
    }

    public static void recommentTrack(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>> cVar) {
        baseGetRequest(e.aad().acl(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.8
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<TrackM> success(String str) throws Exception {
                return new com.ximalaya.ting.android.host.model.e.b<>(str, TrackM.class, "list");
            }
        });
    }

    public static void getCollectAlbums(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Map<Long, Integer>> cVar) {
        baseGetRequest(e.aad().aco(), map, cVar, new b<Map<Long, Integer>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.9
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ie, reason: merged with bridge method [inline-methods] */
            public Map<Long, Integer> success(String str) throws Exception {
                return (Map) new Gson().fromJson(new JSONObject(str).getString("status"), new com.google.gson.c.a<Map<Long, Integer>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.9.1
                }.getType());
            }
        });
    }

    public static void postUserLocationInfo(String str) {
        com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
        if (bVar != null) {
            bVar.a(e.aad().abV(), str, null);
        }
    }

    protected static Map<String, String> mainAppToOpenSDKParams(Map<String, String> map, String str) {
        HashMap map2 = new HashMap();
        map2.put("track_base_url", str);
        map2.putAll(map);
        map2.put("page", map.get("pageId"));
        if (map.containsKey("pageSize")) {
            map2.put("count", map.get("pageSize"));
        }
        return map2;
    }

    public static void removeParamExtras(Map<String, String> map) {
        map.remove("track_base_url");
        map.remove("total_page");
        map.remove("pre_page");
        if (map.containsKey("pageId")) {
            map.put("pageId", map.remove("page"));
        }
        if (map.containsKey("pageSize")) {
            map.put("pageSize", map.remove("count"));
        }
    }

    public static void getTrackListM(Map<String, String> map, final com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.opensdk.model.track.a> cVar) {
        final HashMap map2 = new HashMap();
        map2.putAll(map);
        com.ximalaya.ting.android.xmutil.d.d("CommonRequestM", "播放器请求=====getTrackListM==" + map2.toString());
        String str = (String) map2.remove("track_base_url");
        removeParamExtras(map2);
        if (e.aad().aaM().equals(str)) {
            map2.put("url_from", "tracklist");
            getAlbumInfo(map2, new com.ximalaya.ting.android.opensdk.b.c<AlbumM>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.10
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public void onSuccess(AlbumM albumM) {
                    cVar.onSuccess(TrackM.setTrackTypeInList(albumM.getCommonTrackList()));
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str2) {
                    cVar.onError(i, str2);
                }
            });
            return;
        }
        if (e.aad().aaZ().equals(str)) {
            getRankTrackList(map2, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.q.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.11
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(com.ximalaya.ting.android.host.model.q.b<TrackM> bVar) {
                    cVar.onSuccess(com.ximalaya.ting.android.host.model.e.b.toCommonTrackList(bVar));
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str2) {
                    cVar.onError(i, str2);
                }
            });
            return;
        }
        if (e.aad().abi().equals(str)) {
            getUserFavorTrack(map2, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.12
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(com.ximalaya.ting.android.host.model.e.b<TrackM> bVar) {
                    cVar.onSuccess(TrackM.setTrackTypeInList(com.ximalaya.ting.android.host.model.e.b.toCommonTrackList(bVar)));
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str2) {
                    cVar.onError(i, str2);
                }
            });
            return;
        }
        if (e.aad().abd().equals(str)) {
            getAnchorAllTrackList(map2, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.14
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(com.ximalaya.ting.android.host.model.e.b<TrackM> bVar) {
                    cVar.onSuccess(TrackM.setTrackTypeInList(com.ximalaya.ting.android.host.model.e.b.toCommonTrackList(bVar)));
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str2) {
                    cVar.onError(i, str2);
                }
            });
            return;
        }
        if (e.aad().acx().equals(str)) {
            getBulletTrackList(map2, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.15
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(com.ximalaya.ting.android.host.model.e.b<TrackM> bVar) {
                    cVar.onSuccess(TrackM.setTrackTypeInList(com.ximalaya.ting.android.host.model.e.b.toCommonTrackList(bVar)));
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str2) {
                    cVar.onError(i, str2);
                }
            });
            return;
        }
        if (e.aad().acD().equals(str)) {
            map2.remove(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID);
            getPlayHistory(map2, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.16
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(com.ximalaya.ting.android.host.model.e.b<TrackM> bVar) {
                    cVar.onSuccess(TrackM.setTrackTypeInList(com.ximalaya.ting.android.host.model.e.b.toCommonTrackList(bVar)));
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str2) {
                    cVar.onError(i, str2);
                }
            });
            return;
        }
        if (e.aad().aba().equals(str)) {
            getRankTrackListForPlayer(map2, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.17
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(com.ximalaya.ting.android.host.model.e.b<TrackM> bVar) {
                    cVar.onSuccess(TrackM.setTrackTypeInList(com.ximalaya.ting.android.host.model.e.b.toCommonTrackList(bVar)));
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str2) {
                    cVar.onError(i, str2);
                }
            });
            return;
        }
        if (e.aad().aag().equals(str)) {
            getHeadLineListData(map2, new com.ximalaya.ting.android.opensdk.b.c<AlbumM>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.18
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public void onSuccess(AlbumM albumM) {
                    if (albumM == null || albumM.getCommonTrackList() == null) {
                        cVar.onError(0, "列表为空！");
                    } else {
                        cVar.onSuccess(albumM.getCommonTrackList());
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str2) {
                    cVar.onError(i, str2);
                }
            });
            return;
        }
        if (e.aad().afb().equals(str)) {
            getTingListTrackList(map2, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.19
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(com.ximalaya.ting.android.host.model.e.b<TrackM> bVar) {
                    cVar.onSuccess(TrackM.setTrackTypeInList(com.ximalaya.ting.android.host.model.e.b.toCommonTrackList(bVar)));
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str2) {
                    cVar.onError(i, str2);
                }
            });
            return;
        }
        if (e.aad().abs().equals(str)) {
            com.ximalaya.ting.android.opensdk.player.service.f fVarAoh = XmPlayerService.anZ().aoh();
            if (fVarAoh == null) {
                cVar.onError(0, "track or curTrackList is null");
            }
            int iAmO = fVarAoh.amO();
            if (iAmO + 3 < fVarAoh.anm()) {
                cVar.onError(0, "isn't the correct time to fetch data");
                return;
            }
            PlayableModel playableModelAnp = fVarAoh.anp();
            if (playableModelAnp == null) {
                cVar.onError(0, "playableModel is null");
            }
            Track track = (Track) playableModelAnp;
            if (track.getAlbum() != null) {
                map2.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, track.getAlbum().getAlbumId() + "");
            }
            map2.put("ratio", ((track.getLastPlayedMills() * 0.001f) / track.getDuration()) + "");
            map2.put("duration", (((float) track.getLastPlayedMills()) * 0.001f) + "");
            map2.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, track.getDataId() + "");
            map2.put("index", (iAmO + 1) + "");
            map2.put("length", fVarAoh.anm() + "");
            getOneKeyListenNewPlusTrackList(map2, new com.ximalaya.ting.android.opensdk.b.c<List<Track>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.20
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
                public void onSuccess(List<Track> list) {
                    if (list == null || list.size() == 0) {
                        cVar.onError(0, "tracks is null");
                        return;
                    }
                    com.ximalaya.ting.android.opensdk.model.track.c cVar2 = new com.ximalaya.ting.android.opensdk.model.track.c();
                    cVar2.setTracks(list);
                    String str2 = (String) map2.get("total_page");
                    int i = 5000;
                    if (str2 != null) {
                        try {
                            i = Integer.parseInt(str2);
                        } catch (Exception e) {
                            com.ximalaya.ting.android.xmutil.d.e("CommonRequestM", "totalPage parse error: " + e.getMessage());
                        }
                    }
                    cVar2.setTotalPage(i);
                    cVar2.setRepeatless(true);
                    cVar.onSuccess(cVar2);
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str2) {
                    cVar.onError(i, str2);
                }
            });
            return;
        }
        if (e.aad().afq().equals(str)) {
            getOneKeyListenQueryForPlayer(map2, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.opensdk.model.track.c>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.21
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(com.ximalaya.ting.android.opensdk.model.track.c cVar2) {
                    cVar.onSuccess(cVar2);
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str2) {
                    cVar.onError(i, str2);
                }
            });
        } else {
            cVar.onError(TbsListener.ErrorCode.INFO_CODE_BASE, "加载失败");
            o.O("getNextPlayList", "error in matching with relative url,没有找到匹配的url");
        }
    }

    public static void getHeadLineListData(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<AlbumM> cVar) {
        final HashMap map2 = new HashMap();
        map2.put("track_base_url", e.aad().aag());
        map2.putAll(map);
        if (map.containsKey("page")) {
            map2.put("pageId", map.remove("page"));
        }
        baseGetRequest(e.aad().aag() + System.currentTimeMillis(), map2, cVar, new b<AlbumM>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.22
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ig, reason: merged with bridge method [inline-methods] */
            public AlbumM success(String str) throws Exception {
                JSONObject jSONObject = new JSONObject(str);
                if (!jSONObject.has("ret")) {
                    return null;
                }
                AlbumM albumM = new AlbumM();
                albumM.parseAlbumMNew(jSONObject);
                if (albumM.getCommonTrackList() == null) {
                    return albumM;
                }
                map2.put("total_page", String.valueOf(albumM.getCommonTrackList().getTotalPage()));
                if (map2.containsKey("pageId")) {
                    Map map3 = map2;
                    map3.put("page", map3.remove("pageId"));
                }
                albumM.getCommonTrackList().setParams(map2);
                return albumM;
            }
        });
    }

    private static void getPlayListInAlbum(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<List<TrackM>> cVar) {
        baseGetRequest(e.aad().acp(), map, cVar, new b<List<TrackM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.23
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
            public List<TrackM> success(String str) throws Exception {
                JSONArray jSONArray = new JSONObject(str).getJSONArray("data");
                if (jSONArray == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(new TrackM(jSONArray.getString(i)));
                }
                return arrayList;
            }
        });
    }

    public static void bindAppForQQ(Context context) throws m, IOException {
        String channelInApk = com.ximalaya.ting.android.host.util.a.c.getChannelInApk(context);
        if (channelInApk == null || !channelInApk.equals("and-f5-ocpa")) {
            return;
        }
        String str = "https://t.gdt.qq.com/conv/app/0/conv";
        String strEn = com.ximalaya.ting.android.xmutil.f.fO(context) ? com.ximalaya.ting.android.host.util.a.c.en(context) : com.ximalaya.ting.android.host.util.a.c.ZJ();
        String str2 = System.currentTimeMillis() + "";
        String imei = u.getIMEI(context);
        String strJr = n.jr("app_type=ANDROID&client_ip=" + strEn + "&conv_time=" + str2 + "&muid=" + imei + "&sign_key=e1b937ea72dc81ce");
        HashMap map = new HashMap();
        map.put("muid", imei);
        map.put("conv_time", str2);
        map.put("client_ip", strEn);
        map.put("encstr", strJr);
        map.put("encver", "1.0");
        map.put("advertiser_id", "");
        map.put("app_type", "ANDROID");
        map.put("conv_type", "104");
        try {
            com.ximalaya.ting.android.opensdk.httputil.b.akQ().d(getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.m(str, map), map).aDB());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void deleteFeed(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<JSONObject> cVar) {
        basePostRequest(e.aad().acs(), map, cVar, new b<JSONObject>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.25
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ih, reason: merged with bridge method [inline-methods] */
            public JSONObject success(String str) throws Exception {
                return new JSONObject(str);
            }
        });
    }

    public static void getSubscribeAlbumList(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<AlbumM>> cVar) {
        baseGetRequest(e.aad().acq(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<AlbumM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.26
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<AlbumM> success(String str) throws Exception {
                JSONObject jSONObjectJN = l.jN(str);
                if (jSONObjectJN == null) {
                    return null;
                }
                return new com.ximalaya.ting.android.host.model.e.b<>(jSONObjectJN.optJSONObject("data").optString("subscribeAlbumResult"), AlbumM.class, "list");
            }
        });
    }

    private static com.ximalaya.ting.android.opensdk.b.c getCallBackForOpenCallBack(final com.ximalaya.ting.android.opensdk.httputil.f fVar) {
        return new com.ximalaya.ting.android.opensdk.b.c() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.27
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(Object obj) {
                fVar.onSuccess(new com.google.gson.f().yT().yU().toJson(obj));
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                fVar.onError(i, str);
            }
        };
    }

    public static void getHotAlbum(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<AlbumM>> cVar) {
        baseGetRequest(e.aad().acv(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<AlbumM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.28
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<AlbumM> success(String str) throws Exception {
                return new com.ximalaya.ting.android.host.model.e.b<>(str, AlbumM.class, "list");
            }
        });
    }

    public static void getBulletTrackList(final Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>> cVar) {
        map.put("pageId", map.remove("page"));
        map.put("pageSize", map.remove("count"));
        map.put("track_base_url", e.aad().acx());
        baseGetRequest(e.aad().acx(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.29
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<TrackM> success(String str) throws Exception {
                com.ximalaya.ting.android.host.model.e.b<TrackM> bVar = new com.ximalaya.ting.android.host.model.e.b<>(str, TrackM.class, "list", true);
                Map map2 = map;
                map2.put("page", map2.remove("pageId"));
                Map map3 = map;
                map3.put("count", map3.remove("pageSize"));
                map.put("total_page", bVar.getMaxPageId() + "");
                bVar.setParams(map);
                return bVar;
            }
        });
    }

    public static void getRankAlbumListFromCarlife(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<AlbumM>> cVar) {
        baseGetRequest(e.aad().abb(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<AlbumM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.30
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<AlbumM> success(String str) throws Exception {
                return new com.ximalaya.ting.android.host.model.e.b<>(str, AlbumM.class, "list");
            }
        });
    }

    public static void getNonceRequest(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().ado(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.31
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void getPassportNonceRequest(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().adp() + System.currentTimeMillis(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.32
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return new JSONObject(str).optString(com.ximalaya.ting.android.hybridview.e.a.a.cIg);
            }
        });
    }

    public static void postWeiXinMessage(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar, String str) {
        basePostRequest(e.aad().adq(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.33
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str2) throws Exception {
                return str2;
            }
        }, str);
    }

    public static void getPlayHistory(final Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>> cVar) {
        if (map.containsKey("page")) {
            map.put("pageId", map.remove("page"));
            map.put("pageSize", map.remove("count"));
        }
        baseGetRequest(e.aad().acD(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.34
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<TrackM> success(String str) throws Exception {
                map.put("track_base_url", e.aad().acD());
                com.ximalaya.ting.android.host.model.e.b<TrackM> bVar = new com.ximalaya.ting.android.host.model.e.b<>(str, TrackM.class, "list");
                map.put("total_page", bVar.getMaxPageId() + "");
                map.put("page", bVar.getPageId() + "");
                Map map2 = map;
                StringBuilder sb = new StringBuilder();
                sb.append("");
                sb.append(bVar.getPageId() > 1 ? bVar.getPageId() - 1 : 0);
                map2.put("pre_page", sb.toString());
                Map map3 = map;
                map3.put("count", map3.remove("pageSize"));
                bVar.setParams(map);
                return bVar;
            }
        });
    }

    private static void getRankTrackListForPlayer(final Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>> cVar) {
        if (map.containsKey("page")) {
            map.put("pageId", map.remove("page"));
            map.put("pageSize", map.remove("count"));
        }
        baseGetRequest(e.aad().aba(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.36
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<TrackM> success(String str) throws Exception {
                map.put("track_base_url", e.aad().aba());
                com.ximalaya.ting.android.host.model.e.b<TrackM> bVar = new com.ximalaya.ting.android.host.model.e.b<>(str, TrackM.class, "list");
                map.put("total_page", bVar.getMaxPageId() + "");
                Map map2 = map;
                map2.put("page", map2.remove("pageId"));
                Map map3 = map;
                map3.put("count", map3.remove("pageSize"));
                bVar.setParams(map);
                return bVar;
            }
        });
    }

    public static void getDifference(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().acE(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.37
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                return new com.google.gson.p().bX(str).zc().bU("amount").yX().toString();
            }
        });
    }

    public static void collectDownloadCDN(Track track, Map<String, String> map) {
        long j;
        long j2;
        boolean z;
        String str = "";
        boolean z2 = false;
        try {
            j = map.containsKey("startDownloadTime") ? Long.parseLong(map.get("startDownloadTime")) : 0L;
            try {
                j2 = map.containsKey("endDownloadTime") ? Long.parseLong(map.get("endDownloadTime")) : 0L;
                try {
                    z = map.containsKey("ispatch") ? Boolean.parseBoolean(map.get("ispatch")) : false;
                    try {
                        z2 = map.containsKey("downloadComplete") ? Boolean.parseBoolean(map.get("downloadComplete")) : false;
                        if (map.containsKey("sequenceId")) {
                            str = map.get("sequenceId");
                        }
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    z = false;
                }
            } catch (Exception unused3) {
                j2 = 0;
            }
        } catch (Exception unused4) {
            j = 0;
            j2 = 0;
        }
        if (track == null || TextUtils.isEmpty(track.getSequenceId()) || track.getDataId() <= 0) {
            return;
        }
        HashMap map2 = new HashMap();
        if (track.getStartTime() == null) {
            track.setStartTime("" + v.ZH());
        }
        map2.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, track.getDataId() + "");
        map2.put("downloadSize", track.getDownloadSize() + "");
        map2.put("trackDuration", track.getDuration() + "");
        map2.put("downloadDuration", (j2 - j) + "");
        map2.put("isBatch", z + "");
        map2.put(com.ximalaya.ting.android.host.xdcs.a.b.IS_PAID, track.isPayTrack() + "");
        map2.put(com.ximalaya.ting.android.host.xdcs.a.b.START_TIME, j + "");
        track.setDownloadedSize(track.getDownloadedSize());
        if (track.getDownloadedSize() == 0) {
            map2.put("downloadPercent", "0.0");
        } else if (track.getDownloadSize() > 0) {
            if (z2) {
                map2.put("downloadPercent", "100.00");
            } else {
                double downloadedSize = track.getDownloadedSize();
                Double.isNaN(downloadedSize);
                double downloadSize = track.getDownloadSize();
                Double.isNaN(downloadSize);
                map2.put("downloadPercent", com.ximalaya.ting.android.host.util.a.j.a((downloadedSize * 100.0d) / downloadSize, 1));
            }
        }
        map2.put("sendDataTime", System.currentTimeMillis() + "");
        map2.put("clientTraffic", track.getDownloadedSize() + "");
        if (!TextUtils.isEmpty(v.getTraceId())) {
            map2.put("traceId", "" + v.getTraceId() + "");
        }
        if (!TextUtils.isEmpty(str)) {
            map2.put("sequenceId", str + "");
        }
        map2.put("verifyToken", genSignature(MainApplication.getMyApplicationContext(), map2));
        baseGetRequest(e.aad().acB(), map2, null, new b<JSONObject>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.38
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ih, reason: merged with bridge method [inline-methods] */
            public JSONObject success(String str2) throws Exception {
                if (TextUtils.isEmpty(str2)) {
                    return null;
                }
                return new JSONObject(str2);
            }
        });
    }

    public static void uploadErrorInfo(String str, final com.ximalaya.ting.android.opensdk.b.c<Boolean> cVar) {
        String strAbW = e.aad().abW();
        com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
        if (bVar != null) {
            bVar.a(strAbW, str, new com.ximalaya.ting.android.routeservice.service.f.a<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.39
                @Override // com.ximalaya.ting.android.routeservice.service.f.a
                public void onSuccess(String str2) {
                    com.ximalaya.ting.android.opensdk.b.c cVar2 = cVar;
                    if (cVar2 != null) {
                        cVar2.onSuccess(true);
                    }
                }

                @Override // com.ximalaya.ting.android.routeservice.service.f.a
                public void onError(int i, String str2) {
                    com.ximalaya.ting.android.opensdk.b.c cVar2 = cVar;
                    if (cVar2 != null) {
                        cVar2.onError(i, str2);
                    }
                }
            });
        }
    }

    public static int getRealTrackQuality(int i) {
        if (i < 0) {
            i = com.ximalaya.ting.android.host.util.p.getDownloadService().getTrackQualityLevel();
        }
        if (i == 100) {
            return "WIFI".equals(com.ximalaya.ting.android.host.util.c.c.eE(mContext)) ? 1 : 0;
        }
        return i;
    }

    public static void getDownloadVideoInfoSync(Track track) throws Exception {
        if (track == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("device", "android");
        map.put("isDownload", "true");
        map.put("videoQualityLevel", String.valueOf(track.getVideoQualityLevel()));
        try {
            try {
                JSONObject jSONObject = new JSONObject(new com.ximalaya.ting.android.opensdk.httputil.c(com.ximalaya.ting.android.opensdk.httputil.b.akQ().d(getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.d(e.aad().aU(track.getDataId()), map), new HashMap()).aDB())).akU());
                if (jSONObject.optInt("ret") == 0) {
                    String chargeJsonAndGetUrl = parseChargeJsonAndGetUrl(track, jSONObject, true);
                    if (TextUtils.isEmpty(chargeJsonAndGetUrl)) {
                        throw new RuntimeException("realUrl parse error");
                    }
                    track.setVideoDownloadUrl(chargeJsonAndGetUrl);
                    return;
                }
                throw new RuntimeException();
            } catch (Exception e) {
                throw e;
            }
        } catch (Exception e2) {
            throw e2;
        }
    }

    public static void getDownloadTrackInfoSyn(Track track) throws Exception {
        if (track == null) {
            return;
        }
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder();
        sb.append(track.getAnnouncer() == null ? 0L : track.getAnnouncer().getAnnouncerId());
        sb.append("");
        map.put(Oauth2AccessToken.KEY_UID, sb.toString());
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, "" + track.getDataId());
        map.put("trackQualityLevel", String.valueOf(getRealTrackQuality(track.getTrackQualityLevel())));
        map.put("device", "android");
        try {
            try {
                String strAkU = new com.ximalaya.ting.android.opensdk.httputil.c(com.ximalaya.ting.android.opensdk.httputil.b.akQ().d(getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.d(e.aad().ay((String) map.get(Oauth2AccessToken.KEY_UID), (String) map.get(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID)), map), new HashMap()).aDB())).akU();
                Track trackByGetDownloadInfo = TrackM.parseTrackByGetDownloadInfo(track, strAkU);
                if (trackByGetDownloadInfo != null && trackByGetDownloadInfo.getAlbum() != null && trackByGetDownloadInfo.getAnnouncer() != null && trackByGetDownloadInfo.getAlbum().getAlbumId() != 0 && trackByGetDownloadInfo.getAnnouncer().getAnnouncerId() != 0) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(strAkU);
                if (jSONObject.has("msg")) {
                    g.fz(jSONObject.optString("msg"));
                } else {
                    g.fz("获取下载信息错误");
                }
                throw new Exception(strAkU);
            } catch (Exception e) {
                throw e;
            }
        } catch (Exception e2) {
            throw e2;
        }
    }

    public static <T> void basePostRequest(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<T> cVar, b<T> bVar) {
        basePostRequest(str, map, cVar, bVar, null);
    }

    public static <T> void basePostRequestWithStr(String str, String str2, com.ximalaya.ting.android.opensdk.b.c<T> cVar, b<T> bVar) {
        basePostRequest(str, null, cVar, bVar, str2);
    }

    public static <T> void basePostRequestWithStr(String str, Map<String, String> map, String str2, com.ximalaya.ting.android.opensdk.b.c<T> cVar, b<T> bVar) {
        basePostRequest(str, map, cVar, bVar, str2);
    }

    public static <T> void basePostRequest(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<T> cVar, b<T> bVar, String str2, int i) {
        basePostRequest(str, map, cVar, bVar, str2, i, "application/json");
    }

    public static <T> void basePostRequest(final String str, final Map<String, String> map, final com.ximalaya.ting.android.opensdk.b.c<T> cVar, final b<T> bVar, final String str2, final int i, final String str3) {
        if (checkUrlValid(str)) {
            mExecutorService.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.40
                @Override // java.lang.Runnable
                public void run() {
                    aa.a aVarQ;
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            aVarQ = com.ximalaya.ting.android.opensdk.httputil.a.m(str, map);
                        } else {
                            aVarQ = com.ximalaya.ting.android.opensdk.httputil.a.q(str, str2, str3);
                        }
                        CommonRequestM.doAsync(CommonRequestM.getInstanse().addHeader(aVarQ, map, str).aDB(), str, map, cVar, bVar, str2, i);
                    } catch (m e) {
                        if (cVar != null) {
                            CommonRequestM.delivery.a(e.getErrorCode(), e.getErrorMessage(), cVar);
                        }
                    }
                }
            });
        } else if (cVar != null) {
            delivery.a(1015, "请求失败，URL 超过" + com.ximalaya.ting.android.opensdk.httputil.a.URL_MAX_LENGTH + com.ximalaya.ting.android.host.manager.a.b.TAG, cVar);
        }
    }

    public static <T> void basePostRequest(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<T> cVar, b<T> bVar, String str2) {
        basePostRequest(str, map, cVar, bVar, str2, com.ximalaya.ting.android.opensdk.httputil.b.cJK);
    }

    public static <T> void basePostRequestParmasToJson(final String str, Map<String, String> map, final com.ximalaya.ting.android.opensdk.b.c<T> cVar, final b<T> bVar) {
        com.ximalaya.ting.android.host.util.a.g.a(map, new com.ximalaya.ting.android.host.util.a.g.a() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.41
            @Override // com.ximalaya.ting.android.host.util.a.g.a
            public void hs(String str2) {
                CommonRequestM.basePostRequest(str, null, cVar, bVar, str2, com.ximalaya.ting.android.opensdk.httputil.b.cJK);
            }
        });
    }

    public static <T> void basePostRequestParmasToJson(String str, com.google.gson.n nVar, com.ximalaya.ting.android.opensdk.b.c<T> cVar, b<T> bVar) {
        if (nVar == null) {
            nVar = new com.google.gson.n();
        }
        basePostRequest(str, null, cVar, bVar, nVar.toString(), com.ximalaya.ting.android.opensdk.httputil.b.cJK);
    }

    public static String basePostRequestParamsToJsonSync(String str, Map<String, String> map) throws m {
        ac acVarD;
        try {
            try {
                acVarD = com.ximalaya.ting.android.opensdk.httputil.b.akQ().d(getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.q(str, new Gson().toJson(map), "application/json"), map, str).aDB());
            } catch (Exception e) {
                e.printStackTrace();
                acVarD = null;
            }
            if (acVarD != null) {
                try {
                    return new com.ximalaya.ting.android.opensdk.httputil.c(acVarD).akU();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
            return null;
        } catch (m e3) {
            throw e3;
        }
    }

    public static <T> void basePostRequestWithGzipedStr(final String str, final String str2, final com.ximalaya.ting.android.opensdk.b.c<T> cVar, final b<T> bVar) {
        if (!TextUtils.isEmpty(str2)) {
            mExecutorService.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.42
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    Throwable th;
                    ByteArrayOutputStream byteArrayOutputStream;
                    IOException e;
                    UnsupportedEncodingException e2;
                    m e3;
                    ByteArrayOutputStream byteArrayOutputStream2 = null;
                    try {
                        try {
                            byte[] bytes = str2.getBytes("UTF-8");
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                                gZIPOutputStream.write(bytes);
                                gZIPOutputStream.close();
                                aa aaVarADB = CommonRequestM.getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.a(str, byteArrayOutputStream.toByteArray(), "application/json"), null).bz("Content-Encoding", "gzip").bz("Transfer-Encoding", "chunked").aDB();
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                                if (aaVarADB == null) {
                                    return;
                                }
                                CommonRequestM.doAsync(aaVarADB, str, null, cVar, bVar, com.ximalaya.ting.android.opensdk.httputil.b.cJK);
                            } catch (m e5) {
                                e3 = e5;
                                CommonRequestM.delivery.a(e3.getErrorCode(), com.ximalaya.ting.android.opensdk.a.b.isDebug ? e3.getMessage() : "数据异常", cVar);
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException e6) {
                                    e6.printStackTrace();
                                }
                            } catch (UnsupportedEncodingException e7) {
                                e2 = e7;
                                e2.printStackTrace();
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException e8) {
                                    e8.printStackTrace();
                                }
                            } catch (IOException e9) {
                                e = e9;
                                e.printStackTrace();
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException e10) {
                                    e10.printStackTrace();
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                byteArrayOutputStream2.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                            throw th;
                        }
                    } catch (m e12) {
                        byteArrayOutputStream = null;
                        e3 = e12;
                    } catch (UnsupportedEncodingException e13) {
                        byteArrayOutputStream = null;
                        e2 = e13;
                    } catch (IOException e14) {
                        byteArrayOutputStream = null;
                        e = e14;
                    } catch (Throwable th3) {
                        th = th3;
                        byteArrayOutputStream2.close();
                        throw th;
                    }
                }
            });
        } else if (cVar != null) {
            cVar.onError(com.ximalaya.ting.android.opensdk.httputil.b.ERROR_CODE_DEFALUT, "upload string cannot be null");
        }
    }

    public static <T> void basePostRequestWithGzipedStrSync(String str, String str2, com.ximalaya.ting.android.opensdk.b.c<T> cVar, b<T> bVar) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        if (TextUtils.isEmpty(str2)) {
            if (cVar != null) {
                delivery.a(com.ximalaya.ting.android.opensdk.httputil.b.ERROR_CODE_DEFALUT, "upload string cannot be null", cVar);
                return;
            }
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            try {
                byte[] bytes = str2.getBytes("UTF-8");
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    gZIPOutputStream.write(bytes);
                    gZIPOutputStream.close();
                    aa aaVarADB = getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.a(str, byteArrayOutputStream.toByteArray(), "application/json"), null, str).bz("Content-Encoding", "gzip").bz("Transfer-Encoding", "chunked").aDB();
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    if (aaVarADB == null) {
                        return;
                    }
                    doSync(aaVarADB, str, null, cVar, bVar, null, com.ximalaya.ting.android.opensdk.httputil.b.cJK);
                } catch (m e2) {
                    e = e2;
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    delivery.a(e.getErrorCode(), com.ximalaya.ting.android.opensdk.a.b.isDebug ? e.getMessage() : "数据异常", cVar);
                    try {
                        byteArrayOutputStream2.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                } catch (UnsupportedEncodingException e4) {
                    e = e4;
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    e.printStackTrace();
                    try {
                        byteArrayOutputStream2.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                } catch (IOException e6) {
                    e = e6;
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    e.printStackTrace();
                    try {
                        byteArrayOutputStream2.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e8) {
                        e8.printStackTrace();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = null;
            }
        } catch (m e9) {
            e = e9;
        } catch (UnsupportedEncodingException e10) {
            e = e10;
        } catch (IOException e11) {
            e = e11;
        }
    }

    public static <T> void basePostRequestWithGzipedStrParam(final String str, final String str2, final Map<String, String> map, final com.ximalaya.ting.android.opensdk.b.c<T> cVar, final b<T> bVar) {
        if (!TextUtils.isEmpty(str2)) {
            mExecutorService.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.43
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    Throwable th;
                    ByteArrayOutputStream byteArrayOutputStream;
                    IOException e;
                    UnsupportedEncodingException e2;
                    m e3;
                    ByteArrayOutputStream byteArrayOutputStream2 = null;
                    try {
                        try {
                            byte[] bytes = str2.getBytes("UTF-8");
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                                gZIPOutputStream.write(bytes);
                                gZIPOutputStream.close();
                                map.put("sendDataTime", "" + System.currentTimeMillis());
                                map.put("data", com.ximalaya.ting.android.opensdk.httputil.util.a.o(byteArrayOutputStream.toByteArray()));
                                com.ximalaya.ting.android.host.util.g.G(map);
                                map.remove("data");
                                aa aaVarADB = CommonRequestM.getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.a(str, byteArrayOutputStream.toByteArray(), "application/json"), null).bz("Content-Encoding", "gzip").bz("Transfer-Encoding", "chunked").aDB();
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                                if (aaVarADB == null) {
                                    return;
                                }
                                CommonRequestM.doAsync(aaVarADB, str, null, cVar, bVar, com.ximalaya.ting.android.opensdk.httputil.b.cJK);
                            } catch (m e5) {
                                e3 = e5;
                                CommonRequestM.delivery.a(e3.getErrorCode(), com.ximalaya.ting.android.opensdk.a.b.isDebug ? e3.getMessage() : "数据异常", cVar);
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException e6) {
                                    e6.printStackTrace();
                                }
                            } catch (UnsupportedEncodingException e7) {
                                e2 = e7;
                                e2.printStackTrace();
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException e8) {
                                    e8.printStackTrace();
                                }
                            } catch (IOException e9) {
                                e = e9;
                                e.printStackTrace();
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException e10) {
                                    e10.printStackTrace();
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                byteArrayOutputStream2.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                            throw th;
                        }
                    } catch (m e12) {
                        byteArrayOutputStream = null;
                        e3 = e12;
                    } catch (UnsupportedEncodingException e13) {
                        byteArrayOutputStream = null;
                        e2 = e13;
                    } catch (IOException e14) {
                        byteArrayOutputStream = null;
                        e = e14;
                    } catch (Throwable th3) {
                        th = th3;
                        byteArrayOutputStream2.close();
                        throw th;
                    }
                }
            });
        } else if (cVar != null) {
            cVar.onError(com.ximalaya.ting.android.opensdk.httputil.b.ERROR_CODE_DEFALUT, "upload string cannot be null");
        }
    }

    public static void postMeiZu(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        basePostRequest(e.aad().adi(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.44
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void statToUmeng(String str) {
        Context context;
        if (TextUtils.isEmpty(str) || (context = mContext) == null) {
            return;
        }
        MobclickAgent.reportError(context, str);
    }

    public static void getAlbumPageNewContents(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<AlbumM> cVar) {
        baseGetRequest(e.aad().adj() + "/ts-" + System.currentTimeMillis(), map, cVar, new b<AlbumM>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.45
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ig, reason: merged with bridge method [inline-methods] */
            public AlbumM success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                AlbumM albumM = new AlbumM();
                albumM.parseAlbumMNew(new JSONObject(str));
                return albumM;
            }
        });
    }

    public static void getAlbumPageNewContentsNew(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<AlbumM> cVar) {
        baseGetRequest(e.aad().adk() + "/ts-" + System.currentTimeMillis(), map, cVar, new b<AlbumM>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.47
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ig, reason: merged with bridge method [inline-methods] */
            public AlbumM success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                AlbumM albumM = new AlbumM();
                albumM.parseAlbumMNew(new JSONObject(str));
                return albumM;
            }
        });
    }

    public static void getAlbumSimpleInfo(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<AlbumM> cVar) {
        getAlbumSimpleInfo(map, cVar, false);
    }

    public static void getAlbumSimpleInfo(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<AlbumM> cVar, boolean z) {
        String strAdm;
        if (z) {
            strAdm = e.aad().adm();
        } else {
            strAdm = e.aad().adl() + "/ts-" + System.currentTimeMillis();
        }
        baseGetRequest(strAdm, map, cVar, new b<AlbumM>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.48
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ig, reason: merged with bridge method [inline-methods] */
            public AlbumM success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                AlbumM albumM = new AlbumM();
                albumM.parseSimpleAlbum(new JSONObject(str));
                return albumM;
            }
        });
    }

    public static Context getContext() {
        Context context = mContext;
        if (context != null) {
            return context;
        }
        mContext = MainApplication.getMyApplicationContext();
        return mContext;
    }

    public static void getVideoInfo(Track track, long j, com.ximalaya.ting.android.opensdk.b.c<String[]> cVar) {
        getVideoInfo(track, j, false, 0, cVar);
    }

    public static void getVideoInfo(final Track track, long j, boolean z, int i, final com.ximalaya.ting.android.opensdk.b.c<String[]> cVar) {
        HashMap map = new HashMap();
        map.put("device", "android");
        if (z) {
            map.put("isDownload", z + "");
            map.put("videoQualityLevel", i + "");
        }
        baseGetRequest(e.aad().aU(j), map, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.49
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(String str) {
                if (str == null) {
                    onError(603, "updateAnswerTrackForPlay return result be null");
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    int iOptInt = jSONObject.optInt("ret");
                    if (iOptInt == 0) {
                        String chargeJsonAndGetUrl = CommonRequestM.parseChargeJsonAndGetUrl(track, jSONObject, true);
                        if (TextUtils.isEmpty(chargeJsonAndGetUrl)) {
                            throw new RuntimeException("realUrl zan error");
                        }
                        cVar.onSuccess(new String[]{chargeJsonAndGetUrl, str});
                        return;
                    }
                    if (iOptInt == 726) {
                        cVar.onError(iOptInt, "请购买该声音");
                    } else {
                        cVar.onError(iOptInt, "服务端异常");
                    }
                } catch (Exception e) {
                    cVar.onError(603, "call updateTrackForPlay func error or zan json error e:" + e.toString());
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i2, String str) {
                cVar.onError(i2, str);
            }
        }, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.50
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    protected static String parseChargeJsonAndGetUrl(Track track, JSONObject jSONObject, boolean z) throws Exception {
        String strOptString = jSONObject.optString("fileId");
        String strOptString2 = jSONObject.optString("ep");
        jSONObject.optString("seed");
        jSONObject.optString("buykey");
        String strOptString3 = jSONObject.optString("duration");
        String strOptString4 = jSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.VERSION);
        String strOptString5 = jSONObject.optString("totalLength");
        if (jSONObject.has(com.ximalaya.ting.android.host.xdcs.a.b.IS_AUTHORIZED) && track != null) {
            track.setAuthorized(jSONObject.optBoolean(com.ximalaya.ting.android.host.xdcs.a.b.IS_AUTHORIZED));
        }
        if (jSONObject.has("sampleDuration") && track != null) {
            track.setSampleDuration(jSONObject.optInt("sampleDuration", 0));
        } else if (jSONObject.has("sample_duration") && track != null) {
            track.setSampleDuration(jSONObject.optInt("sample_duration", 0));
        }
        HashMap map = new HashMap();
        map.put("file_id", strOptString);
        map.put("ep", strOptString2);
        map.put("duration", strOptString3);
        map.put("api_version", strOptString4);
        map.put("domain", jSONObject.optString("domain"));
        String antiLeechUrl = getAntiLeechUrl(map);
        StringBuilder sb = new StringBuilder(antiLeechUrl);
        if (!TextUtils.isEmpty(antiLeechUrl) && !TextUtils.isEmpty(strOptString5) && antiLeechUrl.contains("preview")) {
            sb.append("&totalLength=");
            sb.append(strOptString5);
        }
        sb.append("&");
        sb.append("is_charge");
        sb.append("=true");
        String string = sb.toString();
        if (track != null) {
            if (z) {
                track.setVideoDownloadUrl(string);
            } else {
                track.setPlayUrl64M4a(string);
                track.setPlayUrl24M4a(string);
            }
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String parseWeikeChargeJsonAndGetUrl(Track track, JSONObject jSONObject) throws Exception {
        String strOptString = jSONObject.optString("fileId");
        String strOptString2 = jSONObject.optString("ep");
        jSONObject.optString("seed");
        jSONObject.optString("buykey");
        String strOptString3 = jSONObject.optString("duration");
        String strOptString4 = jSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.VERSION);
        String strOptString5 = jSONObject.optString("totalLength");
        if (jSONObject.has(com.ximalaya.ting.android.host.xdcs.a.b.IS_AUTHORIZED) && track != null) {
            track.setAuthorized(jSONObject.optBoolean(com.ximalaya.ting.android.host.xdcs.a.b.IS_AUTHORIZED));
        }
        if (jSONObject.has("sampleDuration") && track != null) {
            track.setSampleDuration(jSONObject.optInt("sampleDuration", 0));
        } else if (jSONObject.has("sample_duration") && track != null) {
            track.setSampleDuration(jSONObject.optInt("sample_duration", 0));
        }
        HashMap map = new HashMap();
        map.put("file_id", strOptString);
        map.put("ep", strOptString2);
        map.put("duration", strOptString3);
        map.put("api_version", strOptString4);
        map.put("domain", jSONObject.optString("domain"));
        String weikeAntiLeechUrl = getWeikeAntiLeechUrl(map);
        StringBuilder sb = new StringBuilder(weikeAntiLeechUrl);
        if (!TextUtils.isEmpty(weikeAntiLeechUrl) && !TextUtils.isEmpty(strOptString5) && weikeAntiLeechUrl.contains("preview")) {
            sb.append("&totalLength=");
            sb.append(strOptString5);
        }
        sb.append("&");
        sb.append("is_charge");
        sb.append("=true");
        return weikeAntiLeechUrl;
    }

    public static String getWeikeAntiLeechUrl(Map<String, String> map) {
        String strAah;
        if (map == null) {
            if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                throw new RuntimeException("getAntiLeechUrl specificParams == null(getAntiLeechUrl func)");
            }
            com.ximalaya.ting.android.xmutil.d.log("getAntiLeechUrl specificParams == null(getAntiLeechUrl func)");
            return null;
        }
        String strRemove = map.remove("file_id");
        String strRemove2 = map.remove("ep");
        map.remove("sample_length");
        String strRemove3 = map.remove("duration");
        String strRemove4 = map.remove("api_version");
        String strRemove5 = map.remove("domain");
        if (TextUtils.isEmpty(strRemove5)) {
            strAah = e.aah();
        } else {
            strAah = strRemove5 + "/download/";
        }
        if (TextUtils.isEmpty(strRemove)) {
            com.ximalaya.ting.android.xmutil.d.log("getAntiLeechUrl specificParams fileId is null");
            return null;
        }
        String strTrim = "";
        try {
            strTrim = new String(EncryptUtil.bH(getContext()).c(mContext, Base64.decode(strRemove, 0)), "UTF-8").trim();
        } catch (UnsupportedEncodingException unused) {
            if (TextUtils.isEmpty(strRemove)) {
                com.ximalaya.ting.android.xmutil.d.log("getAntiLeechUrl specificParams fileId decode fail");
                return null;
            }
        }
        com.ximalaya.ting.android.xmutil.d.log("encryptStr xxx result:" + strTrim);
        if (TextUtils.isEmpty(strRemove2)) {
            com.ximalaya.ting.android.xmutil.d.log("getAntiLeechUrl specificParams no ep");
            return null;
        }
        String strTrim2 = EncryptUtil.bH(getContext()).ae(mContext, strRemove2).trim();
        if (TextUtils.isEmpty(strTrim2)) {
            com.ximalaya.ting.android.xmutil.d.log("getAntiLeechUrl specificParams ep decode fail");
            return null;
        }
        String[] strArrSplit = strTrim2.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        if (strArrSplit.length != 4) {
            com.ximalaya.ting.android.xmutil.d.log("getAntiLeechUrl specificParams ep decode fail length error deEp:" + strTrim2);
            return null;
        }
        map.clear();
        map.put("sign", strArrSplit[1]);
        map.put("buy_key", strArrSplit[0]);
        map.put("token", strArrSplit[2]);
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIf, strArrSplit[3]);
        map.put("duration", strRemove3);
        map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
        StringBuilder sb = new StringBuilder();
        sb.append(strAah);
        sb.append(strRemove4);
        sb.append("/");
        sb.append(strTrim);
        sb.append("?");
        sb.append(com.ximalaya.ting.android.opensdk.httputil.util.c.L(com.ximalaya.ting.android.opensdk.httputil.util.c.o(map)));
        com.ximalaya.ting.android.xmutil.d.log("encryptStr url:" + ((Object) sb));
        return sb.toString();
    }

    public static String getChargeDownloadUrl(Map<String, String> map, Track track) throws Exception {
        return getChargeDownloadUrl(map, track, false);
    }

    public static String getChargeDownloadUrl(Map<String, String> map, Track track, boolean z) throws Exception {
        if (map == null) {
            return "";
        }
        String str = e.aaf() + track.getDataId() + "/ts-" + System.currentTimeMillis();
        int i = 0;
        try {
            map.put("device", "android");
            if (!z) {
                map.put("trackQualityLevel", String.valueOf(getRealTrackQuality(track.getTrackQualityLevel())));
            }
            ac acVarD = com.ximalaya.ting.android.opensdk.httputil.b.akQ().d(getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.d(str, map), map).aDB());
            if (acVarD == null || !acVarD.isSuccessful() || acVarD.aDE() == null) {
                return "";
            }
            String strString = acVarD.aDE().string();
            if (TextUtils.isEmpty(strString)) {
                return "";
            }
            JSONObject jSONObject = new JSONObject(strString);
            if (track.getAlbum() != null) {
                map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, track.getAlbum().getAlbumId() + "");
            }
            int iOptInt = jSONObject.optInt("ret");
            try {
                if (requestErrorDoSomething(jSONObject, str, map, null, null, true, null) || iOptInt != 0) {
                    return "";
                }
                String chargeJsonAndGetUrl = parseChargeJsonAndGetUrl(track, jSONObject, false);
                map.put("totalLength", jSONObject.optString("totalLength"));
                String strOptString = jSONObject.optString("highestQualityLevel");
                String strOptString2 = jSONObject.optString("downloadQualityLevel");
                map.put("highestQualityLevel", strOptString);
                map.put("downloadQualityLevel", strOptString2);
                map.put("authorizedType", jSONObject.optString("authorizedType"));
                return chargeJsonAndGetUrl;
            } catch (Exception e) {
                e = e;
                i = iOptInt;
            }
        } catch (Exception e2) {
            e = e2;
        }
        if (i == -1) {
            throw new m(i, "其他服务端异常，如nginx json参数解析错误");
        }
        if (i == 726) {
            throw new m(i, "未购买无法播放，客户端弹出购买页");
        }
        throw e;
    }

    public static void updateTrackForPlay(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar, Track track) {
        if (map == null) {
            if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                throw new RuntimeException("updateTrackForPlay specificParams == null(trackid can not be null)");
            }
            cVar.onError(603, "updateTrackForPlay specificParams == null(trackid can not be null)");
            return;
        }
        com.ximalaya.ting.android.host.c.e.log("极速版==updateTrackForPlay==");
        map.put("device", "android");
        if (!track.isWeikeTrack) {
            String str = e.aae() + track.getDataId() + "/ts-" + System.currentTimeMillis();
            com.ximalaya.ting.android.host.c.e.log("极速版==updateTrackForPlay==1=" + str);
            getTrackForPlayBase(str, map, cVar, track);
            return;
        }
        map.put("roomId", track.weikeRoomId + "");
        map.put("trackIds", track.weikeTrackId);
        String strAeI = e.aad().aeI();
        com.ximalaya.ting.android.host.c.e.log("极速版==updateTrackForPlay==2=" + strAeI);
        getWeikeTrackForPlayBase(strAeI, map, cVar, track);
    }

    public static void updateAnswerTrackForPlay(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
        map.put("token", com.ximalaya.ting.android.host.manager.a.c.getToken());
        map.put("device", "android");
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIf, System.currentTimeMillis() + "");
        getTrackForPlayBase(str, map, cVar, null);
    }

    private static void getTrackForPlayBase(String str, Map<String, String> map, final com.ximalaya.ting.android.opensdk.b.c<String> cVar, final Track track) {
        baseGetRequest(str, map, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.51
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(String str2) {
                com.ximalaya.ting.android.xmutil.d.log("encryptStr 4:" + str2);
                com.ximalaya.ting.android.xmutil.d.log("encryptStr 000 onSuccess object:" + str2);
                if (str2 == null) {
                    onError(603, "updateAnswerTrackForPlay return result be null");
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    int iOptInt = jSONObject.optInt("ret");
                    if (iOptInt == 0) {
                        String chargeJsonAndGetUrl = CommonRequestM.parseChargeJsonAndGetUrl(track, jSONObject, false);
                        if (TextUtils.isEmpty(chargeJsonAndGetUrl)) {
                            throw new RuntimeException("realUrl parse error");
                        }
                        cVar.onSuccess(chargeJsonAndGetUrl);
                        return;
                    }
                    if (iOptInt == 726) {
                        cVar.onError(iOptInt, "请购买该声音 encryptStrJson:" + str2);
                        return;
                    }
                    cVar.onError(iOptInt, "服务端异常 encryptStrJson:" + str2);
                } catch (Exception e) {
                    cVar.onError(603, "call updateTrackForPlay func error or parse json error e:" + e.toString() + " encryptStrJson:" + str2);
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str2) {
                com.ximalaya.ting.android.xmutil.d.log("encryptStr onError 000 msg:" + str2);
                cVar.onError(i, str2);
            }
        }, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.52
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str2) throws Exception {
                return str2;
            }
        });
    }

    public static void getWeikeTrackForPlayBase(String str, Map<String, String> map, final com.ximalaya.ting.android.opensdk.b.c<String> cVar, final Track track) {
        baseGetRequest(str, map, new com.ximalaya.ting.android.opensdk.b.c<JSONObject>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.53
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public void onSuccess(JSONObject jSONObject) {
                com.ximalaya.ting.android.xmutil.d.log("encryptStr 4:" + jSONObject);
                com.ximalaya.ting.android.xmutil.d.log("encryptStr 000 onSuccess object:" + jSONObject);
                if (jSONObject != null) {
                    try {
                        String weikeChargeJsonAndGetUrl = CommonRequestM.parseWeikeChargeJsonAndGetUrl(track, jSONObject);
                        if (TextUtils.isEmpty(weikeChargeJsonAndGetUrl)) {
                            throw new RuntimeException("realUrl parse error");
                        }
                        com.ximalaya.ting.android.xmutil.d.d("GetWeikeReadDownloadUrl", "weike_url:" + weikeChargeJsonAndGetUrl);
                        cVar.onSuccess(weikeChargeJsonAndGetUrl);
                        return;
                    } catch (Exception e) {
                        cVar.onError(603, "call updateTrackForPlay func error or parse json error e:" + e.toString());
                        return;
                    }
                }
                onError(603, "getWeikeTrackForPlayBase return result be null");
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str2) {
                com.ximalaya.ting.android.xmutil.d.log("encryptStr onError 000 msg:" + str2);
                cVar.onError(i, str2);
            }
        }, new b<JSONObject>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.54
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ih, reason: merged with bridge method [inline-methods] */
            public JSONObject success(String str2) throws Exception {
                try {
                    return new JSONArray(str2).getJSONObject(0);
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }
        });
    }

    public static String getAntiLeechUrl(Map<String, String> map) {
        String strAah;
        if (map == null) {
            if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                throw new RuntimeException("getAntiLeechUrl specificParams == null(getAntiLeechUrl func)");
            }
            com.ximalaya.ting.android.xmutil.d.log("getAntiLeechUrl specificParams == null(getAntiLeechUrl func)");
            return null;
        }
        String strRemove = map.remove("file_id");
        String strRemove2 = map.remove("ep");
        map.remove("sample_length");
        String strRemove3 = map.remove("duration");
        String strRemove4 = map.remove("api_version");
        String strRemove5 = map.remove("domain");
        if (TextUtils.isEmpty(strRemove5)) {
            strAah = e.aah();
        } else {
            strAah = strRemove5 + "/download/";
        }
        if (TextUtils.isEmpty(strRemove)) {
            com.ximalaya.ting.android.xmutil.d.log("getAntiLeechUrl specificParams fileId is null");
            return null;
        }
        String strTrim = "";
        try {
            strTrim = new String(EncryptUtil.bH(getContext()).b(mContext, Base64.decode(strRemove, 0)), "UTF-8").trim();
        } catch (UnsupportedEncodingException unused) {
            if (TextUtils.isEmpty(strRemove)) {
                com.ximalaya.ting.android.xmutil.d.log("getAntiLeechUrl specificParams fileId decode fail");
                return null;
            }
        }
        com.ximalaya.ting.android.xmutil.d.log("encryptStr xxx result:" + strTrim);
        if (TextUtils.isEmpty(strRemove2)) {
            com.ximalaya.ting.android.xmutil.d.log("getAntiLeechUrl specificParams no ep");
            return null;
        }
        String strTrim2 = EncryptUtil.bH(getContext()).ad(mContext, strRemove2).trim();
        if (TextUtils.isEmpty(strTrim2)) {
            com.ximalaya.ting.android.xmutil.d.log("getAntiLeechUrl specificParams ep decode fail");
            return null;
        }
        String[] strArrSplit = strTrim2.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        if (strArrSplit.length != 4) {
            com.ximalaya.ting.android.xmutil.d.log("getAntiLeechUrl specificParams ep decode fail length error deEp:" + strTrim2);
            return null;
        }
        map.clear();
        map.put("sign", strArrSplit[1]);
        map.put("buy_key", strArrSplit[0]);
        map.put("token", strArrSplit[2]);
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIf, strArrSplit[3]);
        map.put("duration", strRemove3);
        map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
        StringBuilder sb = new StringBuilder();
        sb.append(strAah);
        sb.append(strRemove4);
        sb.append("/");
        sb.append(strTrim);
        sb.append("?");
        sb.append(com.ximalaya.ting.android.opensdk.httputil.util.c.L(com.ximalaya.ting.android.opensdk.httputil.util.c.o(map)));
        com.ximalaya.ting.android.xmutil.d.log("encryptStr url:" + ((Object) sb));
        return sb.toString();
    }

    public static void EditMyAlbum(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        basePostRequest(e.aad().adn(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.55
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void xiPay(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<JSONObject> cVar) {
        basePostRequest(e.aad().adu(), map, cVar, new b<JSONObject>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.56
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ih, reason: merged with bridge method [inline-methods] */
            public JSONObject success(String str) throws Exception {
                return new JSONObject(str);
            }
        });
    }

    public static void getRecommendFlowListByFeed(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().adx(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.58
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void getRecommendFlowListByMore(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().adw(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.59
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void getRecommendFlowListByLoad(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().adv(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.60
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void shareCoupon(Map<String, String> map, String str, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.share.b> cVar) {
        baseGetRequest(TextUtils.equals("album", str) ? e.aad().adF() : e.aad().adG(), map, cVar, new b<com.ximalaya.ting.android.host.model.share.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.61
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ii, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.share.b success(String str2) throws Exception {
                return (com.ximalaya.ting.android.host.model.share.b) new Gson().fromJson(str2, com.ximalaya.ting.android.host.model.share.b.class);
            }
        });
    }

    public static void shareRedEnvelop(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.share.b> cVar) {
        baseGetRequest(e.aad().adH(), map, cVar, new b<com.ximalaya.ting.android.host.model.share.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.62
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ii, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.share.b success(String str) throws Exception {
                return (com.ximalaya.ting.android.host.model.share.b) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.share.b.class);
            }
        });
    }

    public static void shareFreeListenSuccess(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<JSONObject> cVar) {
        basePostRequest(e.aad().aen(), map, cVar, new b<JSONObject>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.63
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ih, reason: merged with bridge method [inline-methods] */
            public JSONObject success(String str) throws Exception {
                return new JSONObject(str);
            }
        });
    }

    public static void shareContentFreeListen(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.share.b> cVar) {
        baseGetRequest(e.aad().aeo(), map, cVar, new b<com.ximalaya.ting.android.host.model.share.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.64
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ii, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.share.b success(String str) throws Exception {
                return (com.ximalaya.ting.android.host.model.share.b) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.share.b.class);
            }
        });
    }

    public static void getTalkSettingInfo(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.data.model.e.a> cVar) {
        baseGetRequest(e.aad().ael(), map, cVar, new b<com.ximalaya.ting.android.host.data.model.e.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.65
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ij, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.data.model.e.a success(String str) throws Exception {
                return (com.ximalaya.ting.android.host.data.model.e.a) new Gson().fromJson(str, new com.google.gson.c.a<com.ximalaya.ting.android.host.data.model.e.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.65.1
                }.getType());
            }
        });
    }

    public static void postCancelRefundRequestByRefundId(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Integer> cVar) {
        basePostRequest(e.aad().aeq().replaceAll("\\{.*?\\}", str), map, cVar, new b<Integer>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.66
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ik, reason: merged with bridge method [inline-methods] */
            public Integer success(String str2) throws Exception {
                try {
                    return Integer.valueOf(new JSONObject(str2).optInt("refundStatusId"));
                } catch (Exception e) {
                    e.printStackTrace();
                    return 0;
                }
            }
        });
    }

    public static void postRefundRequestByPayOrderNo(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Long> cVar) {
        basePostRequest(e.aad().aep().replaceAll("\\{.*?\\}", str), map, cVar, new b<Long>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.67
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: il, reason: merged with bridge method [inline-methods] */
            public Long success(String str2) throws Exception {
                long jOptLong;
                try {
                    jOptLong = new JSONObject(str2).optLong("refundId");
                } catch (JSONException e) {
                    e.printStackTrace();
                    jOptLong = 0;
                }
                return Long.valueOf(jOptLong);
            }
        });
    }

    public static void getAllTalkSettingInfo(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.data.model.e.a> cVar) {
        baseGetRequest(e.aad().aem(), map, cVar, new b<com.ximalaya.ting.android.host.data.model.e.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.69
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ij, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.data.model.e.a success(String str) throws Exception {
                return (com.ximalaya.ting.android.host.data.model.e.a) new Gson().fromJson(str, new com.google.gson.c.a<com.ximalaya.ting.android.host.data.model.e.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.69.1
                }.getType());
            }
        });
    }

    public static void getInternationalCode(com.ximalaya.ting.android.opensdk.b.c<Integer> cVar) {
        baseGetRequest(e.aad().aer(), null, cVar, new b<Integer>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.70
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ik, reason: merged with bridge method [inline-methods] */
            public Integer success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return -1;
                }
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optJSONObject("data") != null) {
                    return Integer.valueOf(jSONObject.optJSONObject("data").optInt("callNum"));
                }
                return -1;
            }
        });
    }

    private Context getApplication() throws m {
        if (mContext == null) {
            mContext = MainApplication.getMyApplicationContext();
            if (mContext == null) {
                throw new m(600, "you must call #XiMaLaYa.init");
            }
        }
        return mContext.getApplicationContext();
    }

    public String getPackageName() throws m {
        if (TextUtils.isEmpty(this.mPackageName)) {
            this.mPackageName = getApplication().getPackageName();
        }
        if (TextUtils.isEmpty(this.mPackageName)) {
            throw new m(600, "getPackageNameError");
        }
        return this.mPackageName;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public String getVersionName() throws m {
        String[] strArrSplit;
        if (TextUtils.isEmpty(this.mVersionName)) {
            try {
                this.mVersionName = getApplication().getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
                if (!TextUtils.isEmpty(this.mVersionName) && (strArrSplit = this.mVersionName.split("\\.")) != null && strArrSplit.length > 3) {
                    StringBuilder sb = null;
                    for (int i = 0; i < 3; i++) {
                        if (sb == null) {
                            sb = new StringBuilder();
                            sb.append(strArrSplit[i]);
                        } else {
                            sb.append(".");
                            sb.append(strArrSplit[i]);
                        }
                    }
                    if (sb != null) {
                        this.mVersionName = sb.toString();
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                throw new m(600, "getVersionNameError");
            }
        }
        if (TextUtils.isEmpty(this.mVersionName)) {
            throw new m(600, "getVersionNameError");
        }
        return this.mVersionName;
    }

    public String getUmengChannel() throws m {
        if (TextUtils.isEmpty(this.mUmengChannel)) {
            this.mUmengChannel = com.ximalaya.ting.android.host.util.a.c.getChannelInApk(mContext);
        }
        if (TextUtils.isEmpty(this.mUmengChannel)) {
            this.mUmengChannel = "defualt";
        }
        return this.mUmengChannel;
    }

    @Deprecated
    public String getLocalMacAddress() throws m {
        if (TextUtils.isEmpty(this.mMac)) {
            this.mMac = ((WifiManager) getApplication().getApplicationContext().getSystemService("wifi")).getConnectionInfo().getMacAddress();
        }
        if (TextUtils.isEmpty(this.mMac)) {
            throw new m(600, "get mac address error");
        }
        return this.mMac;
    }

    public static String getAndroidId(Context context) {
        if (context == null) {
            return null;
        }
        if (!TextUtils.isEmpty(mAndroidId)) {
            return mAndroidId;
        }
        try {
            new com.ximalaya.ting.android.opensdk.httputil.util.a();
            mAndroidId = com.ximalaya.ting.android.opensdk.httputil.util.a.o(com.ximalaya.ting.android.host.util.a.j.jJ(Settings.Secure.getString(context.getContentResolver(), "android_id")));
            return mAndroidId;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getMobileOperatorName() throws Exception {
        if (TextUtils.isEmpty(this.mMobileOperatorName)) {
            try {
                String simOperator = ((TelephonyManager) getApplication().getSystemService("phone")).getSimOperator();
                if ("46001".equals(simOperator)) {
                    this.mMobileOperatorName = URLEncoder.encode("中国联通", "utf-8");
                } else if ("46002".equals(simOperator)) {
                    this.mMobileOperatorName = URLEncoder.encode("中国移动", "utf-8");
                } else if ("46003".equals(simOperator)) {
                    this.mMobileOperatorName = URLEncoder.encode("中国电信", "utf-8");
                } else {
                    this.mMobileOperatorName = URLEncoder.encode("未知", "utf-8");
                }
            } catch (Exception unused) {
                this.mMobileOperatorName = URLEncoder.encode("未知", "utf-8");
            }
        }
        return this.mMobileOperatorName;
    }

    public static void getFavoriteAndPurchasedCount(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.v.c> cVar) {
        baseGetRequest(e.aad().aes() + "/" + System.currentTimeMillis(), map, cVar, new b<com.ximalaya.ting.android.host.model.v.c>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.71
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: im, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.v.c success(String str) throws Exception {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("data");
                com.ximalaya.ting.android.host.model.v.c cVar2 = new com.ximalaya.ting.android.host.model.v.c();
                cVar2.purchasedCount = jSONObjectOptJSONObject.optInt("purchasedCount");
                return cVar2;
            }
        });
    }

    public static void getSearchAbTest(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().aet(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.72
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void getSearchHotWordAbTest(com.ximalaya.ting.android.opensdk.b.c<h> cVar) {
        baseGetRequest(e.aad().aeu(), null, cVar, new b<h>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.73
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: in, reason: merged with bridge method [inline-methods] */
            public h success(String str) throws Exception {
                return (h) new Gson().fromJson(str, h.class);
            }
        });
    }

    public String getUserAgent() throws m {
        if (TextUtils.isEmpty(this.mUserAgent)) {
            StringBuilder sb = new StringBuilder();
            sb.append("ting_");
            sb.append(getVersionName());
            sb.append("(");
            try {
                sb.append(URLEncoder.encode(Build.MODEL, "utf-8"));
            } catch (UnsupportedEncodingException unused) {
            }
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append("Android" + Build.VERSION.SDK_INT);
            sb.append(")");
            this.mUserAgent = sb.toString();
        }
        return this.mUserAgent;
    }

    public String getCookieForH5(Uri uri) throws m {
        return getCommonCookie(6, uri);
    }

    public String getNetWorkType() {
        if (TextUtils.isEmpty(this.mNetWorkType)) {
            this.mNetWorkType = com.ximalaya.ting.android.xmutil.f.fM(mContext).getName();
        }
        return this.mNetWorkType;
    }

    public void setHttpConfig(Config config) {
        com.ximalaya.ting.android.opensdk.httputil.b.akQ().setHttpConfig(config);
        Context context = mContext;
        if (context != null) {
            String strFj = com.ximalaya.ting.android.opensdk.util.c.fj(context);
            if (TextUtils.isEmpty(strFj) || !strFj.equals("com.ximalaya.ting.lite")) {
                return;
            }
            com.ximalaya.ting.android.opensdk.player.a.eS(mContext).setHttpConfig(config);
        }
    }

    public com.ximalaya.ting.android.player.a.b getCommonCookieForPlay() throws m {
        com.ximalaya.ting.android.player.a.b bVar = new com.ximalaya.ting.android.player.a.b();
        HashMap<String, String> map = new HashMap<>();
        bVar.setDoMain(".ximalaya.com");
        bVar.setPath("/");
        StringBuilder sb = new StringBuilder();
        sb.append(com.ximalaya.ting.android.host.util.b.c.bzr ? "androidpad" : "android");
        sb.append("&");
        sb.append(com.ximalaya.ting.android.host.util.a.c.getDeviceToken(getApplication()));
        sb.append("&");
        sb.append(getVersionName());
        sb.append(";");
        map.put(com.ximalaya.ting.android.host.util.b.c.environmentId + "&_device", sb.toString());
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            LoginInfoModelNew loginInfoModelNewSL = com.ximalaya.ting.android.host.manager.a.c.SH().SL();
            StringBuilder sb2 = new StringBuilder();
            if (loginInfoModelNewSL != null) {
                sb2.append(loginInfoModelNewSL.getUid() + "&");
                sb2.append(loginInfoModelNewSL.getToken());
            }
            map.put(com.ximalaya.ting.android.host.util.b.c.environmentId + "&_token", sb2.toString());
        }
        map.put("channel", getUmengChannel() + "");
        map.put("impl", getPackageName() + "");
        map.put("osversion", Build.VERSION.SDK_INT + "");
        try {
            map.put("XUM", URLEncoder.encode(com.ximalaya.ting.android.host.util.a.c.ef(getApplication()), "utf-8"));
            try {
                map.put("c-oper", getMobileOperatorName());
                map.put("net-mode", URLEncoder.encode(getNetWorkType(), "utf-8"));
                map.put("res", URLEncoder.encode(com.ximalaya.ting.android.framework.g.b.cm(mContext) + Constants.ACCEPT_TIME_SEPARATOR_SP + com.ximalaya.ting.android.framework.g.b.cn(mContext), "utf-8"));
                map.put("manufacturer", URLEncoder.encode(Build.MANUFACTURER, "utf-8"));
            } catch (Exception unused) {
            }
            bVar.setMap(map);
            return bVar;
        } catch (Exception unused2) {
            throw new m(600, "UnsupportedEncodingException");
        }
    }

    public void getDownloadTrackInfo(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Track> cVar) {
        baseGetRequest(e.aad().ay(map.get(Oauth2AccessToken.KEY_UID), map.get(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID)), map, cVar, new b<Track>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.74
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: io, reason: merged with bridge method [inline-methods] */
            public Track success(String str) throws Exception {
                return TrackM.parseTrackByGetDownloadInfo(null, str);
            }
        });
    }

    public void getScore(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Integer> cVar) {
        baseGetRequest(e.aad().aai() + "mobile/api1/point/query", map, cVar, new b<Integer>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.75
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ik, reason: merged with bridge method [inline-methods] */
            public Integer success(String str) throws Exception {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("ret") == 0) {
                    return Integer.valueOf(jSONObject.optInt("point"));
                }
                return -1;
            }
        });
    }

    public void updataHead(final Map<String, File> map, final Map<String, String> map2, final com.ximalaya.ting.android.opensdk.b.c<String> cVar, boolean z) {
        final String strAce;
        if (z) {
            strAce = e.aad().acd();
        } else {
            strAce = e.aad().ace();
        }
        com.ximalaya.ting.android.opensdk.util.j.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.76
            @Override // java.lang.Runnable
            public void run() {
                CommonRequestM.delivery.a(new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.76.1
                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onSuccess(String str) {
                        if (cVar != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(str);
                                int iOptInt = jSONObject.optInt("ret", -1);
                                if (jSONObject.has("ret") && iOptInt != 0) {
                                    cVar.onError(iOptInt, jSONObject.optString("msg", LoginRequest.NET_ERR_CONTENT));
                                } else {
                                    cVar.onSuccess(str);
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                                cVar.onError(com.ximalaya.ting.android.opensdk.httputil.b.ERROR_CODE_DEFALUT, "数据异常");
                            }
                        }
                    }

                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onError(int i, String str) {
                        if (cVar != null) {
                            cVar.onError(i, str);
                        }
                    }
                }, CommonRequestM.uploadPic(strAce, map, map2, null), (s) null);
            }
        });
    }

    public boolean isWifi(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) MainApplication.getMyApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.getType() == 1;
    }

    public void statCollectKdCDN(com.ximalaya.ting.android.host.xdcs.e eVar) {
        if (eVar == null) {
            return;
        }
        com.ximalaya.ting.android.host.xdcs.h hVar = new com.ximalaya.ting.android.host.xdcs.h();
        hVar.setType("BLOCK");
        hVar.setTraceId(v.getTraceId());
        hVar.setSpanId(v.getSpanId());
        hVar.setProps(eVar);
        ArrayList arrayList = new ArrayList();
        arrayList.add(hVar);
        com.ximalaya.ting.android.host.xdcs.k kVar = new com.ximalaya.ting.android.host.xdcs.k();
        kVar.events = arrayList;
        kVar.setSendTime("" + System.currentTimeMillis());
        String json = new Gson().toJson(kVar);
        if (TextUtils.isEmpty(json)) {
            return;
        }
        postCDNOrOnlineAdOrError(1, json);
    }

    public void uploadContacts(final JSONArray jSONArray, final com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        getNonceNew(new HashMap(), new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.77
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(String str) {
                if (str != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.optInt("ret") == 0) {
                            String strOptString = jSONObject.optString("data");
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(com.ximalaya.ting.android.hybridview.e.a.a.cIg, strOptString);
                            jSONObject2.put("contacts", jSONArray);
                            CommonRequestM.basePostRequest(e.aad().acf() + "/" + System.currentTimeMillis(), new HashMap(), cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.77.1
                                @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
                                public String success(String str2) throws Exception {
                                    return str2;
                                }
                            }, jSONObject2.toString());
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

    public void getRewardStatus(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().acn(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.78
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public void getUnReadMsg(com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.v.e> cVar) {
        HashMap map = new HashMap();
        map.put("device", "android");
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(mContext));
        long uid = com.ximalaya.ting.android.host.manager.a.c.getUid();
        if (uid > 0) {
            map.put(Oauth2AccessToken.KEY_UID, String.valueOf(uid));
        }
        long j = com.ximalaya.ting.android.opensdk.util.m.fr(mContext).getLong("square_tab_last_read_time");
        if (j == -1) {
            j = 0;
        }
        map.put("squareTabLastReadMillisecond", String.valueOf(j));
        map.put("code", com.ximalaya.ting.android.opensdk.util.m.fr(mContext).getString("City_Code"));
        baseGetRequest(e.aad().adr() + "/ts-" + System.currentTimeMillis(), map, cVar, new b<com.ximalaya.ting.android.host.model.v.e>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.80
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ip, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.v.e success(String str) throws Exception {
                return (com.ximalaya.ting.android.host.model.v.e) new Gson().fromJson(str, new com.google.gson.c.a<com.ximalaya.ting.android.host.model.v.e>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.80.1
                }.getType());
            }
        });
    }

    public void getTrackFromOnline(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(com.ximalaya.ting.android.host.model.c.a.ONLINE_ALARM, map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.81
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public void getTracksFromOnline(int i, String str, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        StringBuilder sb;
        String str2;
        if (str.contains("?")) {
            sb = new StringBuilder();
            sb.append(str);
            str2 = "&page=";
        } else {
            sb = new StringBuilder();
            sb.append(str);
            str2 = "?page=";
        }
        sb.append(str2);
        sb.append(i);
        baseGetRequest(sb.toString(), new HashMap(), cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.82
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str3) throws Exception {
                return str3;
            }
        });
    }

    public void earnPoints(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().aai() + "mobile/api1/point/query/multi/earn/rest", map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.83
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public void getPointsToken(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().aai() + "mobile/api1/point/earn", map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.84
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public void postPointsToken(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        basePostRequest(e.aad().aai() + "mobile/api1/point/earn", map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.85
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public void getStringRequest(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(str, map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.86
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str2) throws Exception {
                return str2;
            }
        });
    }

    public JSONObject pushReceive(Map<String, String> map) throws JSONException, m, IOException {
        try {
            return new JSONObject(new com.ximalaya.ting.android.opensdk.httputil.c(com.ximalaya.ting.android.opensdk.httputil.b.akQ().d(getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.d(e.aad().act(), map), map).aDB())).akU());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public JSONObject pushClick(Map<String, String> map) throws JSONException, m, IOException {
        try {
            return new JSONObject(new com.ximalaya.ting.android.opensdk.httputil.c(com.ximalaya.ting.android.opensdk.httputil.b.akQ().d(getInstanse().addHeader(com.ximalaya.ting.android.opensdk.httputil.a.d(e.aad().acu(), map), map).aDB())).akU());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void getRankTrackListFromCarlife(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>> cVar) {
        final Map<String, String> mapMainAppToOpenSDKParams = mainAppToOpenSDKParams(map, e.aad().aaZ());
        baseGetRequest(e.aad().aaZ(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.87
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<TrackM> success(String str) throws Exception {
                com.ximalaya.ting.android.host.model.e.b<TrackM> bVar = new com.ximalaya.ting.android.host.model.e.b<>(str, TrackM.class, "list");
                mapMainAppToOpenSDKParams.put("total_page", String.valueOf(bVar.getMaxPageId()));
                bVar.setParams(mapMainAppToOpenSDKParams);
                return bVar;
            }
        });
    }

    public void getAlbumDataFromCarlife(String str, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(str, null, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.88
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str2) throws Exception {
                return str2;
            }
        });
    }

    public void postRecordDataRequest(Map<String, String> map, String str, boolean z) {
        if (map != null) {
            map.put("device", "android");
        }
        if (z) {
            com.ximalaya.ting.android.host.util.g.G(map);
        }
        basePostRequest(str, map, null, null);
    }

    public void postStatisticsRequest(Map<String, String> map, String str, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        if (map == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.ximalaya.ting.android.host.util.g.G(map);
        basePostRequest(str, map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.89
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str2) throws Exception {
                return null;
            }
        });
    }

    public void postRequest(Map<String, String> map, String str) {
        basePostRequest(str, map, null, null);
    }

    public void getRequest(Map<String, String> map, String str) {
        baseGetRequest(str, map, null, null);
    }

    public void deleteMyTrack(HashMap<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().acC(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.91
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public void hateRecommendFlow(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().ady(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.92
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public Map<String, String> getCommonCookieMap(Map<String, String> map) {
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() == 0 ? "" : String.valueOf(com.ximalaya.ting.android.host.manager.a.c.getUid()));
            map.put("token", com.ximalaya.ting.android.host.manager.a.c.SH().SL().getToken());
        }
        map.put("device", "android");
        map.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(mContext));
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(mContext));
        try {
            map.put("channel", getUmengChannel());
        } catch (m e) {
            e.printStackTrace();
        }
        try {
            map.put("impl", getPackageName());
        } catch (m e2) {
            e2.printStackTrace();
        }
        return map;
    }

    public void getCloudHistory(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.h.a> cVar) {
        map.put("pageId", "1");
        map.put("pageSize", "100");
        map.put("timeStamp", String.valueOf(System.currentTimeMillis()));
        map.put(Oauth2AccessToken.KEY_UID, String.valueOf(com.ximalaya.ting.android.host.manager.a.c.getUid()));
        baseGetRequest(e.aad().adI(), map, cVar, new b<com.ximalaya.ting.android.host.model.h.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.93
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iq, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.h.a success(String str) throws Exception {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return null;
                    }
                    String strOptString = new JSONObject(str).optString("data");
                    if (TextUtils.isEmpty(strOptString)) {
                        return null;
                    }
                    return (com.ximalaya.ting.android.host.model.h.a) new Gson().fromJson(strOptString, com.ximalaya.ting.android.host.model.h.a.class);
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }
        });
    }

    public void mergeCloudHistory(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Long> cVar) {
        com.ximalaya.ting.android.host.util.g.G(map);
        basePostRequest(e.aad().adJ(), map, cVar, new b<Long>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.94
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: il, reason: merged with bridge method [inline-methods] */
            public Long success(String str) throws Exception {
                com.ximalaya.ting.android.xmutil.d.i("mergeCloud", str + "");
                try {
                    if (!TextUtils.isEmpty(str)) {
                        String strOptString = new JSONObject(str).optString("data");
                        if (!TextUtils.isEmpty(strOptString)) {
                            String strOptString2 = new JSONObject(strOptString).optString("syncPoint");
                            if (!TextUtils.isEmpty(strOptString2)) {
                                return Long.valueOf(Long.parseLong(strOptString2));
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return -1L;
            }
        });
    }

    public void batchDeleteCloudHistory(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Void> cVar) {
        com.ximalaya.ting.android.host.util.g.G(map);
        basePostRequest(e.aad().adL(), map, cVar, new b<Void>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.95
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ir, reason: merged with bridge method [inline-methods] */
            public Void success(String str) throws Exception {
                return null;
            }
        });
    }

    public void deleteCloudHistory(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Long> cVar) {
        com.ximalaya.ting.android.host.util.g.G(map);
        basePostRequest(e.aad().adK(), map, cVar, new b<Long>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.96
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: il, reason: merged with bridge method [inline-methods] */
            public Long success(String str) throws Exception {
                com.ximalaya.ting.android.xmutil.d.i("deleteCloud", str + "");
                try {
                    if (!TextUtils.isEmpty(str)) {
                        String strOptString = new JSONObject(str).optString("data");
                        if (!TextUtils.isEmpty(strOptString)) {
                            String strOptString2 = new JSONObject(strOptString).optString("syncPoint");
                            if (!TextUtils.isEmpty(strOptString2)) {
                                return Long.valueOf(Long.parseLong(strOptString2));
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return -1L;
            }
        });
    }

    public void clearCloudHistory(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Long> cVar) {
        com.ximalaya.ting.android.host.util.g.G(map);
        basePostRequest(e.aad().adM(), map, cVar, new b<Long>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.97
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: il, reason: merged with bridge method [inline-methods] */
            public Long success(String str) throws Exception {
                com.ximalaya.ting.android.xmutil.d.i("clearCloud", str + "");
                try {
                    if (!TextUtils.isEmpty(str)) {
                        String strOptString = new JSONObject(str).optString("data");
                        if (!TextUtils.isEmpty(strOptString)) {
                            String strOptString2 = new JSONObject(strOptString).optString("syncPoint");
                            if (!TextUtils.isEmpty(strOptString2)) {
                                return Long.valueOf(Long.parseLong(strOptString2));
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return -1L;
            }
        });
    }

    public void uploadOfflineHistory(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Boolean> cVar) {
        com.ximalaya.ting.android.host.util.g.G(map);
        basePostRequest(e.aad().adN(), map, cVar, new b<Boolean>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.98
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public Boolean success(String str) throws Exception {
                com.ximalaya.ting.android.xmutil.d.i("offlineRecords", str + "");
                return true;
            }
        });
    }

    public void trackCount(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        com.ximalaya.ting.android.host.util.g.G(map);
        basePostRequest(e.aad().adO(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.99
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return null;
            }
        });
    }

    public static void radioCount(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        com.ximalaya.ting.android.host.util.g.G(map);
        basePostRequest(e.aad().adV(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.100
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return null;
            }
        });
    }

    public static void activityCount(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        com.ximalaya.ting.android.host.util.g.G(map);
        basePostRequest(e.aad().aed(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.102
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return null;
            }
        });
    }

    public void trackStatistics(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Long> cVar) {
        com.ximalaya.ting.android.host.util.g.G(map);
        com.ximalaya.ting.android.xmutil.d.log("recTracktrackStatistics" + map.toString());
        basePostRequest(e.aad().adR(), map, cVar, new b<Long>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.103
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: il, reason: merged with bridge method [inline-methods] */
            public Long success(String str) throws Exception {
                try {
                    if (!TextUtils.isEmpty(str)) {
                        String strOptString = new JSONObject(str).optString("data");
                        if (!TextUtils.isEmpty(strOptString)) {
                            String strOptString2 = new JSONObject(strOptString).optString("syncPoint");
                            if (!TextUtils.isEmpty(strOptString2)) {
                                return Long.valueOf(Long.parseLong(strOptString2));
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return -1L;
            }
        });
    }

    public static void getCategoryAlbums(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.data.model.a.a> cVar) {
        baseGetRequest(e.aad().acX(), map, cVar, new b<com.ximalaya.ting.android.host.data.model.a.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.104
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: is, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.data.model.a.a success(String str) throws Exception {
                return new com.ximalaya.ting.android.host.data.model.a.a(str);
            }
        });
    }

    public static void getH5ComponentConfig(final HashMap<String, String> map, final String str, final com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        mExecutorService.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.105
            @Override // java.lang.Runnable
            public void run() {
                HashMap map2 = map;
                HashMap map3 = map2 == null ? new HashMap() : map2;
                map3.put("packageName", CommonRequestM.mContext.getPackageName());
                com.ximalaya.ting.android.host.util.g.b(map3, true);
                String strAev = e.aad().aev();
                try {
                    HashMap map4 = new HashMap();
                    if (map3 != null && map3.size() > 0) {
                        map4.putAll(map3);
                        map3.remove("traceId");
                        map3.remove("viewId");
                        map3.remove("spanId");
                        map3.remove("parentId");
                    }
                    aa.a aVarD = com.ximalaya.ting.android.opensdk.httputil.a.d(strAev, map3);
                    aVarD.bA("jsVersion", str);
                    CommonRequestM.doAsync(CommonRequestM.getInstanse().addHeader(aVarD, map4, strAev).bH(null).aDB(), strAev, map3, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.105.1
                        @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
                        public String success(String str2) throws Exception {
                            return str2;
                        }
                    }, com.ximalaya.ting.android.opensdk.httputil.b.cJK);
                } catch (m e) {
                    com.ximalaya.ting.android.opensdk.b.c cVar2 = cVar;
                    if (cVar2 != null) {
                        cVar2.onError(e.getErrorCode(), com.ximalaya.ting.android.opensdk.a.b.isDebug ? e.getMessage() : "数据异常");
                    }
                }
            }
        });
    }

    public static void getYouzanAuthInfoNoLogin(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.b> cVar) {
        baseGetRequest(e.aad().aex(), map, cVar, new b<com.ximalaya.ting.android.host.model.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.106
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: it, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.b success(String str) throws Exception {
                com.ximalaya.ting.android.xmutil.d.d("CommonRequestM", "getYouzanAuthInfoNoLogin: " + str);
                return CommonRequestM.onYouzanAuthModelGot(str);
            }
        });
    }

    public static void getYouzanAuthInfoLogin(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.b> cVar) {
        baseGetRequest(e.aad().aey(), map, cVar, new b<com.ximalaya.ting.android.host.model.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.107
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: it, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.b success(String str) throws Exception {
                com.ximalaya.ting.android.xmutil.d.d("CommonRequestM", "getYouzanAuthInfoLogin: " + str);
                return CommonRequestM.onYouzanAuthModelGot(str);
            }
        });
    }

    public static void logoutYouzan() {
        baseGetRequest(e.aad().aez(), new HashMap(), null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.ximalaya.ting.android.host.model.b onYouzanAuthModelGot(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("ret") && jSONObject.optInt("ret") == 0) {
            return (com.ximalaya.ting.android.host.model.b) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.b.class);
        }
        return null;
    }

    public static void getFocusAd(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<List<BannerModel>> cVar) {
        if (com.ximalaya.ting.android.host.manager.c.a.b(map, cVar)) {
            baseGetRequest(com.ximalaya.ting.android.host.manager.c.a.addTsToUrl(e.aad().aeA()), map, cVar, new b<List<BannerModel>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.108
                @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
                /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
                public List<BannerModel> success(String str) throws Exception {
                    if (TextUtils.isEmpty(str)) {
                        return null;
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    long jOptLong = jSONObject.optLong("responseId");
                    List<BannerModel> list = (List) new Gson().fromJson(jSONObject.getString("data"), new com.google.gson.c.a<List<BannerModel>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.108.1
                    }.getType());
                    if (!l.c(list)) {
                        Iterator<BannerModel> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().setResponseId(jOptLong);
                        }
                    }
                    return list;
                }
            });
        }
    }

    public static void getAccountBindStatus(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<List<Object>> cVar) {
        baseGetRequest(e.aad().abE(), null, cVar, new b<List<Object>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.109
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
            public List<Object> success(String str) throws Exception {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("ret") == 0) {
                    return (List) new Gson().fromJson(jSONObject.getString("data"), new com.google.gson.c.a<List<Object>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.109.1
                    }.getType());
                }
                return null;
            }
        });
    }

    public static void getImOfficalUserIdList(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<List<String>> cVar) {
        baseGetRequest(e.aad().aeC(), map, cVar, new b<List<String>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.110
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
            public List<String> success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                String string = new JSONObject(str).getString("data");
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                return (List) new Gson().fromJson(new JSONObject(string).getString("officialAccounts"), new com.google.gson.c.a<List<String>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.110.1
                }.getType());
            }
        });
    }

    public static void getOfficeSessionList(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.n.a> cVar) {
        baseGetRequest(e.aad().aeB(), map, cVar, new b<com.ximalaya.ting.android.host.model.n.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.111
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iu, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.n.a success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                String string = new JSONObject(str).getString("data");
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                return (com.ximalaya.ting.android.host.model.n.a) new Gson().fromJson(string, com.ximalaya.ting.android.host.model.n.a.class);
            }
        });
    }

    public static void activatePhoneV1(Context context, String str) {
        if (TextUtils.isEmpty(str) || com.ximalaya.ting.android.opensdk.util.m.fr(context).getInt("activated_version_code", -1) == u.cB(context)) {
            return;
        }
        mExecutorService.execute(new AnonymousClass114(context, str));
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.request.CommonRequestM$114, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static class AnonymousClass114 implements Runnable {
        final /* synthetic */ String cgz;
        final /* synthetic */ Context val$context;

        AnonymousClass114(Context context, String str) {
            this.val$context = context;
            this.cgz = str;
        }

        /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.request.CommonRequestM$114$1, reason: invalid class name */
        class AnonymousClass1 implements com.ximalaya.ting.android.opensdk.b.c<String> {
            AnonymousClass1() {
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(final String str) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                new com.ximalaya.ting.android.opensdk.util.j<Void, Void, Void>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.114.1.1
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // android.os.AsyncTask
                    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                    public Void doInBackground(Void... voidArr) {
                        String strEncryptByPublicKeyNative;
                        String imei = u.getIMEI(AnonymousClass114.this.val$context);
                        String androidId = u.getAndroidId(AnonymousClass114.this.val$context);
                        String strEg = com.ximalaya.ting.android.host.util.a.c.eg(AnonymousClass114.this.val$context);
                        boolean z = com.ximalaya.ting.android.opensdk.util.m.fr(AnonymousClass114.this.val$context).getBoolean("is_first_active", true);
                        String str2 = Build.MODEL;
                        String strEf = "";
                        try {
                            strEf = com.ximalaya.ting.android.host.util.a.c.ef(MainApplication.getMyApplicationContext());
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        com.ximalaya.ting.android.host.model.i.a aVar = new com.ximalaya.ting.android.host.model.i.a();
                        HashMap map = new HashMap();
                        map.put("deviceId", imei);
                        map.put("androidId", androidId);
                        map.put("newChannelId", strEg);
                        map.put("isFirstInstalled", String.valueOf(z));
                        map.put("model", str2);
                        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIg, str);
                        map.put(com.umeng.commonsdk.proguard.e.f, AnonymousClass114.this.cgz);
                        aVar.setAndroidId(androidId);
                        aVar.setDeviceId(imei);
                        aVar.setNonce(str);
                        aVar.setFirstInstalled(z);
                        aVar.setNewChannelId(strEg);
                        aVar.setModel(str2);
                        aVar.setUmid(AnonymousClass114.this.cgz);
                        try {
                            String json = new Gson().toJson(aVar);
                            try {
                                com.ximalaya.ting.android.xmutil.d.i("CommonRequestM", "第一次打开APP ok");
                                strEncryptByPublicKeyNative = EncryptUtil.bH(MainApplication.getMyApplicationContext()).encryptByPublicKeyNative(json);
                            } catch (Exception e2) {
                                com.ximalaya.ting.android.xmutil.d.e(e2);
                                strEncryptByPublicKeyNative = null;
                            }
                            HashMap map2 = new HashMap();
                            if (!TextUtils.isEmpty(l.ZV())) {
                                map2.put("uuid", l.ZV());
                            }
                            map2.put("param", strEncryptByPublicKeyNative);
                            map2.put("manufacturer", l.ZX());
                            if ("Xiaomi".equalsIgnoreCase(l.ZX())) {
                                map2.put("miui", l.ZY());
                            }
                            if (!TextUtils.isEmpty(com.ximalaya.ting.android.host.e.c.ckO)) {
                                map2.put("notificationCompanyName", com.ximalaya.ting.android.host.e.c.ckO);
                                com.ximalaya.ting.android.xmutil.d.i(TAG, "notificationCompanyName: " + com.ximalaya.ting.android.host.e.c.ckO);
                            }
                            map2.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, com.ximalaya.ting.android.host.util.g.G(map));
                            if (!TextUtils.isEmpty(strEf)) {
                                map2.put("xum", strEf);
                            }
                            CommonRequestM.activateAppV1(e.aad().adD(), map2, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.114.1.1.1
                                @Override // com.ximalaya.ting.android.opensdk.b.c
                                public void onSuccess(String str3) {
                                    System.out.println("TouTiaoAdManager.needRequestAndHandlerIting  onSuccess = " + str3);
                                    System.out.println("CommonRequestM.onSuccess  激活app成功  ");
                                    com.ximalaya.ting.android.host.manager.c.aa.bYe = true;
                                    JSONObject jSONObjectJN = l.jN(str3);
                                    if (jSONObjectJN != null) {
                                        try {
                                            com.ximalaya.ting.android.host.manager.c.aa.bYf = jSONObjectJN.getJSONObject("data").getString("itingUrl");
                                        } catch (JSONException e3) {
                                            e3.printStackTrace();
                                        }
                                        com.ximalaya.ting.android.opensdk.util.m.fr(AnonymousClass114.this.val$context).m("activated_version_code", u.cB(AnonymousClass114.this.val$context));
                                        com.ximalaya.ting.android.opensdk.util.m.fr(AnonymousClass114.this.val$context).j("is_first_active", false);
                                    }
                                }

                                @Override // com.ximalaya.ting.android.opensdk.b.c
                                public void onError(int i, String str3) {
                                    com.ximalaya.ting.android.host.manager.c.aa.bYe = true;
                                    CommonRequestM.retryActivate(AnonymousClass114.this.val$context, AnonymousClass114.this.cgz);
                                }
                            });
                            return null;
                        } catch (Exception unused) {
                            return null;
                        }
                    }
                }.o(new Void[0]);
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                CommonRequestM.retryActivate(AnonymousClass114.this.val$context, AnonymousClass114.this.cgz);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ximalaya.ting.android.opensdk.util.m.fr(this.val$context).j("showStealListen", true);
            CommonRequestM.getActiveToken(new AnonymousClass1());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void retryActivate(final Context context, final String str) {
        if (mRetryActivateCount >= 5) {
            return;
        }
        com.ximalaya.ting.android.host.manager.p.a.e(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.115
            @Override // java.lang.Runnable
            public void run() {
                CommonRequestM.access$1408();
                CommonRequestM.activatePhoneV1(context, str);
            }
        }, 10000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void activateAppV1(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        basePostRequest(str, map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.116
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str2) throws Exception {
                return str2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void getActiveToken(com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().adC(), null, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.117
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return new JSONObject(str).optString(com.ximalaya.ting.android.hybridview.e.a.a.cIg);
            }
        });
    }

    public static void getFindTabModelV2(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().acy(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.118
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void getHomePageTabAndAllCategories(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().acz() + String.valueOf(System.currentTimeMillis()), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.119
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void getWelcomeAd(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<List<Advertis>> cVar) {
        Map<String, String> mapK = l.K(map);
        if (com.ximalaya.ting.android.host.manager.c.a.b(mapK, cVar)) {
            baseGetRequest(com.ximalaya.ting.android.host.manager.c.a.addTsToUrl(e.aad().acg()), mapK, cVar, new b<List<Advertis>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.120
                @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
                /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
                public List<Advertis> success(String str) throws Exception {
                    JSONObject jSONObject = new JSONObject(str);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("adTypes");
                    boolean z = false;
                    if (jSONArrayOptJSONArray != null) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            if (jSONArrayOptJSONArray.optInt(i, -1) != 0) {
                                z = true;
                                break;
                            }
                        }
                    }
                    if (z) {
                        return Advertis.getAdvertis(5, jSONObject);
                    }
                    return com.ximalaya.ting.android.host.manager.c.a.hv(str);
                }
            }, 2500);
        }
    }

    public static void requestIsInterestCardOfHomepage(com.ximalaya.ting.android.opensdk.b.c<InterestCardSwitchInfo> cVar) {
        HashMap map = new HashMap();
        map.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(mContext));
        map.put("speed", "1");
        baseGetRequest(e.aad().aeD(), map, cVar, new b<InterestCardSwitchInfo>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.121
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iw, reason: merged with bridge method [inline-methods] */
            public InterestCardSwitchInfo success(String str) throws Exception {
                return (InterestCardSwitchInfo) new Gson().fromJson(str, InterestCardSwitchInfo.class);
            }
        });
    }

    public static void requestIsEarnCanObtainReward(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.q> cVar) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(mContext));
        baseGetRequest(e.aad().afA(), map, cVar, new b<com.ximalaya.ting.android.host.model.earn.q>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.122
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ix, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.earn.q success(String str) throws Exception {
                try {
                    return (com.ximalaya.ting.android.host.model.earn.q) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.earn.q.class);
                } catch (Exception unused) {
                    return null;
                }
            }
        });
    }

    public static void requestOneYuanExtractMoney(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.l> cVar) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(mContext));
        baseGetRequest(e.aad().afB(), map, cVar, new b<com.ximalaya.ting.android.host.model.earn.l>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.123
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iy, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.earn.l success(String str) throws Exception {
                try {
                    return (com.ximalaya.ting.android.host.model.earn.l) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.earn.l.class);
                } catch (Exception unused) {
                    return null;
                }
            }
        });
    }

    public static void requestOneYuanFinish(com.google.gson.n nVar, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        if (nVar == null) {
            nVar = new com.google.gson.n();
        }
        basePostRequestParmasToJson(e.aad().afC(), nVar, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.125
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void getQuitAd(com.ximalaya.ting.android.opensdk.b.c<JSONObject> cVar) {
        HashMap map = new HashMap();
        map.put("device", "android");
        map.put("name", "quit");
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(BaseApplication.getMyApplicationContext()));
        Map<String, String> mapK = l.K(map);
        if (com.ximalaya.ting.android.host.manager.c.a.b(mapK, cVar)) {
            baseGetRequest(com.ximalaya.ting.android.host.manager.c.a.addTsToUrl(e.aad().adE()), mapK, cVar, new b<JSONObject>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.126
                @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
                /* JADX INFO: renamed from: ih, reason: merged with bridge method [inline-methods] */
                public JSONObject success(String str) throws Exception {
                    return new JSONObject(str);
                }
            });
        }
    }

    public static void getAdsData(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<AdvertisList> cVar, String str) {
        if (cVar != null) {
            cVar.onSuccess(null);
            return;
        }
        Map<String, String> mapK = l.K(map);
        String strAcw = e.aad().acw();
        if (mapK.containsKey("radioId")) {
            strAcw = strAcw + "/broadcast";
        }
        baseGetRequest(com.ximalaya.ting.android.host.manager.c.a.addTsToUrl(strAcw), mapK, cVar, new b<AdvertisList>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.127
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iz, reason: merged with bridge method [inline-methods] */
            public AdvertisList success(String str2) throws Exception {
                return (AdvertisList) new Gson().fromJson(str2, AdvertisList.class);
            }
        }, com.ximalaya.ting.android.opensdk.a.b.isDebug ? 3000 : 1500, str);
    }

    public static void getAccessToken(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        basePostRequest(e.aad().getAccessToken(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.128
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return new JSONObject(str).optString("access_token");
            }
        });
    }

    public static void loginLongConnection(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.data.model.c.a.a> cVar) {
        baseGetRequest(e.aad().aeG() + "/ts-" + System.currentTimeMillis(), map, cVar, new b<com.ximalaya.ting.android.host.data.model.c.a.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.129
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iA, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.data.model.c.a.a success(String str) throws Exception {
                try {
                    return com.ximalaya.ting.android.host.data.model.c.a.a.fromJson(str);
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }
        });
    }

    public static void reportBgMusicDownloadOrUse(long j, boolean z) {
        if (j <= 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, "" + j);
            jSONObject.put("type", z ? "DOWN" : "USE");
            basePostRequest(e.aad().aeH(), new HashMap(), null, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.130
                @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
                public String success(String str) throws Exception {
                    return TextUtils.isEmpty(str) ? "" : str;
                }
            }, jSONObject.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void shareContentWeikeCourse(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.share.b> cVar) {
        baseGetRequest(e.aad().aeJ(), map, cVar, new b<com.ximalaya.ting.android.host.model.share.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.131
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ii, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.share.b success(String str) throws Exception {
                return (com.ximalaya.ting.android.host.model.share.b) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.share.b.class);
            }
        });
    }

    public static void shareContentRewardWeikeCourse(long j, int i, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.share.b> cVar) {
        baseGetRequest(e.aad().g(j, i), null, cVar, new b<com.ximalaya.ting.android.host.model.share.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.132
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ii, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.share.b success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("ret") != 0) {
                    return null;
                }
                com.ximalaya.ting.android.host.model.share.b bVar = new com.ximalaya.ting.android.host.model.share.b();
                bVar.title = jSONObject.optString(Message.TITLE);
                bVar.picUrl = jSONObject.optString("picUrl");
                bVar.weixinPic = jSONObject.optString("weixinPic");
                bVar.content = jSONObject.optString("content");
                bVar.url = jSONObject.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
                return bVar;
            }
        });
    }

    public static void getRecommendAlbumIds(com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().aeQ(), null, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.133
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void decodeShareCommand(String str, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.share.a> cVar) {
        HashMap map = new HashMap();
        map.put(CommandMessage.COMMAND, str);
        baseGetRequest(e.aad().aeS(), map, cVar, new b<com.ximalaya.ting.android.host.model.share.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.134
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iB, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.share.a success(String str2) throws Exception {
                return (com.ximalaya.ting.android.host.model.share.a) new Gson().fromJson(str2, com.ximalaya.ting.android.host.model.share.a.class);
            }
        });
    }

    public static void getOnlinePictureTemplateTypeList(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.b.a.a.b<Object>> cVar) {
        baseGetRequest(e.aad().aeM(), map, cVar, new b<com.ximalaya.ting.android.b.a.a.b<Object>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.136
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iC, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.b.a.a.b<Object> success(String str) throws Exception {
                return (com.ximalaya.ting.android.b.a.a.b) new Gson().fromJson(str, new com.google.gson.c.a<com.ximalaya.ting.android.b.a.a.b<Object>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.136.1
                }.getType());
            }
        });
    }

    public static void getOnlineDubTemplateTypeList(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.b.a.a.b<Object>> cVar) {
        baseGetRequest(str, map, cVar, new b<com.ximalaya.ting.android.b.a.a.b<Object>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.137
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iC, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.b.a.a.b<Object> success(String str2) throws Exception {
                return (com.ximalaya.ting.android.b.a.a.b) new Gson().fromJson(str2, new com.google.gson.c.a<com.ximalaya.ting.android.b.a.a.b<Object>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.137.1
                }.getType());
            }
        });
    }

    public static void getOnlinePictureTemplateHotTypeList(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.b.a.a.b<Object>> cVar) {
        baseGetRequest(e.aad().aeL(), map, cVar, new b<com.ximalaya.ting.android.b.a.a.b<Object>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.138
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iC, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.b.a.a.b<Object> success(String str) throws Exception {
                return (com.ximalaya.ting.android.b.a.a.b) new Gson().fromJson(str, new com.google.gson.c.a<com.ximalaya.ting.android.b.a.a.b<Object>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.138.1
                }.getType());
            }
        });
    }

    public static boolean getPrivacyAgreed(Map<String, String> map) {
        String strBaseGetSync = baseGetSync(e.aad().aeY() + System.currentTimeMillis(), map);
        if (!TextUtils.isEmpty(strBaseGetSync)) {
            try {
                return new JSONObject(strBaseGetSync).getBoolean("isAgreed");
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return true;
    }

    public static void postPrivacyAgreed(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Boolean> cVar) {
        basePostRequest(e.aad().aeX(), map, cVar, new b<Boolean>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.139
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public Boolean success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                return Boolean.valueOf(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(new JSONObject(str).getString("ret")));
            }
        });
    }

    public static void getSearchHotList(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<SearchHotList> cVar) {
        baseGetRequest(e.aad().aeZ(), map, cVar, new b<SearchHotList>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.140
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iD, reason: merged with bridge method [inline-methods] */
            public SearchHotList success(String str) throws Exception {
                return new SearchHotList(str);
            }
        });
    }

    public static void getRelatedRankAlbumList(long j, int i, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.q.h> cVar) {
        HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, String.valueOf(j));
        map.put("categoryId", String.valueOf(i));
        baseGetRequest(e.aad().afa(), map, cVar, new b<com.ximalaya.ting.android.host.model.q.h>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.141
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iE, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.q.h success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                return com.ximalaya.ting.android.host.model.q.h.create(str);
            }
        });
    }

    public static void getTingListTrackList(final Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>> cVar) {
        HashMap map2 = new HashMap();
        map2.put("pageId", map.remove("page"));
        map2.put("pageSize", "20");
        map2.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, map.get(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID));
        baseGetRequest(e.aad().afb() + "/ts-" + System.currentTimeMillis(), map2, cVar, new b<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.142
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<TrackM> success(String str) throws Exception {
                com.ximalaya.ting.android.host.model.e.b<TrackM> bVar = new com.ximalaya.ting.android.host.model.e.b<>(str, TrackM.class, "list", true);
                map.put("page", bVar.getPageId() + "");
                map.put("total_page", bVar.getMaxPageId() + "");
                bVar.setParams(map);
                return bVar;
            }
        });
    }

    public static void getAlbumVideoList(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.album.i> cVar) {
        baseGetRequest(e.aad().abt() + "/ts-" + System.currentTimeMillis(), map, cVar, new b<com.ximalaya.ting.android.host.model.album.i>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.143
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iF, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.album.i success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("data")) {
                    return com.ximalaya.ting.android.host.model.album.i.parse(jSONObject.optJSONObject("data"));
                }
                return null;
            }
        });
    }

    public static void matchDriveModeBluetoothDeviceName(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Boolean> cVar) {
        baseGetRequest(e.aad().abq(), map, cVar, new b<Boolean>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.144
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public Boolean success(String str) throws Exception {
                return Boolean.valueOf(new JSONObject(str).optBoolean("mayVehicleMounted"));
            }
        });
    }

    public static void recordDriveModeBluetoothDeviceName(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().abr(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.145
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void getOneKeyListenNewPlusTrackList(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<List<Track>> cVar) {
        baseGetRequest(e.aad().abs(), map, cVar, new b<List<Track>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.147
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
            public List<Track> success(String str) throws Exception {
                JSONObject jSONObject = new JSONObject(str);
                ArrayList<OneKeyTrackNew> arrayList = new ArrayList();
                com.ximalaya.ting.android.host.model.g.a aVar = new com.ximalaya.ting.android.host.model.g.a();
                aVar.channelId = jSONObject.optLong("channel");
                aVar.channelName = jSONObject.optString("channelName");
                int iOptInt = jSONObject.optInt("scene");
                JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("itemInfos");
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    OneKeyTrackNew oneKeyTrackNew = new OneKeyTrackNew();
                    oneKeyTrackNew.recSrc = jSONArrayOptJSONArray.optJSONObject(i).optString("recSrc");
                    oneKeyTrackNew.recTrack = jSONArrayOptJSONArray.optJSONObject(i).optString("recTrack");
                    oneKeyTrackNew.trackResult = new TrackM(jSONArrayOptJSONArray.optJSONObject(i).optString("trackResult"));
                    oneKeyTrackNew.belongChannel = aVar;
                    oneKeyTrackNew.sceneId = iOptInt;
                    arrayList.add(oneKeyTrackNew);
                }
                ArrayList arrayList2 = new ArrayList();
                for (OneKeyTrackNew oneKeyTrackNew2 : arrayList) {
                    if (oneKeyTrackNew2 != null && oneKeyTrackNew2.trackResult != null) {
                        TrackM trackM = oneKeyTrackNew2.trackResult;
                        trackM.setChannelId(oneKeyTrackNew2.belongChannel.channelId);
                        trackM.setChannelName(oneKeyTrackNew2.belongChannel.channelName);
                        trackM.setChannelType("ONE_KEY");
                        trackM.setRecSrc(oneKeyTrackNew2.recSrc);
                        trackM.setRecTrack(oneKeyTrackNew2.recTrack);
                        if (trackM.getType() != 6 || trackM.getPlaySource() == 31) {
                            com.ximalaya.ting.android.xmutil.d.d("CommonRequestM", "track's type or playSource is not the expected value, may be error");
                        }
                        SubordinatedAlbum album = trackM.getAlbum();
                        if (album == null) {
                            album = new SubordinatedAlbum();
                        }
                        if (!TextUtils.isEmpty(oneKeyTrackNew2.belongChannel.channelName)) {
                            album.setAlbumTitle(oneKeyTrackNew2.belongChannel.channelName);
                        }
                        if (!TextUtils.isEmpty(oneKeyTrackNew2.recSrc)) {
                            album.setRecSrc(oneKeyTrackNew2.recSrc);
                        }
                        if (!TextUtils.isEmpty(oneKeyTrackNew2.recTrack)) {
                            album.setRecTrack(oneKeyTrackNew2.recTrack);
                        }
                        trackM.setAlbum(album);
                        if (arrayList2.indexOf(trackM) == -1) {
                            arrayList2.add(trackM);
                        }
                    }
                }
                return arrayList2;
            }
        });
    }

    public static void getDubMaterialListData(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.materialsquare.a> cVar) {
        baseGetRequest(str, map, cVar, new b<com.ximalaya.ting.android.host.model.materialsquare.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.148
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iH, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.materialsquare.a success(String str2) throws Exception {
                return com.ximalaya.ting.android.host.model.materialsquare.a.parseData(str2);
            }
        });
    }

    public static void getDubMaterialListDataByTagIds(String str, String str2, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.materialsquare.a> cVar) {
        basePostRequestWithStr(str, null, str2, cVar, new b<com.ximalaya.ting.android.host.model.materialsquare.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.149
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iH, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.materialsquare.a success(String str3) throws Exception {
                return com.ximalaya.ting.android.host.model.materialsquare.a.parseData(str3);
            }
        });
    }

    public static void getCmccProxyInfo(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.manager.n.b> cVar) {
        baseGetRequest(l.addTsToUrl(e.aad().afd()), map, cVar, new b<com.ximalaya.ting.android.host.manager.n.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.150
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iI, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.manager.n.b success(String str) throws Exception {
                return (com.ximalaya.ting.android.host.manager.n.b) new Gson().fromJson(str, com.ximalaya.ting.android.host.manager.n.b.class);
            }
        });
    }

    public static void getDynamicTopicRecentTrack(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<List<Object>> cVar) {
        baseGetRequest(e.aad().afe(), map, cVar, new b<List<Object>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.151
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
            public List<Object> success(String str) throws Exception {
                return (List) new Gson().fromJson(new JSONObject(str).optString("data"), new com.google.gson.c.a<List<Object>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.151.1
                }.getType());
            }
        });
    }

    public static void getDynamicTopicTrackRanking(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.t.b> cVar) {
        baseGetRequest(e.aad().aff(), map, cVar, new b<com.ximalaya.ting.android.host.model.t.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.152
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iJ, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.t.b success(String str) throws Exception {
                return (com.ximalaya.ting.android.host.model.t.b) new Gson().fromJson(new JSONObject(str).optString("data"), new com.google.gson.c.a<com.ximalaya.ting.android.host.model.t.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.152.1
                }.getType());
            }
        });
    }

    public static void getDynamicMyTopicWorks(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.t.a> cVar) {
        baseGetRequest(e.aad().afg(), map, cVar, new b<com.ximalaya.ting.android.host.model.t.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.153
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iK, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.t.a success(String str) throws Exception {
                return (com.ximalaya.ting.android.host.model.t.a) new Gson().fromJson(str, new com.google.gson.c.a<com.ximalaya.ting.android.host.model.t.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.153.1
                }.getType());
            }
        });
    }

    public static void getMaterialLandingRankData(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.materialsquare.b> cVar) {
        baseGetRequest(e.aad().afh(), map, cVar, new b<com.ximalaya.ting.android.host.model.materialsquare.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.154
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iL, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.materialsquare.b success(String str) throws Exception {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    return (com.ximalaya.ting.android.host.model.materialsquare.b) new Gson().fromJson(jSONObject.get("data").toString(), new com.google.gson.c.a<com.ximalaya.ting.android.host.model.materialsquare.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.154.1
                    }.getType());
                } catch (t e) {
                    e.printStackTrace();
                    return null;
                }
            }
        });
    }

    public static void getRecommendTrackList(long j, long j2, int i, int i2, long j3, int i3, String str, String str2, String str3, com.ximalaya.ting.android.opensdk.b.c<List<Track>> cVar) {
        HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, String.valueOf(j));
        map.put("playingTrackId", String.valueOf(j2));
        map.put("playlistSize", String.valueOf(i));
        map.put("playingTrackIndex", String.valueOf(i2));
        map.put("lastTrackId", String.valueOf(j3));
        map.put("playPercent", String.valueOf(i3));
        map.put("recItemType", str);
        map.put(com.ximalaya.ting.android.hybridview.e.a.ACTION, str2);
        map.put("recMode", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        if (!TextUtils.isEmpty(str3)) {
            map.put("categoryId", str3);
        }
        getRecommendTrackList(map, cVar);
    }

    public static void getRecommendTrackList(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<List<Track>> cVar) {
        baseGetRequest(e.aad().afc(), map, cVar, new b<List<Track>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.155
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
            public List<Track> success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("ret") != 0) {
                    return null;
                }
                String strOptString = jSONObject.optString("data");
                if (TextUtils.isEmpty(strOptString)) {
                    return null;
                }
                List<Track> list = (List) new Gson().fromJson(strOptString, new com.google.gson.c.a<List<Track>>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.155.1
                }.getType());
                if (list != null) {
                    Iterator<Track> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().setKind("track");
                    }
                }
                return list;
            }
        });
    }

    public static void getUrlWithWaveCode(String str, String str2, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        String activityUrl = e.aad().getActivityUrl();
        HashMap map = new HashMap();
        map.put("activityId", String.valueOf(str2));
        map.put("voiceType", String.valueOf(str));
        baseGetRequest(activityUrl, map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.156
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str3) throws Exception {
                if (TextUtils.isEmpty(str3)) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(str3);
                if (jSONObject.optInt("ret") != 0) {
                    return null;
                }
                String strOptString = jSONObject.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
                if (TextUtils.isEmpty(strOptString)) {
                    return null;
                }
                return strOptString;
            }
        });
    }

    public static void getSkipHeadTail(final long j, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.a> cVar) {
        String str = e.aad().afi() + System.currentTimeMillis();
        HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, String.valueOf(j));
        baseGetRequest(str, map, cVar, new b<com.ximalaya.ting.android.host.model.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.158
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iN, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.a success(String str2) throws Exception {
                if (TextUtils.isEmpty(str2)) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(str2);
                if (jSONObject.optInt("ret") != 0) {
                    return null;
                }
                String strOptString = jSONObject.optString("data");
                if (TextUtils.isEmpty(strOptString)) {
                    return null;
                }
                com.ximalaya.ting.android.host.model.a aVar = (com.ximalaya.ting.android.host.model.a) new Gson().fromJson(strOptString, com.ximalaya.ting.android.host.model.a.class);
                if (aVar != null) {
                    aVar.albumId = j;
                }
                return aVar;
            }
        });
    }

    public static void setSkipHeadTail(long j, int i, int i2, com.ximalaya.ting.android.opensdk.b.c<Boolean> cVar) {
        String str = e.aad().afj() + System.currentTimeMillis();
        HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, String.valueOf(j));
        map.put("headSkip", String.valueOf(i * 1000));
        map.put("tailSkip", String.valueOf(i2 * 1000));
        basePostRequest(str, map, cVar, new b<Boolean>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.159
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public Boolean success(String str2) throws Exception {
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
                return Boolean.valueOf(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(new JSONObject(str2).getString("ret")));
            }
        });
    }

    public static void saveAppOpenTime(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        com.ximalaya.ting.android.host.util.g.G(map);
        basePostRequestWithStr(e.aad().afk(), new Gson().toJson(map), cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.160
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void getAppSwitchSettings(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Boolean> cVar) {
        baseGetRequest(e.aad().afl(), map, cVar, new b<Boolean>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.161
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public Boolean success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                return Boolean.valueOf(new JSONObject(str).optBoolean("switchValue", false));
            }
        });
    }

    public static void setAppSwitchSettings(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.a> cVar) {
        basePostRequest(e.aad().afm(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.162
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iO, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.a success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                return (com.ximalaya.ting.android.host.model.e.a) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.e.a.class);
            }
        });
    }

    public static void setCommonAppSwitchSettings(int i, long j, Object obj, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.a> cVar) {
        HashMap map = new HashMap();
        map.put("businessType", String.valueOf(i));
        map.put("value", String.valueOf(obj));
        if (j > 0) {
            map.put("toId", String.valueOf(j));
        }
        basePostRequest(e.aad().afp(), map, cVar, new b<com.ximalaya.ting.android.host.model.e.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.163
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iO, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.a success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                return (com.ximalaya.ting.android.host.model.e.a) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.e.a.class);
            }
        });
    }

    public static void getNonceNew(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().afn() + "/" + System.currentTimeMillis(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.164
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                return str;
            }
        });
    }

    public static void uploadFriend(String str, com.ximalaya.ting.android.opensdk.b.c<Boolean> cVar) {
        String strAfo = e.aad().afo();
        HashMap map = new HashMap();
        map.put("parUid", str);
        basePostRequest(strAfo, map, cVar, new b<Boolean>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.165
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public Boolean success(String str2) throws Exception {
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
                return Boolean.valueOf(new JSONObject(str2).optInt("ret") == 0);
            }
        });
    }

    public static void getOneKeyListenQueryForPlayer(final Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.opensdk.model.track.c> cVar) {
        HashMap map2 = new HashMap();
        map2.put("isFirst", Bugly.SDK_IS_DEV);
        map2.put("unfinished", Bugly.SDK_IS_DEV);
        map2.put(com.ximalaya.ting.android.host.xdcs.a.b.CHANNEL_ID, map.get("channel_id") + "");
        map2.put("subChannelId", map.get("sub_channel_id") + "");
        map2.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, "-1");
        map2.put("ratio", "-1");
        map2.put("duration", "-1");
        map2.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, "-1");
        map2.put("index", "-1");
        map2.put("length", "-1");
        com.ximalaya.ting.android.xmutil.d.d("CommonRequestM", "播放器请求--一键听-1==" + map.get("channel_id"));
        baseGetRequest(e.aad().afq(), map2, cVar, new b<com.ximalaya.ting.android.opensdk.model.track.c>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.166
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iP, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.opensdk.model.track.c success(String str) throws Exception {
                com.ximalaya.ting.android.xmutil.d.d("CommonRequestM", "播放器请求--一键听-2");
                JSONObject jSONObject = new JSONObject(str);
                com.ximalaya.ting.android.host.model.g.a aVar = new com.ximalaya.ting.android.host.model.g.a();
                aVar.channelId = jSONObject.optLong("channel");
                long jOptLong = jSONObject.optLong("subChannel", -1L);
                aVar.channelName = jSONObject.optString("channelName");
                aVar.channelCoverPlay = jSONObject.optString("coverPlay");
                JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("itemInfos");
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optJSONObject(i).optString("recSrc");
                    String strOptString2 = jSONArrayOptJSONArray.optJSONObject(i).optString("recTrack");
                    TrackM trackM = new TrackM(jSONArrayOptJSONArray.optJSONObject(i).optString("trackResult"));
                    trackM.setChannelId(aVar.channelId);
                    trackM.setChannelName(aVar.channelName);
                    trackM.setChannelCoverPlay(aVar.channelCoverPlay);
                    trackM.setPlaySource(31);
                    trackM.setRecSrc(strOptString);
                    trackM.setRecTrack(strOptString2);
                    arrayList.add(trackM);
                }
                com.ximalaya.ting.android.opensdk.model.track.c cVar2 = new com.ximalaya.ting.android.opensdk.model.track.c();
                cVar2.setTracks(arrayList);
                map.put("total_page", "100");
                map.put("channel_id", aVar.channelId + "");
                map.put("sub_channel_id", jOptLong + "");
                cVar2.setTotalPage(100);
                cVar2.setRepeatless(true);
                return cVar2;
            }
        });
    }

    public static void getServiceTime(com.ximalaya.ting.android.opensdk.b.c<Long> cVar) {
        HashMap map = new HashMap();
        map.put("speed", "1");
        baseGetRequest(e.aad().afz(), map, cVar, new b<Long>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.167
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: il, reason: merged with bridge method [inline-methods] */
            public Long success(String str) throws Exception {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.optInt("ret") == 0) {
                        return Long.valueOf(jSONObject.optJSONObject("data").optLong("serverTime"));
                    }
                } catch (Exception unused) {
                }
                return 0L;
            }
        });
    }

    public static void getGameRewardConfig(com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.e> cVar) {
        HashMap map = new HashMap();
        map.put("activtyId", "gameTimeAward");
        baseGetRequest(e.aad().afD() + "/ts-" + System.currentTimeMillis(), map, cVar, new b<com.ximalaya.ting.android.host.model.earn.e>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.169
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iR, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.earn.e success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    com.ximalaya.ting.android.host.model.earn.f fVar = (com.ximalaya.ting.android.host.model.earn.f) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.earn.f.class);
                    if (fVar != null && fVar.gameTimes != null) {
                        List<com.ximalaya.ting.android.host.model.earn.f.a> list = fVar.gameTimes;
                        if (list.size() < 3) {
                            return null;
                        }
                        com.ximalaya.ting.android.host.model.earn.f.a aVar = list.get(0);
                        com.ximalaya.ting.android.host.model.earn.f.a aVar2 = list.get(1);
                        com.ximalaya.ting.android.host.model.earn.f.a aVar3 = list.get(2);
                        if (aVar != null && aVar2 != null && aVar3 != null) {
                            com.ximalaya.ting.android.host.model.earn.e eVar = new com.ximalaya.ting.android.host.model.earn.e();
                            eVar.step1Time = aVar.time;
                            eVar.step1Reward = aVar.award;
                            eVar.step2Time = aVar2.time;
                            eVar.step2Reward = aVar2.award;
                            eVar.step3Time = aVar3.time;
                            eVar.step3Reward = aVar3.award;
                            return eVar;
                        }
                        return null;
                    }
                    return null;
                } catch (Exception unused) {
                    return null;
                }
            }
        });
    }

    public static void getListeneRewardConfig(com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.j> cVar) {
        HashMap map = new HashMap();
        map.put("activtyId", "listenAward");
        baseGetRequest(e.aad().afD() + "/ts-" + System.currentTimeMillis(), map, cVar, new b<com.ximalaya.ting.android.host.model.earn.j>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.170
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iS, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.earn.j success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    return (com.ximalaya.ting.android.host.model.earn.j) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.earn.j.class);
                } catch (Exception unused) {
                    return null;
                }
            }
        });
    }

    public static void getGlobalFloatConfig(com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.j> cVar) {
        HashMap map = new HashMap();
        map.put("activtyId", "listenAward");
        baseGetRequest(e.aad().afD() + "/ts-" + System.currentTimeMillis(), map, cVar, new b<com.ximalaya.ting.android.host.model.earn.j>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.171
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iS, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.earn.j success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    return (com.ximalaya.ting.android.host.model.earn.j) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.earn.j.class);
                } catch (Exception unused) {
                    return null;
                }
            }
        });
    }

    public static void getCoinReward(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.n> cVar) {
        basePostRequest(e.aad().afE() + "/ts-" + System.currentTimeMillis(), map, cVar, new b<com.ximalaya.ting.android.host.model.earn.n>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.172
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iT, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.earn.n success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    return (com.ximalaya.ting.android.host.model.earn.n) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.earn.n.class);
                } catch (Exception unused) {
                    return null;
                }
            }
        });
    }

    public static void getFloatGenerateBall(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.a> cVar) {
        basePostRequest(e.aad().afF() + "/ts-" + System.currentTimeMillis(), map, cVar, new b<com.ximalaya.ting.android.host.model.earn.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.173
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iU, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.earn.a success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    return (com.ximalaya.ting.android.host.model.earn.a) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.earn.a.class);
                } catch (Exception unused) {
                    return null;
                }
            }
        });
    }

    public static void getCoinMultiReward(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.n> cVar) {
        baseGetRequest(e.aad().afG() + "/ts-" + System.currentTimeMillis(), map, cVar, new b<com.ximalaya.ting.android.host.model.earn.n>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.174
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iT, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.earn.n success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    return (com.ximalaya.ting.android.host.model.earn.n) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.earn.n.class);
                } catch (Exception unused) {
                    return null;
                }
            }
        });
    }

    public static void queryTrait(com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.v.f> cVar) {
        baseGetRequest(e.aad().afI(), new HashMap(), cVar, new b<com.ximalaya.ting.android.host.model.v.f>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.175
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iV, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.v.f success(String str) throws Exception {
                com.ximalaya.ting.android.host.model.v.f fVar = (com.ximalaya.ting.android.host.model.v.f) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.v.f.class);
                fVar.setResultStr(str);
                return fVar;
            }
        });
    }

    public static void syncTotalListenTime(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<r> cVar) {
        basePostRequest(e.aad().afH() + "/ts-" + System.currentTimeMillis(), map, cVar, new b<r>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.176
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iW, reason: merged with bridge method [inline-methods] */
            public r success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    return (r) new Gson().fromJson(str, r.class);
                } catch (Exception unused) {
                    return null;
                }
            }
        });
    }

    public static void getTaskCenterAdToken(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        baseGetRequest(e.aad().afJ(), map, cVar, new b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.177
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                try {
                    return new JSONObject(str).getString("id");
                } catch (Exception unused) {
                    return "";
                }
            }
        });
    }

    public static void getTaskCenterAdScore(com.google.gson.n nVar, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.d> cVar) {
        basePostRequestParmasToJson(e.aad().afK(), nVar, cVar, new b<com.ximalaya.ting.android.host.model.earn.d>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.178
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iX, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.earn.d success(String str) throws Exception {
                try {
                    return (com.ximalaya.ting.android.host.model.earn.d) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.earn.d.class);
                } catch (Exception unused) {
                    return null;
                }
            }
        });
    }

    public static void queryActivitySetting(com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.l.b> cVar) {
        HashMap map = new HashMap();
        map.put("activtyId", "indexSegAward");
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, "2");
        baseGetRequest(e.aad().afM(), map, cVar, new b<com.ximalaya.ting.android.host.model.l.b>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.180
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iY, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.l.b success(String str) throws Exception {
                com.ximalaya.ting.android.host.model.l.b bVar = (com.ximalaya.ting.android.host.model.l.b) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.l.b.class);
                if (bVar != null && !l.c(bVar.getGameTimes())) {
                    bVar.getGameTimes();
                }
                return bVar;
            }
        });
    }

    public static void getActivityAward(com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.l.a> cVar) {
        HashMap map = new HashMap();
        map.put("activtyId", "indexSegAward");
        baseGetRequest(e.aad().afL(), map, cVar, new b<com.ximalaya.ting.android.host.model.l.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.181
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: iZ, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.l.a success(String str) throws Exception {
                return (com.ximalaya.ting.android.host.model.l.a) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.l.a.class);
            }
        });
    }

    public static void queryPutInIting(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.setting.a> cVar) {
        baseGetRequest(e.aad().afN(), map, cVar, new b<com.ximalaya.ting.android.host.model.setting.a>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.182
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ja, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.setting.a success(String str) throws Exception {
                JSONObject jSONObjectOptJSONObject;
                try {
                    if (TextUtils.isEmpty(str) || (jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("data")) == null) {
                        return null;
                    }
                    return (com.ximalaya.ting.android.host.model.setting.a) new Gson().fromJson(jSONObjectOptJSONObject.toString(), com.ximalaya.ting.android.host.model.setting.a.class);
                } catch (Exception unused) {
                    return null;
                }
            }
        });
    }

    public static void canShowGuideForYz(com.ximalaya.ting.android.opensdk.b.c<Boolean> cVar) {
        baseGetRequest(e.aad().afP(), null, cVar, new b<Boolean>() { // from class: com.ximalaya.ting.android.host.manager.request.CommonRequestM.183
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public Boolean success(String str) throws Exception {
                if ("1".equals(str)) {
                    return true;
                }
                return false;
            }
        });
    }
}
