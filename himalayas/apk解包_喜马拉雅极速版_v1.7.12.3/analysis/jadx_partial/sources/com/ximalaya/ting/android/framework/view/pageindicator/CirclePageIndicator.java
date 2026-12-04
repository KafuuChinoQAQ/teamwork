package com.ximalaya.ting.android.framework.view.pageindicator;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.support.v4.view.ViewPager;
import android.support.v4.view.g;
import android.support.v4.view.u;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.ximalaya.ting.android.framework.c;
import com.ximalaya.ting.android.framework.g.b;
import com.ximalaya.ting.android.xmutil.d;

/* JADX INFO: loaded from: classes2.dex */
public class CirclePageIndicator extends View implements a {
    private float aom;
    private int bAa;
    private int bAb;
    private float bAc;
    private boolean bAd;
    private boolean bAe;
    private boolean bAf;
    private float bAg;
    private float bAh;
    private float bAi;
    private int bAj;
    private float bAk;
    private boolean bzQ;
    private float bzU;
    private final Paint bzV;
    private final Paint bzW;
    private final Paint bzX;
    private ViewPager.e bzY;
    private int bzZ;
    private int gJ;
    private float mLastMotionX;
    private int mO;
    private int mTouchSlop;
    private ViewPager rT;
    private int sy;

    public CirclePageIndicator(Context context) {
        this(context, null);
    }

