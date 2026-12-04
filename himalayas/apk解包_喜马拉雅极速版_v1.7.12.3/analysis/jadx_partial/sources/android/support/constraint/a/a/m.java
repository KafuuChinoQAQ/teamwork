package android.support.constraint.a.a;

import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public class m extends o {
    float gj;
    e jJ;
    m jK;
    float jL;
    m jM;
    float jN;
    private m jO;
    private float jP;
    int type = 0;
    private n jQ = null;
    private int jR = 1;
    private n jS = null;
    private int jT = 1;

    String S(int i) {
        if (i == 1) {
            return "DIRECT";
        }
        if (i == 2) {
            return "CENTER";
        }
        if (i == 3) {
            return "MATCH";
        }
        if (i == 4) {
            return "CHAIN";
        }
        return i == 5 ? "BARRIER" : "UNCONNECTED";
    }

    public m(e eVar) {
        this.jJ = eVar;
    }

    public String toString() {
        if (this.state == 1) {
            if (this.jM == this) {
                return "[" + this.jJ + ", RESOLVED: " + this.jN + "]  type: " + S(this.type);
            }
            return "[" + this.jJ + ", RESOLVED: " + this.jM + Constants.COLON_SEPARATOR + this.jN + "] type: " + S(this.type);
        }
        return "{ " + this.jJ + " UNRESOLVED} type: " + S(this.type);
    }

    public void a(m mVar, float f) {
        if (this.state == 0 || !(this.jM == mVar || this.jN == f)) {
            this.jM = mVar;
            this.jN = f;
            if (this.state == 1) {
                invalidate();
            }
            bR();
        }
    }

    @Override // android.support.constraint.a.a.o
    public void aT() {
        m mVar;
        m mVar2;
        m mVar3;
        m mVar4;
        m mVar5;
        m mVar6;
        float f;
        float width;
        float f2;
        m mVar7;
        boolean z = true;
        if (this.state == 1 || this.type == 4) {
            return;
        }
        n nVar = this.jQ;
        if (nVar != null) {
            if (nVar.state != 1) {
                return;
            } else {
                this.jL = this.jR * this.jQ.value;
            }
        }
        n nVar2 = this.jS;
        if (nVar2 != null) {
            if (nVar2.state != 1) {
                return;
            } else {
                this.jP = this.jT * this.jS.value;
            }
        }
        if (this.type == 1 && ((mVar7 = this.jK) == null || mVar7.state == 1)) {
            m mVar8 = this.jK;
            if (mVar8 == null) {
                this.jM = this;
                this.jN = this.jL;
            } else {
                this.jM = mVar8.jM;
                this.jN = mVar8.jN + this.jL;
            }
            bR();
            return;
        }
        if (this.type == 2 && (mVar4 = this.jK) != null && mVar4.state == 1 && (mVar5 = this.jO) != null && (mVar6 = mVar5.jK) != null && mVar6.state == 1) {
            if (android.support.constraint.a.e.aF() != null) {
                android.support.constraint.a.e.aF().fS++;
            }
            this.jM = this.jK.jM;
            m mVar9 = this.jO;
            mVar9.jM = mVar9.jK.jM;
            int i = 0;
            if (this.jJ.gR != e.c.RIGHT && this.jJ.gR != e.c.BOTTOM) {
                z = false;
            }
            if (z) {
                f = this.jK.jN - this.jO.jK.jN;
            } else {
                f = this.jO.jK.jN - this.jK.jN;
            }
            if (this.jJ.gR == e.c.LEFT || this.jJ.gR == e.c.RIGHT) {
                width = f - this.jJ.gQ.getWidth();
                f2 = this.jJ.gQ.it;
            } else {
                width = f - this.jJ.gQ.getHeight();
                f2 = this.jJ.gQ.iu;
            }
            int iBa = this.jJ.ba();
            int iBa2 = this.jO.jJ.ba();
            if (this.jJ.bc() == this.jO.jJ.bc()) {
                f2 = 0.5f;
                iBa2 = 0;
            } else {
                i = iBa;
            }
            float f3 = i;
            float f4 = iBa2;
            float f5 = (width - f3) - f4;
            if (z) {
                m mVar10 = this.jO;
                mVar10.jN = mVar10.jK.jN + f4 + (f5 * f2);
                this.jN = (this.jK.jN - f3) - (f5 * (1.0f - f2));
            } else {
                this.jN = this.jK.jN + f3 + (f5 * f2);
                m mVar11 = this.jO;
                mVar11.jN = (mVar11.jK.jN - f4) - (f5 * (1.0f - f2));
            }
            bR();
            this.jO.bR();
            return;
        }
        if (this.type == 3 && (mVar = this.jK) != null && mVar.state == 1 && (mVar2 = this.jO) != null && (mVar3 = mVar2.jK) != null && mVar3.state == 1) {
            if (android.support.constraint.a.e.aF() != null) {
                android.support.constraint.a.e.aF().fT++;
            }
            m mVar12 = this.jK;
            this.jM = mVar12.jM;
            m mVar13 = this.jO;
            m mVar14 = mVar13.jK;
            mVar13.jM = mVar14.jM;
            this.jN = mVar12.jN + this.jL;
            mVar13.jN = mVar14.jN + mVar13.jL;
            bR();
            this.jO.bR();
            return;
        }
        if (this.type == 5) {
            this.jJ.gQ.aT();
        }
    }

    public void setType(int i) {
        this.type = i;
    }

    @Override // android.support.constraint.a.a.o
    public void reset() {
        super.reset();
        this.jK = null;
        this.jL = 0.0f;
        this.jQ = null;
        this.jR = 1;
        this.jS = null;
        this.jT = 1;
        this.jM = null;
        this.jN = 0.0f;
        this.gj = 0.0f;
        this.jO = null;
        this.jP = 0.0f;
        this.type = 0;
    }

    public void update() {
        e eVarBc = this.jJ.bc();
        if (eVarBc == null) {
            return;
        }
        if (eVarBc.bc() == this.jJ) {
            this.type = 4;
            eVarBc.aW().type = 4;
        }
        int iBa = this.jJ.ba();
        if (this.jJ.gR == e.c.RIGHT || this.jJ.gR == e.c.BOTTOM) {
            iBa = -iBa;
        }
        a(eVarBc.aW(), iBa);
    }

    public void a(int i, m mVar, int i2) {
        this.type = i;
        this.jK = mVar;
        this.jL = i2;
        this.jK.a(this);
    }

    public void a(m mVar, int i) {
        this.jK = mVar;
        this.jL = i;
        this.jK.a(this);
    }

    public void a(m mVar, int i, n nVar) {
        this.jK = mVar;
        this.jK.a(this);
        this.jQ = nVar;
        this.jR = i;
        this.jQ.a(this);
    }

    public void b(m mVar, float f) {
        this.jO = mVar;
        this.jP = f;
    }

    public void b(m mVar, int i, n nVar) {
        this.jO = mVar;
        this.jS = nVar;
        this.jT = i;
    }

    void g(android.support.constraint.a.e eVar) {
        android.support.constraint.a.h hVarAX = this.jJ.aX();
        m mVar = this.jM;
        if (mVar == null) {
            eVar.d(hVarAX, (int) (this.jN + 0.5f));
        } else {
            eVar.c(hVarAX, eVar.m(mVar.jJ), (int) (this.jN + 0.5f), 6);
        }
    }

    public float bQ() {
        return this.jN;
    }
}
