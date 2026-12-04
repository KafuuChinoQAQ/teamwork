package com.tencent.a.b.a.a.a;

import com.tencent.a.a.a.u;
import com.tencent.a.a.a.v;

/* JADX INFO: loaded from: classes.dex */
public class n extends i<u> {
    private v.a bnK;
    private v.a bnL;
    private com.tencent.a.a.a.i.e bnM;
    private com.tencent.a.a.a.i.e bnN;

    public n(com.tencent.a.b.a.b.a aVar, com.tencent.a.a.a.i iVar, com.tencent.a.a.a.i iVar2, com.tencent.a.b.a.c.c cVar) {
        super(aVar, iVar, cVar);
        this.bnK = null;
        this.bnL = null;
        this.bnM = null;
        this.bnN = null;
        if (iVar2 != null) {
            this.bnK = iVar2.Ge().bmh;
            this.bnL = iVar2.Ge().blV;
            this.bnM = iVar2.a(this.bnK);
            this.bnN = iVar2.a(this.bnL);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected v.a d(com.tencent.a.a.a.i iVar) {
        return iVar.Ge().bmh;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public u b(com.tencent.a.a.a.a.a aVar) {
        return aVar.Gh();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int a(u uVar) {
        int iA = this.bnM.a(uVar);
        this.bnN.writeInt(iA);
        this.bnK.size++;
        this.bnL.size++;
        return iA;
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2, int i3, int i4) {
        if (i != i3) {
            cVar.bw(i, i3);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2) {
        cVar.iV(i);
    }
}
