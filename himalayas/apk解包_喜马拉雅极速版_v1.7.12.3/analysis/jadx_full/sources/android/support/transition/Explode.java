package android.support.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: loaded from: classes.dex */
public class Explode extends Visibility {
    private int[] xB;
    private static final TimeInterpolator xz = new DecelerateInterpolator();
    private static final TimeInterpolator xA = new AccelerateInterpolator();

    public Explode() {
        this.xB = new int[2];
        a(new e());
    }

    public Explode(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.xB = new int[2];
        a(new e());
    }

    private void c(ah ahVar) {
        View view = ahVar.view;
        view.getLocationOnScreen(this.xB);
        int[] iArr = this.xB;
        int i = iArr[0];
        int i2 = iArr[1];
        ahVar.values.put("android:explode:screenBounds", new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2));
    }

    @Override // android.support.transition.Visibility, android.support.transition.Transition
    public void a(ah ahVar) {
        super.a(ahVar);
        c(ahVar);
    }

    @Override // android.support.transition.Visibility, android.support.transition.Transition
    public void b(ah ahVar) {
        super.b(ahVar);
        c(ahVar);
    }

    @Override // android.support.transition.Visibility
    public Animator a(ViewGroup viewGroup, View view, ah ahVar, ah ahVar2) {
        if (ahVar2 == null) {
            return null;
        }
        Rect rect = (Rect) ahVar2.values.get("android:explode:screenBounds");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        a(viewGroup, rect, this.xB);
        int[] iArr = this.xB;
        return aj.a(view, ahVar2, rect.left, rect.top, translationX + iArr[0], translationY + iArr[1], translationX, translationY, xz);
    }

    @Override // android.support.transition.Visibility
    public Animator b(ViewGroup viewGroup, View view, ah ahVar, ah ahVar2) {
        float f;
        float f2;
        if (ahVar == null) {
            return null;
        }
        Rect rect = (Rect) ahVar.values.get("android:explode:screenBounds");
        int i = rect.left;
        int i2 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) ahVar.view.getTag(y.a.transition_position);
        if (iArr != null) {
            f = (iArr[0] - rect.left) + translationX;
            f2 = (iArr[1] - rect.top) + translationY;
            rect.offsetTo(iArr[0], iArr[1]);
        } else {
            f = translationX;
            f2 = translationY;
        }
        a(viewGroup, rect, this.xB);
        int[] iArr2 = this.xB;
        return aj.a(view, ahVar, i, i2, translationX, translationY, f + iArr2[0], f2 + iArr2[1], xA);
    }

    private void a(View view, Rect rect, int[] iArr) {
        int iCenterY;
        int width;
        view.getLocationOnScreen(this.xB);
        int[] iArr2 = this.xB;
        int i = iArr2[0];
        int i2 = iArr2[1];
        Rect epicenter = getEpicenter();
        if (epicenter == null) {
            width = (view.getWidth() / 2) + i + Math.round(view.getTranslationX());
            iCenterY = (view.getHeight() / 2) + i2 + Math.round(view.getTranslationY());
        } else {
            int iCenterX = epicenter.centerX();
            iCenterY = epicenter.centerY();
            width = iCenterX;
        }
        float fCenterX = rect.centerX() - width;
        float fCenterY = rect.centerY() - iCenterY;
        if (fCenterX == 0.0f && fCenterY == 0.0f) {
            fCenterX = ((float) (Math.random() * 2.0d)) - 1.0f;
            fCenterY = ((float) (Math.random() * 2.0d)) - 1.0f;
        }
        float fG = g(fCenterX, fCenterY);
        float fH = h(view, width - i, iCenterY - i2);
        iArr[0] = Math.round((fCenterX / fG) * fH);
        iArr[1] = Math.round(fH * (fCenterY / fG));
    }

    private static float h(View view, int i, int i2) {
        return g(Math.max(i, view.getWidth() - i), Math.max(i2, view.getHeight() - i2));
    }

    private static float g(float f, float f2) {
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }
}
