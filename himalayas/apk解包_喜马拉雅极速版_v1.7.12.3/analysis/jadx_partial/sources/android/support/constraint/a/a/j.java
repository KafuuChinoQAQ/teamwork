package android.support.constraint.a.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class j extends f {
    protected f[] jH = new f[4];
    protected int gG = 0;

    public void f(f fVar) {
        int i = this.gG + 1;
        f[] fVarArr = this.jH;
        if (i > fVarArr.length) {
            this.jH = (f[]) Arrays.copyOf(fVarArr, fVarArr.length * 2);
        }
        f[] fVarArr2 = this.jH;
        int i2 = this.gG;
        fVarArr2[i2] = fVar;
        this.gG = i2 + 1;
    }

    public void bP() {
        this.gG = 0;
    }
}
