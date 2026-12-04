package com.umeng.commonsdk.proguard;

import com.coloros.mcssdk.mode.Message;

/* JADX INFO: loaded from: classes.dex */
public class i extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f4110a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f4111b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;
    public static final int f = 5;
    public static final int g = 6;
    public static final int h = 7;
    private static final an j = new an("TApplicationException");
    private static final ad k = new ad(Message.MESSAGE, (byte) 11, 1);
    private static final ad l = new ad("type", (byte) 8, 2);
    private static final long m = 1;
    protected int i;

    public i() {
        this.i = 0;
    }

    public i(int i) {
        this.i = 0;
        this.i = i;
    }

    public i(int i, String str) {
        super(str);
        this.i = 0;
        this.i = i;
    }

    public i(String str) {
        super(str);
        this.i = 0;
    }

    public int a() {
        return this.i;
    }

    public static i a(ai aiVar) throws p {
        aiVar.j();
        String strZ = null;
        int iW = 0;
        while (true) {
            ad adVarL = aiVar.l();
            if (adVarL.f4072b != 0) {
                switch (adVarL.c) {
                    case 1:
                        if (adVarL.f4072b == 11) {
                            strZ = aiVar.z();
                        } else {
                            al.a(aiVar, adVarL.f4072b);
                        }
                        break;
                    case 2:
                        if (adVarL.f4072b == 8) {
                            iW = aiVar.w();
                        } else {
                            al.a(aiVar, adVarL.f4072b);
                        }
                        break;
                    default:
                        al.a(aiVar, adVarL.f4072b);
                        break;
                }
                aiVar.m();
            } else {
                aiVar.k();
                return new i(iW, strZ);
            }
        }
    }

    public void b(ai aiVar) throws p {
        aiVar.a(j);
        if (getMessage() != null) {
            aiVar.a(k);
            aiVar.a(getMessage());
            aiVar.c();
        }
        aiVar.a(l);
        aiVar.a(this.i);
        aiVar.c();
        aiVar.d();
        aiVar.b();
    }
}
