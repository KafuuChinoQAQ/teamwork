package com.tencent.a.b.a.a.a;

import com.tencent.a.a.a.q;
import com.tencent.a.a.a.v;

/* JADX INFO: loaded from: classes.dex */
public class k extends i<q> {
    private v.a bnE;
    private com.tencent.a.a.a.i.e bnF;

    public k(com.tencent.a.b.a.b.a aVar, com.tencent.a.a.a.i iVar, com.tencent.a.a.a.i iVar2, com.tencent.a.b.a.c.c cVar) {
        super(aVar, iVar, cVar);
        this.bnE = null;
        this.bnF = null;
        if (iVar2 != null) {
            this.bnE = iVar2.Ge().blZ;
            this.bnF = iVar2.a(this.bnE);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected v.a d(com.tencent.a.a.a.i iVar) {
        return iVar.Ge().blZ;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public q b(com.tencent.a.a.a.a.a aVar) {
        return aVar.Gk();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    public q a(com.tencent.a.b.a.c.a aVar, q qVar) {
        return aVar.d(qVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int a(q qVar) {
        this.bnE.size++;
        return this.bnF.a(qVar);
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2, int i3, int i4) {
        if (i != i3) {
            cVar.bA(i, i3);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2) {
        cVar.iZ(i);
    }
}
