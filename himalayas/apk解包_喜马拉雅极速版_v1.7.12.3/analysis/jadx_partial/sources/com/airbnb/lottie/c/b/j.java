package com.airbnb.lottie.c.b;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public class j implements b {
    private final com.airbnb.lottie.c.a.m<PointF, PointF> axJ;
    private final com.airbnb.lottie.c.a.f axP;
    private final com.airbnb.lottie.c.a.b ayE;
    private final String name;

    public j(String str, com.airbnb.lottie.c.a.m<PointF, PointF> mVar, com.airbnb.lottie.c.a.f fVar, com.airbnb.lottie.c.a.b bVar) {
        this.name = str;
        this.axJ = mVar;
        this.axP = fVar;
        this.ayE = bVar;
    }

    public String getName() {
        return this.name;
    }

    public com.airbnb.lottie.c.a.b tc() {
        return this.ayE;
    }

    public com.airbnb.lottie.c.a.f sG() {
        return this.axP;
    }

    public com.airbnb.lottie.c.a.m<PointF, PointF> sz() {
        return this.axJ;
    }

    @Override // com.airbnb.lottie.c.b.b
    public com.airbnb.lottie.a.a.b a(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar) {
        return new com.airbnb.lottie.a.a.n(gVar, aVar, this);
    }

    public String toString() {
        return "RectangleShape{position=" + this.axJ + ", size=" + this.axP + '}';
    }
}
