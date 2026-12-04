package android.support.v4.view;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class m {
    private final ViewGroup LT;
    private int LU;

    public m(ViewGroup viewGroup) {
        this.LT = viewGroup;
    }

    public void onNestedScrollAccepted(View view, View view2, int i) {
        b(view, view2, i, 0);
    }

    public void b(View view, View view2, int i, int i2) {
        this.LU = i;
    }

    public int getNestedScrollAxes() {
        return this.LU;
    }

    public void onStopNestedScroll(View view) {
        m(view, 0);
    }

    public void m(View view, int i) {
        this.LU = 0;
    }
}
