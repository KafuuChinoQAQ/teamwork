package com.tencent.a.a.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class w extends v.a.AbstractC0157a<w> {
    public static final w bmx = new w(0, i.blx);
    public short[] bmy;

    public w(int i, short[] sArr) {
        super(i);
        this.bmy = sArr;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(w wVar) {
        return com.tencent.a.a.a.b.c.a(this.bmy, wVar.bmy);
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public int hashCode() {
        return Arrays.hashCode(this.bmy);
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public boolean equals(Object obj) {
        return (obj instanceof w) && compareTo((w) obj) == 0;
    }
}
