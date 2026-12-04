package android.support.v4.view;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public class j {
    private ViewParent LP;
    private ViewParent LQ;
    private boolean LR;
    private int[] LS;
    private final View mV;

    public j(View view) {
        this.mV = view;
    }

    public void setNestedScrollingEnabled(boolean z) {
        if (this.LR) {
            t.aD(this.mV);
        }
        this.LR = z;
    }

    public boolean isNestedScrollingEnabled() {
        return this.LR;
    }

    public boolean hasNestedScrollingParent() {
        return bQ(0);
    }

    public boolean bQ(int i) {
        return bS(i) != null;
    }

    public boolean startNestedScroll(int i) {
        return E(i, 0);
    }

    public boolean E(int i, int i2) {
        if (bQ(i2)) {
            return true;
        }
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        View view = this.mV;
        for (ViewParent parent = this.mV.getParent(); parent != null; parent = parent.getParent()) {
            if (w.a(parent, view, this.mV, i, i2)) {
                a(i2, parent);
                w.b(parent, view, this.mV, i, i2);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    public void stopNestedScroll() {
        bR(0);
    }

    public void bR(int i) {
        ViewParent viewParentBS = bS(i);
        if (viewParentBS != null) {
            w.a(viewParentBS, this.mV, i);
            a(i, null);
        }
    }

    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return a(i, i2, i3, i4, iArr, 0);
    }

    public boolean a(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        ViewParent viewParentBS;
        int i6;
        int i7;
        if (!isNestedScrollingEnabled() || (viewParentBS = bS(i5)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.mV.getLocationInWindow(iArr);
            i6 = iArr[0];
            i7 = iArr[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        w.a(viewParentBS, this.mV, i, i2, i3, i4, i5);
        if (iArr != null) {
            this.mV.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i6;
            iArr[1] = iArr[1] - i7;
        }
        return true;
    }

    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return a(i, i2, iArr, iArr2, 0);
    }

    public boolean a(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent viewParentBS;
        int i4;
        int i5;
        if (!isNestedScrollingEnabled() || (viewParentBS = bS(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
            return false;
        }
        if (iArr2 != null) {
            this.mV.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            if (this.LS == null) {
                this.LS = new int[2];
            }
            iArr = this.LS;
        }
        iArr[0] = 0;
        iArr[1] = 0;
        w.a(viewParentBS, this.mV, i, i2, iArr, i3);
        if (iArr2 != null) {
            this.mV.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        ViewParent viewParentBS;
        if (!isNestedScrollingEnabled() || (viewParentBS = bS(0)) == null) {
            return false;
        }
        return w.a(viewParentBS, this.mV, f, f2, z);
    }

    public boolean dispatchNestedPreFling(float f, float f2) {
        ViewParent viewParentBS;
        if (!isNestedScrollingEnabled() || (viewParentBS = bS(0)) == null) {
            return false;
        }
        return w.a(viewParentBS, this.mV, f, f2);
    }

    private ViewParent bS(int i) {
        switch (i) {
            case 0:
                return this.LP;
            case 1:
                return this.LQ;
            default:
                return null;
        }
    }

    private void a(int i, ViewParent viewParent) {
        switch (i) {
            case 0:
                this.LP = viewParent;
                break;
            case 1:
                this.LQ = viewParent;
                break;
        }
    }
}
