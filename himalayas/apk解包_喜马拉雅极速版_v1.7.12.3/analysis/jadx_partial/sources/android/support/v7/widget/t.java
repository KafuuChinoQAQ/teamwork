package android.support.v7.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
class t extends v {
    t() {
    }

    @Override // android.support.v7.widget.v, android.support.v7.widget.x
    public void nf() {
        aq.aou = new aq.a() { // from class: android.support.v7.widget.t.1
            @Override // android.support.v7.widget.aq.a
            public void a(Canvas canvas, RectF rectF, float f, Paint paint) {
                canvas.drawRoundRect(rectF, f, f, paint);
            }
        };
    }
}
