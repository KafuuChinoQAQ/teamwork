package com.xiaomi.push;

/* JADX INFO: loaded from: classes.dex */
public class jf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f4815a = Integer.MAX_VALUE;

    public static void a(jc jcVar, byte b2) {
        a(jcVar, b2, f4815a);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a(jc jcVar, byte b2, int i) throws iw {
        if (i <= 0) {
            throw new iw("Maximum skip depth exceeded");
        }
        int i2 = 0;
        switch (b2) {
            case 2:
                jcVar.mo505a();
                return;
            case 3:
                jcVar.a();
                return;
            case 4:
                jcVar.mo492a();
                return;
            case 5:
            case 7:
            case 9:
            default:
                return;
            case 6:
                jcVar.mo502a();
                return;
            case 8:
                jcVar.mo493a();
                return;
            case 10:
                jcVar.mo494a();
                return;
            case 11:
                jcVar.mo501a();
                return;
            case 12:
                jcVar.mo499a();
                while (true) {
                    iz izVarMo495a = jcVar.mo495a();
                    if (izVarMo495a.f4806a == 0) {
                        jcVar.f();
                        return;
                    } else {
                        a(jcVar, izVarMo495a.f4806a, i - 1);
                        jcVar.g();
                    }
                }
                break;
            case 13:
                jb jbVarMo497a = jcVar.mo497a();
                while (i2 < jbVarMo497a.f814a) {
                    int i3 = i - 1;
                    a(jcVar, jbVarMo497a.f4811a, i3);
                    a(jcVar, jbVarMo497a.f4812b, i3);
                    i2++;
                }
                jcVar.h();
                return;
            case 14:
                jg jgVarMo498a = jcVar.mo498a();
                while (i2 < jgVarMo498a.f815a) {
                    a(jcVar, jgVarMo498a.f4816a, i - 1);
                    i2++;
                }
                jcVar.j();
                return;
            case 15:
                ja jaVarMo496a = jcVar.mo496a();
                while (i2 < jaVarMo496a.f813a) {
                    a(jcVar, jaVarMo496a.f4810a, i - 1);
                    i2++;
                }
                jcVar.i();
                return;
        }
    }
}
