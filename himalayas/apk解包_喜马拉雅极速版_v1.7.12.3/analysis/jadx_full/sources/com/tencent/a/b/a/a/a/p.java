package com.tencent.a.b.a.a.a;

import com.tencent.a.a.a.v;
import com.tencent.a.a.a.w;

/* JADX INFO: loaded from: classes.dex */
public class p extends i<w> {
    private v.a bnQ;
    private com.tencent.a.a.a.i.e bnR;

    public p(com.tencent.a.b.a.b.a aVar, com.tencent.a.a.a.i iVar, com.tencent.a.a.a.i iVar2, com.tencent.a.b.a.c.c cVar) {
        super(aVar, iVar, cVar);
        this.bnQ = null;
        this.bnR = null;
        if (iVar2 != null) {
            this.bnQ = iVar2.Ge().bmc;
            this.bnR = iVar2.a(this.bnQ);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected v.a d(com.tencent.a.a.a.i iVar) {
        return iVar.Ge().bmc;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public w b(com.tencent.a.a.a.a.a aVar) {
        return aVar.Gi();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    public w a(com.tencent.a.b.a.c.a aVar, w wVar) {
        return aVar.d(wVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int a(w wVar) {
        this.bnQ.size++;
        return this.bnR.a(wVar);
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2, int i3, int i4) {
        if (i2 != i4) {
            cVar.bB(i2, i4);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2) {
        cVar.ja(i2);
    }
}
