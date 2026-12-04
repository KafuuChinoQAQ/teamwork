package com.ximalaya.ting.android.host.data.model.d;

import com.coloros.mcssdk.mode.Message;
import com.google.gson.a.c;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.opensdk.model.album.Announcer;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    @c(value = "albumCover", zk = {"coverLarge"})
    private String albumCover;
    private long albumId;

    @c(value = "albumTitle", zk = {Message.TITLE})
    private String albumTitle;
    private String avatar;
    private String discountedPrice;
    private String displayDiscountedPrice;
    private String displayPrice;
    private int dynamicType;
    private String intro;
    private int isFinished;
    private boolean isPaid;
    private boolean isTop;

    @c(value = "lastUpdateAt", zk = {"updatedAt"})
    private long lastUpdateAt;
    private String nickname;
    private String playPath32;
    private String playPath64;
    private int playsCounts;
    private String price;
    private int priceTypeEnum;
    private String recReason;
    private String recSrc;
    private String recTrack;
    private int serialState;

    @c("status")
    private int status;
    private String timeline;
    private long trackId;
    private String trackTitle;
    private int trackType;
    private int tracks;
    private long uid;
    private int unreadNum;

    public String getPrice() {
        return this.price;
    }

    public void setPrice(String str) {
        this.price = str;
    }

    public String getDiscountedPrice() {
        return this.discountedPrice;
    }

    public void setDiscountedPrice(String str) {
        this.discountedPrice = str;
    }

    public boolean isPaid() {
        return this.isPaid;
    }

    public void setIsPaid(boolean z) {
        this.isPaid = z;
    }

    public int getPriceTypeEnum() {
        return this.priceTypeEnum;
    }

    public int isFinished() {
        return this.isFinished;
    }

    public int getIsFinished() {
        return this.isFinished;
    }

    public void setIsFinished(int i) {
        this.isFinished = i;
    }

    public int getTracks() {
        return this.tracks;
    }

    public void setTracks(int i) {
        this.tracks = i;
    }

    public void setFinished(int i) {
        this.isFinished = i;
    }

    public void setPriceTypeEnum(int i) {
        this.priceTypeEnum = i;
    }

    public String getDisplayPrice() {
        return this.displayPrice;
    }

    public void setDisplayPrice(String str) {
        this.displayPrice = str;
    }

    public String getDisplayDiscountedPrice() {
        return this.displayDiscountedPrice;
    }

    public void setDisplayDiscountedPrice(String str) {
        this.displayDiscountedPrice = str;
    }

    public int getPlaysCounts() {
        return this.playsCounts;
    }

    public void setPlaysCounts(int i) {
        this.playsCounts = i;
    }

    public String getAlbumCover() {
        return this.albumCover;
    }

    public void setAlbumCover(String str) {
        this.albumCover = str;
    }

    public long getAlbumId() {
        return this.albumId;
    }

    public void setAlbumId(long j) {
        this.albumId = j;
    }

    public String getAlbumTitle() {
        return this.albumTitle;
    }

    public void setAlbumTitle(String str) {
        this.albumTitle = str;
    }

    public long getLastUpdateAt() {
        return this.lastUpdateAt;
    }

    public void setLastUpdateAt(long j) {
        this.lastUpdateAt = j;
    }

    public void setPaid(boolean z) {
        this.isPaid = z;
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

    public String getRecReason() {
        return this.recReason;
    }

    public void setRecReason(String str) {
        this.recReason = str;
    }

    public int getDynamicType() {
        return this.dynamicType;
    }

    public void setDynamicType(int i) {
        this.dynamicType = i;
    }

    public long getUid() {
        return this.uid;
    }

    public void setUid(long j) {
        this.uid = j;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public long getTrackId() {
        return this.trackId;
    }

    public void setTrackId(long j) {
        this.trackId = j;
    }

    public String getTrackTitle() {
        return this.trackTitle;
    }

    public void setTrackTitle(String str) {
        this.trackTitle = str;
    }

    public int getTrackType() {
        return this.trackType;
    }

    public void setTrackType(int i) {
        this.trackType = i;
    }

    public String getPlayPath32() {
        return this.playPath32;
    }

    public void setPlayPath32(String str) {
        this.playPath32 = str;
    }

    public String getPlayPath64() {
        return this.playPath64;
    }

    public void setPlayPath64(String str) {
        this.playPath64 = str;
    }

    public String getTimeline() {
        return this.timeline;
    }

    public void setTimeline(String str) {
        this.timeline = str;
    }

    public boolean isTop() {
        return this.isTop;
    }

    public void setTop(boolean z) {
        this.isTop = z;
    }

    public int getUnreadNum() {
        return this.unreadNum;
    }

    public void setUnreadNum(int i) {
        this.unreadNum = i;
    }

    public int getSerialState() {
        return this.serialState;
    }

    public void setSerialState(int i) {
        this.serialState = i;
    }

    public int getStatus() {
        return this.status;
    }

    public static Album AttentionModel2Album(b bVar) {
        Album album = new Album();
        album.setCoverUrlLarge(bVar.getAlbumCover());
        album.setCoverUrlMiddle(bVar.getAlbumCover());
        album.setCoverUrlSmall(bVar.getAlbumCover());
        album.setId(bVar.getAlbumId());
        album.setAlbumTitle(bVar.getAlbumTitle());
        album.setUpdatedAt(bVar.getLastUpdateAt());
        Announcer announcer = new Announcer();
        announcer.setAnnouncerId(bVar.getUid());
        announcer.setAvatarUrl(bVar.getAvatar());
        announcer.setNickname(bVar.getNickname());
        album.setAnnouncer(announcer);
        return album;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public String getIntro() {
        return this.intro;
    }

    public void setIntro(String str) {
        this.intro = str;
    }
}
