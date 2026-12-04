package android.support.constraint.a.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static void a(g gVar) {
        if ((gVar.getOptimizationLevel() & 32) != 32) {
            b(gVar);
            return;
        }
        gVar.jl = true;
        gVar.jg = false;
        gVar.jh = false;
        gVar.ji = false;
        ArrayList<f> arrayList = gVar.jY;
        List<h> list = gVar.jf;
        boolean z = gVar.bz() == f.a.WRAP_CONTENT;
        boolean z2 = gVar.bA() == f.a.WRAP_CONTENT;
        boolean z3 = z || z2;
        list.clear();
        for (f fVar : arrayList) {
            fVar.hI = null;
            fVar.iF = false;
            fVar.aS();
        }
        for (f fVar2 : arrayList) {
            if (fVar2.hI == null && !a(fVar2, list, z3)) {
                b(gVar);
                gVar.jl = false;
                return;
            }
        }
        int iMax = 0;
        int iMax2 = 0;
        for (h hVar : list) {
            iMax = Math.max(iMax, a(hVar, 0));
            iMax2 = Math.max(iMax2, a(hVar, 1));
        }
        if (z) {
            gVar.a(f.a.FIXED);
            gVar.setWidth(iMax);
            gVar.jg = true;
            gVar.jh = true;
            gVar.jj = iMax;
        }
        if (z2) {
            gVar.b(f.a.FIXED);
            gVar.setHeight(iMax2);
            gVar.jg = true;
            gVar.ji = true;
            gVar.jk = iMax2;
        }
        a(list, 0, gVar.getWidth());
        a(list, 1, gVar.getHeight());
    }

    private static boolean a(f fVar, List<h> list, boolean z) {
        h hVar = new h(new ArrayList(), true);
        list.add(hVar);
        return a(fVar, hVar, list, z);
    }

    private static boolean a(f fVar, h hVar, List<h> list, boolean z) {
        if (fVar == null) {
            return true;
        }
        fVar.iE = false;
        g gVar = (g) fVar.bl();
        if (fVar.hI == null) {
            fVar.iD = true;
            hVar.jp.add(fVar);
            fVar.hI = hVar;
            if (fVar.hL.gS == null && fVar.hN.gS == null && fVar.hM.gS == null && fVar.hO.gS == null && fVar.hP.gS == null && fVar.hS.gS == null) {
                a(gVar, fVar, hVar);
                if (z) {
                    return false;
                }
            }
            if (fVar.hM.gS != null && fVar.hO.gS != null) {
                gVar.bA();
                f.a aVar = f.a.WRAP_CONTENT;
                if (z) {
                    a(gVar, fVar, hVar);
                    return false;
                }
                if (fVar.hM.gS.gQ != fVar.bl() || fVar.hO.gS.gQ != fVar.bl()) {
                    a(gVar, fVar, hVar);
                }
            }
            if (fVar.hL.gS != null && fVar.hN.gS != null) {
                gVar.bz();
                f.a aVar2 = f.a.WRAP_CONTENT;
                if (z) {
                    a(gVar, fVar, hVar);
                    return false;
                }
                if (fVar.hL.gS.gQ != fVar.bl() || fVar.hN.gS.gQ != fVar.bl()) {
                    a(gVar, fVar, hVar);
                }
            }
            if (((fVar.bz() == f.a.MATCH_CONSTRAINT) ^ (fVar.bA() == f.a.MATCH_CONSTRAINT)) && fVar.hX != 0.0f) {
                a(fVar);
            } else if (fVar.bz() == f.a.MATCH_CONSTRAINT || fVar.bA() == f.a.MATCH_CONSTRAINT) {
                a(gVar, fVar, hVar);
                if (z) {
                    return false;
                }
            }
            if (((fVar.hL.gS == null && fVar.hN.gS == null) || ((fVar.hL.gS != null && fVar.hL.gS.gQ == fVar.hW && fVar.hN.gS == null) || ((fVar.hN.gS != null && fVar.hN.gS.gQ == fVar.hW && fVar.hL.gS == null) || (fVar.hL.gS != null && fVar.hL.gS.gQ == fVar.hW && fVar.hN.gS != null && fVar.hN.gS.gQ == fVar.hW)))) && fVar.hS.gS == null && !(fVar instanceof i) && !(fVar instanceof j)) {
                hVar.jt.add(fVar);
            }
            if (((fVar.hM.gS == null && fVar.hO.gS == null) || ((fVar.hM.gS != null && fVar.hM.gS.gQ == fVar.hW && fVar.hO.gS == null) || ((fVar.hO.gS != null && fVar.hO.gS.gQ == fVar.hW && fVar.hM.gS == null) || (fVar.hM.gS != null && fVar.hM.gS.gQ == fVar.hW && fVar.hO.gS != null && fVar.hO.gS.gQ == fVar.hW)))) && fVar.hS.gS == null && fVar.hP.gS == null && !(fVar instanceof i) && !(fVar instanceof j)) {
                hVar.ju.add(fVar);
            }
            if (fVar instanceof j) {
                a(gVar, fVar, hVar);
                if (z) {
                    return false;
                }
                j jVar = (j) fVar;
                for (int i = 0; i < jVar.gG; i++) {
                    if (!a(jVar.jH[i], hVar, list, z)) {
                        return false;
                    }
                }
            }
            int length = fVar.hT.length;
            for (int i2 = 0; i2 < length; i2++) {
                e eVar = fVar.hT[i2];
                if (eVar.gS != null && eVar.gS.gQ != fVar.bl()) {
                    if (eVar.gR == e.c.CENTER) {
                        a(gVar, fVar, hVar);
                        if (z) {
                            return false;
                        }
                    } else {
                        a(eVar);
                    }
                    if (!a(eVar.gS.gQ, hVar, list, z)) {
                        return false;
                    }
                }
            }
            return true;
        }
        if (fVar.hI != hVar) {
            hVar.jp.addAll(fVar.hI.jp);
            hVar.jt.addAll(fVar.hI.jt);
            hVar.ju.addAll(fVar.hI.ju);
            if (!fVar.hI.jl) {
                hVar.jl = false;
            }
            list.remove(fVar.hI);
            Iterator<f> it = fVar.hI.jp.iterator();
            while (it.hasNext()) {
                it.next().hI = hVar;
            }
        }
        return true;
    }

    private static void a(g gVar, f fVar, h hVar) {
        hVar.jl = false;
        gVar.jl = false;
        fVar.iD = false;
    }

    private static int a(h hVar, int i) {
        int i2 = i * 2;
        List<f> listO = hVar.O(i);
        int size = listO.size();
        int iMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            f fVar = listO.get(i3);
            int i4 = i2 + 1;
            iMax = Math.max(iMax, a(fVar, i, fVar.hT[i4].gS == null || !(fVar.hT[i2].gS == null || fVar.hT[i4].gS == null), 0));
        }
        hVar.js[i] = iMax;
        return iMax;
    }

    private static int a(f fVar, int i, boolean z, int i2) {
        int height;
        int iBu;
        int i3;
        int i4;
        int i5;
        int i6;
        int width;
        int i7;
        int i8;
        int i9;
        f fVarBl;
        int iMax = 0;
        if (!fVar.iD) {
            return 0;
        }
        boolean z2 = fVar.hP.gS != null && i == 1;
        if (z) {
            height = fVar.bu();
            iBu = fVar.getHeight() - fVar.bu();
            i4 = i * 2;
            i3 = i4 + 1;
        } else {
            height = fVar.getHeight() - fVar.bu();
            iBu = fVar.bu();
            i3 = i * 2;
            i4 = i3 + 1;
        }
        if (fVar.hT[i3].gS == null || fVar.hT[i4].gS != null) {
            i5 = i3;
            i6 = 1;
        } else {
            i5 = i4;
            i4 = i3;
            i6 = -1;
        }
        int i10 = z2 ? i2 - height : i2;
        int iBa = (fVar.hT[i4].ba() * i6) + a(fVar, i);
        int i11 = i10 + iBa;
        int width2 = (i == 0 ? fVar.getWidth() : fVar.getHeight()) * i6;
        Iterator<o> it = fVar.hT[i4].aW().jU.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, a(((m) it.next()).jJ.gQ, i, z, i11));
        }
        int iMax2 = 0;
        for (Iterator<o> it2 = fVar.hT[i5].aW().jU.iterator(); it2.hasNext(); it2 = it2) {
            iMax2 = Math.max(iMax2, a(((m) it2.next()).jJ.gQ, i, z, width2 + i11));
        }
        if (z2) {
            iMax -= height;
            width = iMax2 + iBu;
            i7 = 1;
        } else {
            width = iMax2 + ((i == 0 ? fVar.getWidth() : fVar.getHeight()) * i6);
            i7 = 1;
        }
        if (i == i7) {
            Iterator<o> it3 = fVar.hP.aW().jU.iterator();
            int iMax3 = 0;
            while (it3.hasNext()) {
                Iterator<o> it4 = it3;
                m mVar = (m) it3.next();
                if (i6 == i7) {
                    iMax3 = Math.max(iMax3, a(mVar.jJ.gQ, i, z, height + i11));
                } else {
                    iMax3 = Math.max(iMax3, a(mVar.jJ.gQ, i, z, (iBu * i6) + i11));
                }
                it3 = it4;
                i5 = i5;
                i7 = 1;
            }
            i8 = i5;
            int i12 = iMax3;
            i9 = (fVar.hP.aW().jU.size() <= 0 || z2) ? i12 : i6 == 1 ? i12 + height : i12 - iBu;
        } else {
            i8 = i5;
            i9 = 0;
        }
        int iMax4 = iBa + Math.max(iMax, Math.max(width, i9));
        int i13 = i11 + width2;
        if (i6 == -1) {
            i11 = i13;
            i13 = i11;
        }
        if (z) {
            k.b(fVar, i, i11);
            fVar.b(i11, i13, i);
        } else {
            fVar.hI.d(fVar, i);
            fVar.k(i11, i);
        }
        if (fVar.L(i) == f.a.MATCH_CONSTRAINT && fVar.hX != 0.0f) {
            fVar.hI.d(fVar, i);
        }
        if (fVar.hT[i4].gS != null && fVar.hT[i8].gS != null && fVar.hT[i4].gS.gQ == (fVarBl = fVar.bl()) && fVar.hT[i8].gS.gQ == fVarBl) {
            fVar.hI.d(fVar, i);
        }
        return iMax4;
    }

    private static void a(e eVar) {
        m mVarAW = eVar.aW();
        if (eVar.gS == null || eVar.gS.gS == eVar) {
            return;
        }
        eVar.gS.aW().a(mVarAW);
    }

    private static void b(g gVar) {
        gVar.jf.clear();
        gVar.jf.add(0, new h(gVar.jY));
    }

    public static void a(List<h> list, int i, int i2) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            for (f fVar : list.get(i3).P(i)) {
                if (fVar.iD) {
                    a(fVar, i, i2);
                }
            }
        }
    }

    private static void a(f fVar, int i, int i2) {
        int i3 = i * 2;
        e eVar = fVar.hT[i3];
        e eVar2 = fVar.hT[i3 + 1];
        if ((eVar.gS == null || eVar2.gS == null) ? false : true) {
            k.b(fVar, i, a(fVar, i) + eVar.ba());
            return;
        }
        if (fVar.hX != 0.0f && fVar.L(i) == f.a.MATCH_CONSTRAINT) {
            int iA = a(fVar);
            int i4 = (int) fVar.hT[i3].aW().jN;
            eVar2.aW().jM = eVar.aW();
            eVar2.aW().jN = iA;
            eVar2.aW().state = 1;
            fVar.b(i4, i4 + iA, i);
            return;
        }
        int iH = i2 - fVar.H(i);
        int iD = iH - fVar.D(i);
        fVar.b(iD, iH, i);
        k.b(fVar, i, iD);
    }

    private static int a(f fVar, int i) {
        int i2 = i * 2;
        e eVar = fVar.hT[i2];
        e eVar2 = fVar.hT[i2 + 1];
        if (eVar.gS == null || eVar.gS.gQ != fVar.hW || eVar2.gS == null || eVar2.gS.gQ != fVar.hW) {
            return 0;
        }
        return (int) ((((fVar.hW.D(i) - eVar.ba()) - eVar2.ba()) - fVar.D(i)) * (i == 0 ? fVar.it : fVar.iu));
    }

    private static int a(f fVar) {
        int width;
        int height;
        if (fVar.bz() == f.a.MATCH_CONSTRAINT) {
            if (fVar.hY == 0) {
                height = (int) (fVar.getHeight() * fVar.hX);
            } else {
                height = (int) (fVar.getHeight() / fVar.hX);
            }
            fVar.setWidth(height);
            return height;
        }
        if (fVar.bA() != f.a.MATCH_CONSTRAINT) {
            return -1;
        }
        if (fVar.hY == 1) {
            width = (int) (fVar.getWidth() * fVar.hX);
        } else {
            width = (int) (fVar.getWidth() / fVar.hX);
        }
        fVar.setHeight(width);
        return width;
    }
}
