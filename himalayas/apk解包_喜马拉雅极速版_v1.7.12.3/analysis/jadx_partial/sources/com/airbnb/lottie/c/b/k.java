package com.airbnb.lottie.c.b;

/* JADX INFO: loaded from: classes.dex */
public class k implements b {
    private final com.airbnb.lottie.c.a.b ayF;
    private final com.airbnb.lottie.c.a.b ayG;
    private final com.airbnb.lottie.c.a.l ayH;
    private final String name;

    public k(String str, com.airbnb.lottie.c.a.b bVar, com.airbnb.lottie.c.a.b bVar2, com.airbnb.lottie.c.a.l lVar) {
        this.name = str;
        this.ayF = bVar;
        this.ayG = bVar2;
        this.ayH = lVar;
    }

    public String getName() {
        return this.name;
    }

    public com.airbnb.lottie.c.a.b td() {
        return this.ayF;
    }

    public com.airbnb.lottie.c.a.b te() {
        return this.ayG;
    }

    public com.airbnb.lottie.c.a.l tf() {
        return this.ayH;
    }

    @Override // com.airbnb.lottie.c.b.b
    public com.airbnb.lottie.a.a.b a(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar) {
        return new com.airbnb.lottie.a.a.o(gVar, aVar, this);
    }
}
