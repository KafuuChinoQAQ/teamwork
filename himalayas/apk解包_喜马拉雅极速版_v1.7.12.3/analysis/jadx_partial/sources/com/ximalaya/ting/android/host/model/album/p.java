package com.ximalaya.ting.android.host.model.album;

/* JADX INFO: loaded from: classes2.dex */
public class p {
    private String cover;
    private int id;
    private int liveStatus;
    private int liveType;
    private int openType;
    private int participationCount;
    private int planLessonCount;
    private String subTitle;
    private String title;
    private int uid;

    public int getLiveStatus() {
        return this.liveStatus;
    }

    public void setLiveStatus(int i) {
        this.liveStatus = i;
    }

    public int getPlanLessonCount() {
        return this.planLessonCount;
    }

    public void setPlanLessonCount(int i) {
        this.planLessonCount = i;
    }

    public void setId(int i) {
        this.id = i;
    }

    public int getId() {
        return this.id;
    }

    public void setUid(int i) {
        this.uid = i;
    }

    public int getUid() {
        return this.uid;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public String getCover() {
        return this.cover;
    }

    public int getOpenType() {
        return this.openType;
    }

    public void setOpenType(int i) {
        this.openType = i;
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    public int getLiveType() {
        return this.liveType;
    }

    public void setLiveType(int i) {
        this.liveType = i;
    }

    public int getParticipationCount() {
        return this.participationCount;
    }

    public void setParticipationCount(int i) {
        this.participationCount = i;
    }

    public String toString() {
        return "MicroLessonBean{id=" + this.id + ", uid=" + this.uid + ", liveType=" + this.liveType + ", title='" + this.title + "', cover='" + this.cover + "', openType=" + this.openType + ", participationCount=" + this.participationCount + ", planLessonCount=" + this.planLessonCount + ", subTitle='" + this.subTitle + "'}";
    }
}
