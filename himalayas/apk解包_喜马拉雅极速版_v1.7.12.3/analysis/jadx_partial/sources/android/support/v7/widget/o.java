package android.support.v7.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* JADX INFO: loaded from: classes.dex */
class o extends n {
    private final SeekBar agr;
    private Drawable ags;
    private ColorStateList agt;
    private PorterDuff.Mode agu;
    private boolean agv;
    private boolean agw;

    o(SeekBar seekBar) {
        super(seekBar);
        this.agt = null;
        this.agu = null;
        this.agv = false;
        this.agw = false;
        this.agr = seekBar;
    }

    @Override // android.support.v7.widget.n
    void a(AttributeSet attributeSet, int i) {
        super.a(attributeSet, i);
        be beVarA = be.a(this.agr.getContext(), attributeSet, android.support.v7.a.a.j.AppCompatSeekBar, i, 0);
        Drawable drawableES = beVarA.eS(android.support.v7.a.a.j.AppCompatSeekBar_android_thumb);
        if (drawableES != null) {
            this.agr.setThumb(drawableES);
        }
        setTickMark(beVarA.getDrawable(android.support.v7.a.a.j.AppCompatSeekBar_tickMark));
        if (beVarA.hasValue(android.support.v7.a.a.j.AppCompatSeekBar_tickMarkTintMode)) {
            this.agu = ad.a(beVarA.getInt(android.support.v7.a.a.j.AppCompatSeekBar_tickMarkTintMode, -1), this.agu);
            this.agw = true;
        }
        if (beVarA.hasValue(android.support.v7.a.a.j.AppCompatSeekBar_tickMarkTint)) {
            this.agt = beVarA.getColorStateList(android.support.v7.a.a.j.AppCompatSeekBar_tickMarkTint);
            this.agv = true;
        }
        beVarA.recycle();
        mT();
    }

    void setTickMark(Drawable drawable) {
        Drawable drawable2 = this.ags;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.ags = drawable;
        if (drawable != null) {
            drawable.setCallback(this.agr);
            android.support.v4.a.a.a.b(drawable, android.support.v4.view.t.al(this.agr));
            if (drawable.isStateful()) {
                drawable.setState(this.agr.getDrawableState());
            }
            mT();
        }
        this.agr.invalidate();
    }

    private void mT() {
        if (this.ags != null) {
            if (this.agv || this.agw) {
                this.ags = android.support.v4.a.a.a.k(this.ags.mutate());
                if (this.agv) {
                    android.support.v4.a.a.a.a(this.ags, this.agt);
                }
                if (this.agw) {
                    android.support.v4.a.a.a.a(this.ags, this.agu);
                }
                if (this.ags.isStateful()) {
                    this.ags.setState(this.agr.getDrawableState());
                }
            }
        }
    }

    void jumpDrawablesToCurrentState() {
        Drawable drawable = this.ags;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void drawableStateChanged() {
        Drawable drawable = this.ags;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.agr.getDrawableState())) {
            this.agr.invalidateDrawable(drawable);
        }
    }

    void d(Canvas canvas) {
        if (this.ags != null) {
            int max = this.agr.getMax();
            if (max > 1) {
                int intrinsicWidth = this.ags.getIntrinsicWidth();
                int intrinsicHeight = this.ags.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.ags.setBounds(-i, -i2, i, i2);
                float width = ((this.agr.getWidth() - this.agr.getPaddingLeft()) - this.agr.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.agr.getPaddingLeft(), this.agr.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.ags.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
