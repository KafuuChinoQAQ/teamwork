package com.ximalaya.ting.android.host.model.b;

import com.tencent.smtt.sdk.TbsVideoCacheTask;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private int articleCount;

    @com.google.gson.a.c("hasNews")
    private boolean hasNews;

    @com.google.gson.a.c("hasPermissionToCreateCommunity")
    private boolean hasPermissionToCreateCommunity;
    private int id;
    private String introduce;
    private boolean isJoin;

    @com.google.gson.a.c("isShowRedDot")
    private boolean isShowRedDot;
    private String logo;
    private String logoMiddle;
    private String logoSmall;
    private int memberCount;
    private String name;

    @com.google.gson.a.c("noticeText")
    private String noticeText;
    private int sectionId;

    @com.google.gson.a.c("showDetail")
    private String showDetail;

    @com.google.gson.a.c("showRedDotStrategy")
    private int showRedDotStrategy;

    @com.google.gson.a.c("showType")
    private int showType;
    private int type;

    @com.google.gson.a.c(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL)
    private String url;

    public String getUrl() {
        return this.url;
    }

    public int getShowRedDotStrategy() {
        return this.showRedDotStrategy;
    }

    public boolean isShowRedDot() {
        return this.isShowRedDot;
    }

    public boolean isHasNews() {
        return this.hasNews;
    }

    public int getShowType() {
        return this.showType;
    }

    public String getShowDetail() {
        return this.showDetail;
    }

    public int getArticleCount() {
        return this.articleCount;
    }

    public void setArticleCount(int i) {
        this.articleCount = i;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getIntroduce() {
        return this.introduce;
    }

    public void setIntroduce(String str) {
        this.introduce = str;
    }

    public boolean isJoin() {
        return this.isJoin;
    }

    public void setJoin(boolean z) {
        this.isJoin = z;
    }

    public String getLogo() {
        return this.logo;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public String getLogoMiddle() {
        return this.logoMiddle;
    }

    public void setLogoMiddle(String str) {
        this.logoMiddle = str;
    }

    public String getLogoSmall() {
        return this.logoSmall;
    }

    public void setLogoSmall(String str) {
        this.logoSmall = str;
    }

    public int getMemberCount() {
        return this.memberCount;
    }

    public void setMemberCount(int i) {
        this.memberCount = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getSectionId() {
        return this.sectionId;
    }

    public void setSectionId(int i) {
        this.sectionId = i;
    }

    public String getNoticeText() {
        return this.noticeText;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public boolean isHasPermissionToCreateCommunity() {
        return this.hasPermissionToCreateCommunity;
    }
}
