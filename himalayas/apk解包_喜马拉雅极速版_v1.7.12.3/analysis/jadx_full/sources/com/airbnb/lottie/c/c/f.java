package com.airbnb.lottie.c.c;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.c.b.n;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f extends a {
    private final com.airbnb.lottie.a.a.c aws;

    f(com.airbnb.lottie.g gVar, d dVar) {
        super(gVar, dVar);
        this.aws = new com.airbnb.lottie.a.a.c(gVar, this, new n("__container", dVar.sr()));
        this.aws.c(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.airbnb.lottie.c.c.a
    void b(Canvas canvas, Matrix matrix, int i) {
        this.aws.a(canvas, matrix, i);
    }

    @Override // com.airbnb.lottie.c.c.a, com.airbnb.lottie.a.a.d
    public void a(RectF rectF, Matrix matrix) {
        super.a(rectF, matrix);
        this.aws.a(rectF, this.azk);
    }

    @Override // com.airbnb.lottie.c.c.a
    protected void b(com.airbnb.lottie.c.e eVar, int i, List<com.airbnb.lottie.c.e> list, com.airbnb.lottie.c.e eVar2) {
        this.aws.a(eVar, i, list, eVar2);
    }
}
