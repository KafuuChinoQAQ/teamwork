package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class ChangeClipBounds extends Transition {
    private static final String[] wv = {"android:clipBounds:clip"};

    @Override // android.support.transition.Transition
    public String[] getTransitionProperties() {
        return wv;
    }

    public ChangeClipBounds() {
    }

    public ChangeClipBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void c(ah ahVar) {
        View view = ahVar.view;
        if (view.getVisibility() == 8) {
            return;
        }
        Rect rectAG = android.support.v4.view.t.aG(view);
        ahVar.values.put("android:clipBounds:clip", rectAG);
        if (rectAG == null) {
            ahVar.values.put("android:clipBounds:bounds", new Rect(0, 0, view.getWidth(), view.getHeight()));
        }
    }

    @Override // android.support.transition.Transition
    public void a(ah ahVar) {
        c(ahVar);
    }

    @Override // android.support.transition.Transition
    public void b(ah ahVar) {
        c(ahVar);
    }

    @Override // android.support.transition.Transition
    public Animator a(ViewGroup viewGroup, ah ahVar, ah ahVar2) {
        if (ahVar == null || ahVar2 == null || !ahVar.values.containsKey("android:clipBounds:clip") || !ahVar2.values.containsKey("android:clipBounds:clip")) {
            return null;
        }
        Rect rect = (Rect) ahVar.values.get("android:clipBounds:clip");
        Rect rect2 = (Rect) ahVar2.values.get("android:clipBounds:clip");
        boolean z = rect2 == null;
        if (rect == null && rect2 == null) {
            return null;
        }
        if (rect == null) {
            rect = (Rect) ahVar.values.get("android:clipBounds:bounds");
        } else if (rect2 == null) {
            rect2 = (Rect) ahVar2.values.get("android:clipBounds:bounds");
        }
        if (rect.equals(rect2)) {
            return null;
        }
        android.support.v4.view.t.f(ahVar2.view, rect);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(ahVar2.view, (Property<View, V>) au.Aw, (TypeEvaluator) new z(new Rect()), (Object[]) new Rect[]{rect, rect2});
        if (z) {
            final View view = ahVar2.view;
            objectAnimatorOfObject.addListener(new AnimatorListenerAdapter() { // from class: android.support.transition.ChangeClipBounds.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    android.support.v4.view.t.f(view, (Rect) null);
                }
            });
        }
        return objectAnimatorOfObject;
    }
}
