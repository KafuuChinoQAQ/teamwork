package com.tencent.a.a.a;

/* JADX INFO: loaded from: classes.dex */
public final class f extends v.a.AbstractC0157a<f> {
    public int bkY;
    public int blb;
    public int blc;
    public int bld;
    public int ble;
    public int blf;
    public int blg;
    public int blh;

    public f(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        super(i);
        this.blb = i2;
        this.bkY = i3;
        this.blc = i4;
        this.bld = i5;
        this.ble = i6;
        this.blf = i7;
        this.blg = i8;
        this.blh = i9;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(f fVar) {
        int iBm = com.tencent.a.a.a.b.c.bm(this.blb, fVar.blb);
        if (iBm != 0) {
            return iBm;
        }
        int iBn = com.tencent.a.a.a.b.c.bn(this.bkY, fVar.bkY);
        if (iBn != 0) {
            return iBn;
        }
        int iBm2 = com.tencent.a.a.a.b.c.bm(this.blc, fVar.blc);
        if (iBm2 != 0) {
            return iBm2;
        }
        int iBn2 = com.tencent.a.a.a.b.c.bn(this.bld, fVar.bld);
        if (iBn2 != 0) {
            return iBn2;
        }
        int iBm3 = com.tencent.a.a.a.b.c.bm(this.ble, fVar.ble);
        if (iBm3 != 0) {
            return iBm3;
        }
        int iBn3 = com.tencent.a.a.a.b.c.bn(this.blf, fVar.blf);
        if (iBn3 != 0) {
            return iBn3;
        }
        int iBn4 = com.tencent.a.a.a.b.c.bn(this.blg, fVar.blg);
        return iBn4 != 0 ? iBn4 : com.tencent.a.a.a.b.c.bn(this.blh, fVar.blh);
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public int hashCode() {
        return com.tencent.a.a.a.b.e.hash(Integer.valueOf(this.blb), Integer.valueOf(this.bkY), Integer.valueOf(this.blc), Integer.valueOf(this.bld), Integer.valueOf(this.ble), Integer.valueOf(this.blf), Integer.valueOf(this.blg), Integer.valueOf(this.blh));
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public boolean equals(Object obj) {
        return (obj instanceof f) && compareTo((f) obj) == 0;
    }
}
