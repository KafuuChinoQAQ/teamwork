package android.support.constraint.a.a;

/* JADX INFO: loaded from: classes.dex */
public class k {
    static boolean[] jI = new boolean[3];

    static void a(g gVar, android.support.constraint.a.e eVar, f fVar) {
        if (gVar.hV[0] != f.a.WRAP_CONTENT && fVar.hV[0] == f.a.MATCH_PARENT) {
            int i = fVar.hL.gT;
            int width = gVar.getWidth() - fVar.hN.gT;
            fVar.hL.gY = eVar.m(fVar.hL);
            fVar.hN.gY = eVar.m(fVar.hN);
            eVar.d(fVar.hL.gY, i);
            eVar.d(fVar.hN.gY, width);
            fVar.hr = 2;
            fVar.i(i, width);
        }
        if (gVar.hV[1] == f.a.WRAP_CONTENT || fVar.hV[1] != f.a.MATCH_PARENT) {
            return;
        }
        int i2 = fVar.hM.gT;
        int height = gVar.getHeight() - fVar.hO.gT;
        fVar.hM.gY = eVar.m(fVar.hM);
        fVar.hO.gY = eVar.m(fVar.hO);
        eVar.d(fVar.hM.gY, i2);
        eVar.d(fVar.hO.gY, height);
        if (fVar.im > 0 || fVar.getVisibility() == 8) {
            fVar.hP.gY = eVar.m(fVar.hP);
            eVar.d(fVar.hP.gY, fVar.im + i2);
        }
        fVar.hs = 2;
        fVar.j(i2, height);
    }

    private static boolean e(f fVar, int i) {
        if (fVar.hV[i] != f.a.MATCH_CONSTRAINT) {
            return false;
        }
        if (fVar.hX != 0.0f) {
            return fVar.hV[i != 0 ? (char) 0 : (char) 1] == f.a.MATCH_CONSTRAINT ? false : false;
        }
        if (i == 0) {
            if (fVar.hv != 0 || fVar.hy != 0 || fVar.hz != 0) {
                return false;
            }
        } else if (fVar.hw != 0 || fVar.hB != 0 || fVar.hC != 0) {
            return false;
        }
        return true;
    }

