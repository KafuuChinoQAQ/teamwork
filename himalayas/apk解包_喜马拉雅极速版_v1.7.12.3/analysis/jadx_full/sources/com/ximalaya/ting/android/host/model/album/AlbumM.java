package com.ximalaya.ting.android.host.model.album;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import com.coloros.mcssdk.mode.CommandMessage;
import com.coloros.mcssdk.mode.Message;
import com.google.gson.Gson;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.host.model.ad.AnchorAlbumAd;
import com.ximalaya.ting.android.host.model.community.CommunityInfo;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.opensdk.model.album.Announcer;
import com.ximalaya.ting.android.opensdk.model.album.LastUpTrack;
import com.ximalaya.ting.android.opensdk.model.history.HistoryModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AlbumM extends Album {
    private static final SimpleDateFormat sSdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static final long serialVersionUID = 775089848080857416L;
    private String activityTag;
    private Advertis ad;
    private AnchorAlbumAd adInfo;
    private AlbumCategoryRankInfo albumCategoryRankInfo;
    public com.ximalaya.ting.android.host.model.play.a albumCheckInFoldBackModel;
    private b albumComments;
    private String albumCoverUrl290;
    private double albumDiscountedPrice;
    public com.ximalaya.ting.android.host.model.play.b albumFreeToPaidInfo;
    private c albumGuideVipResourceInfo;
    private List<String> albumIntroduces;
    private e albumLiveInfo;
    private f albumPageNewContents;
    private double albumPrice;
    private g albumRecommends;
    public h albumSingleAnchorNoticeBar;
    private int albumType;
    public String anchorOtherAlbumsJson;
    private com.ximalaya.ting.android.host.model.b.c anchorStoreInfo;
    private String anouncerIntro;
    private com.ximalaya.ting.android.host.data.model.d.b attentionModel;
    private String author;
    private boolean authorized;
    private boolean autoStart;
    public String availablePromotions;
    private double balanceAmount;
    private int boughtCount;
    private com.ximalaya.ting.android.host.model.ad.h bubbleAd;
    private long campGroupId;
    private int canBuyCount;
    private boolean canShareAndStealListen;
    private String categoryTag;
    private long channelId;
    private AlbumClickInfo clickInfo;
    private int columnType;
    private String commentAlertMsg;
    private int commentStatusId;
    private int commentsCounts;
    private com.ximalaya.ting.android.opensdk.model.track.a<TrackM> commonTrackList;
    private CommunityInfo communityInfo;
    private String contentType;
    private String couponActivities;
    private String coverLargePop;
    private String coverOrigin;
    private String coverPathHighClear;
    private String coverWebLarge;
    private double cpsProductCommission;
    private double cpsPromotionRate;
    private boolean currentAdStatue;
    private String customTitle;
    private String description;
    private double discountedPrice;
    private String displayDiscountedPrice;
    private String displayPrice;
    private String displayText;
    private String displayVipPrice;
    private double dooolyVipPrice;
    private com.ximalaya.ting.android.downloadservice.a downLoadedAlbum;
    private l ebookInfo;
    private Map<String, Object> extras;
    private int firstTrackId;
    private String footnote;
    private n gdtAd;
    private String giftAlbum;
    private int goToAlbumPresalePageVersion;
    private com.ximalaya.ting.android.host.model.k.a groupInfo;
    private o grouponInfo;
    private boolean hasGroupInfo;
    private boolean hasRecs;
    private boolean hasRedPack;
    private boolean hasVoucher;
    private boolean hasWiretapped;
    private String highLightTitle;
    private String highLightTitle2;
    private HistoryModel historyModel;
    private boolean ifShowBubble;
    private int indexOfList;
    private String infoType;
    private boolean isAlbumRefunding;
    private boolean isAuthorizedMember;
    private boolean isAutoBuy;
    private boolean isBuyForGift;
    private boolean isCommented;
    private boolean isCompleted;
    private boolean isCpsProductExist;

    @com.google.gson.a.c("isDraft")
    private boolean isDraft;
    private boolean isExclusive;
    private boolean isFavorite;

    @com.google.gson.a.c("isFollowed")
    private boolean isFollowed;
    private boolean isFollowing;

    @com.google.gson.a.c("listen")
    private boolean isListened;
    private boolean isNoCopyright;
    private boolean isOfficialPublish;
    private boolean isOfflineHidden;
    private boolean isOpenGiftSwitch;
    private boolean isPrivateListen;
    private boolean isPublic;
    private boolean isRecommend;
    private boolean isRecordDesc;
    private boolean isSearchModuleItemClicked;
    private boolean isSelected;
    private boolean isShowCommunity;
    private boolean isShowRecommendTag;
    private boolean isSupportCoupon;
    private boolean isV;
    private boolean isVerified;
    private boolean isVideo;
    private boolean isVip;

    @com.google.gson.a.c(value = "isVipFree", zk = {"refundSupportType, vipFree"})
    private boolean isVipFree;
    private com.ximalaya.ting.android.host.model.ad.l itemAds;
    private String key;
    private String lastUptrackAt;
    private int lastUptrackAtHour;
    private String lastUptrackTitle;
    private d listGuideVipResourceModel;
    private long liveRoomId;
    private int liveStatus;
    public i mAlbumVideoInfoModel;
    private transient SpannableString mSpannablePriceStr;
    private String mValidDisplayDiscountedPrice;
    private String materialType;
    private String memberDiscountPrice;
    private String memberDispalyDiscountPrice;
    private String memberDisplayPrice;
    private String memberPrice;
    private String merchantOrderNo;
    private j musicArtistInfo;
    private String nextUpdateDes;
    private int officialType;
    private int originalStatus;
    private String outline;
    private int pageId;
    private int pageSize;
    private long playTrackId;
    private double price;
    private int priceTypeEnum;
    private int priceTypeId;
    private String priceUnit;
    private String recAlbumsPanelTitle;
    private r recInfo;

    @com.google.gson.a.c(value = "recReason", zk = {"recommendReason"})
    private String recReason;
    private String recTrack;
    private com.ximalaya.ting.android.host.model.ad.o recommendAd;
    private s recommendAlbumInfo;
    private String recommendation;
    private int redPackCount;
    private long refundId;
    private int refundStatusId;

    @com.google.gson.a.c(value = "refund_support_type", zk = {"refundSupportType"})
    private int refundSupportType;
    private long roomId;
    private String salePoint;
    private String salePointPopup;

    @com.google.gson.a.c("score")
    private double score;
    private int serialState;
    private int serializeStatus;
    private com.ximalaya.ting.android.host.model.play.d shareFreeListenModel;
    private int shareSupportType;
    private String shortIntroRich;
    private boolean showCommentAlert;
    private boolean showFeedButton;
    private long specialId;
    private int status;
    private String subDisplayText;
    private String subTitle;
    private String subscriptionItemId;
    private String subscriptionProductId;
    private List<v> tagResults;
    private String timeTag;
    private String timeline;
    private int totalTrackCount;
    private long trackId;
    public List<String> trainingCampTags;
    private int type;
    private long uid;
    private int unReadAlbumCommentCount;
    private int updateCount;
    private String user_source;
    private int verify_type;

    @com.google.gson.a.c("viewTag")
    private String viewTab;
    public x vipCheckInActivityInfo;
    private int vipFreeType;
    private double vipPrice;
    public String vipPriorListenDownloadPopupRes;
    public int vipPriorListenStatus;
    private com.ximalaya.ting.android.host.model.l.d vipResourceInfo;
    private com.ximalaya.ting.android.host.model.setting.c wholeAlbumVipButtonSource;
    private int zoneId;
    private String avatarPath = "";
    private String categoryName = "";
    private String category = "";
    private String introRich = "";
    private String intro = "";
    private boolean hasGetFavoriteStatus = false;
    private boolean isRecommended = false;
    private boolean isAd = false;

    public boolean isShowMemberIcon() {
        return false;
    }

    public String getRecommendation() {
        return this.recommendation;
    }

    public void setRecommendation(String str) {
        this.recommendation = str;
    }

    public boolean getIsDraft() {
        return this.isDraft;
    }

    public void setIsDraft(boolean z) {
        this.isDraft = z;
    }

    public AlbumM(com.ximalaya.ting.android.host.model.ad.o oVar) {
        this.recommendAd = oVar;
    }

    public String getCoverPathHighClear() {
        return this.coverPathHighClear;
    }

    public void setCoverPathHighClear(String str) {
        this.coverPathHighClear = str;
    }

    public List<String> getAlbumIntroduces() {
        return this.albumIntroduces;
    }

    public void setAlbumIntroduces(List<String> list) {
        this.albumIntroduces = list;
    }

    public String getSubscriptionItemId() {
        return this.subscriptionItemId;
    }

    public void setSubscriptionItemId(String str) {
        this.subscriptionItemId = str;
    }

    public String getSubscriptionProductId() {
        return this.subscriptionProductId;
    }

    public void setSubscriptionProductId(String str) {
        this.subscriptionProductId = str;
    }

    public boolean isSearchModuleItemClicked() {
        return this.isSearchModuleItemClicked;
    }

    public void setSearchModuleItemClicked(boolean z) {
        this.isSearchModuleItemClicked = z;
    }

    public String getTimeTag() {
        return this.timeTag;
    }

    public void setTimeTag(String str) {
        this.timeTag = str;
    }

    public AlbumM() {
    }

    public AlbumM(String str) {
        try {
            parseAlbum(new JSONObject(str));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static AlbumM convertAd(Advertis advertis) {
        if (advertis == null) {
            return null;
        }
        AlbumM albumM = new AlbumM();
        albumM.setAd(advertis);
        albumM.setAd(true);
        return albumM;
    }

    public static AlbumM convertGDTAd(Advertis advertis, com.c.a.a.b.b bVar) {
        if (advertis == null) {
            return null;
        }
        AlbumM albumM = new AlbumM();
        albumM.setAd(advertis);
        albumM.setGdtAd(new n(bVar));
        albumM.setAd(true);
        return albumM;
    }

    public static Advertis toAd(AlbumM albumM) {
        if (albumM != null) {
            return albumM.getAd();
        }
        return null;
    }

    public double getVipPrice() {
        return this.vipPrice;
    }

    public void setVipPrice(double d) {
        this.vipPrice = d;
    }

    public String getDisplayVipPrice() {
        return this.displayVipPrice;
    }

    public void setDisplayVipPrice(String str) {
        this.displayVipPrice = str;
    }

    public boolean isVip() {
        return this.isVip;
    }

    public void setVip(boolean z) {
        this.isVip = z;
    }

    public boolean isVipFree() {
        return this.isVipFree;
    }

    public boolean isVipAlbum() {
        return this.isVipFree || this.vipFreeType == 1;
    }

    public void setVipFree(boolean z) {
        this.isVipFree = z;
    }

    public int getFirstTrackId() {
        return this.firstTrackId;
    }

    public void setFirstTrackId(int i) {
        this.firstTrackId = i;
    }

    public boolean isHasGroupInfo() {
        return this.hasGroupInfo;
    }

    public void setHasGroupInfo(boolean z) {
        this.hasGroupInfo = z;
    }

    public String getActivityTag() {
        return this.activityTag;
    }

    public void setActivityTag(String str) {
        this.activityTag = str;
    }

    public long getRefundId() {
        return this.refundId;
    }

    public void setRefundId(long j) {
        this.refundId = j;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    public String getMerchantOrderNo() {
        return this.merchantOrderNo;
    }

    public void setMerchantOrderNo(String str) {
        this.merchantOrderNo = str;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public int getRefundStatusId() {
        return this.refundStatusId;
    }

    public void setRefundStatusId(int i) {
        this.refundStatusId = i;
    }

    public int getCommentStatusId() {
        return this.commentStatusId;
    }

    public void setCommentStatusId(int i) {
        this.commentStatusId = i;
    }

    public int getPriceTypeId() {
        return this.priceTypeId;
    }

    public void setPriceTypeId(int i) {
        this.priceTypeId = i;
    }

    public String getPriceUnit() {
        return this.priceUnit;
    }

    public void setPriceUnit(String str) {
        this.priceUnit = str;
    }

    public String getMemberDisplayPrice() {
        return this.memberDisplayPrice;
    }

    public void setMemberDisplayPrice(String str) {
        this.memberDisplayPrice = str;
    }

    public boolean isAlbumRefunding() {
        return this.isAlbumRefunding;
    }

    public void setAlbumRefunding(boolean z) {
        this.isAlbumRefunding = z;
    }

    public String getMemberDispalyDiscountPrice() {
        return this.memberDispalyDiscountPrice;
    }

    public void setMemberDispalyDiscountPrice(String str) {
        this.memberDispalyDiscountPrice = str;
    }

    public int getRefundSupportType() {
        return this.refundSupportType;
    }

    public void setRefundSupportType(int i) {
        this.refundSupportType = i;
    }

    public String getHighLightTitle2() {
        return this.highLightTitle2;
    }

    public void setHighLightTitle2(String str) {
        this.highLightTitle2 = str;
    }

    public String getMemberPrice() {
        return this.memberPrice;
    }

    public void setMemberPrice(String str) {
        this.memberPrice = str;
    }

    public String getMemberDiscountPrice() {
        return this.memberDiscountPrice;
    }

    public void setMemberDiscountPrice(String str) {
        this.memberDiscountPrice = str;
    }

    public int getTotalTrackCount() {
        return this.totalTrackCount;
    }

    public void setTotalTrackCount(int i) {
        this.totalTrackCount = i;
    }

    public int getPriceTypeEnum() {
        return this.priceTypeEnum;
    }

    public void setPriceTypeEnum(int i) {
        this.priceTypeEnum = i;
    }

    public boolean isCompleted() {
        return this.isCompleted;
    }

    public void setIsCompleted(boolean z) {
        this.isCompleted = z;
    }

    public int getBoughtCount() {
        return this.boughtCount;
    }

    public void setBoughtCount(int i) {
        this.boughtCount = i;
    }

    public int getUpdateCount() {
        return this.updateCount;
    }

    public void setUpdateCount(int i) {
        this.updateCount = i;
    }

    public int getCommentsCounts() {
        return this.commentsCounts;
    }

    public void setCommentsCounts(int i) {
        this.commentsCounts = i;
    }

    public boolean isExclusive() {
        return this.isExclusive;
    }

    public void setIsExclusive(boolean z) {
        this.isExclusive = z;
    }

    public boolean isAuthorizedMember() {
        return this.isAuthorizedMember;
    }

    public void setAuthorizedMember(boolean z) {
        this.isAuthorizedMember = z;
    }

    public com.ximalaya.ting.android.opensdk.model.track.a<TrackM> getCommonTrackList() {
        return this.commonTrackList;
    }

    public void setCommonTrackList(com.ximalaya.ting.android.opensdk.model.track.a<TrackM> aVar) {
        this.commonTrackList = aVar;
    }

    public String getCustomTitle() {
        return this.customTitle;
    }

    public void setCustomTitle(String str) {
        this.customTitle = str;
    }

    public int getPageId() {
        return this.pageId;
    }

    public void setPageId(int i) {
        this.pageId = i;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(int i) {
        this.pageSize = i;
    }

    public boolean isRecordDesc() {
        return this.isRecordDesc;
    }

    public void setRecordDesc(boolean z) {
        this.isRecordDesc = z;
    }

    public String getHighLightTitle() {
        return this.highLightTitle;
    }

    public void setHighLightTitle(String str) {
        this.highLightTitle = str;
    }

    public List<v> getTagResults() {
        return this.tagResults;
    }

    public void setTagResults(List<v> list) {
        this.tagResults = list;
    }

    public void parseTracks(JSONObject jSONObject, boolean z) {
        if (jSONObject != null) {
            try {
                this.commonTrackList = new com.ximalaya.ting.android.opensdk.model.track.a<>();
                this.commonTrackList.setTotalCount(jSONObject.optInt("totalCount"));
                setIncludeTrackCount(this.commonTrackList.getTotalCount());
                this.commonTrackList.setTotalPage(jSONObject.optInt("maxPageId"));
                setPageId(jSONObject.optInt("pageId"));
                setPageSize(jSONObject.optInt("pageSize"));
                HashMap map = new HashMap();
                map.put("total_page", String.valueOf(this.commonTrackList.getTotalPage()));
                map.put("page", String.valueOf(jSONObject.optInt("pageId")));
                this.commonTrackList.setParams(map);
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("list");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        arrayList.add(new TrackM(jSONArrayOptJSONArray.optJSONObject(i).toString()));
                    }
                }
                this.commonTrackList.setTracks(arrayList);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private <T> List<T> parseJsonArray(JSONArray jSONArray, Class<T> cls) {
        if (jSONArray == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(com.google.gson.b.k.s(cls).cast(jSONArray.get(i)));
            }
            return arrayList;
        } catch (ClassCastException e) {
            com.ximalaya.ting.android.xmutil.d.e(e);
            return null;
        } catch (JSONException e2) {
            com.ximalaya.ting.android.xmutil.d.e(e2);
            return null;
        }
    }

    public com.ximalaya.ting.android.opensdk.model.track.a parseTracksIndependent(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            com.ximalaya.ting.android.opensdk.model.track.a aVar = new com.ximalaya.ting.android.opensdk.model.track.a();
            aVar.setTotalCount(jSONObject.optInt("totalCount"));
            aVar.setTotalPage(jSONObject.optInt("maxPageId"));
            if (jSONObject.has("pageSize")) {
                HashMap map = new HashMap();
                map.put("count", String.valueOf(jSONObject.optInt("pageSize", 20)));
                aVar.setParams(map);
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("list");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    arrayList.add(new TrackM(jSONArrayOptJSONArray.optJSONObject(i).toString()));
                }
            }
            aVar.setTracks(arrayList);
            return aVar;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public AlbumM parseFeedAlbum(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        setCoverUrlSmall(jSONObject.optString("albumCover"));
        setId(jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID));
        setFavorite(jSONObject.optBoolean("albumIsSubscribe"));
        setPlayCount(jSONObject.optLong("albumPlayCount"));
        setAlbumTitle(jSONObject.optString("albumTitle"));
        setUid(jSONObject.optLong("albumUid"));
        return this;
    }

    public AlbumM parseOrderPrice(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        setId(jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID));
        setAlbumTitle(jSONObject.optString("albumTitle"));
        setCanBuyCount(jSONObject.optInt("canBuyCount"));
        setPrice(jSONObject.optDouble(com.ximalaya.ting.android.host.xdcs.a.b.PRICE, 0.0d));
        setDiscountedPrice(jSONObject.optDouble("discountedPrice", 0.0d));
        setAlbumPrice(jSONObject.optDouble("albumPrice", 0.0d));
        setAlbumDiscountedPrice(jSONObject.optDouble("albumDiscountedPrice", 0.0d));
        setBalanceAmount(jSONObject.optDouble("balanceAmount", 0.0d));
        return this;
    }

    public double getPrice() {
        return this.price;
    }

    public void setPrice(double d) {
        this.price = d;
    }

    public double getDiscountedPrice() {
        return this.discountedPrice;
    }

    public void setDiscountedPrice(double d) {
        this.discountedPrice = d;
    }

    public double getDooolyVipPrice() {
        return this.dooolyVipPrice;
    }

    public void setDooolyVipPrice(double d) {
        this.dooolyVipPrice = d;
    }

    public boolean isAuthorized() {
        return this.authorized;
    }

    public void setAuthorized(boolean z) {
        this.authorized = z;
    }

    public int getCanBuyCount() {
        return this.canBuyCount;
    }

    public void setCanBuyCount(int i) {
        this.canBuyCount = i;
    }

    public double getAlbumPrice() {
        return this.albumPrice;
    }

    public void setAlbumPrice(double d) {
        this.albumPrice = d;
    }

    public double getAlbumDiscountedPrice() {
        return this.albumDiscountedPrice;
    }

    public void setAlbumDiscountedPrice(double d) {
        this.albumDiscountedPrice = d;
    }

    public double getBalanceAmount() {
        return this.balanceAmount;
    }

    public void setBalanceAmount(double d) {
        this.balanceAmount = d;
    }

    public boolean isIfShowBubble() {
        return this.ifShowBubble;
    }

    public void setIfShowBubble(boolean z) {
        this.ifShowBubble = z;
    }

    public String getAlbumCoverUrl290() {
        return this.albumCoverUrl290;
    }

    public void setAlbumCoverUrl290(String str) {
        this.albumCoverUrl290 = str;
    }

    public int getSerialState() {
        return this.serialState;
    }

    public void setSerialState(int i) {
        this.serialState = i;
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public String getContentType() {
        return this.contentType;
    }

    public void setContentType(String str) {
        this.contentType = str;
    }

    public long getUid() {
        return this.uid;
    }

    public void setUid(long j) {
        this.uid = j;
    }

    public boolean isV() {
        return this.isV;
    }

    public void setIsV(boolean z) {
        this.isV = z;
    }

    public boolean isListened() {
        return this.isListened;
    }

    public void setListened(boolean z) {
        this.isListened = z;
    }

    public String getLastUptrackAt() {
        return this.lastUptrackAt;
    }

    public void setLastUptrackAt(String str) {
        this.lastUptrackAt = str;
    }

    public int getLastUptrackAtHour() {
        return this.lastUptrackAtHour;
    }

    public void setLastUptrackAtHour(int i) {
        this.lastUptrackAtHour = i;
    }

    public int getOfficialType() {
        return this.officialType;
    }

    public void setOfficialType(int i) {
        this.officialType = i;
    }

    public String getUser_source() {
        return this.user_source;
    }

    public void setUser_source(String str) {
        this.user_source = str;
    }

    public int getVerify_type() {
        return this.verify_type;
    }

    public void setVerify_type(int i) {
        this.verify_type = i;
    }

    public String getSubTitle() {
        AnchorAlbumAd anchorAlbumAd = this.adInfo;
        if (anchorAlbumAd != null && !TextUtils.isEmpty(anchorAlbumAd.getDescription())) {
            return this.adInfo.getDescription();
        }
        return this.subTitle;
    }

    private void setSubTitle(String str) {
        this.subTitle = str;
    }

    public String getAvatarPath() {
        return this.avatarPath;
    }

    public void setAvatarPath(String str) {
        this.avatarPath = str;
    }

    public String getCategoryName() {
        return this.categoryName;
    }

    public void setCategoryName(String str) {
        this.categoryName = str;
    }

    public String getCoverOrigin() {
        return this.coverOrigin;
    }

    public void setCoverOrigin(String str) {
        this.coverOrigin = str;
    }

    public String getCoverWebLarge() {
        return this.coverWebLarge;
    }

    public void setCoverWebLarge(String str) {
        this.coverWebLarge = str;
    }

    public String getIntroRich() {
        return this.introRich;
    }

    public void setIntroRich(String str) {
        this.introRich = str;
    }

    public boolean isFavorite() {
        return this.isFavorite;
    }

    public void setFavorite(boolean z) {
        this.isFavorite = z;
    }

    public boolean isVerified() {
        return this.isVerified;
    }

    public void setVerified(boolean z) {
        this.isVerified = z;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public boolean isRecommended() {
        return this.isRecommended;
    }

    public void setRecommended(boolean z) {
        this.isRecommended = z;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public long getSpecialId() {
        return this.specialId;
    }

    public void setSpecialId(long j) {
        this.specialId = j;
    }

    public String getFootnote() {
        return this.footnote;
    }

    public void setFootnote(String str) {
        this.footnote = str;
    }

    public boolean isPublic() {
        return this.isPublic;
    }

    public void setPublic(boolean z) {
        this.isPublic = z;
    }

    public int getZoneId() {
        return this.zoneId;
    }

    public void setZoneId(int i) {
        this.zoneId = i;
    }

    public boolean isHasGetFavoriteStatus() {
        return this.hasGetFavoriteStatus;
    }

    public void setHasGetFavoriteStatus(boolean z) {
        this.hasGetFavoriteStatus = z;
    }

    public Advertis getAd() {
        return this.ad;
    }

    public void setAd(Advertis advertis) {
        this.ad = advertis;
    }

    public long getPlayTrackId() {
        return this.playTrackId;
    }

    public void setPlayTrackId(long j) {
        this.playTrackId = j;
    }

    public boolean isAutoStart() {
        return this.autoStart;
    }

    public void setAutoStart(boolean z) {
        this.autoStart = z;
    }

    public String getRecReason() {
        return this.recReason;
    }

    public void setRecReason(String str) {
        this.recReason = str;
    }

    public boolean isAd() {
        return this.isAd;
    }

    public void setAd(boolean z) {
        this.isAd = z;
    }

    public String getViewTab() {
        return this.viewTab;
    }

    public void setViewTab(String str) {
        this.viewTab = str;
    }

    public double getScore() {
        return this.score;
    }

    public void setScore(double d) {
        this.score = d;
    }

    public boolean isFollowed() {
        return this.isFollowed;
    }

    public void setFollowed(boolean z) {
        this.isFollowed = z;
    }

    public b getAlbumComments() {
        return this.albumComments;
    }

    public void setAlbumComments(b bVar) {
        this.albumComments = bVar;
    }

    public String getAuthor() {
        return this.author;
    }

    public void setAuthor(String str) {
        this.author = str;
    }

    public String getAnouncerIntro() {
        return this.anouncerIntro;
    }

    public void setAnouncerIntro(String str) {
        this.anouncerIntro = str;
    }

    public String getRecTrack() {
        return this.recTrack;
    }

    public void setRecTrack(String str) {
        this.recTrack = str;
    }

    public g getAlbumRecommends() {
        return this.albumRecommends;
    }

    public void setAlbumRecommends(g gVar) {
        this.albumRecommends = gVar;
    }

    public boolean isCommented() {
        return this.isCommented;
    }

    public void setCommented(boolean z) {
        this.isCommented = z;
    }

    public String getDisplayDiscountedPrice() {
        return this.displayDiscountedPrice;
    }

    public void setDisplayDiscountedPrice(String str) {
        this.displayDiscountedPrice = str;
    }

    public String getDisplayPrice() {
        return this.displayPrice;
    }

    public void setDisplayPrice(String str) {
        this.displayPrice = str;
    }

    public String getValidDisplayDiscountedPrice() {
        if (!TextUtils.isEmpty(this.mValidDisplayDiscountedPrice)) {
            return this.mValidDisplayDiscountedPrice;
        }
        double d = this.discountedPrice;
        if (d == this.price) {
            return "";
        }
        String strReplace = "喜点";
        String strB = com.ximalaya.ting.android.host.util.a.j.b(d, 2);
        if (!TextUtils.isEmpty(this.displayDiscountedPrice) && this.displayDiscountedPrice.contains(strB)) {
            strReplace = this.displayDiscountedPrice.replace(strB, "");
        }
        if (this.discountedPrice > 0.0d) {
            this.mValidDisplayDiscountedPrice = com.ximalaya.ting.android.host.util.a.j.m(this.discountedPrice) + strReplace;
        } else if (!TextUtils.isEmpty(this.displayDiscountedPrice)) {
            this.mValidDisplayDiscountedPrice = this.displayDiscountedPrice;
        } else {
            this.mValidDisplayDiscountedPrice = "";
        }
        return this.mValidDisplayDiscountedPrice;
    }

    public String getValidDisplayPrice() {
        String strReplace = "喜点";
        if (!TextUtils.isEmpty(this.displayPrice) && this.displayPrice.contains(com.ximalaya.ting.android.host.util.a.j.b(this.price, 2))) {
            strReplace = this.displayPrice.replace(com.ximalaya.ting.android.host.util.a.j.b(this.price, 2), "");
        }
        if (this.price <= 0.0d) {
            return !TextUtils.isEmpty(this.displayPrice) ? this.displayPrice : "";
        }
        return com.ximalaya.ting.android.host.util.a.j.m(this.price) + strReplace;
    }

    public String obtainUnitOfPrice() {
        return (TextUtils.isEmpty(this.displayPrice) || !this.displayPrice.contains(com.ximalaya.ting.android.host.util.a.j.b(this.price, 2))) ? "喜点" : this.displayPrice.replace(com.ximalaya.ting.android.host.util.a.j.b(this.price, 2), "");
    }

    public f getAlbumPageNewContents() {
        return this.albumPageNewContents;
    }

    public void setAlbumPageNewContents(f fVar) {
        this.albumPageNewContents = fVar;
    }

    public o getGrouponInfo() {
        return this.grouponInfo;
    }

    public void setGrouponInfo(o oVar) {
        this.grouponInfo = oVar;
    }

    public com.ximalaya.ting.android.host.model.ad.h getBubbleAd() {
        return this.bubbleAd;
    }

    public void setBubbleAd(com.ximalaya.ting.android.host.model.ad.h hVar) {
        this.bubbleAd = hVar;
    }

    public com.ximalaya.ting.android.host.model.ad.l getItemAds() {
        return this.itemAds;
    }

    public void setItemAds(com.ximalaya.ting.android.host.model.ad.l lVar) {
        this.itemAds = lVar;
    }

    public boolean isHasVoucher() {
        return this.hasVoucher;
    }

    public void setHasVoucher(boolean z) {
        this.hasVoucher = z;
    }

    public String getDisplayText() {
        return this.displayText;
    }

    public void setDisplayText(String str) {
        this.displayText = str;
    }

    public String getSubDisplayText() {
        return this.subDisplayText;
    }

    public void setSubDisplayText(String str) {
        this.subDisplayText = str;
    }

    public String getCoverLargePop() {
        return this.coverLargePop;
    }

    public void setCoverLargePop(String str) {
        this.coverLargePop = str;
    }

    public boolean isShowFeedButton() {
        return this.showFeedButton;
    }

    public void setShowFeedButton(boolean z) {
        this.showFeedButton = z;
    }

    public boolean isShowRecommendTag() {
        return this.isShowRecommendTag;
    }

    public void setShowRecommendTag(boolean z) {
        this.isShowRecommendTag = z;
    }

    public boolean isRecommend() {
        return this.isRecommend;
    }

    public void setRecommend(boolean z) {
        this.isRecommend = z;
    }

    public String getGiftAlbum() {
        return this.giftAlbum;
    }

    public void setGiftAlbum(String str) {
        this.giftAlbum = str;
    }

    public boolean isShowCommentAlert() {
        return this.showCommentAlert;
    }

    public void setShowCommentAlert(boolean z) {
        this.showCommentAlert = z;
    }

    public String getCommentAlertMsg() {
        return this.commentAlertMsg;
    }

    public void setCommentAlertMsg(String str) {
        this.commentAlertMsg = str;
    }

    public boolean isHasRedPack() {
        return this.hasRedPack;
    }

    public void setHasRedPack(boolean z) {
        this.hasRedPack = z;
    }

    public int getRedPackCount() {
        return this.redPackCount;
    }

    public void setRedPackCount(int i) {
        this.redPackCount = i;
    }

    public String getShortIntroRich() {
        return this.shortIntroRich;
    }

    public void setShortIntroRich(String str) {
        this.shortIntroRich = str;
    }

    public com.ximalaya.ting.android.downloadservice.a getDownLoadedAlbum() {
        return this.downLoadedAlbum;
    }

    public void setDownLoadedAlbum(com.ximalaya.ting.android.downloadservice.a aVar) {
        this.downLoadedAlbum = aVar;
    }

    public HistoryModel getHistoryModel() {
        return this.historyModel;
    }

    public void setHistoryModel(HistoryModel historyModel) {
        this.historyModel = historyModel;
    }

    public void parseAlbumMNew(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("data")) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                if (jSONObject2.has("viewTab")) {
                    setViewTab(jSONObject2.optString("viewTab", ""));
                }
                if (jSONObject2.has("album")) {
                    parseAlbum(jSONObject2.optJSONObject("album"));
                }
                if (jSONObject2.has("detail")) {
                    parseAlbumDetail(jSONObject2.optJSONObject("detail"));
                }
                if (jSONObject2.has(com.ximalaya.ting.android.host.xdcs.a.b.USER)) {
                    parseAlbumUserInfo(jSONObject2.optJSONObject(com.ximalaya.ting.android.host.xdcs.a.b.USER));
                }
                if (jSONObject2.has("comments")) {
                    parseAlbumComments(jSONObject2.optJSONObject("comments"));
                }
                if (jSONObject2.has("recs")) {
                    parseAlbumRec(jSONObject2.optJSONObject("recs"));
                }
                if (jSONObject2.has("tracks")) {
                    parseTracks(jSONObject2.optJSONObject("tracks"), false);
                }
                if (jSONObject2.has(com.ximalaya.ting.android.host.xdcs.a.b.CHANNEL_ID)) {
                    setChannelId(jSONObject2.optLong(com.ximalaya.ting.android.host.xdcs.a.b.CHANNEL_ID));
                }
                if (jSONObject2.has("list")) {
                    parseTracks(jSONObject2, false);
                }
                if (jSONObject2.has("albumPageNewContents")) {
                    parseAlbumPageNewContents(jSONObject2.optJSONObject("albumPageNewContents"));
                }
                if (jSONObject2.has("redPack")) {
                    parseRedPack(jSONObject2.optJSONObject("redPack"));
                }
                if (jSONObject2.has("coupon")) {
                    getExtras().put("album_coupons", jSONObject2.optString("coupon"));
                }
                setShowFeedButton(jSONObject2.optBoolean("showFeedButton"));
                setGiftAlbum(jSONObject2.optString("giftAlbum"));
                if (jSONObject2.has("recAlbumsPanelTitle")) {
                    setRecAlbumsPanelTitle(jSONObject2.optString("recAlbumsPanelTitle"));
                }
                if (jSONObject2.has("hasGroupInfo")) {
                    setHasGroupInfo(jSONObject2.optBoolean("hasGroupInfo"));
                }
                if (jSONObject2.has("isShowCommunity")) {
                    this.isShowCommunity = jSONObject2.getBoolean("isShowCommunity");
                }
                if (jSONObject2.has("groupInfo")) {
                    setGroupInfo(new com.ximalaya.ting.android.host.model.k.a(jSONObject2.getJSONObject("groupInfo")));
                }
                if (jSONObject2.has("isAlbumRefunding")) {
                    setAlbumRefunding(jSONObject2.optBoolean("isAlbumRefunding"));
                }
                if (jSONObject2.has("albumLiveInfo")) {
                    setAlbumLiveInfo(new e(jSONObject2.optJSONObject("albumLiveInfo")));
                }
                if (jSONObject2.has("isOfflineHidden")) {
                    setOfflineHidden(jSONObject2.optBoolean("isOfflineHidden"));
                }
                if (jSONObject2.has("grouponInfo")) {
                    setGrouponInfo(new o().initGrouponInfo(jSONObject2.optJSONObject("grouponInfo")));
                }
                if (jSONObject2.has("bubbleAd")) {
                    setBubbleAd(new com.ximalaya.ting.android.host.model.ad.h().initBubbleAd(jSONObject2.optJSONObject("bubbleAd")));
                }
                if (jSONObject2.has("itemAds")) {
                    setItemAds(new com.ximalaya.ting.android.host.model.ad.l().initItemAds(jSONObject2.optJSONArray("itemAds")));
                }
                if (jSONObject2.has("hasVoucher")) {
                    setHasVoucher(jSONObject2.optBoolean("hasVoucher"));
                }
                if (jSONObject2.has("loginUser")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("loginUser");
                    if (jSONObjectOptJSONObject.has("subscriptionCount")) {
                        getExtras().put("subscriptionCount", Integer.valueOf(jSONObjectOptJSONObject.optInt("subscriptionCount")));
                    }
                }
                if (jSONObject2.has("communityInfo")) {
                    this.communityInfo = (CommunityInfo) new Gson().fromJson(jSONObject2.optString("communityInfo"), CommunityInfo.class);
                }
                if (jSONObject2.has("subscribeStatus")) {
                    setFavorite(jSONObject2.optBoolean("subscribeStatus"));
                }
                if (jSONObject2.has("musicArtistInfo")) {
                    setMusicArtistInfo((j) new Gson().fromJson(jSONObject2.optString("musicArtistInfo"), j.class));
                }
                if (jSONObject2.has("recommendAlbumInfo")) {
                    setRecommendAlbumInfo(s.parseRecommendInfo(jSONObject2.optJSONObject("recommendAlbumInfo")));
                }
                if (jSONObject2.has("albumGuideVipResourceInfo")) {
                    this.albumGuideVipResourceInfo = new c(jSONObject2.optJSONObject("albumGuideVipResourceInfo"));
                }
                if (jSONObject2.has("vipFirstResourceBtn")) {
                    this.vipResourceInfo = new com.ximalaya.ting.android.host.model.l.d(jSONObject2.optJSONObject("vipFirstResourceBtn"));
                }
                if (jSONObject2.has("trackPurchasePopupVipResourceInfo")) {
                    this.listGuideVipResourceModel = new d(jSONObject2.optJSONObject("trackPurchasePopupVipResourceInfo"));
                }
                if (jSONObject2.has("vipCheckInActivityInfo")) {
                    this.vipCheckInActivityInfo = new x(jSONObject2.optJSONObject("vipCheckInActivityInfo"));
                }
                if (jSONObject2.has("albumCategoryRankInfo")) {
                    setAlbumCategoryRankInfo((AlbumCategoryRankInfo) new Gson().fromJson(jSONObject2.optString("albumCategoryRankInfo"), AlbumCategoryRankInfo.class));
                }
                if (jSONObject2.has("activities")) {
                    this.couponActivities = jSONObject2.optString("activities");
                }
                if (jSONObject2.has("availablePromotions")) {
                    this.availablePromotions = jSONObject2.optString("availablePromotions");
                }
                if (jSONObject2.has("albumUnlockInfo")) {
                    this.shareFreeListenModel = (com.ximalaya.ting.android.host.model.play.d) new Gson().fromJson(jSONObject2.optString("albumUnlockInfo"), com.ximalaya.ting.android.host.model.play.d.class);
                }
                if (jSONObject2.has("albumCheckInActivityInfo")) {
                    this.albumCheckInFoldBackModel = com.ximalaya.ting.android.host.model.play.a.parse(jSONObject2.optJSONObject("albumCheckInActivityInfo"));
                }
                if (jSONObject2.has("anchorNoticeBar")) {
                    this.albumSingleAnchorNoticeBar = h.parse(jSONObject2.optJSONObject("anchorNoticeBar"));
                }
                if (jSONObject2.has("ebookInfo")) {
                    setEbookInfo((l) new Gson().fromJson(jSONObject2.optString("ebookInfo"), l.class));
                }
                if (jSONObject2.has("anchorOtherAlbums")) {
                    this.anchorOtherAlbumsJson = jSONObject2.optString("anchorOtherAlbums");
                }
                if (jSONObject2.has("trackDownloadPopupVipResourceInfo")) {
                    this.vipPriorListenDownloadPopupRes = jSONObject2.optString("trackDownloadPopupVipResourceInfo");
                }
                if (jSONObject2.has("anchorStoreInfo")) {
                    setAnchorStoreInfo((com.ximalaya.ting.android.host.model.b.c) new Gson().fromJson(jSONObject2.optString("anchorStoreInfo"), com.ximalaya.ting.android.host.model.b.c.class));
                }
                if (jSONObject2.has("videos")) {
                    this.mAlbumVideoInfoModel = i.parse(jSONObject2.optJSONObject("videos"));
                }
                if (jSONObject2.has("isPrivateListen")) {
                    this.isPrivateListen = jSONObject2.optBoolean("isPrivateListen");
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public boolean getIsOpenGiftSwitch() {
        return this.isOpenGiftSwitch;
    }

    public void setIsOpenGiftSwitch(boolean z) {
        this.isOpenGiftSwitch = z;
    }

    private long safeFormatData(String str) {
        try {
            return sSdf.parse(str).getTime();
        } catch (Exception e) {
            e.printStackTrace();
            return -1L;
        }
    }

    public void setVipFreeType(int i) {
        this.vipFreeType = i;
    }

    public void parseAlbum(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (jSONObject == null) {
            return;
        }
        if (jSONObject.has(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID)) {
            setId(jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID));
        } else if (jSONObject.has("id")) {
            setId(jSONObject.optLong("id"));
        }
        if (jSONObject.has("album_intro")) {
            setAlbumIntro(jSONObject.optString("album_intro", ""));
        } else if (jSONObject.has("intro")) {
            setAlbumIntro(jSONObject.optString("intro", ""));
        }
        if (jSONObject.has("custom_title")) {
            setCustomTitle(jSONObject.optString("custom_title", ""));
        } else if (jSONObject.has("customSubTitle")) {
            setCustomTitle(jSONObject.optString("customSubTitle"));
        } else if (jSONObject.has("customTitle")) {
            setCustomTitle(jSONObject.optString("customTitle"));
        }
        if (jSONObject.has("salePoint")) {
            setSalePoint(jSONObject.optString("salePoint"));
        }
        if (jSONObject.has("salePointPopup")) {
            setSalePointPopup(jSONObject.optString("salePointPopup"));
        }
        if (jSONObject.has("isOpenGiftSwitch")) {
            this.isOpenGiftSwitch = jSONObject.optBoolean("isOpenGiftSwitch", false);
        }
        setAlbumCoverUrl290(jSONObject.optString("albumCoverUrl290", ""));
        setCoverOrigin(jSONObject.optString("coverOrigin", ""));
        setCoverWebLarge(jSONObject.optString("coverWebLarge", ""));
        if (jSONObject.has("cover_url_large")) {
            setCoverUrlLarge(jSONObject.optString("cover_url_large", ""));
        } else {
            setCoverUrlLarge(jSONObject.optString("coverLarge", ""));
        }
        if (jSONObject.has("type")) {
            setType(jSONObject.optInt("type"));
        }
        if (jSONObject.has(com.ximalaya.ting.android.host.xdcs.a.b.ALBUM_TYPE)) {
            setAlbumType(jSONObject.optInt(com.ximalaya.ting.android.host.xdcs.a.b.ALBUM_TYPE));
        }
        if (jSONObject.has("firstTrackId")) {
            setFirstTrackId(jSONObject.optInt("firstTrackId"));
        }
        if (jSONObject.has("coverMiddle")) {
            setCoverUrlMiddle(jSONObject.optString("coverMiddle", ""));
        } else if (jSONObject.has("cover_path")) {
            setCoverUrlMiddle(jSONObject.optString("cover_path"));
        } else if (jSONObject.has("cover_url_middle")) {
            setCoverUrlMiddle(jSONObject.optString("cover_url_middle", ""));
        } else if (jSONObject.has("pic")) {
            setCoverUrlMiddle(jSONObject.optString("pic"));
        } else if (jSONObject.has("cover")) {
            setCoverUrlMiddle(jSONObject.optString("cover"));
        }
        if (jSONObject.has("coverSmall")) {
            setCoverUrlSmall(jSONObject.optString("coverSmall", ""));
        } else if (jSONObject.has("coverPathSmall")) {
            setCoverUrlSmall(jSONObject.optString("coverPathSmall", ""));
        } else if (jSONObject.has("coverPath")) {
            setCoverUrlSmall(jSONObject.optString("coverPath", ""));
        }
        if (jSONObject.has("album_title")) {
            setAlbumTitle(jSONObject.optString("album_title", ""));
        } else {
            setAlbumTitle(jSONObject.optString(Message.TITLE, ""));
        }
        if (jSONObject.has("album_tags")) {
            setAlbumTags(jSONObject.optString("album_tags", ""));
        } else {
            setAlbumTags(jSONObject.optString(CommandMessage.TYPE_TAGS, ""));
        }
        setAlbumIntro(jSONObject.optString("intro", ""));
        setCategoryName(jSONObject.optString(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORYNAME));
        setCategory(jSONObject.optString(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY));
        setCategoryId(jSONObject.optInt("categoryId"));
        if (jSONObject.has("tracks")) {
            setIncludeTrackCount(jSONObject.optInt("tracks"));
        } else if (jSONObject.has("trackCounts")) {
            setIncludeTrackCount(jSONObject.optInt("trackCounts"));
        } else if (jSONObject.has("include_track_count")) {
            setIncludeTrackCount(jSONObject.optInt("include_track_count"));
        } else if (jSONObject.has("tracksCount")) {
            setIncludeTrackCount(jSONObject.optInt("tracksCount"));
        } else if (jSONObject.has("tracksCounts")) {
            setIncludeTrackCount(jSONObject.optInt("tracksCounts"));
        } else if (jSONObject.has("trackCount")) {
            setIncludeTrackCount(jSONObject.optLong("trackCount"));
        }
        setBasedRelativeAlbumId(jSONObject.optLong("basedRelativeAlbumId"));
        setRecommentSrc(jSONObject.optString("recSrc", ""));
        setRecTrack(jSONObject.optString("recTrack", ""));
        if (jSONObject.has("recInfo") && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("recInfo")) != null) {
            setRecommentSrc(jSONObjectOptJSONObject2.optString("recSrc", ""));
            setRecTrack(jSONObjectOptJSONObject2.optString("recTrack", ""));
        }
        if (jSONObject.has("is_recommend")) {
            setRecommend(jSONObject.optBoolean("is_recommend"));
        } else if (jSONObject.has("isRecommend")) {
            setRecommend(jSONObject.optBoolean("isRecommend"));
        }
        setShowRecommendTag(jSONObject.optBoolean("is_show_recommend_tag"));
        if (jSONObject.has("playTimes")) {
            setPlayCount(jSONObject.optLong("playTimes"));
        } else if (jSONObject.has("playsCounts")) {
            setPlayCount(jSONObject.optLong("playsCounts"));
        } else if (jSONObject.has("play")) {
            setPlayCount(jSONObject.optLong("play"));
        } else if (jSONObject.has("play_count")) {
            setPlayCount(jSONObject.optLong("play_count"));
        } else if (jSONObject.has("count")) {
            setPlayCount(jSONObject.optLong("count"));
        } else if (jSONObject.has("playsCount")) {
            setPlayCount(jSONObject.optLong("playsCount"));
        }
        setKey(jSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.KEY, ""));
        setContentType(jSONObject.optString("contentType", ""));
        if (jSONObject.has("subtitle")) {
            setSubTitle(jSONObject.optString("subtitle", ""));
        } else if (jSONObject.has("trackTitle")) {
            setSubTitle(jSONObject.optString("trackTitle", ""));
        } else if (jSONObject.has(Message.DESCRIPTION)) {
            setSubTitle(jSONObject.optString(Message.DESCRIPTION, ""));
        }
        setSpecialId(jSONObject.optLong("specialId"));
        LastUpTrack lastUpTrack = new LastUpTrack();
        lastUpTrack.setTrackId(jSONObject.optLong("lastUptrackId"));
        lastUpTrack.setUpdatedAt(jSONObject.optLong("lastUptrackAt"));
        lastUpTrack.setTrackTitle(jSONObject.optString("lastUptrackTitle"));
        setLastUptrack(lastUpTrack);
        setLastUptrackTitle(jSONObject.optString("lastUptrackTitle"));
        setRecordDesc(jSONObject.optBoolean("isRecordDesc", true));
        if (jSONObject.has("updatedAt")) {
            setUpdatedAt(jSONObject.optLong("updatedAt", -1L));
        } else if (jSONObject.has("updated_at")) {
            setUpdatedAt(safeFormatData(jSONObject.optString("updated_at")));
        }
        if (jSONObject.has("createdAt")) {
            setCreatedAt(jSONObject.optLong("createdAt", -1L));
        } else if (jSONObject.has("created_at")) {
            setCreatedAt(safeFormatData(jSONObject.optString("created_at")));
        }
        if (jSONObject.has("trackDocs")) {
            parseSearchRecommendAlbum(jSONObject);
        }
        if (jSONObject.has("listen")) {
            setListened(jSONObject.optBoolean("listen"));
        }
        if (jSONObject.has("is_finished")) {
            setIsFinished(jSONObject.optInt("is_finished"));
        } else if (jSONObject.has("isFinished")) {
            setIsFinished(jSONObject.optInt("isFinished"));
        }
        setIsCompleted(jSONObject.optBoolean("finished"));
        if (jSONObject.has("serialState")) {
            setSerialState(jSONObject.optInt("serialState"));
        } else if (jSONObject.has("serializeStatus")) {
            setSerialState(jSONObject.optInt("serializeStatus"));
        }
        if (jSONObject.has("categoryId")) {
            setCategoryId(jSONObject.optInt("categoryId"));
        } else if (jSONObject.has(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID)) {
            setCategoryId(jSONObject.optInt(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID));
        }
        setFavorite(jSONObject.optBoolean("isFavorite"));
        setStatus(jSONObject.optInt("status"));
        if (jSONObject.has(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORYNAME)) {
            setCategoryName(jSONObject.optString(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORYNAME));
        } else if (jSONObject.has("category_title")) {
            setCategoryName(jSONObject.optString("category_title"));
        }
        setIntroRich(jSONObject.optString("introRich"));
        setVerified(jSONObject.optBoolean("isVerified"));
        setShareCount(jSONObject.optString("shares"));
        setFootnote(jSONObject.optString("footnote"));
        Announcer announcer = new Announcer();
        announcer.setNickname(jSONObject.optString("nickname", ""));
        announcer.setAnnouncerId(jSONObject.optLong(Oauth2AccessToken.KEY_UID, -1L));
        if (jSONObject.has("avatar")) {
            announcer.setAvatarUrl(jSONObject.optString("avatar", ""));
        } else if (jSONObject.has("logoPicMiddle")) {
            announcer.setAvatarUrl(jSONObject.optString("logoPicMiddle", ""));
        }
        setAnnouncer(announcer);
        if (jSONObject.has("avatarPath")) {
            setAvatarPath(jSONObject.optString("avatarPath"));
        }
        setPublic(jSONObject.optBoolean("isPublic"));
        setUid(jSONObject.optLong(Oauth2AccessToken.KEY_UID));
        setAutoStart(jSONObject.optBoolean("autoStart", false));
        setZoneId(jSONObject.optInt("zoneId"));
        if (jSONObject.has("lastUptrackAt")) {
            setLastUptrackAt(jSONObject.optString("lastUptrackAt"));
        } else if (jSONObject.has("last_uptrack_at")) {
            setLastUptrackAt(jSONObject.optString("last_uptrack_at"));
        }
        setIsV(jSONObject.optBoolean("is_v"));
        setLastUptrackAtHour(jSONObject.optInt("last_uptrack_at_hour"));
        setOfficialType(jSONObject.optInt("officialType"));
        setUser_source(jSONObject.optString("user_source"));
        setVerify_type(jSONObject.optInt("verify_type"));
        if (jSONObject.has("recReason")) {
            setRecReason(jSONObject.optString("recReason"));
        } else if (jSONObject.has("recommendReason")) {
            setRecReason(jSONObject.optString("recommendReason"));
        }
        setPlayTrackId(jSONObject.optLong("playTrackId"));
        setBoughtCount(jSONObject.optInt("boughtCount"));
        setUpdateCount(jSONObject.optInt("updatedCount"));
        setIsExclusive(jSONObject.optBoolean("exclusive"));
        if (jSONObject.has("commentsCounts")) {
            setCommentsCounts(jSONObject.optInt("commentsCounts"));
        } else if (jSONObject.has("commentsCount")) {
            setCommentsCounts(jSONObject.optInt("commentsCount"));
        } else if (jSONObject.has("count_comment")) {
            setCommentsCounts(jSONObject.optInt("count_comment"));
        } else if (jSONObject.has("comments_count")) {
            setCommentsCounts(jSONObject.optInt("comments_count"));
        }
        if (jSONObject.has("is_paid")) {
            setIsPaid(jSONObject.optBoolean("is_paid", false));
        } else {
            setIsPaid(jSONObject.optBoolean(com.ximalaya.ting.android.host.xdcs.a.b.IS_PAID, false));
        }
        if (jSONObject.has("priceTypeEnum")) {
            setPriceTypeEnum(jSONObject.optInt("priceTypeEnum", 0));
        } else {
            setPriceTypeEnum(jSONObject.optInt("price_type_enum", 0));
        }
        setIfShowBubble(jSONObject.optBoolean("ifShowBubble", true));
        setAuthorizedMember(!isIfShowBubble());
        setPrice(jSONObject.optDouble(com.ximalaya.ting.android.host.xdcs.a.b.PRICE, -1.0d));
        if (jSONObject.has("discounted_price")) {
            setDiscountedPrice(jSONObject.optDouble("discounted_price", 0.0d));
        } else {
            setDiscountedPrice(jSONObject.optDouble("discountedPrice", 0.0d));
        }
        if (jSONObject.has("dooolyVipPrice")) {
            setDooolyVipPrice(jSONObject.optDouble("dooolyVipPrice", 0.0d));
        }
        if (jSONObject.has("album_price")) {
            setAlbumPrice(jSONObject.optDouble("album_price", 0.0d));
        } else {
            setAlbumPrice(jSONObject.optDouble("albumPrice", 0.0d));
        }
        if (jSONObject.has("album_discounted_price")) {
            setAlbumDiscountedPrice(jSONObject.optDouble("album_discounted_price", 0.0d));
        } else {
            setAlbumDiscountedPrice(jSONObject.optDouble("albumDiscountedPrice", 0.0d));
        }
        if (jSONObject.has("score")) {
            setScore(jSONObject.optDouble("score", 0.0d));
        } else if (jSONObject.has("commentScore")) {
            setScore(jSONObject.optDouble("commentScore", 0.0d));
        }
        setAuthor(jSONObject.optString("author", ""));
        setAuthorized(jSONObject.optBoolean(com.ximalaya.ting.android.host.xdcs.a.b.IS_AUTHORIZED));
        setCommented(jSONObject.optBoolean("isCommented"));
        if (jSONObject.has("price_type_id")) {
            setPriceTypeId(jSONObject.optInt("price_type_id"));
        } else {
            setPriceTypeId(jSONObject.optInt("priceTypeId"));
        }
        setTotalTrackCount(jSONObject.optInt("totalTrackCount"));
        if (jSONObject.has("price_unit_per_album")) {
            setPriceUnit(jSONObject.optString("price_unit_per_album"));
        } else {
            setPriceUnit(jSONObject.optString("priceUnit"));
        }
        if (jSONObject.has("display_price_with_unit")) {
            setDisplayPrice(jSONObject.optString("display_price_with_unit"));
        } else {
            setDisplayPrice(jSONObject.optString("displayPrice"));
        }
        if (jSONObject.has("display_discounted_price_with_unit")) {
            setDisplayDiscountedPrice(jSONObject.optString("display_discounted_price_with_unit"));
        } else {
            setDisplayDiscountedPrice(jSONObject.optString("displayDiscountedPrice"));
        }
        setPlayTrackId(jSONObject.optLong("playTrackId"));
        setCoverLargePop(jSONObject.optString("coverLargePop"));
        if (jSONObject.has("price_types") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("price_types")) != null) {
            setFreeTrackCount(jSONObjectOptJSONObject.optInt("free_track_count"));
            setPriceUnit(jSONObjectOptJSONObject.optString("price_unit"));
            setPriceTypeId(jSONObjectOptJSONObject.optInt("price_type_id"));
            setPrice(jSONObjectOptJSONObject.optDouble(com.ximalaya.ting.android.host.xdcs.a.b.PRICE));
            setTotalTrackCount(jSONObjectOptJSONObject.optInt("total_track_count"));
            setDescription(jSONObjectOptJSONObject.optString(Message.DESCRIPTION));
            setFreeTrackIds(jSONObjectOptJSONObject.optString("free_track_ids"));
            setDiscountedPrice(jSONObjectOptJSONObject.optDouble("discounted_price"));
        }
        setShowFeedButton(jSONObject.optBoolean("showFeedButton"));
        setShowCommentAlert(jSONObject.optBoolean("showCommentAlert"));
        setCommentAlertMsg(jSONObject.optString("commentAlertMsg"));
        if (jSONObject.has("activityTag")) {
            setActivityTag(jSONObject.optString("activityTag"));
        } else if (jSONObject.has("activityLabel")) {
            setActivityTag(jSONObject.optString("activityLabel"));
        }
        if (jSONObject.has("subscribesCounts")) {
            setSubscribeCount(jSONObject.optLong("subscribesCounts", 0L));
        } else {
            setSubscribeCount(jSONObject.optLong("subscribeCount", 0L));
        }
        if (jSONObject.has("isDraft")) {
            this.isDraft = jSONObject.optBoolean("isDraft");
        }
        if (jSONObject.has("unReadAlbumCommentCount")) {
            setUnReadAlbumCommentCount(jSONObject.optInt("unReadAlbumCommentCount", 0));
        }
        if (jSONObject.has("canShareAndStealListen")) {
            setCanShareAndStealListen(jSONObject.optBoolean("canShareAndStealListen"));
        }
        if (jSONObject.has("isSupportCoupon")) {
            setSupportCoupon(jSONObject.optBoolean("isSupportCoupon"));
        }
        if (jSONObject.has("hasWiretapped")) {
            setHasWiretapped(jSONObject.optBoolean("hasWiretapped"));
        }
        if (jSONObject.has("cpsProductCommission")) {
            setCpsProductCommission(jSONObject.optDouble("cpsProductCommission"));
        }
        if (jSONObject.has("isCpsProductExist")) {
            setCpsProductExist(jSONObject.optBoolean("isCpsProductExist"));
        }
        if (jSONObject.has("cpsPromotionRate")) {
            setCpsPromotionRate(jSONObject.optDouble("cpsPromotionRate"));
        }
        if (jSONObject.has("merchantOrderNo")) {
            setMerchantOrderNo(jSONObject.optString("merchantOrderNo"));
        }
        if (jSONObject.has("refundId")) {
            setRefundId(jSONObject.optLong("refundId"));
        }
        if (jSONObject.has("refundStatusId")) {
            setRefundStatusId(jSONObject.optInt("refundStatusId"));
        }
        if (jSONObject.has("commentStatusId")) {
            setCommentStatusId(jSONObject.optInt("commentStatusId"));
        }
        if (jSONObject.has("refundSupportType")) {
            setRefundSupportType(jSONObject.optInt("refundSupportType"));
        } else if (jSONObject.has("refund_support_type")) {
            setRefundSupportType(jSONObject.optInt("refund_support_type"));
        }
        if (jSONObject.has("infoType")) {
            setInfoType(jSONObject.optString("infoType"));
        }
        if (jSONObject.has("categoryTag")) {
            setCategoryTag(jSONObject.optString("categoryTag"));
        } else if (jSONObject.has(CommandMessage.TYPE_TAGS) && (jSONArrayOptJSONArray = jSONObject.optJSONArray(CommandMessage.TYPE_TAGS)) != null && jSONArrayOptJSONArray.length() > 0) {
            setCategoryTag(jSONArrayOptJSONArray.getString(0));
        }
        setColumnType(jSONObject.optInt("columnType"));
        setVipPrice(jSONObject.optDouble("vipPrice", 0.0d));
        setDisplayVipPrice(jSONObject.optString("displayVipPrice"));
        setVip(jSONObject.optBoolean("isVip"));
        if (jSONObject.has("isVipFree")) {
            setVipFree(jSONObject.optBoolean("isVipFree"));
        } else if (jSONObject.has("vipFree")) {
            setVipFree(jSONObject.optBoolean("vipFree"));
        }
        setBuyForGift(jSONObject.optBoolean("isBuyForGift"));
        setHasRecs(jSONObject.optBoolean("hasRecs"));
        if (jSONObject.has("isNoCopyright")) {
            setNoCopyright(jSONObject.optBoolean("isNoCopyright"));
        }
        setOutline(jSONObject.optString("outline", ""));
        setNextUpdateDes(jSONObject.optString("nextUpdateDes", ""));
        if (jSONObject.has("highLightTitle2")) {
            setHighLightTitle2(jSONObject.optString("highLightTitle2", ""));
        }
        if (jSONObject.has("highLightTitle")) {
            setHighLightTitle(jSONObject.optString("highLightTitle", ""));
        }
        if (jSONObject.has("adInfo")) {
            try {
                this.adInfo = (AnchorAlbumAd) new Gson().fromJson(jSONObject.optString("adInfo"), AnchorAlbumAd.class);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (jSONObject.has("name")) {
            setAlbumTitle(jSONObject.optString("name", ""));
        }
        if (jSONObject.has("materialType")) {
            setMaterialType(jSONObject.optString("materialType", ""));
        }
        if (jSONObject.has("playCount")) {
            setPlayCount(jSONObject.optLong("playCount", -1L));
        }
        if (jSONObject.has("roomId")) {
            setRoomId(jSONObject.optLong("roomId", -1L));
        }
        if (jSONObject.has(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORYNAME)) {
            setCategoryTag(jSONObject.optString(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORYNAME, ""));
        }
        if (jSONObject.has("recInfo")) {
            try {
                this.recInfo = (r) new Gson().fromJson(jSONObject.optString("recInfo"), r.class);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (jSONObject.has(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID)) {
            setTrackId(jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, 0L));
        }
        setShareSupportType(jSONObject.optInt("shareSupportType"));
        if (jSONObject.has("vipFreeType")) {
            this.vipFreeType = jSONObject.getInt("vipFreeType");
        }
        if (jSONObject.has("originalStatus")) {
            setOriginalStatus(jSONObject.optInt("originalStatus"));
        }
        if (jSONObject.has("isOfficialPublish")) {
            setOfficialPublish(jSONObject.getBoolean("isOfficialPublish"));
        }
        if (jSONObject.has("contractStatus")) {
            setOfficialPublish(jSONObject.optInt("contractStatus") == 1);
        }
        if (jSONObject.has("isVideo")) {
            setVideo(jSONObject.getBoolean("isVideo"));
        }
        if (jSONObject.has("intro")) {
            this.intro = jSONObject.optString("intro");
        }
        if (jSONObject.has("isAutoBuy")) {
            this.isAutoBuy = jSONObject.optBoolean("isAutoBuy");
        }
        if (jSONObject.has("clickInfo")) {
            setClickInfo(new AlbumClickInfo(jSONObject.optJSONObject("clickInfo")));
        }
        if (jSONObject.has("realLink")) {
            setRealLink(jSONObject.optString("realLink"));
        }
        if (jSONObject.has("subscribeStatus")) {
            setFavorite(jSONObject.optBoolean("subscribeStatus"));
        }
        if (jSONObject.has("vipResource")) {
            try {
                this.wholeAlbumVipButtonSource = (com.ximalaya.ting.android.host.model.setting.c) new Gson().fromJson(jSONObject.optString("vipResource"), com.ximalaya.ting.android.host.model.setting.c.class);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        if (jSONObject.has("albumFreeToPaidInfo")) {
            try {
                this.albumFreeToPaidInfo = (com.ximalaya.ting.android.host.model.play.b) new Gson().fromJson(jSONObject.optString("albumFreeToPaidInfo"), com.ximalaya.ting.android.host.model.play.b.class);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        } else if (jSONObject.has("activateReminder")) {
            try {
                this.albumFreeToPaidInfo = new com.ximalaya.ting.android.host.model.play.b();
                this.albumFreeToPaidInfo.activateReminder = (com.ximalaya.ting.android.host.model.play.b.a) new Gson().fromJson(jSONObject.optString("activateReminder"), com.ximalaya.ting.android.host.model.play.b.a.class);
            } catch (Exception e5) {
                e5.printStackTrace();
            }
        }
        if (jSONObject.has("isFollowing")) {
            setFollowing(jSONObject.optBoolean("isFollowing"));
        }
        if (jSONObject.has("albumIntroduces")) {
            setAlbumIntroduces(parseJsonArray(jSONObject.optJSONArray("albumIntroduces"), String.class));
        }
        if (jSONObject.has("subscriptionItemId")) {
            setSubscriptionItemId(jSONObject.optString("subscriptionItemId"));
        }
        if (jSONObject.has("subscriptionProductId")) {
            setSubscriptionProductId(jSONObject.optString("subscriptionProductId"));
        }
        if (jSONObject.has("coverPathHighClear")) {
            setCoverPathHighClear(jSONObject.optString("coverPathHighClear"));
        }
        if (jSONObject.has("ageLevel")) {
            setAgeLevel(jSONObject.optInt("ageLevel"));
        }
        if (jSONObject.has("vipFirstStatus")) {
            this.vipPriorListenStatus = jSONObject.optInt("vipFirstStatus");
        }
        if (jSONObject.has("campTags")) {
            setTrainingCampTags(jSONObject.optJSONArray("campTags"));
        }
        if (!jSONObject.has("campGroups") || (jSONArrayOptJSONArray2 = jSONObject.optJSONArray("campGroups")) == null || jSONArrayOptJSONArray2.length() <= 0) {
            return;
        }
        this.campGroupId = jSONArrayOptJSONArray2.optLong(0);
    }

    public void parseAlbumDetail(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        if (jSONObject.has(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID)) {
            setId(jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID));
        }
        setAlbumIntro(jSONObject.optString("intro", ""));
        if (jSONObject.has("introRich")) {
            setIntroRich(jSONObject.optString("introRich"));
        } else {
            setIntroRich(jSONObject.optString("richIntro"));
        }
        if (jSONObject.has("shortIntroRich")) {
            setShortIntroRich(jSONObject.optString("shortIntroRich"));
        }
        setAlbumTags(jSONObject.optString(CommandMessage.TYPE_TAGS, ""));
        if (jSONObject.has("showTagList")) {
            String strOptString = jSONObject.optString("showTagList");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(strOptString);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                if (jSONObject2 != null) {
                    v vVar = new v();
                    vVar.setTagId(jSONObject2.optInt("tagId"));
                    vVar.setTagName(jSONObject2.optString("tagName"));
                    String strOptString2 = jSONObject2.optString("metadataValueList");
                    if (!TextUtils.isEmpty(strOptString2)) {
                        JSONArray jSONArray2 = new JSONArray(strOptString2);
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                            if (jSONArray2.getString(i2) != null) {
                                arrayList2.add(new com.ximalaya.ting.android.host.model.search.i(jSONArray2.getString(i2)));
                            }
                        }
                        vVar.setMetadataList(arrayList2);
                    }
                    arrayList.add(vVar);
                }
            }
            setTagResults(arrayList);
        }
    }

    public void parseAlbumUserInfo(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        Announcer announcer = new Announcer();
        announcer.setNickname(jSONObject.optString("nickname", ""));
        announcer.setAnnouncerId(jSONObject.optLong(Oauth2AccessToken.KEY_UID, -1L));
        announcer.setFollowerCount(jSONObject.optInt("followers", -1));
        announcer.setVerified(jSONObject.optBoolean("isVerified", false));
        announcer.setAvatarUrl(jSONObject.optString("smallLogo", ""));
        announcer.setAnchorGrade(jSONObject.optInt("anchorGrade", -1));
        announcer.setVerifyType(jSONObject.optInt("verifyType", -1));
        setAnnouncer(announcer);
        setFollowed(jSONObject.optBoolean("isFollowed", false));
        if (jSONObject.has("personalSignature")) {
            setAnouncerIntro(jSONObject.optString("personalSignature", ""));
        } else {
            setAnouncerIntro(jSONObject.optString("personDescribe", ""));
        }
        if (jSONObject.has("liveStatus")) {
            setLiveStatus(jSONObject.optInt("liveStatus"));
        }
        if (jSONObject.has("liveRoomId")) {
            setLiveRoomId(jSONObject.optLong("liveRoomId"));
        }
    }

    public void parseAlbumComments(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        setAlbumComments(new b(jSONObject));
    }

    public void parseAlbumRec(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            setAlbumRecommends(new g(jSONObject));
        } else {
            setAlbumRecommends(null);
        }
    }

    public void parseAlbumPageNewContents(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        this.albumPageNewContents = new f();
        this.albumPageNewContents.setListenedUserLogos(parseJsonArray(jSONObject.optJSONArray("listenedUserLogos"), String.class));
        this.albumPageNewContents.setPageListTracks(parsePageListTracks(jSONObject.optJSONObject("tracks")));
        this.albumPageNewContents.setSuitable(jSONObject.optString("suitable"));
        this.albumPageNewContents.setAchieve(jSONObject.optString("achieve"));
        this.albumPageNewContents.setBuyNotes(jSONObject.optString("buyNotes"));
        this.albumPageNewContents.setOther_title(jSONObject.optString("other_title"));
        this.albumPageNewContents.setOther_content(jSONObject.optString("other_content"));
        this.albumPageNewContents.setIntroRich(jSONObject.optString("introRich"));
        this.albumPageNewContents.setPersonalDescription(jSONObject.optString("personalDescription"));
        this.albumPageNewContents.setFreeTrackList(parseTracksIndependent(jSONObject.optJSONObject("freeTracks")));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("newContents");
        if (jSONObjectOptJSONObject != null) {
            setPageId(jSONObjectOptJSONObject.optInt("pageId"));
            setPageSize(jSONObjectOptJSONObject.optInt("pageSize"));
        }
        this.albumPageNewContents.setNewContents(parseTracksIndependent(jSONObjectOptJSONObject));
        this.albumPageNewContents.setDetailCoverPath(jSONObject.optString("detailCoverPath"));
        this.albumPageNewContents.setIndustryRecommend(jSONObject.optString("industryRecommend"));
        this.albumPageNewContents.setStaff(jSONObject.optString("staff"));
        this.albumPageNewContents.setCampServiceIntro(jSONObject.optString("campServiceIntro"));
        if (jSONObject.has("comments")) {
            this.albumPageNewContents.setHotComments(new b(jSONObject.optJSONObject("comments")));
        }
        if (jSONObject.has("otherPayAlbum")) {
            parseAlbumRec(jSONObject.optJSONObject("otherPayAlbum"));
        }
        if (jSONObject.has("trailerTracks")) {
            this.albumPageNewContents.setTrailerTracks(parseTracksIndependent(jSONObject.optJSONObject("trailerTracks")));
        }
    }

    private q<Track> parsePageListTracks(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        q<Track> qVar = new q<>();
        qVar.setPageSize(jSONObject.optInt("pageSize"));
        if (jSONObject.has("maxPageId")) {
            qVar.setTotalPage(jSONObject.optInt("maxPageId"));
        } else if (jSONObject.has("totalPage")) {
            qVar.setTotalPage(jSONObject.optInt("totalPage"));
        }
        qVar.setTotalCount(jSONObject.optInt("totalCount"));
        qVar.setPageNo(jSONObject.optInt(jSONObject.has("pageId") ? "pageId" : "pageNo"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(jSONObject.has("result") ? "result" : "list");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    arrayList.add(new TrackM(strOptString));
                }
            }
            qVar.setResult(arrayList);
        }
        return qVar;
    }

    public void parseSimpleAlbum(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        setAuthorized(jSONObject.optBoolean(com.ximalaya.ting.android.host.xdcs.a.b.IS_AUTHORIZED));
        setId(jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID));
        setUid(jSONObject.optLong(Oauth2AccessToken.KEY_UID));
        setIsPaid(jSONObject.optBoolean(com.ximalaya.ting.android.host.xdcs.a.b.IS_PAID));
        setPriceTypeId(jSONObject.optInt("priceTypeId"));
        setAlbumTitle(jSONObject.optString(Message.TITLE));
        if (jSONObject.has("priceTypeEnum")) {
            setPriceTypeEnum(jSONObject.optInt("priceTypeEnum", 0));
        } else {
            setPriceTypeEnum(jSONObject.optInt("price_type_enum", 0));
        }
        setCoverUrlSmall(jSONObject.optString("coverSmall"));
        setCoverUrlMiddle(jSONObject.optString("coverMiddle"));
        setCoverUrlLarge(jSONObject.optString("coverLarge"));
        setIncludeTrackCount(jSONObject.optLong("tracks", -1L));
        setFavorite(jSONObject.optBoolean("isFavorite"));
        setCreatedAt(jSONObject.optLong("createdAt", -1L));
        setUpdatedAt(jSONObject.optLong("updatedAt", -1L));
        setLastUptrackAt(jSONObject.optString("lastUptrackAt"));
        setPlayCount(jSONObject.optLong("playTimes"));
        setIfShowBubble(jSONObject.optBoolean("ifShowBubble", true));
        if (jSONObject.has("serialState")) {
            setSerialState(jSONObject.optInt("serialState"));
        } else if (jSONObject.has("serializeStatus")) {
            setSerialState(jSONObject.optInt("serializeStatus"));
        }
        setNoCopyright(jSONObject.optBoolean("isNoCopyright"));
        this.isAuthorizedMember = !this.ifShowBubble;
        setLastUptrackTitle(jSONObject.optString("lastUptrackTitle"));
        if (jSONObject.has("tagList")) {
            setAlbumTags(jSONObject.optString("tagList"));
        }
        if (jSONObject.has("customSubTitle")) {
            setCustomTitle(jSONObject.optString("customSubTitle"));
        }
        if (jSONObject.has("intro")) {
            setIntro(jSONObject.optString("intro"));
        }
        if (jSONObject.has("introRich")) {
            setIntroRich(jSONObject.optString("introRich"));
        }
        setGoToAlbumPresalePageVersion(jSONObject.optInt("goToAlbumPresalePageVersion", 0));
        if (jSONObject.has("ageLevel")) {
            setAgeLevel(jSONObject.optInt("ageLevel"));
        }
    }

    public void parseRedPack(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        setHasRedPack(jSONObject.optBoolean("hasRedPack"));
        setRedPackCount(jSONObject.optInt("redPackCount"));
    }

    public int getUnReadAlbumCommentCount() {
        return this.unReadAlbumCommentCount;
    }

    public void setUnReadAlbumCommentCount(int i) {
        this.unReadAlbumCommentCount = i;
    }

    public boolean isCanShareAndStealListen() {
        return this.canShareAndStealListen;
    }

    public void setCanShareAndStealListen(boolean z) {
        this.canShareAndStealListen = z;
    }

    public boolean isSupportCoupon() {
        return this.isSupportCoupon;
    }

    public void setSupportCoupon(boolean z) {
        this.isSupportCoupon = z;
    }

    public boolean isHasWiretapped() {
        return this.hasWiretapped;
    }

    public void setHasWiretapped(boolean z) {
        this.hasWiretapped = z;
    }

    public String getRecAlbumsPanelTitle() {
        return this.recAlbumsPanelTitle;
    }

    public void setRecAlbumsPanelTitle(String str) {
        this.recAlbumsPanelTitle = str;
    }

    public boolean isCpsProductExist() {
        return this.isCpsProductExist;
    }

    public void setCpsProductExist(boolean z) {
        this.isCpsProductExist = z;
    }

    public double getCpsPromotionRate() {
        return this.cpsPromotionRate;
    }

    public void setCpsPromotionRate(double d) {
        this.cpsPromotionRate = d;
    }

    public double getCpsProductCommission() {
        return this.cpsProductCommission;
    }

    public void setCpsProductCommission(double d) {
        this.cpsProductCommission = d;
    }

    private void parseSearchRecommendAlbum(JSONObject jSONObject) throws JSONException {
        String strOptString = jSONObject.optString("trackDocs");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        JSONArray jSONArray = new JSONArray(strOptString);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            if (jSONObject2 != null && jSONObject2.has("id") && jSONObject2.has(Message.TITLE)) {
                TrackM trackM = new TrackM();
                trackM.setDataId(jSONObject2.optInt("id"));
                trackM.setTrackTitle(jSONObject2.optString(Message.TITLE));
                if (jSONObject2.has("duration")) {
                    trackM.setDuration(jSONObject2.optInt("duration"));
                }
                if (jSONObject2.has("is_paid")) {
                    trackM.setPaid(jSONObject2.optBoolean("is_paid"));
                }
                if (jSONObject2.has("is_free")) {
                    trackM.setFree(jSONObject2.optBoolean("is_free"));
                }
                arrayList.add(trackM);
            }
        }
        setTracks(arrayList);
    }

    public com.ximalaya.ting.android.host.data.model.d.b getAttentionModel() {
        return this.attentionModel;
    }

    public void setAttentionModel(com.ximalaya.ting.android.host.data.model.d.b bVar) {
        this.attentionModel = bVar;
    }

    public com.ximalaya.ting.android.host.model.k.a getGroupInfo() {
        return this.groupInfo;
    }

    public void setGroupInfo(com.ximalaya.ting.android.host.model.k.a aVar) {
        this.groupInfo = aVar;
    }

    public String getInfoType() {
        return this.infoType;
    }

    public void setInfoType(String str) {
        this.infoType = str;
    }

    public int getIndexOfList() {
        return this.indexOfList;
    }

    public void setIndexOfList(int i) {
        this.indexOfList = i;
    }

    public String getTimeline() {
        return this.timeline;
    }

    public void setTimeline(String str) {
        this.timeline = str;
    }

    public int getColumnType() {
        return this.columnType;
    }

    public void setColumnType(int i) {
        this.columnType = i;
    }

    public boolean isBuyForGift() {
        return this.isBuyForGift;
    }

    public void setBuyForGift(boolean z) {
        this.isBuyForGift = z;
    }

    public SpannableString getSpannablePrice() {
        SpannableString spannableString = this.mSpannablePriceStr;
        if (spannableString != null) {
            return spannableString;
        }
        double d = this.discountedPrice;
        if (d < 0.01d) {
            this.mSpannablePriceStr = new SpannableString("");
        } else {
            String strValueOf = String.valueOf(d);
            if (strValueOf.endsWith(".0")) {
                strValueOf = strValueOf.substring(0, strValueOf.length() - 2);
            }
            String str = strValueOf + " ";
            this.mSpannablePriceStr = new SpannableString(str + this.priceUnit);
            this.mSpannablePriceStr.setSpan(new AbsoluteSizeSpan(14, true), 0, str.length(), 33);
            this.mSpannablePriceStr.setSpan(new ForegroundColorSpan(Color.parseColor("#FF4612")), 0, str.length(), 33);
            this.mSpannablePriceStr.setSpan(new AbsoluteSizeSpan(10, true), str.length(), this.mSpannablePriceStr.length(), 33);
        }
        return this.mSpannablePriceStr;
    }

    public e getAlbumLiveInfo() {
        return this.albumLiveInfo;
    }

    public void setAlbumLiveInfo(e eVar) {
        this.albumLiveInfo = eVar;
    }

    public n getGdtAd() {
        return this.gdtAd;
    }

    public void setGdtAd(n nVar) {
        this.gdtAd = nVar;
    }

    public int getLiveStatus() {
        return this.liveStatus;
    }

    public void setLiveStatus(int i) {
        this.liveStatus = i;
    }

    public long getLiveRoomId() {
        return this.liveRoomId;
    }

    public void setLiveRoomId(long j) {
        this.liveRoomId = j;
    }

    public boolean isHasRecs() {
        return this.hasRecs;
    }

    public void setHasRecs(boolean z) {
        this.hasRecs = z;
    }

    public boolean isOfflineHidden() {
        return this.isOfflineHidden;
    }

    public void setOfflineHidden(boolean z) {
        this.isOfflineHidden = z;
    }

    public void setDraft(boolean z) {
        this.isDraft = z;
    }

    public void setCategoryTag(String str) {
        this.categoryTag = str;
    }

    public String getCategoryTag() {
        return this.categoryTag;
    }

    public AnchorAlbumAd getAdInfo() {
        return this.adInfo;
    }

    public void setAdInfo(AnchorAlbumAd anchorAlbumAd) {
        this.adInfo = anchorAlbumAd;
    }

    @Override // com.ximalaya.ting.android.opensdk.model.album.Album
    public String getAlbumTitle() {
        AnchorAlbumAd anchorAlbumAd = this.adInfo;
        if (anchorAlbumAd != null && !TextUtils.isEmpty(anchorAlbumAd.getName())) {
            return this.adInfo.getName();
        }
        return super.getAlbumTitle();
    }

    @Override // com.ximalaya.ting.android.opensdk.model.album.Album
    public String getCoverUrlSmall() {
        AnchorAlbumAd anchorAlbumAd = this.adInfo;
        if (anchorAlbumAd != null && !TextUtils.isEmpty(anchorAlbumAd.getImageUrl())) {
            return this.adInfo.getImageUrl();
        }
        return super.getCoverUrlSmall();
    }

    @Override // com.ximalaya.ting.android.opensdk.model.album.Album
    public String getCoverUrlLarge() {
        AnchorAlbumAd anchorAlbumAd = this.adInfo;
        if (anchorAlbumAd != null && !TextUtils.isEmpty(anchorAlbumAd.getImageUrl())) {
            return this.adInfo.getImageUrl();
        }
        return super.getCoverUrlLarge();
    }

    @Override // com.ximalaya.ting.android.opensdk.model.album.Album
    public String getAlbumIntro() {
        AnchorAlbumAd anchorAlbumAd = this.adInfo;
        if (anchorAlbumAd != null && !TextUtils.isEmpty(anchorAlbumAd.getDescription())) {
            return this.adInfo.getDescription();
        }
        return super.getAlbumIntro();
    }

    @Override // com.ximalaya.ting.android.opensdk.model.album.Album
    public String getCoverUrlMiddle() {
        AnchorAlbumAd anchorAlbumAd = this.adInfo;
        if (anchorAlbumAd != null && !TextUtils.isEmpty(anchorAlbumAd.getImageUrl())) {
            return this.adInfo.getImageUrl();
        }
        return super.getCoverUrlMiddle();
    }

    public boolean isNoCopyright() {
        return this.isNoCopyright;
    }

    public void setNoCopyright(boolean z) {
        this.isNoCopyright = z;
    }

    public String getOutline() {
        return this.outline;
    }

    public void setOutline(String str) {
        this.outline = str;
    }

    public String getNextUpdateDes() {
        return this.nextUpdateDes;
    }

    public void setNextUpdateDes(String str) {
        this.nextUpdateDes = str;
    }

    public boolean isCurrentAdStatue() {
        return this.currentAdStatue;
    }

    public void setCurrentAdStatue(boolean z) {
        this.currentAdStatue = z;
    }

    public String getMaterialType() {
        return this.materialType;
    }

    public void setMaterialType(String str) {
        this.materialType = str;
    }

    @Override // com.ximalaya.ting.android.opensdk.model.album.Album
    public String getValidCover() {
        if (!TextUtils.isEmpty(getCoverUrlLarge())) {
            return getCoverUrlLarge();
        }
        if (TextUtils.isEmpty(getCoverUrlMiddle())) {
            return !TextUtils.isEmpty(getCoverUrlSmall()) ? getCoverUrlSmall() : "";
        }
        return getCoverUrlMiddle();
    }

    public long getRoomId() {
        return this.roomId;
    }

    public void setRoomId(long j) {
        this.roomId = j;
    }

    public r getRecInfo() {
        return this.recInfo;
    }

    public void setRecInfo(r rVar) {
        this.recInfo = rVar;
    }

    public long getTrackId() {
        return this.trackId;
    }

    public void setTrackId(long j) {
        this.trackId = j;
    }

    public String getLastUptrackTitle() {
        return this.lastUptrackTitle;
    }

    public void setLastUptrackTitle(String str) {
        this.lastUptrackTitle = str;
    }

    public int getShareSupportType() {
        return this.shareSupportType;
    }

    public void setShareSupportType(int i) {
        this.shareSupportType = i;
    }

    public boolean isShowCommunity() {
        return this.isShowCommunity;
    }

    public CommunityInfo getCommunityInfo() {
        return this.communityInfo;
    }

    public Map<String, Object> getExtras() {
        if (this.extras == null) {
            this.extras = new android.support.v4.f.a();
        }
        return this.extras;
    }

    public int getVipFreeType() {
        return this.vipFreeType;
    }

    public String getIntro() {
        return this.intro;
    }

    public void setIntro(String str) {
        this.intro = str;
    }

    public boolean isAutoBuy() {
        return this.isAutoBuy;
    }

    public void setAutoBuy(boolean z) {
        this.isAutoBuy = z;
    }

    public AlbumClickInfo getClickInfo() {
        return this.clickInfo;
    }

    public void setClickInfo(AlbumClickInfo albumClickInfo) {
        this.clickInfo = albumClickInfo;
    }

    public long getChannelId() {
        return this.channelId;
    }

    public void setChannelId(long j) {
        this.channelId = j;
    }

    public com.ximalaya.ting.android.host.model.setting.c getWholeAlbumVipButtonSource() {
        return this.wholeAlbumVipButtonSource;
    }

    public String getCategory() {
        return this.category;
    }

    public void setCategory(String str) {
        this.category = str;
    }

    public String getSalePoint() {
        return this.salePoint;
    }

    public void setSalePoint(String str) {
        this.salePoint = str;
    }

    public String getSalePointPopup() {
        return this.salePointPopup;
    }

    public void setSalePointPopup(String str) {
        this.salePointPopup = str;
    }

    public j getMusicArtistInfo() {
        return this.musicArtistInfo;
    }

    public void setMusicArtistInfo(j jVar) {
        this.musicArtistInfo = jVar;
    }

    public boolean gotoWholeAlbumNew() {
        return this.goToAlbumPresalePageVersion > 0;
    }

    public int getGoToAlbumPresalePageVersion() {
        return this.goToAlbumPresalePageVersion;
    }

    public void setGoToAlbumPresalePageVersion(int i) {
        this.goToAlbumPresalePageVersion = i;
    }

    public s getRecommendAlbumInfo() {
        return this.recommendAlbumInfo;
    }

    public void setRecommendAlbumInfo(s sVar) {
        this.recommendAlbumInfo = sVar;
    }

    public boolean isFollowing() {
        return this.isFollowing;
    }

    public void setFollowing(boolean z) {
        this.isFollowing = z;
    }

    public c getAlbumGuideVipResourceInfo() {
        return this.albumGuideVipResourceInfo;
    }

    public com.ximalaya.ting.android.host.model.l.d getVipResourceInfo() {
        return this.vipResourceInfo;
    }

    public d getListGuideVipResourceModel() {
        return this.listGuideVipResourceModel;
    }

    public int getOriginalStatus() {
        return this.originalStatus;
    }

    public void setOriginalStatus(int i) {
        this.originalStatus = i;
    }

    public boolean isOriginal() {
        return this.originalStatus == 1;
    }

    public boolean canShowOriginalTag() {
        if (allowShowOriginalTag()) {
            return isOriginal();
        }
        return false;
    }

    public static boolean allowShowOriginalTag() {
        return com.ximalaya.ting.android.configurecenter.d.Hu().getBool("tob", "original", true);
    }

    public boolean isOfficialPublish() {
        return this.isOfficialPublish;
    }

    public void setOfficialPublish(boolean z) {
        this.isOfficialPublish = z;
    }

    public boolean isVideo() {
        return this.isVideo;
    }

    public void setVideo(boolean z) {
        this.isVideo = z;
    }

    public AlbumCategoryRankInfo getAlbumCategoryRankInfo() {
        return this.albumCategoryRankInfo;
    }

    public void setAlbumCategoryRankInfo(AlbumCategoryRankInfo albumCategoryRankInfo) {
        this.albumCategoryRankInfo = albumCategoryRankInfo;
    }

    public String getCouponActivities() {
        return this.couponActivities;
    }

    public com.ximalaya.ting.android.host.model.play.d getShareFreeListenModel() {
        return this.shareFreeListenModel;
    }

    public int getAlbumType() {
        return this.albumType;
    }

    public void setAlbumType(int i) {
        this.albumType = i;
    }

    public long getPlayCountByAdInfo() {
        AnchorAlbumAd anchorAlbumAd = this.adInfo;
        if (anchorAlbumAd != null && anchorAlbumAd.getSubDataDetail() != null && this.adInfo.getSubDataDetail().getNum() != 0) {
            return this.adInfo.getSubDataDetail().getNum();
        }
        return getPlayCount();
    }

    public l getEbookInfo() {
        return this.ebookInfo;
    }

    public void setEbookInfo(l lVar) {
        this.ebookInfo = lVar;
    }

    public void setExtras(Map<String, Object> map) {
        this.extras = map;
    }

    private void setTrainingCampTags(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            this.trainingCampTags = new ArrayList(jSONArray.length());
            for (int i = 0; i < jSONArray.length(); i++) {
                this.trainingCampTags.add(jSONArray.optString(i));
            }
            return;
        }
        this.trainingCampTags = null;
    }

    public long getCampGroupId() {
        return this.campGroupId;
    }

    public void setCampGroupId(long j) {
        this.campGroupId = j;
    }

    public com.ximalaya.ting.android.host.model.b.c getAnchorStoreInfo() {
        return this.anchorStoreInfo;
    }

    public void setAnchorStoreInfo(com.ximalaya.ting.android.host.model.b.c cVar) {
        this.anchorStoreInfo = cVar;
    }

    public boolean isPrivateListen() {
        return this.isPrivateListen;
    }

    public void setPrivateListen(boolean z) {
        this.isPrivateListen = z;
    }

    public com.ximalaya.ting.android.host.model.ad.o getRecommendAd() {
        return this.recommendAd;
    }

    public void setRecommendAd(com.ximalaya.ting.android.host.model.ad.o oVar) {
        this.recommendAd = oVar;
    }
}
