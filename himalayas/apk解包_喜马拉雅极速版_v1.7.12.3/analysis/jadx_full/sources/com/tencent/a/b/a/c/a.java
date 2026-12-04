package com.tencent.a.b.a.c;

import com.tencent.a.a.a.d;
import com.tencent.a.a.a.e;
import com.tencent.a.a.a.f;
import com.tencent.a.a.a.g;
import com.tencent.a.a.a.h;
import com.tencent.a.a.a.j;
import com.tencent.a.a.a.l;
import com.tencent.a.a.a.m;
import com.tencent.a.a.a.n;
import com.tencent.a.a.a.o;
import com.tencent.a.a.a.p;
import com.tencent.a.a.a.q;
import com.tencent.a.a.a.s;
import com.tencent.a.a.a.w;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public abstract int iH(int i);

    public abstract int iI(int i);

    public abstract int iJ(int i);

    public abstract int iK(int i);

    public abstract int iL(int i);

    public abstract int iM(int i);

    public abstract int iN(int i);

    public abstract int iO(int i);

    public abstract int iP(int i);

    public abstract int iQ(int i);

    public abstract int iR(int i);

    public abstract int iS(int i);

    public abstract int iT(int i);

    public abstract int iU(int i);

    public w d(w wVar) {
        if (wVar == w.bmx) {
            return wVar;
        }
        short[] sArr = new short[wVar.bmy.length];
        for (int i = 0; i < sArr.length; i++) {
            sArr[i] = (short) iI(wVar.bmy[i]);
        }
        return new w(wVar.bmv, sArr);
    }

    public q d(q qVar) {
        return new q(qVar.bmv, iI(qVar.blO), iJ(qVar.blQ), iH(qVar.blP));
    }

    public o d(o oVar) {
        return new o(oVar.bmv, iI(oVar.blO), iI(oVar.blb), iH(oVar.blP));
    }

    public s d(s sVar) {
        return new s(sVar.bmv, iH(sVar.blR), iI(sVar.blS), iM(sVar.blT));
    }

    public f d(f fVar) {
        return new f(fVar.bmv, iI(fVar.blb), fVar.bkY, iI(fVar.blc), iM(fVar.bld), iH(fVar.ble), iQ(fVar.blf), iS(fVar.blg), iR(fVar.blh));
    }

    public e d(e eVar) {
        return new e(eVar.bmv, b(eVar.bkT), b(eVar.bkU), b(eVar.bkV), b(eVar.bkW));
    }

    public g d(g gVar) {
        return new g(gVar.bmv, gVar.bli, gVar.blj, gVar.blk, iT(gVar.bll), b(gVar.blm), gVar.bln, b(gVar.blo));
    }

    private short[] b(short[] sArr) {
        return (sArr == null || sArr.length == 0) ? sArr : new b(this).c(sArr);
    }

    private g.a[] b(g.a[] aVarArr) {
        if (aVarArr == null || aVarArr.length == 0) {
            return aVarArr;
        }
        g.a[] aVarArr2 = new g.a[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            g.a aVar = aVarArr[i];
            int length = aVar.blp.length;
            int[] iArr = new int[length];
            for (int i2 = 0; i2 < length; i2++) {
                iArr[i2] = iI(aVar.blp[i2]);
            }
            aVarArr2[i] = new g.a(iArr, aVar.blq, aVar.blr, aVar.offset);
        }
        return aVarArr2;
    }

    private e.a[] b(e.a[] aVarArr) {
        e.a[] aVarArr2 = new e.a[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            e.a aVar = aVarArr[i];
            aVarArr2[i] = new e.a(iK(aVar.bkX), aVar.bkY);
        }
        return aVarArr2;
    }

    private e.b[] b(e.b[] bVarArr) {
        e.b[] bVarArr2 = new e.b[bVarArr.length];
        for (int i = 0; i < bVarArr.length; i++) {
            e.b bVar = bVarArr[i];
            bVarArr2[i] = new e.b(iL(bVar.bkZ), bVar.bkY, iU(bVar.bla));
        }
        return bVarArr2;
    }

    public h d(h hVar) {
        return new h(hVar.bmv, hVar.aTT, m(hVar.blv), k(hVar.blw));
    }

    private int[] m(int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i = 0; i < length; i++) {
            iArr2[i] = iH(iArr[i]);
        }
        return iArr2;
    }

    private byte[] k(byte[] bArr) {
        final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        com.tencent.a.a.a.b.a aVar = new com.tencent.a.a.a.b.a() { // from class: com.tencent.a.b.a.c.a.1
            @Override // com.tencent.a.a.a.b.a
            public byte readByte() {
                return (byte) (byteArrayInputStream.read() & 255);
            }
        };
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length + WXMediaMessage.TITLE_LENGTH_LIMIT);
        com.tencent.a.a.a.b.b bVar = new com.tencent.a.a.a.b.b() { // from class: com.tencent.a.b.a.c.a.2
            @Override // com.tencent.a.a.a.b.b
            public void writeByte(int i) {
                byteArrayOutputStream.write(i);
            }
        };
        while (true) {
            int i = byteArrayInputStream.read() & 255;
            byteArrayOutputStream.write(i);
            if (i == 9) {
                p.b(bVar, iH(p.c(aVar)));
            } else {
                switch (i) {
                    case 0:
                        return byteArrayOutputStream.toByteArray();
                    case 1:
                        p.a(bVar, p.b(aVar));
                        break;
                    case 2:
                        p.c(bVar, p.a(aVar));
                        break;
                    case 3:
                    case 4:
                        p.a(bVar, p.b(aVar));
                        p.b(bVar, iH(p.c(aVar)));
                        p.b(bVar, iI(p.c(aVar)));
                        if (i == 4) {
                            p.b(bVar, iH(p.c(aVar)));
                        }
                        break;
                    case 5:
                    case 6:
                        p.a(bVar, p.b(aVar));
                        break;
                }
            }
        }
    }

    public l d(l lVar) {
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(lVar.data.length);
        new C0158a(new com.tencent.a.a.a.b.b() { // from class: com.tencent.a.b.a.c.a.3
            @Override // com.tencent.a.a.a.b.b
            public void writeByte(int i) {
                byteArrayOutputStream.write(i);
            }
        }).c(new n(lVar, 28));
        return new l(lVar.bmv, byteArrayOutputStream.toByteArray());
    }

    public com.tencent.a.a.a.a d(com.tencent.a.a.a.a aVar) {
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(aVar.bkM.data.length);
        new C0158a(new com.tencent.a.a.a.b.b() { // from class: com.tencent.a.b.a.c.a.4
            @Override // com.tencent.a.a.a.b.b
            public void writeByte(int i) {
                byteArrayOutputStream.write(i);
            }
        }).b(aVar.Gd());
        return new com.tencent.a.a.a.a(aVar.bmv, aVar.bkL, new l(aVar.bkM.bmv, byteArrayOutputStream.toByteArray()));
    }

    public com.tencent.a.a.a.b d(com.tencent.a.a.a.b bVar) {
        int length = bVar.bkN.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = iN(bVar.bkN[i]);
        }
        return new com.tencent.a.a.a.b(bVar.bmv, iArr);
    }

    public com.tencent.a.a.a.c d(com.tencent.a.a.a.c cVar) {
        int length = cVar.bkO.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = iO(cVar.bkO[i]);
        }
        return new com.tencent.a.a.a.c(cVar.bmv, iArr);
    }

    public d d(d dVar) {
        int iIO = iO(dVar.bkP);
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, dVar.bkQ.length, 2);
        for (int i = 0; i < iArr.length; i++) {
            iArr[i][0] = iK(dVar.bkQ[i][0]);
            iArr[i][1] = iO(dVar.bkQ[i][1]);
        }
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, dVar.bkR.length, 2);
        for (int i2 = 0; i2 < iArr2.length; i2++) {
            iArr2[i2][0] = iL(dVar.bkR[i2][0]);
            iArr2[i2][1] = iO(dVar.bkR[i2][1]);
        }
        int[][] iArr3 = (int[][]) Array.newInstance((Class<?>) int.class, dVar.bkS.length, 2);
        for (int i3 = 0; i3 < iArr3.length; i3++) {
            iArr3[i3][0] = iL(dVar.bkS[i3][0]);
            iArr3[i3][1] = iP(dVar.bkS[i3][1]);
        }
        return new d(dVar.bmv, iIO, iArr, iArr2, iArr3);
    }

    /* JADX INFO: renamed from: com.tencent.a.b.a.c.a$a, reason: collision with other inner class name */
    private final class C0158a {
        private final com.tencent.a.a.a.b.b bos;

        C0158a(com.tencent.a.a.a.b.b bVar) {
            this.bos = bVar;
        }

        public void a(n nVar) {
            int iZW = nVar.zW();
            if (iZW == 0) {
                m.a(this.bos, 0, nVar.readByte());
                return;
            }
            if (iZW != 6) {
                switch (iZW) {
                    case 2:
                        m.a(this.bos, 2, nVar.readShort());
                        return;
                    case 3:
                        m.b(this.bos, 3, nVar.readChar());
                        return;
                    case 4:
                        m.a(this.bos, 4, nVar.readInt());
                        return;
                    default:
                        switch (iZW) {
                            case 16:
                                m.c(this.bos, 16, ((long) Float.floatToIntBits(nVar.readFloat())) << 32);
                                return;
                            case 17:
                                m.c(this.bos, 17, Double.doubleToLongBits(nVar.readDouble()));
                                return;
                            default:
                                switch (iZW) {
                                    case 23:
                                        m.b(this.bos, 23, a.this.iH(nVar.GA()));
                                        return;
                                    case 24:
                                        m.b(this.bos, 24, a.this.iI(nVar.GB()));
                                        return;
                                    case 25:
                                        m.b(this.bos, 25, a.this.iK(nVar.GC()));
                                        return;
                                    case 26:
                                        m.b(this.bos, 26, a.this.iL(nVar.GE()));
                                        return;
                                    case 27:
                                        m.b(this.bos, 27, a.this.iK(nVar.GD()));
                                        return;
                                    case 28:
                                        bu(28, 0);
                                        c(nVar);
                                        return;
                                    case 29:
                                        bu(29, 0);
                                        b(nVar);
                                        return;
                                    case 30:
                                        nVar.GF();
                                        bu(30, 0);
                                        return;
                                    case 31:
                                        bu(31, nVar.readBoolean() ? 1 : 0);
                                        return;
                                    default:
                                        throw new j("Unexpected type: " + Integer.toHexString(nVar.zW()));
                                }
                        }
                }
            }
            m.a(this.bos, 6, nVar.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(n nVar) {
            int iGx = nVar.Gx();
            p.a(this.bos, a.this.iI(nVar.Gy()));
            p.a(this.bos, iGx);
            for (int i = 0; i < iGx; i++) {
                p.a(this.bos, a.this.iH(nVar.Gz()));
                a(nVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(n nVar) {
            int iGw = nVar.Gw();
            p.a(this.bos, iGw);
            for (int i = 0; i < iGw; i++) {
                a(nVar);
            }
        }

        private void bu(int i, int i2) {
            this.bos.writeByte(i | (i2 << 5));
        }
    }
}