    static void a(int i, f fVar) {
        fVar.bg();
        m mVarAW = fVar.hL.aW();
        m mVarAW2 = fVar.hM.aW();
        m mVarAW3 = fVar.hN.aW();
        m mVarAW4 = fVar.hO.aW();
        boolean z = (i & 8) == 8;
        boolean z2 = fVar.hV[0] == f.a.MATCH_CONSTRAINT && e(fVar, 0);
        if (mVarAW.type != 4 && mVarAW3.type != 4) {
            if (fVar.hV[0] == f.a.FIXED || (z2 && fVar.getVisibility() == 8)) {
                if (fVar.hL.gS == null && fVar.hN.gS == null) {
                    mVarAW.setType(1);
                    mVarAW3.setType(1);
                    if (z) {
                        mVarAW3.a(mVarAW, 1, fVar.bi());
                    } else {
                        mVarAW3.a(mVarAW, fVar.getWidth());
                    }
                } else if (fVar.hL.gS != null && fVar.hN.gS == null) {
                    mVarAW.setType(1);
                    mVarAW3.setType(1);
                    if (z) {
                        mVarAW3.a(mVarAW, 1, fVar.bi());
                    } else {
                        mVarAW3.a(mVarAW, fVar.getWidth());
                    }
                } else if (fVar.hL.gS == null && fVar.hN.gS != null) {
                    mVarAW.setType(1);
                    mVarAW3.setType(1);
                    mVarAW.a(mVarAW3, -fVar.getWidth());
                    if (z) {
                        mVarAW.a(mVarAW3, -1, fVar.bi());
                    } else {
                        mVarAW.a(mVarAW3, -fVar.getWidth());
                    }
                } else if (fVar.hL.gS != null && fVar.hN.gS != null) {
                    mVarAW.setType(2);
                    mVarAW3.setType(2);
                    if (z) {
                        fVar.bi().a(mVarAW);
                        fVar.bi().a(mVarAW3);
                        mVarAW.b(mVarAW3, -1, fVar.bi());
                        mVarAW3.b(mVarAW, 1, fVar.bi());
                    } else {
                        mVarAW.b(mVarAW3, -fVar.getWidth());
                        mVarAW3.b(mVarAW, fVar.getWidth());
                    }
                }
            } else if (z2) {
                int width = fVar.getWidth();
                mVarAW.setType(1);
                mVarAW3.setType(1);
                if (fVar.hL.gS == null && fVar.hN.gS == null) {
                    if (z) {
                        mVarAW3.a(mVarAW, 1, fVar.bi());
                    } else {
                        mVarAW3.a(mVarAW, width);
                    }
                } else if (fVar.hL.gS == null || fVar.hN.gS != null) {
                    if (fVar.hL.gS != null || fVar.hN.gS == null) {
                        if (fVar.hL.gS != null && fVar.hN.gS != null) {
                            if (z) {
                                fVar.bi().a(mVarAW);
                                fVar.bi().a(mVarAW3);
                            }
                            if (fVar.hX == 0.0f) {
                                mVarAW.setType(3);
                                mVarAW3.setType(3);
                                mVarAW.b(mVarAW3, 0.0f);
                                mVarAW3.b(mVarAW, 0.0f);
                            } else {
                                mVarAW.setType(2);
                                mVarAW3.setType(2);
                                mVarAW.b(mVarAW3, -width);
                                mVarAW3.b(mVarAW, width);
                                fVar.setWidth(width);
                            }
                        }
                    } else if (z) {
                        mVarAW.a(mVarAW3, -1, fVar.bi());
                    } else {
                        mVarAW.a(mVarAW3, -width);
                    }
                } else if (z) {
                    mVarAW3.a(mVarAW, 1, fVar.bi());
                } else {
                    mVarAW3.a(mVarAW, width);
                }
            }
        }
        boolean z3 = fVar.hV[1] == f.a.MATCH_CONSTRAINT && e(fVar, 1);
        if (mVarAW2.type == 4 || mVarAW4.type == 4) {
            return;
        }
        if (fVar.hV[1] != f.a.FIXED && (!z3 || fVar.getVisibility() != 8)) {
            if (z3) {
                int height = fVar.getHeight();
                mVarAW2.setType(1);
                mVarAW4.setType(1);
                if (fVar.hM.gS == null && fVar.hO.gS == null) {
                    if (z) {
                        mVarAW4.a(mVarAW2, 1, fVar.bj());
                        return;
                    } else {
                        mVarAW4.a(mVarAW2, height);
                        return;
                    }
                }
                if (fVar.hM.gS != null && fVar.hO.gS == null) {
                    if (z) {
                        mVarAW4.a(mVarAW2, 1, fVar.bj());
                        return;
                    } else {
                        mVarAW4.a(mVarAW2, height);
                        return;
                    }
                }
                if (fVar.hM.gS == null && fVar.hO.gS != null) {
                    if (z) {
                        mVarAW2.a(mVarAW4, -1, fVar.bj());
                        return;
                    } else {
                        mVarAW2.a(mVarAW4, -height);
                        return;
                    }
                }
                if (fVar.hM.gS == null || fVar.hO.gS == null) {
                    return;
                }
                if (z) {
                    fVar.bj().a(mVarAW2);
                    fVar.bi().a(mVarAW4);
                }
                if (fVar.hX == 0.0f) {
                    mVarAW2.setType(3);
                    mVarAW4.setType(3);
                    mVarAW2.b(mVarAW4, 0.0f);
                    mVarAW4.b(mVarAW2, 0.0f);
                    return;
                }
                mVarAW2.setType(2);
                mVarAW4.setType(2);
                mVarAW2.b(mVarAW4, -height);
                mVarAW4.b(mVarAW2, height);
                fVar.setHeight(height);
                if (fVar.im > 0) {
                    fVar.hP.aW().a(1, mVarAW2, fVar.im);
                    return;
                }
                return;
            }
            return;
        }
        if (fVar.hM.gS == null && fVar.hO.gS == null) {
            mVarAW2.setType(1);
            mVarAW4.setType(1);
            if (z) {
                mVarAW4.a(mVarAW2, 1, fVar.bj());
            } else {
                mVarAW4.a(mVarAW2, fVar.getHeight());
            }
            if (fVar.hP.gS != null) {
                fVar.hP.aW().setType(1);
                mVarAW2.a(1, fVar.hP.aW(), -fVar.im);
                return;
            }
            return;
        }
        if (fVar.hM.gS != null && fVar.hO.gS == null) {
            mVarAW2.setType(1);
            mVarAW4.setType(1);
            if (z) {
                mVarAW4.a(mVarAW2, 1, fVar.bj());
            } else {
                mVarAW4.a(mVarAW2, fVar.getHeight());
            }
            if (fVar.im > 0) {
                fVar.hP.aW().a(1, mVarAW2, fVar.im);
                return;
            }
            return;
        }
        if (fVar.hM.gS == null && fVar.hO.gS != null) {
            mVarAW2.setType(1);
            mVarAW4.setType(1);
            if (z) {
                mVarAW2.a(mVarAW4, -1, fVar.bj());
            } else {
                mVarAW2.a(mVarAW4, -fVar.getHeight());
            }
            if (fVar.im > 0) {
                fVar.hP.aW().a(1, mVarAW2, fVar.im);
                return;
            }
            return;
        }
        if (fVar.hM.gS == null || fVar.hO.gS == null) {
            return;
        }
        mVarAW2.setType(2);
        mVarAW4.setType(2);
        if (z) {
            mVarAW2.b(mVarAW4, -1, fVar.bj());
            mVarAW4.b(mVarAW2, 1, fVar.bj());
            fVar.bj().a(mVarAW2);
            fVar.bi().a(mVarAW4);
        } else {
            mVarAW2.b(mVarAW4, -fVar.getHeight());
            mVarAW4.b(mVarAW2, fVar.getHeight());
        }
        if (fVar.im > 0) {
            fVar.hP.aW().a(1, mVarAW2, fVar.im);
        }
    }

