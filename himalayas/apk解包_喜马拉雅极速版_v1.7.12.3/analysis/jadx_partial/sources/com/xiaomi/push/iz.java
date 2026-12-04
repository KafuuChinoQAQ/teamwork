package com.xiaomi.push;

/* JADX INFO: loaded from: classes.dex */
public class iz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f4806a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public final String f809a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public final short f810a;

    public iz() {
        this("", (byte) 0, (short) 0);
    }

    public iz(String str, byte b2, short s) {
        this.f809a = str;
        this.f4806a = b2;
        this.f810a = s;
    }

    public String toString() {
        return "<TField name:'" + this.f809a + "' type:" + ((int) this.f4806a) + " field-id:" + ((int) this.f810a) + ">";
    }
}
