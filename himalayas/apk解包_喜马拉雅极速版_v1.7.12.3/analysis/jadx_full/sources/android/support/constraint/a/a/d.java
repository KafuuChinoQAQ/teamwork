package android.support.constraint.a.a;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class d {
    protected f gA;
    protected f gB;
    protected f gC;
    protected f gD;
    protected f gE;
    protected ArrayList<f> gF;
    protected int gG;
    protected int gH;
    protected float gI = 0.0f;
    private int gJ;
    private boolean gK;
    protected boolean gL;
    protected boolean gM;
    protected boolean gN;
    private boolean gO;
    protected f gy;
    protected f gz;

    public d(f fVar, int i, boolean z) {
        this.gK = false;
        this.gy = fVar;
        this.gJ = i;
        this.gK = z;
    }

    private static boolean b(f fVar, int i) {
        return fVar.getVisibility() != 8 && fVar.hV[i] == f.a.MATCH_CONSTRAINT && (fVar.hx[i] == 0 || fVar.hx[i] == 3);
    }

    private void aU() {
        int i = this.gJ * 2;
        boolean z = false;
        f fVar = this.gy;
        f fVar2 = fVar;
        boolean z2 = false;
        while (!z2) {
            this.gG++;
            f fVar3 = null;
            fVar.iM[this.gJ] = null;
            fVar.iL[this.gJ] = null;
            if (fVar.getVisibility() != 8) {
                if (this.gz == null) {
                    this.gz = fVar;
                }
                this.gB = fVar;
                if (fVar.hV[this.gJ] == f.a.MATCH_CONSTRAINT && (fVar.hx[this.gJ] == 0 || fVar.hx[this.gJ] == 3 || fVar.hx[this.gJ] == 2)) {
                    this.gH++;
                    float f = fVar.iK[this.gJ];
                    if (f > 0.0f) {
                        this.gI += fVar.iK[this.gJ];
                    }
                    if (b(fVar, this.gJ)) {
                        if (f < 0.0f) {
                            this.gL = true;
                        } else {
                            this.gM = true;
                        }
                        if (this.gF == null) {
                            this.gF = new ArrayList<>();
                        }
                        this.gF.add(fVar);
                    }
                    if (this.gD == null) {
                        this.gD = fVar;
                    }
                    f fVar4 = this.gE;
                    if (fVar4 != null) {
                        fVar4.iL[this.gJ] = fVar;
                    }
                    this.gE = fVar;
                }
            }
            if (fVar2 != fVar) {
                fVar2.iM[this.gJ] = fVar;
            }
            e eVar = fVar.hT[i + 1].gS;
            if (eVar != null) {
                f fVar5 = eVar.gQ;
                if (fVar5.hT[i].gS != null && fVar5.hT[i].gS.gQ == fVar) {
                    fVar3 = fVar5;
                }
            }
            if (fVar3 == null) {
                fVar3 = fVar;
                z2 = true;
            }
            fVar2 = fVar;
            fVar = fVar3;
        }
        this.gA = fVar;
        if (this.gJ == 0 && this.gK) {
            this.gC = this.gA;
        } else {
            this.gC = this.gy;
        }
        if (this.gM && this.gL) {
            z = true;
        }
        this.gN = z;
    }

    public void aV() {
        if (!this.gO) {
            aU();
        }
        this.gO = true;
    }
}