    static boolean b(g gVar, android.support.constraint.a.e eVar, int i, int i2, d dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        float fBa;
        float height;
        float height2;
        f fVar;
        boolean z4;
        f fVar2 = dVar.gy;
        f fVar3 = dVar.gA;
        f fVar4 = dVar.gz;
        f fVar5 = dVar.gB;
        f fVar6 = dVar.gC;
        float f = dVar.gI;
        f fVar7 = dVar.gD;
        f fVar8 = dVar.gE;
        f.a aVar = gVar.hV[i];
        f.a aVar2 = f.a.WRAP_CONTENT;
        if (i == 0) {
            z = fVar6.iG == 0;
            z2 = fVar6.iG == 1;
            z3 = fVar6.iG == 2;
        } else {
            z = fVar6.iH == 0;
            z2 = fVar6.iH == 1;
            z3 = fVar6.iH == 2;
        }
        f fVar9 = fVar2;
        int i3 = 0;
        boolean z5 = false;
        int i4 = 0;
        float height3 = 0.0f;
        float fBa2 = 0.0f;
        while (!z5) {
            if (fVar9.getVisibility() != 8) {
                i4++;
                if (i == 0) {
                    height3 += fVar9.getWidth();
                } else {
                    height3 += fVar9.getHeight();
                }
                if (fVar9 != fVar4) {
                    height3 += fVar9.hT[i2].ba();
                }
                if (fVar9 != fVar5) {
                    height3 += fVar9.hT[i2 + 1].ba();
                }
                fBa2 = fBa2 + fVar9.hT[i2].ba() + fVar9.hT[i2 + 1].ba();
            }
            e eVar2 = fVar9.hT[i2];
            if (fVar9.getVisibility() != 8 && fVar9.hV[i] == f.a.MATCH_CONSTRAINT) {
                i3++;
                if (i == 0) {
                    if (fVar9.hv != 0) {
                        return false;
                    }
                    z4 = false;
                    if (fVar9.hy != 0 || fVar9.hz != 0) {
                        return false;
                    }
                } else {
                    z4 = false;
                    if (fVar9.hw != 0 || fVar9.hB != 0 || fVar9.hC != 0) {
                        return false;
                    }
                }
                if (fVar9.hX != 0.0f) {
                    return z4;
                }
            }
            e eVar3 = fVar9.hT[i2 + 1].gS;
            if (eVar3 != null) {
                f fVar10 = eVar3.gQ;
                fVar = (fVar10.hT[i2].gS == null || fVar10.hT[i2].gS.gQ != fVar9) ? null : fVar10;
            } else {
                fVar = null;
            }
            if (fVar != null) {
                fVar9 = fVar;
            } else {
                z5 = true;
            }
        }
        m mVarAW = fVar2.hT[i2].aW();
        int i5 = i2 + 1;
        m mVarAW2 = fVar3.hT[i5].aW();
        if (mVarAW.jK == null || mVarAW2.jK == null || mVarAW.jK.state != 1 || mVarAW2.jK.state != 1) {
            return false;
        }
        if (i3 > 0 && i3 != i4) {
            return false;
        }
        if (z3 || z || z2) {
            fBa = fVar4 != null ? fVar4.hT[i2].ba() : 0.0f;
            if (fVar5 != null) {
                fBa += fVar5.hT[i5].ba();
            }
        } else {
            fBa = 0.0f;
        }
        float fBa3 = mVarAW.jK.jN;
        float f2 = mVarAW2.jK.jN;
        float f3 = fBa3 < f2 ? (f2 - fBa3) - height3 : (fBa3 - f2) - height3;
        if (i3 > 0 && i3 == i4) {
            if (fVar9.bl() != null && fVar9.bl().hV[i] == f.a.WRAP_CONTENT) {
                return false;
            }
            float f4 = (f3 + height3) - fBa2;
            f fVar11 = fVar2;
            while (fVar11 != null) {
                if (android.support.constraint.a.e.fu != null) {
                    android.support.constraint.a.e.fu.fX--;
                    android.support.constraint.a.e.fu.fO++;
                    android.support.constraint.a.e.fu.fU++;
                }
                f fVar12 = fVar11.iM[i];
                if (fVar12 != null || fVar11 == fVar3) {
                    float f5 = f4 / i3;
                    if (f > 0.0f) {
                        f5 = fVar11.iK[i] == -1.0f ? 0.0f : (fVar11.iK[i] * f4) / f;
                    }
                    if (fVar11.getVisibility() == 8) {
                        f5 = 0.0f;
                    }
                    float fBa4 = fBa3 + fVar11.hT[i2].ba();
                    fVar11.hT[i2].aW().a(mVarAW.jM, fBa4);
                    float f6 = fBa4 + f5;
                    fVar11.hT[i5].aW().a(mVarAW.jM, f6);
                    fVar11.hT[i2].aW().g(eVar);
                    fVar11.hT[i5].aW().g(eVar);
                    fBa3 = f6 + fVar11.hT[i5].ba();
                }
                fVar11 = fVar12;
            }
            return true;
        }
        if (f3 < 0.0f) {
            z3 = true;
            z = false;
            z2 = false;
        }
        if (z3) {
            f fVar13 = fVar2;
            float fE = fBa3 + ((f3 - fBa) * fVar13.E(i));
            while (fVar13 != null) {
                if (android.support.constraint.a.e.fu != null) {
                    android.support.constraint.a.e.fu.fX--;
                    android.support.constraint.a.e.fu.fO++;
                    android.support.constraint.a.e.fu.fU++;
                }
                f fVar14 = fVar13.iM[i];
                if (fVar14 != null || fVar13 == fVar3) {
                    if (i == 0) {
                        height2 = fVar13.getWidth();
                    } else {
                        height2 = fVar13.getHeight();
                    }
                    float fBa5 = fE + fVar13.hT[i2].ba();
                    fVar13.hT[i2].aW().a(mVarAW.jM, fBa5);
                    float f7 = fBa5 + height2;
                    fVar13.hT[i5].aW().a(mVarAW.jM, f7);
                    fVar13.hT[i2].aW().g(eVar);
                    fVar13.hT[i5].aW().g(eVar);
                    fE = f7 + fVar13.hT[i5].ba();
                }
                fVar13 = fVar14;
            }
            return true;
        }
        f fVar15 = fVar2;
        if (!z && !z2) {
            return true;
        }
        if (z || z2) {
            f3 -= fBa;
        }
        float f8 = f3 / (i4 + 1);
        if (z2) {
            f8 = i4 > 1 ? f3 / (i4 - 1) : f3 / 2.0f;
        }
        float fBa6 = fVar15.getVisibility() != 8 ? fBa3 + f8 : fBa3;
        if (z2 && i4 > 1) {
            fBa6 = fVar4.hT[i2].ba() + fBa3;
        }
        if (z && fVar4 != null) {
            fBa6 += fVar4.hT[i2].ba();
        }
        while (fVar15 != null) {
            if (android.support.constraint.a.e.fu != null) {
                android.support.constraint.a.e.fu.fX--;
                android.support.constraint.a.e.fu.fO++;
                android.support.constraint.a.e.fu.fU++;
            }
            f fVar16 = fVar15.iM[i];
            if (fVar16 != null || fVar15 == fVar3) {
                if (i == 0) {
                    height = fVar15.getWidth();
                } else {
                    height = fVar15.getHeight();
                }
                if (fVar15 != fVar4) {
                    fBa6 += fVar15.hT[i2].ba();
                }
                fVar15.hT[i2].aW().a(mVarAW.jM, fBa6);
                fVar15.hT[i5].aW().a(mVarAW.jM, fBa6 + height);
                fVar15.hT[i2].aW().g(eVar);
                fVar15.hT[i5].aW().g(eVar);
                fBa6 += height + fVar15.hT[i5].ba();
                if (fVar16 != null && fVar16.getVisibility() != 8) {
                    fBa6 += f8;
                }
            }
            fVar15 = fVar16;
        }
        return true;
    }

    static void b(f fVar, int i, int i2) {
        int i3 = i * 2;
        int i4 = i3 + 1;
        fVar.hT[i3].aW().jM = fVar.bl().hL.aW();
        fVar.hT[i3].aW().jN = i2;
        fVar.hT[i3].aW().state = 1;
        fVar.hT[i4].aW().jM = fVar.hT[i3].aW();
        fVar.hT[i4].aW().jN = fVar.D(i);
        fVar.hT[i4].aW().state = 1;
    }
}
