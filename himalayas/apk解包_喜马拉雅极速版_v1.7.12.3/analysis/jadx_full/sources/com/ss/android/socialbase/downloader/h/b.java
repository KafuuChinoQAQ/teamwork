package com.ss.android.socialbase.downloader.h;

/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f3299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3300b;
    private double c = -1.0d;
    private int d;

    public b(double d) {
        this.f3299a = d;
        this.f3300b = d == 0.0d ? Integer.MAX_VALUE : (int) Math.ceil(1.0d / d);
    }

    public void a(double d) {
        double d2 = 1.0d - this.f3299a;
        int i = this.d;
        if (i > this.f3300b) {
            this.c = Math.exp((d2 * Math.log(this.c)) + (this.f3299a * Math.log(d)));
        } else if (i > 0) {
            double d3 = i;
            Double.isNaN(d3);
            double d4 = i;
            Double.isNaN(d4);
            double d5 = (d2 * d3) / (d4 + 1.0d);
            this.c = Math.exp((d5 * Math.log(this.c)) + ((1.0d - d5) * Math.log(d)));
        } else {
            this.c = d;
        }
        this.d++;
    }

    public double a() {
        return this.c;
    }
}
