package com.ximalaya.ting.android.b.a.a;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b<T> {
    private int code;
    private a<T> data;
    private String msg;

    public int getCode() {
        return this.code;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public a<T> getData() {
        return this.data;
    }

    public void setData(a<T> aVar) {
        this.data = aVar;
    }

    public boolean hasMore() {
        a<T> aVar = this.data;
        return aVar != null && aVar.hasMore();
    }

    public List<T> getDataList() {
        a<T> aVar = this.data;
        if (aVar != null) {
            return aVar.getResult();
        }
        return null;
    }

    public int getDataListSize() {
        a<T> aVar = this.data;
        if (aVar != null) {
            return aVar.getResult().size();
        }
        return 0;
    }
}
