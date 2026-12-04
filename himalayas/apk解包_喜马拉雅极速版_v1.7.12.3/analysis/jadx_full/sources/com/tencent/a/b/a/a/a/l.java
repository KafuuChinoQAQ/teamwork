package com.tencent.a.b.a.a.a;

import com.tencent.a.a.a.s;
import com.tencent.a.a.a.v;

/* JADX INFO: loaded from: classes.dex */
public class l extends i<s> {
    private v.a bnG;
    private com.tencent.a.a.a.i.e bnH;

    public l(com.tencent.a.b.a.b.a aVar, com.tencent.a.a.a.i iVar, com.tencent.a.a.a.i iVar2, com.tencent.a.b.a.c.c cVar) {
        super(aVar, iVar, cVar);
        this.bnG = null;
        this.bnH = null;
        if (iVar2 != null) {
            this.bnG = iVar2.Ge().blX;
            this.bnH = iVar2.a(this.bnG);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected v.a d(com.tencent.a.a.a.i iVar) {
        return iVar.Ge().blX;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public s b(com.tencent.a.a.a.a.a aVar) {
        return aVar.Gl();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    public s a(com.tencent.a.b.a.c.a aVar, s sVar) {
        return aVar.d(sVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int a(s sVar) {
        this.bnG.size++;
        return this.bnH.a(sVar);
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2, int i3, int i4) {
        if (i != i3) {
            cVar.by(i, i3);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2) {
        cVar.iX(i);
    }
}
