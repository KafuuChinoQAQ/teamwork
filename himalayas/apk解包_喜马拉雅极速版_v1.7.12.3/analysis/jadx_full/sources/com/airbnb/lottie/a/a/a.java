package com.airbnb.lottie.a.a;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements d, j, com.airbnb.lottie.a.b.a.InterfaceC0039a {
    private final com.airbnb.lottie.g atD;
    private final com.airbnb.lottie.c.c.a avB;
    private final float[] avD;
    private final com.airbnb.lottie.a.b.a<?, Float> avF;
    private final com.airbnb.lottie.a.b.a<?, Integer> avG;
    private final List<com.airbnb.lottie.a.b.a<?, Float>> avH;
    private final com.airbnb.lottie.a.b.a<?, Float> avI;
    private com.airbnb.lottie.a.b.a<ColorFilter, ColorFilter> avJ;
    private final PathMeasure avx = new PathMeasure();
    private final Path avy = new Path();
    private final Path avz = new Path();
    private final RectF avA = new RectF();
    private final List<C0038a> avC = new ArrayList();
    final Paint avE = new Paint(1);

    a(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar, Paint.Cap cap, Paint.Join join, float f, com.airbnb.lottie.c.a.d dVar, com.airbnb.lottie.c.a.b bVar, List<com.airbnb.lottie.c.a.b> list, com.airbnb.lottie.c.a.b bVar2) {
        this.atD = gVar;
        this.avB = aVar;
        this.avE.setStyle(Paint.Style.STROKE);
        this.avE.setStrokeCap(cap);
        this.avE.setStrokeJoin(join);
        this.avE.setStrokeMiter(f);
        this.avG = dVar.sw();
        this.avF = bVar.sw();
        if (bVar2 == null) {
            this.avI = null;
        } else {
            this.avI = bVar2.sw();
        }
        this.avH = new ArrayList(list.size());
        this.avD = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.avH.add(list.get(i).sw());
        }
        aVar.a(this.avG);
        aVar.a(this.avF);
        for (int i2 = 0; i2 < this.avH.size(); i2++) {
            aVar.a(this.avH.get(i2));
        }
        com.airbnb.lottie.a.b.a<?, Float> aVar2 = this.avI;
        if (aVar2 != null) {
            aVar.a(aVar2);
        }
        this.avG.b(this);
        this.avF.b(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.avH.get(i3).b(this);
        }
        com.airbnb.lottie.a.b.a<?, Float> aVar3 = this.avI;
        if (aVar3 != null) {
            aVar3.b(this);
        }
    }

    @Override // com.airbnb.lottie.a.b.a.InterfaceC0039a
    public void rN() {
        this.atD.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[SYNTHETIC] */
    @Override // com.airbnb.lottie.a.a.b
    public void c(List<b> list, List<b> list2) {
        r rVar = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            b bVar = list.get(size);
            if (bVar instanceof r) {
                r rVar2 = (r) bVar;
                if (rVar2.rW() == com.airbnb.lottie.c.b.q.a.Individually) {
                    rVar = rVar2;
                }
            }
        }
        if (rVar != null) {
            rVar.a(this);
        }
        C0038a c0038a = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            b bVar2 = list2.get(size2);
            if (bVar2 instanceof r) {
                r rVar3 = (r) bVar2;
                if (rVar3.rW() == com.airbnb.lottie.c.b.q.a.Individually) {
                    if (c0038a != null) {
                        this.avC.add(c0038a);
                    }
                    c0038a = new C0038a(rVar3);
                    rVar3.a(this);
                } else if (!(bVar2 instanceof l)) {
                    if (c0038a == null) {
                        c0038a = new C0038a(rVar);
                    }
                    c0038a.avK.add((l) bVar2);
                }
            } else if (!(bVar2 instanceof l)) {
                if (c0038a == null) {
                    c0038a = new C0038a(rVar);
                }
                c0038a.avK.add((l) bVar2);
            }
        }
        if (c0038a != null) {
            this.avC.add(c0038a);
        }
    }

    @Override // com.airbnb.lottie.a.a.d
    public void a(Canvas canvas, Matrix matrix, int i) {
        com.airbnb.lottie.d.beginSection("StrokeContent#draw");
        this.avE.setAlpha(com.airbnb.lottie.f.e.d((int) ((((i / 255.0f) * this.avG.getValue().intValue()) / 100.0f) * 255.0f), 0, 255));
        this.avE.setStrokeWidth(this.avF.getValue().floatValue() * com.airbnb.lottie.f.f.d(matrix));
        if (this.avE.getStrokeWidth() <= 0.0f) {
            com.airbnb.lottie.d.as("StrokeContent#draw");
            return;
        }
        c(matrix);
        com.airbnb.lottie.a.b.a<ColorFilter, ColorFilter> aVar = this.avJ;
        if (aVar != null) {
            this.avE.setColorFilter(aVar.getValue());
        }
        for (int i2 = 0; i2 < this.avC.size(); i2++) {
            C0038a c0038a = this.avC.get(i2);
            if (c0038a.avL != null) {
                a(canvas, c0038a, matrix);
            } else {
                com.airbnb.lottie.d.beginSection("StrokeContent#buildPath");
                this.avy.reset();
                for (int size = c0038a.avK.size() - 1; size >= 0; size--) {
                    this.avy.addPath(((l) c0038a.avK.get(size)).getPath(), matrix);
                }
                com.airbnb.lottie.d.as("StrokeContent#buildPath");
                com.airbnb.lottie.d.beginSection("StrokeContent#drawPath");
                canvas.drawPath(this.avy, this.avE);
                com.airbnb.lottie.d.as("StrokeContent#drawPath");
            }
        }
        com.airbnb.lottie.d.as("StrokeContent#draw");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00fb  */
    private void a(Canvas canvas, C0038a c0038a, Matrix matrix) {
        float f;
        com.airbnb.lottie.d.beginSection("StrokeContent#applyTrimPath");
        if (c0038a.avL == null) {
            com.airbnb.lottie.d.as("StrokeContent#applyTrimPath");
            return;
        }
        this.avy.reset();
        for (int size = c0038a.avK.size() - 1; size >= 0; size--) {
            this.avy.addPath(((l) c0038a.avK.get(size)).getPath(), matrix);
        }
        this.avx.setPath(this.avy, false);
        float length = this.avx.getLength();
        while (this.avx.nextContour()) {
            length += this.avx.getLength();
        }
        float fFloatValue = (c0038a.avL.rZ().getValue().floatValue() * length) / 360.0f;
        float fFloatValue2 = ((c0038a.avL.rX().getValue().floatValue() * length) / 100.0f) + fFloatValue;
        float fFloatValue3 = ((c0038a.avL.rY().getValue().floatValue() * length) / 100.0f) + fFloatValue;
        float f2 = 0.0f;
        for (int size2 = c0038a.avK.size() - 1; size2 >= 0; size2--) {
            this.avz.set(((l) c0038a.avK.get(size2)).getPath());
            this.avz.transform(matrix);
            this.avx.setPath(this.avz, false);
            float length2 = this.avx.getLength();
            if (fFloatValue3 > length) {
                float f3 = fFloatValue3 - length;
                if (f3 >= f2 + length2 || f2 >= f3) {
                    f = f2 + length2;
                    if (f < fFloatValue2 && f2 <= fFloatValue3) {
                        if (f <= fFloatValue3 && fFloatValue2 < f2) {
                            canvas.drawPath(this.avz, this.avE);
                        } else {
                            com.airbnb.lottie.f.f.a(this.avz, fFloatValue2 < f2 ? 0.0f : (fFloatValue2 - f2) / length2, fFloatValue3 <= f ? (fFloatValue3 - f2) / length2 : 1.0f, 0.0f);
                            canvas.drawPath(this.avz, this.avE);
                        }
                    }
                } else {
                    com.airbnb.lottie.f.f.a(this.avz, fFloatValue2 > length ? (fFloatValue2 - length) / length2 : 0.0f, Math.min(f3 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.avz, this.avE);
                }
            } else {
                f = f2 + length2;
                if (f < fFloatValue2) {
                }
            }
            f2 += length2;
        }
        com.airbnb.lottie.d.as("StrokeContent#applyTrimPath");
    }

    @Override // com.airbnb.lottie.a.a.d
    public void a(RectF rectF, Matrix matrix) {
        com.airbnb.lottie.d.beginSection("StrokeContent#getBounds");
        this.avy.reset();
        for (int i = 0; i < this.avC.size(); i++) {
            C0038a c0038a = this.avC.get(i);
            for (int i2 = 0; i2 < c0038a.avK.size(); i2++) {
                this.avy.addPath(((l) c0038a.avK.get(i2)).getPath(), matrix);
            }
        }
        this.avy.computeBounds(this.avA, false);
        float fFloatValue = this.avF.getValue().floatValue();
        RectF rectF2 = this.avA;
        float f = fFloatValue / 2.0f;
        rectF2.set(rectF2.left - f, this.avA.top - f, this.avA.right + f, this.avA.bottom + f);
        rectF.set(this.avA);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        com.airbnb.lottie.d.as("StrokeContent#getBounds");
    }

    private void c(Matrix matrix) {
        com.airbnb.lottie.d.beginSection("StrokeContent#applyDashPattern");
        if (this.avH.isEmpty()) {
            com.airbnb.lottie.d.as("StrokeContent#applyDashPattern");
            return;
        }
        float fD = com.airbnb.lottie.f.f.d(matrix);
        for (int i = 0; i < this.avH.size(); i++) {
            this.avD[i] = this.avH.get(i).getValue().floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.avD;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.avD;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.avD;
            fArr3[i] = fArr3[i] * fD;
        }
        com.airbnb.lottie.a.b.a<?, Float> aVar = this.avI;
        this.avE.setPathEffect(new DashPathEffect(this.avD, aVar == null ? 0.0f : aVar.getValue().floatValue()));
        com.airbnb.lottie.d.as("StrokeContent#applyDashPattern");
    }

    @Override // com.airbnb.lottie.c.f
    public void a(com.airbnb.lottie.c.e eVar, int i, List<com.airbnb.lottie.c.e> list, com.airbnb.lottie.c.e eVar2) {
        com.airbnb.lottie.f.e.a(eVar, i, list, eVar2, this);
    }

    @Override // com.airbnb.lottie.c.f
    public <T> void a(T t, com.airbnb.lottie.g.c<T> cVar) {
        if (t == com.airbnb.lottie.k.auN) {
            this.avG.a(cVar);
            return;
        }
        if (t == com.airbnb.lottie.k.auU) {
            this.avF.a(cVar);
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

    /* JADX INFO: renamed from: com.airbnb.lottie.a.a.a$a, reason: collision with other inner class name */
    private static final class C0038a {
        private final List<l> avK;
        private final r avL;

        private C0038a(r rVar) {
            this.avK = new ArrayList();
            this.avL = rVar;
        }
    }
}
