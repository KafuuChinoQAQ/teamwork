package android.support.design.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class ViewOffsetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    private int tA;
    private q ty;
    private int tz;

    public ViewOffsetBehavior() {
        this.tz = 0;
        this.tA = 0;
    }

    public ViewOffsetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.tz = 0;
        this.tA = 0;
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    public boolean a(CoordinatorLayout coordinatorLayout, V v, int i) {
        c(coordinatorLayout, v, i);
        if (this.ty == null) {
            this.ty = new q(v);
        }
        this.ty.dX();
        int i2 = this.tz;
        if (i2 != 0) {
            this.ty.Z(i2);
            this.tz = 0;
        }
        int i3 = this.tA;
        if (i3 == 0) {
            return true;
        }
        this.ty.aQ(i3);
        this.tA = 0;
        return true;
    }

    protected void c(CoordinatorLayout coordinatorLayout, V v, int i) {
        coordinatorLayout.h(v, i);
    }

    public boolean Z(int i) {
        q qVar = this.ty;
        if (qVar != null) {
            return qVar.Z(i);
        }
        this.tz = i;
        return false;
    }

    public int cn() {
        q qVar = this.ty;
        if (qVar != null) {
            return qVar.cn();
        }
        return 0;
    }
}
