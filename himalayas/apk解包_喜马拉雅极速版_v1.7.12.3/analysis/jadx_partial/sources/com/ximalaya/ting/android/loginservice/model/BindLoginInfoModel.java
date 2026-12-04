package com.ximalaya.ting.android.loginservice.model;

import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;

/* JADX INFO: loaded from: classes2.dex */
public class BindLoginInfoModel {
    private String countryCode;
    private long curTimeStamp;
    private boolean isLoginByEmail;
    private boolean loginByPwd;
    private LoginInfoModelNew loginInfoModel;
    private String mobile;

    public LoginInfoModelNew getLoginInfoModel() {
        return this.loginInfoModel;
    }

    public void setLoginInfoModel(LoginInfoModelNew loginInfoModelNew) {
        this.loginInfoModel = loginInfoModelNew;
    }

    public void setLoginByPwd(boolean z) {
        this.loginByPwd = z;
    }

    public boolean getLoginByPwd() {
        return this.loginByPwd;
    }

    public void setCurTimeStamp(long j) {
        this.curTimeStamp = j;
    }

    public long getCurTimeStamp() {
        return this.curTimeStamp;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }

    public String getMobile() {
        return this.mobile;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public void isLoginByEmail(boolean z) {
        this.isLoginByEmail = z;
    }

    public boolean isLoginByEmail() {
        return this.isLoginByEmail;
    }
}
