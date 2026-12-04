package com.ximalaya.ting.android.loginservice.base;

/* JADX INFO: loaded from: classes2.dex */
public class LoginFailMsg {
    public static final int ERROR_CODE_AUTH_FAIL = 666;
    public static final int ERROR_CODE_CANCLE = -2;
    private int errorCode;
    private String errorMsg;

    public LoginFailMsg() {
    }

    public LoginFailMsg(int i, String str) {
        this.errorCode = i;
        this.errorMsg = str;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public void setErrorCode(int i) {
        this.errorCode = i;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }
}
