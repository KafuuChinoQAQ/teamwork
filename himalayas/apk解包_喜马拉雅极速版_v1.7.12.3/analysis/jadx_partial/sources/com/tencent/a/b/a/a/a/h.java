package com.tencent.a.b.a.a.a;

import com.tencent.a.a.a.v;

/* JADX INFO: loaded from: classes.dex */
public class h extends i<com.tencent.a.a.a.h> {
    private v.a bnA;
    private com.tencent.a.a.a.i.e bnB;

    public h(com.tencent.a.b.a.b.a aVar, com.tencent.a.a.a.i iVar, com.tencent.a.a.a.i iVar2, com.tencent.a.b.a.c.c cVar) {
        super(aVar, iVar, cVar);
        this.bnA = null;
        this.bnB = null;
        if (iVar2 != null) {
            this.bnA = iVar2.Ge().bmi;
            this.bnB = iVar2.a(this.bnA);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected v.a d(com.tencent.a.a.a.i iVar) {
        return iVar.Ge().bmi;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public com.tencent.a.a.a.h b(com.tencent.a.a.a.a.a aVar) {
        return aVar.Go();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    public com.tencent.a.a.a.h a(com.tencent.a.b.a.c.a aVar, com.tencent.a.a.a.h hVar) {
        return aVar.d(hVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int a(com.tencent.a.a.a.h hVar) {
        this.bnA.size++;
        return this.bnB.b(hVar);
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2, int i3, int i4) {
        if (i2 != i4) {
            cVar.bI(i2, i4);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2) {
        cVar.jh(i2);
    }
}
