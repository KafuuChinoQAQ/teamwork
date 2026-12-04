package android.support.constraint.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private final b eN;
    private final c eO;
    private int[] eR;
    private int[] eS;
    private float[] eT;
    private int eU;
    private int eV;
    private boolean eW;
    int eM = 0;
    private int eP = 8;
    private h eQ = null;

    a(b bVar, c cVar) {
        int i = this.eP;
        this.eR = new int[i];
        this.eS = new int[i];
        this.eT = new float[i];
        this.eU = -1;
        this.eV = -1;
        this.eW = false;
        this.eN = bVar;
        this.eO = cVar;
    }

    public final void a(h hVar, float f) {
        if (f == 0.0f) {
            a(hVar, true);
            return;
        }
        int i = this.eU;
        if (i == -1) {
            this.eU = 0;
            float[] fArr = this.eT;
            int i2 = this.eU;
            fArr[i2] = f;
            this.eR[i2] = hVar.id;
            this.eS[this.eU] = -1;
            hVar.go++;
            hVar.e(this.eN);
            this.eM++;
            if (this.eW) {
                return;
            }
            this.eV++;
            int i3 = this.eV;
            int[] iArr = this.eR;
            if (i3 >= iArr.length) {
                this.eW = true;
                this.eV = iArr.length - 1;
                return;
            }
            return;
        }
        int i4 = -1;
        for (int i5 = 0; i != -1 && i5 < this.eM; i5++) {
            if (this.eR[i] == hVar.id) {
                this.eT[i] = f;
                return;
            }
            if (this.eR[i] < hVar.id) {
                i4 = i;
            }
            i = this.eS[i];
        }
        int length = this.eV;
        int i6 = length + 1;
        if (this.eW) {
            int[] iArr2 = this.eR;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i6;
        }
        int[] iArr3 = this.eR;
        if (length >= iArr3.length && this.eM < iArr3.length) {
            int i7 = 0;
            while (true) {
                int[] iArr4 = this.eR;
                if (i7 >= iArr4.length) {
                    break;
                }
                if (iArr4[i7] == -1) {
                    length = i7;
                    break;
                }
                i7++;
            }
        }
        int[] iArr5 = this.eR;
        if (length >= iArr5.length) {
            length = iArr5.length;
            this.eP *= 2;
            this.eW = false;
            this.eV = length - 1;
            this.eT = Arrays.copyOf(this.eT, this.eP);
            this.eR = Arrays.copyOf(this.eR, this.eP);
            this.eS = Arrays.copyOf(this.eS, this.eP);
        }
        this.eR[length] = hVar.id;
        this.eT[length] = f;
        if (i4 != -1) {
            int[] iArr6 = this.eS;
            iArr6[length] = iArr6[i4];
            iArr6[i4] = length;
        } else {
            this.eS[length] = this.eU;
            this.eU = length;
        }
        hVar.go++;
        hVar.e(this.eN);
        this.eM++;
        if (!this.eW) {
            this.eV++;
        }
        if (this.eM >= this.eR.length) {
            this.eW = true;
        }
        int i8 = this.eV;
        int[] iArr7 = this.eR;
        if (i8 >= iArr7.length) {
            this.eW = true;
            this.eV = iArr7.length - 1;
        }
    }

    final void a(h hVar, float f, boolean z) {
        if (f == 0.0f) {
            return;
        }
        int i = this.eU;
        if (i == -1) {
            this.eU = 0;
            float[] fArr = this.eT;
            int i2 = this.eU;
            fArr[i2] = f;
            this.eR[i2] = hVar.id;
            this.eS[this.eU] = -1;
            hVar.go++;
            hVar.e(this.eN);
            this.eM++;
            if (this.eW) {
                return;
            }
            this.eV++;
            int i3 = this.eV;
            int[] iArr = this.eR;
            if (i3 >= iArr.length) {
                this.eW = true;
                this.eV = iArr.length - 1;
                return;
            }
            return;
        }
        int i4 = -1;
        for (int i5 = 0; i != -1 && i5 < this.eM; i5++) {
            if (this.eR[i] == hVar.id) {
                float[] fArr2 = this.eT;
                fArr2[i] = fArr2[i] + f;
                if (fArr2[i] == 0.0f) {
                    if (i == this.eU) {
                        this.eU = this.eS[i];
                    } else {
                        int[] iArr2 = this.eS;
                        iArr2[i4] = iArr2[i];
                    }
                    if (z) {
                        hVar.f(this.eN);
                    }
                    if (this.eW) {
                        this.eV = i;
                    }
                    hVar.go--;
                    this.eM--;
                    return;
                }
                return;
            }
            if (this.eR[i] < hVar.id) {
                i4 = i;
            }
            i = this.eS[i];
        }
        int length = this.eV;
        int i6 = length + 1;
        if (this.eW) {
            int[] iArr3 = this.eR;
            if (iArr3[length] != -1) {
                length = iArr3.length;
            }
        } else {
            length = i6;
        }
        int[] iArr4 = this.eR;
        if (length >= iArr4.length && this.eM < iArr4.length) {
            int i7 = 0;
            while (true) {
                int[] iArr5 = this.eR;
                if (i7 >= iArr5.length) {
                    break;
                }
                if (iArr5[i7] == -1) {
                    length = i7;
                    break;
                }
                i7++;
            }
        }
        int[] iArr6 = this.eR;
        if (length >= iArr6.length) {
            length = iArr6.length;
            this.eP *= 2;
            this.eW = false;
            this.eV = length - 1;
            this.eT = Arrays.copyOf(this.eT, this.eP);
            this.eR = Arrays.copyOf(this.eR, this.eP);
            this.eS = Arrays.copyOf(this.eS, this.eP);
        }
        this.eR[length] = hVar.id;
        this.eT[length] = f;
        if (i4 != -1) {
            int[] iArr7 = this.eS;
            iArr7[length] = iArr7[i4];
            iArr7[i4] = length;
        } else {
            this.eS[length] = this.eU;
            this.eU = length;
        }
        hVar.go++;
        hVar.e(this.eN);
        this.eM++;
        if (!this.eW) {
            this.eV++;
        }
        int i8 = this.eV;
        int[] iArr8 = this.eR;
        if (i8 >= iArr8.length) {
            this.eW = true;
            this.eV = iArr8.length - 1;
        }
    }

    public final float a(h hVar, boolean z) {
        if (this.eQ == hVar) {
            this.eQ = null;
        }
        int i = this.eU;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.eM) {
            if (this.eR[i] == hVar.id) {
                if (i == this.eU) {
                    this.eU = this.eS[i];
                } else {
                    int[] iArr = this.eS;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    hVar.f(this.eN);
                }
                hVar.go--;
                this.eM--;
                this.eR[i] = -1;
                if (this.eW) {
                    this.eV = i;
                }
                return this.eT[i];
            }
            i2++;
            i3 = i;
            i = this.eS[i];
        }
        return 0.0f;
    }

    public final void clear() {
        int i = this.eU;
        for (int i2 = 0; i != -1 && i2 < this.eM; i2++) {
            h hVar = this.eO.fe[this.eR[i]];
            if (hVar != null) {
                hVar.f(this.eN);
            }
            i = this.eS[i];
        }
        this.eU = -1;
        this.eV = -1;
        this.eW = false;
        this.eM = 0;
    }

    final boolean a(h hVar) {
        int i = this.eU;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.eM; i2++) {
            if (this.eR[i] == hVar.id) {
                return true;
            }
            i = this.eS[i];
        }
        return false;
    }

    void aA() {
        int i = this.eU;
        for (int i2 = 0; i != -1 && i2 < this.eM; i2++) {
            float[] fArr = this.eT;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.eS[i];
        }
    }

    void c(float f) {
        int i = this.eU;
        for (int i2 = 0; i != -1 && i2 < this.eM; i2++) {
            float[] fArr = this.eT;
            fArr[i] = fArr[i] / f;
            i = this.eS[i];
        }
    }

    private boolean a(h hVar, e eVar) {
        return hVar.go <= 1;
    }

    h a(e eVar) {
        int i = this.eU;
        h hVar = null;
        h hVar2 = null;
        float f = 0.0f;
        boolean zA = false;
        float f2 = 0.0f;
        boolean zA2 = false;
        for (int i2 = 0; i != -1 && i2 < this.eM; i2++) {
            float f3 = this.eT[i];
            h hVar3 = this.eO.fe[this.eR[i]];
            if (f3 < 0.0f) {
                if (f3 > -0.001f) {
                    this.eT[i] = 0.0f;
                    hVar3.f(this.eN);
                    f3 = 0.0f;
                }
            } else if (f3 < 0.001f) {
                this.eT[i] = 0.0f;
                hVar3.f(this.eN);
                f3 = 0.0f;
            }
            if (f3 != 0.0f) {
                if (hVar3.gl == h.a.UNRESTRICTED) {
                    if (hVar2 == null) {
                        zA = a(hVar3, eVar);
                        f = f3;
                        hVar2 = hVar3;
                    } else if (f > f3) {
                        zA = a(hVar3, eVar);
                        f = f3;
                        hVar2 = hVar3;
                    } else if (!zA && a(hVar3, eVar)) {
                        f = f3;
                        hVar2 = hVar3;
                        zA = true;
                    }
                } else if (hVar2 == null && f3 < 0.0f) {
                    if (hVar == null) {
                        zA2 = a(hVar3, eVar);
                        f2 = f3;
                        hVar = hVar3;
                    } else if (f2 > f3) {
                        zA2 = a(hVar3, eVar);
                        f2 = f3;
                        hVar = hVar3;
                    } else if (!zA2 && a(hVar3, eVar)) {
                        f2 = f3;
                        hVar = hVar3;
                        zA2 = true;
                    }
                }
            }
            i = this.eS[i];
        }
        return hVar2 != null ? hVar2 : hVar;
    }

    final void a(b bVar, b bVar2, boolean z) {
        int i = this.eU;
        int i2 = 0;
        while (i != -1 && i2 < this.eM) {
            if (this.eR[i] == bVar2.eX.id) {
                float f = this.eT[i];
                a(bVar2.eX, z);
                a aVar = bVar2.fa;
                int i3 = aVar.eU;
                for (int i4 = 0; i3 != -1 && i4 < aVar.eM; i4++) {
                    a(this.eO.fe[aVar.eR[i3]], aVar.eT[i3] * f, z);
                    i3 = aVar.eS[i3];
                }
                bVar.eY += bVar2.eY * f;
                if (z) {
                    bVar2.eX.f(bVar);
                }
                i = this.eU;
                i2 = 0;
            } else {
                i = this.eS[i];
                i2++;
            }
        }
    }

    void a(b bVar, b[] bVarArr) {
        int i = this.eU;
        int i2 = 0;
        while (i != -1 && i2 < this.eM) {
            h hVar = this.eO.fe[this.eR[i]];
            if (hVar.gh != -1) {
                float f = this.eT[i];
                a(hVar, true);
                b bVar2 = bVarArr[hVar.gh];
                if (!bVar2.fb) {
                    a aVar = bVar2.fa;
                    int i3 = aVar.eU;
                    for (int i4 = 0; i3 != -1 && i4 < aVar.eM; i4++) {
                        a(this.eO.fe[aVar.eR[i3]], aVar.eT[i3] * f, true);
                        i3 = aVar.eS[i3];
                    }
                }
                bVar.eY += bVar2.eY * f;
                bVar2.eX.f(bVar);
                i = this.eU;
                i2 = 0;
            } else {
                i = this.eS[i];
                i2++;
            }
        }
    }

    h a(boolean[] zArr, h hVar) {
        int i = this.eU;
        h hVar2 = null;
        float f = 0.0f;
        for (int i2 = 0; i != -1 && i2 < this.eM; i2++) {
            if (this.eT[i] < 0.0f) {
                h hVar3 = this.eO.fe[this.eR[i]];
                if ((zArr == null || !zArr[hVar3.id]) && hVar3 != hVar && (hVar3.gl == h.a.SLACK || hVar3.gl == h.a.ERROR)) {
                    float f2 = this.eT[i];
                    if (f2 < f) {
                        hVar2 = hVar3;
                        f = f2;
                    }
                }
            }
            i = this.eS[i];
        }
        return hVar2;
    }

    final h z(int i) {
        int i2 = this.eU;
        for (int i3 = 0; i2 != -1 && i3 < this.eM; i3++) {
            if (i3 == i) {
                return this.eO.fe[this.eR[i2]];
            }
            i2 = this.eS[i2];
        }
        return null;
    }

    final float A(int i) {
        int i2 = this.eU;
        for (int i3 = 0; i2 != -1 && i3 < this.eM; i3++) {
            if (i3 == i) {
                return this.eT[i2];
            }
            i2 = this.eS[i2];
        }
        return 0.0f;
    }

    public final float b(h hVar) {
        int i = this.eU;
        for (int i2 = 0; i != -1 && i2 < this.eM; i2++) {
            if (this.eR[i] == hVar.id) {
                return this.eT[i];
            }
            i = this.eS[i];
        }
        return 0.0f;
    }

    public String toString() {
        String str = "";
        int i = this.eU;
        for (int i2 = 0; i != -1 && i2 < this.eM; i2++) {
            str = ((str + " -> ") + this.eT[i] + " : ") + this.eO.fe[this.eR[i]];
            i = this.eS[i];
        }
        return str;
    }
}
