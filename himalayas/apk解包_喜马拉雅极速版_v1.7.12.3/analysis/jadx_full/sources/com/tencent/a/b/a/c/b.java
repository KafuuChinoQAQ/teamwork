package com.tencent.a.b.a.c;

import com.tencent.a.a.a.j;
import com.tencent.a.a.b.a.d;
import com.tencent.a.a.b.a.e;
import com.tencent.a.a.b.a.f;
import com.tencent.a.a.b.a.h;
import com.tencent.a.a.b.a.i;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    private final com.tencent.a.b.a.c.a bot;

    public b(com.tencent.a.b.a.c.a aVar) {
        this.bot = aVar;
    }

    public short[] c(short[] sArr) throws j {
        i iVar = new i(sArr.length);
        com.tencent.a.a.b.a.c cVar = new com.tencent.a.a.b.a.c();
        f fVar = new f(iVar, cVar);
        d dVar = new d(new h(sArr));
        try {
            dVar.a(new a(cVar));
            dVar.a(new a(fVar));
            return iVar.GP();
        } catch (EOFException e) {
            throw new j(e);
        }
    }

    private final class a extends e {
        a(e eVar) {
            super(eVar);
        }

        @Override // com.tencent.a.a.b.a.e
        public void a(int i, int i2, int i3, int i4, int i5, long j) {
            super.a(i, i2, bv(i3, i4), i4, i5, j);
        }

        @Override // com.tencent.a.a.b.a.e
        public void a(int i, int i2, int i3, int i4, int i5, long j, int i6) {
            super.a(i, i2, bv(i3, i4), i4, i5, j, i6);
        }

        @Override // com.tencent.a.a.b.a.e
        public void a(int i, int i2, int i3, int i4, int i5, long j, int i6, int i7) {
            super.a(i, i2, bv(i3, i4), i4, i5, j, i6, i7);
        }

        @Override // com.tencent.a.a.b.a.e
        public void a(int i, int i2, int i3, int i4, int i5, long j, int i6, int i7, int i8) {
            super.a(i, i2, bv(i3, i4), i4, i5, j, i6, i7, i8);
        }

        @Override // com.tencent.a.a.b.a.e
        public void a(int i, int i2, int i3, int i4, int i5, long j, int i6, int i7, int i8, int i9) {
            super.a(i, i2, bv(i3, i4), i4, i5, j, i6, i7, i8, i9);
        }

        @Override // com.tencent.a.a.b.a.e
        public void a(int i, int i2, int i3, int i4, int i5, long j, int i6, int i7, int i8, int i9, int i10) {
            super.a(i, i2, bv(i3, i4), i4, i5, j, i6, i7, i8, i9, i10);
        }

        @Override // com.tencent.a.a.b.a.e
        public void b(int i, int i2, int i3, int i4, int i5, long j, int i6, int i7) {
            super.b(i, i2, bv(i3, i4), i4, i5, j, i6, i7);
        }

        private int bv(int i, int i2) {
            switch (i2) {
                case 2:
                    return b.this.bot.iI(i);
                case 3:
                    return b.this.bot.iH(i);
                case 4:
                    return b.this.bot.iL(i);
                case 5:
                    return b.this.bot.iK(i);
                default:
                    return i;
            }
        }
    }
}
