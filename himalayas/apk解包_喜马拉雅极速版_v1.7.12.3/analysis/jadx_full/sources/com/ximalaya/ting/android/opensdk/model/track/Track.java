package com.ximalaya.ting.android.opensdk.model.track;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.album.Announcer;
import com.ximalaya.ting.android.opensdk.model.album.SubordinatedAlbum;

/* JADX INFO: loaded from: classes2.dex */
public class Track extends PlayableModel implements Parcelable {
    public static final int AUTHORIZED_TYPE_BOUGHT = 0;
    public static final int AUTHORIZED_TYPE_VIP_LISTEN = 1;
    public static final Parcelable.Creator<Track> CREATOR = new Parcelable.Creator<Track>() { // from class: com.ximalaya.ting.android.opensdk.model.track.Track.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Track[] newArray(int i) {
            return new Track[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Track createFromParcel(Parcel parcel) {
            Track track = new Track();
            track.readFromParcel(parcel);
            return track;
        }
    };
    public static final int TRACK_QUALITY_HIGH = 1;
    public static final int TRACK_QUALITY_HIGH_PLUS = 2;
    public static final int TRACK_QUALITY_LOSSLESS = 3;
    public static final int TRACK_QUALITY_NORMAL = 0;
    public static final int TRACK_QUALITY_SMART_MODE = 100;
    public static final int TYPE_AD = 3;
    public static final int TYPE_AUDIO_EXCHANGE = 1;
    public static final int TYPE_DUBSHOW = 4;
    public static final int TYPE_LIVE = 2;
    public static final int TYPE_ONE_KEY_LISTEN = 6;
    public static final int TYPE_TAIHE = 5;
    public static final int TYPE_UNKNOW = 0;
    public static final int VIDEO_QUALITY_HIGH = 1;
    public static final int VIDEO_QUALITY_NORMAL = 0;
    private int ageLevel;

    @com.google.gson.a.c(value = "subordinated_album", zk = {"album"})
    private SubordinatedAlbum album;
    private Announcer announcer;

    @com.google.gson.a.c(value = "authorized", zk = {"is_bought", com.ximalaya.ting.android.host.xdcs.a.b.IS_AUTHORIZED})
    private boolean authorized;

    @com.google.gson.a.c("authorizedType")
    private int authorizedType;
    private int blockIndex;
    private int blockNum;

    @com.google.gson.a.c(value = "can_download", zk = {"canDownload"})
    private boolean canDownload;

    @com.google.gson.a.c(value = com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID, zk = {"categoryId"})
    private int categoryId;
    private String channelCoverPlay;
    private long channelId;
    private String channelName;
    private String channelType;
    private int chargeFileSize;

    @com.google.gson.a.c(value = "comment_count", zk = {"commentCount"})
    private int commentCount;

    @com.google.gson.a.c(value = "cover_url_large", zk = {"cover_large_path", "coverUrlLarge"})
    private String coverUrlLarge;

    @com.google.gson.a.c(value = "cover_url_middle", zk = {"cover_middle_path", "coverUrlMiddle"})
    private String coverUrlMiddle;

    @com.google.gson.a.c(value = "cover_url_small", zk = {"cover_small_path", "coverSmall", "coverUrlSmall"})
    private String coverUrlSmall;

    @com.google.gson.a.c(value = "created_at", zk = {"createdAt"})
    private long createdAt;
    private double discountedPrice;

    @com.google.gson.a.c(value = "download_count", zk = {"downloadCount"})
    private int downloadCount;
    private int downloadQualityLevel;

    @com.google.gson.a.c(value = "download_size", zk = {"downloadSize"})
    private long downloadSize;
    private long downloadTime;

    @com.google.gson.a.c(value = "download_url", zk = {"download_path", "downloadUrl"})
    private String downloadUrl;
    private int downloadVideoQualityLevel;
    private String downloadedSaveFilePath;
    private long downloadedSize;
    private String downloadedVideoSaveFilePath;
    private int duration;
    private String endTime;

    @com.google.gson.a.c("extraa")
    public boolean extraa;

    @com.google.gson.a.c(value = "favorite_count", zk = {"favoriteCount"})
    private int favoriteCount;

    @com.google.gson.a.c(value = "is_free", zk = {"free", com.ximalaya.ting.android.host.xdcs.a.b.IS_FREE})
    private boolean free;

    @com.google.gson.a.c(value = "has_sample", zk = {"hasSample"})
    private boolean hasSample;
    private int highestQualityLevel;
    private int highestVideoQualityLevel;
    private int insertSequence;
    private boolean isAddToNextTrack;

    @com.google.gson.a.c("isAntiLeech")
    private boolean isAntiLeech;
    private boolean isAutoPaused;
    private boolean isChecked;
    private boolean isLike;

    @com.google.gson.a.c(value = "is_paid", zk = {com.ximalaya.ting.android.host.xdcs.a.b.IS_PAID})
    private boolean isPaid;

    @com.google.gson.a.c(value = "is_trailer", zk = {"isTrailer"})
    private boolean isTrailer;
    private boolean isVideo;
    private boolean isVipFree;
    private long liveRoomId;

    @com.google.gson.a.c(value = "play_count", zk = {"playCount"})
    private int playCount;
    private b playInfoErrorResponseInfo;
    private String playPathHq;

    @com.google.gson.a.c(value = "play_size_24_m4a", zk = {"playSize24M4a"})
    private String playSize24M4a;

    @com.google.gson.a.c(value = "play_size_32", zk = {"playSize32"})
    private int playSize32;

    @com.google.gson.a.c(value = "play_size_64", zk = {"playSize64"})
    private int playSize64;

    @com.google.gson.a.c(value = "play_size_64_m4a", zk = {"playSize64m4a"})
    private String playSize64m4a;

    @com.google.gson.a.c(value = "play_size_amr", zk = {"playSizeAmr"})
    private int playSizeAmr;

    @com.google.gson.a.c(value = "play_source", zk = {"playSource"})
    private int playSource;

    @com.google.gson.a.c(value = "play_url_24_m4a", zk = {"play_path_aac_v224", "playUrl24M4a"})
    private String playUrl24M4a;

    @com.google.gson.a.c(value = "play_url_32", zk = {"play_path_32", "playPath32", "playUrl32"})
    private String playUrl32;

    @com.google.gson.a.c(value = "play_url_64", zk = {"play_path_64", "playPath64"})
    private String playUrl64;

    @com.google.gson.a.c(value = "play_url_64_m4a", zk = {"play_path_aac_v164", "playUrl64M4a"})
    private String playUrl64M4a;

    @com.google.gson.a.c(value = "play_url_amr", zk = {"playUrlAmr"})
    private String playUrlAmr;
    private double price;
    private int priceTypeEnum;
    private int priceTypeId;
    private long programId;
    private int protocolVersion;
    private long radioId;
    private String radioName;
    private String radioRate24AacUrl;
    private String radioRate24TsUrl;
    private String radioRate64AacUrl;
    private String radioRate64TsUrl;
    private String recSrc;
    private String recTrack;

    @com.google.gson.a.c(value = "sample_duration", zk = {"sampleDuration"})
    private int sampleDuration;
    private long scheduleId;
    private String sequenceId;
    private int source;
    private String startTime;

    @com.google.gson.a.c("templateId")
    public int templateId;

    @com.google.gson.a.c("templateName")
    public String templateName;

    @com.google.gson.a.c("templateUrl")
    public String templateUrl;
    private long timeline;
    private long trackActivityId;

    @com.google.gson.a.c(value = "track_intro", zk = {"trackIntro"})
    private String trackIntro;
    private int trackQualityLevel;

    @com.google.gson.a.c(value = "track_tags", zk = {"trackTags"})
    private String trackTags;

    @com.google.gson.a.c(value = "track_title", zk = {Message.TITLE, "trackTitle"})
    private String trackTitle;

    @com.google.gson.a.c("type")
    private int type;
    private long uid;
    private boolean updateStatus;

    @com.google.gson.a.c(value = "updated_at", zk = {"updatedAt"})
    private long updatedAt;
    private long videoDownloadSize;
    private String videoDownloadUrl;
    private long videoDownloadedSize;
    private int videoQualityLevel;
    private int vipFreeType;

    @com.google.gson.a.c("vipFirstStatus")
    public int vipPriorListenStatus;

    @com.google.gson.a.c(value = "order_num", zk = {"orderNum"})
    private int orderNum = -1;
    private int orderPositon = -1;
    private int orderPositionInAlbum = 0;
    private int videoDownloadStatus = -2;
    private int trackStatus = -1;
    private int downloadStatus = -2;
    private long downloadCreated = 0;
    private boolean hasCopyRight = true;

    @Override // com.ximalaya.ting.android.opensdk.model.PlayableModel, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getVideoDownloadStatus() {
        return this.videoDownloadStatus;
    }

