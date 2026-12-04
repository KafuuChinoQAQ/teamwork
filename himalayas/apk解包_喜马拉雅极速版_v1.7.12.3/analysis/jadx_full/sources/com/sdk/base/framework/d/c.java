package com.sdk.base.framework.d;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<d> f3025a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f3026b = new ArrayList();
    private List<String> c = new ArrayList();
    private String d = "";

    public final String a() {
        return this.d;
    }

    public final void a(String str) {
        this.d = str;
    }

    public final void a(List<d> list) {
        this.f3025a = list;
    }

    public final List<d> b() {
        return this.f3025a;
    }

    public final void b(List<String> list) {
        this.f3026b = list;
    }

    public final List<String> c() {
        return this.f3026b;
    }

    public final void c(List<String> list) {
        this.c = list;
    }

    public final List<String> d() {
        return this.c;
    }

    public final String toString() {
        return "StatusBean{_$101005=" + this.f3025a + ", _$302001=" + this.f3026b + ", _$302002=" + this.c + ", _$302003='" + this.d + "'}";
    }
}
