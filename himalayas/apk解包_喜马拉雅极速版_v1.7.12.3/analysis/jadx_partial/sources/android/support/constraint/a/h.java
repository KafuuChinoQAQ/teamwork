package android.support.constraint.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class h {
    private static int gc = 1;
    private static int gd = 1;
    private static int ge = 1;
    private static int gf = 1;
    private static int gg = 1;
    public float gj;
    a gl;
    private String mName;
    public int id = -1;
    int gh = -1;
    public int gi = 0;
    float[] gk = new float[7];
    b[] gm = new b[8];
    int gn = 0;
    public int go = 0;

    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    static void aQ() {
        gd++;
    }

    public h(a aVar, String str) {
        this.gl = aVar;
    }

    public final void e(b bVar) {
        int i = 0;
        while (true) {
            int i2 = this.gn;
            if (i < i2) {
                if (this.gm[i] == bVar) {
                    return;
                } else {
                    i++;
                }
            } else {
                b[] bVarArr = this.gm;
                if (i2 >= bVarArr.length) {
                    this.gm = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.gm;
                int i3 = this.gn;
                bVarArr2[i3] = bVar;
                this.gn = i3 + 1;
                return;
            }
        }
    }

    public final void f(b bVar) {
        int i = this.gn;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.gm[i2] == bVar) {
                for (int i3 = 0; i3 < (i - i2) - 1; i3++) {
                    b[] bVarArr = this.gm;
                    int i4 = i2 + i3;
                    bVarArr[i4] = bVarArr[i4 + 1];
                }
                this.gn--;
                return;
            }
        }
    }

    public final void g(b bVar) {
        int i = this.gn;
        for (int i2 = 0; i2 < i; i2++) {
            this.gm[i2].fa.a(this.gm[i2], bVar, false);
        }
        this.gn = 0;
    }

    public void reset() {
        this.mName = null;
        this.gl = a.UNKNOWN;
        this.gi = 0;
        this.id = -1;
        this.gh = -1;
        this.gj = 0.0f;
        this.gn = 0;
        this.go = 0;
    }

    public void b(a aVar, String str) {
        this.gl = aVar;
    }

    public String toString() {
        return "" + this.mName;
    }
}
