package android.support.constraint.a.a;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b extends j {
    private int gv = 0;
    private ArrayList<m> gw = new ArrayList<>(4);
    private boolean gx = true;

    @Override // android.support.constraint.a.a.f
    public boolean aR() {
        return true;
    }

    public void B(int i) {
        this.gv = i;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.gx = z;
    }

    @Override // android.support.constraint.a.a.f
    public void aS() {
        super.aS();
        this.gw.clear();
    }

    @Override // android.support.constraint.a.a.f
    public void C(int i) {
        m mVarAW;
        m mVarAW2;
        if (this.hW != null && ((g) this.hW).N(2)) {
            switch (this.gv) {
                case 0:
                    mVarAW = this.hL.aW();
                    break;
                case 1:
                    mVarAW = this.hN.aW();
                    break;
                case 2:
                    mVarAW = this.hM.aW();
                    break;
                case 3:
                    mVarAW = this.hO.aW();
                    break;
                default:
                    return;
            }
            mVarAW.setType(5);
            int i2 = this.gv;
            if (i2 == 0 || i2 == 1) {
                this.hM.aW().a((m) null, 0.0f);
                this.hO.aW().a((m) null, 0.0f);
            } else {
                this.hL.aW().a((m) null, 0.0f);
                this.hN.aW().a((m) null, 0.0f);
            }
            this.gw.clear();
            for (int i3 = 0; i3 < this.gG; i3++) {
                f fVar = this.jH[i3];
                if (this.gx || fVar.aR()) {
                    switch (this.gv) {
                        case 0:
                            mVarAW2 = fVar.hL.aW();
                            break;
                        case 1:
                            mVarAW2 = fVar.hN.aW();
                            break;
                        case 2:
                            mVarAW2 = fVar.hM.aW();
                            break;
                        case 3:
                            mVarAW2 = fVar.hO.aW();
                            break;
                        default:
                            mVarAW2 = null;
                            break;
                    }
                    if (mVarAW2 != null) {
                        this.gw.add(mVarAW2);
                        mVarAW2.a(mVarAW);
                    }
                }
            }
        }
    }

    @Override // android.support.constraint.a.a.f
    public void aT() {
        m mVarAW;
        float f = Float.MAX_VALUE;
        switch (this.gv) {
            case 0:
                mVarAW = this.hL.aW();
                break;
            case 1:
                mVarAW = this.hN.aW();
                f = 0.0f;
                break;
            case 2:
                mVarAW = this.hM.aW();
                break;
            case 3:
                mVarAW = this.hO.aW();
                f = 0.0f;
                break;
            default:
        }
        int size = this.gw.size();
        m mVar = null;
        for (int i = 0; i < size; i++) {
            m mVar2 = this.gw.get(i);
            if (mVar2.state != 1) {
                return;
            }
            int i2 = this.gv;
            if (i2 == 0 || i2 == 2) {
                if (mVar2.jN < f) {
                    f = mVar2.jN;
                    mVar = mVar2.jM;
                }
            } else if (mVar2.jN > f) {
                f = mVar2.jN;
                mVar = mVar2.jM;
            }
        }
        if (android.support.constraint.a.e.aF() != null) {
            android.support.constraint.a.e.aF().fV++;
        }
        mVarAW.jM = mVar;
        mVarAW.jN = f;
        mVarAW.bR();
        switch (this.gv) {
            case 0:
                this.hN.aW().a(mVar, f);
                break;
            case 1:
                this.hL.aW().a(mVar, f);
                break;
            case 2:
                this.hO.aW().a(mVar, f);
                break;
            case 3:
                this.hM.aW().a(mVar, f);
                break;
        }
    }

    @Override // android.support.constraint.a.a.f
    public void c(android.support.constraint.a.e eVar) {
        boolean z;
        this.hT[0] = this.hL;
        this.hT[2] = this.hM;
        this.hT[1] = this.hN;
        this.hT[3] = this.hO;
        for (int i = 0; i < this.hT.length; i++) {
            this.hT[i].gY = eVar.m(this.hT[i]);
        }
        int i2 = this.gv;
        if (i2 < 0 || i2 >= 4) {
            return;
        }
        e eVar2 = this.hT[this.gv];
        int i3 = 0;
        while (true) {
            if (i3 >= this.gG) {
                z = false;
                break;
            }
            f fVar = this.jH[i3];
            if (this.gx || fVar.aR()) {
                int i4 = this.gv;
                if ((i4 == 0 || i4 == 1) && fVar.bz() == f.a.MATCH_CONSTRAINT) {
                    z = true;
                    break;
                }
                int i5 = this.gv;
                if ((i5 == 2 || i5 == 3) && fVar.bA() == f.a.MATCH_CONSTRAINT) {
                    z = true;
                    break;
                }
            }
            i3++;
        }
        int i6 = this.gv;
        if (i6 == 0 || i6 == 1) {
            if (bl().bz() == f.a.WRAP_CONTENT) {
                z = false;
            }
        } else if (bl().bA() == f.a.WRAP_CONTENT) {
            z = false;
        }
        for (int i7 = 0; i7 < this.gG; i7++) {
            f fVar2 = this.jH[i7];
            if (this.gx || fVar2.aR()) {
                android.support.constraint.a.h hVarM = eVar.m(fVar2.hT[this.gv]);
                e[] eVarArr = fVar2.hT;
                int i8 = this.gv;
                eVarArr[i8].gY = hVarM;
                if (i8 == 0 || i8 == 2) {
                    eVar.b(eVar2.gY, hVarM, z);
                } else {
                    eVar.a(eVar2.gY, hVarM, z);
                }
            }
        }
        int i9 = this.gv;
        if (i9 == 0) {
            eVar.c(this.hN.gY, this.hL.gY, 0, 6);
            if (z) {
                return;
            }
            eVar.c(this.hL.gY, this.hW.hN.gY, 0, 5);
            return;
        }
        if (i9 == 1) {
            eVar.c(this.hL.gY, this.hN.gY, 0, 6);
            if (z) {
                return;
            }
            eVar.c(this.hL.gY, this.hW.hL.gY, 0, 5);
            return;
        }
        if (i9 == 2) {
            eVar.c(this.hO.gY, this.hM.gY, 0, 6);
            if (z) {
                return;
            }
            eVar.c(this.hM.gY, this.hW.hO.gY, 0, 5);
            return;
        }
        if (i9 == 3) {
            eVar.c(this.hM.gY, this.hO.gY, 0, 6);
            if (z) {
                return;
            }
            eVar.c(this.hM.gY, this.hW.hM.gY, 0, 5);
        }
    }
}
