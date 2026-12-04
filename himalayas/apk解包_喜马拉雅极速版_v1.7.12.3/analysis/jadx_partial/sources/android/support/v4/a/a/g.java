package android.support.v4.a.a;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
class g extends Drawable implements Drawable.Callback, e, f {

    /* JADX INFO: renamed from: uk, reason: collision with root package name */
    static final PorterDuff.Mode f975uk = PorterDuff.Mode.SRC_IN;
    private int HM;
    private PorterDuff.Mode HN;
    private boolean HO;
    a HP;
    Drawable mDrawable;
    private boolean uo;

    protected boolean gG() {
        return true;
    }

    g(a aVar, Resources resources) {
        this.HP = aVar;
        a(resources);
    }

    g(Drawable drawable) {
        this.HP = gF();
        n(drawable);
    }

    private void a(Resources resources) {
        a aVar = this.HP;
        if (aVar == null || aVar.HQ == null) {
            return;
        }
        n(this.HP.HQ.newDrawable(resources));
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.mDrawable.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.mDrawable.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.mDrawable;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i) {
        this.mDrawable.setChangingConfigurations(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        a aVar = this.HP;
        return changingConfigurations | (aVar != null ? aVar.getChangingConfigurations() : 0) | this.mDrawable.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.mDrawable.setDither(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.mDrawable.setFilterBitmap(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.mDrawable.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mDrawable.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        a aVar;
        ColorStateList colorStateList = (!gG() || (aVar = this.HP) == null) ? null : aVar.vk;
        return (colorStateList != null && colorStateList.isStateful()) || this.mDrawable.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return h(iArr) || this.mDrawable.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        return this.mDrawable.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.mDrawable.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2) || this.mDrawable.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.mDrawable.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.mDrawable.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.mDrawable.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.mDrawable.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.mDrawable.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.mDrawable.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        return this.mDrawable.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        a aVar = this.HP;
        if (aVar == null || !aVar.canConstantState()) {
            return null;
        }
        this.HP.tZ = getChangingConfigurations();
        return this.HP;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.uo && super.mutate() == this) {
            this.HP = gF();
            Drawable drawable = this.mDrawable;
            if (drawable != null) {
                drawable.mutate();
            }
            a aVar = this.HP;
            if (aVar != null) {
                Drawable drawable2 = this.mDrawable;
                aVar.HQ = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.uo = true;
        }
        return this;
    }

    a gF() {
        return new b(this.HP, null);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        return this.mDrawable.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable, android.support.v4.a.a.e
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, android.support.v4.a.a.e
    public void setTintList(ColorStateList colorStateList) {
        this.HP.vk = colorStateList;
        h(getState());
    }

    @Override // android.graphics.drawable.Drawable, android.support.v4.a.a.e
    public void setTintMode(PorterDuff.Mode mode) {
        this.HP.vl = mode;
        h(getState());
    }

    private boolean h(int[] iArr) {
        if (!gG()) {
            return false;
        }
        ColorStateList colorStateList = this.HP.vk;
        PorterDuff.Mode mode = this.HP.vl;
        if (colorStateList != null && mode != null) {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!this.HO || colorForState != this.HM || mode != this.HN) {
                setColorFilter(colorForState, mode);
                this.HM = colorForState;
                this.HN = mode;
                this.HO = true;
                return true;
            }
        } else {
            this.HO = false;
            clearColorFilter();
        }
        return false;
    }

    @Override // android.support.v4.a.a.f
    public final Drawable gE() {
        return this.mDrawable;
    }

    @Override // android.support.v4.a.a.f
    public final void n(Drawable drawable) {
        Drawable drawable2 = this.mDrawable;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.mDrawable = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            a aVar = this.HP;
            if (aVar != null) {
                aVar.HQ = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    protected static abstract class a extends Drawable.ConstantState {
        Drawable.ConstantState HQ;
        int tZ;
        ColorStateList vk;
        PorterDuff.Mode vl;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public abstract Drawable newDrawable(Resources resources);

        a(a aVar, Resources resources) {
            this.vk = null;
            this.vl = g.f975uk;
            if (aVar != null) {
                this.tZ = aVar.tZ;
                this.HQ = aVar.HQ;
                this.vk = aVar.vk;
                this.vl = aVar.vl;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return newDrawable(null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            int i = this.tZ;
            Drawable.ConstantState constantState = this.HQ;
            return i | (constantState != null ? constantState.getChangingConfigurations() : 0);
        }

        boolean canConstantState() {
            return this.HQ != null;
        }
    }

    private static class b extends a {
        b(a aVar, Resources resources) {
            super(aVar, resources);
        }

        @Override // android.support.v4.a.a.g.a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new g(this, resources);
        }
    }
}
