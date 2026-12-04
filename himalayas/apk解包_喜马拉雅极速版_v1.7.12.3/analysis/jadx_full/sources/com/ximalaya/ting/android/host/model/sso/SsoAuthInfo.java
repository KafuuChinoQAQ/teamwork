package com.ximalaya.ting.android.host.model.sso;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.xiaomi.account.openauth.XiaomiOAuthConstants;

/* JADX INFO: loaded from: classes2.dex */
public class SsoAuthInfo implements Parcelable {
    public static final Parcelable.Creator<SsoAuthInfo> CREATOR = new Parcelable.Creator<SsoAuthInfo>() { // from class: com.ximalaya.ting.android.host.model.sso.SsoAuthInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SsoAuthInfo createFromParcel(Parcel parcel) {
            SsoAuthInfo ssoAuthInfo = new SsoAuthInfo();
            ssoAuthInfo.setAppKey(parcel.readString());
            ssoAuthInfo.setRedirectUrl(parcel.readString());
            ssoAuthInfo.setState(parcel.readString());
            ssoAuthInfo.setDeviceId(parcel.readString());
            ssoAuthInfo.setPackageId(parcel.readString());
            ssoAuthInfo.setClientOsType(parcel.readString());
            ssoAuthInfo.setObtainAuthType(parcel.readString());
            ssoAuthInfo.setThirdAppName(parcel.readString());
            return ssoAuthInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SsoAuthInfo[] newArray(int i) {
            return new SsoAuthInfo[i];
        }
    };
    private String mAppKey;
    private String mClientOsType;
    private String mDeviceId;
    private String mObtainAuthType;
    private String mPackageId;
    private String mRedirectUrl;
    private String mState;
    private String mThirdAppName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SsoAuthInfo() {
        this.mAppKey = "";
        this.mRedirectUrl = "";
        this.mState = "";
        this.mDeviceId = "";
        this.mPackageId = "";
        this.mClientOsType = "";
        this.mObtainAuthType = "";
        this.mThirdAppName = "";
    }

    public SsoAuthInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.mAppKey = "";
        this.mRedirectUrl = "";
        this.mState = "";
        this.mDeviceId = "";
        this.mPackageId = "";
        this.mClientOsType = "";
        this.mObtainAuthType = "";
        this.mThirdAppName = "";
        this.mAppKey = str;
        this.mRedirectUrl = str2;
        this.mState = str3;
        this.mDeviceId = str4;
        this.mPackageId = str5;
        this.mClientOsType = str6;
        this.mObtainAuthType = str7;
        this.mThirdAppName = str8;
    }

    public String getAppKey() {
        return this.mAppKey;
    }

    public void setAppKey(String str) {
        this.mAppKey = str;
    }

    public String getRedirectUrl() {
        return this.mRedirectUrl;
    }

    public void setRedirectUrl(String str) {
        this.mRedirectUrl = str;
    }

    public String getState() {
        return this.mState;
    }

    public void setState(String str) {
        this.mState = str;
    }

    public String getDeviceId() {
        return this.mDeviceId;
    }

    public void setDeviceId(String str) {
        this.mDeviceId = str;
    }

    public String getPackageId() {
        return this.mPackageId;
    }

    public void setPackageId(String str) {
        this.mPackageId = str;
    }

    public String getClientOsType() {
        return this.mClientOsType;
    }

    public void setClientOsType(String str) {
        this.mClientOsType = str;
    }

    public String getObtainAuthType() {
        return this.mObtainAuthType;
    }

    public void setObtainAuthType(String str) {
        this.mObtainAuthType = str;
    }

    public String getThirdAppName() {
        return this.mThirdAppName;
    }

    public void setThirdAppName(String str) {
        this.mThirdAppName = str;
    }

    public Bundle getAuthBundle() {
        Bundle bundle = new Bundle();
        bundle.putString("app_key", this.mAppKey);
        bundle.putString("redirect_uri", this.mRedirectUrl);
        bundle.putString(XiaomiOAuthConstants.EXTRA_STATE_2, this.mState);
        bundle.putString("device_id", this.mDeviceId);
        bundle.putString("pack_id", this.mPackageId);
        bundle.putString("client_os_type", this.mClientOsType);
        bundle.putString("obtain_auth_type", this.mObtainAuthType);
        bundle.putString("third_app_name", this.mThirdAppName);
        return bundle;
    }

    public static SsoAuthInfo parseBundleData(Bundle bundle) {
        return new SsoAuthInfo(bundle.getString("app_key"), bundle.getString("redirect_uri"), bundle.getString(XiaomiOAuthConstants.EXTRA_STATE_2), bundle.getString("device_id"), bundle.getString("pack_id"), bundle.getString("client_os_type"), bundle.getString("obtain_auth_type"), bundle.getString("third_app_name"));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mAppKey);
        parcel.writeString(this.mRedirectUrl);
        parcel.writeString(this.mState);
        parcel.writeString(this.mDeviceId);
        parcel.writeString(this.mPackageId);
        parcel.writeString(this.mClientOsType);
        parcel.writeString(this.mObtainAuthType);
        parcel.writeString(this.mThirdAppName);
    }
}
