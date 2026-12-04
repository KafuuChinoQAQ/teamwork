package com.airbnb.lottie.c.c;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.airbnb.lottie.a.b.p;
import com.airbnb.lottie.k;

/* JADX INFO: loaded from: classes.dex */
public class c extends a {
    private final Paint avE;
    private com.airbnb.lottie.a.b.a<ColorFilter, ColorFilter> avJ;
    private final Rect azA;
    private final Rect azz;

    c(com.airbnb.lottie.g gVar, d dVar) {
        super(gVar, dVar);
        this.avE = new Paint(3);
        this.azz = new Rect();
        this.azA = new Rect();
    }

    @Override // com.airbnb.lottie.c.c.a
    public void b(Canvas canvas, Matrix matrix, int i) {
        Bitmap bitmap = getBitmap();
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        float fTZ = com.airbnb.lottie.f.f.tZ();
        this.avE.setAlpha(i);
        com.airbnb.lottie.a.b.a<ColorFilter, ColorFilter> aVar = this.avJ;
        if (aVar != null) {
            this.avE.setColorFilter(aVar.getValue());
        }
        canvas.save();
        canvas.concat(matrix);
        this.azz.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
        this.azA.set(0, 0, (int) (bitmap.getWidth() * fTZ), (int) (bitmap.getHeight() * fTZ));
        canvas.drawBitmap(bitmap, this.azz, this.azA, this.avE);
        canvas.restore();
    }

    @Override // com.airbnb.lottie.c.c.a, com.airbnb.lottie.a.a.d
    public void a(RectF rectF, Matrix matrix) {
        super.a(rectF, matrix);
        Bitmap bitmap = getBitmap();
        if (bitmap != null) {
            rectF.set(rectF.left, rectF.top, Math.min(rectF.right, bitmap.getWidth()), Math.min(rectF.bottom, bitmap.getHeight()));
            this.azk.mapRect(rectF);
        }
    }

    private Bitmap getBitmap() {
        return this.atD.aw(this.azl.tw());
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
