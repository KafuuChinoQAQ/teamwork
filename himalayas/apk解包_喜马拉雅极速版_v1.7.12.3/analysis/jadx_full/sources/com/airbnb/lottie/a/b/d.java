package com.airbnb.lottie.a.b;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d extends f<com.airbnb.lottie.c.b.c> {
    private final com.airbnb.lottie.c.b.c awD;

    public d(List<com.airbnb.lottie.g.a<com.airbnb.lottie.c.b.c>> list) {
        super(list);
        com.airbnb.lottie.c.b.c cVar = list.get(0).aAS;
        int size = cVar != null ? cVar.getSize() : 0;
        this.awD = new com.airbnb.lottie.c.b.c(new float[size], new int[size]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.airbnb.lottie.a.b.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public com.airbnb.lottie.c.b.c a(com.airbnb.lottie.g.a<com.airbnb.lottie.c.b.c> aVar, float f) {
        this.awD.a(aVar.aAS, aVar.aAT, f);
        return this.awD;
    }
}
