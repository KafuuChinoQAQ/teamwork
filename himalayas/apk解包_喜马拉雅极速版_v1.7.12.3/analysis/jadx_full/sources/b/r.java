package b;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class r {
    boolean dSI;
    boolean dSJ;
    r dSK;
    r dSL;
    final byte[] data;
    int limit;
    int pos;

    r() {
        this.data = new byte[8192];
        this.dSJ = true;
        this.dSI = false;
    }

    r(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.data = bArr;
        this.pos = i;
        this.limit = i2;
        this.dSI = z;
        this.dSJ = z2;
    }

    final r aGt() {
        this.dSI = true;
        return new r(this.data, this.pos, this.limit, true, false);
    }

    @Nullable
    public final r aGu() {
        r rVar = this.dSK;
        if (rVar == this) {
            rVar = null;
        }
        r rVar2 = this.dSL;
        rVar2.dSK = this.dSK;
        this.dSK.dSL = rVar2;
        this.dSK = null;
        this.dSL = null;
        return rVar;
    }

    public final r a(r rVar) {
        rVar.dSL = this;
        rVar.dSK = this.dSK;
        this.dSK.dSL = rVar;
        this.dSK = rVar;
        return rVar;
    }

    public final r oZ(int i) {
        r rVarAGw;
        if (i <= 0 || i > this.limit - this.pos) {
            throw new IllegalArgumentException();
        }
        if (i >= 1024) {
            rVarAGw = aGt();
        } else {
            rVarAGw = s.aGw();
            System.arraycopy(this.data, this.pos, rVarAGw.data, 0, i);
        }
        rVarAGw.limit = rVarAGw.pos + i;
        this.pos += i;
        this.dSL.a(rVarAGw);
        return rVarAGw;
    }

    public final void aGv() {
        r rVar = this.dSL;
        if (rVar == this) {
            throw new IllegalStateException();
        }
        if (rVar.dSJ) {
            int i = this.limit - this.pos;
            if (i > (8192 - rVar.limit) + (rVar.dSI ? 0 : rVar.pos)) {
                return;
            }
            a(this.dSL, i);
            aGu();
            s.b(this);
        }
    }

    public final void a(r rVar, int i) {
        if (!rVar.dSJ) {
            throw new IllegalArgumentException();
        }
        int i2 = rVar.limit;
        if (i2 + i > 8192) {
            if (rVar.dSI) {
                throw new IllegalArgumentException();
            }
            int i3 = rVar.pos;
            if ((i2 + i) - i3 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = rVar.data;
            System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
            rVar.limit -= rVar.pos;
            rVar.pos = 0;
        }
        System.arraycopy(this.data, this.pos, rVar.data, rVar.limit, i);
        rVar.limit += i;
        this.pos += i;
    }
}
