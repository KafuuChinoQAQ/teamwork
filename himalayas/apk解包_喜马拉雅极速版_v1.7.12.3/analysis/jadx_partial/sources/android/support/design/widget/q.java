package android.support.design.widget;

import android.support.v4.view.t;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class q {
    private final View mV;
    private int tB;
    private int tC;
    private int tD;
    private int tE;

    public q(View view) {
        this.mV = view;
    }

    public void dX() {
        this.tB = this.mV.getTop();
        this.tC = this.mV.getLeft();
        dY();
    }

    private void dY() {
        View view = this.mV;
        t.t(view, this.tD - (view.getTop() - this.tB));
        View view2 = this.mV;
        t.u(view2, this.tE - (view2.getLeft() - this.tC));
    }

    public boolean Z(int i) {
        if (this.tD == i) {
            return false;
        }
        this.tD = i;
        dY();
        return true;
    }

    public boolean aQ(int i) {
        if (this.tE == i) {
            return false;
        }
        this.tE = i;
        dY();
        return true;
    }

    public int cn() {
        return this.tD;
    }

    public int dZ() {
        return this.tB;
    }
}
