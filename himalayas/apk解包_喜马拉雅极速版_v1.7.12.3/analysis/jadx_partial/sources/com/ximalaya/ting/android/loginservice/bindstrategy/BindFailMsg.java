package com.ximalaya.ting.android.loginservice.bindstrategy;

/* JADX INFO: loaded from: classes2.dex */
public class BindFailMsg {
    private int code;
    private String message;

    public static BindFailMsg createBindFailMsgByCode(int i) {
        return new BindFailMsg(i, IBindCallBack.ERROR_MAPS.get(Integer.valueOf(i)));
    }

    public BindFailMsg(int i, String str) {
        this.code = i;
        this.message = str;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String str) {
        this.message = str;
    }
}
