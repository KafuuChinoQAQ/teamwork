package com.airbnb.lottie.c.b;

/* JADX INFO: loaded from: classes.dex */
public class o implements b {
    private final com.airbnb.lottie.c.a.h ayL;
    private final int index;
    private final String name;

    public o(String str, int i, com.airbnb.lottie.c.a.h hVar) {
        this.name = str;
        this.index = i;
        this.ayL = hVar;
    }

    public String getName() {
        return this.name;
    }

    public com.airbnb.lottie.c.a.h tj() {
        return this.ayL;
    }

    @Override // com.airbnb.lottie.c.b.b
    public com.airbnb.lottie.a.a.b a(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar) {
        return new com.airbnb.lottie.a.a.p(gVar, aVar, this);
    }

    public String toString() {
        return "ShapePath{name=" + this.name + ", index=" + this.index + '}';
    }
}
