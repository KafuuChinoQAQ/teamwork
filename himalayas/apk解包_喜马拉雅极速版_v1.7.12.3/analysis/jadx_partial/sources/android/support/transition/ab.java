package android.support.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class ab extends bb {
    private float xy = 3.0f;
    private int yu = 80;

    public void setSide(int i) {
        this.yu = i;
    }

    @Override // android.support.transition.af
    public long a(ViewGroup viewGroup, Transition transition, ah ahVar, ah ahVar2) {
        int i;
        int iCenterX;
        int iCenterY;
        ah ahVar3 = ahVar;
        if (ahVar3 == null && ahVar2 == null) {
            return 0L;
        }
        Rect epicenter = transition.getEpicenter();
        if (ahVar2 == null || e(ahVar3) == 0) {
            i = -1;
        } else {
            ahVar3 = ahVar2;
            i = 1;
        }
        int iF = f(ahVar3);
        int iG = g(ahVar3);
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        int iRound = iArr[0] + Math.round(viewGroup.getTranslationX());
        int iRound2 = iArr[1] + Math.round(viewGroup.getTranslationY());
        int width = iRound + viewGroup.getWidth();
        int height = iRound2 + viewGroup.getHeight();
        if (epicenter != null) {
            iCenterX = epicenter.centerX();
            iCenterY = epicenter.centerY();
        } else {
            iCenterX = (iRound + width) / 2;
            iCenterY = (iRound2 + height) / 2;
        }
        float fA = a(viewGroup, iF, iG, iCenterX, iCenterY, iRound, iRound2, width, height) / g(viewGroup);
        long duration = transition.getDuration();
        if (duration < 0) {
            duration = 300;
        }
        return Math.round(((duration * ((long) i)) / this.xy) * fA);
    }

    private int a(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = this.yu;
        if (i9 == 8388611) {
            i9 = android.support.v4.view.t.al(view) == 1 ? 5 : 3;
        } else if (i9 == 8388613) {
            i9 = android.support.v4.view.t.al(view) == 1 ? 3 : 5;
        }
        if (i9 == 3) {
            return (i7 - i) + Math.abs(i4 - i2);
        }
        if (i9 == 5) {
            return (i - i5) + Math.abs(i4 - i2);
        }
        if (i9 == 48) {
            return (i8 - i2) + Math.abs(i3 - i);
        }
        if (i9 != 80) {
            return 0;
        }
        return (i2 - i6) + Math.abs(i3 - i);
    }

    private int g(ViewGroup viewGroup) {
        int i = this.yu;
        if (i == 3 || i == 5 || i == 8388611 || i == 8388613) {
            return viewGroup.getWidth();
        }
        return viewGroup.getHeight();
    }
}
