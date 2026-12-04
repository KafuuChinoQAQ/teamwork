package com.ximalaya.ting.android.host.model.ad;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class n {
    private String name;
    private long sort;
    private String suffix;
    private String surfaceUrl;
    private long topicId;
    private long userCount;
    private List<m> users;

    public long getTopicId() {
        return this.topicId;
    }

    public void setTopicId(long j) {
        this.topicId = j;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public void setSuffix(String str) {
        this.suffix = str;
    }

    public long getUserCount() {
        return this.userCount;
    }

    public void setUserCount(long j) {
        this.userCount = j;
    }

    public String getSurfaceUrl() {
        return this.surfaceUrl;
    }

    public void setSurfaceUrl(String str) {
        this.surfaceUrl = str;
    }

    public long getSort() {
        return this.sort;
    }

    public void setSort(long j) {
        this.sort = j;
    }

    public List<m> getUsers() {
        return this.users;
    }

    public void setUsers(List<m> list) {
        this.users = list;
    }
}
