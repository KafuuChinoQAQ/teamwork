package com.airbnb.lottie.c.c;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.a.b.p;
import com.airbnb.lottie.k;

/* JADX INFO: loaded from: classes.dex */
public class g extends a {
    private final RectF avA;
    private final Paint avE;
    private com.airbnb.lottie.a.b.a<ColorFilter, ColorFilter> avJ;
    private final Path avy;
    private final d azl;
    private final float[] points;

    g(com.airbnb.lottie.g gVar, d dVar) {
        super(gVar, dVar);
        this.avA = new RectF();
        this.avE = new Paint();
        this.points = new float[8];
        this.avy = new Path();
        this.azl = dVar;
        this.avE.setAlpha(0);
        this.avE.setStyle(Paint.Style.FILL);
        this.avE.setColor(dVar.getSolidColor());
    }

    @Override // com.airbnb.lottie.c.c.a
    public void b(Canvas canvas, Matrix matrix, int i) {
        int iAlpha = Color.alpha(this.azl.getSolidColor());
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((i / 255.0f) * (((iAlpha / 255.0f) * this.awr.sk().getValue().intValue()) / 100.0f) * 255.0f);
        this.avE.setAlpha(iIntValue);
        com.airbnb.lottie.a.b.a<ColorFilter, ColorFilter> aVar = this.avJ;
        if (aVar != null) {
            this.avE.setColorFilter(aVar.getValue());
        }
        if (iIntValue > 0) {
            float[] fArr = this.points;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.azl.tD();
            float[] fArr2 = this.points;
            fArr2[3] = 0.0f;
            fArr2[4] = this.azl.tD();
            this.points[5] = this.azl.tC();
            float[] fArr3 = this.points;
            fArr3[6] = 0.0f;
            fArr3[7] = this.azl.tC();
            matrix.mapPoints(this.points);
            this.avy.reset();
            Path path = this.avy;
            float[] fArr4 = this.points;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.avy;
            float[] fArr5 = this.points;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.avy;
            float[] fArr6 = this.points;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.avy;
            float[] fArr7 = this.points;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.avy;
            float[] fArr8 = this.points;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.avy.close();
            canvas.drawPath(this.avy, this.avE);
        }
    }

    @Override // com.airbnb.lottie.c.c.a, com.airbnb.lottie.a.a.d
    public void a(RectF rectF, Matrix matrix) {
        super.a(rectF, matrix);
        this.avA.set(0.0f, 0.0f, this.azl.tD(), this.azl.tC());
        this.azk.mapRect(this.avA);
        rectF.set(this.avA);
    }

    @Override // com.airbnb.lottie.c.c.a, com.airbnb.lottie.c.f
    public <T> void a(T t, com.airbnb.lottie.g.c<T> cVar) {
        super.a(t, cVar);
        if (t == k.avh) {
            if (cVar == null) {
                this.avJ = null;
            } else {
                this.avJ = new p(cVar);
            }
        }
    }
}
