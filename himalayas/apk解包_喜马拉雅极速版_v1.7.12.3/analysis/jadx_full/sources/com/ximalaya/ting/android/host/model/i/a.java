package com.ximalaya.ting.android.host.model.i;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private String androidId;
    private String deviceId;
    private boolean isFirstInstalled;
    private String model;
    private String newChannelId;
    private String nonce;
    private String umid;

    public String getUmid() {
        return this.umid;
    }

    public void setUmid(String str) {
        this.umid = str;
    }

    public String getModel() {
        return this.model;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public boolean isFirstInstalled() {
        return this.isFirstInstalled;
    }

    public void setFirstInstalled(boolean z) {
        this.isFirstInstalled = z;
    }

    public String getNewChannelId() {
        return this.newChannelId;
    }

    public void setNewChannelId(String str) {
        this.newChannelId = str;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public String getAndroidId() {
        return this.androidId;
    }

    public void setAndroidId(String str) {
        this.androidId = str;
    }

    public String getNonce() {
        return this.nonce;
    }

    public void setNonce(String str) {
        this.nonce = str;
    }
}
