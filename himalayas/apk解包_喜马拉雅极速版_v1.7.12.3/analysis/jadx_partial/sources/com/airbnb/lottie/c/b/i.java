package com.airbnb.lottie.c.b;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public class i implements b {
    private final a awg;
    private final com.airbnb.lottie.c.a.m<PointF, PointF> axJ;
    private final com.airbnb.lottie.c.a.b axL;
    private final com.airbnb.lottie.c.a.b ayA;
    private final com.airbnb.lottie.c.a.b ayw;
    private final com.airbnb.lottie.c.a.b ayx;
    private final com.airbnb.lottie.c.a.b ayy;
    private final com.airbnb.lottie.c.a.b ayz;
    private final String name;

    public enum a {
        Star(1),
        Polygon(2);

        private final int value;

        a(int i) {
            this.value = i;
        }

        public static a fb(int i) {
            for (a aVar : values()) {
                if (aVar.value == i) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public i(String str, a aVar, com.airbnb.lottie.c.a.b bVar, com.airbnb.lottie.c.a.m<PointF, PointF> mVar, com.airbnb.lottie.c.a.b bVar2, com.airbnb.lottie.c.a.b bVar3, com.airbnb.lottie.c.a.b bVar4, com.airbnb.lottie.c.a.b bVar5, com.airbnb.lottie.c.a.b bVar6) {
        this.name = str;
        this.awg = aVar;
        this.ayw = bVar;
        this.axJ = mVar;
        this.axL = bVar2;
        this.ayx = bVar3;
        this.ayy = bVar4;
        this.ayz = bVar5;
        this.ayA = bVar6;
    }

    public String getName() {
        return this.name;
    }

    public a sW() {
        return this.awg;
    }

    public com.airbnb.lottie.c.a.b sX() {
        return this.ayw;
    }

    public com.airbnb.lottie.c.a.m<PointF, PointF> sz() {
        return this.axJ;
    }

    public com.airbnb.lottie.c.a.b sB() {
        return this.axL;
    }

    public com.airbnb.lottie.c.a.b sY() {
        return this.ayx;
    }

    public com.airbnb.lottie.c.a.b sZ() {
        return this.ayy;
    }

    public com.airbnb.lottie.c.a.b ta() {
        return this.ayz;
    }

    public com.airbnb.lottie.c.a.b tb() {
        return this.ayA;
    }

    @Override // com.airbnb.lottie.c.b.b
    public com.airbnb.lottie.a.a.b a(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar) {
        return new com.airbnb.lottie.a.a.m(gVar, aVar, this);
    }
}
