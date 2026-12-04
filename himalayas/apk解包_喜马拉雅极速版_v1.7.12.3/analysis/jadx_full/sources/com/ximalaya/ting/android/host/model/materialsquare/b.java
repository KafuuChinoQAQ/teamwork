package com.ximalaya.ting.android.host.model.materialsquare;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private int pageNo;
    private int pageSize;
    private List<MaterialLandingRankInfo> result;
    private long totalCount;
    private int totalPage;

    public int getPageNo() {
        return this.pageNo;
    }

    public void setPageNo(int i) {
        this.pageNo = i;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(int i) {
        this.pageSize = i;
    }

    public int getTotalPage() {
        return this.totalPage;
    }

    public void setTotalPage(int i) {
        this.totalPage = i;
    }

    public long getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(long j) {
        this.totalCount = j;
    }

    public List<MaterialLandingRankInfo> getResult() {
        return this.result;
    }

    public void setResult(List<MaterialLandingRankInfo> list) {
        this.result = list;
    }
}
