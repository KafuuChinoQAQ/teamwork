package android.support.v7.widget;

/* JADX INFO: loaded from: classes.dex */
class ar {
    private int wV = 0;
    private int wX = 0;
    private int aow = Integer.MIN_VALUE;
    private int Lv = Integer.MIN_VALUE;
    private int aox = 0;
    private int aoy = 0;
    private boolean gK = false;
    private boolean aoz = false;

    ar() {
    }

    public int getLeft() {
        return this.wV;
    }

    public int getRight() {
        return this.wX;
    }

    public int getStart() {
        return this.gK ? this.wX : this.wV;
    }

    public int getEnd() {
        return this.gK ? this.wV : this.wX;
    }

    public void aQ(int i, int i2) {
        this.aow = i;
        this.Lv = i2;
        this.aoz = true;
        if (this.gK) {
            if (i2 != Integer.MIN_VALUE) {
                this.wV = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.wX = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.wV = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.wX = i2;
        }
    }

    public void aR(int i, int i2) {
        this.aoz = false;
        if (i != Integer.MIN_VALUE) {
            this.aox = i;
            this.wV = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.aoy = i2;
            this.wX = i2;
        }
    }

    public void aI(boolean z) {
        if (z == this.gK) {
            return;
        }
        this.gK = z;
        if (!this.aoz) {
            this.wV = this.aox;
            this.wX = this.aoy;
            return;
        }
        if (z) {
            int i = this.Lv;
            if (i == Integer.MIN_VALUE) {
                i = this.aox;
            }
            this.wV = i;
            int i2 = this.aow;
            if (i2 == Integer.MIN_VALUE) {
                i2 = this.aoy;
            }
            this.wX = i2;
            return;
        }
        int i3 = this.aow;
        if (i3 == Integer.MIN_VALUE) {
            i3 = this.aox;
        }
        this.wV = i3;
        int i4 = this.Lv;
        if (i4 == Integer.MIN_VALUE) {
            i4 = this.aoy;
        }
        this.wX = i4;
    }
}
