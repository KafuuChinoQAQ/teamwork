package android.support.design.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.v4.view.ab;
import android.support.v4.view.n;
import android.support.v4.view.t;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class ScrimInsetsFrameLayout extends FrameLayout {
    Drawable ln;
    Rect lo;
    private Rect lp;

    protected void b(ab abVar) {
    }

    public ScrimInsetsFrameLayout(Context context) {
        this(context, null);
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.lp = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.design.a.k.ScrimInsetsFrameLayout, i, android.support.design.a.j.Widget_Design_ScrimInsetsFrameLayout);
        this.ln = typedArrayObtainStyledAttributes.getDrawable(android.support.design.a.k.ScrimInsetsFrameLayout_insetForeground);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(true);
        t.a(this, new n() { // from class: android.support.design.internal.ScrimInsetsFrameLayout.1
            @Override // android.support.v4.view.n
            public ab a(View view, ab abVar) {
                if (ScrimInsetsFrameLayout.this.lo == null) {
                    ScrimInsetsFrameLayout.this.lo = new Rect();
                }
                ScrimInsetsFrameLayout.this.lo.set(abVar.getSystemWindowInsetLeft(), abVar.getSystemWindowInsetTop(), abVar.getSystemWindowInsetRight(), abVar.getSystemWindowInsetBottom());
                ScrimInsetsFrameLayout.this.b(abVar);
                ScrimInsetsFrameLayout.this.setWillNotDraw(!abVar.hasSystemWindowInsets() || ScrimInsetsFrameLayout.this.ln == null);
                t.aj(ScrimInsetsFrameLayout.this);
                return abVar.hU();
            }
        });
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.lo == null || this.ln == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        this.lp.set(0, 0, width, this.lo.top);
        this.ln.setBounds(this.lp);
        this.ln.draw(canvas);
        this.lp.set(0, height - this.lo.bottom, width, height);
        this.ln.setBounds(this.lp);
        this.ln.draw(canvas);
        this.lp.set(0, this.lo.top, this.lo.left, height - this.lo.bottom);
        this.ln.setBounds(this.lp);
        this.ln.draw(canvas);
        this.lp.set(width - this.lo.right, this.lo.top, width, height - this.lo.bottom);
        this.ln.setBounds(this.lp);
        this.ln.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.ln;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.ln;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }
}
