package com.airbnb.lottie.c.c;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.a.b.p;
import com.airbnb.lottie.k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b extends a {
    private final List<a> atX;
    private final RectF avA;
    private com.airbnb.lottie.a.b.a<Float, Float> azw;
    private final RectF azx;

    public b(com.airbnb.lottie.g gVar, d dVar, List<d> list, com.airbnb.lottie.e eVar) {
        a aVar;
        super(gVar, dVar);
        this.atX = new ArrayList();
        this.avA = new RectF();
        this.azx = new RectF();
        com.airbnb.lottie.c.a.b bVarTG = dVar.tG();
        if (bVarTG != null) {
            this.azw = bVarTG.sw();
            a(this.azw);
            this.azw.b(this);
        } else {
            this.azw = null;
        }
        android.support.v4.f.f fVar = new android.support.v4.f.f(eVar.ru().size());
        int size = list.size() - 1;
        a aVar2 = null;
        while (true) {
            if (size >= 0) {
                a aVarA = a.a(list.get(size), gVar, eVar);
                if (aVarA != null) {
                    fVar.put(aVarA.to().getId(), aVarA);
                    if (aVar2 != null) {
                        aVar2.b(aVarA);
                        aVar2 = null;
                    } else {
                        this.atX.add(0, aVarA);
                        switch (r4.tA()) {
                            case Add:
                            case Invert:
                                aVar2 = aVarA;
                                break;
                        }
                    }
                }
                size--;
            } else {
                for (int i = 0; i < fVar.size(); i++) {
                    a aVar3 = (a) fVar.get(fVar.keyAt(i));
                    if (aVar3 != null && (aVar = (a) fVar.get(aVar3.to().tB())) != null) {
                        aVar3.c(aVar);
                    }
                }
                return;
            }
        }
    }

    @Override // com.airbnb.lottie.c.c.a
    void b(Canvas canvas, Matrix matrix, int i) {
        com.airbnb.lottie.d.beginSection("CompositionLayer#draw");
        canvas.save();
        this.azx.set(0.0f, 0.0f, this.azl.tx(), this.azl.ty());
        matrix.mapRect(this.azx);
        for (int size = this.atX.size() - 1; size >= 0; size--) {
            if (!this.azx.isEmpty() ? canvas.clipRect(this.azx) : true) {
                this.atX.get(size).a(canvas, matrix, i);
            }
        }
        canvas.restore();
        com.airbnb.lottie.d.as("CompositionLayer#draw");
    }

    @Override // com.airbnb.lottie.c.c.a, com.airbnb.lottie.a.a.d
    public void a(RectF rectF, Matrix matrix) {
        super.a(rectF, matrix);
        this.avA.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.atX.size() - 1; size >= 0; size--) {
            this.atX.get(size).a(this.avA, this.azk);
            if (rectF.isEmpty()) {
                rectF.set(this.avA);
            } else {
                rectF.set(Math.min(rectF.left, this.avA.left), Math.min(rectF.top, this.avA.top), Math.max(rectF.right, this.avA.right), Math.max(rectF.bottom, this.avA.bottom));
            }
        }
    }

    @Override // com.airbnb.lottie.c.c.a
    public void setProgress(float f) {
        super.setProgress(f);
        if (this.azw != null) {
            f = ((long) (this.azw.getValue().floatValue() * 1000.0f)) / this.atD.getComposition().rr();
        }
        if (this.azl.tt() != 0.0f) {
            f /= this.azl.tt();
        }
        float fTu = f - this.azl.tu();
        for (int size = this.atX.size() - 1; size >= 0; size--) {
            this.atX.get(size).setProgress(fTu);
        }
    }

    @Override // com.airbnb.lottie.c.c.a
    protected void b(com.airbnb.lottie.c.e eVar, int i, List<com.airbnb.lottie.c.e> list, com.airbnb.lottie.c.e eVar2) {
        for (int i2 = 0; i2 < this.atX.size(); i2++) {
            this.atX.get(i2).a(eVar, i, list, eVar2);
        }
    }

    @Override // com.airbnb.lottie.c.c.a, com.airbnb.lottie.c.f
    public <T> void a(T t, com.airbnb.lottie.g.c<T> cVar) {
        super.a(t, cVar);
        if (t == k.avg) {
            if (cVar == null) {
                this.azw = null;
            } else {
                this.azw = new p(cVar);
                a(this.azw);
            }
        }
    }
}
