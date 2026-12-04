package com.tencent.a.a.a.a;

import com.tencent.a.a.a.b.b;
import com.tencent.a.a.a.c;
import com.tencent.a.a.a.d;
import com.tencent.a.a.a.e;
import com.tencent.a.a.a.f;
import com.tencent.a.a.a.g;
import com.tencent.a.a.a.h;
import com.tencent.a.a.a.j;
import com.tencent.a.a.a.l;
import com.tencent.a.a.a.n;
import com.tencent.a.a.a.o;
import com.tencent.a.a.a.p;
import com.tencent.a.a.a.q;
import com.tencent.a.a.a.r;
import com.tencent.a.a.a.s;
import com.tencent.a.a.a.t;
import com.tencent.a.a.a.u;
import com.tencent.a.a.a.w;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.export.external.interfaces.ISelectionInterface;
import java.io.ByteArrayOutputStream;
import java.io.UTFDataFormatException;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class a implements com.tencent.a.a.a.b.a, b {
    private ByteBuffer blG;
    private int bmB;
    private boolean bmC;
    private static final short[] blx = new short[0];
    private static final g.b[] bmz = new g.b[0];
    private static final g.a[] bmA = new g.a[0];

    public a() {
        this.blG = ByteBuffer.allocate(WXMediaMessage.TITLE_LENGTH_LIMIT);
        this.blG.order(ByteOrder.LITTLE_ENDIAN);
        this.bmB = this.blG.position();
        ByteBuffer byteBuffer = this.blG;
        byteBuffer.limit(byteBuffer.capacity());
        this.bmC = true;
    }

    public a(ByteBuffer byteBuffer) {
        this.blG = byteBuffer;
        this.blG.order(ByteOrder.LITTLE_ENDIAN);
        this.bmB = byteBuffer.limit();
        this.bmC = false;
    }

    public int position() {
        return this.blG.position();
    }

    public void hW(int i) {
        this.blG.position(i);
    }

    private void hX(int i) {
        if (this.blG.position() + i <= this.blG.limit() || !this.bmC) {
            return;
        }
        byte[] bArrArray = this.blG.array();
        byte[] bArr = new byte[bArrArray.length + i + (bArrArray.length >> 1)];
        System.arraycopy(bArrArray, 0, bArr, 0, this.blG.position());
        int iPosition = this.blG.position();
        this.blG = ByteBuffer.wrap(bArr);
        this.blG.order(ByteOrder.LITTLE_ENDIAN);
        this.blG.position(iPosition);
        ByteBuffer byteBuffer = this.blG;
        byteBuffer.limit(byteBuffer.capacity());
    }

    @Override // com.tencent.a.a.a.b.a
    public byte readByte() {
        return this.blG.get();
    }

    public short readShort() {
        return this.blG.getShort();
    }

    public int readUnsignedShort() {
        return readShort() & ISelectionInterface.HELD_NOTHING;
    }

    public int readInt() {
        return this.blG.getInt();
    }

    public byte[] hY(int i) {
        byte[] bArr = new byte[i];
        this.blG.get(bArr);
        return bArr;
    }

    public short[] hZ(int i) {
        if (i == 0) {
            return blx;
        }
        short[] sArr = new short[i];
        for (int i2 = 0; i2 < i; i2++) {
            sArr[i2] = readShort();
        }
        return sArr;
    }

    public int GH() {
        return p.b(this);
    }

    public int GI() {
        return p.b(this) - 1;
    }

    public int GJ() {
        return p.a(this);
    }

    public u Gh() {
        int iPosition = this.blG.position();
        try {
            int iGH = GH();
            String strA = r.a(this, new char[iGH]);
            if (strA.length() != iGH) {
                throw new j("Declared length " + iGH + " doesn't match decoded length of " + strA.length());
            }
            return new u(iPosition, strA);
        } catch (UTFDataFormatException e) {
            throw new j(e);
        }
    }

    public w Gi() {
        return new w(this.blG.position(), hZ(readInt()));
    }

    public o Gj() {
        return new o(this.blG.position(), readUnsignedShort(), readUnsignedShort(), readInt());
    }

    public q Gk() {
        return new q(this.blG.position(), readUnsignedShort(), readUnsignedShort(), readInt());
    }

    public s Gl() {
        return new s(this.blG.position(), readInt(), readInt(), readInt());
    }

    public f Gm() {
        return new f(position(), readInt(), readInt(), readInt(), readInt(), readInt(), readInt(), readInt(), readInt());
    }

    public g Gn() {
        g.b[] bVarArr;
        g.a[] aVarArr;
        int iPosition = this.blG.position();
        int unsignedShort = readUnsignedShort();
        int unsignedShort2 = readUnsignedShort();
        int unsignedShort3 = readUnsignedShort();
        int unsignedShort4 = readUnsignedShort();
        int i = readInt();
        short[] sArrHZ = hZ(readInt());
        if (unsignedShort4 > 0) {
            if ((sArrHZ.length & 1) == 1) {
                skip(2);
            }
            int iPosition2 = this.blG.position();
            skip(unsignedShort4 * 8);
            g.a[] aVarArrGK = GK();
            int iPosition3 = this.blG.position();
            this.blG.position(iPosition2);
            g.b[] bVarArrA = a(unsignedShort4, aVarArrGK);
            this.blG.position(iPosition3);
            aVarArr = aVarArrGK;
            bVarArr = bVarArrA;
        } else {
            bVarArr = bmz;
            aVarArr = bmA;
        }
        return new g(iPosition, unsignedShort, unsignedShort2, unsignedShort3, i, sArrHZ, bVarArr, aVarArr);
    }

    private g.a[] GK() {
        int iPosition = this.blG.position();
        int iGH = GH();
        g.a[] aVarArr = new g.a[iGH];
        for (int i = 0; i < iGH; i++) {
            aVarArr[i] = ia(this.blG.position() - iPosition);
        }
        return aVarArr;
    }

    private g.b[] a(int i, g.a[] aVarArr) {
        g.b[] bVarArr = new g.b[i];
        for (int i2 = 0; i2 < i; i2++) {
            bVarArr[i2] = new g.b(readInt(), readUnsignedShort(), a(aVarArr, readUnsignedShort()));
        }
        return bVarArr;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private int a(g.a[] aVarArr, int i) {
        for (int i2 = 0; i2 < aVarArr.length; i2++) {
            if (aVarArr[i2].offset == i) {
                return i2;
            }
        }
        throw new IllegalArgumentException();
    }

    private g.a ia(int i) {
        int iGJ = GJ();
        int iAbs = Math.abs(iGJ);
        int[] iArr = new int[iAbs];
        int[] iArr2 = new int[iAbs];
        for (int i2 = 0; i2 < iAbs; i2++) {
            iArr[i2] = GH();
            iArr2[i2] = GH();
        }
        return new g.a(iArr, iArr2, iGJ <= 0 ? GH() : -1, i);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public h Go() throws Throwable {
        final ByteArrayOutputStream byteArrayOutputStream;
        int iPosition = this.blG.position();
        int iGH = GH();
        int iGH2 = GH();
        int[] iArr = new int[iGH2];
        for (int i = 0; i < iGH2; i++) {
            iArr[i] = GI();
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream(64);
            try {
                b bVar = new b() { // from class: com.tencent.a.a.a.a.a.1
                    @Override // com.tencent.a.a.a.b.b
                    public void writeByte(int i2) {
                        byteArrayOutputStream.write(i2);
                    }
                };
                while (true) {
                    byte b2 = readByte();
                    byteArrayOutputStream.write(b2);
                    if (b2 == 9) {
                        p.b(bVar, GI());
                    } else {
                        switch (b2) {
                            case 0:
                                h hVar = new h(iPosition, iGH, iArr, byteArrayOutputStream.toByteArray());
                                try {
                                    byteArrayOutputStream.close();
                                    break;
                                } catch (Exception unused) {
                                }
                                return hVar;
                            case 1:
                                p.a(bVar, GH());
                                continue;
                            case 2:
                                p.c(bVar, GJ());
                                continue;
                            case 3:
                            case 4:
                                p.a(bVar, GH());
                                p.b(bVar, GI());
                                p.b(bVar, GI());
                                if (b2 == 4) {
                                    p.b(bVar, GI());
                                } else {
                                    continue;
                                }
                                break;
                            case 5:
                            case 6:
                                p.a(bVar, GH());
                                continue;
                            default:
                                continue;
                        }
                        th = th;
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream = null;
        }
    }

    public e Gp() {
        return new e(this.blG.position(), ib(GH()), ib(GH()), ic(GH()), ic(GH()));
    }

    private e.a[] ib(int i) {
        e.a[] aVarArr = new e.a[i];
        int iGH = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iGH += GH();
            aVarArr[i2] = new e.a(iGH, GH());
        }
        return aVarArr;
    }

    private e.b[] ic(int i) {
        e.b[] bVarArr = new e.b[i];
        int iGH = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iGH += GH();
            bVarArr[i2] = new e.b(iGH, GH(), GH());
        }
        return bVarArr;
    }

    private byte[] id(int i) {
        byte[] bArr = new byte[this.blG.position() - i];
        this.blG.position(i);
        this.blG.get(bArr);
        return bArr;
    }

    public com.tencent.a.a.a.a Gq() {
        int iPosition = this.blG.position();
        byte b2 = readByte();
        int iPosition2 = this.blG.position();
        new n(this, 29).skipValue();
        return new com.tencent.a.a.a.a(iPosition, b2, new l(iPosition2, id(iPosition2)));
    }

    public com.tencent.a.a.a.b Gr() {
        int iPosition = this.blG.position();
        int i = readInt();
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = readInt();
        }
        return new com.tencent.a.a.a.b(iPosition, iArr);
    }

    public c Gs() {
        int iPosition = this.blG.position();
        int i = readInt();
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = readInt();
        }
        return new c(iPosition, iArr);
    }

    public d Gt() {
        int iPosition = this.blG.position();
        int i = readInt();
        int i2 = readInt();
        int i3 = readInt();
        int i4 = readInt();
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, i2, 2);
        for (int i5 = 0; i5 < i2; i5++) {
            iArr[i5][0] = readInt();
            iArr[i5][1] = readInt();
        }
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) int.class, i3, 2);
        for (int i6 = 0; i6 < i3; i6++) {
            iArr2[i6][0] = readInt();
            iArr2[i6][1] = readInt();
        }
        int[][] iArr3 = (int[][]) Array.newInstance((Class<?>) int.class, i4, 2);
        for (int i7 = 0; i7 < i4; i7++) {
            iArr3[i7][0] = readInt();
            iArr3[i7][1] = readInt();
        }
        return new d(iPosition, i, iArr, iArr2, iArr3);
    }

    public l Gu() {
        int iPosition = this.blG.position();
        new n(this, 28).skipValue();
        return new l(iPosition, id(iPosition));
    }

    public void skip(int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        ByteBuffer byteBuffer = this.blG;
        byteBuffer.position(byteBuffer.position() + i);
    }

    public void ie(int i) {
        hX(i * 1);
        skip(i);
    }

    public void GL() {
        ByteBuffer byteBuffer = this.blG;
        byteBuffer.position((byteBuffer.position() + 3) & (-4));
    }

    public void GM() {
        hX((t.hU(this.blG.position()) - this.blG.position()) * 1);
        while ((this.blG.position() & 3) != 0) {
            this.blG.put((byte) 0);
        }
        if (this.blG.position() > this.bmB) {
            this.bmB = this.blG.position();
        }
    }

    @Override // com.tencent.a.a.a.b.b
    public void writeByte(int i) {
        hX(1);
        this.blG.put((byte) i);
        if (this.blG.position() > this.bmB) {
            this.bmB = this.blG.position();
        }
    }

    public void writeShort(short s) {
        hX(2);
        this.blG.putShort(s);
        if (this.blG.position() > this.bmB) {
            this.bmB = this.blG.position();
        }
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public void m16if(int i) {
        short s = (short) i;
        if (i != (65535 & s)) {
            throw new IllegalArgumentException("Expected an unsigned short: " + i);
        }
        writeShort(s);
    }

    public void writeInt(int i) {
        hX(4);
        this.blG.putInt(i);
        if (this.blG.position() > this.bmB) {
            this.bmB = this.blG.position();
        }
    }

    public void write(byte[] bArr) {
        hX(bArr.length * 1);
        this.blG.put(bArr);
        if (this.blG.position() > this.bmB) {
            this.bmB = this.blG.position();
        }
    }

    public void a(short[] sArr) {
        hX(sArr.length * 2);
        for (short s : sArr) {
            writeShort(s);
        }
        if (this.blG.position() > this.bmB) {
            this.bmB = this.blG.position();
        }
    }

    public void ig(int i) {
        p.a(this, i);
    }

    public void ih(int i) {
        ig(i + 1);
    }

    public void ii(int i) {
        p.c(this, i);
    }

    public int a(u uVar) {
        int iPosition = this.blG.position();
        try {
            ig(uVar.value.length());
            write(r.ez(uVar.value));
            writeByte(0);
            return iPosition;
        } catch (UTFDataFormatException e) {
            throw new AssertionError(e);
        }
    }

    public int a(w wVar) {
        int iPosition = this.blG.position();
        short[] sArr = wVar.bmy;
        writeInt(sArr.length);
        for (short s : sArr) {
            writeShort(s);
        }
        return iPosition;
    }

    public int a(o oVar) {
        int iPosition = this.blG.position();
        m16if(oVar.blO);
        m16if(oVar.blb);
        writeInt(oVar.blP);
        return iPosition;
    }

    public int a(q qVar) {
        int iPosition = this.blG.position();
        m16if(qVar.blO);
        m16if(qVar.blQ);
        writeInt(qVar.blP);
        return iPosition;
    }

    public int a(s sVar) {
        int iPosition = this.blG.position();
        writeInt(sVar.blR);
        writeInt(sVar.blS);
        writeInt(sVar.blT);
        return iPosition;
    }

    public int b(f fVar) {
        int iPosition = this.blG.position();
        writeInt(fVar.blb);
        writeInt(fVar.bkY);
        writeInt(fVar.blc);
        writeInt(fVar.bld);
        writeInt(fVar.ble);
        writeInt(fVar.blf);
        writeInt(fVar.blg);
        writeInt(fVar.blh);
        return iPosition;
    }

    public int b(g gVar) {
        int iPosition = this.blG.position();
        m16if(gVar.bli);
        m16if(gVar.blj);
        m16if(gVar.blk);
        m16if(gVar.bln.length);
        writeInt(gVar.bll);
        writeInt(gVar.blm.length);
        a(gVar.blm);
        if (gVar.bln.length > 0) {
            if ((gVar.blm.length & 1) == 1) {
                writeShort((short) 0);
            }
            int iPosition2 = this.blG.position();
            ie(gVar.bln.length * 8);
            int[] iArrA = a(gVar.blo);
            int iPosition3 = this.blG.position();
            this.blG.position(iPosition2);
            a(gVar.bln, iArrA);
            this.blG.position(iPosition3);
        }
        return iPosition;
    }

    private int[] a(g.a[] aVarArr) {
        int iPosition = this.blG.position();
        ig(aVarArr.length);
        int[] iArr = new int[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            iArr[i] = this.blG.position() - iPosition;
            b(aVarArr[i]);
        }
        return iArr;
    }

    private void b(g.a aVar) {
        int i = aVar.blr;
        int[] iArr = aVar.blp;
        int[] iArr2 = aVar.blq;
        if (i != -1) {
            ii(-iArr.length);
        } else {
            ii(iArr.length);
        }
        for (int i2 = 0; i2 < iArr.length; i2++) {
            ig(iArr[i2]);
            ig(iArr2[i2]);
        }
        if (i != -1) {
            ig(i);
        }
    }

    private void a(g.b[] bVarArr, int[] iArr) {
        for (g.b bVar : bVarArr) {
            writeInt(bVar.bls);
            m16if(bVar.blt);
            m16if(iArr[bVar.blu]);
        }
    }

    public int b(h hVar) {
        int iPosition = this.blG.position();
        ig(hVar.aTT);
        int length = hVar.blv.length;
        ig(length);
        for (int i = 0; i < length; i++) {
            ih(hVar.blv[i]);
        }
        write(hVar.blw);
        return iPosition;
    }

    public int b(e eVar) {
        int iPosition = this.blG.position();
        ig(eVar.bkT.length);
        ig(eVar.bkU.length);
        ig(eVar.bkV.length);
        ig(eVar.bkW.length);
        a(eVar.bkT);
        a(eVar.bkU);
        a(eVar.bkV);
        a(eVar.bkW);
        return iPosition;
    }

    private void a(e.a[] aVarArr) {
        int i = 0;
        for (e.a aVar : aVarArr) {
            ig(aVar.bkX - i);
            i = aVar.bkX;
            ig(aVar.bkY);
        }
    }

    private void a(e.b[] bVarArr) {
        int i = 0;
        for (e.b bVar : bVarArr) {
            ig(bVar.bkZ - i);
            i = bVar.bkZ;
            ig(bVar.bkY);
            ig(bVar.bla);
        }
    }

    public int b(com.tencent.a.a.a.a aVar) {
        int iPosition = this.blG.position();
        writeByte(aVar.bkL);
        a(aVar.bkM);
        return iPosition;
    }

    public int b(com.tencent.a.a.a.b bVar) {
        int iPosition = this.blG.position();
        writeInt(bVar.bkN.length);
        for (int i : bVar.bkN) {
            writeInt(i);
        }
        return iPosition;
    }

    public int b(c cVar) {
        int iPosition = this.blG.position();
        writeInt(cVar.bkO.length);
        for (int i : cVar.bkO) {
            writeInt(i);
        }
        return iPosition;
    }

    public int b(d dVar) {
        int iPosition = this.blG.position();
        writeInt(dVar.bkP);
        writeInt(dVar.bkQ.length);
        writeInt(dVar.bkR.length);
        writeInt(dVar.bkS.length);
        for (int[] iArr : dVar.bkQ) {
            writeInt(iArr[0]);
            writeInt(iArr[1]);
        }
        for (int[] iArr2 : dVar.bkR) {
            writeInt(iArr2[0]);
            writeInt(iArr2[1]);
        }
        for (int[] iArr3 : dVar.bkS) {
            writeInt(iArr3[0]);
            writeInt(iArr3[1]);
        }
        return iPosition;
    }

    public int a(l lVar) {
        int iPosition = this.blG.position();
        write(lVar.data);
        return iPosition;
    }
}
