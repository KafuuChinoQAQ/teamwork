package android.support.v7.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
class ap extends Drawable {
    private float aom;
    private final RectF aon;
    private final Rect aoo;
    private float aop;
    private ColorStateList aos;
    private PorterDuffColorFilter um;
    private ColorStateList vk;
    private boolean aoq = false;
    private boolean aor = true;
    private PorterDuff.Mode vl = PorterDuff.Mode.SRC_IN;
    private final Paint ng = new Paint(5);

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    ap(ColorStateList colorStateList, float f) {
        this.aom = f;
        e(colorStateList);
        this.aon = new RectF();
        this.aoo = new Rect();
    }

    private void e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.aos = colorStateList;
        this.ng.setColor(this.aos.getColorForState(getState(), this.aos.getDefaultColor()));
    }

    void a(float f, boolean z, boolean z2) {
        if (f == this.aop && this.aoq == z && this.aor == z2) {
            return;
        }
        this.aop = f;
        this.aoq = z;
        this.aor = z2;
        i(null);
        invalidateSelf();
    }

    float pM() {
        return this.aop;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z;
        Paint paint = this.ng;
        if (this.um == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.um);
            z = true;
        }
        RectF rectF = this.aon;
        float f = this.aom;
        canvas.drawRoundRect(rectF, f, f, paint);
        if (z) {
            paint.setColorFilter(null);
        }
    }

    private void i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.aon.set(rect.left, rect.top, rect.right, rect.bottom);
        this.aoo.set(rect);
        if (this.aoq) {
            this.aoo.inset((int) Math.ceil(aq.b(this.aop, this.aom, this.aor)), (int) Math.ceil(aq.a(this.aop, this.aom, this.aor)));
            this.aon.set(this.aoo);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.aoo, this.aom);
    }

    void setRadius(float f) {
        if (f == this.aom) {
            return;
        }
        this.aom = f;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.ng.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.ng.setColorFilter(colorFilter);
    }

    public float getRadius() {
        return this.aom;
    }

    public void setColor(ColorStateList colorStateList) {
        e(colorStateList);
        invalidateSelf();
    }

    public ColorStateList getColor() {
        return this.aos;
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.vk = colorStateList;
        this.um = a(this.vk, this.vl);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.vl = mode;
        this.um = a(this.vk, this.vl);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.aos;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z = colorForState != this.ng.getColor();
        if (z) {
            this.ng.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.vk;
        if (colorStateList2 == null || (mode = this.vl) == null) {
            return z;
        }
        this.um = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.vk;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.aos) != null && colorStateList.isStateful()) || super.isStateful();
    }

    private PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }
}
