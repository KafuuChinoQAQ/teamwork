package com.tencent.a.a.a;

/* JADX INFO: loaded from: classes.dex */
public final class s extends v.a.AbstractC0157a<s> {
    public int blR;
    public int blS;
    public int blT;

    public s(int i, int i2, int i3, int i4) {
        super(i);
        this.blR = i2;
        this.blS = i3;
        this.blT = i4;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(s sVar) {
        int iBm = com.tencent.a.a.a.b.c.bm(this.blR, sVar.blR);
        if (iBm != 0) {
            return iBm;
        }
        int iBm2 = com.tencent.a.a.a.b.c.bm(this.blS, sVar.blS);
        return iBm2 != 0 ? iBm2 : com.tencent.a.a.a.b.c.bn(this.blT, sVar.blT);
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public int hashCode() {
        return com.tencent.a.a.a.b.e.hash(Integer.valueOf(this.blR), Integer.valueOf(this.blS), Integer.valueOf(this.blT));
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public boolean equals(Object obj) {
        return (obj instanceof s) && compareTo((s) obj) == 0;
    }
}
