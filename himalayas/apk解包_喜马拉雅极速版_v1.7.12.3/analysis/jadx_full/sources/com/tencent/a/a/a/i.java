package com.tencent.a.a.a;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.AbstractList;
import java.util.RandomAccess;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    static final short[] blx = new short[0];
    private final g blA;
    private final h blB;
    private final d blC;
    private final b blD;
    private final c blE;
    private final a blF;
    private ByteBuffer blG;
    private final f blz;
    private final v bly = new v();
    private int blH = 0;
    private byte[] blI = null;

    public i(int i) {
        this.blz = new f();
        this.blA = new g();
        this.blB = new h();
        this.blC = new d();
        this.blD = new b();
        this.blE = new c();
        this.blF = new a();
        this.blG = ByteBuffer.wrap(new byte[i]);
        this.blG.order(ByteOrder.LITTLE_ENDIAN);
        this.bly.bmo = i;
    }

    public i(InputStream inputStream) throws IOException {
        this.blz = new f();
        this.blA = new g();
        this.blB = new h();
        this.blC = new d();
        this.blD = new b();
        this.blE = new c();
        this.blF = new a();
        l(inputStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void bk(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException("index:" + i + ", length=" + i2);
        }
    }

    private void l(InputStream inputStream) throws IOException {
        b(inputStream, 0);
    }

    private void b(InputStream inputStream, int i) throws IOException {
        this.blG = ByteBuffer.wrap(com.tencent.a.a.a.b.d.c(inputStream, i));
        this.blG.order(ByteOrder.LITTLE_ENDIAN);
        this.bly.c(this);
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        outputStream.write(this.blG.array());
        outputStream.flush();
    }

    public v Ge() {
        return this.bly;
    }

    public e hK(int i) {
        if (i < 0 || i >= this.blG.capacity()) {
            throw new IllegalArgumentException("position=" + i + " length=" + this.blG.capacity());
        }
        ByteBuffer byteBufferDuplicate = this.blG.duplicate();
        byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferDuplicate.position(i);
        byteBufferDuplicate.limit(this.blG.capacity());
        return new e("temp-section", byteBufferDuplicate);
    }

    public e a(v.a aVar) {
        int i = aVar.bmv;
        if (i < 0 || i >= this.blG.capacity()) {
            throw new IllegalArgumentException("position=" + i + " length=" + this.blG.capacity());
        }
        ByteBuffer byteBufferDuplicate = this.blG.duplicate();
        byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferDuplicate.position(i);
        byteBufferDuplicate.limit(i + aVar.bmw);
        return new e("section", byteBufferDuplicate);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public byte[] cB(boolean z) {
        byte[] bArr = this.blI;
        if (bArr != null && !z) {
            return bArr;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            byte[] bArr2 = new byte[8192];
            ByteBuffer byteBufferDuplicate = this.blG.duplicate();
            byteBufferDuplicate.limit(byteBufferDuplicate.capacity());
            byteBufferDuplicate.position(32);
            while (byteBufferDuplicate.hasRemaining()) {
                int iMin = Math.min(bArr2.length, byteBufferDuplicate.remaining());
                byteBufferDuplicate.get(bArr2, 0, iMin);
                messageDigest.update(bArr2, 0, iMin);
            }
            byte[] bArrDigest = messageDigest.digest();
            this.blI = bArrDigest;
            return bArrDigest;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public int Gf() throws IOException {
        Adler32 adler32 = new Adler32();
        byte[] bArr = new byte[8192];
        ByteBuffer byteBufferDuplicate = this.blG.duplicate();
        byteBufferDuplicate.limit(byteBufferDuplicate.capacity());
        byteBufferDuplicate.position(12);
        while (byteBufferDuplicate.hasRemaining()) {
            int iMin = Math.min(bArr.length, byteBufferDuplicate.remaining());
            byteBufferDuplicate.get(bArr, 0, iMin);
            adler32.update(bArr, 0, iMin);
        }
        return (int) adler32.getValue();
    }

    public void Gg() throws IOException {
        hK(12).write(cB(true));
        hK(8).writeInt(Gf());
    }

    public int hL(int i) {
        bk(i, this.bly.blW.size);
        return this.blG.getInt(this.bly.blW.bmv + (i * 4));
    }

    public final class e extends com.tencent.a.a.a.a.a {
        private final String name;

        private e(String str, ByteBuffer byteBuffer) {
            super(byteBuffer);
            this.name = str;
        }

        @Override // com.tencent.a.a.a.a.a
        public u Gh() {
            a(i.this.bly.bmh, false);
            return super.Gh();
        }

        @Override // com.tencent.a.a.a.a.a
        public w Gi() {
            a(i.this.bly.bmc, false);
            return super.Gi();
        }

        @Override // com.tencent.a.a.a.a.a
        public o Gj() {
            a(i.this.bly.blY, false);
            return super.Gj();
        }

        @Override // com.tencent.a.a.a.a.a
        public q Gk() {
            a(i.this.bly.blZ, false);
            return super.Gk();
        }

        @Override // com.tencent.a.a.a.a.a
        public s Gl() {
            a(i.this.bly.blX, false);
            return super.Gl();
        }

        @Override // com.tencent.a.a.a.a.a
        public com.tencent.a.a.a.f Gm() {
            a(i.this.bly.bma, false);
            return super.Gm();
        }

        @Override // com.tencent.a.a.a.a.a
        public com.tencent.a.a.a.g Gn() {
            a(i.this.bly.bmg, false);
            return super.Gn();
        }

        @Override // com.tencent.a.a.a.a.a
        public com.tencent.a.a.a.h Go() {
            a(i.this.bly.bmi, false);
            return super.Go();
        }

        @Override // com.tencent.a.a.a.a.a
        public com.tencent.a.a.a.e Gp() {
            a(i.this.bly.bmf, false);
            return super.Gp();
        }

        @Override // com.tencent.a.a.a.a.a
        public com.tencent.a.a.a.a Gq() {
            a(i.this.bly.bmj, false);
            return super.Gq();
        }

        @Override // com.tencent.a.a.a.a.a
        public com.tencent.a.a.a.b Gr() {
            a(i.this.bly.bme, false);
            return super.Gr();
        }

        @Override // com.tencent.a.a.a.a.a
        public com.tencent.a.a.a.c Gs() {
            a(i.this.bly.bmd, false);
            return super.Gs();
        }

        @Override // com.tencent.a.a.a.a.a
        public com.tencent.a.a.a.d Gt() {
            a(i.this.bly.bml, false);
            return super.Gt();
        }

        @Override // com.tencent.a.a.a.a.a
        public l Gu() {
            a(i.this.bly.bmk, false);
            return super.Gu();
        }

        private void a(v.a aVar, boolean z) {
            if (aVar.bmu) {
                if (z) {
                    GM();
                } else {
                    GL();
                }
            }
        }

        @Override // com.tencent.a.a.a.a.a
        public int a(u uVar) {
            a(i.this.bly.bmh, true);
            return super.a(uVar);
        }

        @Override // com.tencent.a.a.a.a.a
        public int a(w wVar) {
            a(i.this.bly.bmc, true);
            return super.a(wVar);
        }

        @Override // com.tencent.a.a.a.a.a
        public int a(o oVar) {
            a(i.this.bly.blY, true);
            return super.a(oVar);
        }

        @Override // com.tencent.a.a.a.a.a
        public int a(q qVar) {
            a(i.this.bly.blZ, true);
            return super.a(qVar);
        }

        @Override // com.tencent.a.a.a.a.a
        public int a(s sVar) {
            a(i.this.bly.blX, true);
            return super.a(sVar);
        }

        @Override // com.tencent.a.a.a.a.a
        public int b(com.tencent.a.a.a.f fVar) {
            a(i.this.bly.bma, true);
            return super.b(fVar);
        }

        @Override // com.tencent.a.a.a.a.a
        public int b(com.tencent.a.a.a.g gVar) {
            a(i.this.bly.bmg, true);
            return super.b(gVar);
        }

        @Override // com.tencent.a.a.a.a.a
        public int b(com.tencent.a.a.a.h hVar) {
            a(i.this.bly.bmi, true);
            return super.b(hVar);
        }

        @Override // com.tencent.a.a.a.a.a
        public int b(com.tencent.a.a.a.e eVar) {
            a(i.this.bly.bmf, true);
            return super.b(eVar);
        }

        @Override // com.tencent.a.a.a.a.a
        public int b(com.tencent.a.a.a.a aVar) {
            a(i.this.bly.bmj, true);
            return super.b(aVar);
        }

        @Override // com.tencent.a.a.a.a.a
        public int b(com.tencent.a.a.a.b bVar) {
            a(i.this.bly.bme, true);
            return super.b(bVar);
        }

        @Override // com.tencent.a.a.a.a.a
        public int b(com.tencent.a.a.a.c cVar) {
            a(i.this.bly.bmd, true);
            return super.b(cVar);
        }

        @Override // com.tencent.a.a.a.a.a
        public int b(com.tencent.a.a.a.d dVar) {
            a(i.this.bly.bml, true);
            return super.b(dVar);
        }

        @Override // com.tencent.a.a.a.a.a
        public int a(l lVar) {
            a(i.this.bly.bmk, true);
            return super.a(lVar);
        }
    }

    private final class f extends AbstractList<String> implements RandomAccess {
        private f() {
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: hQ, reason: merged with bridge method [inline-methods] */
        public String get(int i) {
            i.bk(i, i.this.bly.blV.size);
            i iVar = i.this;
            return i.this.hK(iVar.hK(iVar.bly.blV.bmv + (i * 4)).readInt()).Gh().value;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return i.this.bly.blV.size;
        }
    }

    private final class g extends AbstractList<Integer> implements RandomAccess {
        private g() {
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: hR, reason: merged with bridge method [inline-methods] */
        public Integer get(int i) {
            return Integer.valueOf(i.this.hL(i));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return i.this.bly.blW.size;
        }
    }

    private final class h extends AbstractList<String> implements RandomAccess {
        private h() {
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: hQ, reason: merged with bridge method [inline-methods] */
        public String get(int i) {
            return i.this.blz.get(i.this.hL(i));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return i.this.bly.blW.size;
        }
    }

    private final class d extends AbstractList<s> implements RandomAccess {
        private d() {
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: hP, reason: merged with bridge method [inline-methods] */
        public s get(int i) {
            i.bk(i, i.this.bly.blX.size);
            i iVar = i.this;
            return iVar.hK(iVar.bly.blX.bmv + (i * 12)).Gl();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return i.this.bly.blX.size;
        }
    }

    private final class b extends AbstractList<o> implements RandomAccess {
        private b() {
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: hN, reason: merged with bridge method [inline-methods] */
        public o get(int i) {
            i.bk(i, i.this.bly.blY.size);
            i iVar = i.this;
            return iVar.hK(iVar.bly.blY.bmv + (i * 8)).Gj();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return i.this.bly.blY.size;
        }
    }

    private final class c extends AbstractList<q> implements RandomAccess {
        private c() {
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: hO, reason: merged with bridge method [inline-methods] */
        public q get(int i) {
            i.bk(i, i.this.bly.blZ.size);
            i iVar = i.this;
            return iVar.hK(iVar.bly.blZ.bmv + (i * 8)).Gk();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return i.this.bly.blZ.size;
        }
    }

    private final class a extends AbstractList<com.tencent.a.a.a.f> implements RandomAccess {
        private a() {
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: hM, reason: merged with bridge method [inline-methods] */
        public com.tencent.a.a.a.f get(int i) {
            i.bk(i, i.this.bly.bma.size);
            i iVar = i.this;
            return iVar.hK(iVar.bly.bma.bmv + (i * 32)).Gm();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return i.this.bly.bma.size;
        }
    }
}
