package com.airbnb.lottie.c.b;

import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public class d implements b {
    private final com.airbnb.lottie.c.a.d axM;
    private final f axT;
    private final Path.FillType axU;
    private final com.airbnb.lottie.c.a.c axV;
    private final com.airbnb.lottie.c.a.f axW;
    private final com.airbnb.lottie.c.a.f axX;
    private final com.airbnb.lottie.c.a.b axY;
    private final com.airbnb.lottie.c.a.b axZ;
    private final String name;

    public d(String str, f fVar, Path.FillType fillType, com.airbnb.lottie.c.a.c cVar, com.airbnb.lottie.c.a.d dVar, com.airbnb.lottie.c.a.f fVar2, com.airbnb.lottie.c.a.f fVar3, com.airbnb.lottie.c.a.b bVar, com.airbnb.lottie.c.a.b bVar2) {
        this.axT = fVar;
        this.axU = fillType;
        this.axV = cVar;
        this.axM = dVar;
        this.axW = fVar2;
        this.axX = fVar3;
        this.name = str;
        this.axY = bVar;
        this.axZ = bVar2;
    }

    public String getName() {
        return this.name;
    }

    public f sJ() {
        return this.axT;
    }

    public Path.FillType getFillType() {
        return this.axU;
    }

    public com.airbnb.lottie.c.a.c sK() {
        return this.axV;
    }

    public com.airbnb.lottie.c.a.d sC() {
        return this.axM;
    }

    public com.airbnb.lottie.c.a.f sL() {
        return this.axW;
    }

    public com.airbnb.lottie.c.a.f sM() {
        return this.axX;
    }

    @Override // com.airbnb.lottie.c.b.b
    public com.airbnb.lottie.a.a.b a(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar) {
        return new com.airbnb.lottie.a.a.g(gVar, aVar, this);
    }
}
