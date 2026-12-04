package com.airbnb.lottie.c;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private final PointF axh;
    private final PointF axi;
    private final PointF axj;

    public a() {
        this.axh = new PointF();
        this.axi = new PointF();
        this.axj = new PointF();
    }

    public a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.axh = pointF;
        this.axi = pointF2;
        this.axj = pointF3;
    }

    public void x(float f, float f2) {
        this.axh.set(f, f2);
    }

    public PointF sn() {
        return this.axh;
    }

    public void y(float f, float f2) {
        this.axi.set(f, f2);
    }

    public PointF so() {
        return this.axi;
    }

    public void z(float f, float f2) {
        this.axj.set(f, f2);
    }

    public PointF sp() {
        return this.axj;
    }
}
