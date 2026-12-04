package com.airbnb.lottie.a.a;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public class o implements d, i, j, l, com.airbnb.lottie.a.b.a.InterfaceC0039a {
    private final com.airbnb.lottie.g atD;
    private final com.airbnb.lottie.c.c.a avB;
    private final com.airbnb.lottie.a.b.a<Float, Float> awp;
    private final com.airbnb.lottie.a.b.a<Float, Float> awq;
    private final com.airbnb.lottie.a.b.o awr;
    private c aws;
    private final String name;
    private final Matrix aul = new Matrix();
    private final Path avy = new Path();

    public o(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar, com.airbnb.lottie.c.b.k kVar) {
        this.atD = gVar;
        this.avB = aVar;
        this.name = kVar.getName();
        this.awp = kVar.td().sw();
        aVar.a(this.awp);
        this.awp.b(this);
        this.awq = kVar.te().sw();
        aVar.a(this.awq);
        this.awq.b(this);
        this.awr = kVar.tf().sF();
        this.awr.a(aVar);
        this.awr.a(this);
    }

    @Override // com.airbnb.lottie.a.a.i
    public void a(ListIterator<b> listIterator) {
        if (this.aws != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.aws = new c(this.atD, this.avB, "Repeater", arrayList, null);
    }

    @Override // com.airbnb.lottie.a.a.b
    public String getName() {
        return this.name;
    }

    @Override // com.airbnb.lottie.a.a.b
    public void c(List<b> list, List<b> list2) {
        this.aws.c(list, list2);
    }

    @Override // com.airbnb.lottie.a.a.l
    public Path getPath() {
        Path path = this.aws.getPath();
        this.avy.reset();
        float fFloatValue = this.awp.getValue().floatValue();
        float fFloatValue2 = this.awq.getValue().floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            this.aul.set(this.awr.W(i + fFloatValue2));
            this.avy.addPath(path, this.aul);
        }
        return this.avy;
    }

    @Override // com.airbnb.lottie.a.a.d
    public void a(Canvas canvas, Matrix matrix, int i) {
        float fFloatValue = this.awp.getValue().floatValue();
        float fFloatValue2 = this.awq.getValue().floatValue();
        float fFloatValue3 = this.awr.sl().getValue().floatValue() / 100.0f;
        float fFloatValue4 = this.awr.sm().getValue().floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            this.aul.set(matrix);
            float f = i2;
            this.aul.preConcat(this.awr.W(f + fFloatValue2));
            this.aws.a(canvas, this.aul, (int) (i * com.airbnb.lottie.f.e.a(fFloatValue3, fFloatValue4, f / fFloatValue)));
        }
    }

    @Override // com.airbnb.lottie.a.a.d
    public void a(RectF rectF, Matrix matrix) {
        this.aws.a(rectF, matrix);
    }

    @Override // com.airbnb.lottie.a.b.a.InterfaceC0039a
    public void rN() {
        this.atD.invalidateSelf();
    }

    @Override // com.airbnb.lottie.c.f
    public void a(com.airbnb.lottie.c.e eVar, int i, List<com.airbnb.lottie.c.e> list, com.airbnb.lottie.c.e eVar2) {
        com.airbnb.lottie.f.e.a(eVar, i, list, eVar2, this);
    }

    @Override // com.airbnb.lottie.c.f
    public <T> void a(T t, com.airbnb.lottie.g.c<T> cVar) {
        if (this.awr.b(t, cVar)) {
            return;
        }
        if (t == com.airbnb.lottie.k.auW) {
            this.awp.a(cVar);
        } else if (t == com.airbnb.lottie.k.auX) {
            this.awq.a(cVar);
        }
    }
}
