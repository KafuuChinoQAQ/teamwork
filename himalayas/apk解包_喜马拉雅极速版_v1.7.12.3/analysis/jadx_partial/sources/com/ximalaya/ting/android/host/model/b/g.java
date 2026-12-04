package com.ximalaya.ting.android.host.model.b;

import android.text.TextUtils;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class g extends m {
    private List<Object> bindStatus;
    private String checkCodeUrl;
    private String checkUUID;
    private String countryCode;
    private long curTimeStamp;
    private String fakeToken;
    private boolean gotoValidateMobile;
    private boolean isFirst;
    private boolean loginByPwd;
    private String loginFrom;
    private int loginFromId;
    private String mobileReal;
    private String mobileShow;
    private boolean setPwd;
    private String token;
    private boolean coupons = false;
    private boolean hasCreateGroupPermission = false;

    public boolean getHasCreateGroupPermission() {
        return this.hasCreateGroupPermission;
    }

    public void setHasCreateGroupPermission(boolean z) {
        this.hasCreateGroupPermission = z;
    }

    public boolean isCoupons() {
        return this.coupons;
    }

    public void setCoupons(boolean z) {
        this.coupons = z;
        com.ximalaya.ting.android.xmutil.d.log("需要显示。。。。。。。。。。。。。。。" + z);
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public String getFakeToken(long j, final com.ximalaya.ting.android.opensdk.b.c<String> cVar, boolean z) {
        if (cVar == null) {
            return z ? this.fakeToken : getToken();
        }
        if (!z) {
            cVar.onSuccess(getToken());
            return getToken();
        }
        if (!TextUtils.isEmpty(this.fakeToken) && j == getUid()) {
            cVar.onSuccess(this.fakeToken);
            return this.fakeToken;
        }
        HashMap map = new HashMap();
        map.put(Oauth2AccessToken.KEY_UID, getUid() + "");
        map.put("token", getToken());
        CommonRequestM.getAccessToken(map, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.model.b.g.1
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(String str) {
                cVar.onSuccess(str);
                g.this.fakeToken = str;
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                cVar.onError(i, str);
            }
        });
        return "";
    }

    public String getLoginFrom() {
        return this.loginFrom;
    }

    public void setLoginFrom(String str) {
        this.loginFrom = str;
    }

    public int getLoginFromId() {
        return this.loginFromId;
    }

    public void setLoginFromId(int i) {
        this.loginFromId = i;
    }

    public boolean isFirst() {
        return this.isFirst;
    }

    public void setFirst(boolean z) {
        this.isFirst = z;
    }

    public List<Object> getBindStatus() {
        return this.bindStatus;
    }

    public void setBindStatus(List<Object> list) {
        this.bindStatus = list;
    }

    public String getCheckCodeUrl() {
        return this.checkCodeUrl;
    }

    public void setCheckCodeUrl(String str) {
        this.checkCodeUrl = str;
    }

    public String getCheckUUID() {
        return this.checkUUID;
    }

    public void setCheckUUID(String str) {
        this.checkUUID = str;
    }

    public boolean isSetPwd() {
        return this.setPwd;
    }

    public void setSetPwd(boolean z) {
        this.setPwd = z;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public long getCurTimeStamp() {
        return this.curTimeStamp;
    }

    public void setCurTimeStamp(long j) {
        this.curTimeStamp = j;
    }

    public boolean isLoginByPwd() {
        return this.loginByPwd;
    }

    public void setLoginByPwd(boolean z) {
        this.loginByPwd = z;
    }

    public boolean isGotoValidateMobile() {
        return this.gotoValidateMobile;
    }

    public void setGotoValidateMobile(boolean z) {
        this.gotoValidateMobile = z;
    }

    public String getMobileShow() {
        return this.mobileShow;
    }

    public void setMobileShow(String str) {
        this.mobileShow = str;
    }

    public String getMobileReal() {
        return this.mobileReal;
    }

    public void setMobileReal(String str) {
        this.mobileReal = str;
    }
}
