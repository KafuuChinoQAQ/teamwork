package com.airbnb.lottie.a.b;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public class h extends com.airbnb.lottie.g.a<PointF> {
    private Path avy;

    /* JADX WARN: Multi-variable type inference failed */
    public h(com.airbnb.lottie.e eVar, com.airbnb.lottie.g.a<PointF> aVar) {
        super(eVar, aVar.aAS, aVar.aAT, aVar.aAU, aVar.atZ, aVar.aAV);
        boolean z = (this.aAT == 0 || this.aAS == 0 || !((PointF) this.aAS).equals(((PointF) this.aAT).x, ((PointF) this.aAT).y)) ? false : true;
        if (this.aAT == 0 || z) {
            return;
        }
        this.avy = com.airbnb.lottie.f.f.a((PointF) this.aAS, (PointF) this.aAT, aVar.aAY, aVar.aAZ);
    }

    Path getPath() {
        return this.avy;
    }
}
