package com.ximalaya.ting.android.host.xdcs;

import android.support.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class CdnUserAppInfo {
    public String outter_app_name;
    public String outter_app_version;
    public String outter_package_name;

    public String getOutter_app_name() {
        return this.outter_app_name;
    }

    public void setOutter_app_name(String str) {
        this.outter_app_name = str;
    }

    public String getOutter_package_name() {
        return this.outter_package_name;
    }

    public void setOutter_package_name(String str) {
        this.outter_package_name = str;
    }

    public String getOutter_app_version() {
        return this.outter_app_version;
    }

    public void setOutter_app_version(String str) {
        this.outter_app_version = str;
    }

    public String toString() {
        return "CdnUserAppInfo [outter_app_name=" + this.outter_app_name + ", outter_package_name=" + this.outter_package_name + ", outter_app_version=" + this.outter_app_version + "]";
    }
}
