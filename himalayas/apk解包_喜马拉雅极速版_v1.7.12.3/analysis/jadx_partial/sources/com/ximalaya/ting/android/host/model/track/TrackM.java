package com.ximalaya.ting.android.host.model.track;

import com.coloros.mcssdk.mode.CommandMessage;
import com.coloros.mcssdk.mode.Message;
import com.google.gson.Gson;
import com.google.gson.a.c;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.util.a.j;
import com.ximalaya.ting.android.host.xdcs.a.b;
import com.ximalaya.ting.android.opensdk.model.album.Announcer;
import com.ximalaya.ting.android.opensdk.model.album.SubordinatedAlbum;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.model.track.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class TrackM extends Track {
    private long activityId;
    private String activityName;
    private boolean albumIsDraft;
    private long albumLastUptrackAt;
    private int albumSerialState;
    private long albumUpdateAt;
    private int albums;
    private int allowCommentType;
    private double balanceAmount;
    private String categoryName;

    @c("category_title")
    private String categoryTitle;
    private int commentId;
    private String customCover;
    private String displayVipPrice;
    private long downloadAacSize;
    private String downloadAacUrl;
    private boolean hasSubtitle;
    private long headSkip;
    private int imgStatus;
    private String invitationBrandName;
    private boolean isAutoBuy;
    private boolean isDraft;
    private boolean isFollowed;
    private boolean isNewTrack;
    private boolean isPageTrack;
    private boolean isPublic;
    private boolean isRecommend;
    private boolean isRelay;
    private boolean isRichAudio;
    private boolean isSearchModuleItemClicked;
    private boolean isShowInvitationBrand;
    private boolean isShowRecommendTag;
    private boolean isTop;
    private List<Object> labels;
    private String lyric;
    private int opType;
    private int orderNo;
    private String personDescribe;

    @c("play_path")
    private String playPath;
    private int processState;
    private String ptitle;
    private long rank;
    private String refNickname;
    private String refSmallLogo;
    private long refUid;
    private String richIntro;

    @c("count_share")
    private int sharesCounts;
    private String shortRichIntro;
    private String smallLogo;
    private boolean subscribeStatus;
    private long tailSkip;

    @c("trackRecordAlbumId")
    private long trackRecordAlbumId;

    @c("trackRecordAlbumTitle")
    private String trackRecordAlbumTitle;

    @c("trackRecordId")
    private long trackRecordId;
    private int tracks;

    @c("upload_source")
    private int uploadSource;

    @c("user_source")
    private int userSource;

    @c("verify_type")
    private int verifyType;
    private String videoCover;
    private double vipPrice;

    @c("waveform")
    private String waveform;

    public static <T extends Track> a<T> setTrackTypeInList(a<T> aVar) {
        return aVar;
    }

    public List<Object> getLabels() {
        return this.labels;
    }

    public void setLabels(List<Object> list) {
        this.labels = list;
    }

    public int getImgStatus() {
        return this.imgStatus;
    }

    public void setImgStatus(int i) {
        this.imgStatus = i;
    }

    public String getTrackRecordAlbumTitle() {
        return this.trackRecordAlbumTitle;
    }

    public void setTrackRecordAlbumTitle(String str) {
        this.trackRecordAlbumTitle = str;
    }

    public long getTrackRecordAlbumId() {
        return this.trackRecordAlbumId;
    }

    public void setTrackRecordAlbumId(long j) {
        this.trackRecordAlbumId = j;
    }

    public int getAllowCommentType() {
        return this.allowCommentType;
    }

    public void setAllowCommentType(int i) {
        this.allowCommentType = i;
    }

    public boolean getSubscribeStatus() {
        return this.subscribeStatus;
    }

    public void setSubscribeStatus(boolean z) {
        this.subscribeStatus = z;
    }

    public String getShortRichIntro() {
        return this.shortRichIntro;
    }

    public void setShortRichIntro(String str) {
        this.shortRichIntro = str;
    }

    public boolean isSearchModuleItemClicked() {
        return this.isSearchModuleItemClicked;
    }

    public void setSearchModuleItemClicked(boolean z) {
        this.isSearchModuleItemClicked = z;
    }

    public TrackM() {
        this.allowCommentType = -1;
        setKind("track");
    }

    public TrackM(String str) {
        this();
        try {
            fillProperties(new JSONObject(str));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static <T> List<Track> getTrackList(List<T> list) {
        ArrayList arrayList = new ArrayList();
        for (T t : list) {
            if (t instanceof Track) {
                arrayList.add((Track) t);
            }
        }
        return arrayList;
    }

    public static Track convertToDownloadTrack(Track track) {
        Track track2 = new Track();
        track2.setKind(track.getKind());
        track2.setAnnouncer(track.getAnnouncer());
        track2.setDownloadUrl(track.getDownloadUrl());
        track2.setDataId(track.getDataId());
        track2.setDownloadStatus(-1);
        track2.setAutoPaused(false);
        track2.setTrackTitle(track.getTrackTitle());
        track2.setDuration(track.getDuration());
        track2.setPlayCount(track.getPlayCount());
        track2.setUpdatedAt(track.getUpdatedAt());
        track2.setDownloadedSize(track.getDownloadedSize());
        track2.setDownloadSize(track.getDownloadSize());
        track2.setCreatedAt(track.getCreatedAt());
        track2.setFavoriteCount(track.getFavoriteCount());
        track2.setCommentCount(track.getCommentCount());
        track2.setCoverUrlSmall(track.getCoverUrlSmall());
        track2.setCoverUrlMiddle(track.getCoverUrlMiddle());
        track2.setCoverUrlLarge(track.getCoverUrlLarge());
        track2.setKind("track");
        track2.setOrderNum(track.getOrderNum());
        track2.setPrice(track.getPrice());
        track2.setDiscountedPrice(track.getDiscountedPrice());
        track2.setFree(track.isFree());
        track2.setAuthorized(track.isAuthorized());
        track2.setPaid(track.isPaid());
        track2.setPriceTypeEnum(track.getPriceTypeEnum());
        SubordinatedAlbum album = track.getAlbum();
        if (album != null) {
            album.setCoverUrlLarge(track.getCoverUrlLarge());
            album.setCoverUrlMiddle(track.getCoverUrlMiddle());
            album.setCoverUrlSmall(track.getCoverUrlSmall());
            track2.setAlbum(album);
        }
        return track2;
    }

    public static Track parseTrackByGetDownloadInfo(Track track, String str) throws Exception {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("ret") == 0) {
                return fillProperties(track, jSONObject);
            }
            return null;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Track fillProperties(Track track, JSONObject jSONObject) {
        if (track == null) {
            track = new Track();
        }
        track.setKind("track");
        SubordinatedAlbum album = track.getAlbum();
        if (album == null) {
            album = new SubordinatedAlbum();
        }
        if (jSONObject.has(b.ALBUMID)) {
            album.setAlbumId(jSONObject.optLong(b.ALBUMID));
        }
        if (jSONObject.has("albumTitle")) {
            album.setAlbumTitle(jSONObject.optString("albumTitle"));
        }
        if (jSONObject.has("serialState")) {
            album.setSerializeStatus(jSONObject.optInt("serialState"));
        } else if (jSONObject.has("serializeStatus")) {
            album.setSerializeStatus(jSONObject.optInt("serializeStatus"));
        }
        if (jSONObject.has("albumCoverMiddle")) {
            album.setCoverUrlMiddle(jSONObject.optString("albumCoverMiddle"));
        }
        if (jSONObject.has("albumCoverSmall")) {
            album.setCoverUrlSmall(jSONObject.optString("albumCoverSmall"));
        }
        track.setAlbum(album);
        Announcer announcer = track.getAnnouncer();
        if (announcer == null) {
            announcer = new Announcer();
        }
        if (announcer.getAnnouncerId() == 0) {
            announcer.setAnnouncerId(jSONObject.optLong(Oauth2AccessToken.KEY_UID));
            announcer.setNickname(jSONObject.optString("nickname"));
            announcer.setAvatarUrl(jSONObject.optString("smallLogo"));
            track.setAnnouncer(announcer);
        }
        track.setCoverUrlSmall(jSONObject.optString("coverSmall"));
        track.setDownloadSize(jSONObject.optLong("downloadSize"));
        track.setDownloadUrl(jSONObject.optString("downloadUrl"));
        if (!j.H(jSONObject.optString("downloadAacUrl"))) {
            track.setDownloadUrl(jSONObject.optString("downloadAacUrl"));
        }
        long jOptLong = jSONObject.optLong("downloadAacSize");
        if (jOptLong > 0) {
            track.setDownloadSize(jOptLong);
        }
        track.setTrackTitle(jSONObject.optString(Message.TITLE));
        track.setCreatedAt(jSONObject.optLong("createdAt"));
        track.setDataId(jSONObject.optLong(b.TRACK_ID));
        track.setDuration(jSONObject.optInt("duration"));
        track.setSequenceId(jSONObject.optString("sequnceId"));
        track.setDataId(jSONObject.optLong(b.TRACK_ID));
        track.setPriceTypeEnum(jSONObject.optInt("priceTypeEnum"));
        if (jSONObject.has("orderNo")) {
            track.setOrderNum(jSONObject.optInt("orderNo", -1));
        } else {
            track.setOrderNum(jSONObject.optInt("orderNum", -1));
        }
        track.setPaid(jSONObject.optBoolean(b.IS_PAID));
        track.setFree(jSONObject.optBoolean(b.IS_FREE));
        track.setHighestQualityLevel(jSONObject.optInt("highestQualityLevel"));
        track.setDownloadQualityLevel(jSONObject.optInt("downloadQualityLevel"));
        track.setAuthorized(jSONObject.optBoolean(b.IS_AUTHORIZED));
        track.setAntiLeech(jSONObject.optBoolean("isAntiLeech"));
        return track;
    }

    public static List<Track> convertTrackMList(List<TrackM> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<TrackM> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return arrayList;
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

    public boolean isRecommend() {
        return this.isRecommend;
    }

    public void setRecommend(boolean z) {
        this.isRecommend = z;
    }

    public boolean isShowRecommendTag() {
        return this.isShowRecommendTag;
    }

    public void setShowRecommendTag(boolean z) {
        this.isShowRecommendTag = z;
    }

    public void fillProperties(JSONObject jSONObject) {
        try {
            setType(jSONObject.optInt("type"));
            if (jSONObject.has("sample_duration")) {
                setSampleDuration(jSONObject.optInt("sample_duration", 0));
            } else {
                setSampleDuration(jSONObject.optInt("sampleDuration", 0));
            }
            if (jSONObject.has("ageLevel")) {
                setAgeLevel(jSONObject.optInt("ageLevel"));
            }
            if (jSONObject.has("trackRecordId")) {
                setTrackRecordId(jSONObject.optLong("trackRecordId"));
            }
            if (jSONObject.has("trackRecordAlbumId")) {
                setTrackRecordAlbumId(jSONObject.optLong("trackRecordAlbumId"));
            }
            if (jSONObject.has("trackRecordAlbumTitle")) {
                setTrackRecordAlbumTitle(jSONObject.optString("trackRecordAlbumTitle"));
            }
            setCoverUrlLarge(jSONObject.optString("coverLarge"));
            if (jSONObject.has("coverMiddle")) {
                setCoverUrlMiddle(jSONObject.optString("coverMiddle"));
            } else if (jSONObject.has("coverUrlMiddle")) {
                setCoverUrlMiddle(jSONObject.optString("coverUrlMiddle"));
            }
            setRecommend(jSONObject.optBoolean("is_recommend"));
            setShowRecommendTag(jSONObject.optBoolean("is_show_recommend_tag"));
            if (jSONObject.has("albumImage")) {
                setCoverUrlSmall(jSONObject.optString("albumImage"));
            } else if (jSONObject.has("albumCover")) {
                setCoverUrlSmall(jSONObject.optString("albumCover"));
            }
            if (jSONObject.has("cover_path")) {
                setCoverUrlSmall(jSONObject.optString("cover_path"));
            } else if (jSONObject.has("album_cover_path")) {
                setCoverUrlSmall(jSONObject.optString("album_cover_path"));
            } else if (jSONObject.has("coverPath")) {
                setCoverUrlSmall(jSONObject.optString("coverPath"));
            }
            if (j.H(getCoverUrlSmall()) && jSONObject.has("coverSmall")) {
                setCoverUrlSmall(jSONObject.optString("coverSmall"));
            }
            SubordinatedAlbum subordinatedAlbum = new SubordinatedAlbum();
            if (jSONObject.has("album_id")) {
                subordinatedAlbum.setAlbumId(jSONObject.optLong("album_id"));
            } else if (jSONObject.has(b.ALBUMID)) {
                subordinatedAlbum.setAlbumId(jSONObject.optLong(b.ALBUMID));
            }
            if (jSONObject.has("album_title")) {
                subordinatedAlbum.setAlbumTitle(jSONObject.optString("album_title"));
            } else if (jSONObject.has("albumTitle")) {
                subordinatedAlbum.setAlbumTitle(jSONObject.optString("albumTitle"));
            }
            if (jSONObject.has("serialState")) {
                subordinatedAlbum.setSerializeStatus(jSONObject.optInt("serialState"));
            } else if (jSONObject.has("serializeStatus")) {
                subordinatedAlbum.setSerializeStatus(jSONObject.optInt("serializeStatus"));
            }
            subordinatedAlbum.setCoverUrlLarge(getCoverUrlLarge());
            subordinatedAlbum.setCoverUrlMiddle(getCoverUrlMiddle());
            if (jSONObject.has("albumCoverPath")) {
                subordinatedAlbum.setCoverUrlSmall(jSONObject.optString("albumCoverPath"));
            } else {
                subordinatedAlbum.setCoverUrlSmall(getCoverUrlSmall());
            }
            setAlbum(subordinatedAlbum);
            if (jSONObject.has("comments")) {
                setCommentCount(jSONObject.optInt("comments"));
            } else if (jSONObject.has("commentsCounts")) {
                setCommentCount(jSONObject.optInt("commentsCounts"));
            } else if (jSONObject.has("comments_counts")) {
                setCommentCount(jSONObject.optInt("comments_counts"));
            } else if (jSONObject.has("commentCount")) {
                setCommentCount(jSONObject.optInt("commentCount"));
            }
            if (jSONObject.has("created_at")) {
                setCreatedAt(jSONObject.optLong("created_at"));
            } else if (jSONObject.has("createdAt")) {
                setCreatedAt(jSONObject.optLong("createdAt"));
            }
            if (jSONObject.has("lastUpdateAt")) {
                setUpdatedAt(jSONObject.optLong("lastUpdateAt"));
            } else if (jSONObject.has("updatedAt")) {
                setUpdatedAt(jSONObject.optLong("updatedAt"));
            } else if (jSONObject.has("updated_at")) {
                setUpdatedAt(jSONObject.optLong("updated_at"));
            }
            this.downloadAacSize = jSONObject.optLong("downloadAacSize");
            this.downloadAacUrl = jSONObject.optString("downloadAacUrl");
            setDownloadSize(jSONObject.optLong("downloadSize"));
            setDownloadUrl(jSONObject.optString("downloadUrl"));
            if (!j.H(this.downloadAacUrl)) {
                setDownloadUrl(this.downloadAacUrl);
            }
            if (this.downloadAacSize > 0) {
                setDownloadSize(this.downloadAacSize);
            }
            setDuration(jSONObject.optInt("duration"));
            this.isPublic = jSONObject.optBoolean("isPublic", false);
            if (jSONObject.has("likes")) {
                setFavoriteCount(jSONObject.optInt("likes"));
            } else if (jSONObject.has("favoritesCounts")) {
                setFavoriteCount(jSONObject.optInt("favoritesCounts"));
            } else if (jSONObject.has("followers")) {
                setFavoriteCount(jSONObject.optInt("followers"));
            } else if (jSONObject.has("count_like")) {
                setFavoriteCount(jSONObject.optInt("count_like"));
            } else if (jSONObject.has("favorites_counts")) {
                setFavoriteCount(jSONObject.optInt("favorites_counts"));
            }
            setUid(jSONObject.optLong(Oauth2AccessToken.KEY_UID));
            Announcer announcer = new Announcer();
            announcer.setAnnouncerId(jSONObject.optLong(Oauth2AccessToken.KEY_UID));
            announcer.setNickname(jSONObject.optString("nickname"));
            if (jSONObject.has("avatar")) {
                announcer.setAvatarUrl(jSONObject.optString("avatar"));
            } else if (jSONObject.has("smallLogo")) {
                announcer.setAvatarUrl(jSONObject.optString("smallLogo"));
            }
            this.albums = jSONObject.optInt("albums");
            this.ptitle = jSONObject.optString("ptitle");
            this.tracks = jSONObject.optInt("tracks");
            setLike(jSONObject.optBoolean("isLike"));
            setHasSubtitle(jSONObject.optBoolean("hasSubtitle"));
            this.isFollowed = jSONObject.optBoolean("isFollowed");
            this.personDescribe = jSONObject.optString("personDescribe");
            if (jSONObject.has("userInfo")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString("userInfo"));
                announcer.setAvatarUrl(jSONObject2.optString("smallLogo"));
                if (jSONObject2.optBoolean("is_v")) {
                    announcer.setVerified(jSONObject2.optBoolean("is_v"));
                } else if (jSONObject2.optBoolean("isVerified")) {
                    announcer.setVerified(jSONObject2.optBoolean("isVerified"));
                }
                this.albums = jSONObject2.optInt("albums");
                this.ptitle = jSONObject2.optString("ptitle");
                this.tracks = jSONObject2.optInt("tracks");
                this.isFollowed = jSONObject2.optBoolean("isFollowed");
                setCommentCount(jSONObject2.optInt("followings"));
                this.personDescribe = jSONObject2.optString("personDescribe");
            }
            setAnnouncer(announcer);
            if (jSONObject.has("followings")) {
                setCommentCount(jSONObject.optInt("followings"));
            } else if (jSONObject.has("commentsCounts")) {
                setCommentCount(jSONObject.optInt("commentsCounts"));
            } else if (jSONObject.has("count_comment")) {
                setCommentCount(jSONObject.optInt("count_comment"));
            }
            this.opType = jSONObject.optInt("opType");
            setPlayUrl64M4a(jSONObject.optString("playPathAacv164"));
            setPlayUrl24M4a(jSONObject.optString("playPathAacv224"));
            if (jSONObject.has("playsCounts")) {
                setPlayCount(jSONObject.optInt("playsCounts"));
            } else if (jSONObject.has("playtimes")) {
                setPlayCount(jSONObject.optInt("playtimes"));
            } else if (jSONObject.has("count_play")) {
                setPlayCount(jSONObject.optInt("count_play"));
            } else if (jSONObject.has("plays_counts")) {
                setPlayCount(jSONObject.optInt("plays_counts"));
            } else if (jSONObject.has("playCount")) {
                setPlayCount(jSONObject.optInt("playCount"));
            }
            setPlayUrl32(jSONObject.optString("playPath32"));
            if (jSONObject.has("playUrl32")) {
                setPlayUrl32(jSONObject.optString("playUrl32"));
            } else if (jSONObject.has("play_path_32")) {
                setPlayUrl32(jSONObject.optString("play_path_32"));
            }
            setPlayUrl64(jSONObject.optString("playPath64"));
            if (jSONObject.has("playUrl64")) {
                setPlayUrl64(jSONObject.optString("playUrl64"));
            } else if (jSONObject.has("play_path_64")) {
                setPlayUrl64(jSONObject.optString("play_path_64"));
            }
            this.processState = jSONObject.optInt("processState");
            if (jSONObject.has("shares")) {
                this.sharesCounts = jSONObject.optInt("shares");
            } else if (jSONObject.has("sharesCounts")) {
                this.sharesCounts = jSONObject.optInt("sharesCounts");
            } else if (jSONObject.has("count_share")) {
                this.sharesCounts = jSONObject.optInt("count_share");
            }
            this.smallLogo = jSONObject.optString("smallLogo");
            if (jSONObject.has("trackTitle")) {
                setTrackTitle(jSONObject.optString("trackTitle", ""));
            } else if (jSONObject.has(Message.TITLE)) {
                setTrackTitle(jSONObject.optString(Message.TITLE, ""));
            }
            setDataId(jSONObject.optLong(b.TRACK_ID));
            if (jSONObject.has("id")) {
                setDataId(jSONObject.optLong("id"));
            }
            setSource(jSONObject.optInt("userSource"));
            setTrackTags(jSONObject.optString(CommandMessage.TYPE_TAGS));
            this.activityId = jSONObject.optLong("activityId");
            this.activityName = jSONObject.optString("activityName");
            if (jSONObject.has(b.CATEGORYNAME)) {
                this.categoryName = jSONObject.optString(b.CATEGORYNAME);
            } else if (jSONObject.has(b.CATEGORY)) {
                this.categoryName = jSONObject.optString(b.CATEGORY);
            }
            this.isRelay = jSONObject.optBoolean("isRelay");
            setTrackIntro(jSONObject.optString("intro"));
            this.richIntro = jSONObject.optString("richIntro");
            this.lyric = jSONObject.optString("lyric");
            this.refUid = jSONObject.optLong("refUid");
            this.refNickname = jSONObject.optString("refNickname");
            this.refSmallLogo = jSONObject.optString("refSmallLogo");
            this.commentId = jSONObject.optInt("commentId");
            if (jSONObject.has("user_source")) {
                setUserSource(jSONObject.optInt("user_source"));
            } else if (jSONObject.has("userSource")) {
                setUserSource(jSONObject.optInt("userSource"));
            }
            setTrackTags(jSONObject.optString(CommandMessage.TYPE_TAGS));
            if (jSONObject.has("categoryId")) {
                setCategoryId(jSONObject.optInt("categoryId"));
            } else if (jSONObject.has(b.CATEGORY_ID)) {
                setCategoryId(jSONObject.optInt(b.CATEGORY_ID));
            }
            setCategoryTitle(jSONObject.optString("category_title"));
            setUid(jSONObject.optInt(Oauth2AccessToken.KEY_UID));
            setUploadSource(jSONObject.optInt("upload_source"));
            setWaveform(jSONObject.optString("waveform"));
            setVerifyType(jSONObject.optInt("verify_type"));
            setPlayPath(jSONObject.optString("play_path"));
            setPlayPathHq(jSONObject.optString("playPathHq"));
            if (jSONObject.has("orderNo")) {
                setOrderNum(jSONObject.optInt("orderNo", -1));
            } else {
                setOrderNum(jSONObject.optInt("orderNum", -1));
            }
            if (jSONObject.has("is_paid")) {
                setPaid(jSONObject.optBoolean("is_paid"));
            } else {
                setPaid(jSONObject.optBoolean(b.IS_PAID));
            }
            if (jSONObject.has("isAntiLeech")) {
                setAntiLeech(jSONObject.optBoolean("isAntiLeech"));
            }
            if (jSONObject.has("is_free")) {
                setFree(jSONObject.optBoolean("is_free"));
            } else if (jSONObject.has(b.IS_FREE)) {
                setFree(jSONObject.optBoolean(b.IS_FREE));
            }
            double d = 0.0d;
            if (jSONObject.has(b.PRICE)) {
                double dOptDouble = jSONObject.optDouble(b.PRICE, 0.0d);
                if (dOptDouble == Double.NaN) {
                    dOptDouble = 0.0d;
                }
                setPrice(dOptDouble);
            }
            if (jSONObject.has("discounter_price")) {
                double dOptDouble2 = jSONObject.optDouble("discounter_price", 0.0d);
                if (dOptDouble2 == Double.NaN) {
                    dOptDouble2 = 0.0d;
                }
                setDiscountedPrice(dOptDouble2);
            } else if (jSONObject.has("discountedPrice")) {
                double dOptDouble3 = jSONObject.optDouble("discountedPrice", 0.0d);
                if (dOptDouble3 == Double.NaN) {
                    dOptDouble3 = 0.0d;
                }
                setDiscountedPrice(dOptDouble3);
            }
            if (jSONObject.has("is_authorized")) {
                setAuthorized(jSONObject.optBoolean("is_authorized"));
            } else if (jSONObject.has(b.IS_AUTHORIZED)) {
                setAuthorized(jSONObject.optBoolean(b.IS_AUTHORIZED));
            }
            if (jSONObject.has("authorizedType")) {
                setAuthorizedType(jSONObject.optInt("authorizedType"));
            }
            if (jSONObject.has("balanceAmount")) {
                double dOptDouble4 = jSONObject.optDouble("balanceAmount", 0.0d);
                if (dOptDouble4 == Double.NaN) {
                    dOptDouble4 = 0.0d;
                }
                setBalanceAmount(dOptDouble4);
            }
            if (jSONObject.has("price_type_id")) {
                setPriceTypeId(jSONObject.optInt("price_type_id"));
            } else if (jSONObject.has("priceTypeId")) {
                setPriceTypeId(jSONObject.optInt("priceTypeId"));
            }
            if (jSONObject.has("priceTypeEnum")) {
                setPriceTypeEnum(jSONObject.optInt("priceTypeEnum"));
            } else if (jSONObject.has("price_type_enum")) {
                setPriceTypeEnum(jSONObject.optInt("price_type_enum"));
            }
            if (jSONObject.has("isTrailer")) {
                setTrailer(jSONObject.optBoolean("isTrailer"));
            }
            if (jSONObject.has("vipPrice")) {
                double dOptDouble5 = jSONObject.optDouble("vipPrice", 0.0d);
                if (dOptDouble5 != Double.NaN) {
                    d = dOptDouble5;
                }
                setVipPrice(d);
            }
            setDisplayVipPrice(jSONObject.optString("displayVipPrice"));
            setDraft(jSONObject.optBoolean("isDraft"));
            this.extraa = false;
            setVideo(jSONObject.optBoolean("isVideo"));
            setDraft(jSONObject.optBoolean("isDraft"));
            setTrackStatus(jSONObject.optInt("status"));
            setHasCopyRight(!jSONObject.optBoolean("isNoCopyright"));
            setOrderNo(jSONObject.optInt("orderNo"));
            setRichAudio(jSONObject.optBoolean("isRichAudio"));
            if (jSONObject.has("commentType")) {
                setAllowCommentType(jSONObject.optInt("commentType"));
            }
            if (jSONObject.has("shortRichIntro")) {
                setShortRichIntro(jSONObject.optString("shortRichIntro"));
            }
            if (jSONObject.has("subscribeStatus")) {
                setSubscribeStatus(jSONObject.optBoolean("subscribeStatus"));
            }
            if (jSONObject.has("albumIsDraft")) {
                setAlbumIsDraft(jSONObject.optBoolean("albumIsDraft"));
            }
            if (jSONObject.has("albumIsFinished")) {
                setAlbumSerialState(jSONObject.optInt("albumIsFinished"));
            }
            if (jSONObject.has("albumLastUptrackAt")) {
                setAlbumLastUptrackAt(jSONObject.optLong("albumLastUptrackAt"));
            }
            if (jSONObject.has("albumUpdatedAt")) {
                setAlbumUpdateAt(jSONObject.optLong("albumUpdatedAt"));
            }
            setShowInvitationBrand(jSONObject.optBoolean("isShowInvitationBrand", false));
            setInvitationBrandName(jSONObject.optString("invitationBrandName"));
            if (jSONObject.has("isTop")) {
                setTop(jSONObject.optBoolean("isTop"));
            }
            if (jSONObject.has("customCover")) {
                setCustomCover(jSONObject.optString("customCover"));
            }
            if (jSONObject.has("isVipFree")) {
                setVipFree(jSONObject.optBoolean("isVipFree"));
            }
            if (jSONObject.has("videoCover")) {
                setVideoCover(jSONObject.optString("videoCover"));
            }
            if (jSONObject.has("playSource")) {
                setPlaySource(jSONObject.optInt("playSource"));
            }
            if (jSONObject.has("imgStatus")) {
                setImgStatus(jSONObject.optInt("imgStatus"));
            }
            if (jSONObject.has("rank")) {
                setRank(jSONObject.optLong("rank"));
            }
            if (jSONObject.has("labels")) {
                setLabels((List) new Gson().fromJson(jSONObject.optString("labels"), new com.google.gson.c.a<List<Object>>() { // from class: com.ximalaya.ting.android.host.model.track.TrackM.1
                }.getType()));
            }
            if (jSONObject.has("headSkip")) {
                setHeadSkip(jSONObject.optLong("headSkip"));
            }
            if (jSONObject.has("tailSkip")) {
                setTailSkip(jSONObject.optLong("tailSkip"));
            }
            if (jSONObject.has("vipFirstStatus")) {
                setVipPriorListenStatus(jSONObject.optInt("vipFirstStatus"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public TrackM parseFeedTrack(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        setPlayUrl32(jSONObject.optString("playPath32"));
        setPlayUrl64(jSONObject.optString("playPath64"));
        setCreatedAt(jSONObject.optLong("trackCreatedAt"));
        setDataId(jSONObject.optLong(b.TRACK_ID));
        setTrackTitle(jSONObject.optString("trackTitle"));
        setCoverUrlLarge(jSONObject.optString("trackCover"));
        setCoverUrlMiddle(jSONObject.optString("trackCover"));
        setCoverUrlSmall(jSONObject.optString("trackCover"));
        Announcer announcer = new Announcer();
        announcer.setNickname(jSONObject.optString("trackNickname"));
        setAnnouncer(announcer);
        SubordinatedAlbum subordinatedAlbum = new SubordinatedAlbum();
        subordinatedAlbum.setCoverUrlLarge(getCoverUrlLarge());
        subordinatedAlbum.setCoverUrlMiddle(getCoverUrlMiddle());
        subordinatedAlbum.setCoverUrlSmall(getCoverUrlSmall());
        setAlbum(subordinatedAlbum);
        return this;
    }

    public TrackM parseOrderPrice(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        setDataId(jSONObject.optLong(b.TRACK_ID));
        setTrackTitle(jSONObject.optString(Message.TITLE));
        if (jSONObject.has(b.PRICE)) {
            double dOptDouble = jSONObject.optDouble(b.PRICE, 0.0d);
            if (dOptDouble == Double.NaN) {
                dOptDouble = 0.0d;
            }
            setPrice(dOptDouble);
        }
        if (jSONObject.has("discounter_price")) {
            double dOptDouble2 = jSONObject.optDouble("discounter_price", 0.0d);
            if (dOptDouble2 == Double.NaN) {
                dOptDouble2 = 0.0d;
            }
            setDiscountedPrice(dOptDouble2);
        } else if (jSONObject.has("discountedPrice")) {
            double dOptDouble3 = jSONObject.optDouble("discountedPrice", 0.0d);
            if (dOptDouble3 == Double.NaN) {
                dOptDouble3 = 0.0d;
            }
            setDiscountedPrice(dOptDouble3);
        }
        if (jSONObject.has("is_free")) {
            setFree(jSONObject.optBoolean("is_free"));
        } else if (jSONObject.has(b.IS_FREE)) {
            setFree(jSONObject.optBoolean(b.IS_FREE));
        }
        setAuthorized(jSONObject.optBoolean(b.IS_AUTHORIZED));
        if (jSONObject.has("balanceAmount")) {
            double dOptDouble4 = jSONObject.optDouble("balanceAmount", 0.0d);
            setBalanceAmount(dOptDouble4 != Double.NaN ? dOptDouble4 : 0.0d);
        }
        if (jSONObject.has("is_paid")) {
            setPaid(jSONObject.optBoolean("is_paid"));
            return null;
        }
        setPaid(jSONObject.optBoolean(b.IS_PAID));
        return null;
    }

    public long getRank() {
        return this.rank;
    }

    public void setRank(long j) {
        this.rank = j;
    }

    public long getRefUid() {
        return this.refUid;
    }

    public void setRefUid(long j) {
        this.refUid = j;
    }

    public String getRefNickname() {
        return this.refNickname;
    }

    public void setRefNickname(String str) {
        this.refNickname = str;
    }

    public String getRefSmallLogo() {
        return this.refSmallLogo;
    }

    public void setRefSmallLogo(String str) {
        this.refSmallLogo = str;
    }

    public int getCommentId() {
        return this.commentId;
    }

    public void setCommentId(int i) {
        this.commentId = i;
    }

    public String getRichIntro() {
        return this.richIntro;
    }

    public void setRichIntro(String str) {
        this.richIntro = str;
    }

    public String getLyric() {
        return this.lyric;
    }

    public void setLyric(String str) {
        this.lyric = str;
    }

    public long getActivityId() {
        return this.activityId;
    }

    public void setActivityId(long j) {
        this.activityId = j;
    }

    public String getCategoryName() {
        return this.categoryName;
    }

    public void setCategoryName(String str) {
        this.categoryName = str;
    }

    public boolean isRelay() {
        return this.isRelay;
    }

    public void setRelay(boolean z) {
        this.isRelay = z;
    }

    public int getTracks() {
        return this.tracks;
    }

    public void setTracks(int i) {
        this.tracks = i;
    }

    public int getAlbums() {
        return this.albums;
    }

    public void setAlbums(int i) {
        this.albums = i;
    }

    public String getPtitle() {
        return this.ptitle;
    }

    public void setPtitle(String str) {
        this.ptitle = str;
    }

    public String getPersonDescribe() {
        return this.personDescribe;
    }

    public void setPersonDescribe(String str) {
        this.personDescribe = str;
    }

    public int getSharesCounts() {
        return this.sharesCounts;
    }

    public void setSharesCounts(int i) {
        this.sharesCounts = i;
    }

    public long getDownloadAacSize() {
        return this.downloadAacSize;
    }

    public void setDownloadAacSize(long j) {
        this.downloadAacSize = j;
    }

    public String getDownloadAacUrl() {
        return this.downloadAacUrl;
    }

    public void setDownloadAacUrl(String str) {
        this.downloadAacUrl = str;
    }

    public boolean isPublic() {
        return this.isPublic;
    }

    public void setPublic(boolean z) {
        this.isPublic = z;
    }

    public int getOpType() {
        return this.opType;
    }

    public void setOpType(int i) {
        this.opType = i;
    }

    public int getProcessState() {
        return this.processState;
    }

    public void setProcessState(int i) {
        this.processState = i;
    }

    public String getSmallLogo() {
        return this.smallLogo;
    }

    public void setSmallLogo(String str) {
        this.smallLogo = str;
    }

    @Override // com.ximalaya.ting.android.opensdk.model.track.Track, com.ximalaya.ting.android.opensdk.model.PlayableModel
    public String toString() {
        return super.toString() + "TrackM{sharesCounts=" + this.sharesCounts + ", downloadAacSize=" + this.downloadAacSize + ", downloadAacUrl='" + this.downloadAacUrl + "', isPublic=" + this.isPublic + ", opType=" + this.opType + ", processState=" + this.processState + ", smallLogo='" + this.smallLogo + "', categoryId=" + getCategoryId() + ", categoryTitle='" + this.categoryTitle + "', uploadSource=" + this.uploadSource + ", userSource=" + this.userSource + ", waveform='" + this.waveform + "', verifyType=" + this.verifyType + ", playPath='" + this.playPath + "', activityId=" + this.activityId + ", categoryName='" + this.categoryName + "', isRelay=" + this.isRelay + ", tracks=" + this.tracks + ", albums=" + this.albums + ", ptitle='" + this.ptitle + "', personDescribe='" + this.personDescribe + "', richIntro='" + this.richIntro + "', lyric='" + this.lyric + "', isFollowed=" + this.isFollowed + ", hasSubtitle=" + this.hasSubtitle + ", refUid=" + this.refUid + ", refNickname='" + this.refNickname + "', refSmallLogo='" + this.refSmallLogo + "', commentId=" + this.commentId + ", balanceAmount=" + this.balanceAmount + '}';
    }

    public String getCategoryTitle() {
        return this.categoryTitle;
    }

    public void setCategoryTitle(String str) {
        this.categoryTitle = str;
    }

    public int getUploadSource() {
        return this.uploadSource;
    }

    public void setUploadSource(int i) {
        this.uploadSource = i;
    }

    public int getUserSource() {
        return this.userSource;
    }

    public void setUserSource(int i) {
        this.userSource = i;
    }

    public String getWaveform() {
        return this.waveform;
    }

    public void setWaveform(String str) {
        this.waveform = str;
    }

    public int getVerifyType() {
        return this.verifyType;
    }

    public void setVerifyType(int i) {
        this.verifyType = i;
    }

    public String getPlayPath() {
        return this.playPath;
    }

    public void setPlayPath(String str) {
        this.playPath = str;
    }

    public boolean isFollowed() {
        return this.isFollowed;
    }

    public void setFollowed(boolean z) {
        this.isFollowed = z;
    }

    public boolean isHasSubtitle() {
        return this.hasSubtitle;
    }

    public void setHasSubtitle(boolean z) {
        this.hasSubtitle = z;
    }

    public double getBalanceAmount() {
        return this.balanceAmount;
    }

    public void setBalanceAmount(double d) {
        this.balanceAmount = d;
    }

    public String getActivityName() {
        return this.activityName;
    }

    public void setActivityName(String str) {
        this.activityName = str;
    }

    public boolean isNewTrack() {
        return this.isNewTrack;
    }

    public void setNewTrack(boolean z) {
        this.isNewTrack = z;
    }

    public boolean isDraft() {
        return this.isDraft;
    }

    public void setDraft(boolean z) {
        this.isDraft = z;
    }

    public int getOrderNo() {
        return this.orderNo;
    }

    public void setOrderNo(int i) {
        this.orderNo = i;
    }

    public boolean isRichAudio() {
        return this.isRichAudio;
    }

    public void setRichAudio(boolean z) {
        this.isRichAudio = z;
    }

    public AlbumM getAlbumM() {
        AlbumM albumM = new AlbumM();
        if (getAlbum() != null) {
            SubordinatedAlbum album = getAlbum();
            albumM.setId(album.getAlbumId());
            albumM.setAlbumTitle(album.getAlbumTitle());
            albumM.setCoverUrlSmall(album.getCoverUrlSmall());
        }
        albumM.setAnnouncer(getAnnouncer());
        albumM.setUpdatedAt(getAlbumUpdateAt());
        albumM.setLastUptrackAt(String.valueOf(getAlbumLastUptrackAt()));
        albumM.setIsDraft(isAlbumIsDraft());
        albumM.setSerialState(getAlbumSerialState());
        albumM.setFavorite(getSubscribeStatus());
        albumM.setIsPaid(isPaid());
        return albumM;
    }

    public long getAlbumUpdateAt() {
        return this.albumUpdateAt;
    }

    public void setAlbumUpdateAt(long j) {
        this.albumUpdateAt = j;
    }

    public long getAlbumLastUptrackAt() {
        return this.albumLastUptrackAt;
    }

    public void setAlbumLastUptrackAt(long j) {
        this.albumLastUptrackAt = j;
    }

    public boolean isAlbumIsDraft() {
        return this.albumIsDraft;
    }

    public void setAlbumIsDraft(boolean z) {
        this.albumIsDraft = z;
    }

    public int getAlbumSerialState() {
        return this.albumSerialState;
    }

    public void setAlbumSerialState(int i) {
        this.albumSerialState = i;
    }

    public boolean isShowInvitationBrand() {
        return this.isShowInvitationBrand;
    }

    public void setShowInvitationBrand(boolean z) {
        this.isShowInvitationBrand = z;
    }

    public String getInvitationBrandName() {
        return this.invitationBrandName;
    }

    public void setInvitationBrandName(String str) {
        this.invitationBrandName = str;
    }

    public boolean isAutoBuy() {
        return this.isAutoBuy;
    }

    public void setAutoBuy(boolean z) {
        this.isAutoBuy = z;
    }

    public boolean isTop() {
        return this.isTop;
    }

    public void setTop(boolean z) {
        this.isTop = z;
    }

    public String getCustomCover() {
        return this.customCover;
    }

    public void setCustomCover(String str) {
        this.customCover = str;
    }

    public long getTrackRecordId() {
        return this.trackRecordId;
    }

    public void setTrackRecordId(long j) {
        this.trackRecordId = j;
    }

    public String getVideoCover() {
        return this.videoCover;
    }

    public void setVideoCover(String str) {
        this.videoCover = str;
    }

    public boolean isPageTrack() {
        return this.isPageTrack;
    }

    public void setPageTrack(boolean z) {
        this.isPageTrack = z;
    }

    public long getTailSkip() {
        return this.tailSkip;
    }

    public void setTailSkip(long j) {
        this.tailSkip = j;
    }

    public long getHeadSkip() {
        return this.headSkip;
    }

    public void setHeadSkip(long j) {
        this.headSkip = j;
    }

    public void setVipPriorListenStatus(int i) {
        this.vipPriorListenStatus = i;
    }
}
