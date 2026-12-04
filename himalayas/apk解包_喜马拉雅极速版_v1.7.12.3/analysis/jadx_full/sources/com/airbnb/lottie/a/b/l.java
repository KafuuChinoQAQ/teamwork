package com.airbnb.lottie.a.b;

import android.graphics.Path;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class l extends a<com.airbnb.lottie.c.b.l, Path> {
    private final com.airbnb.lottie.c.b.l awL;
    private final Path awM;

    public l(List<com.airbnb.lottie.g.a<com.airbnb.lottie.c.b.l>> list) {
        super(list);
        this.awL = new com.airbnb.lottie.c.b.l();
        this.awM = new Path();
    }

    @Override // com.airbnb.lottie.a.b.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Path a(com.airbnb.lottie.g.a<com.airbnb.lottie.c.b.l> aVar, float f) {
        this.awL.a(aVar.aAS, aVar.aAT, f);
        com.airbnb.lottie.f.e.a(this.awL, this.awM);
        return this.awM;
    }
}
