package android.support.constraint.a;

/* JADX INFO: loaded from: classes.dex */
public class b implements e.a {
    public final a fa;
    h eX = null;
    float eY = 0.0f;
    boolean eZ = false;
    boolean fb = false;

    public b(c cVar) {
        this.fa = new a(this, cVar);
    }

    boolean aB() {
        h hVar = this.eX;
        return hVar != null && (hVar.gl == h.a.UNRESTRICTED || this.eY >= 0.0f);
    }

    public String toString() {
        return aC();
    }

    String aC() {
        boolean z;
        String str = (this.eX == null ? "" + com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT : "" + this.eX) + " = ";
        if (this.eY != 0.0f) {
            str = str + this.eY;
            z = true;
        } else {
            z = false;
        }
        int i = this.fa.eM;
        for (int i2 = 0; i2 < i; i2++) {
            h hVarZ = this.fa.z(i2);
            if (hVarZ != null) {
                float fA = this.fa.A(i2);
                if (fA != 0.0f) {
                    String string = hVarZ.toString();
                    if (z) {
                        if (fA > 0.0f) {
                            str = str + " + ";
                        } else {
                            str = str + " - ";
                            fA *= -1.0f;
                        }
                    } else if (fA < 0.0f) {
                        str = str + "- ";
                        fA *= -1.0f;
                    }
                    str = fA == 1.0f ? str + string : str + fA + " " + string;
                    z = true;
                }
            }
        }
        if (z) {
            return str;
        }
        return str + "0.0";
    }

    public void reset() {
        this.eX = null;
        this.fa.clear();
        this.eY = 0.0f;
        this.fb = false;
    }

    boolean c(h hVar) {
        return this.fa.a(hVar);
    }

    b a(h hVar, int i) {
        this.eX = hVar;
        float f = i;
        hVar.gj = f;
        this.eY = f;
        this.fb = true;
        return this;
    }

    public b b(h hVar, int i) {
        if (i < 0) {
            this.eY = i * (-1);
            this.fa.a(hVar, 1.0f);
        } else {
            this.eY = i;
            this.fa.a(hVar, -1.0f);
        }
        return this;
    }

