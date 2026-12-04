package android.support.design.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.StateSet;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
final class n {
    private final ArrayList<a> ra = new ArrayList<>();
    private a rb = null;
    ValueAnimator rc = null;
    private final Animator.AnimatorListener rd = new AnimatorListenerAdapter() { // from class: android.support.design.widget.n.1
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (n.this.rc == animator) {
                n.this.rc = null;
            }
        }
    };

    n() {
    }

    public void a(int[] iArr, ValueAnimator valueAnimator) {
        a aVar = new a(iArr, valueAnimator);
        valueAnimator.addListener(this.rd);
        this.ra.add(aVar);
    }

    void f(int[] iArr) {
        a aVar;
        int size = this.ra.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                aVar = null;
                break;
            }
            aVar = this.ra.get(i);
            if (StateSet.stateSetMatches(aVar.rf, iArr)) {
                break;
            } else {
                i++;
            }
        }
        a aVar2 = this.rb;
        if (aVar == aVar2) {
            return;
        }
        if (aVar2 != null) {
            cancel();
        }
        this.rb = aVar;
        if (aVar != null) {
            a(aVar);
        }
    }

    private void a(a aVar) {
        this.rc = aVar.rg;
        this.rc.start();
    }

    private void cancel() {
        ValueAnimator valueAnimator = this.rc;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.rc = null;
        }
    }

    public void jumpToCurrentState() {
        ValueAnimator valueAnimator = this.rc;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.rc = null;
        }
    }

    static class a {
        final int[] rf;
        final ValueAnimator rg;

        a(int[] iArr, ValueAnimator valueAnimator) {
            this.rf = iArr;
            this.rg = valueAnimator;
        }
    }
}
