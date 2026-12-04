package com.huawei.hms.support.api.client;

/* JADX INFO: loaded from: classes.dex */
public class SubAppInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2855a;

    public SubAppInfo(SubAppInfo subAppInfo) {
        if (subAppInfo != null) {
            this.f2855a = subAppInfo.getSubAppID();
        }
    }

    public SubAppInfo(String str) {
        this.f2855a = str;
    }

    public String getSubAppID() {
        return this.f2855a;
    }

    public void setSubAppID(String str) {
        this.f2855a = str;
    }
}
