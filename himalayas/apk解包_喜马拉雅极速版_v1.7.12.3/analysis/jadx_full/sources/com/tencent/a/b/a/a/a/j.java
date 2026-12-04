package com.tencent.a.b.a.a.a;

import com.tencent.a.a.a.v;

/* JADX INFO: loaded from: classes.dex */
public class j extends i<com.tencent.a.a.a.o> {
    private v.a bnC;
    private com.tencent.a.a.a.i.e bnD;

    public j(com.tencent.a.b.a.b.a aVar, com.tencent.a.a.a.i iVar, com.tencent.a.a.a.i iVar2, com.tencent.a.b.a.c.c cVar) {
        super(aVar, iVar, cVar);
        this.bnC = null;
        this.bnD = null;
        if (iVar2 != null) {
            this.bnC = iVar2.Ge().blY;
            this.bnD = iVar2.a(this.bnC);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected v.a d(com.tencent.a.a.a.i iVar) {
        return iVar.Ge().blY;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public com.tencent.a.a.a.o b(com.tencent.a.a.a.a.a aVar) {
        return aVar.Gj();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    public com.tencent.a.a.a.o a(com.tencent.a.b.a.c.a aVar, com.tencent.a.a.a.o oVar) {
        return aVar.d(oVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int a(com.tencent.a.a.a.o oVar) {
        this.bnC.size++;
        return this.bnD.a(oVar);
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2, int i3, int i4) {
        if (i != i3) {
            cVar.bz(i, i3);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2) {
        cVar.iY(i);
    }
}
