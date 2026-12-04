package android.support.v7.g;

/* JADX INFO: loaded from: classes.dex */
public class b implements d {
    final d YN;
    int YO = 0;
    int YP = -1;
    int YQ = -1;
    Object YR = null;

    public b(d dVar) {
        this.YN = dVar;
    }

    public void kA() {
        int i = this.YO;
        if (i == 0) {
            return;
        }
        switch (i) {
            case 1:
                this.YN.S(this.YP, this.YQ);
                break;
            case 2:
                this.YN.T(this.YP, this.YQ);
                break;
            case 3:
                this.YN.a(this.YP, this.YQ, this.YR);
                break;
        }
        this.YR = null;
        this.YO = 0;
    }

    @Override // android.support.v7.g.d
    public void S(int i, int i2) {
        int i3;
        if (this.YO == 1 && i >= (i3 = this.YP)) {
            int i4 = this.YQ;
            if (i <= i3 + i4) {
                this.YQ = i4 + i2;
                this.YP = Math.min(i, i3);
                return;
            }
        }
        kA();
        this.YP = i;
        this.YQ = i2;
        this.YO = 1;
    }

    @Override // android.support.v7.g.d
    public void T(int i, int i2) {
        int i3;
        if (this.YO == 2 && (i3 = this.YP) >= i && i3 <= i + i2) {
            this.YQ += i2;
            this.YP = i;
        } else {
            kA();
            this.YP = i;
            this.YQ = i2;
            this.YO = 2;
        }
    }

    @Override // android.support.v7.g.d
    public void U(int i, int i2) {
        kA();
        this.YN.U(i, i2);
    }

    @Override // android.support.v7.g.d
    public void a(int i, int i2, Object obj) {
        int i3;
        if (this.YO == 3) {
            int i4 = this.YP;
            int i5 = this.YQ;
            if (i <= i4 + i5 && (i3 = i + i2) >= i4 && this.YR == obj) {
                this.YP = Math.min(i, i4);
                this.YQ = Math.max(i5 + i4, i3) - this.YP;
                return;
            }
        }
        kA();
        this.YP = i;
        this.YQ = i2;
        this.YR = obj;
        this.YO = 3;
    }
}
