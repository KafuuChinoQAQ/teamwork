package com.bytedance.tea.crash.upload;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2410b;
    private JSONObject c;

    public f(int i) {
        this.f2409a = i;
    }

    public f(int i, Throwable th) {
        this.f2409a = i;
        if (th != null) {
            this.f2410b = th.getMessage();
        }
    }

    public f(int i, String str) {
        this.f2409a = i;
        this.f2410b = str;
    }

    public f(int i, JSONObject jSONObject) {
        this.f2409a = i;
        this.c = jSONObject;
    }

    public boolean a() {
        return this.f2409a == 0;
    }
}
