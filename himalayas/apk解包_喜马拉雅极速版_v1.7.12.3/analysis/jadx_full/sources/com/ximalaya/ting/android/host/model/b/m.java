package com.ximalaya.ting.android.host.model.b;

import android.content.Intent;
import android.text.TextUtils;
import com.ximalaya.ting.android.downloadservice.base.BaseDownloadTask;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class m extends com.ximalaya.ting.android.host.model.e.a implements Serializable {
    public static final String IS_VIP = "is_vip";
    public static final String VIP_STATUE_CHANGE = "VIP_STATUE_CHANGE";
    private String account;
    private String authType;
    private String authTypeValue;
    private String backgroundLogo;
    private String baseStation;
    private int birthDay;
    private int birthMonth;
    private int birthYear;
    private String description;
    private String deviceToken;
    private String device_type;
    private String email;
    private int followers;
    private int gender;
    private String imei;
    private String imsi;
    private boolean isFollowed;
    private boolean isPublicInterest;
    private boolean isVEmail;
    private boolean isVMobile;

    @com.google.gson.a.c(value = "isVerified", zk = {"verified"})
    private boolean isVerified;
    private boolean isVip;
    private String largeLogo;
    private String login_from;
    private String logoPic;
    private String mPhone;
    private String middleLogo;
    private String mobile;
    private String mobileLargeLogo;
    private String mobileMiddleLogo;
    private String mobileSmallLogo;
    private String mobileSpecialLogo;
    private String nickname;
    private int nicknameModifyAvailableCount;
    private String password;
    private String personDescribe;
    private boolean rememberMe;
    private String smallLogo;
    public List<Object> thirdpartyLinks;
    private String thirdpartyName;
    private int tracks;
    private long uid;
    private int verifyType;
    private String versionCode;
    private String versionName;
    private long zoneId;
    private boolean flag = true;
    private String country = "";
    private String constellation = "";
    private String province = "";
    private String city = "";
    private String location = "";

    public int getNicknameModifyAvailableCount() {
        return this.nicknameModifyAvailableCount;
    }

    public void setNicknameModifyAvailableCount(int i) {
        this.nicknameModifyAvailableCount = i;
    }

    public long getUid() {
        return this.uid;
    }

    public void setUid(long j) {
        this.uid = j;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public String getThirdpartyName() {
        return this.thirdpartyName;
    }

    public void setThirdpartyName(String str) {
        this.thirdpartyName = str;
    }

    public String getAuthTypeValue() {
        return this.authTypeValue;
    }

    public void setAuthTypeValue(String str) {
        this.authTypeValue = str;
    }

    public String getLogoPic() {
        return this.logoPic;
    }

    public void setLogoPic(String str) {
        this.logoPic = str;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public boolean isVEmail() {
        return this.isVEmail;
    }

    public void setVEmail(boolean z) {
        this.isVEmail = z;
    }

    public boolean isVMobile() {
        return this.isVMobile;
    }

    public void setVMobile(boolean z) {
        this.isVMobile = z;
    }

    public boolean isVerified() {
        return this.isVerified;
    }

    public void setVerified(boolean z) {
        this.isVerified = z;
    }

    public String getAccount() {
        return this.account;
    }

    public void setAccount(String str) {
        this.account = str;
    }

    public String getAuthType() {
        return this.authType;
    }

    public void setAuthType(String str) {
        this.authType = str;
    }

    public String getMobileLargeLogo() {
        return this.mobileLargeLogo;
    }

    public void setMobileLargeLogo(String str) {
        this.mobileLargeLogo = str;
    }

    public String getMobileSmallLogo() {
        return this.mobileSmallLogo;
    }

    public void setMobileSmallLogo(String str) {
        this.mobileSmallLogo = str;
    }

    public String getMobileMiddleLogo() {
        return this.mobileMiddleLogo;
    }

    public void setMobileMiddleLogo(String str) {
        this.mobileMiddleLogo = str;
    }

    public String getLogin_from() {
        return this.login_from;
    }

    public void setLogin_from(String str) {
        this.login_from = str;
    }

    public String getMobileSpecialLogo() {
        return this.mobileSpecialLogo;
    }

    public void setMobileSpecialLogo(String str) {
        this.mobileSpecialLogo = str;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public String getDevice_type() {
        return this.device_type;
    }

    public void setDevice_type(String str) {
        this.device_type = str;
    }

    public int getTracks() {
        return this.tracks;
    }

    public void setTracks(int i) {
        this.tracks = i;
    }

    public int getFollowers() {
        return this.followers;
    }

    public void setFollowers(int i) {
        this.followers = i;
    }

    public boolean isFollowed() {
        return this.isFollowed;
    }

    public void setFollowed(boolean z) {
        this.isFollowed = z;
    }

    public String getPersonDescribe() {
        return this.personDescribe;
    }

    public void setPersonDescribe(String str) {
        this.personDescribe = str;
    }

    public String getBackgroundLogo() {
        return this.backgroundLogo;
    }

    public void setBackgroundLogo(String str) {
        this.backgroundLogo = str;
    }

    public long getZoneId() {
        return this.zoneId;
    }

    public void setZoneId(long j) {
        this.zoneId = j;
    }

    public boolean isFlag() {
        return this.flag;
    }

    public void setFlag(boolean z) {
        this.flag = z;
    }

    public String getImei() {
        return this.imei;
    }

    public void setImei(String str) {
        this.imei = str;
    }

    public String getImsi() {
        return this.imsi;
    }

    public void setImsi(String str) {
        this.imsi = str;
    }

    public String getBaseStation() {
        return this.baseStation;
    }

    public void setBaseStation(String str) {
        this.baseStation = str;
    }

    public String getVersionCode() {
        return this.versionCode;
    }

    public void setVersionCode(String str) {
        this.versionCode = str;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public void setVersionName(String str) {
        this.versionName = str;
    }

    public String getDeviceToken() {
        return this.deviceToken;
    }

    public void setDeviceToken(String str) {
        this.deviceToken = str;
    }

    public boolean isRememberMe() {
        return this.rememberMe;
    }

    public void setRememberMe(boolean z) {
        this.rememberMe = z;
    }

    public String getLargeLogo() {
        return this.largeLogo;
    }

    public void setLargeLogo(String str) {
        this.largeLogo = str;
    }

    public String getMiddleLogo() {
        return this.middleLogo;
    }

    public void setMiddleLogo(String str) {
        this.middleLogo = str;
    }

    public String getSmallLogo() {
        return this.smallLogo;
    }

    public void setSmallLogo(String str) {
        this.smallLogo = str;
    }

    public String getPhone() {
        return this.mPhone;
    }

    public void setPhone(String str) {
        this.mPhone = str;
    }

    public String getMobile() {
        return this.mobile;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }

    public boolean isVip() {
        return this.isVip;
    }

    public void setVip(boolean z) {
        this.isVip = z;
        android.support.v4.content.c cVarN = android.support.v4.content.c.N(MainApplication.getMyApplicationContext());
        Intent intent = new Intent(VIP_STATUE_CHANGE);
        intent.putExtra(IS_VIP, this.isVip);
        cVarN.f(intent);
        com.ximalaya.ting.android.downloadservice.a.c.d(com.ximalaya.ting.android.host.manager.a.c.getUid(), this.isVip);
        List<BaseDownloadTask> tasks = p.getDownloadService().getTasks();
        if (com.ximalaya.ting.android.host.util.a.l.c(tasks)) {
            return;
        }
        Iterator<BaseDownloadTask> it = tasks.iterator();
        while (it.hasNext()) {
            Track track = it.next().getTrack();
            if (track != null && track.getUid() == com.ximalaya.ting.android.host.manager.a.c.getUid() && track.getAuthorizedType() == 1) {
                track.setAuthorized(this.isVip);
            }
        }
    }

    public int hashCode() {
        long j = this.uid;
        return 31 + ((int) (j ^ (j >>> 32)));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.uid == ((m) obj).uid;
    }

    public int getBirthYear() {
        return this.birthYear;
    }

    public void setBirthYear(int i) {
        this.birthYear = i;
    }

    public int getBirthMonth() {
        return this.birthMonth;
    }

    public void setBirthMonth(int i) {
        this.birthMonth = i;
    }

    public int getBirthDay() {
        return this.birthDay;
    }

    public void setBirthDay(int i) {
        this.birthDay = i;
    }

    public String getConstellation() {
        return this.constellation;
    }

    public void setConstellation(String str) {
        this.constellation = str;
    }

    public String getCountry() {
        return this.country;
    }

    public void setCountry(String str) {
        this.country = str;
    }

    public String getProvince() {
        return this.province;
    }

    public void setProvince(String str) {
        this.province = str;
    }

    public String getCity() {
        return this.city;
    }

    public void setCity(String str) {
        this.city = str;
    }

    public int getGender() {
        return this.gender;
    }

    public void setGender(int i) {
        this.gender = i;
    }

    public String getLocation() {
        return this.location;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public String getSmallAvatar() {
        if (!TextUtils.isEmpty(this.mobileSmallLogo)) {
            return this.mobileSmallLogo;
        }
        if (!TextUtils.isEmpty(this.smallLogo)) {
            return this.smallLogo;
        }
        if (!TextUtils.isEmpty(this.mobileMiddleLogo)) {
            return this.mobileMiddleLogo;
        }
        if (!TextUtils.isEmpty(this.middleLogo)) {
            return this.middleLogo;
        }
        if (!TextUtils.isEmpty(this.mobileLargeLogo)) {
            return this.mobileLargeLogo;
        }
        return this.largeLogo;
    }

    public int getVerifyType() {
        return this.verifyType;
    }

    public void setVerifyType(int i) {
        this.verifyType = i;
    }

    public boolean isPublicInterest() {
        return this.isPublicInterest;
    }

    public void setPublicInterest(boolean z) {
        this.isPublicInterest = z;
    }

    public List<Object> getThirdpartyLinks() {
        return this.thirdpartyLinks;
    }

    public void setThirdpartyLinks(List<Object> list) {
        this.thirdpartyLinks = list;
    }
}
