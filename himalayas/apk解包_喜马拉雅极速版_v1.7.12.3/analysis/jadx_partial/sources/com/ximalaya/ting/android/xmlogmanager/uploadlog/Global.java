package com.ximalaya.ting.android.xmlogmanager.uploadlog;

import android.os.Build;
import com.google.gson.Gson;

/* JADX INFO: loaded from: classes2.dex */
public class Global {
    public static Global sGlobal;
    public int appId;
    public String appPackage;
    public String carrierOperator;
    public String channel;
    public String deviceId;
    public String imei;
    public String latitude;
    public String longitude;
    public String macAddress;
    public String networkMode;
    public String sessionId;
    public String uid;
    public String version;
    public String deviceName = "android";
    public String deviceType = Build.MODEL;
    public String manufacturer = Build.MANUFACTURER;
    public String os = Build.VERSION.RELEASE;
    public long sendTime = System.currentTimeMillis();

    public String getNetworkMode() {
        return this.networkMode;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public String getManufacturer() {
        return this.manufacturer;
    }

    public String getOs() {
        return this.os;
    }

    public String getMacAddress() {
        return this.macAddress;
    }

    public String getImei() {
        return this.imei;
    }

    public String getCarrierOperato() {
        return this.carrierOperator;
    }

    public String getUid() {
        return this.uid;
    }

    public String getAppPackage() {
        return this.appPackage;
    }

    public String getChannel() {
        return this.channel;
    }

    public String getVersion() {
        return this.version;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getLatitude() {
        return this.latitude;
    }

    public String getLongitude() {
        return this.longitude;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public long getSendTime() {
        return this.sendTime;
    }

    public int getAppId() {
        return this.appId;
    }

    public String getCarrierOperator() {
        return this.carrierOperator;
    }

    public static void setGlobal(Global global) {
        sGlobal = global;
    }

    public void setAppId(int i) {
        this.appId = i;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setDeviceType(String str) {
        this.deviceType = str;
    }

    public void setManufacturer(String str) {
        this.manufacturer = str;
    }

    public void setOs(String str) {
        this.os = str;
    }

    public void setMacAddress(String str) {
        this.macAddress = str;
    }

    public void setImei(String str) {
        this.imei = str;
    }

    public void setCarrierOperator(String str) {
        this.carrierOperator = str;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public void setAppPackage(String str) {
        this.appPackage = str;
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setNetworkMode(String str) {
        this.networkMode = str;
    }

    public void setLatitude(String str) {
        this.latitude = str;
    }

    public void setLongitude(String str) {
        this.longitude = str;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }

    public void setSendTime(long j) {
        this.sendTime = j;
    }

    public String createJsonStr() {
        try {
            return new Gson().toJson(this);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static synchronized Global getGlobal() {
        if (sGlobal == null) {
            sGlobal = new Global();
        }
        return sGlobal;
    }
}
