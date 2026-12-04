package android.support.constraint.a;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class e {
    private static int ff = 1000;
    public static f fu;
    final c eO;
    private a fi;
    private int fk;
    b[] fl;
    public boolean fm;
    private boolean[] fn;
    int fo;
    int fp;
    private int fq;
    private h[] fr;
    private int fs;
    private b[] ft;
    private final a fv;
    int fg = 0;
    private HashMap<String, h> fh = null;
    private int fj = 32;

    interface a {
        h a(e eVar, boolean[] zArr);

        void a(a aVar);

        h aE();

        void clear();

        void f(h hVar);
    }

    public e() {
        int i = this.fj;
        this.fk = i;
        this.fl = null;
        this.fm = false;
        this.fn = new boolean[i];
        this.fo = 1;
        this.fp = 0;
        this.fq = i;
        this.fr = new h[ff];
        this.fs = 0;
        this.ft = new b[i];
        this.fl = new b[i];
        aH();
        this.eO = new c();
        this.fi = new d(this.eO);
        this.fv = new b(this.eO);
    }

    public static f aF() {
        return fu;
    }

    private void aG() {
        this.fj *= 2;
        this.fl = (b[]) Arrays.copyOf(this.fl, this.fj);
        c cVar = this.eO;
        cVar.fe = (h[]) Arrays.copyOf(cVar.fe, this.fj);
        int i = this.fj;
        this.fn = new boolean[i];
        this.fk = i;
        this.fq = i;
        f fVar = fu;
        if (fVar != null) {
            fVar.fz++;
            f fVar2 = fu;
            fVar2.fL = Math.max(fVar2.fL, this.fj);
            f fVar3 = fu;
            fVar3.fZ = fVar3.fL;
        }
    }

    private void aH() {
        int i = 0;
        while (true) {
            b[] bVarArr = this.fl;
            if (i >= bVarArr.length) {
                return;
            }
            b bVar = bVarArr[i];
            if (bVar != null) {
                this.eO.fc.o(bVar);
            }
            this.fl[i] = null;
            i++;
        }
    }

    public void reset() {
        for (int i = 0; i < this.eO.fe.length; i++) {
            h hVar = this.eO.fe[i];
            if (hVar != null) {
                hVar.reset();
            }
        }
        this.eO.fd.b(this.fr, this.fs);
        this.fs = 0;
        Arrays.fill(this.eO.fe, (Object) null);
        HashMap<String, h> map = this.fh;
        if (map != null) {
            map.clear();
        }
        this.fg = 0;
        this.fi.clear();
        this.fo = 1;
        for (int i2 = 0; i2 < this.fp; i2++) {
            this.fl[i2].eZ = false;
        }
        aH();
        this.fp = 0;
    }

    public h m(Object obj) {
        h hVarAX = null;
        if (obj == null) {
            return null;
        }
        if (this.fo + 1 >= this.fk) {
            aG();
        }
        if (obj instanceof android.support.constraint.a.a.e) {
            android.support.constraint.a.a.e eVar = (android.support.constraint.a.a.e) obj;
            hVarAX = eVar.aX();
            if (hVarAX == null) {
                eVar.a(this.eO);
                hVarAX = eVar.aX();
            }
            if (hVarAX.id == -1 || hVarAX.id > this.fg || this.eO.fe[hVarAX.id] == null) {
                if (hVarAX.id != -1) {
                    hVarAX.reset();
                }
                this.fg++;
                this.fo++;
                hVarAX.id = this.fg;
                hVarAX.gl = h.a.UNRESTRICTED;
                this.eO.fe[this.fg] = hVarAX;
            }
        }
        return hVarAX;
    }

    public b aI() {
        b bVarAP = this.eO.fc.aP();
        if (bVarAP == null) {
            bVarAP = new b(this.eO);
        } else {
            bVarAP.reset();
        }
        h.aQ();
        return bVarAP;
    }

    public h aJ() {
        f fVar = fu;
        if (fVar != null) {
            fVar.fJ++;
        }
        if (this.fo + 1 >= this.fk) {
            aG();
        }
        h hVarA = a(h.a.SLACK, (String) null);
        this.fg++;
        this.fo++;
        hVarA.id = this.fg;
        this.eO.fe[this.fg] = hVarA;
        return hVarA;
    }

    public h aL() {
        f fVar = fu;
        if (fVar != null) {
            fVar.fK++;
        }
        if (this.fo + 1 >= this.fk) {
            aG();
        }
        h hVarA = a(h.a.SLACK, (String) null);
        this.fg++;
        this.fo++;
        hVarA.id = this.fg;
        this.eO.fe[this.fg] = hVarA;
        return hVarA;
    }

    private void a(b bVar) {
        bVar.a(this, 0);
    }

    void a(b bVar, int i, int i2) {
        bVar.c(b(i2, null), i);
    }

    public h b(int i, String str) {
        f fVar = fu;
        if (fVar != null) {
            fVar.fI++;
        }
        if (this.fo + 1 >= this.fk) {
            aG();
        }
        h hVarA = a(h.a.ERROR, str);
        this.fg++;
        this.fo++;
        hVarA.id = this.fg;
        hVarA.gi = i;
        this.eO.fe[this.fg] = hVarA;
        this.fi.f(hVarA);
        return hVarA;
    }

    private h a(h.a aVar, String str) {
        h hVarAP = this.eO.fd.aP();
        if (hVarAP == null) {
            hVarAP = new h(aVar, str);
            hVarAP.b(aVar, str);
        } else {
            hVarAP.reset();
            hVarAP.b(aVar, str);
        }
        int i = this.fs;
        int i2 = ff;
        if (i >= i2) {
            ff = i2 * 2;
            this.fr = (h[]) Arrays.copyOf(this.fr, ff);
        }
        h[] hVarArr = this.fr;
        int i3 = this.fs;
        this.fs = i3 + 1;
        hVarArr[i3] = hVarAP;
        return hVarAP;
    }

    public int n(Object obj) {
        h hVarAX = ((android.support.constraint.a.a.e) obj).aX();
        if (hVarAX != null) {
            return (int) (hVarAX.gj + 0.5f);
        }
        return 0;
    }

    public void aM() throws Exception {
        f fVar = fu;
        if (fVar != null) {
            fVar.fA++;
        }
        if (this.fm) {
            f fVar2 = fu;
            if (fVar2 != null) {
                fVar2.fN++;
            }
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= this.fp) {
                    z = true;
                    break;
                } else if (!this.fl[i].fb) {
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                b(this.fi);
                return;
            }
            f fVar3 = fu;
            if (fVar3 != null) {
                fVar3.fM++;
            }
            aN();
            return;
        }
        b(this.fi);
    }

    void b(a aVar) throws Exception {
        f fVar = fu;
        if (fVar != null) {
            fVar.fP++;
            f fVar2 = fu;
            fVar2.fQ = Math.max(fVar2.fQ, this.fo);
            f fVar3 = fu;
            fVar3.fR = Math.max(fVar3.fR, this.fp);
        }
        b((b) aVar);
        c(aVar);
        a(aVar, false);
        aN();
    }

    private final void b(b bVar) {
        if (this.fp > 0) {
            bVar.fa.a(bVar, this.fl);
            if (bVar.fa.eM == 0) {
                bVar.fb = true;
            }
        }
    }

    public void c(b bVar) {
        h hVarD;
        if (bVar == null) {
            return;
        }
        f fVar = fu;
        if (fVar != null) {
            fVar.fB++;
            if (bVar.fb) {
                fu.fC++;
            }
        }
        if (this.fp + 1 >= this.fq || this.fo + 1 >= this.fk) {
            aG();
        }
        boolean z = false;
        if (!bVar.fb) {
            b(bVar);
            if (bVar.isEmpty()) {
                return;
            }
            bVar.aD();
            if (bVar.b(this)) {
                h hVarAL = aL();
                bVar.eX = hVarAL;
                d(bVar);
                this.fv.a(bVar);
                a(this.fv, true);
                if (hVarAL.gh == -1) {
                    if (bVar.eX == hVarAL && (hVarD = bVar.d(hVarAL)) != null) {
                        f fVar2 = fu;
                        if (fVar2 != null) {
                            fVar2.fF++;
                        }
                        bVar.e(hVarD);
                    }
                    if (!bVar.fb) {
                        bVar.eX.g(bVar);
                    }
                    this.fp--;
                }
                z = true;
            }
            if (!bVar.aB()) {
                return;
            }
        }
        if (z) {
            return;
        }
        d(bVar);
    }

    private final void d(b bVar) {
        if (this.fl[this.fp] != null) {
            this.eO.fc.o(this.fl[this.fp]);
        }
        this.fl[this.fp] = bVar;
        h hVar = bVar.eX;
        int i = this.fp;
        hVar.gh = i;
        this.fp = i + 1;
        bVar.eX.g(bVar);
    }

    private final int a(a aVar, boolean z) {
        f fVar = fu;
        if (fVar != null) {
            fVar.fD++;
        }
        for (int i = 0; i < this.fo; i++) {
            this.fn[i] = false;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            f fVar2 = fu;
            if (fVar2 != null) {
                fVar2.fE++;
            }
            i2++;
            if (i2 >= this.fo * 2) {
                return i2;
            }
            if (aVar.aE() != null) {
                this.fn[aVar.aE().id] = true;
            }
            h hVarA = aVar.a(this, this.fn);
            if (hVarA != null) {
                if (this.fn[hVarA.id]) {
                    return i2;
                }
                this.fn[hVarA.id] = true;
            }
            if (hVarA != null) {
                int i3 = -1;
                float f = Float.MAX_VALUE;
                for (int i4 = 0; i4 < this.fp; i4++) {
                    b bVar = this.fl[i4];
                    if (bVar.eX.gl != h.a.UNRESTRICTED && !bVar.fb && bVar.c(hVarA)) {
                        float fB = bVar.fa.b(hVarA);
                        if (fB < 0.0f) {
                            float f2 = (-bVar.eY) / fB;
                            if (f2 < f) {
                                i3 = i4;
                                f = f2;
                            }
                        }
                    }
                }
                if (i3 > -1) {
                    b bVar2 = this.fl[i3];
                    bVar2.eX.gh = -1;
                    f fVar3 = fu;
                    if (fVar3 != null) {
                        fVar3.fF++;
                    }
                    bVar2.e(hVarA);
                    bVar2.eX.gh = i3;
                    bVar2.eX.g(bVar2);
                } else {
                    z2 = true;
                }
            } else {
                z2 = true;
            }
        }
        return i2;
    }

    private int c(a aVar) throws Exception {
        float f;
        boolean z;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= this.fp) {
                z = false;
                break;
            }
            if (this.fl[i].eX.gl != h.a.UNRESTRICTED && this.fl[i].eY < 0.0f) {
                z = true;
                break;
            }
            i++;
        }
        if (!z) {
            return 0;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            f fVar = fu;
            if (fVar != null) {
                fVar.fG++;
            }
            i2++;
            int i3 = 0;
            int i4 = -1;
            int i5 = -1;
            float f2 = Float.MAX_VALUE;
            int i6 = 0;
            while (i3 < this.fp) {
                b bVar = this.fl[i3];
                if (bVar.eX.gl != h.a.UNRESTRICTED && !bVar.fb && bVar.eY < f) {
                    int i7 = 1;
                    while (i7 < this.fo) {
                        h hVar = this.eO.fe[i7];
                        float fB = bVar.fa.b(hVar);
                        if (fB > f) {
                            int i8 = i6;
                            float f3 = f2;
                            int i9 = i5;
                            int i10 = i4;
                            for (int i11 = 0; i11 < 7; i11++) {
                                float f4 = hVar.gk[i11] / fB;
                                if ((f4 < f3 && i11 == i8) || i11 > i8) {
                                    i9 = i7;
                                    i10 = i3;
                                    f3 = f4;
                                    i8 = i11;
                                }
                            }
                            i4 = i10;
                            i5 = i9;
                            f2 = f3;
                            i6 = i8;
                        }
                        i7++;
                        f = 0.0f;
                    }
                }
                i3++;
                f = 0.0f;
            }
            if (i4 != -1) {
                b bVar2 = this.fl[i4];
                bVar2.eX.gh = -1;
                f fVar2 = fu;
                if (fVar2 != null) {
                    fVar2.fF++;
                }
                bVar2.e(this.eO.fe[i5]);
                bVar2.eX.gh = i4;
                bVar2.eX.g(bVar2);
            } else {
                z2 = true;
            }
            if (i2 > this.fo / 2) {
                z2 = true;
            }
            f = 0.0f;
        }
        return i2;
    }

    private void aN() {
        for (int i = 0; i < this.fp; i++) {
            b bVar = this.fl[i];
            bVar.eX.gj = bVar.eY;
        }
    }

    public c aO() {
        return this.eO;
    }

    public void a(h hVar, h hVar2, int i, int i2) {
        b bVarAI = aI();
        h hVarAJ = aJ();
        hVarAJ.gi = 0;
        bVarAI.a(hVar, hVar2, hVarAJ, i);
        if (i2 != 6) {
            a(bVarAI, (int) (bVarAI.fa.b(hVarAJ) * (-1.0f)), i2);
        }
        c(bVarAI);
    }

    public void a(h hVar, h hVar2, boolean z) {
        b bVarAI = aI();
        h hVarAJ = aJ();
        hVarAJ.gi = 0;
        bVarAI.a(hVar, hVar2, hVarAJ, 0);
        if (z) {
            a(bVarAI, (int) (bVarAI.fa.b(hVarAJ) * (-1.0f)), 1);
        }
        c(bVarAI);
    }

    public void b(h hVar, h hVar2, int i, int i2) {
        b bVarAI = aI();
        h hVarAJ = aJ();
        hVarAJ.gi = 0;
        bVarAI.b(hVar, hVar2, hVarAJ, i);
        if (i2 != 6) {
            a(bVarAI, (int) (bVarAI.fa.b(hVarAJ) * (-1.0f)), i2);
        }
        c(bVarAI);
    }

    public void b(h hVar, h hVar2, boolean z) {
        b bVarAI = aI();
        h hVarAJ = aJ();
        hVarAJ.gi = 0;
        bVarAI.b(hVar, hVar2, hVarAJ, 0);
        if (z) {
            a(bVarAI, (int) (bVarAI.fa.b(hVarAJ) * (-1.0f)), 1);
        }
        c(bVarAI);
    }

    public void a(h hVar, h hVar2, int i, float f, h hVar3, h hVar4, int i2, int i3) {
        b bVarAI = aI();
        bVarAI.a(hVar, hVar2, i, f, hVar3, hVar4, i2);
        if (i3 != 6) {
            bVarAI.a(this, i3);
        }
        c(bVarAI);
    }

    public void a(h hVar, h hVar2, h hVar3, h hVar4, float f, int i) {
        b bVarAI = aI();
        bVarAI.a(hVar, hVar2, hVar3, hVar4, f);
        if (i != 6) {
            bVarAI.a(this, i);
        }
        c(bVarAI);
    }

    public b c(h hVar, h hVar2, int i, int i2) {
        b bVarAI = aI();
        bVarAI.a(hVar, hVar2, i);
        if (i2 != 6) {
            bVarAI.a(this, i2);
        }
        c(bVarAI);
        return bVarAI;
    }

    public void d(h hVar, int i) {
        int i2 = hVar.gh;
        if (hVar.gh != -1) {
            b bVar = this.fl[i2];
            if (bVar.fb) {
                bVar.eY = i;
                return;
            }
            if (bVar.fa.eM == 0) {
                bVar.fb = true;
                bVar.eY = i;
                return;
            } else {
                b bVarAI = aI();
                bVarAI.b(hVar, i);
                c(bVarAI);
                return;
            }
        }
        b bVarAI2 = aI();
        bVarAI2.a(hVar, i);
        c(bVarAI2);
    }

    public static b a(e eVar, h hVar, h hVar2, h hVar3, float f, boolean z) {
        b bVarAI = eVar.aI();
        if (z) {
            eVar.a(bVarAI);
        }
        return bVarAI.a(hVar, hVar2, hVar3, f);
    }

    public void a(android.support.constraint.a.a.f fVar, android.support.constraint.a.a.f fVar2, float f, int i) {
        h hVarM = m(fVar.a(android.support.constraint.a.a.e.c.LEFT));
        h hVarM2 = m(fVar.a(android.support.constraint.a.a.e.c.TOP));
        h hVarM3 = m(fVar.a(android.support.constraint.a.a.e.c.RIGHT));
        h hVarM4 = m(fVar.a(android.support.constraint.a.a.e.c.BOTTOM));
        h hVarM5 = m(fVar2.a(android.support.constraint.a.a.e.c.LEFT));
        h hVarM6 = m(fVar2.a(android.support.constraint.a.a.e.c.TOP));
        h hVarM7 = m(fVar2.a(android.support.constraint.a.a.e.c.RIGHT));
        h hVarM8 = m(fVar2.a(android.support.constraint.a.a.e.c.BOTTOM));
        b bVarAI = aI();
        double d = f;
        double dSin = Math.sin(d);
        double d2 = i;
        Double.isNaN(d2);
        bVarAI.b(hVarM2, hVarM4, hVarM6, hVarM8, (float) (dSin * d2));
        c(bVarAI);
        b bVarAI2 = aI();
        double dCos = Math.cos(d);
        Double.isNaN(d2);
        bVarAI2.b(hVarM, hVarM3, hVarM5, hVarM7, (float) (dCos * d2));
        c(bVarAI2);
    }
}
