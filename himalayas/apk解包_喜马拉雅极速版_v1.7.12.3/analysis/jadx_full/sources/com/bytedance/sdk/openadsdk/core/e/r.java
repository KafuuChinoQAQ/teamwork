package com.bytedance.sdk.openadsdk.core.e;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1691b;
    private long c;
    private double d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;

    public int a() {
        return this.f1690a;
    }

    public void a(int i) {
        this.f1690a = i;
    }

    public int b() {
        return this.f1691b;
    }

    public void b(int i) {
        this.f1691b = i;
    }

    public long c() {
        return this.c;
    }

    public void a(long j) {
        this.c = j;
    }

    public double d() {
        return this.d;
    }

    public void a(double d) {
        this.d = d;
    }

    public String e() {
        return this.e;
    }

    public void a(String str) {
        this.e = str;
    }

    public String f() {
        return this.f;
    }

    public void b(String str) {
        this.f = str;
    }

    public String g() {
        return this.g;
    }

    public void c(String str) {
        this.g = str;
    }

    public String h() {
        return this.h;
    }

    public void d(String str) {
        this.h = str;
    }

    public String i() {
        return this.i;
    }

    public void e(String str) {
        this.i = str;
    }

    public String j() {
        return this.j;
    }

    public void f(String str) {
        this.j = str;
    }

    public JSONObject k() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cover_height", a());
            jSONObject.put("cover_url", f());
            jSONObject.put("cover_width", b());
            jSONObject.put("endcard", h());
            jSONObject.put("file_hash", j());
            jSONObject.put(com.umeng.commonsdk.proguard.e.y, e());
            jSONObject.put("size", c());
            jSONObject.put("video_duration", d());
            jSONObject.put("video_url", g());
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
