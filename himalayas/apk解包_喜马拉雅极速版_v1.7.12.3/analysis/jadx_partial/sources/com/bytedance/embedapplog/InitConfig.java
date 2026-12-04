package com.bytedance.embedapplog;

import androidx.annotation.NonNull;
import com.bytedance.embedapplog.c.a;

/* JADX INFO: loaded from: classes.dex */
public class InitConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1202a;
    private IPicker aDD;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1203b;
    private String c;
    private String d;
    private String e;
    private String f;
    private boolean h;
    private String j;
    private String k;
    private String l;
    private String m;
    private int n;
    private int o;
    private int p;
    private String q;
    private String r;
    private String s;
    private String t;
    private String u;
    private String v;
    private String w;
    private String z;
    private int i = 0;
    private boolean x = true;
    private boolean y = true;

    public InitConfig(@NonNull String str, @NonNull String str2) {
        this.f1202a = str;
        this.f1203b = str2;
    }

    @NonNull
    public InitConfig setReleaseBuild(String str) {
        this.j = str;
        return this;
    }

    public String getReleaseBuild() {
        return this.j;
    }

    @NonNull
    public InitConfig setEnablePlay(boolean z) {
        this.h = z;
        return this;
    }

    public boolean isPlayEnable() {
        return this.h;
    }

    public String getAid() {
        return this.f1202a;
    }

    public String getChannel() {
        return this.f1203b;
    }

    @NonNull
    public InitConfig setGoogleAid(String str) {
        this.c = str;
        return this;
    }

    public String getGoogleAid() {
        return this.c;
    }

    @NonNull
    public InitConfig setLanguage(String str) {
        this.d = str;
        return this;
    }

    public String getLanguage() {
        return this.d;
    }

    @NonNull
    public InitConfig setRegion(String str) {
        this.e = str;
        return this;
    }

    public String getRegion() {
        return this.e;
    }

    public InitConfig setAliyunUdid(String str) {
        this.f = str;
        return this;
    }

    public String getAliyunUdid() {
        return this.f;
    }

    @NonNull
    public InitConfig setProcess(boolean z) {
        this.i = z ? 1 : 2;
        return this;
    }

    public int getProcess() {
        return this.i;
    }

    public IPicker getPicker() {
        return this.aDD;
    }

    @NonNull
    public InitConfig setPicker(IPicker iPicker) {
        this.aDD = iPicker;
        return this;
    }

    public InitConfig setUriConfig(int i) {
        a.a(i);
        return this;
    }

    public InitConfig setAppName(String str) {
        this.k = str;
        return this;
    }

    public String getAppName() {
        return this.k;
    }

    public InitConfig setVersion(String str) {
        this.l = str;
        return this;
    }

    public String getVersion() {
        return this.l;
    }

    public InitConfig setTweakedChannel(String str) {
        this.m = str;
        return this;
    }

    public String getTweakedChannel() {
        return this.m;
    }

    public InitConfig setVersionCode(int i) {
        this.n = i;
        return this;
    }

    public int getVersionCode() {
        return this.n;
    }

    public InitConfig setUpdateVersionCode(int i) {
        this.o = i;
        return this;
    }

    public int getUpdateVersionCode() {
        return this.o;
    }

    public InitConfig setManifestVersionCode(int i) {
        this.p = i;
        return this;
    }

    public int getManifestVersionCode() {
        return this.p;
    }

    public InitConfig setManifestVersion(String str) {
        this.q = str;
        return this;
    }

    public String getManifestVersion() {
        return this.q;
    }

    public InitConfig setAbClient(String str) {
        this.r = str;
        return this;
    }

    public String getAbClient() {
        return this.r;
    }

    public InitConfig setAbVersion(String str) {
        this.s = str;
        return this;
    }

    public String getAbVersion() {
        return this.s;
    }

    public InitConfig setAbGroup(String str) {
        this.t = str;
        return this;
    }

    public String getAbGroup() {
        return this.t;
    }

    public InitConfig setAbFeature(String str) {
        this.u = str;
        return this;
    }

    public String getAbFeature() {
        return this.u;
    }

    public InitConfig setVersionMinor(String str) {
        this.v = str;
        return this;
    }

    public String getVersionMinor() {
        return this.v;
    }

    public InitConfig setZiJieCloudPkg(String str) {
        this.w = str;
        return this;
    }

    public String getZiJieCloudPkg() {
        return this.w;
    }

    public boolean isMacEnable() {
        return this.x;
    }

    public void setMacEnable(boolean z) {
        this.x = z;
    }

    public boolean isImeiEnable() {
        return this.y;
    }

    public void setImeiEnable(boolean z) {
        this.y = z;
    }

    public String getAppImei() {
        return this.z;
    }

    public void setAppImei(String str) {
        this.z = str;
    }
}
