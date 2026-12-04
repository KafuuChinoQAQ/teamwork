package com.tencent.a.b.a.a.a;

import com.tencent.a.a.a.v;

/* JADX INFO: loaded from: classes.dex */
public class o extends i<Integer> {
    private v.a bnO;
    private com.tencent.a.a.a.i.e bnP;

    public o(com.tencent.a.b.a.b.a aVar, com.tencent.a.a.a.i iVar, com.tencent.a.a.a.i iVar2, com.tencent.a.b.a.c.c cVar) {
        super(aVar, iVar, cVar);
        this.bnO = null;
        this.bnP = null;
        if (iVar2 != null) {
            this.bnO = iVar2.Ge().blW;
            this.bnP = iVar2.a(this.bnO);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected v.a d(com.tencent.a.a.a.i iVar) {
        return iVar.Ge().blW;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Integer b(com.tencent.a.a.a.a.a aVar) {
        return Integer.valueOf(aVar.readInt());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    public Integer a(com.tencent.a.b.a.c.a aVar, Integer num) {
        return Integer.valueOf(aVar.iH(num.intValue()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.a.b.a.a.a.i
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int a(Integer num) {
        int iPosition = this.bnP.position();
        this.bnP.writeInt(num.intValue());
        this.bnO.size++;
        return iPosition;
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2, int i3, int i4) {
        if (i != i3) {
            cVar.bx(i, i3);
        }
    }

    @Override // com.tencent.a.b.a.a.a.i
    protected void a(com.tencent.a.b.a.c.c cVar, int i, int i2) {
        cVar.iW(i);
    }
}
