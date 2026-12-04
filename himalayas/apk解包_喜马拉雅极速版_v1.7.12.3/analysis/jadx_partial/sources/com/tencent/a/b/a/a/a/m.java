package com.tencent.a.b.a.a.a;

import com.tencent.a.a.a.v;

/* JADX INFO: loaded from: classes.dex */
public class m extends i<com.tencent.a.a.a.l> {
    private v.a bnI;
    private com.tencent.a.a.a.i.e bnJ;

    public m(com.tencent.a.b.a.b.a aVar, com.tencent.a.a.a.i iVar, com.tencent.a.a.a.i iVar2, com.tencent.a.b.a.c.c cVar) {
        super(aVar, iVar, cVar);
        this.bnI = null;
        this.bnJ = null;
        if (iVar2 != null) {
            this.bnI = iVar2.Ge().bmk;
            this.bnJ = iVar2.a(this.bnI);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected v.a d(com.tencent.a.a.a.i iVar) {
        return iVar.Ge().bmk;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public com.tencent.a.a.a.l b(com.tencent.a.a.a.a.a aVar) {
        return aVar.Gu();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    public com.tencent.a.a.a.l a(com.tencent.a.b.a.c.a aVar, com.tencent.a.a.a.l lVar) {
        return aVar.d(lVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int a(com.tencent.a.a.a.l lVar) {
        this.bnI.size++;
        return this.bnJ.a(lVar);
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2, int i3, int i4) {
        if (i2 != i4) {
            cVar.bG(i2, i4);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2) {
        cVar.jf(i2);
    }
}
