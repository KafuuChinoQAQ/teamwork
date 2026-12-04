package com.sina.weibo.sdk.auth;

/* JADX INFO: loaded from: classes.dex */
public class WbConnectErrorMessage {
    private String errorCode;
    private String errorMessage;

    public WbConnectErrorMessage() {
        this.errorMessage = "not install weibo client!!!!!";
        this.errorCode = "8000";
    }

    public WbConnectErrorMessage(String str, String str2) {
        this.errorMessage = "not install weibo client!!!!!";
        this.errorCode = "8000";
        this.errorMessage = str;
        this.errorCode = str2;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public void setErrorCode(String str) {
        this.errorCode = str;
    }
}
