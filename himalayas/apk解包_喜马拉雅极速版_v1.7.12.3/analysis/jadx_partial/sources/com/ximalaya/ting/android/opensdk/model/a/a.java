package com.ximalaya.ting.android.opensdk.model.a;

import com.google.gson.a.c;
import com.ximalaya.ting.android.opensdk.b.e;

/* JADX INFO: loaded from: classes2.dex */
public class a extends e {

    @c("album_id")
    private long albumId;

    @c("banner_content_type")
    private int bannerContentType;

    @c("id")
    private long bannerId;

    @c("banner_redirect_url")
    private String bannerRedirectUrl;

    @c("banner_short_title")
    private String bannerShortTitle;

    @c("banner_title")
    private String bannerTitle;

    @c("banner_uid")
    private int bannerUid;

    @c("banner_url")
    private String bannerUrl;

    @c("can_share")
    private boolean canShare;

    @c("column_content_type")
    private String columnContentType;

    @c("column_id")
    private int columnId;

    @c("is_external_url")
    private boolean isExternalUrl;

    @c("third_party_url")
    private String thirdPartyUrl;

    @c("track_id")
    private long trackId;

    public long getBannerId() {
        return this.bannerId;
    }

    public void setBannerId(long j) {
        this.bannerId = j;
    }

    public String getBannerTitle() {
        return this.bannerTitle;
    }

    public void setBannerTitle(String str) {
        this.bannerTitle = str;
    }

    public String getBannerShortTitle() {
        return this.bannerShortTitle;
    }

    public void setBannerShortTitle(String str) {
        this.bannerShortTitle = str;
    }

    public String getBannerUrl() {
        return this.bannerUrl;
    }

    public void setBannerUrl(String str) {
        this.bannerUrl = str;
    }

    public String getBannerRedirectUrl() {
        return this.bannerRedirectUrl;
    }

    public void setBannerRedirectUrl(String str) {
        this.bannerRedirectUrl = str;
    }

    public boolean isCanShare() {
        return this.canShare;
    }

    public void setCanShare(boolean z) {
        this.canShare = z;
    }

    public int getBannerContentType() {
        return this.bannerContentType;
    }

    public void setBannerContentType(int i) {
        this.bannerContentType = i;
    }

    public int getBannerUid() {
        return this.bannerUid;
    }

    public void setBannerUid(int i) {
        this.bannerUid = i;
    }

    public long getTrackId() {
        return this.trackId;
    }

    public void setTrackId(long j) {
        this.trackId = j;
    }

    public int getColumnId() {
        return this.columnId;
    }

    public void setColumnId(int i) {
        this.columnId = i;
    }

    public String getColumnContentType() {
        return this.columnContentType;
    }

    public void setColumnContentType(String str) {
        this.columnContentType = str;
    }

    public long getAlbumId() {
        return this.albumId;
    }

    public void setAlbumId(long j) {
        this.albumId = j;
    }

    public String getThirdPartyUrl() {
        return this.thirdPartyUrl;
    }

    public void setThirdPartyUrl(String str) {
        this.thirdPartyUrl = str;
    }

    public String toString() {
        return "RankBanners [bannerId=" + this.bannerId + ", bannerTitle=" + this.bannerTitle + ", bannerShortTitle=" + this.bannerShortTitle + ", bannerUrl=" + this.bannerUrl + ", bannerRedirectUrl=" + this.bannerRedirectUrl + ", canShare=" + this.canShare + ", bannerContentType=" + this.bannerContentType + ", bannerUid=" + this.bannerUid + ", trackId=" + this.trackId + ", columnId=" + this.columnId + ", columnContentType=" + this.columnContentType + ", albumId=" + this.albumId + ", thirdPartyUrl=" + this.thirdPartyUrl + ", isExternalUrl=" + this.isExternalUrl + "]";
    }

    public void setExternalUrl(boolean z) {
        this.isExternalUrl = z;
    }

    public boolean isExternalUrl() {
        return this.isExternalUrl;
    }
}