    public void setVideoDownloadStatus(int i) {
        this.videoDownloadStatus = i;
    }

    public long getVideoDownloadSize() {
        return this.videoDownloadSize;
    }

    public void setVideoDownloadSize(long j) {
        this.videoDownloadSize = j;
    }

    public long getVideoDownloadedSize() {
        return this.videoDownloadedSize;
    }

    public void setVideoDownloadedSize(long j) {
        this.videoDownloadedSize = j;
    }

    public String getVideoDownloadUrl() {
        return this.videoDownloadUrl;
    }

    public void setVideoDownloadUrl(String str) {
        this.videoDownloadUrl = str;
    }

    public int getAuthorizedType() {
        return this.authorizedType;
    }

    public void setAuthorizedType(int i) {
        this.authorizedType = i;
    }

    public String getDownloadedVideoSaveFilePath() {
        return this.downloadedVideoSaveFilePath;
    }

    public void setDownloadedVideoSaveFilePath(String str) {
        this.downloadedVideoSaveFilePath = str;
    }

    public int getVideoQualityLevel() {
        return this.videoQualityLevel;
    }

    public void setVideoQualityLevel(int i) {
        this.videoQualityLevel = i;
    }

    public int getHighestVideoQualityLevel() {
        return this.highestVideoQualityLevel;
    }