    public CirclePageIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.b.vpiCirclePageIndicatorStyle);
    }

    public CirclePageIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.bzV = new Paint(1);
        this.bzW = new Paint(1);
        this.bzX = new Paint(1);
        this.mLastMotionX = -1.0f;
        this.mO = -1;
        this.bAj = -1;
        if (isInEditMode()) {
            return;
        }
        Resources resources = getResources();
        int color = resources.getColor(c.d.default_circle_indicator_page_color);
        int color2 = resources.getColor(c.d.default_circle_indicator_fill_color);
        int integer = resources.getInteger(c.h.default_circle_indicator_orientation);
        int color3 = resources.getColor(c.d.default_circle_indicator_stroke_color);
        float dimension = resources.getDimension(c.e.default_circle_indicator_extra_spacing);
        float dimension2 = resources.getDimension(c.e.default_circle_indicator_stroke_width);
        float dimension3 = resources.getDimension(c.e.default_circle_indicator_radius);
        boolean z = resources.getBoolean(c.C0188c.default_circle_indicator_centered);
        boolean z2 = resources.getBoolean(c.C0188c.default_circle_indicator_snap);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.l.CirclePageIndicator, i, 0);
        this.bAd = typedArrayObtainStyledAttributes.getBoolean(c.l.CirclePageIndicator_centered, z);
        this.gJ = typedArrayObtainStyledAttributes.getInt(c.l.CirclePageIndicator_android_orientation, integer);
        this.bzV.setStyle(Paint.Style.FILL);
        this.bzV.setColor(typedArrayObtainStyledAttributes.getColor(c.l.CirclePageIndicator_pageColor, color));
        this.bzW.setStyle(Paint.Style.STROKE);
        this.bzW.setColor(typedArrayObtainStyledAttributes.getColor(c.l.CirclePageIndicator_strokeColor, color3));
        this.bzW.setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(c.l.CirclePageIndicator_strokeWidth, dimension2));
        this.bzX.setStyle(Paint.Style.FILL);
        this.bzX.setColor(typedArrayObtainStyledAttributes.getColor(c.l.CirclePageIndicator_fillColor, color2));
        this.aom = typedArrayObtainStyledAttributes.getDimension(c.l.CirclePageIndicator_radius, dimension3);
        this.bAk = this.aom;
        this.bzU = typedArrayObtainStyledAttributes.getDimension(c.l.CirclePageIndicator_small_radius, dimension3);
        this.bAe = typedArrayObtainStyledAttributes.getBoolean(c.l.CirclePageIndicator_snap, z2);
        this.bAg = typedArrayObtainStyledAttributes.getDimension(c.l.CirclePageIndicator_extraSpacing, dimension);
        this.bzQ = typedArrayObtainStyledAttributes.getBoolean(c.l.CirclePageIndicator_isCircle, true);
        this.bAh = typedArrayObtainStyledAttributes.getDimension(c.l.CirclePageIndicator_rect_width, b.d(getContext(), 5.0f));
        this.bAi = typedArrayObtainStyledAttributes.getDimension(c.l.CirclePageIndicator_rect_height, b.d(getContext(), 3.0f));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(c.l.CirclePageIndicator_android_background);
        if (drawable != null) {
            setBackgroundDrawable(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.mTouchSlop = u.a(ViewConfiguration.get(context));
    }

    public void setPagerRealCount(int i) {
        if (this.bAj != i) {
            this.bAj = i;
            invalidate();
            requestLayout();
        }
    }

    public int getFillColor() {
        return this.bzX.getColor();
    }

    public int getOrientation() {
        return this.gJ;
    }

    public int getPageColor() {
        return this.bzV.getColor();
    }

    public float getRadius() {
        return this.aom;
    }

    public int getStrokeColor() {
        return this.bzW.getColor();
    }

    public float getStrokeWidth() {
        return this.bzW.getStrokeWidth();
    }

    private int jC(int i) {
        ViewPager viewPager;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824 || (viewPager = this.rT) == null) {
            return size;
        }
        int count = this.bAj;
        if (count <= 0) {
            count = viewPager.getAdapter() != null ? this.rT.getAdapter().getCount() : 0;
        }
        float paddingLeft = getPaddingLeft() + getPaddingRight();
        float f = this.aom;
        int i2 = (int) (paddingLeft + (count * 2 * f) + ((count - 1) * (f + this.bAg)) + 1.0f);
        return mode == Integer.MIN_VALUE ? Math.min(i2, size) : i2;
    }

    private int jD(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        int paddingTop = (int) ((this.aom * 2.0f) + getPaddingTop() + getPaddingBottom() + 1.0f);
        return mode == Integer.MIN_VALUE ? Math.min(paddingTop, size) : paddingTop;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int count;
        int height;
        int paddingTop;
        int paddingBottom;
        int paddingLeft;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        super.onDraw(canvas);
        int i = this.bAj;
        if (i > 0) {
            count = i;
        } else {
            ViewPager viewPager = this.rT;
            count = (viewPager == null || viewPager.getAdapter() == null) ? 0 : this.rT.getAdapter().getCount();
        }
        if (count == 0) {
            return;
        }
        if (this.bzZ >= count) {
            setCurrentItem(count - 1);
            return;
        }
        if (this.gJ == 0) {
            height = getWidth();
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
            paddingLeft = getPaddingTop();
        } else {
            height = getHeight();
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
            paddingLeft = getPaddingLeft();
        }
        if (this.bzQ) {
            this.aom = this.bAk;
        } else {
            this.aom = b.d(getContext(), 4.0f);
        }
        float f6 = this.aom;
        float f7 = (3.0f * f6) + this.bAg;
        float f8 = paddingLeft + f6;
        float f9 = paddingTop + f6;
        if (this.bAd) {
            float f10 = f6 * 2.0f;
            if (count > 1) {
                f10 += (count - 1) * f7;
            }
            float f11 = (((height - paddingTop) - paddingBottom) / 2.0f) - (f10 / 2.0f);
            f = count > 1 ? f11 + this.aom : f11;
        } else {
            f = f9;
        }
        float f12 = this.aom;
        float f13 = 0.0f;
        float strokeWidth = this.bzW.getStrokeWidth() > 0.0f ? f12 - (this.bzW.getStrokeWidth() / 2.0f) : f12;
        int i2 = 0;
        while (i2 < count) {
            float f14 = (i2 * f7) + f;
            if (this.gJ == 0) {
                f5 = f14;
                f4 = f8;
            } else {
                f4 = f14;
                f5 = f8;
            }
            if (this.bzV.getAlpha() > 0) {
                if (this.bzQ) {
                    float f15 = this.bzU;
                    if (f15 > f13) {
                        canvas.drawCircle(f5, f4, f15, this.bzV);
                    } else {
                        canvas.drawCircle(f5, f4, strokeWidth, this.bzV);
                    }
                } else {
                    canvas.drawRect(f5, f4, f5 + this.bAh, f4 + this.bAi, this.bzV);
                }
            }
            float f16 = this.aom;
            if (strokeWidth != f16) {
                if (this.bzQ) {
                    canvas.drawCircle(f5, f4, f16, this.bzW);
                } else {
                    canvas.drawRect(f5, f4, f5 + this.bAh, f4 + this.bAi, this.bzW);
                }
            }
            i2++;
            f13 = 0.0f;
        }
        int i3 = this.bAj;
        if (i3 > 0 && this.bAa == i3 - 1 && this.bzZ == i3 - 1) {
            float f17 = f + ((count - 1) * f7);
            if (this.bzQ) {
                canvas.drawCircle(f17, f8, this.aom, this.bzX);
                return;
            } else {
                canvas.drawRect(f17, f8, f17 + this.bAh, f8 + this.bAi, this.bzX);
                return;
            }
        }
        int i4 = this.bAj;
        if (i4 > 0 && this.bAa == 0 && this.bzZ == i4 - 1) {
            if (this.bzQ) {
                canvas.drawCircle(f, f8, this.aom, this.bzX);
                return;
            } else {
                canvas.drawRect(f, f8, f + this.bAh, f8 + this.bAi, this.bzX);
                return;
            }
        }
        float f18 = (this.bAe ? this.bAb : this.bzZ) * f7;
        if (!this.bAe) {
            f18 += this.bAc * f7;
        }
        if (this.gJ == 0) {
            f3 = f8;
            f2 = f + f18;
        } else {
            f2 = f8;
            f3 = f + f18;
        }
        if (this.bzQ) {
            canvas.drawCircle(f2, f3, this.aom, this.bzX);
        } else {
            canvas.drawRect(f2, f3, f2 + this.bAh, f3 + this.bAi, this.bzX);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.gJ == 0) {
            setMeasuredDimension(jC(i), jD(i2));
        } else {
            setMeasuredDimension(jD(i), jC(i2));
        }
    }

    @Override // android.support.v4.view.ViewPager.e
    public void onPageScrolled(int i, float f, int i2) {
        int i3 = this.bAj;
        if (i3 > 0) {
            this.bzZ = i % i3;
        } else {
            this.bzZ = i;
        }
        this.bAc = f;
        invalidate();
        ViewPager.e eVar = this.bzY;
        if (eVar != null) {
            eVar.onPageScrolled(i, f, i2);
        }
    }

    @Override // android.support.v4.view.ViewPager.e
    public void onPageScrollStateChanged(int i) {
        this.sy = i;
        ViewPager.e eVar = this.bzY;
        if (eVar != null) {
            eVar.onPageScrollStateChanged(i);
        }
    }

    @Override // android.support.v4.view.ViewPager.e
    public void onPageSelected(int i) {
        int i2 = this.bAj;
        if (i2 > 0) {
            this.bAa = i % i2;
        }
        if (this.bAe || this.sy == 0) {
            int i3 = this.bAj;
            if (i3 > 0) {
                this.bzZ = i % i3;
                this.bAb = i % i3;
            } else {
                this.bzZ = i;
                this.bAb = i;
            }
            invalidate();
        }
        ViewPager.e eVar = this.bzY;
        if (eVar != null) {
            eVar.onPageSelected(i);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (super.onTouchEvent(motionEvent)) {
            return true;
        }
        ViewPager viewPager = this.rT;
        if (viewPager == null || viewPager.getAdapter() == null || this.rT.getAdapter().getCount() == 0 || this.bAj == 0) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        switch (action) {
            case 0:
                this.mO = g.c(motionEvent, 0);
                this.mLastMotionX = motionEvent.getX();
                return true;
            case 1:
            case 3:
                if (!this.bAf) {
                    int count = this.bAj;
                    if (count <= 0) {
                        count = this.rT.getAdapter().getCount();
                    }
                    float width = getWidth();
                    float f = width / 2.0f;
                    float f2 = width / 6.0f;
                    if (this.bzZ > 0 && motionEvent.getX() < f - f2) {
                        if (action != 3 && this.bAj < 0) {
                            this.rT.setCurrentItem(this.bzZ - 1);
                        }
                        return true;
                    }
                    if (this.bzZ < count - 1 && motionEvent.getX() > f + f2) {
                        if (action != 3 && this.bAj < 0) {
                            this.rT.setCurrentItem(this.bzZ + 1);
                        }
                        return true;
                    }
                }
                this.bAf = false;
                this.mO = -1;
                if (this.rT.hP()) {
                    try {
                        this.rT.hO();
                    } catch (Exception e) {
                        d.e(e);
                    }
                    break;
                }
                return true;
            case 2:
                float fD = g.d(motionEvent, g.b(motionEvent, this.mO));
                float f3 = fD - this.mLastMotionX;
                if (!this.bAf && Math.abs(f3) > this.mTouchSlop) {
                    this.bAf = true;
                }
                if (this.bAf) {
                    this.mLastMotionX = fD;
                    if (this.rT.hN() || this.rT.hP()) {
                        try {
                            this.rT.A(f3);
                        } catch (IndexOutOfBoundsException e2) {
                            e2.printStackTrace();
                        }
                    }
                    break;
                }
                return true;
            case 4:
            default:
                return true;
            case 5:
                int iD = g.d(motionEvent);
                this.mLastMotionX = g.d(motionEvent, iD);
                this.mO = g.c(motionEvent, iD);
                return true;
            case 6:
                int iD2 = g.d(motionEvent);
                if (g.c(motionEvent, iD2) == this.mO) {
                    this.mO = g.c(motionEvent, iD2 == 0 ? 1 : 0);
                }
                this.mLastMotionX = g.d(motionEvent, g.b(motionEvent, this.mO));
                return true;
        }
    }

    public void setCentered(boolean z) {
        this.bAd = z;
        invalidate();
    }

    public void setCurrentItem(int i) {
        ViewPager viewPager = this.rT;
        if (viewPager != null) {
            viewPager.setCurrentItem(i);
        }
        this.bzZ = i;
        invalidate();
    }

    public void setExtraSpacing(float f) {
        this.bAg = f;
    }

    public void setFillColor(int i) {
        this.bzX.setColor(i);
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager.e eVar) {
        this.bzY = eVar;
    }

    public void setOrientation(int i) {
        switch (i) {
            case 0:
            case 1:
                this.gJ = i;
                requestLayout();
                return;
            default:
                throw new IllegalArgumentException("Orientation must be either HORIZONTAL or VERTICAL.");
        }
    }

    public void setPageColor(int i) {
        this.bzV.setColor(i);
        invalidate();
    }

    public void setRadius(float f) {
        this.aom = f;
        this.bAk = this.aom;
        invalidate();
    }

    public void setSnap(boolean z) {
        this.bAe = z;
        invalidate();
    }

    public void setStrokeColor(int i) {
        this.bzW.setColor(i);
        invalidate();
    }

    public void setStrokeWidth(float f) {
        this.bzW.setStrokeWidth(f);
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.rT;
        if (viewPager2 == viewPager) {
            return;
        }
        if (viewPager2 != null) {
            viewPager2.setOnPageChangeListener(null);
        }
        this.rT = viewPager;
        ViewPager viewPager3 = this.rT;
        if (viewPager3 != null) {
            viewPager3.setOnPageChangeListener(this);
        }
        invalidate();
    }

    public void setViewPager(ViewPager viewPager, int i) {
        setViewPager(viewPager);
        setCurrentItem(i);
    }

    public void setCircle(boolean z) {
        this.bzQ = z;
    }
}
