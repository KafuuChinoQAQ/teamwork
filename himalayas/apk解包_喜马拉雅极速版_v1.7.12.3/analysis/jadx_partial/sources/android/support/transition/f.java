package android.support.transition;

import android.animation.TypeEvaluator;

/* JADX INFO: loaded from: classes.dex */
class f implements TypeEvaluator<float[]> {
    private float[] xE;

    f(float[] fArr) {
        this.xE = fArr;
    }

    @Override // android.animation.TypeEvaluator
    public float[] evaluate(float f, float[] fArr, float[] fArr2) {
        float[] fArr3 = this.xE;
        if (fArr3 == null) {
            fArr3 = new float[fArr.length];
        }
        for (int i = 0; i < fArr3.length; i++) {
            float f2 = fArr[i];
            fArr3[i] = f2 + ((fArr2[i] - f2) * f);
        }
        return fArr3;
    }
}
