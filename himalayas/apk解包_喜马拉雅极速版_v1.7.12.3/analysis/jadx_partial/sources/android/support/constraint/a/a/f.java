package android.support.constraint.a.a;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class f {
    public static float ir = 0.5f;
    protected int cB;
    protected int cC;
    boolean hE;
    boolean hF;
    n ht;
    n hu;
    private String iA;
    boolean iB;
    boolean iC;
    boolean iD;
    boolean iE;
    boolean iF;
    int iG;
    int iH;
    boolean iI;
    boolean iJ;
    float[] iK;
    protected f[] iL;
    protected f[] iM;
    f iN;
    f iO;
    private int io;
    private int iq;
    float it;
    float iu;
    private Object iw;
    private int ix;
    private int iy;
    private String iz;
    public int hr = -1;
    public int hs = -1;
    int hv = 0;
    int hw = 0;
    int[] hx = new int[2];
    int hy = 0;
    int hz = 0;
    float hA = 1.0f;
    int hB = 0;
    int hC = 0;
    float hD = 1.0f;
    int hG = -1;
    float hH = 1.0f;
    h hI = null;
    private int[] hJ = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    private float hK = 0.0f;
    e hL = new e(this, e.c.LEFT);
    e hM = new e(this, e.c.TOP);
    e hN = new e(this, e.c.RIGHT);
    e hO = new e(this, e.c.BOTTOM);
    e hP = new e(this, e.c.BASELINE);
    e hQ = new e(this, e.c.CENTER_X);
    e hR = new e(this, e.c.CENTER_Y);
    e hS = new e(this, e.c.CENTER);
    protected e[] hT = {this.hL, this.hN, this.hM, this.hO, this.hP, this.hS};
    protected ArrayList<e> hU = new ArrayList<>();
    protected a[] hV = {a.FIXED, a.FIXED};
    f hW = null;
    int mWidth = 0;
    int mHeight = 0;
    protected float hX = 0.0f;
    protected int hY = -1;
    protected int hZ = 0;
    protected int ia = 0;
    int ib = 0;

    /* JADX INFO: renamed from: if, reason: not valid java name */
    int f2if = 0;
    private int ig = 0;
    private int ih = 0;
    private int ii = 0;
    private int ij = 0;
    protected int ik = 0;
    protected int il = 0;
    int im = 0;

    public enum a {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public void aT() {
    }

    public void setMaxWidth(int i) {
        this.hJ[0] = i;
    }

    public void setMaxHeight(int i) {
        this.hJ[1] = i;
    }

    public boolean be() {
        return this.hv == 0 && this.hX == 0.0f && this.hy == 0 && this.hz == 0 && this.hV[0] == a.MATCH_CONSTRAINT;
    }

    public boolean bf() {
        return this.hw == 0 && this.hX == 0.0f && this.hB == 0 && this.hC == 0 && this.hV[1] == a.MATCH_CONSTRAINT;
    }

    public void reset() {
        this.hL.reset();
        this.hM.reset();
        this.hN.reset();
        this.hO.reset();
        this.hP.reset();
        this.hQ.reset();
        this.hR.reset();
        this.hS.reset();
        this.hW = null;
        this.hK = 0.0f;
        this.mWidth = 0;
        this.mHeight = 0;
        this.hX = 0.0f;
        this.hY = -1;
        this.hZ = 0;
        this.ia = 0;
        this.ig = 0;
        this.ih = 0;
        this.ii = 0;
        this.ij = 0;
        this.ik = 0;
        this.il = 0;
        this.im = 0;
        this.cB = 0;
        this.cC = 0;
        this.io = 0;
        this.iq = 0;
        float f = ir;
        this.it = f;
        this.iu = f;
        this.hV[0] = a.FIXED;
        this.hV[1] = a.FIXED;
        this.iw = null;
        this.ix = 0;
        this.iy = 0;
        this.iA = null;
        this.iB = false;
        this.iC = false;
        this.iG = 0;
        this.iH = 0;
        this.iI = false;
        this.iJ = false;
        float[] fArr = this.iK;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.hr = -1;
        this.hs = -1;
        int[] iArr = this.hJ;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.hv = 0;
        this.hw = 0;
        this.hA = 1.0f;
        this.hD = 1.0f;
        this.hz = Integer.MAX_VALUE;
        this.hC = Integer.MAX_VALUE;
        this.hy = 0;
        this.hB = 0;
        this.hG = -1;
        this.hH = 1.0f;
        n nVar = this.ht;
        if (nVar != null) {
            nVar.reset();
        }
        n nVar2 = this.hu;
        if (nVar2 != null) {
            nVar2.reset();
        }
        this.hI = null;
        this.iD = false;
        this.iE = false;
        this.iF = false;
    }

    public void aS() {
        for (int i = 0; i < 6; i++) {
            this.hT[i].aW().reset();
        }
    }

    public void bg() {
        for (int i = 0; i < 6; i++) {
            this.hT[i].aW().update();
        }
    }

    public void C(int i) {
        k.a(i, this);
    }

    public boolean bh() {
        return this.hL.aW().state == 1 && this.hN.aW().state == 1 && this.hM.aW().state == 1 && this.hO.aW().state == 1;
    }

    public n bi() {
        if (this.ht == null) {
            this.ht = new n();
        }
        return this.ht;
    }

    public n bj() {
        if (this.hu == null) {
            this.hu = new n();
        }
        return this.hu;
    }

    public f() {
        float f = ir;
        this.it = f;
        this.iu = f;
        this.ix = 0;
        this.iy = 0;
        this.iz = null;
        this.iA = null;
        this.iD = false;
        this.iE = false;
        this.iF = false;
        this.iG = 0;
        this.iH = 0;
        this.iK = new float[]{-1.0f, -1.0f};
        this.iL = new f[]{null, null};
        this.iM = new f[]{null, null};
        this.iN = null;
        this.iO = null;
        bk();
    }

    public void b(android.support.constraint.a.c cVar) {
        this.hL.a(cVar);
        this.hM.a(cVar);
        this.hN.a(cVar);
        this.hO.a(cVar);
        this.hP.a(cVar);
        this.hS.a(cVar);
        this.hQ.a(cVar);
        this.hR.a(cVar);
    }

    private void bk() {
        this.hU.add(this.hL);
        this.hU.add(this.hM);
        this.hU.add(this.hN);
        this.hU.add(this.hO);
        this.hU.add(this.hQ);
        this.hU.add(this.hR);
        this.hU.add(this.hS);
        this.hU.add(this.hP);
    }

    public f bl() {
        return this.hW;
    }

    public void b(f fVar) {
        this.hW = fVar;
    }

    public void l(boolean z) {
        this.hE = z;
    }

    public void m(boolean z) {
        this.hF = z;
    }

    public void a(f fVar, float f, int i) {
        a(e.c.CENTER, fVar, e.c.CENTER, i, 0);
        this.hK = f;
    }

    public void setVisibility(int i) {
        this.iy = i;
    }

    public int getVisibility() {
        return this.iy;
    }

    public String bm() {
        return this.iz;
    }

    public void S(String str) {
        this.iz = str;
    }

    public void d(android.support.constraint.a.e eVar) {
        eVar.m(this.hL);
        eVar.m(this.hM);
        eVar.m(this.hN);
        eVar.m(this.hO);
        if (this.im > 0) {
            eVar.m(this.hP);
        }
    }

    public String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        if (this.iA != null) {
            str = "type: " + this.iA + " ";
        } else {
            str = "";
        }
        sb.append(str);
        if (this.iz != null) {
            str2 = "id: " + this.iz + " ";
        } else {
            str2 = "";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.hZ);
        sb.append(", ");
        sb.append(this.ia);
        sb.append(") - (");
        sb.append(this.mWidth);
        sb.append(" x ");
        sb.append(this.mHeight);
        sb.append(") wrap: (");
        sb.append(this.io);
        sb.append(" x ");
        sb.append(this.iq);
        sb.append(")");
        return sb.toString();
    }

    public int getX() {
        return this.hZ;
    }

    public int getY() {
        return this.ia;
    }

    public int getWidth() {
        if (this.iy == 8) {
            return 0;
        }
        return this.mWidth;
    }

    public int bn() {
        return this.io;
    }

    public int getHeight() {
        if (this.iy == 8) {
            return 0;
        }
        return this.mHeight;
    }

    public int bo() {
        return this.iq;
    }

    public int D(int i) {
        if (i == 0) {
            return getWidth();
        }
        if (i == 1) {
            return getHeight();
        }
        return 0;
    }

    public int bp() {
        return this.ig + this.ik;
    }

    public int bq() {
        return this.ih + this.il;
    }

    protected int br() {
        return this.hZ + this.ik;
    }

    protected int bs() {
        return this.ia + this.il;
    }

    public int getRight() {
        return getX() + this.mWidth;
    }

    public int getBottom() {
        return getY() + this.mHeight;
    }

    public float E(int i) {
        if (i == 0) {
            return this.it;
        }
        if (i == 1) {
            return this.iu;
        }
        return -1.0f;
    }

    public boolean bt() {
        return this.im > 0;
    }

    public int bu() {
        return this.im;
    }

    public Object bv() {
        return this.iw;
    }

    public ArrayList<e> bw() {
        return this.hU;
    }

    public void setX(int i) {
        this.hZ = i;
    }

    public void setY(int i) {
        this.ia = i;
    }

    public void g(int i, int i2) {
        this.hZ = i;
        this.ia = i2;
    }

    public void h(int i, int i2) {
        this.ik = i;
        this.il = i2;
    }

    public void bx() {
        int i = this.hZ;
        int i2 = this.ia;
        int i3 = this.mWidth + i;
        int i4 = this.mHeight + i2;
        this.ig = i;
        this.ih = i2;
        this.ii = i3 - i;
        this.ij = i4 - i2;
    }

    public void setWidth(int i) {
        this.mWidth = i;
        int i2 = this.mWidth;
        int i3 = this.cB;
        if (i2 < i3) {
            this.mWidth = i3;
        }
    }

    public void setHeight(int i) {
        this.mHeight = i;
        int i2 = this.mHeight;
        int i3 = this.cC;
        if (i2 < i3) {
            this.mHeight = i3;
        }
    }

    public void a(int i, int i2, int i3, float f) {
        this.hv = i;
        this.hy = i2;
        this.hz = i3;
        this.hA = f;
        if (f >= 1.0f || this.hv != 0) {
            return;
        }
        this.hv = 2;
    }

    public void b(int i, int i2, int i3, float f) {
        this.hw = i;
        this.hB = i2;
        this.hC = i3;
        this.hD = f;
        if (f >= 1.0f || this.hw != 0) {
            return;
        }
        this.hw = 2;
    }

    public void T(String str) {
        float fAbs;
        if (str == null || str.length() == 0) {
            this.hX = 0.0f;
            return;
        }
        int i = -1;
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i2 = 0;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (strSubstring.equalsIgnoreCase("W")) {
                i = 0;
            } else if (strSubstring.equalsIgnoreCase("H")) {
                i = 1;
            }
            i2 = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        if (iIndexOf2 >= 0 && iIndexOf2 < length - 1) {
            String strSubstring2 = str.substring(i2, iIndexOf2);
            String strSubstring3 = str.substring(iIndexOf2 + 1);
            if (strSubstring2.length() <= 0 || strSubstring3.length() <= 0) {
                fAbs = 0.0f;
            } else {
                try {
                    float f = Float.parseFloat(strSubstring2);
                    float f2 = Float.parseFloat(strSubstring3);
                    if (f <= 0.0f || f2 <= 0.0f) {
                        fAbs = 0.0f;
                    } else if (i == 1) {
                        fAbs = Math.abs(f2 / f);
                    } else {
                        fAbs = Math.abs(f / f2);
                    }
                } catch (NumberFormatException unused) {
                    fAbs = 0.0f;
                }
            }
        } else {
            String strSubstring4 = str.substring(i2);
            if (strSubstring4.length() > 0) {
                try {
                    fAbs = Float.parseFloat(strSubstring4);
                } catch (NumberFormatException unused2) {
                    fAbs = 0.0f;
                }
            } else {
                fAbs = 0.0f;
            }
        }
        if (fAbs > 0.0f) {
            this.hX = fAbs;
            this.hY = i;
        }
    }

    public void d(float f) {
        this.it = f;
    }

    public void e(float f) {
        this.iu = f;
    }

    public void setMinWidth(int i) {
        if (i < 0) {
            this.cB = 0;
        } else {
            this.cB = i;
        }
    }

    public void setMinHeight(int i) {
        if (i < 0) {
            this.cC = 0;
        } else {
            this.cC = i;
        }
    }

    public void F(int i) {
        this.io = i;
    }

    public void G(int i) {
        this.iq = i;
    }

    public void b(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        this.hZ = i;
        this.ia = i2;
        if (this.iy == 8) {
            this.mWidth = 0;
            this.mHeight = 0;
            return;
        }
        if (this.hV[0] != a.FIXED || i7 >= (i5 = this.mWidth)) {
            i5 = i7;
        }
        if (this.hV[1] != a.FIXED || i8 >= (i6 = this.mHeight)) {
            i6 = i8;
        }
        this.mWidth = i5;
        this.mHeight = i6;
        int i9 = this.mHeight;
        int i10 = this.cC;
        if (i9 < i10) {
            this.mHeight = i10;
        }
        int i11 = this.mWidth;
        int i12 = this.cB;
        if (i11 < i12) {
            this.mWidth = i12;
        }
        this.iE = true;
    }

    public void b(int i, int i2, int i3) {
        if (i3 == 0) {
            i(i, i2);
        } else if (i3 == 1) {
            j(i, i2);
        }
        this.iE = true;
    }

    public void i(int i, int i2) {
        this.hZ = i;
        this.mWidth = i2 - i;
        int i3 = this.mWidth;
        int i4 = this.cB;
        if (i3 < i4) {
            this.mWidth = i4;
        }
    }

    public void j(int i, int i2) {
        this.ia = i;
        this.mHeight = i2 - i;
        int i3 = this.mHeight;
        int i4 = this.cC;
        if (i3 < i4) {
            this.mHeight = i4;
        }
    }

    int H(int i) {
        if (i == 0) {
            return this.ib;
        }
        if (i == 1) {
            return this.f2if;
        }
        return 0;
    }

    void k(int i, int i2) {
        if (i2 == 0) {
            this.ib = i;
        } else if (i2 == 1) {
            this.f2if = i;
        }
    }

    public void I(int i) {
        this.im = i;
    }

    public void p(Object obj) {
        this.iw = obj;
    }

    public void f(float f) {
        this.iK[0] = f;
    }

    public void g(float f) {
        this.iK[1] = f;
    }

    public void J(int i) {
        this.iG = i;
    }

    public void K(int i) {
        this.iH = i;
    }

    public boolean aR() {
        return this.iy != 8;
    }

    public void a(e.c cVar, f fVar, e.c cVar2, int i, int i2) {
        a(cVar).a(fVar.a(cVar2), i, i2, e.b.STRONG, 0, true);
    }

    public void by() {
        f fVarBl = bl();
        if (fVarBl != null && (fVarBl instanceof g) && ((g) bl()).bL()) {
            return;
        }
        int size = this.hU.size();
        for (int i = 0; i < size; i++) {
            this.hU.get(i).reset();
        }
    }

    public e a(e.c cVar) {
        switch (cVar) {
            case LEFT:
                return this.hL;
            case TOP:
                return this.hM;
            case RIGHT:
                return this.hN;
            case BOTTOM:
                return this.hO;
            case BASELINE:
                return this.hP;
            case CENTER:
                return this.hS;
            case CENTER_X:
                return this.hQ;
            case CENTER_Y:
                return this.hR;
            case NONE:
                return null;
            default:
                throw new AssertionError(cVar.name());
        }
    }

    public a bz() {
        return this.hV[0];
    }

    public a bA() {
        return this.hV[1];
    }

    public a L(int i) {
        if (i == 0) {
            return bz();
        }
        if (i == 1) {
            return bA();
        }
        return null;
    }

    public void a(a aVar) {
        this.hV[0] = aVar;
        if (aVar == a.WRAP_CONTENT) {
            setWidth(this.io);
        }
    }

    public void b(a aVar) {
        this.hV[1] = aVar;
        if (aVar == a.WRAP_CONTENT) {
            setHeight(this.iq);
        }
    }

    public boolean bB() {
        if (this.hL.gS == null || this.hL.gS.gS != this.hL) {
            return this.hN.gS != null && this.hN.gS.gS == this.hN;
        }
        return true;
    }

    public boolean bC() {
        if (this.hM.gS == null || this.hM.gS.gS != this.hM) {
            return this.hO.gS != null && this.hO.gS.gS == this.hO;
        }
        return true;
    }

    private boolean M(int i) {
        int i2 = i * 2;
        if (this.hT[i2].gS != null) {
            e eVar = this.hT[i2].gS.gS;
            e[] eVarArr = this.hT;
            if (eVar != eVarArr[i2]) {
                int i3 = i2 + 1;
                if (eVarArr[i3].gS != null && this.hT[i3].gS.gS == this.hT[i3]) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:152:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:153:0x02db  */
    /* JADX WARN: Code duplicated, block: B:156:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:157:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:160:0x0320  */
    /* JADX WARN: Code duplicated, block: B:162:0x0328  */
    /* JADX WARN: Code duplicated, block: B:163:0x0338  */
    /* JADX WARN: Code duplicated, block: B:164:0x0349  */
    /* JADX WARN: Code duplicated, block: B:167:0x0353  */
    /* JADX WARN: Code duplicated, block: B:169:? A[RETURN, SYNTHETIC] */
    public void c(android.support.constraint.a.e eVar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        android.support.constraint.a.h hVar;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z5;
        android.support.constraint.a.h hVar2;
        android.support.constraint.a.e eVar2;
        boolean z6;
        f fVar;
        android.support.constraint.a.h hVarM;
        f fVar2;
        android.support.constraint.a.h hVarM2;
        android.support.constraint.a.h hVar3;
        f fVar3;
        int i5;
        int i6;
        boolean zBB;
        boolean zBC;
        android.support.constraint.a.h hVarM3 = eVar.m(this.hL);
        android.support.constraint.a.h hVarM4 = eVar.m(this.hN);
        android.support.constraint.a.h hVarM5 = eVar.m(this.hM);
        android.support.constraint.a.h hVarM6 = eVar.m(this.hO);
        android.support.constraint.a.h hVarM7 = eVar.m(this.hP);
        f fVar4 = this.hW;
        if (fVar4 != null) {
            z = fVar4 != null && fVar4.hV[0] == a.WRAP_CONTENT;
            f fVar5 = this.hW;
            boolean z7 = fVar5 != null && fVar5.hV[1] == a.WRAP_CONTENT;
            if (M(0)) {
                ((g) this.hW).c(this, 0);
                zBB = true;
            } else {
                zBB = bB();
            }
            if (M(1)) {
                ((g) this.hW).c(this, 1);
                zBC = true;
            } else {
                zBC = bC();
            }
            if (z && this.iy != 8 && this.hL.gS == null && this.hN.gS == null) {
                eVar.a(eVar.m(this.hW.hN), hVarM4, 0, 1);
            }
            if (z7 && this.iy != 8 && this.hM.gS == null && this.hO.gS == null && this.hP == null) {
                eVar.a(eVar.m(this.hW.hO), hVarM6, 0, 1);
            }
            z2 = z7;
            z3 = zBB;
            z4 = zBC;
        } else {
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        int i7 = this.mWidth;
        int i8 = this.cB;
        if (i7 < i8) {
            i7 = i8;
        }
        int i9 = this.mHeight;
        int i10 = this.cC;
        if (i9 < i10) {
            i9 = i10;
        }
        boolean z8 = this.hV[0] != a.MATCH_CONSTRAINT;
        boolean z9 = this.hV[1] != a.MATCH_CONSTRAINT;
        this.hG = this.hY;
        float f = this.hX;
        this.hH = f;
        int i11 = this.hv;
        int i12 = this.hw;
        if (f <= 0.0f || this.iy == 8) {
            hVar = hVarM7;
            i = i11;
            i2 = i7;
            i3 = i9;
            i4 = i12;
            z5 = false;
        } else {
            hVar = hVarM7;
            if (this.hV[0] == a.MATCH_CONSTRAINT && i11 == 0) {
                i11 = 3;
            }
            if (this.hV[1] == a.MATCH_CONSTRAINT && i12 == 0) {
                i12 = 3;
            }
            if (this.hV[0] == a.MATCH_CONSTRAINT && this.hV[1] == a.MATCH_CONSTRAINT && i11 == 3 && i12 == 3) {
                c(z, z2, z8, z9);
            } else if (this.hV[0] == a.MATCH_CONSTRAINT && i11 == 3) {
                this.hG = 0;
                int i13 = (int) (this.hH * this.mHeight);
                if (this.hV[1] != a.MATCH_CONSTRAINT) {
                    i2 = i13;
                    i3 = i9;
                    i4 = i12;
                    i = 4;
                    z5 = false;
                } else {
                    i2 = i13;
                    i = i11;
                    i3 = i9;
                    i4 = i12;
                    z5 = true;
                }
            } else if (this.hV[1] == a.MATCH_CONSTRAINT && i12 == 3) {
                this.hG = 1;
                if (this.hY == -1) {
                    this.hH = 1.0f / this.hH;
                }
                int i14 = (int) (this.hH * this.mWidth);
                if (this.hV[0] != a.MATCH_CONSTRAINT) {
                    i3 = i14;
                    i = i11;
                    i2 = i7;
                    i4 = 4;
                    z5 = false;
                } else {
                    i3 = i14;
                    i = i11;
                    i2 = i7;
                    i4 = i12;
                    z5 = true;
                }
            }
            i = i11;
            i2 = i7;
            i3 = i9;
            i4 = i12;
            z5 = true;
        }
        int[] iArr = this.hx;
        iArr[0] = i;
        iArr[1] = i4;
        boolean z10 = z5 && ((i6 = this.hG) == 0 || i6 == -1);
        boolean z11 = this.hV[0] == a.WRAP_CONTENT && (this instanceof g);
        boolean z12 = !this.hS.isConnected();
        if (this.hr != 2) {
            f fVar6 = this.hW;
            android.support.constraint.a.h hVarM8 = fVar6 != null ? eVar.m(fVar6.hN) : null;
            f fVar7 = this.hW;
            a(eVar, z, fVar7 != null ? eVar.m(fVar7.hL) : null, hVarM8, this.hV[0], z11, this.hL, this.hN, this.hZ, i2, this.cB, this.hJ[0], this.it, z10, z3, i, this.hy, this.hz, this.hA, z12);
        }
        if (this.hs == 2) {
            return;
        }
        boolean z13 = this.hV[1] == a.WRAP_CONTENT && (this instanceof g);
        boolean z14 = z5 && ((i5 = this.hG) == 1 || i5 == -1);
        if (this.im <= 0) {
            hVar2 = hVarM5;
            eVar2 = eVar;
        } else if (this.hP.aW().state == 1) {
            eVar2 = eVar;
            this.hP.aW().g(eVar2);
            hVar2 = hVarM5;
        } else {
            eVar2 = eVar;
            android.support.constraint.a.h hVar4 = hVar;
            hVar2 = hVarM5;
            eVar2.c(hVar4, hVar2, bu(), 6);
            if (this.hP.gS != null) {
                eVar2.c(hVar4, eVar2.m(this.hP.gS), 0, 6);
                z6 = false;
            }
            fVar = this.hW;
            if (fVar != null) {
                hVarM = eVar2.m(fVar.hO);
            } else {
                hVarM = null;
            }
            fVar2 = this.hW;
            if (fVar2 != null) {
                hVarM2 = eVar2.m(fVar2.hM);
            } else {
                hVarM2 = null;
            }
            hVar3 = hVar2;
            a(eVar, z2, hVarM2, hVarM, this.hV[1], z13, this.hM, this.hO, this.ia, i3, this.cC, this.hJ[1], this.iu, z14, z4, i4, this.hB, this.hC, this.hD, z6);
            if (z5) {
                fVar3 = this;
                if (fVar3.hG == 1) {
                    eVar.a(hVarM6, hVar3, hVarM4, hVarM3, fVar3.hH, 6);
                } else {
                    eVar.a(hVarM4, hVarM3, hVarM6, hVar3, fVar3.hH, 6);
                }
            } else {
                fVar3 = this;
            }
            if (fVar3.hS.isConnected()) {
                eVar.a(fVar3, fVar3.hS.bc().aY(), (float) Math.toRadians(fVar3.hK + 90.0f), fVar3.hS.ba());
            }
        }
        z6 = z12;
        fVar = this.hW;
        if (fVar != null) {
            hVarM = eVar2.m(fVar.hO);
        } else {
            hVarM = null;
        }
        fVar2 = this.hW;
        if (fVar2 != null) {
            hVarM2 = eVar2.m(fVar2.hM);
        } else {
            hVarM2 = null;
        }
        hVar3 = hVar2;
        a(eVar, z2, hVarM2, hVarM, this.hV[1], z13, this.hM, this.hO, this.ia, i3, this.cC, this.hJ[1], this.iu, z14, z4, i4, this.hB, this.hC, this.hD, z6);
        if (z5) {
            fVar3 = this;
            if (fVar3.hG == 1) {
                eVar.a(hVarM6, hVar3, hVarM4, hVarM3, fVar3.hH, 6);
            } else {
                eVar.a(hVarM4, hVarM3, hVarM6, hVar3, fVar3.hH, 6);
            }
        } else {
            fVar3 = this;
        }
        if (fVar3.hS.isConnected()) {
            eVar.a(fVar3, fVar3.hS.bc().aY(), (float) Math.toRadians(fVar3.hK + 90.0f), fVar3.hS.ba());
        }
    }

    public void c(boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.hG == -1) {
            if (z3 && !z4) {
                this.hG = 0;
            } else if (!z3 && z4) {
                this.hG = 1;
                if (this.hY == -1) {
                    this.hH = 1.0f / this.hH;
                }
            }
        }
        if (this.hG == 0 && (!this.hM.isConnected() || !this.hO.isConnected())) {
            this.hG = 1;
        } else if (this.hG == 1 && (!this.hL.isConnected() || !this.hN.isConnected())) {
            this.hG = 0;
        }
        if (this.hG == -1 && (!this.hM.isConnected() || !this.hO.isConnected() || !this.hL.isConnected() || !this.hN.isConnected())) {
            if (this.hM.isConnected() && this.hO.isConnected()) {
                this.hG = 0;
            } else if (this.hL.isConnected() && this.hN.isConnected()) {
                this.hH = 1.0f / this.hH;
                this.hG = 1;
            }
        }
        if (this.hG == -1) {
            if (z && !z2) {
                this.hG = 0;
            } else if (!z && z2) {
                this.hH = 1.0f / this.hH;
                this.hG = 1;
            }
        }
        if (this.hG == -1) {
            if (this.hy > 0 && this.hB == 0) {
                this.hG = 0;
            } else if (this.hy == 0 && this.hB > 0) {
                this.hH = 1.0f / this.hH;
                this.hG = 1;
            }
        }
        if (this.hG == -1 && z && z2) {
            this.hH = 1.0f / this.hH;
            this.hG = 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0224  */
    /* JADX WARN: Code duplicated, block: B:175:0x0357  */
    /* JADX WARN: Code duplicated, block: B:185:0x0376  */
    /* JADX WARN: Code duplicated, block: B:186:0x037c  */
    private void a(android.support.constraint.a.e eVar, boolean z, android.support.constraint.a.h hVar, android.support.constraint.a.h hVar2, a aVar, boolean z2, e eVar2, e eVar3, int i, int i2, int i3, int i4, float f, boolean z3, boolean z4, int i5, int i6, int i7, float f2, boolean z5) {
        boolean z6;
        int iMin;
        int i8;
        int i9;
        int i10;
        int i11;
        android.support.constraint.a.h hVarM;
        android.support.constraint.a.h hVarM2;
        boolean z7;
        int i12;
        android.support.constraint.a.h hVar3;
        int i13;
        int i14;
        android.support.constraint.a.h hVar4;
        boolean z8;
        int i15;
        boolean z9;
        android.support.constraint.a.h hVar5;
        android.support.constraint.a.h hVar6;
        boolean z10;
        boolean z11;
        int i16;
        int i17;
        int i18;
        boolean z12;
        int i19;
        android.support.constraint.a.h hVarM3 = eVar.m(eVar2);
        android.support.constraint.a.h hVarM4 = eVar.m(eVar3);
        android.support.constraint.a.h hVarM5 = eVar.m(eVar2.bc());
        android.support.constraint.a.h hVarM6 = eVar.m(eVar3.bc());
        if (eVar.fm && eVar2.aW().state == 1 && eVar3.aW().state == 1) {
            if (android.support.constraint.a.e.aF() != null) {
                android.support.constraint.a.e.aF().fO++;
            }
            eVar2.aW().g(eVar);
            eVar3.aW().g(eVar);
            if (z4 || !z) {
                return;
            }
            eVar.a(hVar2, hVarM4, 0, 6);
            return;
        }
        if (android.support.constraint.a.e.aF() != null) {
            android.support.constraint.a.e.aF().fX++;
        }
        boolean zIsConnected = eVar2.isConnected();
        boolean zIsConnected2 = eVar3.isConnected();
        boolean zIsConnected3 = this.hS.isConnected();
        int i20 = zIsConnected ? 1 : 0;
        if (zIsConnected2) {
            i20++;
        }
        if (zIsConnected3) {
            i20++;
        }
        int i21 = i20;
        int i22 = z3 ? 3 : i5;
        switch (aVar) {
            case FIXED:
                z6 = false;
                break;
            case WRAP_CONTENT:
                z6 = false;
                break;
            case MATCH_PARENT:
                z6 = false;
                break;
            case MATCH_CONSTRAINT:
                z6 = i22 != 4;
                break;
            default:
                z6 = false;
                break;
        }
        if (this.iy == 8) {
            iMin = 0;
            z6 = false;
        } else {
            iMin = i2;
        }
        if (z5) {
            if (!zIsConnected && !zIsConnected2 && !zIsConnected3) {
                eVar.d(hVarM3, i);
            } else if (zIsConnected && !zIsConnected2) {
                eVar.c(hVarM3, hVarM5, eVar2.ba(), 6);
            }
        }
        if (z6) {
            i8 = i6 == -2 ? iMin : i6;
            if (i7 == -2) {
                i7 = iMin;
            }
            if (i8 > 0) {
                i9 = 6;
                eVar.a(hVarM4, hVarM3, i8, 6);
                iMin = Math.max(iMin, i8);
            } else {
                i9 = 6;
            }
            if (i7 > 0) {
                eVar.b(hVarM4, hVarM3, i7, i9);
                iMin = Math.min(iMin, i7);
                i10 = 1;
            } else {
                i10 = 1;
            }
            if (i22 != i10) {
                int i23 = i7;
                if (i22 == 2) {
                    if (eVar2.aZ() == e.c.TOP || eVar2.aZ() == e.c.BOTTOM) {
                        hVarM = eVar.m(this.hW.a(e.c.TOP));
                        hVarM2 = eVar.m(this.hW.a(e.c.BOTTOM));
                    } else {
                        hVarM = eVar.m(this.hW.a(e.c.LEFT));
                        hVarM2 = eVar.m(this.hW.a(e.c.RIGHT));
                    }
                    i8 = i8;
                    iMin = iMin;
                    hVarM5 = hVarM5;
                    i11 = i23;
                    i22 = i22;
                    i21 = i21;
                    hVarM6 = hVarM6;
                    eVar.c(eVar.aI().a(hVarM4, hVarM3, hVarM2, hVarM, f2));
                    z7 = false;
                } else {
                    i11 = i23;
                }
                if (z7 || i21 == 2 || z3) {
                    z6 = z7;
                } else {
                    int iMax = Math.max(i8, iMin);
                    if (i11 > 0) {
                        iMax = Math.min(i11, iMax);
                        i12 = 6;
                    } else {
                        i12 = 6;
                    }
                    eVar.c(hVarM4, hVarM3, iMax, i12);
                    z6 = false;
                }
            } else if (z) {
                eVar.c(hVarM4, hVarM3, iMin, 6);
                i11 = i7;
            } else if (z4) {
                eVar.c(hVarM4, hVarM3, iMin, 4);
                i11 = i7;
            } else {
                eVar.c(hVarM4, hVarM3, iMin, 1);
                i11 = i7;
            }
            z7 = z6;
            if (z7) {
                z6 = z7;
            } else {
                z6 = z7;
            }
        } else {
            if (z2) {
                eVar.c(hVarM4, hVarM3, 0, 3);
                if (i3 > 0) {
                    i19 = 6;
                    eVar.a(hVarM4, hVarM3, i3, 6);
                } else {
                    i19 = 6;
                }
                if (i4 < Integer.MAX_VALUE) {
                    eVar.b(hVarM4, hVarM3, i4, i19);
                }
            } else {
                eVar.c(hVarM4, hVarM3, iMin, 6);
            }
            i8 = i6;
            i22 = i22;
            i21 = i21;
            hVarM5 = hVarM5;
            hVarM6 = hVarM6;
            i11 = i7;
        }
        if (!z5 || z4) {
            if (i21 >= 2 || !z) {
                return;
            }
            eVar.a(hVarM3, hVar, 0, 6);
            eVar.a(hVar2, hVarM4, 0, 6);
            return;
        }
        if (zIsConnected || zIsConnected2 || zIsConnected3) {
            if (!zIsConnected || zIsConnected2) {
                if (zIsConnected || !zIsConnected2) {
                    android.support.constraint.a.h hVar7 = hVarM6;
                    if (zIsConnected && zIsConnected2) {
                        if (z6) {
                            if (z && i3 == 0) {
                                eVar.a(hVarM4, hVarM3, 0, 6);
                            }
                            if (i22 == 0) {
                                if (i11 > 0 || i8 > 0) {
                                    i18 = 4;
                                    z12 = true;
                                } else {
                                    i18 = 6;
                                    z12 = false;
                                }
                                hVar4 = hVarM5;
                                eVar.c(hVarM3, hVar4, eVar2.ba(), i18);
                                eVar.c(hVarM4, hVar7, -eVar3.ba(), i18);
                                z8 = i11 > 0 || i8 > 0;
                                z9 = z12;
                                i15 = 5;
                            } else {
                                int i24 = i22;
                                hVar4 = hVarM5;
                                if (i24 == 1) {
                                    z8 = true;
                                    i15 = 6;
                                    z9 = true;
                                } else if (i24 == 3) {
                                    int i25 = (z3 || this.hG == -1 || i11 > 0) ? 4 : 6;
                                    eVar.c(hVarM3, hVar4, eVar2.ba(), i25);
                                    eVar.c(hVarM4, hVar7, -eVar3.ba(), i25);
                                    z8 = true;
                                    i15 = 5;
                                    z9 = true;
                                } else {
                                    z8 = false;
                                    i15 = 5;
                                    z9 = false;
                                }
                            }
                        } else {
                            hVar4 = hVarM5;
                            z8 = true;
                            i15 = 5;
                            z9 = false;
                        }
                        if (z8) {
                            hVar6 = hVar7;
                            hVar5 = hVar4;
                            hVar3 = hVarM4;
                            eVar.a(hVarM3, hVar4, eVar2.ba(), f, hVar7, hVarM4, eVar3.ba(), i15);
                            boolean z13 = eVar2.gS.gQ instanceof b;
                            boolean z14 = eVar3.gS.gQ instanceof b;
                            if (z13 && !z14) {
                                z11 = z;
                                z10 = true;
                                i16 = 5;
                                i17 = 6;
                            } else if (!z13 && z14) {
                                z10 = z;
                                i16 = 6;
                                i17 = 5;
                                z11 = true;
                            }
                            if (z9) {
                                i16 = 6;
                                i17 = 6;
                            }
                            if ((z6 && z11) || z9) {
                                eVar.a(hVarM3, hVar5, eVar2.ba(), i16);
                            }
                            if ((z6 && z10) || z9) {
                                eVar.b(hVar3, hVar6, -eVar3.ba(), i17);
                            }
                            if (z) {
                                i13 = 0;
                                i14 = 6;
                                eVar.a(hVarM3, hVar, 0, 6);
                            } else {
                                i13 = 0;
                                i14 = 6;
                            }
                        } else {
                            hVar5 = hVar4;
                            hVar6 = hVar7;
                            hVar3 = hVarM4;
                        }
                        z10 = z;
                        z11 = z10;
                        i16 = 5;
                        i17 = 5;
                        if (z9) {
                            i16 = 6;
                            i17 = 6;
                        }
                        if (z6) {
                            eVar.a(hVarM3, hVar5, eVar2.ba(), i16);
                        } else {
                            eVar.a(hVarM3, hVar5, eVar2.ba(), i16);
                        }
                        if (z6) {
                            eVar.b(hVar3, hVar6, -eVar3.ba(), i17);
                        } else {
                            eVar.b(hVar3, hVar6, -eVar3.ba(), i17);
                        }
                        if (z) {
                            i13 = 0;
                            i14 = 6;
                            eVar.a(hVarM3, hVar, 0, 6);
                        } else {
                            i13 = 0;
                            i14 = 6;
                        }
                    } else {
                        hVar3 = hVarM4;
                        i13 = 0;
                        i14 = 6;
                    }
                } else {
                    eVar.c(hVarM4, hVarM6, -eVar3.ba(), 6);
                    if (z) {
                        eVar.a(hVarM3, hVar, 0, 5);
                        hVar3 = hVarM4;
                        i13 = 0;
                        i14 = 6;
                    } else {
                        hVar3 = hVarM4;
                        i13 = 0;
                        i14 = 6;
                    }
                }
            } else if (z) {
                eVar.a(hVar2, hVarM4, 0, 5);
                hVar3 = hVarM4;
                i13 = 0;
                i14 = 6;
            } else {
                hVar3 = hVarM4;
                i13 = 0;
                i14 = 6;
            }
        } else if (z) {
            eVar.a(hVar2, hVarM4, 0, 5);
            hVar3 = hVarM4;
            i13 = 0;
            i14 = 6;
        } else {
            hVar3 = hVarM4;
            i13 = 0;
            i14 = 6;
        }
        if (z) {
            eVar.a(hVar2, hVar3, i13, i14);
        }
    }

    public void e(android.support.constraint.a.e eVar) {
        int iN = eVar.n(this.hL);
        int iN2 = eVar.n(this.hM);
        int iN3 = eVar.n(this.hN);
        int iN4 = eVar.n(this.hO);
        int i = iN4 - iN2;
        if (iN3 - iN < 0 || i < 0 || iN == Integer.MIN_VALUE || iN == Integer.MAX_VALUE || iN2 == Integer.MIN_VALUE || iN2 == Integer.MAX_VALUE || iN3 == Integer.MIN_VALUE || iN3 == Integer.MAX_VALUE || iN4 == Integer.MIN_VALUE || iN4 == Integer.MAX_VALUE) {
            iN4 = 0;
            iN = 0;
            iN2 = 0;
            iN3 = 0;
        }
        b(iN, iN2, iN3, iN4);
    }
}
