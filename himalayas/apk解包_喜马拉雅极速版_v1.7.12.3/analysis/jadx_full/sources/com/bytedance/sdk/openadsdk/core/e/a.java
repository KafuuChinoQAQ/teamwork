package com.bytedance.sdk.openadsdk.core.e;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1649b;
    private String c;
    private List<k> d = new ArrayList();
    private String e;
    private long f;

    public String a() {
        return this.f1648a;
    }

    public void a(String str) {
        this.f1648a = str;
    }

    public int b() {
        return this.f1649b;
    }

    public void a(int i) {
        this.f1649b = i;
    }

    public void b(String str) {
        this.c = str;
    }

    public List<k> c() {
        return this.d;
    }

    public void a(k kVar) {
        this.d.add(kVar);
    }

    public String d() {
        return this.e;
    }

    public void c(String str) {
        this.e = str;
    }

    public void a(long j) {
        this.f = j;
    }
}
