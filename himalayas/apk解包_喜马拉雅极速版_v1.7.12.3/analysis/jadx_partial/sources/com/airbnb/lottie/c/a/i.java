package com.airbnb.lottie.c.a;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public class i implements m<PointF, PointF> {
    private final b axC;
    private final b axD;

    public i(b bVar, b bVar2) {
        this.axC = bVar;
        this.axD = bVar2;
    }

    @Override // com.airbnb.lottie.c.a.m
    public com.airbnb.lottie.a.b.a<PointF, PointF> sw() {
        return new com.airbnb.lottie.a.b.m(this.axC.sw(), this.axD.sw());
    }
}
