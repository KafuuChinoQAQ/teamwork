package com.airbnb.lottie.c.b;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private final float[] axR;
    private final int[] axS;

    public c(float[] fArr, int[] iArr) {
        this.axR = fArr;
        this.axS = iArr;
    }

    public float[] sI() {
        return this.axR;
    }

    public int[] getColors() {
        return this.axS;
    }

    public int getSize() {
        return this.axS.length;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void a(c cVar, c cVar2, float f) {
        if (cVar.axS.length != cVar2.axS.length) {
            throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + cVar.axS.length + " vs " + cVar2.axS.length + ")");
        }
        for (int i = 0; i < cVar.axS.length; i++) {
            this.axR[i] = com.airbnb.lottie.f.e.a(cVar.axR[i], cVar2.axR[i], f);
            this.axS[i] = com.airbnb.lottie.f.b.b(f, cVar.axS[i], cVar2.axS[i]);
        }
    }
}
