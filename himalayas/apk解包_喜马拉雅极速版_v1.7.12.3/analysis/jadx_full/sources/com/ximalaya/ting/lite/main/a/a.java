package com.ximalaya.ting.lite.main.a;

import android.content.Context;
import com.ximalaya.ting.android.framework.g.b;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static a dkI;
    public final int dkJ;
    public final int dkK;
    public final int dkL;
    public final int dkM;
    public final int dkN;
    public final int dkO;
    public final int dkP;
    public final int dkQ;
    public final int dkR;
    public final int dkS;
    public final int dkT;
    public final int dkU;

    private a(Context context) {
        this.dkJ = b.d(context, 1.0f);
        int i = this.dkJ;
        this.dkP = i * 3;
        this.dkK = i * 2;
        this.dkL = i * 4;
        this.dkM = i * 5;
        this.dkN = i * 7;
        this.dkO = i * 8;
        this.dkQ = i * 10;
        this.dkR = i * 13;
        this.dkS = i * 15;
        this.dkT = i * 17;
        this.dkU = i * 20;
    }

    public static a fR(Context context) {
        if (dkI == null) {
            synchronized (a.class) {
                if (dkI == null) {
                    dkI = new a(context);
                }
            }
        }
        return dkI;
    }
}
