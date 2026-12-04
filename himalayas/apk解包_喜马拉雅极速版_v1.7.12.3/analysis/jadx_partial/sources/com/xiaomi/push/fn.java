package com.xiaomi.push;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class fn implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f4668a = "wcc-ml-test10.bj";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f4669b = ae.f4490a;
    public static String c = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f408a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fq f409a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f410a = fm.f393a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private boolean f411b = true;
    private String d;
    private String e;
    private String f;

    public fn(Map<String, Integer> map, int i, String str, fq fqVar) {
        a(map, i, str, fqVar);
    }

    public static final String a() {
        String str = c;
        if (str != null) {
            return str;
        }
        if (ab.m94a()) {
            return "sandbox.xmpush.xiaomi.com";
        }
        return ab.b() ? f4669b : "app.chat.xiaomi.net";
    }

    public static final void a(String str) {
        c = str;
    }

    private void a(Map<String, Integer> map, int i, String str, fq fqVar) {
        this.f408a = i;
        this.d = str;
        this.f409a = fqVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public int m314a() {
        return this.f408a;
    }

    public void a(boolean z) {
        this.f410a = z;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m315a() {
        return this.f410a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] mo316a() {
        return null;
    }

    public String b() {
        return this.f;
    }

    public void b(String str) {
        this.f = str;
    }

    public String c() {
        if (this.e == null) {
            this.e = a();
        }
        return this.e;
    }

    public void c(String str) {
        this.e = str;
    }
}
