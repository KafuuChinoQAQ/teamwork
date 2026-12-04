package com.ximalaya.ting.android.host.model.ad;

import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;

/* JADX INFO: loaded from: classes2.dex */
public class AnchorAlbumAd extends Advertis {
    public static final String PROMOTE_TYPE_ALBUM = "ALBUM";
    public static final String PROMOTE_TYPE_LIVE = "LIVE";
    public static final String PROMOTE_TYPE_MIRCO = "MICRO";
    public static final String PROMOTE_TYPE_TRACK = "TRACK";
    private int categoryId;
    private int[] keywordIds;
    private String positionName;
    private String promoteAlbumId;
    private String promoteType;
    private boolean showed = false;
    private a subDataDetail;
    private int subcategoryId;

    public String getPositionName() {
        return this.positionName;
    }

    public void setPositionName(String str) {
        this.positionName = str;
    }

    public String getPromoteAlbumId() {
        return this.promoteAlbumId;
    }

    public void setPromoteAlbumId(String str) {
        this.promoteAlbumId = str;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public void setCategoryId(int i) {
        this.categoryId = i;
    }

    public int getSubcategoryId() {
        return this.subcategoryId;
    }

    public void setSubcategoryId(int i) {
        this.subcategoryId = i;
    }

    public int[] getKeywordIds() {
        return this.keywordIds;
    }

    public void setKeywordIds(int[] iArr) {
        this.keywordIds = iArr;
    }

    public d.a createAdReportModel(String str, int i) {
        d.a aVarNewBuilder = d.newBuilder(str, this.positionName);
        aVarNewBuilder.categoryId(this.categoryId);
        aVarNewBuilder.subcategoryId(this.subcategoryId);
        aVarNewBuilder.keywordId(this.keywordIds);
        aVarNewBuilder.position(i);
        return aVarNewBuilder;
    }

    public boolean isShowed() {
        return this.showed;
    }

    public void setShowed(boolean z) {
        this.showed = z;
    }

    public String getPromoteType() {
        return this.promoteType;
    }

    public void setPromoteType(String str) {
        this.promoteType = str;
    }

    public a getSubDataDetail() {
        return this.subDataDetail;
    }

    public void setSubDataDetail(a aVar) {
        this.subDataDetail = aVar;
    }

    public class a {
        private long num;

        public a() {
        }

        public long getNum() {
            return this.num;
        }

        public void setNum(long j) {
            this.num = j;
        }
    }
}
