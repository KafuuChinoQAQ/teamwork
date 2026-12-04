package android.support.v7.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
abstract class a extends ViewGroup {
    protected final C0035a acR;
    protected final Context acS;
    protected ActionMenuView acT;
    protected ActionMenuPresenter acU;
    protected int acV;
    protected android.support.v4.view.x acW;
    private boolean acX;
    private boolean acY;

    protected static int c(int i, int i2, boolean z) {
        return z ? i - i2 : i + i2;
    }

    a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.acR = new C0035a();
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(android.support.v7.a.a.C0028a.actionBarPopupTheme, typedValue, true) && typedValue.resourceId != 0) {
            this.acS = new ContextThemeWrapper(context, typedValue.resourceId);
        } else {
            this.acS = context;
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, android.support.v7.a.a.j.ActionBar, android.support.v7.a.a.C0028a.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(android.support.v7.a.a.j.ActionBar_height, 0));
        typedArrayObtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.acU;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.onConfigurationChanged(configuration);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.acX = false;
        }
        if (!this.acX) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.acX = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.acX = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.acY = false;
        }
        if (!this.acY) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.acY = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.acY = false;
        }
        return true;
    }

    public void setContentHeight(int i) {
        this.acV = i;
        requestLayout();
    }

    public int getContentHeight() {
        return this.acV;
    }

    public int getAnimatedVisibility() {
        if (this.acW != null) {
            return this.acR.AN;
        }
        return getVisibility();
    }

    public android.support.v4.view.x d(int i, long j) {
        android.support.v4.view.x xVar = this.acW;
        if (xVar != null) {
            xVar.cancel();
        }
        if (i == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            android.support.v4.view.x xVarB = android.support.v4.view.t.ar(this).B(1.0f);
            xVarB.l(j);
            xVarB.a(this.acR.a(xVarB, i));
            return xVarB;
        }
        android.support.v4.view.x xVarB2 = android.support.v4.view.t.ar(this).B(0.0f);
        xVarB2.l(j);
        xVarB2.a(this.acR.a(xVarB2, i));
        return xVarB2;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            android.support.v4.view.x xVar = this.acW;
            if (xVar != null) {
                xVar.cancel();
            }
            super.setVisibility(i);
        }
    }

    public boolean showOverflowMenu() {
        ActionMenuPresenter actionMenuPresenter = this.acU;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.showOverflowMenu();
        }
        return false;
    }

    protected int a(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    protected int a(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = i2 + ((i3 - measuredHeight) / 2);
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    /* JADX INFO: renamed from: android.support.v7.widget.a$a, reason: collision with other inner class name */
    protected class C0035a implements android.support.v4.view.y {
        int AN;
        private boolean wT = false;

        protected C0035a() {
        }

        public C0035a a(android.support.v4.view.x xVar, int i) {
            a.this.acW = xVar;
            this.AN = i;
            return this;
        }

        @Override // android.support.v4.view.y
        public void aO(View view) {
            a.super.setVisibility(0);
            this.wT = false;
        }

        @Override // android.support.v4.view.y
        public void aP(View view) {
            if (this.wT) {
                return;
            }
            a aVar = a.this;
            aVar.acW = null;
            a.super.setVisibility(this.AN);
        }

        @Override // android.support.v4.view.y
        public void aQ(View view) {
            this.wT = true;
        }
    }
}
