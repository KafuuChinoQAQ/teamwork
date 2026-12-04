package com.ximalaya.ting.android.host.xdcs.a;

import android.text.TextUtils;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.opensdk.util.m;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static a instance;
    private volatile String xmAd;
    private volatile String xmAdResource;
    private volatile String xmAdTime;
    private volatile long xmAdTrackId;
    private volatile String xmCategoryId;
    private volatile String xmItem;
    private volatile String xmMedium;
    private volatile String xmPlayResource;
    private volatile String xmRecSrc;
    private volatile String xmRecTrack;
    private Map<String, String> xmResourceMap;
    private volatile String xmSource;
    private volatile String xmTerm;
    private String xmTid;
    private volatile String xmTraffic;

    private a() {
        this.xmResourceMap = new HashMap();
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.xdcs.a.a$a, reason: collision with other inner class name */
    private static class C0265a {
        private static final a instance = new a();

        private C0265a() {
        }
    }

    public static a getInstance() {
        return C0265a.instance;
    }

    public String getXmTid() {
        return this.xmTid;
    }

    public String getXmSource() {
        return this.xmSource;
    }

    public String getXmMedium() {
        return this.xmMedium;
    }

    public String getXmTerm() {
        return this.xmTerm;
    }

    public String getXmItem() {
        return this.xmItem;
    }

    public String getXmCategoryId() {
        return this.xmCategoryId;
    }

    public void setXmCategoryId(String str) {
        this.xmCategoryId = str;
    }

    public void setXmTrafficContent(String str) {
        this.xmTraffic = str;
    }

    public String getXmTrafficContent() {
        return this.xmTraffic;
    }

    public void setXmRecContent(String str, String str2) {
        this.xmRecSrc = str2;
        this.xmRecTrack = str;
    }

    public String getXMRecSrc() {
        return this.xmRecSrc;
    }

    public String getXmRecTrack() {
        return this.xmRecTrack;
    }

    public String getXMLYResource() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(this.xmSource)) {
            str = "";
        } else {
            str = "xm_source:" + this.xmSource;
        }
        sb.append(str);
        if (TextUtils.isEmpty(this.xmMedium)) {
            str2 = "";
        } else {
            str2 = "&xm_medium:" + this.xmMedium;
        }
        sb.append(str2);
        if (TextUtils.isEmpty(this.xmItem)) {
            str3 = "";
        } else {
            str3 = "&xm_item:" + this.xmItem;
        }
        sb.append(str3);
        if (TextUtils.isEmpty(this.xmTerm)) {
            str4 = "";
        } else {
            str4 = "&xm_term:" + this.xmTerm;
        }
        sb.append(str4);
        if (TextUtils.isEmpty(this.xmCategoryId)) {
            str5 = "";
        } else {
            str5 = "&xm_categoryId:" + this.xmCategoryId;
        }
        sb.append(str5);
        if (TextUtils.isEmpty(this.xmRecTrack)) {
            str6 = "";
        } else {
            str6 = "&rec_track:" + this.xmRecTrack;
        }
        sb.append(str6);
        if (TextUtils.isEmpty(this.xmRecSrc)) {
            str7 = "";
        } else {
            str7 = "&rec_src:" + this.xmRecSrc;
        }
        sb.append(str7);
        return sb.toString();
    }

    public void setXmPlayResource() {
        this.xmPlayResource = getXMLYResource();
        this.xmResourceMap.clear();
        this.xmResourceMap.put("tid", this.xmTid);
        m.fr(MainApplication.getMyApplicationContext()).av("xm_play_resource", this.xmPlayResource);
        com.ximalaya.ting.android.opensdk.player.a.eS(MainApplication.getMyApplicationContext()).lc(this.xmPlayResource);
        com.ximalaya.ting.android.opensdk.player.a.eS(MainApplication.getMyApplicationContext()).M(this.xmResourceMap);
    }

    public void setXmPlayResourceForPlayBar() {
        this.xmResourceMap.clear();
        if (TextUtils.isEmpty(this.xmPlayResource)) {
            this.xmPlayResource = m.fr(MainApplication.getMyApplicationContext()).getString("xm_play_resource");
        }
        this.xmResourceMap.put("tid", this.xmTid);
        com.ximalaya.ting.android.opensdk.player.a.eS(MainApplication.getMyApplicationContext()).lc(this.xmPlayResource);
        com.ximalaya.ting.android.opensdk.player.a.eS(MainApplication.getMyApplicationContext()).M(this.xmResourceMap);
    }

    public void setXmPlayResource(String str) {
        this.xmPlayResource = str;
    }

    public void setXmTid(String str) {
        this.xmTid = str;
    }

    @Deprecated
    public void setXmContent(long j, String str, String str2, String str3) {
        this.xmSource = str;
        this.xmMedium = str2;
        this.xmTerm = str3;
        this.xmRecTrack = null;
        this.xmRecSrc = null;
        this.xmCategoryId = null;
    }

    public void setXmContent(String str, String str2, String str3) {
        this.xmSource = str;
        this.xmMedium = str2;
        this.xmTerm = str3;
        this.xmItem = null;
        this.xmRecTrack = null;
        this.xmRecSrc = null;
        this.xmCategoryId = null;
    }

    public void setXmContent(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.xmSource = str;
        this.xmMedium = str2;
        this.xmTerm = str3;
        this.xmRecTrack = str4;
        this.xmRecSrc = str5;
        this.xmItem = str6;
        this.xmCategoryId = str7;
    }

    public void setXmContent(String str, String str2, String str3, String str4) {
        this.xmSource = str;
        this.xmMedium = str2;
        this.xmItem = str3;
        this.xmTerm = str4;
        this.xmRecTrack = null;
        this.xmRecSrc = null;
        this.xmCategoryId = null;
    }

    public void setXmContentWithIntercept(String str, String str2, String str3, String... strArr) {
        if (strArr != null && strArr.length > 0) {
            for (String str4 : strArr) {
                if (!TextUtils.isEmpty(str4) && TextUtils.equals(str4, this.xmSource)) {
                    return;
                }
            }
        }
        this.xmSource = str;
        this.xmMedium = str2;
        this.xmTerm = str3;
        this.xmRecTrack = null;
        this.xmRecSrc = null;
        this.xmCategoryId = null;
    }

    public void setXmAdContent(String str, long j) {
        this.xmAd = str;
        this.xmAdTime = String.valueOf(j);
        this.xmAdTrackId = 0L;
    }

    public void setXmAdContent(long j, long j2, long j3) {
        this.xmAd = String.valueOf(j);
        this.xmAdTime = String.valueOf(j2);
        this.xmAdTrackId = j3;
    }

    public void setXmAdResource() {
        this.xmAdResource = getXMLYResource();
    }

    public boolean isResourceMatch() {
        return TextUtils.equals(this.xmAdResource, getXMLYResource());
    }

    public String getXMAdContent() {
        if (TextUtils.isEmpty(this.xmAd)) {
            return "";
        }
        return "xm_ad:" + this.xmAd + "&xm_adTime:" + System.currentTimeMillis();
    }

    public String getXmAdId() {
        return this.xmAd;
    }

    public long getXmAdTrackId() {
        return this.xmAdTrackId;
    }

    public String getXmResourceCookie() {
        String str = null;
        if (TextUtils.isEmpty(getXMLYResource())) {
            return null;
        }
        try {
            str = "x_xmly_resource=" + URLEncoder.encode(getXMLYResource());
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!TextUtils.isEmpty(this.xmTid)) {
            try {
                str = str + ";x_xmly_tid=" + URLEncoder.encode(this.xmTid);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        try {
            return str + ";x_xmly_ts=" + URLEncoder.encode(System.currentTimeMillis() + "") + ";";
        } catch (Exception e3) {
            e3.printStackTrace();
            return str;
        }
    }

    public String getXMAdResourceCookie() {
        if (!isResourceMatch() || TextUtils.isEmpty(getXMAdContent())) {
            return null;
        }
        return "x_xmly_content=" + URLEncoder.encode(getXMAdContent());
    }

    public void setXmItem(String str) {
        this.xmItem = str;
    }

    public String getXmPlayResourceCookie() {
        if (TextUtils.isEmpty(this.xmPlayResource)) {
            return null;
        }
        try {
            return "x_xmly_play_resource=" + URLEncoder.encode(this.xmPlayResource);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getPlayOffLineXmPlayResourceCookie() {
        if (TextUtils.isEmpty(this.xmPlayResource)) {
            return null;
        }
        return this.xmPlayResource;
    }

    public void clearXMLYResource() {
        this.xmSource = null;
        this.xmMedium = null;
        this.xmTerm = null;
        this.xmCategoryId = null;
        this.xmCategoryId = null;
        this.xmRecSrc = null;
        this.xmRecTrack = null;
    }

    public void clear() {
        this.xmTid = null;
        this.xmSource = null;
        this.xmMedium = null;
        this.xmTerm = null;
        this.xmCategoryId = null;
        this.xmAd = null;
        this.xmAdTime = null;
        this.xmAdResource = null;
        this.xmPlayResource = null;
        this.xmRecSrc = null;
        this.xmRecTrack = null;
        this.xmTraffic = null;
        this.xmAdTrackId = 0L;
    }
}
