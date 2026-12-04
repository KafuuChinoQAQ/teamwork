package com.airbnb.lottie.c.b;

import android.graphics.Paint;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class p implements com.airbnb.lottie.c.b.b {
    private final com.airbnb.lottie.c.a.a axE;
    private final com.airbnb.lottie.c.a.d axM;
    private final com.airbnb.lottie.c.a.b ayG;
    private final com.airbnb.lottie.c.a.b aya;
    private final a ayb;
    private final b ayc;
    private final float ayd;
    private final List<com.airbnb.lottie.c.a.b> aye;
    private final String name;

    public enum a {
        Butt,
        Round,
        Unknown;

        public Paint.Cap tk() {
            switch (this) {
                case Butt:
                    return Paint.Cap.BUTT;
                case Round:
                    return Paint.Cap.ROUND;
                default:
                    return Paint.Cap.SQUARE;
            }
        }
    }

    public enum b {
        Miter,
        Round,
        Bevel;

        public Paint.Join tl() {
            switch (this) {
                case Bevel:
                    return Paint.Join.BEVEL;
                case Miter:
                    return Paint.Join.MITER;
                case Round:
                    return Paint.Join.ROUND;
                default:
                    return null;
            }
        }
    }

    public p(String str, com.airbnb.lottie.c.a.b bVar, List<com.airbnb.lottie.c.a.b> list, com.airbnb.lottie.c.a.a aVar, com.airbnb.lottie.c.a.d dVar, com.airbnb.lottie.c.a.b bVar2, a aVar2, b bVar3, float f) {
        this.name = str;
        this.ayG = bVar;
        this.aye = list;
        this.axE = aVar;
        this.axM = dVar;
        this.aya = bVar2;
        this.ayb = aVar2;
        this.ayc = bVar3;
        this.ayd = f;
    }

    @Override // com.airbnb.lottie.c.b.b
    public com.airbnb.lottie.a.a.b a(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar) {
        return new com.airbnb.lottie.a.a.q(gVar, aVar, this);
    }

    public String getName() {
        return this.name;
    }

    public com.airbnb.lottie.c.a.a ti() {
        return this.axE;
    }

    public com.airbnb.lottie.c.a.d sC() {
        return this.axM;
    }

    public com.airbnb.lottie.c.a.b sN() {
        return this.aya;
    }

    public List<com.airbnb.lottie.c.a.b> sQ() {
        return this.aye;
    }

    public com.airbnb.lottie.c.a.b sR() {
        return this.ayG;
    }

    public a sO() {
        return this.ayb;
    }

    public b sP() {
        return this.ayc;
    }

    public float sS() {
        return this.ayd;
    }
}
