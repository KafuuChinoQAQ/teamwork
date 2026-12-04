package com.tencent.a.a.b.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    private final com.tencent.a.a.c.b bmF = new com.tencent.a.a.c.b();
    private int bmG = 0;

    public final int GN() {
        return this.bmG;
    }

    public final int GO() {
        int iIndexOfKey = this.bmF.indexOfKey(this.bmG);
        if (iIndexOfKey < 0) {
            return this.bmG;
        }
        return this.bmF.valueAt(iIndexOfKey);
    }

    public final void bo(int i, int i2) {
        this.bmF.put(i, i2);
    }

    public void reset() {
        this.bmF.clear();
        this.bmG = 0;
    }

    protected final void ij(int i) {
        this.bmG += i;
    }
}
