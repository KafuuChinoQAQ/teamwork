package com.ximalaya.ting.android.loginservice.base;

/* JADX INFO: loaded from: classes2.dex */
public class LoginException extends Exception {
    private int code;
    private String message;

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public int getCode() {
        return this.code;
    }

    public LoginException(int i, String str) {
        super(str);
        this.code = i;
        this.message = str;
    }
}
