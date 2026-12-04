package android.support.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class ChangeScroll extends Transition {
    private static final String[] xf = {"android:changeScroll:x", "android:changeScroll:y"};

    public ChangeScroll() {
    }

    public ChangeScroll(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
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
    public String[] getTransitionProperties() {
        return xf;
    }

    private void c(ah ahVar) {
        ahVar.values.put("android:changeScroll:x", Integer.valueOf(ahVar.view.getScrollX()));
        ahVar.values.put("android:changeScroll:y", Integer.valueOf(ahVar.view.getScrollY()));
    }

    @Override // android.support.transition.Transition
    public Animator a(ViewGroup viewGroup, ah ahVar, ah ahVar2) {
        ObjectAnimator objectAnimatorOfInt;
        ObjectAnimator objectAnimatorOfInt2 = null;
        if (ahVar == null || ahVar2 == null) {
            return null;
        }
        View view = ahVar2.view;
        int iIntValue = ((Integer) ahVar.values.get("android:changeScroll:x")).intValue();
        int iIntValue2 = ((Integer) ahVar2.values.get("android:changeScroll:x")).intValue();
        int iIntValue3 = ((Integer) ahVar.values.get("android:changeScroll:y")).intValue();
        int iIntValue4 = ((Integer) ahVar2.values.get("android:changeScroll:y")).intValue();
        if (iIntValue != iIntValue2) {
            view.setScrollX(iIntValue);
            objectAnimatorOfInt = ObjectAnimator.ofInt(view, "scrollX", iIntValue, iIntValue2);
        } else {
            objectAnimatorOfInt = null;
        }
        if (iIntValue3 != iIntValue4) {
            view.setScrollY(iIntValue3);
            objectAnimatorOfInt2 = ObjectAnimator.ofInt(view, "scrollY", iIntValue3, iIntValue4);
        }
        return ag.a(objectAnimatorOfInt, objectAnimatorOfInt2);
    }
}
