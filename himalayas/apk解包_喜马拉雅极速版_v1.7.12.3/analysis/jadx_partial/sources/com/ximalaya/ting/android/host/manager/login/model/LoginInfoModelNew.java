package com.ximalaya.ting.android.host.manager.login.model;

import android.text.TextUtils;
import com.ximalaya.ting.android.loginservice.BaseResponse;

/* JADX INFO: loaded from: classes2.dex */
public class LoginInfoModelNew extends BaseResponse {
    private String bizKey;
    private String captchaInfo;
    private String email;
    private String fakeToken;
    private boolean isFirst;
    private boolean isVip;
    private String loginType;
    private boolean mHasCreateGroupPermission;
    private String mMobileLargeLogo;
    private String mMobileMiddleLogo;
    private String mMobileSmallLogo;
    private String mNickname;
    private boolean mVerified;
    private String mobile;
    private String mobileCipher;
    private String mobileMask;
    private String smsKey;
    private boolean toSetPwd;
    private String token;
    private long uid;
    private int userType;

    public long getUid() {
        return this.uid;
    }

    public void setUid(long j) {
        this.uid = j;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public String getLoginType() {
        return this.loginType;
    }

    public void setLoginType(String str) {
        this.loginType = str;
    }

    public int getUserType() {
        return this.userType;
    }

    public void setUserType(int i) {
        this.userType = i;
    }

    public boolean getToSetPwd() {
        return this.toSetPwd;
    }

    public void setToSetPwd(boolean z) {
        this.toSetPwd = z;
    }

    public String getMobileMask() {
        return this.mobileMask;
    }

    public void setMobileMask(String str) {
        this.mobileMask = str;
    }

    public String getMobileCipher() {
        return this.mobileCipher;
    }

    public void setMobileCipher(String str) {
        this.mobileCipher = str;
    }

    public String getCaptchaInfo() {
        return this.captchaInfo;
    }

    public void setCaptchaInfo(String str) {
        this.captchaInfo = str;
    }

    public String getBizKey() {
        return this.bizKey;
    }

    public void setBizKey(String str) {
        this.bizKey = str;
    }

    public boolean isFirst() {
        return this.isFirst;
    }

    public void setFirst(boolean z) {
        this.isFirst = z;
    }

    public void setNickname(String str) {
        this.mNickname = str;
    }

    public String getNickname() {
        return this.mNickname;
    }

    public void setMobileLargeLogo(String str) {
        this.mMobileLargeLogo = str;
    }

    public String getMobileLargeLogo() {
        return this.mMobileLargeLogo;
    }

    public void setMobileMiddleLogo(String str) {
        this.mMobileMiddleLogo = str;
    }

    public String getMobileMiddleLogo() {
        return this.mMobileMiddleLogo;
    }

    public void setMobileSmallLogo(String str) {
        this.mMobileSmallLogo = str;
    }

    public String getMobileSmallLogo() {
        if (!TextUtils.isEmpty(this.mMobileSmallLogo)) {
            return this.mMobileSmallLogo;
        }
        if (!TextUtils.isEmpty(this.mMobileMiddleLogo)) {
            return this.mMobileMiddleLogo;
        }
        return this.mMobileLargeLogo;
    }

    public void setVip(boolean z) {
        this.isVip = z;
    }

    public boolean getVip() {
        return this.isVip;
    }

    public boolean isVip() {
        return this.isVip;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }

    public String getMobile() {
        return this.mobile;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public String getEmail() {
        return this.email;
    }

    public boolean isVerified() {
        return this.mVerified;
    }

    public void setVerified(boolean z) {
        this.mVerified = z;
    }

    public void setHasCreateGroupPermission(boolean z) {
        this.mHasCreateGroupPermission = z;
    }

    public boolean getHasCreateGroupPermission() {
        return this.mHasCreateGroupPermission;
    }

    public String getFakeToken() {
        return this.fakeToken;
    }

    public void setFakeToken(String str) {
        this.fakeToken = str;
    }

    public String getSmsKey() {
        return this.smsKey;
    }

    public void setSmsKey(String str) {
        this.smsKey = str;
    }
}
