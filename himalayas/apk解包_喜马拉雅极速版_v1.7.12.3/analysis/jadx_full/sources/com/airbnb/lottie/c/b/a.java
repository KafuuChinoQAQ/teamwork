package com.airbnb.lottie.c.b;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public class a implements b {
    private final com.airbnb.lottie.c.a.m<PointF, PointF> axJ;
    private final com.airbnb.lottie.c.a.f axP;
    private final boolean axQ;
    private final String name;

    public a(String str, com.airbnb.lottie.c.a.m<PointF, PointF> mVar, com.airbnb.lottie.c.a.f fVar, boolean z) {
        this.name = str;
        this.axJ = mVar;
        this.axP = fVar;
        this.axQ = z;
    }

    @Override // com.airbnb.lottie.c.b.b
    public com.airbnb.lottie.a.a.b a(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar) {
        return new com.airbnb.lottie.a.a.e(gVar, aVar, this);
    }

    public String getName() {
        return this.name;
    }

    public com.airbnb.lottie.c.a.m<PointF, PointF> sz() {
        return this.axJ;
    }

    public com.airbnb.lottie.c.a.f sG() {
        return this.axP;
    }

    public boolean sH() {
        return this.axQ;
    }
}
