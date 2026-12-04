package com.airbnb.lottie.c.a;

import android.graphics.PointF;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e implements m<PointF, PointF> {
    private final List<com.airbnb.lottie.g.a<PointF>> awA;

    public e() {
        this.awA = Collections.singletonList(new com.airbnb.lottie.g.a(new PointF(0.0f, 0.0f)));
    }

    public e(List<com.airbnb.lottie.g.a<PointF>> list) {
        this.awA = list;
    }

    @Override // com.airbnb.lottie.c.a.m
    public com.airbnb.lottie.a.b.a<PointF, PointF> sw() {
        if (this.awA.get(0).ua()) {
            return new com.airbnb.lottie.a.b.j(this.awA);
        }
        return new com.airbnb.lottie.a.b.i(this.awA);
    }
}
