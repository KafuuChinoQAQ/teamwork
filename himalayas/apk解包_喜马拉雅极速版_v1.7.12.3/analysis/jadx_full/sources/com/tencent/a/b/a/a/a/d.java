package com.tencent.a.b.a.a.a;

import com.tencent.a.a.a.v;

/* JADX INFO: loaded from: classes.dex */
public class d extends i<com.tencent.a.a.a.d> {
    private v.a bns;
    private com.tencent.a.a.a.i.e bnt;

    public d(com.tencent.a.b.a.b.a aVar, com.tencent.a.a.a.i iVar, com.tencent.a.a.a.i iVar2, com.tencent.a.b.a.c.c cVar) {
        super(aVar, iVar, cVar);
        this.bns = null;
        this.bnt = null;
        if (iVar2 != null) {
            this.bns = iVar2.Ge().bml;
            this.bnt = iVar2.a(this.bns);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected v.a d(com.tencent.a.a.a.i iVar) {
        return iVar.Ge().bml;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public com.tencent.a.a.a.d b(com.tencent.a.a.a.a.a aVar) {
        return aVar.Gt();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    public com.tencent.a.a.a.d a(com.tencent.a.b.a.c.a aVar, com.tencent.a.a.a.d dVar) {
        return aVar.d(dVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int a(com.tencent.a.a.a.d dVar) {
        this.bns.size++;
        return this.bnt.b(dVar);
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2, int i3, int i4) {
        if (i2 != i4) {
            cVar.bF(i2, i4);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2) {
        cVar.je(i2);
    }
}
