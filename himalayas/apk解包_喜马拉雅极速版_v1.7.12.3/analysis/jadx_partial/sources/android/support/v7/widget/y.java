package android.support.v7.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class y {
    final b ahx;
    final a ahy = new a();
    final List<View> ahz = new ArrayList();

    interface b {
        void addView(View view, int i);

        void attachViewToParent(View view, int i, ViewGroup.LayoutParams layoutParams);

        RecyclerView.v bJ(View view);

        void bK(View view);

        void bL(View view);

        void detachViewFromParent(int i);

        View getChildAt(int i);

        int getChildCount();

        int indexOfChild(View view);

        void removeAllViews();

        void removeViewAt(int i);
    }

    y(b bVar) {
        this.ahx = bVar;
    }

    private void bD(View view) {
        this.ahz.add(view);
        this.ahx.bK(view);
    }

    private boolean bE(View view) {
        if (!this.ahz.remove(view)) {
            return false;
        }
        this.ahx.bL(view);
        return true;
    }

    void j(View view, boolean z) {
        a(view, -1, z);
    }

    void a(View view, int i, boolean z) {
        int iDE;
        if (i < 0) {
            iDE = this.ahx.getChildCount();
        } else {
            iDE = dE(i);
        }
        this.ahy.q(iDE, z);
        if (z) {
            bD(view);
        }
        this.ahx.addView(view, iDE);
    }

    private int dE(int i) {
        if (i < 0) {
            return -1;
        }
        int childCount = this.ahx.getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int iDI = i - (i2 - this.ahy.dI(i2));
            if (iDI == 0) {
                while (this.ahy.get(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iDI;
        }
        return -1;
    }

    void removeView(View view) {
        int iIndexOfChild = this.ahx.indexOfChild(view);
        if (iIndexOfChild < 0) {
            return;
        }
        if (this.ahy.dH(iIndexOfChild)) {
            bE(view);
        }
        this.ahx.removeViewAt(iIndexOfChild);
    }

    void removeViewAt(int i) {
        int iDE = dE(i);
        View childAt = this.ahx.getChildAt(iDE);
        if (childAt == null) {
            return;
        }
        if (this.ahy.dH(iDE)) {
            bE(childAt);
        }
        this.ahx.removeViewAt(iDE);
    }

    View getChildAt(int i) {
        return this.ahx.getChildAt(dE(i));
    }

    void ng() {
        this.ahy.reset();
        for (int size = this.ahz.size() - 1; size >= 0; size--) {
            this.ahx.bL(this.ahz.get(size));
            this.ahz.remove(size);
        }
        this.ahx.removeAllViews();
    }

    View dF(int i) {
        int size = this.ahz.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.ahz.get(i2);
            RecyclerView.v vVarBJ = this.ahx.bJ(view);
            if (vVarBJ.getLayoutPosition() == i && !vVarBJ.isInvalid() && !vVarBJ.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    void a(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int iDE;
        if (i < 0) {
            iDE = this.ahx.getChildCount();
        } else {
            iDE = dE(i);
        }
        this.ahy.q(iDE, z);
        if (z) {
            bD(view);
        }
        this.ahx.attachViewToParent(view, iDE, layoutParams);
    }

    int getChildCount() {
        return this.ahx.getChildCount() - this.ahz.size();
    }

    int nh() {
        return this.ahx.getChildCount();
    }

    View dG(int i) {
        return this.ahx.getChildAt(i);
    }

    void detachViewFromParent(int i) {
        int iDE = dE(i);
        this.ahy.dH(iDE);
        this.ahx.detachViewFromParent(iDE);
    }

    int indexOfChild(View view) {
        int iIndexOfChild = this.ahx.indexOfChild(view);
        if (iIndexOfChild == -1 || this.ahy.get(iIndexOfChild)) {
            return -1;
        }
        return iIndexOfChild - this.ahy.dI(iIndexOfChild);
    }

    boolean bF(View view) {
        return this.ahz.contains(view);
    }

    void bG(View view) {
        int iIndexOfChild = this.ahx.indexOfChild(view);
        if (iIndexOfChild < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        this.ahy.set(iIndexOfChild);
        bD(view);
    }

    void bH(View view) {
        int iIndexOfChild = this.ahx.indexOfChild(view);
        if (iIndexOfChild < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (!this.ahy.get(iIndexOfChild)) {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
        this.ahy.clear(iIndexOfChild);
        bE(view);
    }

    public String toString() {
        return this.ahy.toString() + ", hidden list:" + this.ahz.size();
    }

    boolean bI(View view) {
        int iIndexOfChild = this.ahx.indexOfChild(view);
        if (iIndexOfChild == -1) {
            bE(view);
            return true;
        }
        if (!this.ahy.get(iIndexOfChild)) {
            return false;
        }
        this.ahy.dH(iIndexOfChild);
        bE(view);
        this.ahx.removeViewAt(iIndexOfChild);
        return true;
    }

    static class a {
        long ahA = 0;
        a ahB;

        a() {
        }

        void set(int i) {
            if (i >= 64) {
                ni();
                this.ahB.set(i - 64);
            } else {
                this.ahA |= 1 << i;
            }
        }

        private void ni() {
            if (this.ahB == null) {
                this.ahB = new a();
            }
        }

        void clear(int i) {
            if (i >= 64) {
                a aVar = this.ahB;
                if (aVar != null) {
                    aVar.clear(i - 64);
                    return;
                }
                return;
            }
            this.ahA &= (1 << i) ^ (-1);
        }

        boolean get(int i) {
            if (i < 64) {
                return (this.ahA & (1 << i)) != 0;
            }
            ni();
            return this.ahB.get(i - 64);
        }

        void reset() {
            this.ahA = 0L;
            a aVar = this.ahB;
            if (aVar != null) {
                aVar.reset();
            }
        }

        void q(int i, boolean z) {
            if (i >= 64) {
                ni();
                this.ahB.q(i - 64, z);
                return;
            }
            boolean z2 = (this.ahA & Long.MIN_VALUE) != 0;
            long j = (1 << i) - 1;
            long j2 = this.ahA;
            this.ahA = ((j2 & (j ^ (-1))) << 1) | (j2 & j);
            if (z) {
                set(i);
            } else {
                clear(i);
            }
            if (z2 || this.ahB != null) {
                ni();
                this.ahB.q(0, z2);
            }
        }

        boolean dH(int i) {
            if (i >= 64) {
                ni();
                return this.ahB.dH(i - 64);
            }
            long j = 1 << i;
            boolean z = (this.ahA & j) != 0;
            this.ahA &= j ^ (-1);
            long j2 = j - 1;
            long j3 = this.ahA;
            this.ahA = Long.rotateRight(j3 & (j2 ^ (-1)), 1) | (j3 & j2);
            a aVar = this.ahB;
            if (aVar != null) {
                if (aVar.get(0)) {
                    set(63);
                }
                this.ahB.dH(0);
            }
            return z;
        }

        int dI(int i) {
            a aVar = this.ahB;
            if (aVar == null) {
                if (i >= 64) {
                    return Long.bitCount(this.ahA);
                }
                return Long.bitCount(this.ahA & ((1 << i) - 1));
            }
            if (i < 64) {
                return Long.bitCount(this.ahA & ((1 << i) - 1));
            }
            return aVar.dI(i - 64) + Long.bitCount(this.ahA);
        }

        public String toString() {
            if (this.ahB == null) {
                return Long.toBinaryString(this.ahA);
            }
            return this.ahB.toString() + "xx" + Long.toBinaryString(this.ahA);
        }
    }
}
