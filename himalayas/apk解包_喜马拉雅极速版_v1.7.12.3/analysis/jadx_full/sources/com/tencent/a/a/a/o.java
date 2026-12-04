package com.tencent.a.a.a;

/* JADX INFO: loaded from: classes.dex */
public final class o extends v.a.AbstractC0157a<o> {
    public int blO;
    public int blP;
    public int blb;

    public o(int i, int i2, int i3, int i4) {
        super(i);
        this.blO = i2;
        this.blb = i3;
        this.blP = i4;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(o oVar) {
        int i = this.blO;
        int i2 = oVar.blO;
        if (i != i2) {
            return com.tencent.a.a.a.b.c.bm(i, i2);
        }
        int i3 = this.blP;
        int i4 = oVar.blP;
        if (i3 != i4) {
            return com.tencent.a.a.a.b.c.bm(i3, i4);
        }
        return com.tencent.a.a.a.b.c.bm(this.blb, oVar.blb);
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public int hashCode() {
        return com.tencent.a.a.a.b.e.hash(Integer.valueOf(this.blO), Integer.valueOf(this.blb), Integer.valueOf(this.blP));
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public boolean equals(Object obj) {
        return (obj instanceof o) && compareTo((o) obj) == 0;
    }
}
