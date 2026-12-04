package android.support.v7.g;

import android.support.v7.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static final Comparator<e> YS = new Comparator<e>() { // from class: android.support.v7.g.c.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(e eVar, e eVar2) {
            int i = eVar.x - eVar2.x;
            return i == 0 ? eVar.y - eVar2.y : i;
        }
    };

    public static abstract class a {
        public abstract boolean V(int i, int i2);

        public abstract boolean W(int i, int i2);

        public Object X(int i, int i2) {
            return null;
        }

        public abstract int kB();

        public abstract int kC();
    }

    public static b a(a aVar, boolean z) {
        int iKB = aVar.kB();
        int iKC = aVar.kC();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new d(0, iKB, 0, iKC));
        int iAbs = Math.abs(iKB - iKC) + iKB + iKC;
        int i = iAbs * 2;
        int[] iArr = new int[i];
        int[] iArr2 = new int[i];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            d dVar = (d) arrayList2.remove(arrayList2.size() - 1);
            e eVarA = a(aVar, dVar.Zd, dVar.Ze, dVar.Zf, dVar.Zg, iArr, iArr2, iAbs);
            if (eVarA != null) {
                if (eVarA.size > 0) {
                    arrayList.add(eVarA);
                }
                eVarA.x += dVar.Zd;
                eVarA.y += dVar.Zf;
                d dVar2 = arrayList3.isEmpty() ? new d() : (d) arrayList3.remove(arrayList3.size() - 1);
                dVar2.Zd = dVar.Zd;
                dVar2.Zf = dVar.Zf;
                if (eVarA.Zh) {
                    dVar2.Ze = eVarA.x;
                    dVar2.Zg = eVarA.y;
                } else if (eVarA.Zc) {
                    dVar2.Ze = eVarA.x - 1;
                    dVar2.Zg = eVarA.y;
                } else {
                    dVar2.Ze = eVarA.x;
                    dVar2.Zg = eVarA.y - 1;
                }
                arrayList2.add(dVar2);
                if (eVarA.Zh) {
                    if (eVarA.Zc) {
                        dVar.Zd = eVarA.x + eVarA.size + 1;
                        dVar.Zf = eVarA.y + eVarA.size;
                    } else {
                        dVar.Zd = eVarA.x + eVarA.size;
                        dVar.Zf = eVarA.y + eVarA.size + 1;
                    }
                } else {
                    dVar.Zd = eVarA.x + eVarA.size;
                    dVar.Zf = eVarA.y + eVarA.size;
                }
                arrayList2.add(dVar);
            } else {
                arrayList3.add(dVar);
            }
        }
        Collections.sort(arrayList, YS);
        return new b(aVar, arrayList, iArr, iArr2, z);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:54:0x00d1
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    private static android.support.v7.g.c.e a(android.support.v7.g.c.a r19, int r20, int r21, int r22, int r23, int[] r24, int[] r25, int r26) {
        /*
            Method dump skipped, instruction units count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v7.g.c.a(android.support.v7.g.c$a, int, int, int, int, int[], int[], int):android.support.v7.g.c$e");
    }

    static class e {
        boolean Zc;
        boolean Zh;
        int size;
        int x;
        int y;

        e() {
        }
    }

    static class d {
        int Zd;
        int Ze;
        int Zf;
        int Zg;

        public d() {
        }

        public d(int i, int i2, int i3, int i4) {
            this.Zd = i;
            this.Ze = i2;
            this.Zf = i3;
            this.Zg = i4;
        }
    }

    public static class b {
        private final List<e> YT;
        private final int[] YU;
        private final int[] YV;
        private final a YW;
        private final int YX;
        private final int YY;
        private final boolean YZ;

        b(a aVar, List<e> list, int[] iArr, int[] iArr2, boolean z) {
            this.YT = list;
            this.YU = iArr;
            this.YV = iArr2;
            Arrays.fill(this.YU, 0);
            Arrays.fill(this.YV, 0);
            this.YW = aVar;
            this.YX = aVar.kB();
            this.YY = aVar.kC();
            this.YZ = z;
            kD();
            kE();
        }

        private void kD() {
            e eVar = this.YT.isEmpty() ? null : this.YT.get(0);
            if (eVar != null && eVar.x == 0 && eVar.y == 0) {
                return;
            }
            e eVar2 = new e();
            eVar2.x = 0;
            eVar2.y = 0;
            eVar2.Zc = false;
            eVar2.size = 0;
            eVar2.Zh = false;
            this.YT.add(0, eVar2);
        }

        private void kE() {
            int i = this.YX;
            int i2 = this.YY;
            for (int size = this.YT.size() - 1; size >= 0; size--) {
                e eVar = this.YT.get(size);
                int i3 = eVar.x + eVar.size;
                int i4 = eVar.y + eVar.size;
                if (this.YZ) {
                    while (i > i3) {
                        m(i, i2, size);
                        i--;
                    }
                    while (i2 > i4) {
                        n(i, i2, size);
                        i2--;
                    }
                }
                for (int i5 = 0; i5 < eVar.size; i5++) {
                    int i6 = eVar.x + i5;
                    int i7 = eVar.y + i5;
                    int i8 = this.YW.W(i6, i7) ? 1 : 2;
                    this.YU[i6] = (i7 << 5) | i8;
                    this.YV[i7] = (i6 << 5) | i8;
                }
                i = eVar.x;
                i2 = eVar.y;
            }
        }

        private void m(int i, int i2, int i3) {
            if (this.YU[i - 1] != 0) {
                return;
            }
            a(i, i2, i3, false);
        }

        private void n(int i, int i2, int i3) {
            if (this.YV[i2 - 1] != 0) {
                return;
            }
            a(i, i2, i3, true);
        }

        private boolean a(int i, int i2, int i3, boolean z) {
            int i4;
            int i5;
            int i6;
            if (z) {
                i2--;
                i4 = i;
                i5 = i2;
            } else {
                i4 = i - 1;
                i5 = i4;
            }
            while (i3 >= 0) {
                e eVar = this.YT.get(i3);
                int i7 = eVar.x + eVar.size;
                int i8 = eVar.y + eVar.size;
                if (z) {
                    for (int i9 = i4 - 1; i9 >= i7; i9--) {
                        if (this.YW.V(i9, i5)) {
                            i6 = this.YW.W(i9, i5) ? 8 : 4;
                            this.YV[i5] = (i9 << 5) | 16;
                            this.YU[i9] = (i5 << 5) | i6;
                            return true;
                        }
                    }
                } else {
                    for (int i10 = i2 - 1; i10 >= i8; i10--) {
                        if (this.YW.V(i5, i10)) {
                            i6 = this.YW.W(i5, i10) ? 8 : 4;
                            int i11 = i - 1;
                            this.YU[i11] = (i10 << 5) | 16;
                            this.YV[i10] = (i11 << 5) | i6;
                            return true;
                        }
                    }
                }
                i4 = eVar.x;
                i2 = eVar.y;
                i3--;
            }
            return false;
        }

        public void a(RecyclerView.a aVar) {
            a(new android.support.v7.g.a(aVar));
        }

        public void a(android.support.v7.g.d dVar) {
            android.support.v7.g.b bVar;
            if (dVar instanceof android.support.v7.g.b) {
                bVar = (android.support.v7.g.b) dVar;
            } else {
                bVar = new android.support.v7.g.b(dVar);
            }
            List<C0034c> arrayList = new ArrayList<>();
            int i = this.YX;
            int i2 = this.YY;
            for (int size = this.YT.size() - 1; size >= 0; size--) {
                e eVar = this.YT.get(size);
                int i3 = eVar.size;
                int i4 = eVar.x + i3;
                int i5 = eVar.y + i3;
                if (i4 < i) {
                    b(arrayList, bVar, i4, i - i4, i4);
                }
                if (i5 < i2) {
                    a(arrayList, bVar, i4, i2 - i5, i5);
                }
                for (int i6 = i3 - 1; i6 >= 0; i6--) {
                    if ((this.YU[eVar.x + i6] & 31) == 2) {
                        bVar.a(eVar.x + i6, 1, this.YW.X(eVar.x + i6, eVar.y + i6));
                    }
                }
                i = eVar.x;
                i2 = eVar.y;
            }
            bVar.kA();
        }

        private static C0034c a(List<C0034c> list, int i, boolean z) {
            int size = list.size() - 1;
            while (size >= 0) {
                C0034c c0034c = list.get(size);
                if (c0034c.Za == i && c0034c.Zc == z) {
                    list.remove(size);
                    while (size < list.size()) {
                        list.get(size).Zb += z ? 1 : -1;
                        size++;
                    }
                    return c0034c;
                }
                size--;
            }
            return null;
        }

        private void a(List<C0034c> list, android.support.v7.g.d dVar, int i, int i2, int i3) {
            if (!this.YZ) {
                dVar.S(i, i2);
                return;
            }
            for (int i4 = i2 - 1; i4 >= 0; i4--) {
                int i5 = i3 + i4;
                int i6 = this.YV[i5] & 31;
                if (i6 == 0) {
                    dVar.S(i, 1);
                    Iterator<C0034c> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().Zb++;
                    }
                } else if (i6 == 4 || i6 == 8) {
                    int i7 = this.YV[i5] >> 5;
                    dVar.U(a(list, i7, true).Zb, i);
                    if (i6 == 4) {
                        dVar.a(i, 1, this.YW.X(i7, i5));
                    }
                } else if (i6 == 16) {
                    list.add(new C0034c(i5, i, false));
                } else {
                    throw new IllegalStateException("unknown flag for pos " + i5 + " " + Long.toBinaryString(i6));
                }
            }
        }

        private void b(List<C0034c> list, android.support.v7.g.d dVar, int i, int i2, int i3) {
            if (!this.YZ) {
                dVar.T(i, i2);
                return;
            }
            for (int i4 = i2 - 1; i4 >= 0; i4--) {
                int i5 = i3 + i4;
                int i6 = this.YU[i5] & 31;
                if (i6 == 0) {
                    dVar.T(i + i4, 1);
                    Iterator<C0034c> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().Zb--;
                    }
                } else if (i6 == 4 || i6 == 8) {
                    int i7 = this.YU[i5] >> 5;
                    C0034c c0034cA = a(list, i7, false);
                    dVar.U(i + i4, c0034cA.Zb - 1);
                    if (i6 == 4) {
                        dVar.a(c0034cA.Zb - 1, 1, this.YW.X(i5, i7));
                    }
                } else if (i6 == 16) {
                    list.add(new C0034c(i5, i + i4, true));
                } else {
                    throw new IllegalStateException("unknown flag for pos " + i5 + " " + Long.toBinaryString(i6));
                }
            }
        }
    }

    /* JADX INFO: renamed from: android.support.v7.g.c$c, reason: collision with other inner class name */
    private static class C0034c {
        int Za;
        int Zb;
        boolean Zc;

        public C0034c(int i, int i2, boolean z) {
            this.Za = i;
            this.Zb = i2;
            this.Zc = z;
        }
    }
}
