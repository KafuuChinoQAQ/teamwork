package com.tencent.a.a.a;

/* JADX INFO: loaded from: classes.dex */
public final class a extends v.a.AbstractC0157a<a> {
    public byte bkL;
    public l bkM;

    public a(int i, byte b2, l lVar) {
        super(i);
        this.bkL = b2;
        this.bkM = lVar;
    }

    public n Gd() {
        return new n(this.bkM, 29);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(a aVar) {
        return this.bkM.compareTo(aVar.bkM);
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public int hashCode() {
        return com.tencent.a.a.a.b.e.hash(Byte.valueOf(this.bkL), this.bkM);
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public boolean equals(Object obj) {
        return (obj instanceof a) && compareTo((a) obj) == 0;
    }
}
