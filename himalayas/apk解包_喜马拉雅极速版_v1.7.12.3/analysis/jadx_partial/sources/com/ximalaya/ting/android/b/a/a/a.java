package com.ximalaya.ting.android.b.a.a;

import com.google.gson.a.c;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a<T> {
    private boolean hasMore;
    private int pageNo;
    private int pageSize;

    @c(value = "result", zk = {"dubWorkInfos"})
    private List<T> result;
    private int totalCount;
    private int totalPage;

    public int getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(int i) {
        this.pageSize = i;
    }

    public int getPageNo() {
        return this.pageNo;
    }

    public void setPageNo(int i) {
        this.pageNo = i;
    }

    public int getTotalPage() {
        return this.totalPage;
    }

    public void setTotalPage(int i) {
        this.totalPage = i;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(int i) {
        this.totalCount = i;
    }

    public List<T> getResult() {
        return this.result;
    }

    public void setResult(List<T> list) {
        this.result = list;
    }

    public boolean hasMore() {
        return this.pageNo < this.totalPage || this.hasMore;
    }
}
