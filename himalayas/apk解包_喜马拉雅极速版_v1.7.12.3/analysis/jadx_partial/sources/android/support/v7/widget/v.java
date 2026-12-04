package android.support.v7.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
class v implements x {
    private final RectF ahv = new RectF();

    @Override // android.support.v7.widget.x
    public void g(w wVar) {
    }

    v() {
    }

    @Override // android.support.v7.widget.x
    public void nf() {
        aq.aou = new aq.a() { // from class: android.support.v7.widget.v.1
            @Override // android.support.v7.widget.aq.a
            public void a(Canvas canvas, RectF rectF, float f, Paint paint) {
                float f2 = 2.0f * f;
                float fWidth = (rectF.width() - f2) - 1.0f;
                float fHeight = (rectF.height() - f2) - 1.0f;
                if (f >= 1.0f) {
                    float f3 = f + 0.5f;
                    float f4 = -f3;
                    v.this.ahv.set(f4, f4, f3, f3);
                    int iSave = canvas.save();
                    canvas.translate(rectF.left + f3, rectF.top + f3);
                    canvas.drawArc(v.this.ahv, 180.0f, 90.0f, true, paint);
                    canvas.translate(fWidth, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(v.this.ahv, 180.0f, 90.0f, true, paint);
                    canvas.translate(fHeight, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(v.this.ahv, 180.0f, 90.0f, true, paint);
                    canvas.translate(fWidth, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(v.this.ahv, 180.0f, 90.0f, true, paint);
                    canvas.restoreToCount(iSave);
                    canvas.drawRect((rectF.left + f3) - 1.0f, rectF.top, (rectF.right - f3) + 1.0f, rectF.top + f3, paint);
                    canvas.drawRect((rectF.left + f3) - 1.0f, rectF.bottom - f3, (rectF.right - f3) + 1.0f, rectF.bottom, paint);
                }
                canvas.drawRect(rectF.left, rectF.top + f, rectF.right, rectF.bottom - f, paint);
            }
        };
    }

    @Override // android.support.v7.widget.x
    public void a(w wVar, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        aq aqVarA = a(context, colorStateList, f, f2, f3);
        aqVarA.x(wVar.getPreventCornerOverlap());
        wVar.v(aqVarA);
        f(wVar);
    }

    private aq a(Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        return new aq(context.getResources(), colorStateList, f, f2, f3);
    }

    @Override // android.support.v7.widget.x
    public void f(w wVar) {
        Rect rect = new Rect();
        k(wVar).j(rect);
        wVar.al((int) Math.ceil(b(wVar)), (int) Math.ceil(c(wVar)));
        wVar.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // android.support.v7.widget.x
    public void h(w wVar) {
        k(wVar).x(wVar.getPreventCornerOverlap());
        f(wVar);
    }

    @Override // android.support.v7.widget.x
    public void a(w wVar, ColorStateList colorStateList) {
        k(wVar).setColor(colorStateList);
    }

    @Override // android.support.v7.widget.x
    public ColorStateList i(w wVar) {
        return k(wVar).getColor();
    }

    @Override // android.support.v7.widget.x
    public void a(w wVar, float f) {
        k(wVar).setCornerRadius(f);
        f(wVar);
    }

    @Override // android.support.v7.widget.x
    public float d(w wVar) {
        return k(wVar).getCornerRadius();
    }

    @Override // android.support.v7.widget.x
    public void c(w wVar, float f) {
        k(wVar).s(f);
    }

    @Override // android.support.v7.widget.x
    public float e(w wVar) {
        return k(wVar).dC();
    }

    @Override // android.support.v7.widget.x
    public void b(w wVar, float f) {
        k(wVar).U(f);
        f(wVar);
    }

    @Override // android.support.v7.widget.x
    public float a(w wVar) {
        return k(wVar).pN();
    }

    @Override // android.support.v7.widget.x
    public float b(w wVar) {
        return k(wVar).pO();
    }

    @Override // android.support.v7.widget.x
    public float c(w wVar) {
        return k(wVar).pP();
    }

    private aq k(w wVar) {
        return (aq) wVar.nd();
    }
}
