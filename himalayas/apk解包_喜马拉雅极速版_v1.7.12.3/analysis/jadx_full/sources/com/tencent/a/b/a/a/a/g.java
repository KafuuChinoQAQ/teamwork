package com.tencent.a.b.a.a.a;

import com.tencent.a.a.a.v;

/* JADX INFO: loaded from: classes.dex */
public class g extends i<com.tencent.a.a.a.g> {
    private v.a bny;
    private com.tencent.a.a.a.i.e bnz;

    public g(com.tencent.a.b.a.b.a aVar, com.tencent.a.a.a.i iVar, com.tencent.a.a.a.i iVar2, com.tencent.a.b.a.c.c cVar) {
        super(aVar, iVar, cVar);
        this.bny = null;
        this.bnz = null;
        if (iVar2 != null) {
            this.bny = iVar2.Ge().bmg;
            this.bnz = iVar2.a(this.bny);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected v.a d(com.tencent.a.a.a.i iVar) {
        return iVar.Ge().bmg;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public com.tencent.a.a.a.g b(com.tencent.a.a.a.a.a aVar) {
        return aVar.Gn();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    public com.tencent.a.a.a.g a(com.tencent.a.b.a.c.a aVar, com.tencent.a.a.a.g gVar) {
        return aVar.d(gVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int a(com.tencent.a.a.a.g gVar) {
        this.bny.size++;
        return this.bnz.b(gVar);
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2, int i3, int i4) {
        if (i2 != i4) {
            cVar.bJ(i2, i4);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2) {
        cVar.ji(i2);
    }
}
