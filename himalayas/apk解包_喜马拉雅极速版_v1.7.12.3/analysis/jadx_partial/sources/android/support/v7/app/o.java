package android.support.v7.app;

/* JADX INFO: loaded from: classes.dex */
class o {
    private static o WV;
    public long WW;
    public long WX;
    public int state;

    o() {
    }

    static o jJ() {
        if (WV == null) {
            WV = new o();
        }
        return WV;
    }

    public void a(long j, double d, double d2) {
        float f = (j - 946728000000L) / 8.64E7f;
        float f2 = (0.01720197f * f) + 6.24006f;
        double d3 = f2;
        double dSin = Math.sin(d3) * 0.03341960161924362d;
        Double.isNaN(d3);
        double dSin2 = dSin + d3 + (Math.sin(2.0f * f2) * 3.4906598739326E-4d) + (Math.sin(f2 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double d4 = (-d2) / 360.0d;
        double d5 = f - 9.0E-4f;
        Double.isNaN(d5);
        double dRound = Math.round(d5 - d4) + 9.0E-4f;
        Double.isNaN(dRound);
        double dSin3 = dRound + d4 + (Math.sin(d3) * 0.0053d) + (Math.sin(2.0d * dSin2) * (-0.0069d));
        double dAsin = Math.asin(Math.sin(dSin2) * Math.sin(0.4092797040939331d));
        double d6 = 0.01745329238474369d * d;
        double dSin4 = (Math.sin(-0.10471975803375244d) - (Math.sin(d6) * Math.sin(dAsin))) / (Math.cos(d6) * Math.cos(dAsin));
        if (dSin4 >= 1.0d) {
            this.state = 1;
            this.WW = -1L;
            this.WX = -1L;
            return;
        }
        if (dSin4 <= -1.0d) {
            this.state = 0;
            this.WW = -1L;
            this.WX = -1L;
            return;
        }
        double dAcos = (float) (Math.acos(dSin4) / 6.283185307179586d);
        Double.isNaN(dAcos);
        this.WW = Math.round((dSin3 + dAcos) * 8.64E7d) + 946728000000L;
        Double.isNaN(dAcos);
        this.WX = Math.round((dSin3 - dAcos) * 8.64E7d) + 946728000000L;
        if (this.WX < j && this.WW > j) {
            this.state = 0;
        } else {
            this.state = 1;
        }
    }
}
