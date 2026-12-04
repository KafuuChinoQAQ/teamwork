package android.support.design.widget;

import android.content.Context;
import android.graphics.Rect;
import android.support.v4.view.ab;
import android.support.v4.view.t;
import android.util.AttributeSet;
import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class HeaderScrollingViewBehavior extends ViewOffsetBehavior<View> {
    final Rect qv;
    final Rect qw;
    private int qx;
    private int qy;

    private static int au(int i) {
        if (i == 0) {
            return 8388659;
        }
        return i;
    }

    abstract View f(List<View> list);

    float j(View view) {
        return 1.0f;
    }

    public HeaderScrollingViewBehavior() {
        this.qv = new Rect();
        this.qw = new Rect();
        this.qx = 0;
    }

    public HeaderScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.qv = new Rect();
        this.qw = new Rect();
        this.qx = 0;
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    public boolean a(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        View viewF;
        int i5 = view.getLayoutParams().height;
        if ((i5 != -1 && i5 != -2) || (viewF = f(coordinatorLayout.x(view))) == null) {
            return false;
        }
        if (t.ax(viewF) && !t.ax(view)) {
            t.f(view, true);
            if (t.ax(view)) {
                view.requestLayout();
                return true;
            }
        }
        int size = View.MeasureSpec.getSize(i3);
        if (size == 0) {
            size = coordinatorLayout.getHeight();
        }
        coordinatorLayout.e(view, i, i2, View.MeasureSpec.makeMeasureSpec((size - viewF.getMeasuredHeight()) + k(viewF), i5 == -1 ? 1073741824 : Integer.MIN_VALUE), i4);
        return true;
    }

    @Override // android.support.design.widget.ViewOffsetBehavior
    protected void c(CoordinatorLayout coordinatorLayout, View view, int i) {
        View viewF = f(coordinatorLayout.x(view));
        if (viewF != null) {
            CoordinatorLayout.d dVar = (CoordinatorLayout.d) view.getLayoutParams();
            Rect rect = this.qv;
            rect.set(coordinatorLayout.getPaddingLeft() + dVar.leftMargin, viewF.getBottom() + dVar.topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - dVar.rightMargin, ((coordinatorLayout.getHeight() + viewF.getBottom()) - coordinatorLayout.getPaddingBottom()) - dVar.bottomMargin);
            ab lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null && t.ax(coordinatorLayout) && !t.ax(view)) {
                rect.left += lastWindowInsets.getSystemWindowInsetLeft();
                rect.right -= lastWindowInsets.getSystemWindowInsetRight();
            }
            Rect rect2 = this.qw;
            android.support.v4.view.c.apply(au(dVar.gravity), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i);
            int iB = B(viewF);
            view.layout(rect2.left, rect2.top - iB, rect2.right, rect2.bottom - iB);
            this.qx = rect2.top - viewF.getBottom();
            return;
        }
        super.c(coordinatorLayout, view, i);
        this.qx = 0;
    }

    final int B(View view) {
        if (this.qy == 0) {
            return 0;
        }
        float fJ = j(view);
        int i = this.qy;
        return android.support.v4.c.a.d((int) (fJ * i), 0, i);
    }

    int k(View view) {
        return view.getMeasuredHeight();
    }

    final int dz() {
        return this.qx;
    }

    public final void aD(int i) {
        this.qy = i;
    }

    public final int dA() {
        return this.qy;
    }
}
