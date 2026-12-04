package com.umeng.commonsdk.proguard;

/* JADX INFO: loaded from: classes.dex */
public class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f4083a = Integer.MAX_VALUE;

    public static void a(int i) {
        f4083a = i;
    }

    public static void a(ai aiVar, byte b2) throws p {
        a(aiVar, b2, f4083a);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a(ai aiVar, byte b2, int i) throws p {
        if (i <= 0) {
            throw new p("Maximum skip depth exceeded");
        }
        int i2 = 0;
        switch (b2) {
            case 2:
                aiVar.t();
                return;
            case 3:
                aiVar.u();
                return;
            case 4:
                aiVar.y();
                return;
            case 5:
            case 7:
            case 9:
            default:
                return;
            case 6:
                aiVar.v();
                return;
            case 8:
                aiVar.w();
                return;
            case 10:
                aiVar.x();
                return;
            case 11:
                aiVar.A();
                return;
            case 12:
                aiVar.j();
                while (true) {
                    ad adVarL = aiVar.l();
                    if (adVarL.f4072b != 0) {
                        a(aiVar, adVarL.f4072b, i - 1);
                        aiVar.m();
                    } else {
                        aiVar.k();
                        return;
                    }
                }
                break;
            case 13:
                af afVarN = aiVar.n();
                while (i2 < afVarN.c) {
                    int i3 = i - 1;
                    a(aiVar, afVarN.f4075a, i3);
                    a(aiVar, afVarN.f4076b, i3);
                    i2++;
                }
                aiVar.o();
                return;
            case 14:
                am amVarR = aiVar.r();
                while (i2 < amVarR.f4085b) {
                    a(aiVar, amVarR.f4084a, i - 1);
                    i2++;
                }
                aiVar.s();
                return;
            case 15:
                ae aeVarP = aiVar.p();
                while (i2 < aeVarP.f4074b) {
                    a(aiVar, aeVarP.f4073a, i - 1);
                    i2++;
                }
                aiVar.q();
                return;
        }
    }

    public static ak a(byte[] bArr, ak akVar) {
        if (bArr[0] > 16) {
            return new ac.a();
        }
        return (bArr.length <= 1 || (bArr[1] & 128) == 0) ? akVar : new ac.a();
    }
}
