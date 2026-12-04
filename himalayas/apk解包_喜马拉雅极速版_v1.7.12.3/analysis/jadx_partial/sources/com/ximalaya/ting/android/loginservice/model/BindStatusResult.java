package com.ximalaya.ting.android.loginservice.model;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BindStatusResult {
    private List<BindStatus> bindStatuses;
    private int code;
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

    public List<BindStatus> getBindStatuses() {
        return this.bindStatuses;
    }

    public void setBindStatuses(List<BindStatus> list) {
        this.bindStatuses = list;
    }
}
