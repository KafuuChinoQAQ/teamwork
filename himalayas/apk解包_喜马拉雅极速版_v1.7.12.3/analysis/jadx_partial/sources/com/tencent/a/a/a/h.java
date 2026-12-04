package com.tencent.a.a.a;

/* JADX INFO: loaded from: classes.dex */
public class h extends v.a.AbstractC0157a<h> {
    public int aTT;
    public int[] blv;
    public byte[] blw;

    public h(int i, int i2, int[] iArr, byte[] bArr) {
        super(i);
        this.aTT = i2;
        this.blv = iArr;
        this.blw = bArr;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(h hVar) {
        int i = this.aTT;
        int i2 = hVar.aTT;
        if (i != i2) {
            return i - i2;
        }
        int iA = com.tencent.a.a.a.b.c.a(this.blv, hVar.blv);
        return iA != 0 ? iA : com.tencent.a.a.a.b.c.d(this.blw, hVar.blw);
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public int hashCode() {
        return com.tencent.a.a.a.b.e.hash(Integer.valueOf(this.aTT), this.blv, this.blw);
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public boolean equals(Object obj) {
        return (obj instanceof h) && compareTo((h) obj) == 0;
    }
}
