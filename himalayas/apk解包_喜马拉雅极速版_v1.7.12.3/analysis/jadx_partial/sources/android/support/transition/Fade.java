package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class Fade extends Visibility {
    public Fade(int i) {
        setMode(i);
    }

    public Fade() {
    }

    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.yI);
        setMode(android.support.v4.content.a.c.a(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "fadingMode", 0, getMode()));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.support.transition.Visibility, android.support.transition.Transition
    public void a(ah ahVar) {
        super.a(ahVar);
        ahVar.values.put("android:fade:transitionAlpha", Float.valueOf(au.Y(ahVar.view)));
    }

    private Animator b(final View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        au.e(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, au.Av, f2);
        objectAnimatorOfFloat.addListener(new a(view));
        a(new ad() { // from class: android.support.transition.Fade.1
            @Override // android.support.transition.ad, android.support.transition.Transition.c
            public void a(Transition transition) {
                au.e(view, 1.0f);
                au.aa(view);
                transition.b(this);
            }
        });
        return objectAnimatorOfFloat;
    }

    @Override // android.support.transition.Visibility
    public Animator a(ViewGroup viewGroup, View view, ah ahVar, ah ahVar2) {
        float fA = a(ahVar, 0.0f);
        return b(view, fA != 1.0f ? fA : 0.0f, 1.0f);
    }

    @Override // android.support.transition.Visibility
    public Animator b(ViewGroup viewGroup, View view, ah ahVar, ah ahVar2) {
        au.Z(view);
        return b(view, a(ahVar, 1.0f), 0.0f);
    }

    private static float a(ah ahVar, float f) {
        Float f2;
        return (ahVar == null || (f2 = (Float) ahVar.values.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    private static class a extends AnimatorListenerAdapter {
        private final View mV;
        private boolean xD = false;

        a(View view) {
            this.mV = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (android.support.v4.view.t.ay(this.mV) && this.mV.getLayerType() == 0) {
                this.xD = true;
                this.mV.setLayerType(2, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            au.e(this.mV, 1.0f);
            if (this.xD) {
                this.mV.setLayerType(0, null);
            }
        }
    }
}
