package com.bytedance.sdk.openadsdk.core.e;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTImage;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1671b;
    private int c;

    public String a() {
        return this.f1670a;
    }

    public void a(String str) {
        this.f1670a = str;
    }

    public int b() {
        return this.f1671b;
    }

    public void a(int i) {
        this.f1671b = i;
    }

    public int c() {
        return this.c;
    }

    public void b(int i) {
        this.c = i;
    }

    public boolean d() {
        return !TextUtils.isEmpty(this.f1670a) && this.f1671b > 0 && this.c > 0;
    }

    public static TTImage a(j jVar) {
        if (jVar == null || !jVar.d()) {
            return null;
        }
        return new TTImage(jVar.c(), jVar.b(), jVar.a());
    }
}
