package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class aj {
    static Animator a(View view, ah ahVar, int i, int i2, float f, float f2, float f3, float f4, TimeInterpolator timeInterpolator) {
        float f5;
        float f6;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) ahVar.view.getTag(y.a.transition_position);
        if (iArr != null) {
            f5 = (iArr[0] - i) + translationX;
            f6 = (iArr[1] - i2) + translationY;
        } else {
            f5 = f;
            f6 = f2;
        }
        int iRound = i + Math.round(f5 - translationX);
        int iRound2 = i2 + Math.round(f6 - translationY);
        view.setTranslationX(f5);
        view.setTranslationY(f6);
        if (f5 == f3 && f6 == f4) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f5, f3), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f6, f4));
        a aVar = new a(view, ahVar.view, iRound, iRound2, translationX, translationY);
        objectAnimatorOfPropertyValuesHolder.addListener(aVar);
        android.support.transition.a.a(objectAnimatorOfPropertyValuesHolder, aVar);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }

    private static class a extends AnimatorListenerAdapter {
        private final float Aa;
        private final View zS;
        private final View zT;
        private final int zU;
        private final int zV;
        private int[] zW;
        private float zX;
        private float zY;
        private final float zZ;

        private a(View view, View view2, int i, int i2, float f, float f2) {
            this.zT = view;
            this.zS = view2;
            this.zU = i - Math.round(this.zT.getTranslationX());
            this.zV = i2 - Math.round(this.zT.getTranslationY());
            this.zZ = f;
            this.Aa = f2;
            this.zW = (int[]) this.zS.getTag(y.a.transition_position);
            if (this.zW != null) {
                this.zS.setTag(y.a.transition_position, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.zW == null) {
                this.zW = new int[2];
            }
            this.zW[0] = Math.round(this.zU + this.zT.getTranslationX());
            this.zW[1] = Math.round(this.zV + this.zT.getTranslationY());
            this.zS.setTag(y.a.transition_position, this.zW);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.zT.setTranslationX(this.zZ);
            this.zT.setTranslationY(this.Aa);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.zX = this.zT.getTranslationX();
            this.zY = this.zT.getTranslationY();
            this.zT.setTranslationX(this.zZ);
            this.zT.setTranslationY(this.Aa);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.zT.setTranslationX(this.zX);
            this.zT.setTranslationY(this.zY);
        }
    }
}
