package android.support.constraint.a.a;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class c {
    static void a(g gVar, android.support.constraint.a.e eVar, int i) {
        int i2;
        int i3;
        d[] dVarArr;
        if (i == 0) {
            int i4 = gVar.jb;
            dVarArr = gVar.je;
            i3 = i4;
            i2 = 0;
        } else {
            i2 = 2;
            i3 = gVar.jc;
            dVarArr = gVar.jd;
        }
        for (int i5 = 0; i5 < i3; i5++) {
            d dVar = dVarArr[i5];
            dVar.aV();
            if (gVar.N(4)) {
                if (!k.b(gVar, eVar, i, i2, dVar)) {
                    a(gVar, eVar, i, i2, dVar);
                }
            } else {
                a(gVar, eVar, i, i2, dVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0164  */
    static void a(g gVar, android.support.constraint.a.e eVar, int i, int i2, d dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        int i4;
        e eVar2;
        android.support.constraint.a.h hVar;
        android.support.constraint.a.h hVar2;
        e eVar3;
        android.support.constraint.a.h hVar3;
        android.support.constraint.a.h hVar4;
        android.support.constraint.a.h hVar5;
        float f;
        int size;
        float f2;
        int i5;
        int i6;
        f fVar = dVar.gy;
        f fVar2 = dVar.gA;
        f fVar3 = dVar.gz;
        f fVar4 = dVar.gB;
        f fVar5 = dVar.gC;
        float f3 = dVar.gI;
        f fVar6 = dVar.gD;
        f fVar7 = dVar.gE;
        boolean z5 = gVar.hV[i] == f.a.WRAP_CONTENT;
        if (i == 0) {
            z = fVar5.iG == 0;
            z2 = fVar5.iG == 1;
            z3 = fVar5.iG == 2;
            z4 = false;
        } else {
            z = fVar5.iH == 0;
            z2 = fVar5.iH == 1;
            z3 = fVar5.iH == 2;
            z4 = false;
        }
        while (true) {
            f fVar8 = null;
            if (z4) {
                break;
            }
            e eVar4 = fVar.hT[i2];
            int i7 = (z5 || z3) ? 1 : 4;
            int iBa = eVar4.ba();
            int iBa2 = (eVar4.gS == null || fVar == fVar) ? iBa : iBa + eVar4.gS.ba();
            if (!z3 || fVar == fVar || fVar == fVar3) {
                i5 = (z && z5) ? 4 : i7;
            } else {
                i5 = 6;
            }
            if (eVar4.gS != null) {
                if (fVar == fVar3) {
                    eVar.a(eVar4.gY, eVar4.gS.gY, iBa2, 5);
                } else {
                    eVar.a(eVar4.gY, eVar4.gS.gY, iBa2, 6);
                }
                eVar.c(eVar4.gY, eVar4.gS.gY, iBa2, i5);
            } else {
                fVar5 = fVar5;
                z = z;
            }
            if (z5) {
                if (fVar.getVisibility() == 8 || fVar.hV[i] != f.a.MATCH_CONSTRAINT) {
                    i6 = 0;
                } else {
                    i6 = 0;
                    eVar.a(fVar.hT[i2 + 1].gY, fVar.hT[i2].gY, 0, 5);
                }
                eVar.a(fVar.hT[i2].gY, gVar.hT[i2].gY, i6, 6);
            }
            e eVar5 = fVar.hT[i2 + 1].gS;
            if (eVar5 != null) {
                f fVar9 = eVar5.gQ;
                if (fVar9.hT[i2].gS != null && fVar9.hT[i2].gS.gQ == fVar) {
                    fVar8 = fVar9;
                }
            }
            if (fVar8 != null) {
                fVar = fVar8;
                z4 = z4;
            } else {
                z4 = true;
            }
            f3 = f3;
            z = z;
            fVar5 = fVar5;
        }
        f fVar10 = fVar5;
        float f4 = f3;
        boolean z6 = z;
        if (fVar4 != null) {
            int i8 = i2 + 1;
            if (fVar2.hT[i8].gS != null) {
                e eVar6 = fVar4.hT[i8];
                eVar.b(eVar6.gY, fVar2.hT[i8].gS.gY, -eVar6.ba(), 5);
            }
        }
        if (z5) {
            int i9 = i2 + 1;
            eVar.a(gVar.hT[i9].gY, fVar2.hT[i9].gY, fVar2.hT[i9].ba(), 6);
        }
        ArrayList<f> arrayList = dVar.gF;
        if (arrayList != null && (size = arrayList.size()) > 1) {
            float f5 = (!dVar.gL || dVar.gN) ? f4 : dVar.gH;
            float f6 = 0.0f;
            f fVar11 = null;
            int i10 = 0;
            float f7 = 0.0f;
            while (i10 < size) {
                f fVar12 = arrayList.get(i10);
                float f8 = fVar12.iK[i];
                if (f8 < f6) {
                    if (dVar.gN) {
                        eVar.c(fVar12.hT[i2 + 1].gY, fVar12.hT[i2].gY, 0, 4);
                    } else {
                        f8 = 1.0f;
                        f2 = 0.0f;
                    }
                    arrayList = arrayList;
                    size = size;
                    i10++;
                    size = size;
                    arrayList = arrayList;
                    f6 = 0.0f;
                } else {
                    f2 = 0.0f;
                }
                if (f8 == f2) {
                    eVar.c(fVar12.hT[i2 + 1].gY, fVar12.hT[i2].gY, 0, 6);
                    arrayList = arrayList;
                    size = size;
                } else {
                    if (fVar11 != null) {
                        android.support.constraint.a.h hVar6 = fVar11.hT[i2].gY;
                        int i11 = i2 + 1;
                        android.support.constraint.a.h hVar7 = fVar11.hT[i11].gY;
                        android.support.constraint.a.h hVar8 = fVar12.hT[i2].gY;
                        android.support.constraint.a.h hVar9 = fVar12.hT[i11].gY;
                        android.support.constraint.a.b bVarAI = eVar.aI();
                        bVarAI.a(f7, f5, f8, hVar6, hVar7, hVar8, hVar9);
                        eVar.c(bVarAI);
                    }
                    f7 = f8;
                    fVar11 = fVar12;
                }
                i10++;
                size = size;
                arrayList = arrayList;
                f6 = 0.0f;
            }
        }
        if (fVar3 != null && (fVar3 == fVar4 || z3)) {
            e eVar7 = fVar.hT[i2];
            int i12 = i2 + 1;
            e eVar8 = fVar2.hT[i12];
            android.support.constraint.a.h hVar10 = fVar.hT[i2].gS != null ? fVar.hT[i2].gS.gY : null;
            android.support.constraint.a.h hVar11 = fVar2.hT[i12].gS != null ? fVar2.hT[i12].gS.gY : null;
            if (fVar3 == fVar4) {
                eVar7 = fVar3.hT[i2];
                eVar8 = fVar3.hT[i12];
            }
            if (hVar10 != null && hVar11 != null) {
                if (i == 0) {
                    f = fVar10.it;
                } else {
                    f = fVar10.iu;
                }
                eVar.a(eVar7.gY, hVar10, eVar7.ba(), f, hVar11, eVar8.gY, eVar8.ba(), 5);
            }
        } else if (!z6 || fVar3 == null) {
            int i13 = 8;
            if (z2 && fVar3 != null) {
                boolean z7 = dVar.gH > 0 && dVar.gG == dVar.gH;
                f fVar13 = fVar3;
                f fVar14 = fVar13;
                while (fVar13 != null) {
                    f fVar15 = fVar13.iM[i];
                    while (fVar15 != null && fVar15.getVisibility() == i13) {
                        fVar15 = fVar15.iM[i];
                    }
                    if (fVar13 == fVar3 || fVar13 == fVar4 || fVar15 == null) {
                        fVar14 = fVar14;
                        i4 = 8;
                    } else {
                        f fVar16 = fVar15 == fVar4 ? null : fVar15;
                        e eVar9 = fVar13.hT[i2];
                        android.support.constraint.a.h hVar12 = eVar9.gY;
                        if (eVar9.gS != null) {
                            android.support.constraint.a.h hVar13 = eVar9.gS.gY;
                        }
                        int i14 = i2 + 1;
                        android.support.constraint.a.h hVar14 = fVar14.hT[i14].gY;
                        int iBa3 = eVar9.ba();
                        int iBa4 = fVar13.hT[i14].ba();
                        if (fVar16 != null) {
                            eVar2 = fVar16.hT[i2];
                            hVar = eVar2.gY;
                            hVar2 = eVar2.gS != null ? eVar2.gS.gY : null;
                        } else {
                            eVar2 = fVar13.hT[i14].gS;
                            hVar = eVar2 != null ? eVar2.gY : null;
                            hVar2 = fVar13.hT[i14].gY;
                        }
                        int iBa5 = eVar2 != null ? iBa4 + eVar2.ba() : iBa4;
                        int iBa6 = fVar14 != null ? iBa3 + fVar14.hT[i14].ba() : iBa3;
                        int i15 = z7 ? 6 : 4;
                        if (hVar12 == null || hVar14 == null || hVar == null || hVar2 == null) {
                            i4 = 8;
                        } else {
                            i4 = 8;
                            eVar.a(hVar12, hVar14, iBa6, 0.5f, hVar, hVar2, iBa5, i15);
                        }
                        fVar15 = fVar16;
                    }
                    if (fVar13.getVisibility() == i4) {
                        fVar13 = fVar14;
                    }
                    fVar14 = fVar13;
                    i13 = 8;
                    fVar13 = fVar15;
                }
                e eVar10 = fVar3.hT[i2];
                e eVar11 = fVar.hT[i2].gS;
                int i16 = i2 + 1;
                e eVar12 = fVar4.hT[i16];
                e eVar13 = fVar2.hT[i16].gS;
                if (eVar11 == null) {
                    i3 = 5;
                } else if (fVar3 != fVar4) {
                    i3 = 5;
                    eVar.c(eVar10.gY, eVar11.gY, eVar10.ba(), 5);
                } else {
                    i3 = 5;
                    if (eVar13 != null) {
                        eVar.a(eVar10.gY, eVar11.gY, eVar10.ba(), 0.5f, eVar12.gY, eVar13.gY, eVar12.ba(), 5);
                    }
                }
                if (eVar13 != null && fVar3 != fVar4) {
                    eVar.c(eVar12.gY, eVar13.gY, -eVar12.ba(), i3);
                }
            }
        } else {
            boolean z8 = dVar.gH > 0 && dVar.gG == dVar.gH;
            f fVar17 = fVar3;
            f fVar18 = fVar17;
            while (fVar17 != null) {
                f fVar19 = fVar17.iM[i];
                while (fVar19 != null && fVar19.getVisibility() == 8) {
                    fVar19 = fVar19.iM[i];
                }
                if (fVar19 != null || fVar17 == fVar4) {
                    e eVar14 = fVar17.hT[i2];
                    android.support.constraint.a.h hVar15 = eVar14.gY;
                    android.support.constraint.a.h hVar16 = eVar14.gS != null ? eVar14.gS.gY : null;
                    if (fVar18 != fVar17) {
                        hVar16 = fVar18.hT[i2 + 1].gY;
                    } else if (fVar17 == fVar3 && fVar18 == fVar17) {
                        hVar16 = fVar.hT[i2].gS != null ? fVar.hT[i2].gS.gY : null;
                    }
                    int iBa7 = eVar14.ba();
                    int i17 = i2 + 1;
                    int iBa8 = fVar17.hT[i17].ba();
                    if (fVar19 != null) {
                        eVar3 = fVar19.hT[i2];
                        hVar3 = eVar3.gY;
                        hVar4 = fVar17.hT[i17].gY;
                    } else {
                        eVar3 = fVar2.hT[i17].gS;
                        hVar3 = eVar3 != null ? eVar3.gY : null;
                        hVar4 = fVar17.hT[i17].gY;
                    }
                    if (eVar3 != null) {
                        iBa8 += eVar3.ba();
                    }
                    if (fVar18 != null) {
                        iBa7 += fVar18.hT[i17].ba();
                    }
                    if (hVar15 != null && hVar16 != null && hVar3 != null && hVar4 != null) {
                        eVar.a(hVar15, hVar16, fVar17 == fVar3 ? fVar3.hT[i2].ba() : iBa7, 0.5f, hVar3, hVar4, fVar17 == fVar4 ? fVar4.hT[i17].ba() : iBa8, z8 ? 6 : 4);
                    }
                }
                if (fVar17.getVisibility() != 8) {
                    fVar18 = fVar17;
                }
                fVar17 = fVar19;
            }
        }
        if ((z6 || z2) && fVar3 != null) {
            e eVar15 = fVar3.hT[i2];
            int i18 = i2 + 1;
            e eVar16 = fVar4.hT[i18];
            android.support.constraint.a.h hVar17 = eVar15.gS != null ? eVar15.gS.gY : null;
            android.support.constraint.a.h hVar18 = eVar16.gS != null ? eVar16.gS.gY : null;
            if (fVar2 != fVar4) {
                e eVar17 = fVar2.hT[i18];
                hVar5 = eVar17.gS != null ? eVar17.gS.gY : null;
            } else {
                hVar5 = hVar18;
            }
            if (fVar3 == fVar4) {
                eVar15 = fVar3.hT[i2];
                eVar16 = fVar3.hT[i18];
            }
            if (hVar17 == null || hVar5 == null) {
                return;
            }
            int iBa9 = eVar15.ba();
            if (fVar4 != null) {
                fVar2 = fVar4;
            }
            eVar.a(eVar15.gY, hVar17, iBa9, 0.5f, hVar5, eVar16.gY, fVar2.hT[i18].ba(), 5);
        }
    }
}
