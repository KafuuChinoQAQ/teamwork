package android.support.constraint.a.a;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class i extends f {
    protected float jz = -1.0f;
    protected int jA = -1;
    protected int jB = -1;
    private e jC = this.hM;
    private int gJ = 0;
    private boolean jD = false;
    private int jE = 0;
    private l jF = new l();
    private int jG = 8;

    @Override // android.support.constraint.a.a.f
    public boolean aR() {
        return true;
    }

    public i() {
        this.hU.clear();
        this.hU.add(this.jC);
        int length = this.hT.length;
        for (int i = 0; i < length; i++) {
            this.hT[i] = this.jC;
        }
    }

    public void setOrientation(int i) {
        if (this.gJ == i) {
            return;
        }
        this.gJ = i;
        this.hU.clear();
        if (this.gJ == 1) {
            this.jC = this.hL;
        } else {
            this.jC = this.hM;
        }
        this.hU.add(this.jC);
        int length = this.hT.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.hT[i2] = this.jC;
        }
    }

    public int getOrientation() {
        return this.gJ;
    }

    @Override // android.support.constraint.a.a.f
    public e a(e.c cVar) {
        switch (cVar) {
            case LEFT:
            case RIGHT:
                if (this.gJ == 1) {
                    return this.jC;
                }
                break;
            case TOP:
            case BOTTOM:
                if (this.gJ == 0) {
                    return this.jC;
                }
                break;
            case BASELINE:
            case CENTER:
            case CENTER_X:
            case CENTER_Y:
            case NONE:
                return null;
        }
        throw new AssertionError(cVar.name());
    }

    @Override // android.support.constraint.a.a.f
    public ArrayList<e> bw() {
        return this.hU;
    }

    public void h(float f) {
        if (f > -1.0f) {
            this.jz = f;
            this.jA = -1;
            this.jB = -1;
        }
    }

    public void Q(int i) {
        if (i > -1) {
            this.jz = -1.0f;
            this.jA = i;
            this.jB = -1;
        }
    }

    public void R(int i) {
        if (i > -1) {
            this.jz = -1.0f;
            this.jA = -1;
            this.jB = i;
        }
    }

    @Override // android.support.constraint.a.a.f
    public void C(int i) {
        f fVarBl = bl();
        if (fVarBl == null) {
            return;
        }
        if (getOrientation() == 1) {
            this.hM.aW().a(1, fVarBl.hM.aW(), 0);
            this.hO.aW().a(1, fVarBl.hM.aW(), 0);
            if (this.jA != -1) {
                this.hL.aW().a(1, fVarBl.hL.aW(), this.jA);
                this.hN.aW().a(1, fVarBl.hL.aW(), this.jA);
                return;
            } else if (this.jB != -1) {
                this.hL.aW().a(1, fVarBl.hN.aW(), -this.jB);
                this.hN.aW().a(1, fVarBl.hN.aW(), -this.jB);
                return;
            } else {
                if (this.jz == -1.0f || fVarBl.bz() != f.a.FIXED) {
                    return;
                }
                int i2 = (int) (fVarBl.mWidth * this.jz);
                this.hL.aW().a(1, fVarBl.hL.aW(), i2);
                this.hN.aW().a(1, fVarBl.hL.aW(), i2);
                return;
            }
        }
        this.hL.aW().a(1, fVarBl.hL.aW(), 0);
        this.hN.aW().a(1, fVarBl.hL.aW(), 0);
        if (this.jA != -1) {
            this.hM.aW().a(1, fVarBl.hM.aW(), this.jA);
            this.hO.aW().a(1, fVarBl.hM.aW(), this.jA);
        } else if (this.jB != -1) {
            this.hM.aW().a(1, fVarBl.hO.aW(), -this.jB);
            this.hO.aW().a(1, fVarBl.hO.aW(), -this.jB);
        } else {
            if (this.jz == -1.0f || fVarBl.bA() != f.a.FIXED) {
                return;
            }
            int i3 = (int) (fVarBl.mHeight * this.jz);
            this.hM.aW().a(1, fVarBl.hM.aW(), i3);
            this.hO.aW().a(1, fVarBl.hM.aW(), i3);
        }
    }

    @Override // android.support.constraint.a.a.f
    public void c(android.support.constraint.a.e eVar) {
        g gVar = (g) bl();
        if (gVar == null) {
            return;
        }
        e eVarA = gVar.a(e.c.LEFT);
        e eVarA2 = gVar.a(e.c.RIGHT);
        boolean z = this.hW != null && this.hW.hV[0] == f.a.WRAP_CONTENT;
        if (this.gJ == 0) {
            eVarA = gVar.a(e.c.TOP);
            eVarA2 = gVar.a(e.c.BOTTOM);
            z = this.hW != null && this.hW.hV[1] == f.a.WRAP_CONTENT;
        }
        if (this.jA != -1) {
            android.support.constraint.a.h hVarM = eVar.m(this.jC);
            eVar.c(hVarM, eVar.m(eVarA), this.jA, 6);
            if (z) {
                eVar.a(eVar.m(eVarA2), hVarM, 0, 5);
                return;
            }
            return;
        }
        if (this.jB == -1) {
            if (this.jz != -1.0f) {
                eVar.c(android.support.constraint.a.e.a(eVar, eVar.m(this.jC), eVar.m(eVarA), eVar.m(eVarA2), this.jz, this.jD));
                return;
            }
            return;
        }
        android.support.constraint.a.h hVarM2 = eVar.m(this.jC);
        android.support.constraint.a.h hVarM3 = eVar.m(eVarA2);
        eVar.c(hVarM2, hVarM3, -this.jB, 6);
        if (z) {
            eVar.a(hVarM2, eVar.m(eVarA), 0, 5);
            eVar.a(hVarM3, hVarM2, 0, 5);
        }
    }

    @Override // android.support.constraint.a.a.f
    public void e(android.support.constraint.a.e eVar) {
        if (bl() == null) {
            return;
        }
        int iN = eVar.n(this.jC);
        if (this.gJ == 1) {
            setX(iN);
            setY(0);
            setHeight(bl().getHeight());
            setWidth(0);
            return;
        }
        setX(0);
        setY(iN);
        setWidth(bl().getWidth());
        setHeight(0);
    }
}
