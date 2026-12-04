package com.ximalaya.ting.android.host.model.q;

import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.opensdk.model.advertis.AdShareDataForOpenSDK;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.ximalaya.ting.android.opensdk.model.a.a {
    public static final int TYPE_AD = 10;
    private int activityId;
    private String adMark;
    private String adName;
    private int adtype;
    private List<String> clickTokens;
    private List<String> clickUrls;
    private boolean isAd;
    private int isInternal;
    private boolean isLandScape;
    private boolean isShareFlag;
    private long liveId;
    private int openlinkType;
    private String realLink;
    private String recSrc;
    private String recTrack;
    private long responseId;
    private long roomId;
    private AdShareDataForOpenSDK shareData;
    private List<String> showTokens;
    private List<String> showUrls;
    private int specialId;
    private int subType;
    private List<String> thirdClickStatUrls;
    private List<String> thirdShowStatUrls;
    private String thirdStatUrl;

    public a() {
    }

    public a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            setBannerId(jSONObject.optLong("id"));
            setBannerShortTitle(jSONObject.optString("shortTitle"));
            setBannerTitle(jSONObject.optString("longTitle"));
            if (jSONObject.has("pic")) {
                setBannerUrl(jSONObject.optString("pic"));
            } else {
                setBannerUrl(jSONObject.optString("banner_url"));
            }
            setBannerContentType(jSONObject.optInt("type"));
            setBannerRedirectUrl(jSONObject.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL));
            this.activityId = jSONObject.optInt("activityId");
            this.liveId = jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.LIVE_ID);
            this.roomId = jSONObject.optLong("roomId");
            setCanShare(jSONObject.optBoolean("isShare"));
            setExternalUrl(jSONObject.optBoolean("is_External_url"));
            setAlbumId(jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID));
            setTrackId(jSONObject.optInt(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID));
            setSubType(jSONObject.optInt("subType"));
            setSpecialId(jSONObject.optInt("specialId"));
            setThirdStatUrl(jSONObject.optString("third_url"));
            setBannerUid(jSONObject.optInt(Oauth2AccessToken.KEY_UID));
            setOpenlinkType(jSONObject.optInt("openlinkTyp"));
            if (jSONObject.has("shareData")) {
                setShareData(new AdShareDataForOpenSDK(jSONObject.optString("shareData")));
            }
            setShareFlag(jSONObject.optBoolean("isShareFlag", false));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("thirdShowStatUrls");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i));
                }
                setThirdShowStatUrls(arrayList);
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("thirdClickStatUrls");
            if (jSONArrayOptJSONArray2 != null) {
                ArrayList arrayList2 = new ArrayList();
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    arrayList2.add(jSONArrayOptJSONArray2.optString(i2));
                }
                setThirdClickStatUrls(arrayList2);
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("showTokens");
            if (jSONArrayOptJSONArray3 != null) {
                ArrayList arrayList3 = new ArrayList();
                int length3 = jSONArrayOptJSONArray3.length();
                for (int i3 = 0; i3 < length3; i3++) {
                    arrayList3.add(jSONArrayOptJSONArray3.optString(i3));
                }
                setShowTokens(arrayList3);
            }
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("clickTokens");
            if (jSONArrayOptJSONArray4 != null) {
                ArrayList arrayList4 = new ArrayList();
                int length4 = jSONArrayOptJSONArray4.length();
                for (int i4 = 0; i4 < length4; i4++) {
                    arrayList4.add(jSONArrayOptJSONArray4.optString(i4));
                }
                setClickTokens(arrayList4);
            }
            setRealLink(jSONObject.optString("realLink"));
            setRecSrc(jSONObject.optString("recSrc"));
            setRecTrack(jSONObject.optString("recTrack"));
            setResponseId(jSONObject.optLong("responseId"));
            setAdMark(jSONObject.optString("adMark"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public a(a aVar) {
        setBannerId(aVar.getBannerId());
        setBannerTitle(aVar.getBannerTitle());
        setBannerShortTitle(aVar.getBannerShortTitle());
        setBannerUrl(aVar.getBannerUrl());
        setBannerRedirectUrl(aVar.getBannerRedirectUrl());
        setCanShare(aVar.isCanShare());
        setBannerContentType(aVar.getBannerContentType());
        setBannerUid(aVar.getBannerUid());
        setTrackId(aVar.getTrackId());
        setColumnId(aVar.getColumnId());
        setColumnContentType(aVar.getColumnContentType());
        setAlbumId(aVar.getAlbumId());
        setThirdPartyUrl(aVar.getThirdPartyUrl());
        setExternalUrl(aVar.isExternalUrl());
        this.activityId = aVar.activityId;
        this.specialId = aVar.specialId;
        this.liveId = aVar.liveId;
        this.subType = aVar.subType;
        this.thirdStatUrl = aVar.thirdStatUrl;
        this.shareData = aVar.shareData;
        this.isShareFlag = aVar.isShareFlag;
        this.adtype = aVar.adtype;
        this.clickUrls = aVar.clickUrls;
        this.showUrls = aVar.showUrls;
        this.openlinkType = aVar.openlinkType;
        this.isAd = aVar.isAd;
        this.adName = aVar.adName;
        this.thirdShowStatUrls = aVar.thirdShowStatUrls;
        this.thirdClickStatUrls = aVar.thirdClickStatUrls;
        this.showTokens = aVar.showTokens;
        this.clickTokens = aVar.clickTokens;
        this.realLink = aVar.getRealLink();
        this.recSrc = aVar.getRecSrc();
        this.recTrack = aVar.getRecTrack();
        this.responseId = aVar.getResponseId();
        this.adMark = aVar.getAdMark();
        this.isInternal = aVar.isInternal;
    }

    public static a thirdAd2BannerM(Advertis advertis, String str) {
        a aVar = new a();
        aVar.setBannerId(advertis.getAdid());
        aVar.setBannerShortTitle(advertis.getName());
        aVar.setBannerTitle(advertis.getName());
        aVar.setBannerUrl(advertis.getImageUrl());
        aVar.setBannerContentType(10);
        aVar.setClickUrls(advertis.getClickUrls());
        aVar.setShowUrls(advertis.getShowUrls());
        aVar.setAdtype(advertis.getAdtype());
        aVar.setBannerRedirectUrl(advertis.getLinkUrl());
        aVar.setThirdPartyUrl(advertis.getThirdStatUrl());
        aVar.setThirdStatUrl(advertis.getThirdStatUrl());
        aVar.setShareFlag(advertis.isShareFlag());
        aVar.setShareData(advertis.getShareData());
        aVar.setOpenlinkType(advertis.getOpenlinkType());
        aVar.setAd(true);
        aVar.setAdName(str);
        aVar.setBannerTitle(advertis.getName());
        aVar.setThirdShowStatUrls(advertis.getThirdShowStatUrls());
        aVar.setThirdClickStatUrls(advertis.getThirdClickStatUrls());
        aVar.setClickTokens(advertis.getClickTokens());
        aVar.setShowTokens(advertis.getShowTokens());
        aVar.setRealLink(advertis.getRealLink());
        aVar.setRecSrc(advertis.getRecSrc());
        aVar.setRecTrack(advertis.getRecTrack());
        aVar.setResponseId(advertis.getResponseId());
        aVar.setAdMark(advertis.getAdMark());
        aVar.setIsInternal(advertis.getIsInternal());
        aVar.setLandScape(advertis.isLandScape());
        return aVar;
    }

    public String getRecSrc() {
        return this.recSrc;
    }

    public void setRecSrc(String str) {
        this.recSrc = str;
    }

    public String getRecTrack() {
        return this.recTrack;
    }

    public void setRecTrack(String str) {
        this.recTrack = str;
    }

    public List<String> getShowUrls() {
        return this.showUrls;
    }

    public void setShowUrls(List<String> list) {
        this.showUrls = list;
    }

    public List<String> getClickUrls() {
        return this.clickUrls;
    }

    public void setClickUrls(List<String> list) {
        this.clickUrls = list;
    }

    public List<String> getThirdShowStatUrls() {
        return this.thirdShowStatUrls;
    }

    public void setThirdShowStatUrls(List<String> list) {
        this.thirdShowStatUrls = list;
    }

    public List<String> getThirdClickStatUrls() {
        return this.thirdClickStatUrls;
    }

    public void setThirdClickStatUrls(List<String> list) {
        this.thirdClickStatUrls = list;
    }

    public long getRoomId() {
        return this.roomId;
    }

    public void setRoomId(long j) {
        this.roomId = j;
    }

    public int getAdtype() {
        return this.adtype;
    }

    public void setAdtype(int i) {
        this.adtype = i;
    }

    public int getActivityId() {
        return this.activityId;
    }

    public void setActivityId(int i) {
        this.activityId = i;
    }

    public long getLiveId() {
        return this.liveId;
    }

    public void setLiveId(long j) {
        this.liveId = j;
    }

    public int getSubType() {
        return this.subType;
    }

    public void setSubType(int i) {
        this.subType = i;
    }

    public int getSpecialId() {
        return this.specialId;
    }

    public void setSpecialId(int i) {
        this.specialId = i;
    }

    public String getThirdStatUrl() {
        return this.thirdStatUrl;
    }

    public void setThirdStatUrl(String str) {
        this.thirdStatUrl = str;
    }

    public AdShareDataForOpenSDK getShareData() {
        return this.shareData;
    }

    public void setShareData(AdShareDataForOpenSDK adShareDataForOpenSDK) {
        this.shareData = adShareDataForOpenSDK;
    }

    public int getOpenlinkType() {
        return this.openlinkType;
    }

    public void setOpenlinkType(int i) {
        this.openlinkType = i;
    }

    public boolean isAd() {
        return this.isAd;
    }

    public void setAd(boolean z) {
        this.isAd = z;
    }

    public String getAdName() {
        return this.adName;
    }

    public void setAdName(String str) {
        this.adName = str;
    }

    public boolean isShareFlag() {
        return this.isShareFlag;
    }

    public void setShareFlag(boolean z) {
        this.isShareFlag = z;
    }

    public List<String> getShowTokens() {
        return this.showTokens;
    }

    public void setShowTokens(List<String> list) {
        this.showTokens = list;
    }

    public List<String> getClickTokens() {
        return this.clickTokens;
    }

    public void setClickTokens(List<String> list) {
        this.clickTokens = list;
    }

    public String getRealLink() {
        return this.realLink;
    }

    public void setRealLink(String str) {
        this.realLink = str;
    }

    public long getResponseId() {
        return this.responseId;
    }

    public void setResponseId(long j) {
        this.responseId = j;
    }

    public String getAdMark() {
        return this.adMark;
    }

    public void setAdMark(String str) {
        this.adMark = str;
    }

    public int getIsInternal() {
        return this.isInternal;
    }

    public void setIsInternal(int i) {
        this.isInternal = i;
    }

    public boolean isLandScape() {
        return this.isLandScape;
    }

    public void setLandScape(boolean z) {
        this.isLandScape = z;
    }
}
