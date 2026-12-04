package com.ximalaya.ting.android.opensdk.model.b;

import com.google.gson.a.c;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    @c(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID)
    private long categoryId;

    @c("cover_url")
    private String coverUrl;

    @c("rank_content_type")
    private String rankContentType;

    @c("rank_first_item_id")
    private long rankFirstItemId;

    @c("rank_first_item_title")
    private String rankFirstItemTitle;

    @c("index_rank_items")
    private List<b> rankItemList;

    @c("rank_item_num")
    private int rankItemNum;

    @c("rank_key")
    private String rankKey;

    @c("rank_order_num")
    private int rankOrderNum;

    @c("rank_period")
    private int rankPeriod;

    @c("rank_period_type")
    private String rankPeriodType;

    @c("rank_sub_title")
    private String rankSubTitle;

    @c("rank_title")
    private String rankTitle;

    @c("rank_type")
    private int rankType;

    public String getRankKey() {
        return this.rankKey;
    }

    public void setRankKey(String str) {
        this.rankKey = str;
    }

    public String getRankTitle() {
        return this.rankTitle;
    }

    public void setRankTitle(String str) {
        this.rankTitle = str;
    }

    public int getRankType() {
        return this.rankType;
    }

    public void setRankType(int i) {
        this.rankType = i;
    }

    public String getRankSubTitle() {
        return this.rankSubTitle;
    }

    public void setRankSubTitle(String str) {
        this.rankSubTitle = str;
    }

    public int getRankPeriod() {
        return this.rankPeriod;
    }

    public void setRankPeriod(int i) {
        this.rankPeriod = i;
    }

    public String getRankPeriodType() {
        return this.rankPeriodType;
    }

    public void setRankPeriodType(String str) {
        this.rankPeriodType = str;
    }

    public int getRankItemNum() {
        return this.rankItemNum;
    }

    public void setRankItemNum(int i) {
        this.rankItemNum = i;
    }

    public int getRankOrderNum() {
        return this.rankOrderNum;
    }

    public void setRankOrderNum(int i) {
        this.rankOrderNum = i;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public long getCategoryId() {
        return this.categoryId;
    }

    public void setCategoryId(long j) {
        this.categoryId = j;
    }

    public String getRankContentType() {
        return this.rankContentType;
    }

    public void setRankContentType(String str) {
        this.rankContentType = str;
    }

    public long getRankFirstItemId() {
        return this.rankFirstItemId;
    }

    public void setRankFirstItemId(long j) {
        this.rankFirstItemId = j;
    }

    public String getRankFirstItemTitle() {
        return this.rankFirstItemTitle;
    }

    public void setRankFirstItemTitle(String str) {
        this.rankFirstItemTitle = str;
    }

    public List<b> getRankItemList() {
        return this.rankItemList;
    }

    public void setRankItemList(List<b> list) {
        this.rankItemList = list;
    }

    public String toString() {
        return "Rank [rankKey=" + this.rankKey + ", rankTitle=" + this.rankTitle + ", rankType=" + this.rankType + ", rankSubTitle=" + this.rankSubTitle + ", rankPeriod=" + this.rankPeriod + ", rankPeriodType=" + this.rankPeriodType + ", rankItemNum=" + this.rankItemNum + ", rankOrderNum=" + this.rankOrderNum + ", coverUrl=" + this.coverUrl + ", categoryId=" + this.categoryId + ", rankCOntentType=" + this.rankContentType + ", rankFirstItemId=" + this.rankFirstItemId + ", rankFirstItemTitle=" + this.rankFirstItemTitle + ", rankItemList=" + this.rankItemList + "]";
    }
}
