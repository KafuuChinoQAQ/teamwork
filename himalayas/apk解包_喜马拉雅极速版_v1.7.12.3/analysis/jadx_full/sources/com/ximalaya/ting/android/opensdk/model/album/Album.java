package com.ximalaya.ting.android.opensdk.model.album;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.google.gson.a.c;
import com.ximalaya.ting.android.host.xdcs.a.b;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Album implements Parcelable {
    public static final int ALBUM_PRICE_TYPE_SINGLE = 1;
    public static final int ALBUM_PRICE_TYPE_WHOLE = 2;
    public static final Parcelable.Creator<Album> CREATOR = new Parcelable.Creator<Album>() { // from class: com.ximalaya.ting.android.opensdk.model.album.Album.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Album createFromParcel(Parcel parcel) {
            return new Album(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Album[] newArray(int i) {
            return new Album[i];
        }
    };
    private int ageLevel;

    @c("album_intro")
    private String albumIntro;

    @c("album_rich_intro")
    private String albumRichIntro;

    @c("album_score")
    private String albumScore;

    @c("album_tags")
    private String albumTags;

    @c(value = "album_title", zk = {Message.TITLE})
    private String albumTitle;

    @c("announcer")
    private Announcer announcer;

    @c("based_relative_album_id")
    private long basedRelativeAlbumId;

    @c("buy_notes")
    private String buyNotes;

    @c("can_download")
    private boolean canDownload;

    @c(b.CATEGORY_ID)
    private int categoryId;

    @c("composed_price_type")
    private int composedPriceType;

    @c("cover_url_large")
    private String coverUrlLarge;

    @c("cover_url_middle")
    private String coverUrlMiddle;

    @c("cover_url_small")
    private String coverUrlSmall;

    @c("created_at")
    private long createdAt;

    @c("detail_banner_url")
    private String detailBannerUrl;

    @c("estimated_track_count")
    private int estimatedTrackCount;

    @c("expected_revenue")
    private String expectedRevenue;

    @c("favorite_count")
    private long favoriteCount;

    @c("free_track_count")
    private int freeTrackCount;

    @c("free_track_ids")
    private String freeTrackIds;

    @c("has_sample")
    private boolean hasSample;

    @c(value = "id", zk = {b.ALBUMID})
    private long id;

    @c(value = "include_track_count", zk = {"tracksCount"})
    private long includeTrackCount;

    @c("is_finished")
    private int isFinished;

    @c("is_paid")
    private boolean isPaid;

    @c("last_uptrack")
    private LastUpTrack lastUptrack;

    @c(value = "play_count", zk = {"playsCount"})
    private long playCount;

    @c("price_type_detail")
    private String priceTypeDetails;

    @c("price_type_info")
    private List<Object> priceTypeInfos;
    private String realLink;

    @c("recommend_trace")
    private String recommendTrace;

    @c("recommend_track")
    private RecommendTrack recommendTrack;

    @c("recommend_src")
    private String recommentSrc;

    @c("sale_intro")
    private String saleIntro;

    @c("share_count")
    private String shareCount;
    private long soundLastListenId;

    @c("speaker_content")
    private String speakerContent;

    @c("speaker_intro")
    private String speakerIntro;

    @c("speaker_title")
    private String speakerTitle;

    @c("subscribe_count")
    private long subscribeCount;
    private List<Track> tracks;

    @c("tracks_natural_ordered")
    private boolean tracksNaturalOrdered;

    @c("updated_at")
    private long updatedAt;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Album() {
    }

    public Album(Parcel parcel) {
        this.id = parcel.readLong();
        this.albumTitle = parcel.readString();
        this.albumTags = parcel.readString();
        this.albumIntro = parcel.readString();
        this.coverUrlSmall = parcel.readString();
        this.coverUrlMiddle = parcel.readString();
        this.coverUrlLarge = parcel.readString();
        this.announcer = (Announcer) parcel.readParcelable(Announcer.class.getClassLoader());
        this.playCount = parcel.readLong();
        this.favoriteCount = parcel.readLong();
        this.includeTrackCount = parcel.readLong();
        this.lastUptrack = (LastUpTrack) parcel.readParcelable(LastUpTrack.class.getClassLoader());
        this.recommendTrack = (RecommendTrack) parcel.readParcelable(RecommendTrack.class.getClassLoader());
        this.updatedAt = parcel.readLong();
        this.createdAt = parcel.readLong();
        this.soundLastListenId = parcel.readLong();
        this.isFinished = parcel.readInt();
        this.recommentSrc = parcel.readString();
        this.basedRelativeAlbumId = parcel.readLong();
        this.recommendTrace = parcel.readString();
        this.shareCount = parcel.readString();
    }

    public static Parcelable.Creator<Album> getCREATOR() {
        return CREATOR;
    }

    public long getId() {
        return this.id;
    }

    public void setId(long j) {
        this.id = j;
    }

    public String getAlbumTitle() {
        return this.albumTitle;
    }

    public void setAlbumTitle(String str) {
        this.albumTitle = str;
    }

    public String getAlbumTags() {
        return this.albumTags;
    }

    public void setAlbumTags(String str) {
        this.albumTags = str;
    }

    public String getAlbumIntro() {
        return this.albumIntro;
    }

    public void setAlbumIntro(String str) {
        this.albumIntro = str;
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

    public Announcer getAnnouncer() {
        return this.announcer;
    }

    public void setAnnouncer(Announcer announcer) {
        this.announcer = announcer;
    }

    public long getPlayCount() {
        return this.playCount;
    }

    public void setPlayCount(long j) {
        this.playCount = j;
    }

    public long getFavoriteCount() {
        return this.favoriteCount;
    }

    public void setFavoriteCount(long j) {
        this.favoriteCount = j;
    }

    public long getIncludeTrackCount() {
        return this.includeTrackCount;
    }

    public void setIncludeTrackCount(long j) {
        this.includeTrackCount = j;
    }

    public LastUpTrack getLastUptrack() {
        return this.lastUptrack;
    }

    public void setLastUptrack(LastUpTrack lastUpTrack) {
        this.lastUptrack = lastUpTrack;
    }

    public RecommendTrack getRecommendTrack() {
        return this.recommendTrack;
    }

    public void setRecommendTrack(RecommendTrack recommendTrack) {
        this.recommendTrack = recommendTrack;
    }

    public long getUpdatedAt() {
        return this.updatedAt;
    }

    public void setUpdatedAt(long j) {
        this.updatedAt = j;
    }

    public long getCreatedAt() {
        return this.createdAt;
    }

    public void setCreatedAt(long j) {
        this.createdAt = j;
    }

    public long getSoundLastListenId() {
        return this.soundLastListenId;
    }

    public void setSoundLastListenId(long j) {
        this.soundLastListenId = j;
    }

    public int getIsFinished() {
        return this.isFinished;
    }

    public void setIsFinished(int i) {
        this.isFinished = i;
    }

    public String getRecommentSrc() {
        return this.recommentSrc;
    }

    public void setRecommentSrc(String str) {
        this.recommentSrc = str;
    }

    public long getBasedRelativeAlbumId() {
        return this.basedRelativeAlbumId;
    }

    public void setBasedRelativeAlbumId(long j) {
        this.basedRelativeAlbumId = j;
    }

    public String getRecommendTrace() {
        return this.recommendTrace;
    }

    public void setRecommendTrace(String str) {
        this.recommendTrace = str;
    }

    public String getShareCount() {
        return this.shareCount;
    }

    public void setShareCount(String str) {
        this.shareCount = str;
    }

    public List<Track> getTracks() {
        return this.tracks;
    }

    public void setTracks(List<Track> list) {
        this.tracks = list;
    }

    public String toString() {
        return "Album [id=" + this.id + ", albumTitle=" + this.albumTitle + ", albumTags=" + this.albumTags + ", albumIntro=" + this.albumIntro + ", coverUrlSmall=" + this.coverUrlSmall + ", coverUrlMiddle=" + this.coverUrlMiddle + ", coverUrlLarge=" + this.coverUrlLarge + ", announcer=" + this.announcer + ", playCount=" + this.playCount + ", favoriteCount=" + this.favoriteCount + ", includeTrackCount=" + this.includeTrackCount + ", lastUptrack=" + this.lastUptrack + ", recommendTrack=" + this.recommendTrack + ", updatedAt=" + this.updatedAt + ", createdAt=" + this.createdAt + ", soundLastListenId=" + this.soundLastListenId + ", isFinished=" + this.isFinished + ", recommentSrc=" + this.recommentSrc + ", basedRelativeAlbumId=" + this.basedRelativeAlbumId + ", recommendTrace=" + this.recommendTrace + ", shareCount=" + this.shareCount + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.albumTitle);
        parcel.writeString(this.albumTags);
        parcel.writeString(this.albumIntro);
        parcel.writeString(this.coverUrlSmall);
        parcel.writeString(this.coverUrlMiddle);
        parcel.writeString(this.coverUrlLarge);
        parcel.writeParcelable(this.announcer, i);
        parcel.writeLong(this.playCount);
        parcel.writeLong(this.favoriteCount);
        parcel.writeLong(this.includeTrackCount);
        parcel.writeParcelable(this.lastUptrack, i);
        parcel.writeParcelable(this.recommendTrack, i);
        parcel.writeLong(this.updatedAt);
        parcel.writeLong(this.soundLastListenId);
        parcel.writeLong(this.createdAt);
        parcel.writeInt(this.isFinished);
        parcel.writeString(this.recommentSrc);
        parcel.writeLong(this.basedRelativeAlbumId);
        parcel.writeString(this.recommendTrace);
        parcel.writeString(this.shareCount);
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

    public String getMiddleCover() {
        if (!TextUtils.isEmpty(this.coverUrlMiddle)) {
            return this.coverUrlMiddle;
        }
        if (TextUtils.isEmpty(this.coverUrlLarge)) {
            return !TextUtils.isEmpty(this.coverUrlSmall) ? this.coverUrlSmall : "";
        }
        return this.coverUrlLarge;
    }

    public String getLargeCover() {
        if (!TextUtils.isEmpty(this.coverUrlLarge)) {
            return this.coverUrlLarge;
        }
        if (TextUtils.isEmpty(this.coverUrlMiddle)) {
            return !TextUtils.isEmpty(this.coverUrlSmall) ? this.coverUrlSmall : "";
        }
        return this.coverUrlMiddle;
    }

    public boolean isCanDownload() {
        return this.canDownload;
    }

    public void setCanDownload(boolean z) {
        this.canDownload = z;
    }

    public long getSubscribeCount() {
        return this.subscribeCount;
    }

    public void setSubscribeCount(long j) {
        this.subscribeCount = j;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public void setCategoryId(int i) {
        this.categoryId = i;
    }

    public boolean isTracksNaturalOrdered() {
        return this.tracksNaturalOrdered;
    }

    public void setTracksNaturalOrdered(boolean z) {
        this.tracksNaturalOrdered = z;
    }

    public boolean isPaid() {
        return this.isPaid;
    }

    public void setIsPaid(boolean z) {
        this.isPaid = z;
    }

    public int getEstimatedTrackCount() {
        return this.estimatedTrackCount;
    }

    public void setEstimatedTrackCount(int i) {
        this.estimatedTrackCount = i;
    }

    public String getAlbumRichIntro() {
        return this.albumRichIntro;
    }

    public void setAlbumRichIntro(String str) {
        this.albumRichIntro = str;
    }

    public String getSpeakerIntro() {
        return this.speakerIntro;
    }

    public void setSpeakerIntro(String str) {
        this.speakerIntro = str;
    }

    public int getFreeTrackCount() {
        return this.freeTrackCount;
    }

    public void setFreeTrackCount(int i) {
        this.freeTrackCount = i;
    }

    public String getFreeTrackIds() {
        return this.freeTrackIds;
    }

    public void setFreeTrackIds(String str) {
        this.freeTrackIds = str;
    }

    public String getSaleIntro() {
        return this.saleIntro;
    }

    public void setSaleIntro(String str) {
        this.saleIntro = str;
    }

    public String getExpectedRevenue() {
        return this.expectedRevenue;
    }

    public void setExpectedRevenue(String str) {
        this.expectedRevenue = str;
    }

    public String getBuyNotes() {
        return this.buyNotes;
    }

    public void setBuyNotes(String str) {
        this.buyNotes = str;
    }

    public String getSpeakerTitle() {
        return this.speakerTitle;
    }

    public void setSpeakerTitle(String str) {
        this.speakerTitle = str;
    }

    public String getSpeakerContent() {
        return this.speakerContent;
    }

    public void setSpeakerContent(String str) {
        this.speakerContent = str;
    }

    public boolean isHasSample() {
        return this.hasSample;
    }

    public void setHasSample(boolean z) {
        this.hasSample = z;
    }

    public int getComposedPriceType() {
        return this.composedPriceType;
    }

    public void setComposedPriceType(int i) {
        this.composedPriceType = i;
    }

    public String getDetailBannerUrl() {
        return this.detailBannerUrl;
    }

    public void setDetailBannerUrl(String str) {
        this.detailBannerUrl = str;
    }

    public String getAlbumScore() {
        return this.albumScore;
    }

    public void setAlbumScore(String str) {
        this.albumScore = str;
    }

    public List<Object> getPriceTypeInfos() {
        return this.priceTypeInfos;
    }

    public void setPriceTypeInfos(List<Object> list) {
        this.priceTypeInfos = list;
    }

    public String getPriceTypeDetails() {
        return this.priceTypeDetails;
    }

    public void setPriceTypeDetails(String str) {
        this.priceTypeDetails = str;
    }

    public String getRealLink() {
        return this.realLink;
    }

    public void setRealLink(String str) {
        this.realLink = str;
    }

    public int getAgeLevel() {
        return this.ageLevel;
    }

    public void setAgeLevel(int i) {
        this.ageLevel = i;
    }
}
