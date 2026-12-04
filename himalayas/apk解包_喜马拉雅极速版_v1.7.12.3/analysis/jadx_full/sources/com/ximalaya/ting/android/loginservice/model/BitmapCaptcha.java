package com.ximalaya.ting.android.loginservice.model;

/* JADX INFO: loaded from: classes2.dex */
public class BitmapCaptcha {
    private String background;
    private int captchaType;
    private String msg;
    private int ret;
    private String token;

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public int getRet() {
        return this.ret;
    }

    public void setRet(int i) {
        this.ret = i;
    }

    public String getBackground() {
        return this.background;
    }

    public void setBackground(String str) {
        this.background = str;
    }

    public int getCaptchaType() {
        return this.captchaType;
    }

    public void setCaptchaType(int i) {
        this.captchaType = i;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }
}
