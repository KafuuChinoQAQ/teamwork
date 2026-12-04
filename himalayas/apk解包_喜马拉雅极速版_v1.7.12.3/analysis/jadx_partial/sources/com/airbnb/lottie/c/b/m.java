package com.airbnb.lottie.c.b;

import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public class m implements b {
    private final com.airbnb.lottie.c.a.a axE;
    private final com.airbnb.lottie.c.a.d axM;
    private final Path.FillType axU;
    private final boolean ayK;
    private final String name;

    public m(String str, boolean z, Path.FillType fillType, com.airbnb.lottie.c.a.a aVar, com.airbnb.lottie.c.a.d dVar) {
        this.name = str;
        this.ayK = z;
        this.axU = fillType;
        this.axE = aVar;
        this.axM = dVar;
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

    public Path.FillType getFillType() {
        return this.axU;
    }

    @Override // com.airbnb.lottie.c.b.b
    public com.airbnb.lottie.a.a.b a(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar) {
        return new com.airbnb.lottie.a.a.f(gVar, aVar, this);
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.ayK + '}';
    }
}
