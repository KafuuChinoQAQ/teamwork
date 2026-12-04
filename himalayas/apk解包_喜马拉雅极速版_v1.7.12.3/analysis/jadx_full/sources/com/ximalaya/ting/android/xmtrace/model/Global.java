package com.ximalaya.ting.android.xmtrace.model;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Global {
    private String appId;
    private String carrierOperator;
    private String channel;
    private String clientAb;
    private long clientSendTime;
    private String deviceId;
    private String deviceName;
    private String deviceType;
    private Map<String, String> ext;
    private int height;
    private String imei;
    private String ip;
    private double latitude;
    private double longitude;
    private String macAddress;
    private String manufacturer;
    private String networkMode;
    private String os;
    private String serverAb;
    private long uid;
    private String version;
    private int width;

    public long getUid() {
        return this.uid;
    }

    public void setUid(long j) {
        this.uid = j;
    }

    public void setExt(Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        if (map.size() >= 10) {
            this.ext = new HashMap();
        } else {
            this.ext = map;
        }
    }

    public long getClientSendTime() {
        return this.clientSendTime;
    }

    public void setClientSendTime(long j) {
        this.clientSendTime = j;
    }

    public String getChannel() {
        return this.channel;
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String getCarrierOperator() {
        return this.carrierOperator;
    }

    public void setCarrierOperator(String str) {
        this.carrierOperator = str;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public void setDeviceType(String str) {
        this.deviceType = str;
    }

    public String getManufacturer() {
        return this.manufacturer;
    }

    public void setManufacturer(String str) {
        this.manufacturer = str;
    }

    public String getNetworkMode() {
        return this.networkMode;
    }

    public void setNetworkMode(String str) {
        this.networkMode = str;
    }

    public String getOs() {
        return this.os;
    }

    public void setOs(String str) {
        this.os = str;
    }

    public String getMacAddress() {
        return this.macAddress;
    }

    public void setMacAddress(String str) {
        this.macAddress = str;
    }

    public String getImei() {
        return this.imei;
    }

    public void setImei(String str) {
        this.imei = str;
    }

    public String getIp() {
        return this.ip;
    }

    public void setIp(String str) {
        this.ip = str;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public void setLatitude(double d) {
        this.latitude = d;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public void setLongitude(double d) {
        this.longitude = d;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public String getClientAb() {
        return this.clientAb;
    }

    public void setClientAb(String str) {
        this.clientAb = str;
    }

    public String getServerAb() {
        return this.serverAb;
    }

    public void setServerAb(String str) {
        this.serverAb = str;
    }
}
