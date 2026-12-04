package android.support.v4.view.b;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
abstract class d implements Interpolator {
    private final float OV;
    private final float[] xr;

    protected d(float[] fArr) {
        this.xr = fArr;
        this.OV = 1.0f / (this.xr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.xr;
        int iMin = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f2 = this.OV;
        float f3 = (f - (iMin * f2)) / f2;
        float[] fArr2 = this.xr;
        return fArr2[iMin] + (f3 * (fArr2[iMin + 1] - fArr2[iMin]));
    }
}
