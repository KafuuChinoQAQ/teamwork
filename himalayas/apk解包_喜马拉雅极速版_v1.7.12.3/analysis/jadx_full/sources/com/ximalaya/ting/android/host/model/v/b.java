package com.ximalaya.ting.android.host.model.v;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private String download;
    private String errorCode;
    public boolean forceUpdate;
    private boolean hasNewVersion;
    private String md5;
    private String msg;
    private boolean needNotify;
    private int ret = -1;
    private int size;
    private String upgradeDesc;
    private String upgradeDescUrl;
    private String version;

    public String getErrorCode() {
        return this.errorCode;
    }

    public void setErrorCode(String str) {
        this.errorCode = str;
    }

    public String getDownload() {
        return this.download;
    }

    public void setDownload(String str) {
        this.download = str;
    }

    public boolean isForceUpdate() {
        return this.forceUpdate;
    }

    public void setForceUpdate(boolean z) {
        this.forceUpdate = z;
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String getUpgradeDesc() {
        return this.upgradeDesc;
    }

    public void setUpgradeDesc(String str) {
        this.upgradeDesc = str;
    }

    public boolean isHasNewVersion() {
        return this.hasNewVersion;
    }

    public void setHasNewVersion(boolean z) {
        this.hasNewVersion = z;
    }

    public boolean isNeedNotify() {
        return this.needNotify;
    }

    public void setNeedNotify(boolean z) {
        this.needNotify = z;
    }

    public String getUpgradeDescUrl() {
        return this.upgradeDescUrl;
    }

    public void setUpgradeDescUrl(String str) {
        this.upgradeDescUrl = str;
    }

    public int getRet() {
        return this.ret;
    }

    public void setRet(int i) {
        this.ret = i;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public int getSize() {
        return this.size;
    }

    public void setSize(int i) {
        this.size = i;
    }

    public String getMd5() {
        return this.md5;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }
}
