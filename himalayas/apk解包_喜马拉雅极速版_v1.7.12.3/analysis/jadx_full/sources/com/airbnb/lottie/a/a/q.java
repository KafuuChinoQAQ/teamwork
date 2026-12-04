package com.airbnb.lottie.a.a;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;

/* JADX INFO: loaded from: classes.dex */
public class q extends a {
    private final com.airbnb.lottie.c.c.a avB;
    private com.airbnb.lottie.a.b.a<ColorFilter, ColorFilter> avJ;
    private final com.airbnb.lottie.a.b.a<Integer, Integer> avT;
    private final String name;

    public q(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar, com.airbnb.lottie.c.b.p pVar) {
        super(gVar, aVar, pVar.sO().tk(), pVar.sP().tl(), pVar.sS(), pVar.sC(), pVar.sN(), pVar.sQ(), pVar.sR());
        this.avB = aVar;
        this.name = pVar.getName();
        this.avT = pVar.ti().sw();
        this.avT.b(this);
        aVar.a(this.avT);
    }

    @Override // com.airbnb.lottie.a.a.a, com.airbnb.lottie.a.a.d
    public void a(Canvas canvas, Matrix matrix, int i) {
        this.avE.setColor(this.avT.getValue().intValue());
        if (this.avJ != null) {
            this.avE.setColorFilter(this.avJ.getValue());
        }
        super.a(canvas, matrix, i);
    }

    @Override // com.airbnb.lottie.a.a.b
    public String getName() {
        return this.name;
    }

    @Override // com.airbnb.lottie.a.a.a, com.airbnb.lottie.c.f
    public <T> void a(T t, com.airbnb.lottie.g.c<T> cVar) {
        super.a(t, cVar);
        if (t == com.airbnb.lottie.k.auL) {
            this.avT.a(cVar);
            return;
        }
        if (t == com.airbnb.lottie.k.avh) {
            if (cVar == null) {
                this.avJ = null;
                return;
            }
            this.avJ = new com.airbnb.lottie.a.b.p(cVar);
            this.avJ.b(this);
            this.avB.a(this.avT);
        }
    }
}
