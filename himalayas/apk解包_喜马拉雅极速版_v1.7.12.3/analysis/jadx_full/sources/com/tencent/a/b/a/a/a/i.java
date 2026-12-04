package com.tencent.a.b.a.a.a;

import com.tencent.a.a.a.v;
import java.lang.Comparable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class i<T extends Comparable<T>> {
    protected final com.tencent.a.a.a.i bmT;
    protected final com.tencent.a.b.a.b.a bmV;
    private final com.tencent.a.b.a.c.c bmW;

    protected abstract int a(T t);

    protected T a(com.tencent.a.b.a.c.a aVar, T t) {
        return t;
    }

    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2) {
    }

    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2, int i3, int i4) {
    }

    protected abstract T b(com.tencent.a.a.a.a.a aVar);

    protected abstract v.a d(com.tencent.a.a.a.i iVar);

    public i(com.tencent.a.b.a.b.a aVar, com.tencent.a.a.a.i iVar, com.tencent.a.b.a.c.c cVar) {
        this.bmV = aVar;
        this.bmT = iVar;
        this.bmW = cVar;
    }

    private int[] iG(int i) {
        int[] iArr = new int[i];
        int iGJ = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iGJ += this.bmV.Hl().GJ();
            iArr[i2] = iGJ;
        }
        return iArr;
    }

    private int a(int i, T t) {
        return t instanceof v.a.AbstractC0157a ? ((v.a.AbstractC0157a) t).bmv : i;
    }

    public void execute() {
        com.tencent.a.a.a.i.e eVar;
        int i;
        int[] iArrIG = iG(this.bmV.Hl().GH());
        int[] iArrIG2 = iG(this.bmV.Hl().GH());
        int[] iArrIG3 = iG(this.bmV.Hl().GH());
        v.a aVarD = d(this.bmT);
        if (aVarD.exists()) {
            com.tencent.a.a.a.i.e eVarA = this.bmT.a(aVarD);
            i = aVarD.size;
            eVar = eVarA;
        } else {
            eVar = null;
            i = 0;
        }
        a(eVar, i, iArrIG, iArrIG2, iArrIG3);
    }

    private void a(com.tencent.a.a.a.i.e eVar, int i, int[] iArr, int[] iArr2, int[] iArr3) {
        int length = iArr.length;
        int length2 = iArr2.length;
        int length3 = iArr3.length;
        int i2 = (i + length2) - length;
        char c = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= i && i6 >= i2) {
                break;
            }
            if (i5 < length2 && iArr2[i5] == i6) {
                a(b(this.bmV.Hl()));
                i5++;
                i6++;
            } else if (i4 < length3 && iArr3[i4] == i6) {
                a(b(this.bmV.Hl()));
                i4++;
                i6++;
            } else if (Arrays.binarySearch(iArr, i7) >= 0) {
                a(this.bmW, i7, a(i7, b(eVar)));
                i7++;
                i3++;
                c = 0;
            } else if (Arrays.binarySearch(iArr3, i7) >= 0) {
                a(this.bmW, i7, a(i7, b(eVar)));
                i7++;
                c = 0;
            } else if (i7 < i) {
                Comparable comparableA = a(this.bmW, b(eVar));
                int i8 = i4;
                int i9 = i7;
                a(this.bmW, i9, a(i7, comparableA), i6, a(comparableA));
                i7++;
                i6++;
                i3 = i3;
                i4 = i8;
                i5 = i5;
                c = 0;
            } else {
                c = 0;
            }
        }
        if (i5 == length2 && i3 == length && i4 == length3) {
            return;
        }
        Object[] objArr = new Object[6];
        objArr[c] = Integer.valueOf(i5);
        objArr[1] = Integer.valueOf(length2);
        objArr[2] = Integer.valueOf(i3);
        objArr[3] = Integer.valueOf(length);
        objArr[4] = Integer.valueOf(i4);
        objArr[5] = Integer.valueOf(length3);
        throw new IllegalStateException(String.format("bad patch operation sequence. addCounter: %d, addCount: %d, delCounter: %d, delCount: %d, replaceCounter: %d, replaceCount:%d", objArr));
    }
}
