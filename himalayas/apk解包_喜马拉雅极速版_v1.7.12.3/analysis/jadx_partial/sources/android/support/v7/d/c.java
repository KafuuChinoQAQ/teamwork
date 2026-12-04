package android.support.v7.d;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final c YC = new c();
    public static final c YD;
    public static final c YE;
    public static final c YF;
    public static final c YG;
    public static final c YH;
    final float[] YI = new float[3];
    final float[] YJ = new float[3];
    final float[] YK = new float[3];
    boolean YL = true;

    static {
        f(YC);
        g(YC);
        YD = new c();
        e(YD);
        g(YD);
        YE = new c();
        d(YE);
        g(YE);
        YF = new c();
        f(YF);
        h(YF);
        YG = new c();
        e(YG);
        h(YG);
        YH = new c();
        d(YH);
        h(YH);
    }

    c() {
        d(this.YI);
        d(this.YJ);
        ky();
    }

    public float kp() {
        return this.YI[0];
    }

    public float kq() {
        return this.YI[1];
    }

    public float kr() {
        return this.YI[2];
    }

    public float ks() {
        return this.YJ[0];
    }

    public float kt() {
        return this.YJ[1];
    }

    public float ku() {
        return this.YJ[2];
    }

    public float kv() {
        return this.YK[0];
    }

    public float kw() {
        return this.YK[1];
    }

    public float kx() {
        return this.YK[2];
    }

    public boolean isExclusive() {
        return this.YL;
    }

    private static void d(float[] fArr) {
        fArr[0] = 0.0f;
        fArr[1] = 0.5f;
        fArr[2] = 1.0f;
    }

    private void ky() {
        float[] fArr = this.YK;
        fArr[0] = 0.24f;
        fArr[1] = 0.52f;
        fArr[2] = 0.24f;
    }

    void kz() {
        int length = this.YK.length;
        float f = 0.0f;
        for (int i = 0; i < length; i++) {
            float f2 = this.YK[i];
            if (f2 > 0.0f) {
                f += f2;
            }
        }
        if (f != 0.0f) {
            int length2 = this.YK.length;
            for (int i2 = 0; i2 < length2; i2++) {
                float[] fArr = this.YK;
                if (fArr[i2] > 0.0f) {
                    fArr[i2] = fArr[i2] / f;
                }
            }
        }
    }

    private static void d(c cVar) {
        float[] fArr = cVar.YJ;
        fArr[1] = 0.26f;
        fArr[2] = 0.45f;
    }

    private static void e(c cVar) {
        float[] fArr = cVar.YJ;
        fArr[0] = 0.3f;
        fArr[1] = 0.5f;
        fArr[2] = 0.7f;
    }

    private static void f(c cVar) {
        float[] fArr = cVar.YJ;
        fArr[0] = 0.55f;
        fArr[1] = 0.74f;
    }

    private static void g(c cVar) {
        float[] fArr = cVar.YI;
        fArr[0] = 0.35f;
        fArr[1] = 1.0f;
    }

    private static void h(c cVar) {
        float[] fArr = cVar.YI;
        fArr[1] = 0.3f;
        fArr[2] = 0.4f;
    }
}
