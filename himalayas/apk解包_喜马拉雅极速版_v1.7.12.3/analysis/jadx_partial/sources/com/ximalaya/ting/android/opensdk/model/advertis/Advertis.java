package com.ximalaya.ting.android.opensdk.model.advertis;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import com.coloros.mcssdk.mode.Message;
import com.google.gson.Gson;
import com.google.gson.a.c;
import com.google.gson.c.a;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.host.xdcs.a.b;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Advertis implements Parcelable {
    public static final int AD_SOURCE_ALI = 3;
    public static final int AD_SOURCE_ALI_NEW = 7;
    public static final int AD_SOURCE_BAIDU = 1;
    public static final int AD_SOURCE_CSJ = 10014;
    public static final int AD_SOURCE_GDT = 4;
    public static final int AD_SOURCE_GDT_WELCOME_SCREEN = 8;
    public static final int AD_SOURCE_GOOGLE = 2;
    public static final int AD_SOURCE_INMOBI = 5;
    public static final int AD_SOURCE_MAD = 6;
    public static final int AD_SOURCE_XIMALAYA = 0;
    public static final int CLICK_TYPE_CANNOT_CLICK = 2;
    public static final int CLICK_TYPE_CAN_CLICK = 1;
    public static final String DROP_DOWNLOAD_TITLE = "drop_down_title";
    public static final String DROP_DOWN_PIC = "drop_down_pic";
    public static final String FIELD_DURING_PLAY = "duringPlay";
    public static final int IMG_SHOW_TYPE_BACKGROUD_TYPE = 19;
    public static final int IMG_SHOW_TYPE_BOTTOM_LARGE_IMG = 16;
    public static final int IMG_SHOW_TYPE_BOTTOM_OPEN = 15;
    public static final int IMG_SHOW_TYPE_BOTTOM_RESIDENT = 14;
    public static final int IMG_SHOW_TYPE_BOTTOM_ROWTYPE = 18;
    public static final int IMG_SHOW_TYPE_BOTTOM_THIRD_SMALL_IMG = 17;
    public static final int IMG_SHOW_TYPE_CABINET_TYPE = 20;
    public static final int IMG_SHOW_TYPE_CSJ_FULL_SCREEN = 55;
    public static final int IMG_SHOW_TYPE_CSJ_RECOMMEND_BIG = 37;
    public static final int IMG_SHOW_TYPE_CSJ_RECOMMEND_SMALL = 7;
    public static final int IMG_SHOW_TYPE_DROP_DOWN_H5 = 27;
    public static final int IMG_SHOW_TYPE_DROP_DOWN_SECOND_TYPE = 23;
    public static final int IMG_SHOW_TYPE_DROP_DOWN_STATIC_IMG = 26;
    public static final int IMG_SHOW_TYPE_DROP_DOWN_TYPE = 22;
    public static final int IMG_SHOW_TYPE_GIF_FULL = 5;
    public static final int IMG_SHOW_TYPE_GIF_NORMAL = 6;
    public static final int IMG_SHOW_TYPE_IMG_FULL = 34;
    public static final int IMG_SHOW_TYPE_MIDDLE_DOWN = 13;
    public static final int IMG_SHOW_TYPE_MIDDLE_UP = 12;
    public static final int IMG_SHOW_TYPE_TITLE = 8;
    public static final int IMG_SHOW_TYPE_TOUCH_AND_BOTTOM_TYPE = 21;
    public static final int IMG_SHOW_TYPE_VODIE_FULL = 9;
    public static final int IMG_SHOW_TYPE_VODIE_NORMAL = 10;
    public static final int IMG_SHOW_TYPE_WELCOME_FLOAT_LAYER = 25;
    public static final int INTERACTIVE_TYPE_COUPON = 2;
    public static final int INTERACTIVE_TYPE_CUSTOMIZE = 5;
    public static final int INTERACTIVE_TYPE_PASSWORD = 4;
    public static final int INTERACTIVE_TYPE_REDEMPTION = 3;
    public static final String IS_DISPLAYED_IN_SCREEN = "isDisplayedInScreen";
    public static final int LINK_TYPE_FILE = 2;
    public static final int LINK_TYPE_NONE = 0;
    public static final int LINK_TYPE_WEB = 1;
    public static final String PLAYFRAGMENT_AD_DOWN = "playDown";
    public static final String PLAYFRAGMENT_AD_LEFT = "playLeft";
    public static final String PLAYFRAGMENT_AD_RIGHT = "playRight";
    public static final String PLAYFRAGMENT_AD_TEXTAREA = "textArea";
    public static final int SHOW_TYPE_GIF = 1;
    public static final int SHOW_TYPE_STATIC = 0;
    public static final int SHOW_TYPE_VIDEO = 2;
    public static final int TYPE_ANCHOR_CENTER_INSERT = 14;
    public static final int TYPE_ANCHOR_INTERACTIVE = 13;
    public static final int TYPE_DANMU = 1;
    public static final int TYPE_DRAG = 4;
    public static final int TYPE_DROP = 7;
    public static final int TYPE_DROP_AND_DANMU = 8;
    public static final int TYPE_FLY_FLOWER = 6;
    public static final int TYPE_GIF = 9;
    public static final int TYPE_GIF_AND_DANMU = 10;
    public static final int TYPE_INTERACTIVE_ALL = 9;
    public static final int TYPE_INTERACTIVE_CLICK = 1;
    public static final int TYPE_INTERACTIVE_YAOYIYAO = 0;
    public static final int TYPE_LARGE_AND_DANMU = 5;
    public static final int TYPE_NEW_VERSION_PAOPAO = 15;
    public static final int TYPE_NORMAL = 3;
    public static final int TYPE_NORMAL_AND_DANMU = 1003;
    public static final int TYPE_OLD = 0;
    public static final int TYPE_ONLY_SOUND = 12;
    public static final int TYPE_VIDEO = 11;
    public static final int TYPE_VIDEO_AND_DANMU = 1011;
    public static final int TYPE_YAOYIYAO = 2;
    private List<String> LoadedUrls;
    private String adBucketIds;
    private String adMark;
    private String adProvider;
    private long adSoundTime;

    @c(value = "adid", zk = {b.adId})
    private int adid;
    private String adpr;

    @c(value = "adtype", zk = {"adType"})
    private int adtype;
    private AnchorTimeRange anchorTimeRange;
    private String apkUrl;
    private Map<String, String> appendedCovers;
    private String bgCover;
    private String bucketIds;
    private String clickTitle;
    private List<String> clickTokens;
    private int clickType;
    private List<String> clickUrls;
    private boolean clickable;
    private boolean closable;
    private int cmpType;
    private String colorValue;
    private int countDown;
    private CouponInfo couponInfo;
    private String description;
    private String dpRealLink;
    private boolean duringPlay;
    private String dynamicCover;
    private String dynamicImage;
    private long endAt;
    private String floatingLayerGuideCopy;
    private boolean hasCountDownFinished;
    private String iconStyle;

    @c(value = "image", zk = {"cover"})
    private String imageUrl;
    private int interactiveType;
    private boolean isAutoNotifyInstall;
    private boolean isEffective;
    private int isInternal;
    private boolean isLandScape;

    @c(value = "isShareFlag", zk = {"shareFlag"})
    private boolean isShareFlag;
    private boolean isTrueExposure;
    private boolean isWordOfMouth;
    private String jumpType;
    private int linkType;

    @c("link")
    private String linkUrl;
    private int loadingShowTime;

    @c("logo")
    private String logoUrl;
    private List<String> morePics;

    @c(value = "name", zk = {"content"})
    private String name;
    private String newIconName;
    private int openlinkType;
    private int planId;
    private String popupId;
    private int position;
    private int positionId;
    private int quantity;
    private long radioId;
    private String realLink;
    private String recSrc;
    private String recTrack;
    private long responseId;
    private long scheduleId;
    private String scheme;
    private AdShareDataForOpenSDK shareData;
    private int showTime;
    private List<String> showTokens;
    private List<String> showUrls;
    private int showstyle;
    private int soundType;
    private String soundUrl;
    private long startAt;
    private String subCover;
    private String subName;
    private String tempToken;
    private List<String> thirdClickStatUrls;
    private List<String> thirdShowStatUrls;
    private String thirdStatUrl;
    private long trackId;
    private String videoCover;
    private int volume;
    private boolean xmul;
    public static final Type TYPE = new a<Advertis>() { // from class: com.ximalaya.ting.android.opensdk.model.advertis.Advertis.1
    }.getType();
    public static final Parcelable.Creator<Advertis> CREATOR = new Parcelable.Creator<Advertis>() { // from class: com.ximalaya.ting.android.opensdk.model.advertis.Advertis.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Advertis[] newArray(int i) {
            return new Advertis[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Advertis createFromParcel(Parcel parcel) {
            Advertis advertis = new Advertis();
            advertis.readFromParcel(parcel);
            return advertis;
        }
    };
    public static Set<String> thirdHostList = new HashSet();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getRecSrc() {
        String str = this.recSrc;
        return str == null ? "" : str;
    }

    public void setRecSrc(String str) {
        this.recSrc = str;
    }

    public String getRecTrack() {
        String str = this.recTrack;
        return str == null ? "" : str;
    }

    public void setRecTrack(String str) {
        this.recTrack = str;
    }

    public int getShowTime() {
        return this.showTime;
    }

    public void setShowTime(int i) {
        this.showTime = i;
    }

    public boolean isHasCountDownFinished() {
        return this.hasCountDownFinished;
    }

    public void setHasCountDownFinished(boolean z) {
        this.hasCountDownFinished = z;
    }

    public boolean getIsAutoNotifyInstall() {
        return this.isAutoNotifyInstall;
    }

    public void setIsAutoNotifyInstall(boolean z) {
        this.isAutoNotifyInstall = z;
    }

    public int getAdid() {
        return this.adid;
    }

    public void setAdid(int i) {
        this.adid = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getClickType() {
        return this.clickType;
    }

    public void setClickType(int i) {
        this.clickType = i;
    }

    public String getLinkUrl() {
        return this.linkUrl;
    }

    public void setLinkUrl(String str) {
        this.linkUrl = str;
    }

    public String getImageUrl() {
        return checkAdSourceIsThirdPath(this.imageUrl);
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public String getLogoUrl() {
        return checkAdSourceIsThirdPath(this.logoUrl);
    }

    public void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public String getSoundUrl() {
        return checkAdSourceIsThirdPath(this.soundUrl);
    }

    public void setSoundUrl(String str) {
        this.soundUrl = str;
    }

    public String getThirdStatUrl() {
        return this.thirdStatUrl;
    }

    public void setThirdStatUrl(String str) {
        this.thirdStatUrl = str;
    }

    public boolean isAutoNotifyInstall() {
        return this.isAutoNotifyInstall;
    }

    public void setAutoNotifyInstall(boolean z) {
        this.isAutoNotifyInstall = z;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public int getLoadingShowTime() {
        return this.loadingShowTime;
    }

    public void setLoadingShowTime(int i) {
        this.loadingShowTime = i;
    }

    public int getOpenlinkType() {
        return this.openlinkType;
    }

    public void setOpenlinkType(int i) {
        this.openlinkType = i;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public String getScheme() {
        return this.scheme;
    }

    public void setScheme(String str) {
        this.scheme = str;
    }

    public long getStartAt() {
        return this.startAt;
    }

    public void setStartAt(long j) {
        this.startAt = j;
    }

    public long getEndAt() {
        return this.endAt;
    }

    public void setEndAt(long j) {
        this.endAt = j;
    }

    public String getApkUrl() {
        return this.apkUrl;
    }

    public void setApkUrl(String str) {
        this.apkUrl = str;
    }

    public List<String> getClickUrls() {
        return this.clickUrls;
    }

    public void setClickUrls(List<String> list) {
        this.clickUrls = list;
    }

    public List<String> getShowUrls() {
        return this.showUrls;
    }

    public void setShowUrls(List<String> list) {
        this.showUrls = list;
    }

    public List<String> getLoadedUrls() {
        return this.LoadedUrls;
    }

    public void setLoadedUrls(List<String> list) {
        this.LoadedUrls = list;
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

    public String getDynamicCover() {
        return checkAdSourceIsThirdPath(this.dynamicCover);
    }

    public void setDynamicCover(String str) {
        this.dynamicCover = str;
    }

    public String getVideoCover() {
        return checkAdSourceIsThirdPath(this.videoCover);
    }

    public void setVideoCover(String str) {
        this.videoCover = str;
    }

    public String getBgCover() {
        return checkAdSourceIsThirdPath(this.bgCover);
    }

    public void setBgCover(String str) {
        this.bgCover = str;
    }

    public boolean isClosable() {
        return this.closable;
    }

    public void setClosable(boolean z) {
        this.closable = z;
    }

    public String getColorValue() {
        return this.colorValue;
    }

    public void setColorValue(String str) {
        this.colorValue = str;
    }

    public Map<String, String> getAppendedCovers() {
        return this.appendedCovers;
    }

    public String getPopupId() {
        return this.popupId;
    }

    public void setPopupId(String str) {
        this.popupId = str;
    }

    public void setAppendedCovers(Map<String, String> map) {
        this.appendedCovers = map;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.adid);
        parcel.writeString(this.name);
        parcel.writeInt(this.clickType);
        parcel.writeString(this.linkUrl);
        parcel.writeString(this.imageUrl);
        parcel.writeString(this.logoUrl);
        parcel.writeString(this.soundUrl);
        parcel.writeString(this.thirdStatUrl);
        parcel.writeInt(this.interactiveType);
        parcel.writeInt(this.countDown);
        parcel.writeInt(this.quantity);
        parcel.writeInt(this.soundType);
        parcel.writeString(this.iconStyle);
        parcel.writeString(this.jumpType);
        parcel.writeLong(this.trackId);
        parcel.writeParcelable(this.shareData, i);
        parcel.writeInt(this.isShareFlag ? 1 : 0);
        parcel.writeInt(this.duringPlay ? 1 : 0);
        parcel.writeInt(this.adtype);
        parcel.writeInt(this.clickable ? 1 : 0);
        parcel.writeString(this.realLink);
        parcel.writeStringList(this.clickTokens);
        parcel.writeStringList(this.showTokens);
        parcel.writeString(this.recSrc);
        parcel.writeString(this.recTrack);
        parcel.writeLong(this.responseId);
        parcel.writeInt(this.xmul ? 1 : 0);
        parcel.writeLong(this.adSoundTime);
        parcel.writeString(this.adMark);
        parcel.writeString(this.description);
        parcel.writeInt(this.isLandScape ? 1 : 0);
        parcel.writeStringList(this.thirdShowStatUrls);
        parcel.writeStringList(this.thirdClickStatUrls);
        parcel.writeLong(this.radioId);
        parcel.writeLong(this.scheduleId);
        parcel.writeString(this.subCover);
        parcel.writeString(this.subName);
        parcel.writeInt(this.positionId);
        parcel.writeInt(this.isInternal);
        parcel.writeStringList(this.morePics);
        parcel.writeString(this.dynamicImage);
        parcel.writeInt(this.isWordOfMouth ? 1 : 0);
        parcel.writeString(this.adpr);
        parcel.writeString(this.bucketIds);
        parcel.writeInt(this.planId);
        parcel.writeString(this.clickTitle);
        parcel.writeParcelable(this.anchorTimeRange, i);
        parcel.writeParcelable(this.couponInfo, i);
        parcel.writeString(this.adProvider);
        parcel.writeString(this.dpRealLink);
        parcel.writeString(this.newIconName);
        parcel.writeInt(this.isTrueExposure ? 1 : 0);
        parcel.writeString(this.floatingLayerGuideCopy);
        parcel.writeString(this.adBucketIds);
        parcel.writeString(this.popupId);
    }

    public void readFromParcel(Parcel parcel) {
        setAdid(parcel.readInt());
        setName(parcel.readString());
        setClickType(parcel.readInt());
        setLinkUrl(parcel.readString());
        setImageUrl(parcel.readString());
        setLogoUrl(parcel.readString());
        setSoundUrl(parcel.readString());
        setThirdStatUrl(parcel.readString());
        setInteractiveType(parcel.readInt());
        setCountDown(parcel.readInt());
        setQuantity(parcel.readInt());
        setSoundType(parcel.readInt());
        setIconStyle(parcel.readString());
        setJumpType(parcel.readString());
        setTrackId(parcel.readLong());
        setShareData((AdShareDataForOpenSDK) parcel.readParcelable(AdShareDataForOpenSDK.class.getClassLoader()));
        setShareFlag(parcel.readInt() == 1);
        setDuringPlay(parcel.readInt() == 1);
        setAdtype(parcel.readInt());
        setClickable(parcel.readInt() == 1);
        setRealLink(parcel.readString());
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        setClickTokens(arrayList);
        ArrayList arrayList2 = new ArrayList();
        parcel.readStringList(arrayList2);
        setShowTokens(arrayList2);
        setRecSrc(parcel.readString());
        setRecTrack(parcel.readString());
        setResponseId(parcel.readLong());
        setXmul(parcel.readInt() == 1);
        setAdSoundTime(parcel.readLong());
        setAdMark(parcel.readString());
        setDescription(parcel.readString());
        setLandScape(parcel.readInt() == 1);
        ArrayList arrayList3 = new ArrayList();
        parcel.readStringList(arrayList3);
        setThirdShowStatUrls(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        parcel.readStringList(arrayList4);
        setThirdClickStatUrls(arrayList4);
        setRadioId(parcel.readLong());
        setScheduleId(parcel.readLong());
        setSubCover(parcel.readString());
        setSubName(parcel.readString());
        setPositionId(parcel.readInt());
        setIsInternal(parcel.readInt());
        ArrayList arrayList5 = new ArrayList();
        parcel.readStringList(arrayList5);
        setMorePics(arrayList5);
        setDynamicImage(parcel.readString());
        setWordOfMouth(parcel.readInt() == 1);
        setAdpr(parcel.readString());
        setBucketIds(parcel.readString());
        setPlanId(parcel.readInt());
        setClickTitle(parcel.readString());
        setAnchorTimeRange((AnchorTimeRange) parcel.readParcelable(getClass().getClassLoader()));
        setCouponInfo((CouponInfo) parcel.readParcelable(Advertis.class.getClassLoader()));
        setAdProvider(parcel.readString());
        setDpRealLink(parcel.readString());
        setNewIconName(parcel.readString());
        setTrueExposure(parcel.readInt() == 1);
        setFloatingLayerGuideCopy(parcel.readString());
        setAdBucketIds(parcel.readString());
        setPopupId(parcel.readString());
    }

    public String toString() {
        return "Advertis [adid=" + this.adid + ", name=" + this.name + ", clickType=" + this.clickType + ", linkUrl=" + this.linkUrl + ", imageUrl=" + this.imageUrl + ", soundType=" + this.soundType + ", logoUrl=" + this.logoUrl + ", soundUrl=" + this.soundUrl + ", thirdStatUrl=" + this.thirdStatUrl + "]";
    }

    public int getVolume() {
        return this.volume;
    }

    public void setVolume(int i) {
        this.volume = i;
    }

    public int getInteractiveType() {
        return this.interactiveType;
    }

    public void setInteractiveType(int i) {
        this.interactiveType = i;
    }

    public int getCountDown() {
        return this.countDown;
    }

    public void setCountDown(int i) {
        this.countDown = i;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public void setQuantity(int i) {
        this.quantity = i;
    }

    public int getSoundType() {
        return this.soundType;
    }

    public void setSoundType(int i) {
        this.soundType = i;
    }

    public String getIconStyle() {
        return this.iconStyle;
    }

    public void setIconStyle(String str) {
        this.iconStyle = str;
    }

    public String getJumpType() {
        return this.jumpType;
    }

    public void setJumpType(String str) {
        this.jumpType = str;
    }

    public long getTrackId() {
        return this.trackId;
    }

    public void setTrackId(long j) {
        this.trackId = j;
    }

    public AdShareDataForOpenSDK getShareData() {
        return this.shareData;
    }

    public void setShareData(AdShareDataForOpenSDK adShareDataForOpenSDK) {
        this.shareData = adShareDataForOpenSDK;
    }

    public boolean isShareFlag() {
        return this.isShareFlag;
    }

    public void setShareFlag(boolean z) {
        this.isShareFlag = z;
    }

    public boolean isDuringPlay() {
        return this.duringPlay;
    }

    public void setDuringPlay(boolean z) {
        this.duringPlay = z;
    }

    public int getAdtype() {
        return this.adtype;
    }

    public void setAdtype(int i) {
        this.adtype = i;
    }

    public boolean isClickable() {
        return this.clickable;
    }

    public void setClickable(boolean z) {
        this.clickable = z;
    }

    public Advertis() {
        this.isAutoNotifyInstall = true;
        this.isEffective = true;
        this.cmpType = 1;
    }

    public Advertis(Advertis advertis) {
        this.isAutoNotifyInstall = true;
        this.isEffective = true;
        this.cmpType = 1;
        this.adid = advertis.adid;
        this.name = advertis.name;
        this.clickType = advertis.clickType;
        this.linkUrl = advertis.linkUrl;
        this.imageUrl = advertis.imageUrl;
        this.logoUrl = advertis.logoUrl;
        this.soundUrl = advertis.soundUrl;
        this.thirdStatUrl = advertis.thirdStatUrl;
        this.volume = advertis.volume;
        this.interactiveType = advertis.interactiveType;
        this.countDown = advertis.countDown;
        this.quantity = advertis.quantity;
        this.soundType = advertis.soundType;
        this.iconStyle = advertis.iconStyle;
        this.jumpType = advertis.jumpType;
        this.trackId = advertis.trackId;
        this.isAutoNotifyInstall = advertis.isAutoNotifyInstall;
        this.isShareFlag = advertis.isShareFlag;
        this.shareData = advertis.shareData;
        this.duringPlay = advertis.duringPlay;
        this.adtype = advertis.adtype;
        this.clickable = advertis.clickable;
        this.showTime = advertis.showTime;
        this.hasCountDownFinished = advertis.hasCountDownFinished;
        this.clickTokens = advertis.clickTokens;
        this.showTokens = advertis.showTokens;
        this.realLink = advertis.realLink;
        this.recSrc = advertis.recSrc;
        this.recTrack = advertis.recTrack;
        this.adSoundTime = advertis.adSoundTime;
        this.description = advertis.description;
        this.isLandScape = advertis.isLandScape;
        this.radioId = advertis.radioId;
        this.scheduleId = advertis.scheduleId;
        this.subCover = advertis.subCover;
        this.subName = advertis.subName;
        this.positionId = advertis.positionId;
        this.isInternal = advertis.isInternal;
        this.isWordOfMouth = advertis.isWordOfMouth;
        this.dynamicImage = advertis.dynamicImage;
        this.adpr = advertis.adpr;
        this.bucketIds = advertis.bucketIds;
        this.planId = advertis.planId;
        this.clickTitle = advertis.clickTitle;
        this.anchorTimeRange = advertis.anchorTimeRange;
        this.couponInfo = advertis.couponInfo;
        this.adProvider = advertis.adProvider;
        this.dpRealLink = advertis.dpRealLink;
        this.newIconName = advertis.newIconName;
        this.isTrueExposure = advertis.isTrueExposure;
        this.adBucketIds = advertis.adBucketIds;
        this.popupId = advertis.popupId;
    }

    public String getRealLink() {
        return this.realLink;
    }

    public void setRealLink(String str) {
        this.realLink = str;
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

    public String getTempToken() {
        return this.tempToken;
    }

    public void setTempToken(String str) {
        this.tempToken = str;
    }

    public static List<Advertis> getAdvertis(int i, JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (i == 5) {
            return parseAd(jSONObject);
        }
        return i == 6 ? parseMadAd(jSONObject) : arrayList;
    }

    private static List<Advertis> parseMadAd(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(jSONObject.names().optString(0));
            String strOptString = jSONObjectOptJSONObject.optString("imgurl", "");
            String strOptString2 = jSONObjectOptJSONObject.optString("clickurl", "");
            String strOptString3 = jSONObjectOptJSONObject.optString("displaytitle", "");
            String strOptString4 = jSONObjectOptJSONObject.optString("displaytext", "");
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("imgtracking");
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("thclkurl");
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    arrayList3.add(jSONArrayOptJSONArray.optString(i));
                }
            }
            if (jSONArrayOptJSONArray2 != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    arrayList2.add(jSONArrayOptJSONArray2.optString(i2));
                }
            }
            Advertis advertis = new Advertis();
            advertis.setSoundType(6);
            advertis.setClickType(1);
            advertis.setImageUrl(strOptString);
            advertis.setDescription(strOptString4);
            advertis.setRealLink(strOptString2);
            advertis.setName(strOptString3);
            advertis.setClickUrls(arrayList2);
            advertis.setShowUrls(arrayList3);
            arrayList.add(advertis);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    private static List<Advertis> parseAd(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        try {
            if (jSONObject.optInt("ret") == 0) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                Gson gson = new Gson();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    int iOptInt = jSONArrayOptJSONArray.optJSONObject(i).optInt("adtype");
                    long jOptLong = jSONArrayOptJSONArray.optJSONObject(i).optLong("endAt");
                    int iOptInt2 = jSONArrayOptJSONArray.optJSONObject(i).optInt("loadingShowTime");
                    if (iOptInt == 5) {
                        getThirdAdByInmobi(arrayList, jSONArrayOptJSONArray, i, iOptInt, jOptLong, iOptInt2);
                    } else {
                        Advertis thirdAdByXimalaya = getThirdAdByXimalaya(jSONArrayOptJSONArray.getString(i), gson);
                        if (thirdAdByXimalaya != null) {
                            arrayList.add(thirdAdByXimalaya);
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    private static void getThirdAdByInmobi(List<Advertis> list, JSONArray jSONArray, int i, int i2, long j, int i3) throws JSONException {
        long j2 = jSONArray.getJSONObject(i).getInt(b.adId);
        JSONArray jSONArrayOptJSONArray = jSONArray.optJSONObject(i).optJSONObject("inmobiData").optJSONArray("ads");
        for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
            String strOptString = jSONArrayOptJSONArray.optJSONObject(i4).optString("pubContent", "");
            jSONArrayOptJSONArray.optJSONObject(i4).optString("landingPage", "");
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i4).optJSONObject("eventTracking");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            if (jSONObjectOptJSONObject != null) {
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONObject("8").optJSONArray("urls");
                JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONObject("18").optJSONArray("urls");
                JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject.optJSONObject("120").optJSONArray("urls");
                if (jSONArrayOptJSONArray2 != null) {
                    for (int i5 = 0; i5 < jSONArrayOptJSONArray2.length(); i5++) {
                        arrayList.add(jSONArrayOptJSONArray2.optString(i5));
                    }
                }
                if (jSONArrayOptJSONArray3 != null) {
                    for (int i6 = 0; i6 < jSONArrayOptJSONArray3.length(); i6++) {
                        arrayList2.add(jSONArrayOptJSONArray3.optString(i6));
                    }
                }
                if (jSONArrayOptJSONArray4 != null) {
                    for (int i7 = 0; i7 < jSONArrayOptJSONArray4.length(); i7++) {
                        arrayList3.add(jSONArrayOptJSONArray4.optString(i7));
                    }
                }
            }
            JSONObject jSONObject = new JSONObject(new String(Base64.decode(strOptString, 0)));
            jSONObject.optJSONObject("icon").optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, "");
            String strOptString2 = jSONObject.optJSONObject("screenshots").optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, "");
            String strOptString3 = jSONObject.optString(Message.DESCRIPTION, "");
            String strOptString4 = jSONObject.optString(Message.TITLE, "");
            String strOptString5 = jSONObject.optString("landingURL", "");
            Advertis advertis = new Advertis();
            advertis.setAdid((int) j2);
            advertis.setAdtype(i2);
            advertis.setImageUrl(strOptString2);
            advertis.setDescription(strOptString3);
            advertis.setRealLink(strOptString5);
            advertis.setLoadingShowTime(i3);
            advertis.setName(strOptString4);
            advertis.setEndAt(j);
            advertis.setClickUrls(arrayList);
            advertis.setShowUrls(arrayList2);
            advertis.setLoadedUrls(arrayList3);
            list.add(advertis);
        }
    }

    private static Advertis getThirdAdByXimalaya(String str, Gson gson) {
        if (str == null) {
            return null;
        }
        try {
            return (Advertis) gson.fromJson(str, TYPE);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public int getShowstyle() {
        return this.showstyle;
    }

    public void setShowstyle(int i) {
        this.showstyle = i;
    }

    public int getLinkType() {
        return this.linkType;
    }

    public void setLinkType(int i) {
        this.linkType = i;
    }

    public long getResponseId() {
        return this.responseId;
    }

    public void setResponseId(long j) {
        this.responseId = j;
    }

    public boolean isXmul() {
        return this.xmul;
    }

    public void setXmul(boolean z) {
        this.xmul = z;
    }

    public long getAdSoundTime() {
        return this.adSoundTime;
    }

    public void setAdSoundTime(long j) {
        this.adSoundTime = j;
    }

    public String getAdMark() {
        return this.adMark;
    }

    public void setAdMark(String str) {
        this.adMark = str;
    }

    public boolean isLandScape() {
        return this.isLandScape;
    }

    public void setLandScape(boolean z) {
        this.isLandScape = z;
    }

    public boolean isEffective() {
        return this.isEffective;
    }

    public void setEffective(boolean z) {
        this.isEffective = z;
    }

    public long getRadioId() {
        return this.radioId;
    }

    public void setRadioId(long j) {
        this.radioId = j;
    }

    public long getScheduleId() {
        return this.scheduleId;
    }

    public void setScheduleId(long j) {
        this.scheduleId = j;
    }

    public String getSubCover() {
        return this.subCover;
    }

    public void setSubCover(String str) {
        this.subCover = str;
    }

    public String getSubName() {
        return this.subName;
    }

    public void setSubName(String str) {
        this.subName = str;
    }

    public int getPositionId() {
        return this.positionId;
    }

    public void setPositionId(int i) {
        this.positionId = i;
    }

    public int getIsInternal() {
        return this.isInternal;
    }

    public void setIsInternal(int i) {
        this.isInternal = i;
    }

    public List<String> getMorePics() {
        return this.morePics;
    }

    public void setMorePics(List<String> list) {
        this.morePics = list;
    }

    public static String checkAdSourceIsThirdPath(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String host = Uri.parse(str).getHost();
        if (!"fdfs.xmcdn.com".equals(host) && !"fdfs.ximalaya.com".equals(host)) {
            thirdHostList.add(host);
        }
        return str;
    }

    public String getDynamicImage() {
        return this.dynamicImage;
    }

    public void setDynamicImage(String str) {
        this.dynamicImage = str;
    }

    public boolean isWordOfMouth() {
        return this.isWordOfMouth;
    }

    public void setWordOfMouth(boolean z) {
        this.isWordOfMouth = z;
    }

    public String getAdpr() {
        return this.adpr;
    }

    public void setAdpr(String str) {
        this.adpr = str;
    }

    public String getBucketIds() {
        return this.bucketIds;
    }

    public void setBucketIds(String str) {
        this.bucketIds = str;
    }

    public int getPlanId() {
        return this.planId;
    }

    public void setPlanId(int i) {
        this.planId = i;
    }

    public int getCmpType() {
        return this.cmpType;
    }

    public void setCmpType(int i) {
        this.cmpType = i;
    }

    public String getClickTitle() {
        return this.clickTitle;
    }

    public void setClickTitle(String str) {
        this.clickTitle = str;
    }

    public CouponInfo getCouponInfo() {
        return this.couponInfo;
    }

    public void setCouponInfo(CouponInfo couponInfo) {
        this.couponInfo = couponInfo;
    }

    public AnchorTimeRange getAnchorTimeRange() {
        return this.anchorTimeRange;
    }

    public void setAnchorTimeRange(AnchorTimeRange anchorTimeRange) {
        this.anchorTimeRange = anchorTimeRange;
    }

    public String getAdProvider() {
        return this.adProvider;
    }

    public void setAdProvider(String str) {
        this.adProvider = str;
    }

    public String getDpRealLink() {
        return this.dpRealLink;
    }

    public void setDpRealLink(String str) {
        this.dpRealLink = str;
    }

    public String getNewIconName() {
        return this.newIconName;
    }

    public void setNewIconName(String str) {
        this.newIconName = str;
    }

    public boolean isTrueExposure() {
        return this.isTrueExposure;
    }

    public void setTrueExposure(boolean z) {
        this.isTrueExposure = z;
    }

    public String getFloatingLayerGuideCopy() {
        return this.floatingLayerGuideCopy;
    }

    public void setFloatingLayerGuideCopy(String str) {
        this.floatingLayerGuideCopy = str;
    }

    public String getAdBucketIds() {
        return this.adBucketIds;
    }

    public void setAdBucketIds(String str) {
        this.adBucketIds = str;
    }
}
