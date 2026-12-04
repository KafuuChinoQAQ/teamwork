package com.tencent.a.b.a.a.a;

import com.tencent.a.a.a.v;

/* JADX INFO: loaded from: classes.dex */
public class c extends i<com.tencent.a.a.a.b> {
    private v.a bnq;
    private com.tencent.a.a.a.i.e bnr;

    public c(com.tencent.a.b.a.b.a aVar, com.tencent.a.a.a.i iVar, com.tencent.a.a.a.i iVar2, com.tencent.a.b.a.c.c cVar) {
        super(aVar, iVar, cVar);
        this.bnq = null;
        this.bnr = null;
        if (iVar2 != null) {
            this.bnq = iVar2.Ge().bme;
            this.bnr = iVar2.a(this.bnq);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected v.a d(com.tencent.a.a.a.i iVar) {
        return iVar.Ge().bme;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public com.tencent.a.a.a.b b(com.tencent.a.a.a.a.a aVar) {
        return aVar.Gr();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    public com.tencent.a.a.a.b a(com.tencent.a.b.a.c.a aVar, com.tencent.a.a.a.b bVar) {
        return aVar.d(bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int a(com.tencent.a.a.a.b bVar) {
        this.bnq.size++;
        return this.bnr.b(bVar);
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2, int i3, int i4) {
        if (i2 != i4) {
            cVar.bD(i2, i4);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2) {
        cVar.jc(i2);
    }
}
