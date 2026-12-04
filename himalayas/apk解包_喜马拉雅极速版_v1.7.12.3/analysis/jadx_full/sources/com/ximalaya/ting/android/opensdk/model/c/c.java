package com.ximalaya.ting.android.opensdk.model.c;

import com.ximalaya.ting.android.opensdk.b.e;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class c extends e {

    @com.google.gson.a.c("albums")
    private List<a> albumList;

    @com.google.gson.a.c("album_total_count")
    private int albumTotalCount;

    @com.google.gson.a.c("keywords")
    private List<b> keyWordList;

    @com.google.gson.a.c("keyword_total_count")
    private int keywordTotalCount;

    public int getAlbumTotalCount() {
        return this.albumTotalCount;
    }

    public void setAlbumTotalCount(int i) {
        this.albumTotalCount = i;
    }

    public List<a> getAlbumList() {
        return this.albumList;
    }

    public void setAlbumList(List<a> list) {
        this.albumList = list;
    }

    public int getKeywordTotalCount() {
        return this.keywordTotalCount;
    }

    public void setKeywordTotalCount(int i) {
        this.keywordTotalCount = i;
    }

    public List<b> getKeyWordList() {
        return this.keyWordList;
    }

    public void setKeyWordList(List<b> list) {
        this.keyWordList = list;
    }

    public String toString() {
        return "SuggestWords [albumTotalCount=" + this.albumTotalCount + ", albumList=" + this.albumList + ", keywordTotalCount=" + this.keywordTotalCount + ", keyWordList=" + this.keyWordList + "]";
    }
}
