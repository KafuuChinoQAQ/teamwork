package android.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.view.t;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@CoordinatorLayout.b(Behavior.class)
public class FloatingActionButton extends VisibilityAwareImageButton {
    private int bj;
    private ColorStateList pD;
    private PorterDuff.Mode pE;
    private int pF;
    private int pG;
    private int pH;
    int pI;
    private int pJ;
    boolean pK;
    final Rect pL;
    private final Rect pM;
    private android.support.v7.widget.m pN;
    private i pO;

    public static abstract class a {
        public void a(FloatingActionButton floatingActionButton) {
        }

        public void b(FloatingActionButton floatingActionButton) {
        }
    }

    @Override // android.support.design.widget.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i) {
        super.setVisibility(i);
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.pL = new Rect();
        this.pM = new Rect();
        p.E(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.design.a.k.FloatingActionButton, i, android.support.design.a.j.Widget_Design_FloatingActionButton);
        this.pD = typedArrayObtainStyledAttributes.getColorStateList(android.support.design.a.k.FloatingActionButton_backgroundTint);
        this.pE = r.a(typedArrayObtainStyledAttributes.getInt(android.support.design.a.k.FloatingActionButton_backgroundTintMode, -1), null);
        this.pG = typedArrayObtainStyledAttributes.getColor(android.support.design.a.k.FloatingActionButton_rippleColor, 0);
        this.bj = typedArrayObtainStyledAttributes.getInt(android.support.design.a.k.FloatingActionButton_fabSize, -1);
        this.pH = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.FloatingActionButton_fabCustomSize, 0);
        this.pF = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.FloatingActionButton_borderWidth, 0);
        float dimension = typedArrayObtainStyledAttributes.getDimension(android.support.design.a.k.FloatingActionButton_elevation, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(android.support.design.a.k.FloatingActionButton_pressedTranslationZ, 0.0f);
        this.pK = typedArrayObtainStyledAttributes.getBoolean(android.support.design.a.k.FloatingActionButton_useCompatPadding, false);
        typedArrayObtainStyledAttributes.recycle();
        this.pN = new android.support.v7.widget.m(this);
        this.pN.a(attributeSet, i);
        this.pJ = (int) getResources().getDimension(android.support.design.a.d.design_fab_image_size);
        getImpl().a(this.pD, this.pE, this.pG, this.pF);
        getImpl().setElevation(dimension);
        getImpl().q(dimension2);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        int sizeDimension = getSizeDimension();
        this.pI = (sizeDimension - this.pJ) / 2;
        getImpl().dn();
        int iMin = Math.min(resolveAdjustedSize(sizeDimension, i), resolveAdjustedSize(sizeDimension, i2));
        setMeasuredDimension(this.pL.left + iMin + this.pL.right, iMin + this.pL.top + this.pL.bottom);
    }

    public int getRippleColor() {
        return this.pG;
    }

    public void setRippleColor(int i) {
        if (this.pG != i) {
            this.pG = i;
            getImpl().setRippleColor(i);
        }
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.pD;
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.pD != colorStateList) {
            this.pD = colorStateList;
            getImpl().setBackgroundTintList(colorStateList);
        }
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.pE;
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.pE != mode) {
            this.pE = mode;
            getImpl().setBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        this.pN.setImageResource(i);
    }

    void a(a aVar, boolean z) {
        getImpl().b(a(aVar), z);
    }

    void b(a aVar, boolean z) {
        getImpl().a(a(aVar), z);
    }

    public void setUseCompatPadding(boolean z) {
        if (this.pK != z) {
            this.pK = z;
            getImpl().dm();
        }
    }

    public boolean getUseCompatPadding() {
        return this.pK;
    }

    public void setSize(int i) {
        if (i != this.bj) {
            this.bj = i;
            requestLayout();
        }
    }

    public int getSize() {
        return this.bj;
    }

    private i.c a(final a aVar) {
        if (aVar == null) {
            return null;
        }
        return new i.c() { // from class: android.support.design.widget.FloatingActionButton.1
            @Override // android.support.design.widget.i.c
            public void di() {
                aVar.a(FloatingActionButton.this);
            }

            @Override // android.support.design.widget.i.c
            public void dj() {
                aVar.b(FloatingActionButton.this);
            }
        };
    }

    public void setCustomSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Custom size should be non-negative.");
        }
        this.pH = i;
    }

    public int getCustomSize() {
        return this.pH;
    }

    int getSizeDimension() {
        return aB(this.bj);
    }

    private int aB(int i) {
        Resources resources = getResources();
        int i2 = this.pH;
        if (i2 != 0) {
            return i2;
        }
        if (i != -1) {
            if (i == 1) {
                return resources.getDimensionPixelSize(android.support.design.a.d.design_fab_size_mini);
            }
            return resources.getDimensionPixelSize(android.support.design.a.d.design_fab_size_normal);
        }
        if (Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470) {
            return aB(1);
        }
        return aB(0);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().onAttachedToWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().e(getDrawableState());
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().dl();
    }

    public boolean c(Rect rect) {
        if (!t.aE(this)) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        rect.left += this.pL.left;
        rect.top += this.pL.top;
        rect.right -= this.pL.right;
        rect.bottom -= this.pL.bottom;
        return true;
    }

    public Drawable getContentBackground() {
        return getImpl().getContentBackground();
    }

    private static int resolveAdjustedSize(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
            return (mode == 0 || mode != 1073741824) ? i : size;
        }
        return Math.min(i, size);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && c(this.pM) && !this.pM.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public static class Behavior extends CoordinatorLayout.Behavior<FloatingActionButton> {
        private Rect ou;
        private a pR;
        private boolean pS;

        public Behavior() {
            this.pS = true;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.design.a.k.FloatingActionButton_Behavior_Layout);
            this.pS = typedArrayObtainStyledAttributes.getBoolean(android.support.design.a.k.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // android.support.design.widget.CoordinatorLayout.Behavior
        public void a(CoordinatorLayout.d dVar) {
            if (dVar.pp == 0) {
                dVar.pp = 80;
            }
        }

        @Override // android.support.design.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean b(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                a(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            }
            if (!A(view)) {
                return false;
            }
            b(view, floatingActionButton);
            return false;
        }

        private static boolean A(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.d) {
                return ((CoordinatorLayout.d) layoutParams).cY() instanceof BottomSheetBehavior;
            }
            return false;
        }

        private boolean a(View view, FloatingActionButton floatingActionButton) {
            return this.pS && ((CoordinatorLayout.d) floatingActionButton.getLayoutParams()).da() == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        private boolean a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!a(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.ou == null) {
                this.ou = new Rect();
            }
            Rect rect = this.ou;
            android.support.v4.widget.q.b(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.b(this.pR, false);
                return true;
            }
            floatingActionButton.a(this.pR, false);
            return true;
        }

        private boolean b(View view, FloatingActionButton floatingActionButton) {
            if (!a(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((CoordinatorLayout.d) floatingActionButton.getLayoutParams()).topMargin) {
                floatingActionButton.b(this.pR, false);
                return true;
            }
            floatingActionButton.a(this.pR, false);
            return true;
        }

        @Override // android.support.design.widget.CoordinatorLayout.Behavior
        public boolean a(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i) {
            List<View> listX = coordinatorLayout.x(floatingActionButton);
            int size = listX.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = listX.get(i2);
                if (view instanceof AppBarLayout) {
                    if (a(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (A(view) && b(view, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.h(floatingActionButton, i);
            a(coordinatorLayout, floatingActionButton);
            return true;
        }

        @Override // android.support.design.widget.CoordinatorLayout.Behavior
        public boolean a(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            Rect rect2 = floatingActionButton.pL;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        private void a(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
            int i;
            Rect rect = floatingActionButton.pL;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return;
            }
            CoordinatorLayout.d dVar = (CoordinatorLayout.d) floatingActionButton.getLayoutParams();
            int i2 = 0;
            if (floatingActionButton.getRight() >= coordinatorLayout.getWidth() - dVar.rightMargin) {
                i = rect.right;
            } else {
                i = floatingActionButton.getLeft() <= dVar.leftMargin ? -rect.left : 0;
            }
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - dVar.bottomMargin) {
                i2 = rect.bottom;
            } else if (floatingActionButton.getTop() <= dVar.topMargin) {
                i2 = -rect.top;
            }
            if (i2 != 0) {
                t.t(floatingActionButton, i2);
            }
            if (i != 0) {
                t.u(floatingActionButton, i);
            }
        }
    }

    public float getCompatElevation() {
        return getImpl().getElevation();
    }

    public void setCompatElevation(float f) {
        getImpl().setElevation(f);
    }

    private i getImpl() {
        if (this.pO == null) {
            this.pO = dh();
        }
        return this.pO;
    }

    private i dh() {
        if (Build.VERSION.SDK_INT >= 21) {
            return new j(this, new b());
        }
        return new i(this, new b());
    }

    private class b implements l {
        b() {
        }

        @Override // android.support.design.widget.l
        public float getRadius() {
            return FloatingActionButton.this.getSizeDimension() / 2.0f;
        }

        @Override // android.support.design.widget.l
        public void f(int i, int i2, int i3, int i4) {
            FloatingActionButton.this.pL.set(i, i2, i3, i4);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i + floatingActionButton.pI, i2 + FloatingActionButton.this.pI, i3 + FloatingActionButton.this.pI, i4 + FloatingActionButton.this.pI);
        }

        @Override // android.support.design.widget.l
        public void setBackgroundDrawable(Drawable drawable) {
            FloatingActionButton.super.setBackgroundDrawable(drawable);
        }

        @Override // android.support.design.widget.l
        public boolean dk() {
            return FloatingActionButton.this.pK;
        }
    }
}
