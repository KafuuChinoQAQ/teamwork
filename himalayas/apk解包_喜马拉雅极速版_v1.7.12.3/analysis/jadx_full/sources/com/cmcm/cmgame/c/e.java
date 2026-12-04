package com.cmcm.cmgame.c;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e {

    @com.google.gson.a.c("data")
    private Map<String, a> data;

    @com.google.gson.a.c("code")
    private int code = -1;

    @com.google.gson.a.c("msg")
    private String msg = null;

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

    public void setData(Map<String, a> map) {
        this.data = map;
    }

    public Map<String, a> getData() {
        return this.data;
    }

    public boolean isSuccess() {
        return this.code == 0;
    }
}
