package android.support.v7.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class u implements x {
    @Override // android.support.v7.widget.x
    public void nf() {
    }

    u() {
    }

    @Override // android.support.v7.widget.x
    public void a(w wVar, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        wVar.v(new ap(colorStateList, f));
        View viewNe = wVar.ne();
        viewNe.setClipToOutline(true);
        viewNe.setElevation(f2);
        b(wVar, f3);
    }

    @Override // android.support.v7.widget.x
    public void a(w wVar, float f) {
        j(wVar).setRadius(f);
    }

    @Override // android.support.v7.widget.x
    public void b(w wVar, float f) {
        j(wVar).a(f, wVar.getUseCompatPadding(), wVar.getPreventCornerOverlap());
        f(wVar);
    }

    @Override // android.support.v7.widget.x
    public float a(w wVar) {
        return j(wVar).pM();
    }

    @Override // android.support.v7.widget.x
    public float b(w wVar) {
        return d(wVar) * 2.0f;
    }

    @Override // android.support.v7.widget.x
    public float c(w wVar) {
        return d(wVar) * 2.0f;
    }

    @Override // android.support.v7.widget.x
    public float d(w wVar) {
        return j(wVar).getRadius();
    }

    @Override // android.support.v7.widget.x
    public void c(w wVar, float f) {
        wVar.ne().setElevation(f);
    }

    @Override // android.support.v7.widget.x
    public float e(w wVar) {
        return wVar.ne().getElevation();
    }

    @Override // android.support.v7.widget.x
    public void f(w wVar) {
        if (!wVar.getUseCompatPadding()) {
            wVar.f(0, 0, 0, 0);
            return;
        }
        float fA = a(wVar);
        float fD = d(wVar);
        int iCeil = (int) Math.ceil(aq.b(fA, fD, wVar.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(aq.a(fA, fD, wVar.getPreventCornerOverlap()));
        wVar.f(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // android.support.v7.widget.x
    public void g(w wVar) {
        b(wVar, a(wVar));
    }

    @Override // android.support.v7.widget.x
    public void h(w wVar) {
        b(wVar, a(wVar));
    }

    @Override // android.support.v7.widget.x
    public void a(w wVar, ColorStateList colorStateList) {
        j(wVar).setColor(colorStateList);
    }

    @Override // android.support.v7.widget.x
    public ColorStateList i(w wVar) {
        return j(wVar).getColor();
    }

    private ap j(w wVar) {
        return (ap) wVar.nd();
    }
}
