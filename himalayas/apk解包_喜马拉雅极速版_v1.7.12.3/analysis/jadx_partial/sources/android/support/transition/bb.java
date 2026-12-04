package android.support.transition;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class bb extends af {
    private static final String[] AX = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};

    @Override // android.support.transition.af
    public void c(ah ahVar) {
        View view = ahVar.view;
        Integer numValueOf = (Integer) ahVar.values.get("android:visibility:visibility");
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(view.getVisibility());
        }
        ahVar.values.put("android:visibilityPropagation:visibility", numValueOf);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        iArr[0] = iArr[0] + Math.round(view.getTranslationX());
        iArr[0] = iArr[0] + (view.getWidth() / 2);
        iArr[1] = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iArr[1] + (view.getHeight() / 2);
        ahVar.values.put("android:visibilityPropagation:center", iArr);
    }

    @Override // android.support.transition.af
    public String[] getPropagationProperties() {
        return AX;
    }

    public int e(ah ahVar) {
        Integer num;
        if (ahVar == null || (num = (Integer) ahVar.values.get("android:visibilityPropagation:visibility")) == null) {
            return 8;
        }
        return num.intValue();
    }

    public int f(ah ahVar) {
        return a(ahVar, 0);
    }

    public int g(ah ahVar) {
        return a(ahVar, 1);
    }

    private static int a(ah ahVar, int i) {
        int[] iArr;
        if (ahVar == null || (iArr = (int[]) ahVar.values.get("android:visibilityPropagation:center")) == null) {
            return -1;
        }
        return iArr[i];
    }
}
