package com.ximalaya.ting.android.host.hybrid.b;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static final b bSW = new b();
    private int bSX;

    public static b QI() {
        return bSW;
    }

    private b() {
        this.bSX = 0;
        double d = this.bSX;
        double dRandom = Math.random() * 10.0d;
        Double.isNaN(d);
        this.bSX = (int) (d + dRandom);
    }

    public void QJ() {
        double d = this.bSX;
        double dRandom = Math.random() * 10.0d;
        Double.isNaN(d);
        this.bSX = (int) (d + dRandom);
    }

    public int getCount() {
        return this.bSX;
    }
}
