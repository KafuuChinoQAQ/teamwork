package com.umeng.commonsdk.proguard;

/* JADX INFO: loaded from: classes.dex */
public final class ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f4078b;
    public final int c;

    public ag() {
        this("", (byte) 0, 0);
    }

    public ag(String str, byte b2, int i) {
        this.f4077a = str;
        this.f4078b = b2;
        this.c = i;
    }

    public String toString() {
        return "<TMessage name:'" + this.f4077a + "' type: " + ((int) this.f4078b) + " seqid:" + this.c + ">";
    }

    public boolean equals(Object obj) {
        if (obj instanceof ag) {
            return a((ag) obj);
        }
        return false;
    }

    public boolean a(ag agVar) {
        return this.f4077a.equals(agVar.f4077a) && this.f4078b == agVar.f4078b && this.c == agVar.c;
    }
}
