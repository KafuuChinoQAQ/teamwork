package com.tencent.a.a.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class b extends v.a.AbstractC0157a<b> {
    public int[] bkN;

    public b(int i, int[] iArr) {
        super(i);
        this.bkN = iArr;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(b bVar) {
        int length = this.bkN.length;
        int length2 = bVar.bkN.length;
        if (length != length2) {
            return com.tencent.a.a.a.b.c.bm(length, length2);
        }
        for (int i = 0; i < length; i++) {
            int[] iArr = this.bkN;
            int i2 = iArr[i];
            int[] iArr2 = bVar.bkN;
            if (i2 != iArr2[i]) {
                return com.tencent.a.a.a.b.c.bm(iArr[i], iArr2[i]);
            }
        }
        return 0;
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public int hashCode() {
        return Arrays.hashCode(this.bkN);
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public boolean equals(Object obj) {
        return (obj instanceof b) && compareTo((b) obj) == 0;
    }
}