    public void setHighestVideoQualityLevel(int i) {
        this.highestVideoQualityLevel = i;
    }

    public int getDownloadVideoQualityLevel() {
        return this.downloadVideoQualityLevel;
    }

    public void setDownloadVideoQualityLevel(int i) {
        this.downloadVideoQualityLevel = i;
    }

    public void setTrackQualityLevel(int i) {
        this.trackQualityLevel = i;
    }

    public int getTrackQualityLevel() {
        return this.trackQualityLevel;
    }

    public void setHighestQualityLevel(int i) {
        this.highestQualityLevel = i;
    }

    public int getHighestQualityLevel() {
        return this.highestQualityLevel;
    }

    public void setDownloadQualityLevel(int i) {
        this.downloadQualityLevel = i;
    }

    public int getDownloadQualityLevel() {
        return this.downloadQualityLevel;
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

    public void setVideo(boolean z) {
        this.isVideo = z;
    }

    public boolean isVideo() {
        return this.isVideo;
    }

    public long getUid() {
        return this.uid;
    }

    public void setUid(long j) {
        this.uid = j;
    }

    public boolean isPaid() {
        return this.isPaid;
    }

    public void setPaid(boolean z) {
        this.isPaid = z;
    }

    public boolean isAntiLeech() {
        return this.isAntiLeech;
    }

    public void setAntiLeech(boolean z) {
        this.isAntiLeech = z;
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public void setChecked(boolean z) {
        this.isChecked = z;
    }

    public long getTrackActivityId() {
        return this.trackActivityId;
    }

    public void setTrackActivityId(long j) {
        this.trackActivityId = j;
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

    public boolean isFree() {
        return this.free;
    }

    public void setFree(boolean z) {
        this.free = z;
    }

    public boolean isPayTrack() {
        return !this.free && this.isPaid;
    }

    public boolean isVipTrack() {
        return this.vipFreeType == 1 || this.isVipFree;
    }

    public boolean isVipFirstListenTrack() {
        return this.vipPriorListenStatus == 1;
    }

    public boolean isAuthorized() {
        return this.authorized;
    }

    public void setAuthorized(boolean z) {
        this.authorized = z;
    }

    public int getBlockIndex() {
        return this.blockIndex;
    }

    public void setBlockIndex(int i) {
        this.blockIndex = i;
    }

    public int getBlockNum() {
        return this.blockNum;
    }

    public void setBlockNum(int i) {
        this.blockNum = i;
    }

    public int getProtocolVersion() {
        return this.protocolVersion;
    }

    public void setProtocolVersion(int i) {
        this.protocolVersion = i;
    }

    public int getChargeFileSize() {
        return this.chargeFileSize;
    }

    public void setChargeFileSize(int i) {
        this.chargeFileSize = i;
    }

    public Announcer getAnnouncer() {
        Announcer announcer = this.announcer;
        return announcer == null ? new Announcer() : announcer;
    }

    public void setAnnouncer(Announcer announcer) {
        this.announcer = announcer;
    }

    public boolean isAutoPaused() {
        return this.isAutoPaused;
    }

    public void setAutoPaused(boolean z) {
        this.isAutoPaused = z;
    }

    public String getRadioName() {
        return this.radioName;
    }

    public void setRadioName(String str) {
        this.radioName = str;
    }

    public int getPlaySource() {
        return this.playSource;
    }

    public void setPlaySource(int i) {
        this.playSource = i;
    }

    public long getTimeline() {
        return this.timeline;
    }

    public void setTimeline(long j) {
        this.timeline = j;
    }

    public String getTrackTitle() {
        return this.trackTitle;
    }

    public void setTrackTitle(String str) {
        this.trackTitle = str;
    }

    public int getOrderPositon() {
        return this.orderPositon;
    }

    public void setOrderPositon(int i) {
        this.orderPositon = i;
    }

    public int getPriceTypeEnum() {
        return this.priceTypeEnum;
    }

    public void setPriceTypeEnum(int i) {
        this.priceTypeEnum = i;
    }

    public long getDownloadTime() {
        return this.downloadTime;
    }

    public void setDownloadTime(long j) {
        this.downloadTime = j;
    }

    public String getTrackTags() {
        return this.trackTags;
    }

    public void setTrackTags(String str) {
        this.trackTags = str;
    }

    public String getTrackIntro() {
        return this.trackIntro;
    }

    public void setTrackIntro(String str) {
        this.trackIntro = str;
    }

    public String getCoverUrlSmall() {
        return this.coverUrlSmall;
    }

    public void setCoverUrlSmall(String str) {
        this.coverUrlSmall = str;
    }

    public String getCoverUrlMiddle() {
        return this.coverUrlMiddle;
    }

    public void setCoverUrlMiddle(String str) {
        this.coverUrlMiddle = str;
    }

    public String getCoverUrlLarge() {
        return this.coverUrlLarge;
    }

    public void setCoverUrlLarge(String str) {
        this.coverUrlLarge = str;
    }

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public int getPlayCount() {
        return this.playCount;
    }

    public void setPlayCount(int i) {
        this.playCount = i;
    }

    public int getFavoriteCount() {
        return this.favoriteCount;
    }

    public void setFavoriteCount(int i) {
        this.favoriteCount = i;
    }

    public int getCommentCount() {
        return this.commentCount;
    }

    public void setCommentCount(int i) {
        this.commentCount = i;
    }

    public int getDownloadCount() {
        return this.downloadCount;
    }

    public void setDownloadCount(int i) {
        this.downloadCount = i;
    }

    public String getPlayUrl32() {
        return this.playUrl32;
    }

    public void setPlayUrl32(String str) {
        this.playUrl32 = str;
    }

    public int getPlaySize32() {
        return this.playSize32;
    }

    public void setPlaySize32(int i) {
        this.playSize32 = i;
    }

    public String getPlayUrl64() {
        return this.playUrl64;
    }

    public void setPlayUrl64(String str) {
        this.playUrl64 = str;
    }

    public int getPlaySize64() {
        return this.playSize64;
    }

    public void setPlaySize64(int i) {
        this.playSize64 = i;
    }

    public String getPlayUrl24M4a() {
        return this.playUrl24M4a;
    }

    public void setPlayUrl24M4a(String str) {
        this.playUrl24M4a = str;
    }

    public String getPlaySize24M4a() {
        return this.playSize24M4a;
    }

    public void setPlaySize24M4a(String str) {
        this.playSize24M4a = str;
    }

    public String getPlayUrl64M4a() {
        return this.playUrl64M4a;
    }

    public void setPlayUrl64M4a(String str) {
        this.playUrl64M4a = str;
    }

    public String getPlaySize64m4a() {
        return this.playSize64m4a;
    }

    public void setPlaySize64m4a(String str) {
        this.playSize64m4a = str;
    }

    public int getOrderNum() {
        return this.orderNum;
    }

    public void setOrderNum(int i) {
        this.orderNum = i;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public long getDownloadSize() {
        return this.downloadSize;
    }

    public void setDownloadSize(long j) {
        if (j != 0) {
            this.downloadSize = j;
        }
    }

    public void setDownloadSizeForDownload(long j) {
        this.downloadSize = j;
    }

    public int getSource() {
        return this.source;
    }

    public void setSource(int i) {
        this.source = i;
    }

    public long getUpdatedAt() {
        return this.updatedAt;
    }

    public void setUpdatedAt(long j) {
        this.updatedAt = j;
    }

    public SubordinatedAlbum getAlbum() {
        return this.album;
    }

    public void setAlbum(SubordinatedAlbum subordinatedAlbum) {
        this.album = subordinatedAlbum;
    }

    public long getCreatedAt() {
        return this.createdAt;
    }

    public void setCreatedAt(long j) {
        this.createdAt = j;
    }

    public String getDownloadedSaveFilePath() {
        return this.downloadedSaveFilePath;
    }

    public void setDownloadedSaveFilePath(String str) {
        this.downloadedSaveFilePath = str;
    }

    public long getDownloadedSize() {
        return this.downloadedSize;
    }

    public void setDownloadedSize(long j) {
        this.downloadedSize = j;
    }

    public int getTrackStatus() {
        return this.trackStatus;
    }

    public void setTrackStatus(int i) {
        this.trackStatus = i;
    }

    public int getDownloadStatus() {
        return this.downloadStatus;
    }

    public void setDownloadStatus(int i) {
        this.downloadStatus = i;
    }

    public String getSequenceId() {
        return this.sequenceId;
    }

    public void setSequenceId(String str) {
        this.sequenceId = str;
    }

    public int getInsertSequence() {
        return this.insertSequence;
    }

    public void setInsertSequence(int i) {
        this.insertSequence = i;
    }

    public boolean getExtra() {
        return this.extraa;
    }

    public void setExtra(boolean z) {
        this.extraa = z;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setStartTime(String str) {
        this.startTime = str;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public void setEndTime(String str) {
        this.endTime = str;
    }

    public long getScheduleId() {
        return this.scheduleId;
    }

    public void setScheduleId(long j) {
        this.scheduleId = j;
    }

    public String getRadioRate24AacUrl() {
        return this.radioRate24AacUrl;
    }

    public void setRadioRate24AacUrl(String str) {
        this.radioRate24AacUrl = str;
    }

    public String getRadioRate24TsUrl() {
        return this.radioRate24TsUrl;
    }

    public void setRadioRate24TsUrl(String str) {
        this.radioRate24TsUrl = str;
    }

    public String getRadioRate64AacUrl() {
        return this.radioRate64AacUrl;
    }

    public void setRadioRate64AacUrl(String str) {
        this.radioRate64AacUrl = str;
    }

    public String getRadioRate64TsUrl() {
        return this.radioRate64TsUrl;
    }

    public void setRadioRate64TsUrl(String str) {
        this.radioRate64TsUrl = str;
    }

    public long getProgramId() {
        return this.programId;
    }

    public void setProgramId(long j) {
        this.programId = j;
    }

    public long getRadioId() {
        return this.radioId;
    }

    public void setRadioId(long j) {
        this.radioId = j;
    }

    public boolean isLike() {
        return this.isLike;
    }

    public void setLike(boolean z) {
        this.isLike = z;
    }

    public long getDownloadCreated() {
        return this.downloadCreated;
    }

    public void setDownloadCreated(long j) {
        this.downloadCreated = j;
    }

    public long getLiveRoomId() {
        return this.liveRoomId;
    }

    public void setLiveRoomId(long j) {
        this.liveRoomId = j;
    }

    @Override // com.ximalaya.ting.android.opensdk.model.PlayableModel, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.trackTitle);
        parcel.writeString(this.trackTags);
        parcel.writeString(this.trackIntro);
        parcel.writeString(this.coverUrlSmall);
        parcel.writeString(this.coverUrlMiddle);
        parcel.writeString(this.coverUrlLarge);
        parcel.writeParcelable(this.announcer, i);
        parcel.writeInt(this.duration);
        parcel.writeInt(this.playCount);
        parcel.writeInt(this.favoriteCount);
        parcel.writeInt(this.commentCount);
        parcel.writeInt(this.downloadCount);
        parcel.writeString(this.playUrl32);
        parcel.writeInt(this.playSize32);
        parcel.writeString(this.playUrl64);
        parcel.writeInt(this.playSize64);
        parcel.writeString(this.playUrl24M4a);
        parcel.writeString(this.playSize24M4a);
        parcel.writeString(this.playUrl64M4a);
        parcel.writeString(this.playSize64m4a);
        parcel.writeInt(this.orderNum);
        parcel.writeString(this.downloadUrl);
        parcel.writeLong(this.downloadSize);
        parcel.writeLong(this.downloadedSize);
        parcel.writeParcelable(this.album, i);
        parcel.writeInt(this.source);
        parcel.writeLong(this.updatedAt);
        parcel.writeLong(this.createdAt);
        parcel.writeString(this.downloadedSaveFilePath);
        parcel.writeString(this.startTime);
        parcel.writeString(this.endTime);
        parcel.writeLong(this.scheduleId);
        parcel.writeString(this.radioRate24AacUrl);
        parcel.writeString(this.radioRate24TsUrl);
        parcel.writeString(this.radioRate64AacUrl);
        parcel.writeString(this.radioRate64TsUrl);
        parcel.writeLong(this.programId);
        parcel.writeLong(this.radioId);
        parcel.writeInt(this.isLike ? 1 : 0);
        parcel.writeInt(this.isAutoPaused ? 1 : 0);
        parcel.writeString(this.radioName);
        parcel.writeInt(this.playSource);
        parcel.writeLong(this.timeline);
        parcel.writeString(this.sequenceId);
        parcel.writeString(this.playPathHq);
        parcel.writeInt(this.free ? 1 : 0);
        parcel.writeInt(this.authorized ? 1 : 0);
        parcel.writeInt(this.isPaid ? 1 : 0);
        parcel.writeDouble(this.price);
        parcel.writeDouble(this.discountedPrice);
        parcel.writeInt(this.priceTypeId);
        parcel.writeInt(this.sampleDuration);
        parcel.writeInt(this.priceTypeEnum);
        parcel.writeLong(this.trackActivityId);
        parcel.writeInt(this.extraa ? 1 : 0);
        parcel.writeLong(this.liveRoomId);
        parcel.writeString(this.playUrlAmr);
        parcel.writeInt(this.playSizeAmr);
        parcel.writeInt(this.hasCopyRight ? 1 : 0);
        parcel.writeInt(this.updateStatus ? 1 : 0);
        parcel.writeLong(this.channelId);
        parcel.writeString(this.channelName);
        parcel.writeString(this.channelType);
        parcel.writeInt(this.isVideo ? 1 : 0);
        parcel.writeString(this.recSrc);
        parcel.writeString(this.recTrack);
        parcel.writeInt(this.type);
        parcel.writeInt(this.authorizedType);
        parcel.writeInt(this.isAddToNextTrack ? 1 : 0);
        parcel.writeInt(this.categoryId);
        parcel.writeInt(this.isVipFree ? 1 : 0);
        parcel.writeInt(this.vipFreeType);
        parcel.writeInt(this.templateId);
        parcel.writeString(this.templateUrl);
        parcel.writeInt(this.ageLevel);
        parcel.writeInt(this.isAntiLeech ? 1 : 0);
        parcel.writeInt(this.vipPriorListenStatus);
        parcel.writeLong(this.uid);
        parcel.writeString(this.channelCoverPlay);
    }

    @Override // com.ximalaya.ting.android.opensdk.model.PlayableModel
    public void readFromParcel(Parcel parcel) {
        super.readFromParcel(parcel);
        this.trackTitle = parcel.readString();
        this.trackTags = parcel.readString();
        this.trackIntro = parcel.readString();
        this.coverUrlSmall = parcel.readString();
        this.coverUrlMiddle = parcel.readString();
        this.coverUrlLarge = parcel.readString();
        this.announcer = (Announcer) parcel.readParcelable(Announcer.class.getClassLoader());
        this.duration = parcel.readInt();
        this.playCount = parcel.readInt();
        this.favoriteCount = parcel.readInt();
        this.commentCount = parcel.readInt();
        this.downloadCount = parcel.readInt();
        this.playUrl32 = parcel.readString();
        this.playSize32 = parcel.readInt();
        this.playUrl64 = parcel.readString();
        this.playSize64 = parcel.readInt();
        this.playUrl24M4a = parcel.readString();
        this.playSize24M4a = parcel.readString();
        this.playUrl64M4a = parcel.readString();
        this.playSize64m4a = parcel.readString();
        this.orderNum = parcel.readInt();
        this.downloadUrl = parcel.readString();
        this.downloadSize = parcel.readLong();
        this.downloadedSize = parcel.readLong();
        this.album = (SubordinatedAlbum) parcel.readParcelable(SubordinatedAlbum.class.getClassLoader());
        this.source = parcel.readInt();
        this.updatedAt = parcel.readLong();
        this.createdAt = parcel.readLong();
        this.downloadedSaveFilePath = parcel.readString();
        this.startTime = parcel.readString();
        this.endTime = parcel.readString();
        this.scheduleId = parcel.readLong();
        this.radioRate24AacUrl = parcel.readString();
        this.radioRate24TsUrl = parcel.readString();
        this.radioRate64AacUrl = parcel.readString();
        this.radioRate64TsUrl = parcel.readString();
        this.programId = parcel.readLong();
        this.radioId = parcel.readLong();
        this.isLike = parcel.readInt() == 1;
        this.isAutoPaused = parcel.readInt() == 1;
        this.radioName = parcel.readString();
        this.playSource = parcel.readInt();
        this.timeline = parcel.readLong();
        this.sequenceId = parcel.readString();
        this.playPathHq = parcel.readString();
        this.free = parcel.readInt() == 1;
        this.authorized = parcel.readInt() == 1;
        this.isPaid = parcel.readInt() == 1;
        this.price = parcel.readDouble();
        this.discountedPrice = parcel.readDouble();
        this.priceTypeId = parcel.readInt();
        this.sampleDuration = parcel.readInt();
        this.priceTypeEnum = parcel.readInt();
        this.trackActivityId = parcel.readLong();
        this.extraa = parcel.readInt() == 1;
        this.liveRoomId = parcel.readLong();
        this.playUrlAmr = parcel.readString();
        this.playSizeAmr = parcel.readInt();
        this.hasCopyRight = parcel.readInt() == 1;
        this.updateStatus = parcel.readInt() == 1;
        this.channelId = parcel.readLong();
        this.channelName = parcel.readString();
        this.channelType = parcel.readString();
        this.isVideo = parcel.readInt() == 1;
        this.recSrc = parcel.readString();
        this.recTrack = parcel.readString();
        this.type = parcel.readInt();
        this.authorizedType = parcel.readInt();
        this.isAddToNextTrack = parcel.readInt() == 1;
        this.categoryId = parcel.readInt();
        this.isVipFree = parcel.readInt() == 1;
        this.vipFreeType = parcel.readInt();
        this.templateId = parcel.readInt();
        this.templateUrl = parcel.readString();
        this.ageLevel = parcel.readInt();
        this.isAntiLeech = parcel.readInt() == 1;
        this.vipPriorListenStatus = parcel.readInt();
        this.uid = parcel.readLong();
        this.channelCoverPlay = parcel.readString();
    }

    @Override // com.ximalaya.ting.android.opensdk.model.PlayableModel
    public String toString() {
        return "Track{" + super.toString() + "trackTitle='" + this.trackTitle + "', trackTags='" + this.trackTags + "', trackIntro='" + this.trackIntro + "', coverUrlSmall='" + this.coverUrlSmall + "', coverUrlMiddle='" + this.coverUrlMiddle + "', coverUrlLarge='" + this.coverUrlLarge + "', announcer=" + this.announcer + ", duration=" + this.duration + ", playCount=" + this.playCount + ", favoriteCount=" + this.favoriteCount + ", commentCount=" + this.commentCount + ", downloadCount=" + this.downloadCount + ", playUrl32='" + this.playUrl32 + "', playSize32=" + this.playSize32 + ", playUrl64='" + this.playUrl64 + "', playSize64=" + this.playSize64 + ", playUrl24M4a='" + this.playUrl24M4a + "', playSize24M4a='" + this.playSize24M4a + "', playUrl64M4a='" + this.playUrl64M4a + "', playSize64m4a='" + this.playSize64m4a + "', orderNum=" + this.orderNum + ", orderPositon=" + this.orderPositon + ", downloadTime=" + this.downloadTime + ", downloadUrl='" + this.downloadUrl + "', downloadSize=" + this.downloadSize + ", source=" + this.source + ", updatedAt=" + this.updatedAt + ", album=" + this.album + ", createdAt=" + this.createdAt + ", playSource=" + this.playSource + ", downloadedSaveFilePath='" + this.downloadedSaveFilePath + "', downloadedSize=" + this.downloadedSize + ", trackStatus=" + this.trackStatus + ", downloadStatus=" + this.downloadStatus + ", sequenceId='" + this.sequenceId + "', isAutoPaused=" + this.isAutoPaused + ", insertSequence=" + this.insertSequence + ", timeline=" + this.timeline + ", downloadCreated=" + this.downloadCreated + ", extra=" + this.extraa + ", startTime='" + this.startTime + "', endTime='" + this.endTime + "', scheduleId=" + this.scheduleId + ", programId=" + this.programId + ", radioId=" + this.radioId + ", price=" + this.price + ", discountedPrice=" + this.discountedPrice + ", free=" + this.free + ", authorized=" + this.authorized + ", isPaid=" + this.isPaid + ", uid=" + this.uid + ", priceTypeId=" + this.priceTypeId + ", blockIndex=" + this.blockIndex + ", blockNum=" + this.blockNum + ", protocolVersion=" + this.protocolVersion + ", chargeFileSize=" + this.chargeFileSize + ", sampleDuration=" + this.sampleDuration + ", canDownload=" + this.canDownload + ", radioName='" + this.radioName + "', radioRate24AacUrl='" + this.radioRate24AacUrl + "', radioRate24TsUrl='" + this.radioRate24TsUrl + "', radioRate64AacUrl='" + this.radioRate64AacUrl + "', radioRate64TsUrl='" + this.radioRate64TsUrl + "', isLike=" + this.isLike + ", playPathHq='" + this.playPathHq + "', priceTypeEnum='" + this.priceTypeEnum + "', trackActivityId='" + this.trackActivityId + "', liveRoomId='" + this.liveRoomId + "'}";
    }

    public String getPlayPathHq() {
        return this.playPathHq;
    }

    public void setPlayPathHq(String str) {
        this.playPathHq = str;
    }

    public int getPriceTypeId() {
        return this.priceTypeId;
    }

    public void setPriceTypeId(int i) {
        this.priceTypeId = i;
    }

    public boolean isCanDownload() {
        return this.canDownload;
    }

    public void setCanDownload(boolean z) {
        this.canDownload = z;
    }

    public int getSampleDuration() {
        return this.sampleDuration;
    }

    public void setSampleDuration(int i) {
        this.sampleDuration = i;
    }

    public boolean isAudition() {
        return !this.authorized && this.sampleDuration > 0 && isPayTrack();
    }

    public boolean canPlayTrack() {
        return this.authorized || this.sampleDuration > 0 || this.free || !this.isPaid;
    }

    public boolean isTrailer() {
        return this.isTrailer;
    }

    public void setTrailer(boolean z) {
        this.isTrailer = z;
    }

    public String getPlayUrlAmr() {
        return this.playUrlAmr;
    }

    public void setPlayUrlAmr(String str) {
        this.playUrlAmr = str;
    }

    public int getPlaySizeAmr() {
        return this.playSizeAmr;
    }

    public void setPlaySizeAmr(int i) {
        this.playSizeAmr = i;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public void setCategoryId(int i) {
        this.categoryId = i;
    }

    public String getValidCover() {
        if (!TextUtils.isEmpty(this.coverUrlLarge)) {
            return this.coverUrlLarge;
        }
        if (TextUtils.isEmpty(this.coverUrlMiddle)) {
            return !TextUtils.isEmpty(this.coverUrlSmall) ? this.coverUrlSmall : "";
        }
        return this.coverUrlMiddle;
    }

    public String getTemplateUrl() {
        return this.templateUrl;
    }

    public void setTemplateUrl(String str) {
        this.templateUrl = str;
    }

    public int getTemplateId() {
        return this.templateId;
    }

    public void setTemplateId(int i) {
        this.templateId = i;
    }

    public String getTemplateName() {
        return this.templateName;
    }

    public void setTemplateName(String str) {
        this.templateName = str;
    }

    public boolean isHasSample() {
        return this.hasSample;
    }

    public void setHasSample(boolean z) {
        this.hasSample = z;
    }

    public void setOrderPositionInAlbum(int i) {
        this.orderPositionInAlbum = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getOrderPositionInAlbum() {
        return this.orderPositionInAlbum;
    }

    public boolean isHasCopyRight() {
        return this.hasCopyRight;
    }

    public void setHasCopyRight(boolean z) {
        this.hasCopyRight = z;
    }

    public boolean isUpdateStatus() {
        return this.updateStatus;
    }

    public void setUpdateStatus(boolean z) {
        this.updateStatus = z;
    }

    public long getChannelId() {
        return this.channelId;
    }

    public void setChannelId(long j) {
        this.channelId = j;
    }

    public String getChannelName() {
        return this.channelName;
    }

    public void setChannelName(String str) {
        this.channelName = str;
    }

    public String getChannelCoverPlay() {
        return this.channelCoverPlay;
    }

    public void setChannelCoverPlay(String str) {
        this.channelCoverPlay = str;
    }

    public String getChannelType() {
        return this.channelType;
    }

    public void setChannelType(String str) {
        this.channelType = str;
    }

    public boolean needSaveHistory() {
        return this.type != 4;
    }

    public boolean isAddToNextTrack() {
        return this.isAddToNextTrack;
    }

    public void setAddToNextTrack(boolean z) {
        this.isAddToNextTrack = z;
    }

    public boolean isVipFree() {
        return this.isVipFree;
    }

    public void setVipFree(boolean z) {
        this.isVipFree = z;
    }

    public int getVipFreeType() {
        return this.vipFreeType;
    }

    public void setVipFreeType(int i) {
        this.vipFreeType = i;
    }

    public int getAgeLevel() {
        return this.ageLevel;
    }

    public void setAgeLevel(int i) {
        this.ageLevel = i;
    }

    public void updateBaseInfoByTrack(Track track) {
        if (track == null) {
            return;
        }
        if (track.getAlbum() != null) {
            SubordinatedAlbum album = getAlbum();
            if (album == null) {
                album = new SubordinatedAlbum();
                setAlbum(album);
            }
            album.setAlbumId(track.getAlbum().getAlbumId());
            album.setAlbumTitle(track.getAlbum().getAlbumTitle());
        }
        setCategoryId(track.getCategoryId());
        setCommentCount(track.getCommentCount());
        setCoverUrlLarge(track.getCoverUrlLarge());
        setCoverUrlMiddle(track.getCoverUrlMiddle());
        setCoverUrlSmall(track.getCoverUrlSmall());
        setCreatedAt(track.getCreatedAt());
        setDiscountedPrice(track.getDiscountedPrice());
        setPrice(track.getPrice());
        setDownloadSize(track.getDownloadSize());
        setDuration(track.getDuration());
        setTrackIntro(track.getTrackIntro());
        setAuthorized(track.isAuthorized());
        setFree(track.isFree());
        setLike(track.isLike());
        setPaid(track.isPaid());
        setPriceTypeEnum(track.getPriceTypeEnum());
        setPriceTypeId(track.getPriceTypeId());
        setSampleDuration(track.getSampleDuration());
        setTrackStatus(track.getTrackStatus());
        setTrackTitle(track.getTrackTitle());
        setType(track.getType());
        setUid(track.getUid());
        setDownloadUrl(track.getDownloadUrl());
        setRadioRate64AacUrl(track.getRadioRate64AacUrl());
        setRadioRate24AacUrl(track.getRadioRate24AacUrl());
        setRadioRate64TsUrl(track.getRadioRate64TsUrl());
        setRadioRate24TsUrl(track.getRadioRate24TsUrl());
        setPlayUrl32(track.getPlayUrl32());
        setPlayUrl64(track.getPlayUrl64());
        setPlayUrl24M4a(track.getPlayUrl24M4a());
        setPlayUrl64M4a(track.getPlayUrl64M4a());
        setVipFree(track.isVipFree());
        setVipFreeType(track.getVipFreeType());
        setAuthorizedType(track.getAuthorizedType());
        setHasCopyRight(track.isHasCopyRight());
        setAnnouncer(track.getAnnouncer());
        setUpdateStatus(true);
        setAgeLevel(track.getAgeLevel());
        setAntiLeech(track.isAntiLeech());
        setTemplateId(track.getTemplateId());
        setTemplateUrl(track.getTemplateUrl());
    }

    public b getPlayInfoErrorResponseInfo() {
        return this.playInfoErrorResponseInfo;
    }

    public void setPlayInfoErrorResponseInfo(b bVar) {
        this.playInfoErrorResponseInfo = bVar;
    }
}
