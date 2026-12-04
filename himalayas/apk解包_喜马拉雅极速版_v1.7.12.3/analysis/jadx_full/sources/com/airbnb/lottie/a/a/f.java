package com.airbnb.lottie.a.a;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f implements d, j, com.airbnb.lottie.a.b.a.InterfaceC0039a {
    private final com.airbnb.lottie.g atD;
    private final com.airbnb.lottie.c.c.a avB;
    private final com.airbnb.lottie.a.b.a<Integer, Integer> avG;
    private com.airbnb.lottie.a.b.a<ColorFilter, ColorFilter> avJ;
    private final com.airbnb.lottie.a.b.a<Integer, Integer> avT;
    private final String name;
    private final Path avy = new Path();
    private final Paint avE = new Paint(1);
    private final List<l> avK = new ArrayList();

    public f(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar, com.airbnb.lottie.c.b.m mVar) {
        this.avB = aVar;
        this.name = mVar.getName();
        this.atD = gVar;
        if (mVar.ti() == null || mVar.sC() == null) {
            this.avT = null;
            this.avG = null;
            return;
        }
        this.avy.setFillType(mVar.getFillType());
        this.avT = mVar.ti().sw();
        this.avT.b(this);
        aVar.a(this.avT);
        this.avG = mVar.sC().sw();
        this.avG.b(this);
        aVar.a(this.avG);
    }

    @Override // com.airbnb.lottie.a.b.a.InterfaceC0039a
    public void rN() {
        this.atD.invalidateSelf();
    }

    @Override // com.airbnb.lottie.a.a.b
    public void c(List<b> list, List<b> list2) {
        for (int i = 0; i < list2.size(); i++) {
            b bVar = list2.get(i);
            if (bVar instanceof l) {
                this.avK.add((l) bVar);
            }
        }
    }

    @Override // com.airbnb.lottie.a.a.b
    public String getName() {
        return this.name;
    }

    @Override // com.airbnb.lottie.a.a.d
    public void a(Canvas canvas, Matrix matrix, int i) {
        com.airbnb.lottie.d.beginSection("FillContent#draw");
        this.avE.setColor(this.avT.getValue().intValue());
        this.avE.setAlpha(com.airbnb.lottie.f.e.d((int) ((((i / 255.0f) * this.avG.getValue().intValue()) / 100.0f) * 255.0f), 0, 255));
        com.airbnb.lottie.a.b.a<ColorFilter, ColorFilter> aVar = this.avJ;
        if (aVar != null) {
            this.avE.setColorFilter(aVar.getValue());
        }
        this.avy.reset();
        for (int i2 = 0; i2 < this.avK.size(); i2++) {
            this.avy.addPath(this.avK.get(i2).getPath(), matrix);
        }
        canvas.drawPath(this.avy, this.avE);
        com.airbnb.lottie.d.as("FillContent#draw");
    }

    @Override // com.airbnb.lottie.a.a.d
    public void a(RectF rectF, Matrix matrix) {
        this.avy.reset();
        for (int i = 0; i < this.avK.size(); i++) {
            this.avy.addPath(this.avK.get(i).getPath(), matrix);
        }
        this.avy.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.airbnb.lottie.c.f
    public void a(com.airbnb.lottie.c.e eVar, int i, List<com.airbnb.lottie.c.e> list, com.airbnb.lottie.c.e eVar2) {
        com.airbnb.lottie.f.e.a(eVar, i, list, eVar2, this);
    }

    @Override // com.airbnb.lottie.c.f
    public <T> void a(T t, com.airbnb.lottie.g.c<T> cVar) {
        if (t == com.airbnb.lottie.k.auK) {
            this.avT.a(cVar);
            return;
        }
        if (t == com.airbnb.lottie.k.auN) {
            this.avG.a(cVar);
            return;
        }
        if (t == com.airbnb.lottie.k.avh) {
            if (cVar == null) {
                this.avJ = null;
                return;
            }
            this.avJ = new com.airbnb.lottie.a.b.p(cVar);
            this.avJ.b(this);
            this.avB.a(this.avJ);
        }
    }
}
