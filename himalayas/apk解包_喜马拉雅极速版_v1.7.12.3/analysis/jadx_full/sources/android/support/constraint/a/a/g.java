package android.support.constraint.a.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g extends q {
    private p iW;
    int iX;
    int iY;
    int iZ;
    int ja;
    private boolean gK = false;
    protected android.support.constraint.a.e iV = new android.support.constraint.a.e();
    int jb = 0;
    int jc = 0;
    d[] jd = new d[4];
    d[] je = new d[4];
    public List<h> jf = new ArrayList();
    public boolean jg = false;
    public boolean jh = false;
    public boolean ji = false;
    public int jj = 0;
    public int jk = 0;
    private int cG = 7;
    public boolean jl = false;
    private boolean jm = false;
    private boolean jn = false;
    int jo = 0;

    public boolean bL() {
        return false;
    }

    public void setOptimizationLevel(int i) {
        this.cG = i;
    }

    public int getOptimizationLevel() {
        return this.cG;
    }

    public boolean N(int i) {
        return (this.cG & i) == i;
    }

    @Override // android.support.constraint.a.a.q, android.support.constraint.a.a.f
    public void reset() {
        this.iV.reset();
        this.iX = 0;
        this.iZ = 0;
        this.iY = 0;
        this.ja = 0;
        this.jf.clear();
        this.jl = false;
        super.reset();
    }

    public boolean bD() {
        return this.jm;
    }

    public boolean bE() {
        return this.jn;
    }

    public boolean f(android.support.constraint.a.e eVar) {
        c(eVar);
        int size = this.jY.size();
        for (int i = 0; i < size; i++) {
            f fVar = this.jY.get(i);
            if (fVar instanceof g) {
                f.a aVar = fVar.hV[0];
                f.a aVar2 = fVar.hV[1];
                if (aVar == f.a.WRAP_CONTENT) {
                    fVar.a(f.a.FIXED);
                }
                if (aVar2 == f.a.WRAP_CONTENT) {
                    fVar.b(f.a.FIXED);
                }
                fVar.c(eVar);
                if (aVar == f.a.WRAP_CONTENT) {
                    fVar.a(aVar);
                }
                if (aVar2 == f.a.WRAP_CONTENT) {
                    fVar.b(aVar2);
                }
            } else {
                k.a(this, eVar, fVar);
                fVar.c(eVar);
            }
        }
        if (this.jb > 0) {
            c.a(this, eVar, 0);
        }
        if (this.jc > 0) {
            c.a(this, eVar, 1);
        }
        return true;
    }

    public void b(android.support.constraint.a.e eVar, boolean[] zArr) {
        zArr[2] = false;
        e(eVar);
        int size = this.jY.size();
        for (int i = 0; i < size; i++) {
            f fVar = this.jY.get(i);
            fVar.e(eVar);
            if (fVar.hV[0] == f.a.MATCH_CONSTRAINT && fVar.getWidth() < fVar.bn()) {
                zArr[2] = true;
            }
            if (fVar.hV[1] == f.a.MATCH_CONSTRAINT && fVar.getHeight() < fVar.bo()) {
                zArr[2] = true;
            }
        }
    }

    public void n(boolean z) {
        this.gK = z;
    }

    public boolean bF() {
        return this.gK;
    }

    @Override // android.support.constraint.a.a.f
    public void C(int i) {
        super.C(i);
        int size = this.jY.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.jY.get(i2).C(i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x025a  */
    /* JADX WARN: Code duplicated, block: B:114:0x026f  */
    /* JADX WARN: Code duplicated, block: B:117:0x028b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0298  */
    /* JADX WARN: Code duplicated, block: B:120:0x029b  */
    /* JADX WARN: Code duplicated, block: B:132:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:133:0x02da  */
    /* JADX WARN: Code duplicated, block: B:168:0x01df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0188  */
    /* JADX WARN: Code duplicated, block: B:73:0x0191  */
    /* JADX WARN: Code duplicated, block: B:75:0x0199  */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v22 */
    @Override // android.support.constraint.a.a.q
    public void bG() {
        int i;
        boolean z;
        boolean z2;
        int i2;
        char c;
        f fVar;
        char c2;
        int i3;
        boolean z3;
        int iMax;
        int iMax2;
        ?? r8;
        boolean zF;
        int i4 = this.hZ;
        int i5 = this.ia;
        int iMax3 = Math.max(0, getWidth());
        int iMax4 = Math.max(0, getHeight());
        this.jm = false;
        this.jn = false;
        if (this.hW != null) {
            if (this.iW == null) {
                this.iW = new p(this);
            }
            this.iW.g(this);
            setX(this.iX);
            setY(this.iY);
            by();
            b(this.iV.aO());
        } else {
            this.hZ = 0;
            this.ia = 0;
        }
        int i6 = 32;
        if (this.cG != 0) {
            if (!N(8)) {
                bJ();
            }
            if (!N(32)) {
                bK();
            }
            this.iV.fm = true;
        } else {
            this.iV.fm = false;
        }
        f.a aVar = this.hV[1];
        f.a aVar2 = this.hV[0];
        bM();
        if (this.jf.size() == 0) {
            this.jf.clear();
            this.jf.add(0, new h(this.jY));
        }
        int size = this.jf.size();
        ArrayList<f> arrayList = this.jY;
        boolean z4 = bz() == f.a.WRAP_CONTENT || bA() == f.a.WRAP_CONTENT;
        boolean z5 = false;
        int i7 = 0;
        while (i7 < size && !this.jl) {
            if (this.jf.get(i7).jl) {
                i = size;
            } else {
                if (N(i6)) {
                    if (bz() == f.a.FIXED && bA() == f.a.FIXED) {
                        this.jY = (ArrayList) this.jf.get(i7).bN();
                    } else {
                        this.jY = (ArrayList) this.jf.get(i7).jp;
                    }
                }
                bM();
                int size2 = this.jY.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    f fVar2 = this.jY.get(i8);
                    if (fVar2 instanceof q) {
                        ((q) fVar2).bG();
                    }
                }
                boolean z6 = z5;
                int i9 = 0;
                boolean z7 = true;
                while (z7) {
                    boolean z8 = z7;
                    int i10 = i9 + 1;
                    try {
                        this.iV.reset();
                        bM();
                        d(this.iV);
                        int i11 = 0;
                        while (i11 < size2) {
                            z = z6;
                            try {
                                this.jY.get(i11).d(this.iV);
                                i11++;
                                z6 = z;
                            } catch (Exception e) {
                                e = e;
                                zF = z8;
                                e.printStackTrace();
                                z2 = zF;
                                System.out.println("EXCEPTION : " + e);
                                if (z2) {
                                    b(this.iV, k.jI);
                                    c = 2;
                                } else {
                                    e(this.iV);
                                    i2 = 0;
                                    while (true) {
                                        if (i2 < size2) {
                                            c = 2;
                                            break;
                                        }
                                        fVar = this.jY.get(i2);
                                        c2 = fVar.hV[0] != f.a.MATCH_CONSTRAINT ? (char) 1 : (char) 1;
                                        if (fVar.hV[c2] != f.a.MATCH_CONSTRAINT) {
                                        }
                                        i2++;
                                    }
                                }
                                if (z4) {
                                    i3 = i10;
                                    z6 = z;
                                    z3 = false;
                                } else {
                                    i3 = i10;
                                    z6 = z;
                                    z3 = false;
                                }
                                iMax = Math.max(this.cB, getWidth());
                                if (iMax > getWidth()) {
                                    setWidth(iMax);
                                    this.hV[0] = f.a.FIXED;
                                    z3 = true;
                                    z6 = true;
                                }
                                iMax2 = Math.max(this.cC, getHeight());
                                if (iMax2 > getHeight()) {
                                    setHeight(iMax2);
                                    r8 = 1;
                                    this.hV[1] = f.a.FIXED;
                                    z3 = true;
                                    z6 = true;
                                } else {
                                    r8 = 1;
                                }
                                if (z6) {
                                    z7 = z3;
                                } else {
                                    if (this.hV[0] == f.a.WRAP_CONTENT) {
                                        this.jm = r8;
                                        this.hV[0] = f.a.FIXED;
                                        setWidth(iMax3);
                                        z3 = true;
                                        z6 = true;
                                    }
                                    if (this.hV[r8] == f.a.WRAP_CONTENT) {
                                        z7 = z3;
                                    } else {
                                        z7 = z3;
                                    }
                                }
                                i9 = i3;
                                size = size;
                            }
                        }
                        z = z6;
                        zF = f(this.iV);
                        if (zF) {
                            try {
                                this.iV.aM();
                            } catch (Exception e2) {
                                e = e2;
                                e.printStackTrace();
                                z2 = zF;
                                System.out.println("EXCEPTION : " + e);
                            }
                        }
                        z2 = zF;
                    } catch (Exception e3) {
                        e = e3;
                        z = z6;
                    }
                    if (z2) {
                        b(this.iV, k.jI);
                        c = 2;
                    } else {
                        e(this.iV);
                        i2 = 0;
                        while (true) {
                            if (i2 < size2) {
                                c = 2;
                                break;
                            }
                            fVar = this.jY.get(i2);
                            if (fVar.hV[0] != f.a.MATCH_CONSTRAINT && fVar.getWidth() < fVar.bn()) {
                                k.jI[2] = true;
                                c = 2;
                                break;
                            }
                            if (fVar.hV[c2] != f.a.MATCH_CONSTRAINT && fVar.getHeight() < fVar.bo()) {
                                c = 2;
                                k.jI[2] = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    if (z4 || i10 >= 8 || !k.jI[c]) {
                        i3 = i10;
                        z6 = z;
                        z3 = false;
                    } else {
                        int i12 = 0;
                        int iMax5 = 0;
                        int iMax6 = 0;
                        while (i12 < size2) {
                            f fVar3 = this.jY.get(i12);
                            iMax5 = Math.max(iMax5, fVar3.hZ + fVar3.getWidth());
                            iMax6 = Math.max(iMax6, fVar3.ia + fVar3.getHeight());
                            i12++;
                            i10 = i10;
                        }
                        i3 = i10;
                        int iMax7 = Math.max(this.cB, iMax5);
                        int iMax8 = Math.max(this.cC, iMax6);
                        if (aVar2 != f.a.WRAP_CONTENT || getWidth() >= iMax7) {
                            z3 = false;
                        } else {
                            setWidth(iMax7);
                            this.hV[0] = f.a.WRAP_CONTENT;
                            z3 = true;
                            z = true;
                        }
                        if (aVar != f.a.WRAP_CONTENT || getHeight() >= iMax8) {
                            z6 = z;
                        } else {
                            setHeight(iMax8);
                            this.hV[1] = f.a.WRAP_CONTENT;
                            z3 = true;
                            z6 = true;
                        }
                    }
                    iMax = Math.max(this.cB, getWidth());
                    if (iMax > getWidth()) {
                        setWidth(iMax);
                        this.hV[0] = f.a.FIXED;
                        z3 = true;
                        z6 = true;
                    }
                    iMax2 = Math.max(this.cC, getHeight());
                    if (iMax2 > getHeight()) {
                        setHeight(iMax2);
                        r8 = 1;
                        this.hV[1] = f.a.FIXED;
                        z3 = true;
                        z6 = true;
                    } else {
                        r8 = 1;
                    }
                    if (z6) {
                        if (this.hV[0] == f.a.WRAP_CONTENT && iMax3 > 0 && getWidth() > iMax3) {
                            this.jm = r8;
                            this.hV[0] = f.a.FIXED;
                            setWidth(iMax3);
                            z3 = true;
                            z6 = true;
                        }
                        if (this.hV[r8] == f.a.WRAP_CONTENT || iMax4 <= 0 || getHeight() <= iMax4) {
                            z7 = z3;
                        } else {
                            this.jn = r8;
                            this.hV[r8] = f.a.FIXED;
                            setHeight(iMax4);
                            z7 = true;
                            z6 = true;
                        }
                    } else {
                        z7 = z3;
                    }
                    i9 = i3;
                    size = size;
                }
                i = size;
                this.jf.get(i7).bO();
                z5 = z6;
            }
            i7++;
            size = i;
            i6 = 32;
        }
        this.jY = arrayList;
        if (this.hW != null) {
            int iMax9 = Math.max(this.cB, getWidth());
            int iMax10 = Math.max(this.cC, getHeight());
            this.iW.h(this);
            setWidth(iMax9 + this.iX + this.iZ);
            setHeight(iMax10 + this.iY + this.ja);
        } else {
            this.hZ = i4;
            this.ia = i5;
        }
        if (z5) {
            this.hV[0] = aVar2;
            this.hV[1] = aVar;
        }
        b(this.iV.aO());
        if (this == bT()) {
            bx();
        }
    }

    public void bH() {
        bJ();
        C(this.cG);
    }

    public void bI() {
        m mVarAW = a(e.c.LEFT).aW();
        m mVarAW2 = a(e.c.TOP).aW();
        mVarAW.a((m) null, 0.0f);
        mVarAW2.a((m) null, 0.0f);
    }

    public void l(int i, int i2) {
        if (this.hV[0] != f.a.WRAP_CONTENT && this.ht != null) {
            this.ht.T(i);
        }
        if (this.hV[1] == f.a.WRAP_CONTENT || this.hu == null) {
            return;
        }
        this.hu.T(i2);
    }

    public void bJ() {
        int size = this.jY.size();
        aS();
        for (int i = 0; i < size; i++) {
            this.jY.get(i).aS();
        }
    }

    public void bK() {
        if (!N(8)) {
            C(this.cG);
        }
        bI();
    }

    private void bM() {
        this.jb = 0;
        this.jc = 0;
    }

    void c(f fVar, int i) {
        if (i == 0) {
            c(fVar);
        } else if (i == 1) {
            d(fVar);
        }
    }

    private void c(f fVar) {
        int i = this.jb + 1;
        d[] dVarArr = this.je;
        if (i >= dVarArr.length) {
            this.je = (d[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
        }
        this.je[this.jb] = new d(fVar, 0, bF());
        this.jb++;
    }

    private void d(f fVar) {
        int i = this.jc + 1;
        d[] dVarArr = this.jd;
        if (i >= dVarArr.length) {
            this.jd = (d[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
        }
        this.jd[this.jc] = new d(fVar, 1, bF());
        this.jc++;
    }
}
