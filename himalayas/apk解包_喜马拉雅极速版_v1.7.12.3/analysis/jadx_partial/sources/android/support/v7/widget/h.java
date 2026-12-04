package android.support.v7.widget;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class h implements al.a {
    final al afA;
    private int afB;
    private android.support.v4.f.k.a<b> afu;
    final ArrayList<b> afv;
    final ArrayList<b> afw;
    final a afx;
    Runnable afy;
    final boolean afz;

    interface a {
        void af(int i, int i2);

        void ag(int i, int i2);

        void ah(int i, int i2);

        void ai(int i, int i2);

        void c(int i, int i2, Object obj);

        RecyclerView.v dz(int i);

        void h(b bVar);

        void i(b bVar);
    }

    h(a aVar) {
        this(aVar, false);
    }

    h(a aVar, boolean z) {
        this.afu = new android.support.v4.f.k.b(30);
        this.afv = new ArrayList<>();
        this.afw = new ArrayList<>();
        this.afB = 0;
        this.afx = aVar;
        this.afz = z;
        this.afA = new al(this);
    }

    void reset() {
        m(this.afv);
        m(this.afw);
        this.afB = 0;
    }

    void mF() {
        this.afA.o(this.afv);
        int size = this.afv.size();
        for (int i = 0; i < size; i++) {
            b bVar = this.afv.get(i);
            int i2 = bVar.Bz;
            if (i2 == 4) {
                c(bVar);
            } else if (i2 != 8) {
                switch (i2) {
                    case 1:
                        e(bVar);
                        break;
                    case 2:
                        b(bVar);
                        break;
                }
            } else {
                a(bVar);
            }
            Runnable runnable = this.afy;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.afv.clear();
    }

    void mG() {
        int size = this.afw.size();
        for (int i = 0; i < size; i++) {
            this.afx.i(this.afw.get(i));
        }
        m(this.afw);
        this.afB = 0;
    }

    private void a(b bVar) {
        f(bVar);
    }

    private void b(b bVar) {
        boolean z;
        byte b2;
        int i = bVar.afC;
        int i2 = bVar.afC + bVar.itemCount;
        int i3 = bVar.afC;
        int i4 = 0;
        byte b3 = -1;
        while (i3 < i2) {
            if (this.afx.dz(i3) != null || dv(i3)) {
                if (b3 == 0) {
                    d(a(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b2 = 1;
            } else {
                if (b3 == 1) {
                    f(a(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b2 = 0;
            }
            if (z) {
                i3 -= i4;
                i2 -= i4;
                i4 = 1;
            } else {
                i4++;
            }
            i3++;
            b3 = b2;
        }
        if (i4 != bVar.itemCount) {
            g(bVar);
            bVar = a(2, i, i4, null);
        }
        if (b3 == 0) {
            d(bVar);
        } else {
            f(bVar);
        }
    }

    private void c(b bVar) {
        int i = bVar.afC;
        int i2 = bVar.afC + bVar.itemCount;
        int i3 = i;
        int i4 = 0;
        byte b2 = -1;
        for (int i5 = bVar.afC; i5 < i2; i5++) {
            if (this.afx.dz(i5) != null || dv(i5)) {
                if (b2 == 0) {
                    d(a(4, i3, i4, bVar.afD));
                    i3 = i5;
                    i4 = 0;
                }
                b2 = 1;
            } else {
                if (b2 == 1) {
                    f(a(4, i3, i4, bVar.afD));
                    i3 = i5;
                    i4 = 0;
                }
                b2 = 0;
            }
            i4++;
        }
        if (i4 != bVar.itemCount) {
            Object obj = bVar.afD;
            g(bVar);
            bVar = a(4, i3, i4, obj);
        }
        if (b2 == 0) {
            d(bVar);
        } else {
            f(bVar);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void d(b bVar) {
        int i;
        if (bVar.Bz == 1 || bVar.Bz == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iAb = ab(bVar.afC, bVar.Bz);
        int i2 = bVar.afC;
        int i3 = bVar.Bz;
        if (i3 == 2) {
            i = 0;
        } else {
            if (i3 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i = 1;
        }
        int i4 = iAb;
        int i5 = i2;
        int i6 = 1;
        for (int i7 = 1; i7 < bVar.itemCount; i7++) {
            int iAb2 = ab(bVar.afC + (i * i7), bVar.Bz);
            int i8 = bVar.Bz;
            boolean z = i8 != 2 ? i8 == 4 && iAb2 == i4 + 1 : iAb2 == i4;
            if (z) {
                i6++;
            } else {
                b bVarA = a(bVar.Bz, i4, i6, bVar.afD);
                a(bVarA, i5);
                g(bVarA);
                if (bVar.Bz == 4) {
                    i5 += i6;
                }
                i4 = iAb2;
                i6 = 1;
            }
        }
        Object obj = bVar.afD;
        g(bVar);
        if (i6 > 0) {
            b bVarA2 = a(bVar.Bz, i4, i6, obj);
            a(bVarA2, i5);
            g(bVarA2);
        }
    }

    void a(b bVar, int i) {
        this.afx.h(bVar);
        int i2 = bVar.Bz;
        if (i2 == 2) {
            this.afx.af(i, bVar.itemCount);
        } else {
            if (i2 == 4) {
                this.afx.c(i, bVar.itemCount, bVar.afD);
                return;
            }
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    private int ab(int i, int i2) {
        int i3;
        int i4;
        for (int size = this.afw.size() - 1; size >= 0; size--) {
            b bVar = this.afw.get(size);
            if (bVar.Bz == 8) {
                if (bVar.afC < bVar.itemCount) {
                    i3 = bVar.afC;
                    i4 = bVar.itemCount;
                } else {
                    i3 = bVar.itemCount;
                    i4 = bVar.afC;
                }
                if (i >= i3 && i <= i4) {
                    if (i3 == bVar.afC) {
                        if (i2 == 1) {
                            bVar.itemCount++;
                        } else if (i2 == 2) {
                            bVar.itemCount--;
                        }
                        i++;
                    } else {
                        if (i2 == 1) {
                            bVar.afC++;
                        } else if (i2 == 2) {
                            bVar.afC--;
                        }
                        i--;
                    }
                } else if (i < bVar.afC) {
                    if (i2 == 1) {
                        bVar.afC++;
                        bVar.itemCount++;
                    } else if (i2 == 2) {
                        bVar.afC--;
                        bVar.itemCount--;
                    }
                }
            } else if (bVar.afC <= i) {
                if (bVar.Bz == 1) {
                    i -= bVar.itemCount;
                } else if (bVar.Bz == 2) {
                    i += bVar.itemCount;
                }
            } else if (i2 == 1) {
                bVar.afC++;
            } else if (i2 == 2) {
                bVar.afC--;
            }
        }
        for (int size2 = this.afw.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.afw.get(size2);
            if (bVar2.Bz == 8) {
                if (bVar2.itemCount == bVar2.afC || bVar2.itemCount < 0) {
                    this.afw.remove(size2);
                    g(bVar2);
                }
            } else if (bVar2.itemCount <= 0) {
                this.afw.remove(size2);
                g(bVar2);
            }
        }
        return i;
    }

    private boolean dv(int i) {
        int size = this.afw.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.afw.get(i2);
            if (bVar.Bz == 8) {
                if (ac(bVar.itemCount, i2 + 1) == i) {
                    return true;
                }
            } else if (bVar.Bz == 1) {
                int i3 = bVar.afC + bVar.itemCount;
                for (int i4 = bVar.afC; i4 < i3; i4++) {
                    if (ac(i4, i2 + 1) == i) {
                        return true;
                    }
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void e(b bVar) {
        f(bVar);
    }

    private void f(b bVar) {
        this.afw.add(bVar);
        int i = bVar.Bz;
        if (i == 4) {
            this.afx.c(bVar.afC, bVar.itemCount, bVar.afD);
            return;
        }
        if (i != 8) {
            switch (i) {
                case 1:
                    this.afx.ah(bVar.afC, bVar.itemCount);
                    return;
                case 2:
                    this.afx.ag(bVar.afC, bVar.itemCount);
                    return;
                default:
                    throw new IllegalArgumentException("Unknown update op type for " + bVar);
            }
        }
        this.afx.ai(bVar.afC, bVar.itemCount);
    }

    boolean mH() {
        return this.afv.size() > 0;
    }

    boolean dw(int i) {
        return (i & this.afB) != 0;
    }

    int dx(int i) {
        return ac(i, 0);
    }

    int ac(int i, int i2) {
        int size = this.afw.size();
        while (i2 < size) {
            b bVar = this.afw.get(i2);
            if (bVar.Bz == 8) {
                if (bVar.afC == i) {
                    i = bVar.itemCount;
                } else {
                    if (bVar.afC < i) {
                        i--;
                    }
                    if (bVar.itemCount <= i) {
                        i++;
                    }
                }
            } else if (bVar.afC > i) {
                continue;
            } else if (bVar.Bz == 2) {
                if (i < bVar.afC + bVar.itemCount) {
                    return -1;
                }
                i -= bVar.itemCount;
            } else if (bVar.Bz == 1) {
                i += bVar.itemCount;
            }
            i2++;
        }
        return i;
    }

    boolean b(int i, int i2, Object obj) {
        if (i2 < 1) {
            return false;
        }
        this.afv.add(a(4, i, i2, obj));
        this.afB |= 4;
        return this.afv.size() == 1;
    }

    boolean ad(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.afv.add(a(1, i, i2, null));
        this.afB |= 1;
        return this.afv.size() == 1;
    }

    boolean ae(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.afv.add(a(2, i, i2, null));
        this.afB |= 2;
        return this.afv.size() == 1;
    }

    boolean o(int i, int i2, int i3) {
        if (i == i2) {
            return false;
        }
        if (i3 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.afv.add(a(8, i, i2, null));
        this.afB |= 8;
        return this.afv.size() == 1;
    }

    void mI() {
        mG();
        int size = this.afv.size();
        for (int i = 0; i < size; i++) {
            b bVar = this.afv.get(i);
            int i2 = bVar.Bz;
            if (i2 == 4) {
                this.afx.i(bVar);
                this.afx.c(bVar.afC, bVar.itemCount, bVar.afD);
            } else if (i2 != 8) {
                switch (i2) {
                    case 1:
                        this.afx.i(bVar);
                        this.afx.ah(bVar.afC, bVar.itemCount);
                        break;
                    case 2:
                        this.afx.i(bVar);
                        this.afx.af(bVar.afC, bVar.itemCount);
                        break;
                }
            } else {
                this.afx.i(bVar);
                this.afx.ai(bVar.afC, bVar.itemCount);
            }
            Runnable runnable = this.afy;
            if (runnable != null) {
                runnable.run();
            }
        }
        m(this.afv);
        this.afB = 0;
    }

    public int dy(int i) {
        int size = this.afv.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.afv.get(i2);
            int i3 = bVar.Bz;
            if (i3 != 8) {
                switch (i3) {
                    case 1:
                        if (bVar.afC <= i) {
                            i += bVar.itemCount;
                        }
                        break;
                    case 2:
                        if (bVar.afC > i) {
                            continue;
                        } else {
                            if (bVar.afC + bVar.itemCount > i) {
                                return -1;
                            }
                            i -= bVar.itemCount;
                        }
                        break;
                }
            } else if (bVar.afC == i) {
                i = bVar.itemCount;
            } else {
                if (bVar.afC < i) {
                    i--;
                }
                if (bVar.itemCount <= i) {
                    i++;
                }
            }
        }
        return i;
    }

    boolean mJ() {
        return (this.afw.isEmpty() || this.afv.isEmpty()) ? false : true;
    }

    static class b {
        int Bz;
        int afC;
        Object afD;
        int itemCount;

        b(int i, int i2, int i3, Object obj) {
            this.Bz = i;
            this.afC = i2;
            this.itemCount = i3;
            this.afD = obj;
        }

        String mK() {
            int i = this.Bz;
            if (i == 4) {
                return "up";
            }
            if (i == 8) {
                return "mv";
            }
            switch (i) {
                case 1:
                    return "add";
                case 2:
                    return "rm";
                default:
                    return "??";
            }
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + mK() + ",s:" + this.afC + "c:" + this.itemCount + ",p:" + this.afD + "]";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            int i = this.Bz;
            if (i != bVar.Bz) {
                return false;
            }
            if (i == 8 && Math.abs(this.itemCount - this.afC) == 1 && this.itemCount == bVar.afC && this.afC == bVar.itemCount) {
                return true;
            }
            if (this.itemCount != bVar.itemCount || this.afC != bVar.afC) {
                return false;
            }
            Object obj2 = this.afD;
            if (obj2 != null) {
                if (!obj2.equals(bVar.afD)) {
                    return false;
                }
            } else if (bVar.afD != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.Bz * 31) + this.afC) * 31) + this.itemCount;
        }
    }

    @Override // android.support.v7.widget.al.a
    public b a(int i, int i2, int i3, Object obj) {
        b bVarAP = this.afu.aP();
        if (bVarAP == null) {
            return new b(i, i2, i3, obj);
        }
        bVarAP.Bz = i;
        bVarAP.afC = i2;
        bVarAP.itemCount = i3;
        bVarAP.afD = obj;
        return bVarAP;
    }

    @Override // android.support.v7.widget.al.a
    public void g(b bVar) {
        if (this.afz) {
            return;
        }
        bVar.afD = null;
        this.afu.o(bVar);
    }

    void m(List<b> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            g(list.get(i));
        }
        list.clear();
    }
}
