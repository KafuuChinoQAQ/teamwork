package com.tencent.a.b.a.a.a;

import com.tencent.a.a.a.v;

/* JADX INFO: loaded from: classes.dex */
public class a extends i<com.tencent.a.a.a.a> {
    private v.a bnm;
    private com.tencent.a.a.a.i.e bnn;

    public a(com.tencent.a.b.a.b.a aVar, com.tencent.a.a.a.i iVar, com.tencent.a.a.a.i iVar2, com.tencent.a.b.a.c.c cVar) {
        super(aVar, iVar, cVar);
        this.bnm = null;
        this.bnn = null;
        if (iVar2 != null) {
            this.bnm = iVar2.Ge().bmj;
            this.bnn = iVar2.a(this.bnm);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected v.a d(com.tencent.a.a.a.i iVar) {
        return iVar.Ge().bmj;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.tencent.a.a.a.a b(com.tencent.a.a.a.a.a aVar) {
        return aVar.Gq();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    public com.tencent.a.a.a.a a(com.tencent.a.b.a.c.a aVar, com.tencent.a.a.a.a aVar2) {
        return aVar.d(aVar2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int a(com.tencent.a.a.a.a aVar) {
        this.bnm.size++;
        return this.bnn.b(aVar);
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2, int i3, int i4) {
        if (i2 != i4) {
            cVar.bC(i2, i4);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2) {
        cVar.jb(i2);
    }
}
