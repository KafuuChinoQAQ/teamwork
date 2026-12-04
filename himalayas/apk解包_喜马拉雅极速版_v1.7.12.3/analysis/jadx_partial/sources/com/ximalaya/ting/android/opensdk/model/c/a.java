package com.ximalaya.ting.android.opensdk.model.c;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    @com.google.gson.a.c("id")
    private long albumId;

    @com.google.gson.a.c("album_title")
    private String albumTitle;

    @com.google.gson.a.c("category_name")
    private String categoryName;

    @com.google.gson.a.c("cover_url_small")
    private String coverUrlSmall;

    @com.google.gson.a.c("highlight_album_title")
    private String hightlightAlbumTitle;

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

    public String getHightlightAlbumTitle() {
        return this.hightlightAlbumTitle;
    }

    public void setHightlightAlbumTitle(String str) {
        this.hightlightAlbumTitle = str;
    }

    public String getCategoryName() {
        return this.categoryName;
    }

    public void setCategoryName(String str) {
        this.categoryName = str;
    }

    public String getCoverUrlSmall() {
        return this.coverUrlSmall;
    }

    public void setCoverUrlSmall(String str) {
        this.coverUrlSmall = str;
    }

    public String toString() {
        return "AlbumResult [albumId=" + this.albumId + ", albumTitle=" + this.albumTitle + ", hightlightAlbumTitle=" + this.hightlightAlbumTitle + ", categoryName=" + this.categoryName + ", coverUrlSmall=" + this.coverUrlSmall + "]";
    }
}
