package com.tencent.a.b.a.a.a;

import com.tencent.a.a.a.v;

/* JADX INFO: loaded from: classes.dex */
public class f extends i<com.tencent.a.a.a.f> {
    private v.a bnw;
    private com.tencent.a.a.a.i.e bnx;

    public f(com.tencent.a.b.a.b.a aVar, com.tencent.a.a.a.i iVar, com.tencent.a.a.a.i iVar2, com.tencent.a.b.a.c.c cVar) {
        super(aVar, iVar, cVar);
        this.bnw = null;
        this.bnx = null;
        if (iVar2 != null) {
            this.bnw = iVar2.Ge().bma;
            this.bnx = iVar2.a(this.bnw);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected v.a d(com.tencent.a.a.a.i iVar) {
        return iVar.Ge().bma;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public com.tencent.a.a.a.f b(com.tencent.a.a.a.a.a aVar) {
        return aVar.Gm();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    public com.tencent.a.a.a.f a(com.tencent.a.b.a.c.a aVar, com.tencent.a.a.a.f fVar) {
        return aVar.d(fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int a(com.tencent.a.a.a.f fVar) {
        this.bnw.size++;
        return this.bnx.b(fVar);
    }
}
