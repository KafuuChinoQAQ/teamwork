package com.umeng.commonsdk.proguard;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class w implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f4125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f4126b;
    private final String c;
    private final boolean d;

    public w(byte b2, boolean z) {
        this.f4126b = b2;
        this.f4125a = false;
        this.c = null;
        this.d = z;
    }

    public w(byte b2) {
        this(b2, false);
    }

    public w(byte b2, String str) {
        this.f4126b = b2;
        this.f4125a = true;
        this.c = str;
        this.d = false;
    }

    public boolean a() {
        return this.f4125a;
    }

    public String b() {
        return this.c;
    }

    public boolean c() {
        return this.f4126b == 12;
    }

    public boolean d() {
        byte b2 = this.f4126b;
        return b2 == 15 || b2 == 13 || b2 == 14;
    }

    public boolean e() {
        return this.d;
    }
}
