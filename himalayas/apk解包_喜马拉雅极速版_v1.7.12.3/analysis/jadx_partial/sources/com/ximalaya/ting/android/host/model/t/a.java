package com.ximalaya.ting.android.host.model.t;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    List<Object> dubWorkInfos;
    boolean hasMore;
    int maxPageId;
    int pageId;
    int pageSize;
    int totalCount;

    public List<Object> getDubWorkInfos() {
        return this.dubWorkInfos;
    }

    public void setDubWorkInfos(List<Object> list) {
        this.dubWorkInfos = list;
    }

    public int getMaxPageId() {
        return this.maxPageId;
    }

    public void setMaxPageId(int i) {
        this.maxPageId = i;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(int i) {
        this.pageSize = i;
    }

    public int getPageId() {
        return this.pageId;
    }

    public void setPageId(int i) {
        this.pageId = i;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(int i) {
        this.totalCount = i;
    }
}
