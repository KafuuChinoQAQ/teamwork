package com.tencent.a.a.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class c extends v.a.AbstractC0157a<c> {
    public int[] bkO;

    public c(int i, int[] iArr) {
        super(i);
        this.bkO = iArr;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(c cVar) {
        int length = this.bkO.length;
        int length2 = cVar.bkO.length;
        if (length != length2) {
            return com.tencent.a.a.a.b.c.bm(length, length2);
        }
        for (int i = 0; i < length; i++) {
            int[] iArr = this.bkO;
            int i2 = iArr[i];
            int[] iArr2 = cVar.bkO;
            if (i2 != iArr2[i]) {
                return com.tencent.a.a.a.b.c.bm(iArr[i], iArr2[i]);
            }
        }
        return 0;
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public int hashCode() {
        return Arrays.hashCode(this.bkO);
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public boolean equals(Object obj) {
        return (obj instanceof c) && compareTo((c) obj) == 0;
    }
}
