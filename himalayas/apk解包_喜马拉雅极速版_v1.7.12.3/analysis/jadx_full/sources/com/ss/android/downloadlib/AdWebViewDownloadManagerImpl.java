package com.ss.android.downloadlib;

import android.content.SharedPreferences;
import android.support.annotation.Keep;
import android.text.TextUtils;
import com.ss.android.downloadlib.a.k;
import com.ss.android.downloadlib.d.h;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AdWebViewDownloadManagerImpl implements com.ss.android.a.a.b.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f3147a = "AdWebViewDownloadManagerImpl";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SharedPreferences f3148b = k.a().getSharedPreferences("sp_webview_ad_download_info", 0);
    private a<Long, WebViewDownloadInfo> bcj = Cr();
    private g bck = g.bp(k.a());
    private final Map<String, JSONObject> e;

    @Override // com.ss.android.a.a.b.a.a
    public void a(com.ss.android.a.a.b.c cVar, com.ss.android.a.a.b.a aVar, com.ss.android.a.a.b.b bVar) {
    }

    @Override // com.ss.android.a.a.b.a.a
    public void a(com.ss.android.socialbase.downloader.f.c cVar) {
    }

    @Override // com.ss.android.a.a.b.a.a
    public void a(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar, String str) {
    }

    @Override // com.ss.android.a.a.b.a.a
    public void b(com.ss.android.socialbase.downloader.f.c cVar, String str) {
    }

    private static class a<K, T> extends LinkedHashMap<K, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f3149a;

        public a(int i, int i2) {
            super(i2, 0.75f, true);
            this.f3149a = i;
            if (i <= 0) {
                throw new IllegalArgumentException("maxSize <= 0");
            }
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<K, T> entry) {
            return size() > this.f3149a;
        }
    }

    private AdWebViewDownloadManagerImpl() {
        this.bck.a(this);
        this.e = new HashMap();
    }

    private void b(long j, String str) {
        if (this.bcj.containsKey(Long.valueOf(j))) {
            WebViewDownloadInfo webViewDownloadInfo = this.bcj.get(Long.valueOf(j));
            if (webViewDownloadInfo != null) {
                webViewDownloadInfo.mPackageName = str;
            }
            this.bcj.put(Long.valueOf(j), webViewDownloadInfo);
            a(this.bcj);
        }
    }

    @Override // com.ss.android.a.a.b.a.a
    public void a(com.ss.android.socialbase.downloader.f.c cVar, String str) {
        long jD;
        String strY = cVar.y();
        if (TextUtils.isEmpty(strY)) {
            return;
        }
        try {
            jD = h.d(new JSONObject(strY), "extra");
        } catch (JSONException e) {
            e.printStackTrace();
            jD = 0;
        }
        if (this.bcj.containsKey(Long.valueOf(jD))) {
            b(jD, str);
        }
    }

    @Keep
    static class WebViewDownloadInfo {
        long mAdId;
        String mAppName;
        String mDownloadUrl;
        long mExtValue;
        String mMimeType;
        String mPackageName;
        String mUserAgent;

        WebViewDownloadInfo(long j, long j2, String str, String str2, String str3, String str4, String str5) {
            this.mAdId = j;
            this.mExtValue = j2;
            this.mAppName = str;
            this.mDownloadUrl = str2;
            this.mPackageName = str3;
            this.mMimeType = str4;
            this.mUserAgent = str5;
        }

        static JSONObject toJson(WebViewDownloadInfo webViewDownloadInfo) {
            if (webViewDownloadInfo == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(com.ximalaya.ting.android.host.xdcs.a.b.adId, webViewDownloadInfo.mAdId);
                jSONObject.put("extValue", webViewDownloadInfo.mExtValue);
                jSONObject.put("appName", webViewDownloadInfo.mAppName);
                jSONObject.put("downloadUrl", webViewDownloadInfo.mDownloadUrl);
                jSONObject.put("packageName", webViewDownloadInfo.mPackageName);
                jSONObject.put("mimeType", webViewDownloadInfo.mMimeType);
                jSONObject.put("userAgent", webViewDownloadInfo.mUserAgent);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return jSONObject;
        }

        static WebViewDownloadInfo fromJson(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            try {
                return new WebViewDownloadInfo(h.d(jSONObject, com.ximalaya.ting.android.host.xdcs.a.b.adId), h.d(jSONObject, com.ximalaya.ting.android.host.xdcs.a.b.adId), jSONObject.optString("appName"), jSONObject.optString("downloadUrl"), jSONObject.optString("packageName"), jSONObject.optString("mimeType"), jSONObject.optString("userAgent"));
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        static com.ss.android.a.a.b.c createDownloadModel(String str, WebViewDownloadInfo webViewDownloadInfo) {
            HashMap map;
            if (TextUtils.isEmpty(webViewDownloadInfo.mUserAgent)) {
                map = null;
            } else {
                map = new HashMap();
                map.put("User-Agent", webViewDownloadInfo.mUserAgent);
            }
            return new com.ss.android.b.a.a.c.a().Q(webViewDownloadInfo.mAdId).R(webViewDownloadInfo.mExtValue).dF(str).dI(webViewDownloadInfo.mDownloadUrl).dG(webViewDownloadInfo.mPackageName).dK(webViewDownloadInfo.mAppName).dL(webViewDownloadInfo.mMimeType).p(map).Cq();
        }

        static com.ss.android.a.a.b.a createDownloadController() {
            return new com.ss.android.b.a.a.a.C0124a().gu(0).gv(0).bz(true).bA(k.h().optInt("download_manage_enable") == 1).bB(false).bC(false).Co();
        }

        static com.ss.android.a.a.b.b createDownloadEventConfigure() {
            return new com.ss.android.b.a.a.b.a().dn("landing_h5_download_ad_button").m3do("landing_h5_download_ad_button").dx("click_start_detail").dy("click_pause_detail").dz("click_continue_detail").dA("click_install_detail").dB("click_open_detail").dD("storage_deny_detail").gw(1).bD(false).bE(true).bG(false).Cp();
        }
    }

    private a<Long, WebViewDownloadInfo> Cr() {
        a<Long, WebViewDownloadInfo> aVar = new a<>(8, 8);
        try {
            JSONObject jSONObject = new JSONObject(this.f3148b.getString("key_download_info_list", ""));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                WebViewDownloadInfo webViewDownloadInfoFromJson = WebViewDownloadInfo.fromJson(jSONObject.optJSONObject(next));
                if (webViewDownloadInfoFromJson != null) {
                    aVar.put(Long.valueOf(next), webViewDownloadInfoFromJson);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return aVar;
    }

    private void a(Map<Long, WebViewDownloadInfo> map) {
        if (map != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                for (Map.Entry<Long, WebViewDownloadInfo> entry : map.entrySet()) {
                    jSONObject.put(String.valueOf(entry.getKey()), WebViewDownloadInfo.toJson(entry.getValue()));
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            this.f3148b.edit().putString("key_download_info_list", jSONObject.toString()).apply();
        }
    }
}
