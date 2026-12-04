package com.umeng.commonsdk.proguard;

/* JADX INFO: loaded from: classes.dex */
public class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f4072b;
    public final short c;

    public ad() {
        this("", (byte) 0, (short) 0);
    }

    public ad(String str, byte b2, short s) {
        this.f4071a = str;
        this.f4072b = b2;
        this.c = s;
    }

    public String toString() {
        return "<TField name:'" + this.f4071a + "' type:" + ((int) this.f4072b) + " field-id:" + ((int) this.c) + ">";
    }

    public boolean a(ad adVar) {
        return this.f4072b == adVar.f4072b && this.c == adVar.c;
    }
}