    public b a(h hVar, h hVar2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.eY = i;
        }
        if (!z) {
            this.fa.a(hVar, -1.0f);
            this.fa.a(hVar2, 1.0f);
        } else {
            this.fa.a(hVar, 1.0f);
            this.fa.a(hVar2, -1.0f);
        }
        return this;
    }

    b c(h hVar, int i) {
        this.fa.a(hVar, i);
        return this;
    }

    public b a(h hVar, h hVar2, h hVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.eY = i;
        }
        if (!z) {
            this.fa.a(hVar, -1.0f);
            this.fa.a(hVar2, 1.0f);
            this.fa.a(hVar3, 1.0f);
        } else {
            this.fa.a(hVar, 1.0f);
            this.fa.a(hVar2, -1.0f);
            this.fa.a(hVar3, -1.0f);
        }
        return this;
    }

    public b b(h hVar, h hVar2, h hVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.eY = i;
        }
        if (!z) {
            this.fa.a(hVar, -1.0f);
            this.fa.a(hVar2, 1.0f);
            this.fa.a(hVar3, -1.0f);
        } else {
            this.fa.a(hVar, 1.0f);
            this.fa.a(hVar2, -1.0f);
            this.fa.a(hVar3, 1.0f);
        }
        return this;
    }

    public b a(float f, float f2, float f3, h hVar, h hVar2, h hVar3, h hVar4) {
        this.eY = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.fa.a(hVar, 1.0f);
            this.fa.a(hVar2, -1.0f);
            this.fa.a(hVar4, 1.0f);
            this.fa.a(hVar3, -1.0f);
        } else if (f == 0.0f) {
            this.fa.a(hVar, 1.0f);
            this.fa.a(hVar2, -1.0f);
        } else if (f3 == 0.0f) {
            this.fa.a(hVar3, 1.0f);
            this.fa.a(hVar4, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.fa.a(hVar, 1.0f);
            this.fa.a(hVar2, -1.0f);
            this.fa.a(hVar4, f4);
            this.fa.a(hVar3, -f4);
        }
        return this;
    }

    b a(h hVar, h hVar2, int i, float f, h hVar3, h hVar4, int i2) {
        if (hVar2 == hVar3) {
            this.fa.a(hVar, 1.0f);
            this.fa.a(hVar4, 1.0f);
            this.fa.a(hVar2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.fa.a(hVar, 1.0f);
            this.fa.a(hVar2, -1.0f);
            this.fa.a(hVar3, -1.0f);
            this.fa.a(hVar4, 1.0f);
            if (i > 0 || i2 > 0) {
                this.eY = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            this.fa.a(hVar, -1.0f);
            this.fa.a(hVar2, 1.0f);
            this.eY = i;
        } else if (f >= 1.0f) {
            this.fa.a(hVar3, -1.0f);
            this.fa.a(hVar4, 1.0f);
            this.eY = i2;
        } else {
            float f2 = 1.0f - f;
            this.fa.a(hVar, f2 * 1.0f);
            this.fa.a(hVar2, f2 * (-1.0f));
            this.fa.a(hVar3, (-1.0f) * f);
            this.fa.a(hVar4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                this.eY = ((-i) * f2) + (i2 * f);
            }
        }
        return this;
    }

    public b a(e eVar, int i) {
        this.fa.a(eVar.b(i, "ep"), 1.0f);
        this.fa.a(eVar.b(i, "em"), -1.0f);
        return this;
    }

    b a(h hVar, h hVar2, h hVar3, float f) {
        this.fa.a(hVar, -1.0f);
        this.fa.a(hVar2, 1.0f - f);
        this.fa.a(hVar3, f);
        return this;
    }

    public b a(h hVar, h hVar2, h hVar3, h hVar4, float f) {
        this.fa.a(hVar, -1.0f);
        this.fa.a(hVar2, 1.0f);
        this.fa.a(hVar3, f);
        this.fa.a(hVar4, -f);
        return this;
    }

    public b b(h hVar, h hVar2, h hVar3, h hVar4, float f) {
        this.fa.a(hVar3, 0.5f);
        this.fa.a(hVar4, 0.5f);
        this.fa.a(hVar, -0.5f);
        this.fa.a(hVar2, -0.5f);
        this.eY = -f;
        return this;
    }

    void aD() {
        float f = this.eY;
        if (f < 0.0f) {
            this.eY = f * (-1.0f);
            this.fa.aA();
        }
    }

    boolean b(e eVar) {
        boolean z;
        h hVarA = this.fa.a(eVar);
        if (hVarA == null) {
            z = true;
        } else {
            e(hVarA);
            z = false;
        }
        if (this.fa.eM == 0) {
            this.fb = true;
        }
        return z;
    }

    h d(h hVar) {
        return this.fa.a((boolean[]) null, hVar);
    }

    void e(h hVar) {
        h hVar2 = this.eX;
        if (hVar2 != null) {
            this.fa.a(hVar2, -1.0f);
            this.eX = null;
        }
        float fA = this.fa.a(hVar, true) * (-1.0f);
        this.eX = hVar;
        if (fA == 1.0f) {
            return;
        }
        this.eY /= fA;
        this.fa.c(fA);
    }

    public boolean isEmpty() {
        return this.eX == null && this.eY == 0.0f && this.fa.eM == 0;
    }

    @Override // android.support.constraint.a.e.a
    public h a(e eVar, boolean[] zArr) {
        return this.fa.a(zArr, (h) null);
    }

    @Override // android.support.constraint.a.e.a
    public void clear() {
        this.fa.clear();
        this.eX = null;
        this.eY = 0.0f;
    }

    @Override // android.support.constraint.a.e.a
    public void a(e.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.eX = null;
            this.fa.clear();
            for (int i = 0; i < bVar.fa.eM; i++) {
                this.fa.a(bVar.fa.z(i), bVar.fa.A(i), true);
            }
        }
    }

    @Override // android.support.constraint.a.e.a
    public void f(h hVar) {
        float f = 1.0f;
        if (hVar.gi != 1) {
            if (hVar.gi == 2) {
                f = 1000.0f;
            } else if (hVar.gi == 3) {
                f = 1000000.0f;
            } else if (hVar.gi == 4) {
                f = 1.0E9f;
            } else if (hVar.gi == 5) {
                f = 1.0E12f;
            }
        }
        this.fa.a(hVar, f);
    }

    @Override // android.support.constraint.a.e.a
    public h aE() {
        return this.eX;
    }
}
