package android.support.transition;

import android.graphics.Rect;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class e extends bb {
    private float xy = 3.0f;

    @Override // android.support.transition.af
    public long a(ViewGroup viewGroup, Transition transition, ah ahVar, ah ahVar2) {
        int i;
        int iRound;
        int iCenterX;
        if (ahVar == null && ahVar2 == null) {
            return 0L;
        }
        if (ahVar2 == null || e(ahVar) == 0) {
            i = -1;
        } else {
            ahVar = ahVar2;
            i = 1;
        }
        int iF = f(ahVar);
        int iG = g(ahVar);
        Rect epicenter = transition.getEpicenter();
        if (epicenter != null) {
            iCenterX = epicenter.centerX();
            iRound = epicenter.centerY();
        } else {
            int[] iArr = new int[2];
            viewGroup.getLocationOnScreen(iArr);
            int iRound2 = Math.round(iArr[0] + (viewGroup.getWidth() / 2) + viewGroup.getTranslationX());
            iRound = Math.round(iArr[1] + (viewGroup.getHeight() / 2) + viewGroup.getTranslationY());
            iCenterX = iRound2;
        }
        float fC = c(iF, iG, iCenterX, iRound) / c(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight());
        long duration = transition.getDuration();
        if (duration < 0) {
            duration = 300;
        }
        return Math.round(((duration * ((long) i)) / this.xy) * fC);
    }

    private static float c(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }
}
