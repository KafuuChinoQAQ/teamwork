package android.support.v7.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {
    private static final Property<SwitchCompat, Float> arb = new Property<SwitchCompat, Float>(Float.class, "thumbPos") { // from class: android.support.v7.widget.SwitchCompat.1
        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.arw);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void set(SwitchCompat switchCompat, Float f) {
            switchCompat.setThumbPosition(f.floatValue());
        }
    };
    private static final int[] ka = {R.attr.state_checked};
    private int amt;
    private int arA;
    private int arB;
    private int arC;
    private int arD;
    private ColorStateList arE;
    private Layout arF;
    private Layout arG;
    private TransformationMethod arH;
    ObjectAnimator arI;
    private Drawable arc;
    private ColorStateList ard;
    private PorterDuff.Mode are;
    private boolean arf;
    private boolean arg;
    private Drawable arh;
    private ColorStateList ari;
    private PorterDuff.Mode arj;
    private boolean ark;
    private boolean arl;
    private int arm;
    private int arn;
    private int aro;
    private boolean arp;
    private CharSequence arq;
    private CharSequence arr;
    private boolean ars;
    private int art;
    private float aru;
    private float arv;
    private float arw;
    private int arx;
    private int ary;
    private int arz;
    private final Rect lp;
    private VelocityTracker mN;
    private int mTouchSlop;
    private final TextPaint nZ;

    private static float d(float f, float f2, float f3) {
        if (f < f2) {
            return f2;
        }
        return f > f3 ? f3 : f;
    }

    public SwitchCompat(Context context) {
        this(context, null);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.support.v7.a.a.C0028a.switchStyle);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ard = null;
        this.are = null;
        this.arf = false;
        this.arg = false;
        this.ari = null;
        this.arj = null;
        this.ark = false;
        this.arl = false;
        this.mN = VelocityTracker.obtain();
        this.lp = new Rect();
        this.nZ = new TextPaint(1);
        Resources resources = getResources();
        this.nZ.density = resources.getDisplayMetrics().density;
        be beVarA = be.a(context, attributeSet, android.support.v7.a.a.j.SwitchCompat, i, 0);
        this.arc = beVarA.getDrawable(android.support.v7.a.a.j.SwitchCompat_android_thumb);
        Drawable drawable = this.arc;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        this.arh = beVarA.getDrawable(android.support.v7.a.a.j.SwitchCompat_track);
        Drawable drawable2 = this.arh;
        if (drawable2 != null) {
            drawable2.setCallback(this);
        }
        this.arq = beVarA.getText(android.support.v7.a.a.j.SwitchCompat_android_textOn);
        this.arr = beVarA.getText(android.support.v7.a.a.j.SwitchCompat_android_textOff);
        this.ars = beVarA.getBoolean(android.support.v7.a.a.j.SwitchCompat_showText, true);
        this.arm = beVarA.getDimensionPixelSize(android.support.v7.a.a.j.SwitchCompat_thumbTextPadding, 0);
        this.arn = beVarA.getDimensionPixelSize(android.support.v7.a.a.j.SwitchCompat_switchMinWidth, 0);
        this.aro = beVarA.getDimensionPixelSize(android.support.v7.a.a.j.SwitchCompat_switchPadding, 0);
        this.arp = beVarA.getBoolean(android.support.v7.a.a.j.SwitchCompat_splitTrack, false);
        ColorStateList colorStateList = beVarA.getColorStateList(android.support.v7.a.a.j.SwitchCompat_thumbTint);
        if (colorStateList != null) {
            this.ard = colorStateList;
            this.arf = true;
        }
        PorterDuff.Mode modeA = ad.a(beVarA.getInt(android.support.v7.a.a.j.SwitchCompat_thumbTintMode, -1), null);
        if (this.are != modeA) {
            this.are = modeA;
            this.arg = true;
        }
        if (this.arf || this.arg) {
            qL();
        }
        ColorStateList colorStateList2 = beVarA.getColorStateList(android.support.v7.a.a.j.SwitchCompat_trackTint);
        if (colorStateList2 != null) {
            this.ari = colorStateList2;
            this.ark = true;
        }
        PorterDuff.Mode modeA2 = ad.a(beVarA.getInt(android.support.v7.a.a.j.SwitchCompat_trackTintMode, -1), null);
        if (this.arj != modeA2) {
            this.arj = modeA2;
            this.arl = true;
        }
        if (this.ark || this.arl) {
            qK();
        }
        int resourceId = beVarA.getResourceId(android.support.v7.a.a.j.SwitchCompat_switchTextAppearance, 0);
        if (resourceId != 0) {
            setSwitchTextAppearance(context, resourceId);
        }
        beVarA.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.amt = viewConfiguration.getScaledMinimumFlingVelocity();
        refreshDrawableState();
        setChecked(isChecked());
    }

    public void setSwitchTextAppearance(Context context, int i) {
        be beVarA = be.a(context, i, android.support.v7.a.a.j.TextAppearance);
        ColorStateList colorStateList = beVarA.getColorStateList(android.support.v7.a.a.j.TextAppearance_android_textColor);
        if (colorStateList != null) {
            this.arE = colorStateList;
        } else {
            this.arE = getTextColors();
        }
        int dimensionPixelSize = beVarA.getDimensionPixelSize(android.support.v7.a.a.j.TextAppearance_android_textSize, 0);
        if (dimensionPixelSize != 0) {
            float f = dimensionPixelSize;
            if (f != this.nZ.getTextSize()) {
                this.nZ.setTextSize(f);
                requestLayout();
            }
        }
        aY(beVarA.getInt(android.support.v7.a.a.j.TextAppearance_android_typeface, -1), beVarA.getInt(android.support.v7.a.a.j.TextAppearance_android_textStyle, -1));
        if (beVarA.getBoolean(android.support.v7.a.a.j.TextAppearance_textAllCaps, false)) {
            this.arH = new android.support.v7.f.a(getContext());
        } else {
            this.arH = null;
        }
        beVarA.recycle();
    }

    private void aY(int i, int i2) {
        Typeface typeface;
        switch (i) {
            case 1:
                typeface = Typeface.SANS_SERIF;
                break;
            case 2:
                typeface = Typeface.SERIF;
                break;
            case 3:
                typeface = Typeface.MONOSPACE;
                break;
            default:
                typeface = null;
                break;
        }
        setSwitchTypeface(typeface, i2);
    }

    public void setSwitchTypeface(Typeface typeface, int i) {
        Typeface typefaceCreate;
        if (i > 0) {
            if (typeface == null) {
                typefaceCreate = Typeface.defaultFromStyle(i);
            } else {
                typefaceCreate = Typeface.create(typeface, i);
            }
            setSwitchTypeface(typefaceCreate);
            int style = ((typefaceCreate != null ? typefaceCreate.getStyle() : 0) ^ (-1)) & i;
            this.nZ.setFakeBoldText((style & 1) != 0);
            this.nZ.setTextSkewX((style & 2) != 0 ? -0.25f : 0.0f);
            return;
        }
        this.nZ.setFakeBoldText(false);
        this.nZ.setTextSkewX(0.0f);
        setSwitchTypeface(typeface);
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.nZ.getTypeface() == null || this.nZ.getTypeface().equals(typeface)) && (this.nZ.getTypeface() != null || typeface == null)) {
            return;
        }
        this.nZ.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setSwitchPadding(int i) {
        this.aro = i;
        requestLayout();
    }

    public int getSwitchPadding() {
        return this.aro;
    }

    public void setSwitchMinWidth(int i) {
        this.arn = i;
        requestLayout();
    }

    public int getSwitchMinWidth() {
        return this.arn;
    }

    public void setThumbTextPadding(int i) {
        this.arm = i;
        requestLayout();
    }

    public int getThumbTextPadding() {
        return this.arm;
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.arh;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.arh = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i) {
        setTrackDrawable(android.support.v7.c.a.b.k(getContext(), i));
    }

    public Drawable getTrackDrawable() {
        return this.arh;
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.ari = colorStateList;
        this.ark = true;
        qK();
    }

    public ColorStateList getTrackTintList() {
        return this.ari;
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.arj = mode;
        this.arl = true;
        qK();
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.arj;
    }

    private void qK() {
        if (this.arh != null) {
            if (this.ark || this.arl) {
                this.arh = this.arh.mutate();
                if (this.ark) {
                    android.support.v4.a.a.a.a(this.arh, this.ari);
                }
                if (this.arl) {
                    android.support.v4.a.a.a.a(this.arh, this.arj);
                }
                if (this.arh.isStateful()) {
                    this.arh.setState(getDrawableState());
                }
            }
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.arc;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.arc = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbResource(int i) {
        setThumbDrawable(android.support.v7.c.a.b.k(getContext(), i));
    }

    public Drawable getThumbDrawable() {
        return this.arc;
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.ard = colorStateList;
        this.arf = true;
        qL();
    }

    public ColorStateList getThumbTintList() {
        return this.ard;
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.are = mode;
        this.arg = true;
        qL();
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.are;
    }

    private void qL() {
        if (this.arc != null) {
            if (this.arf || this.arg) {
                this.arc = this.arc.mutate();
                if (this.arf) {
                    android.support.v4.a.a.a.a(this.arc, this.ard);
                }
                if (this.arg) {
                    android.support.v4.a.a.a.a(this.arc, this.are);
                }
                if (this.arc.isStateful()) {
                    this.arc.setState(getDrawableState());
                }
            }
        }
    }

    public void setSplitTrack(boolean z) {
        this.arp = z;
        invalidate();
    }

    public boolean getSplitTrack() {
        return this.arp;
    }

    public CharSequence getTextOn() {
        return this.arq;
    }

    public void setTextOn(CharSequence charSequence) {
        this.arq = charSequence;
        requestLayout();
    }

    public CharSequence getTextOff() {
        return this.arr;
    }

    public void setTextOff(CharSequence charSequence) {
        this.arr = charSequence;
        requestLayout();
    }

    public void setShowText(boolean z) {
        if (this.ars != z) {
            this.ars = z;
            requestLayout();
        }
    }

    public boolean getShowText() {
        return this.ars;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int intrinsicWidth;
        int intrinsicHeight;
        if (this.ars) {
            if (this.arF == null) {
                this.arF = w(this.arq);
            }
            if (this.arG == null) {
                this.arG = w(this.arr);
            }
        }
        Rect rect = this.lp;
        Drawable drawable = this.arc;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.arc.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.arc.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.arz = Math.max(this.ars ? Math.max(this.arF.getWidth(), this.arG.getWidth()) + (this.arm * 2) : 0, intrinsicWidth);
        Drawable drawable2 = this.arh;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.arh.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.arc;
        if (drawable3 != null) {
            Rect rectW = ad.w(drawable3);
            iMax = Math.max(iMax, rectW.left);
            iMax2 = Math.max(iMax2, rectW.right);
        }
        int iMax3 = Math.max(this.arn, (this.arz * 2) + iMax + iMax2);
        int iMax4 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.arx = iMax3;
        this.ary = iMax4;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < iMax4) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax4);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.arq : this.arr;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    private Layout w(CharSequence charSequence) {
        TransformationMethod transformationMethod = this.arH;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, this);
        }
        CharSequence charSequence2 = charSequence;
        TextPaint textPaint = this.nZ;
        return new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    private boolean w(float f, float f2) {
        if (this.arc == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.arc.getPadding(this.lp);
        int i = this.arB;
        int i2 = this.mTouchSlop;
        int i3 = i - i2;
        int i4 = (this.arA + thumbOffset) - i2;
        int i5 = this.arz + i4 + this.lp.left + this.lp.right;
        int i6 = this.mTouchSlop;
        return f > ((float) i4) && f < ((float) (i5 + i6)) && f2 > ((float) i3) && f2 < ((float) (this.arD + i6));
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.mN.addMovement(motionEvent);
        switch (motionEvent.getActionMasked()) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (isEnabled() && w(x, y)) {
                    this.art = 1;
                    this.aru = x;
                    this.arv = y;
                }
                break;
            case 1:
            case 3:
                if (this.art == 2) {
                    p(motionEvent);
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.art = 0;
                this.mN.clear();
                break;
                break;
            case 2:
                switch (this.art) {
                    case 1:
                        float x2 = motionEvent.getX();
                        float y2 = motionEvent.getY();
                        if (Math.abs(x2 - this.aru) > this.mTouchSlop || Math.abs(y2 - this.arv) > this.mTouchSlop) {
                            this.art = 2;
                            getParent().requestDisallowInterceptTouchEvent(true);
                            this.aru = x2;
                            this.arv = y2;
                            return true;
                        }
                        break;
                    case 2:
                        float x3 = motionEvent.getX();
                        int thumbScrollRange = getThumbScrollRange();
                        float f = x3 - this.aru;
                        float f2 = thumbScrollRange != 0 ? f / thumbScrollRange : f > 0.0f ? 1.0f : -1.0f;
                        if (bo.cN(this)) {
                            f2 = -f2;
                        }
                        float fD = d(this.arw + f2, 0.0f, 1.0f);
                        if (fD != this.arw) {
                            this.aru = x3;
                            setThumbPosition(fD);
                        }
                        return true;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    private void o(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        super.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    private void p(MotionEvent motionEvent) {
        boolean targetCheckedState;
        this.art = 0;
        boolean z = true;
        boolean z2 = motionEvent.getAction() == 1 && isEnabled();
        boolean zIsChecked = isChecked();
        if (z2) {
            this.mN.computeCurrentVelocity(1000);
            float xVelocity = this.mN.getXVelocity();
            if (Math.abs(xVelocity) > this.amt) {
                if (!bo.cN(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                    z = false;
                }
                targetCheckedState = z;
            } else {
                targetCheckedState = getTargetCheckedState();
            }
        } else {
            targetCheckedState = zIsChecked;
        }
        if (targetCheckedState != zIsChecked) {
            playSoundEffect(0);
        }
        setChecked(targetCheckedState);
        o(motionEvent);
    }

    private void aO(boolean z) {
        this.arI = ObjectAnimator.ofFloat(this, arb, z ? 1.0f : 0.0f);
        this.arI.setDuration(250L);
        if (Build.VERSION.SDK_INT >= 18) {
            this.arI.setAutoCancel(true);
        }
        this.arI.start();
    }

    private void qM() {
        ObjectAnimator objectAnimator = this.arI;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    private boolean getTargetCheckedState() {
        return this.arw > 0.5f;
    }

    void setThumbPosition(float f) {
        this.arw = f;
        invalidate();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        boolean zIsChecked = isChecked();
        if (getWindowToken() != null && android.support.v4.view.t.aE(this)) {
            aO(zIsChecked);
        } else {
            qM();
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iMax;
        int width;
        int paddingLeft;
        int paddingTop;
        int height;
        super.onLayout(z, i, i2, i3, i4);
        int iMax2 = 0;
        if (this.arc != null) {
            Rect rect = this.lp;
            Drawable drawable = this.arh;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectW = ad.w(this.arc);
            iMax = Math.max(0, rectW.left - rect.left);
            iMax2 = Math.max(0, rectW.right - rect.right);
        } else {
            iMax = 0;
        }
        if (bo.cN(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.arx + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.arx) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
            int i5 = this.ary;
            paddingTop = paddingTop2 - (i5 / 2);
            height = i5 + paddingTop;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.ary + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.ary;
        }
        this.arA = paddingLeft;
        this.arB = paddingTop;
        this.arD = height;
        this.arC = width;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Rect rectW;
        int i;
        int i2;
        Rect rect = this.lp;
        int i3 = this.arA;
        int i4 = this.arB;
        int i5 = this.arC;
        int i6 = this.arD;
        int thumbOffset = getThumbOffset() + i3;
        Drawable drawable = this.arc;
        if (drawable != null) {
            rectW = ad.w(drawable);
        } else {
            rectW = ad.aiq;
        }
        Drawable drawable2 = this.arh;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            thumbOffset += rect.left;
            if (rectW != null) {
                if (rectW.left > rect.left) {
                    i3 += rectW.left - rect.left;
                }
                i = rectW.top > rect.top ? (rectW.top - rect.top) + i4 : i4;
                if (rectW.right > rect.right) {
                    i5 -= rectW.right - rect.right;
                }
                i2 = rectW.bottom > rect.bottom ? i6 - (rectW.bottom - rect.bottom) : i6;
            } else {
                i = i4;
                i2 = i6;
            }
            this.arh.setBounds(i3, i, i5, i2);
        }
        Drawable drawable3 = this.arc;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i7 = thumbOffset - rect.left;
            int i8 = thumbOffset + this.arz + rect.right;
            this.arc.setBounds(i7, i4, i8, i6);
            Drawable background = getBackground();
            if (background != null) {
                android.support.v4.a.a.a.a(background, i7, i4, i8, i6);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.lp;
        Drawable drawable = this.arh;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i = this.arB;
        int i2 = this.arD;
        int i3 = i + rect.top;
        int i4 = i2 - rect.bottom;
        Drawable drawable2 = this.arc;
        if (drawable != null) {
            if (this.arp && drawable2 != null) {
                Rect rectW = ad.w(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectW.left;
                rect.right -= rectW.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            } else {
                drawable.draw(canvas);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.arF : this.arG;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.arE;
            if (colorStateList != null) {
                this.nZ.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.nZ.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i3 + i4) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!bo.cN(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.arx;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.aro : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (bo.cN(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.arx;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.aro : compoundPaddingRight;
    }

    private int getThumbOffset() {
        float f;
        if (bo.cN(this)) {
            f = 1.0f - this.arw;
        } else {
            f = this.arw;
        }
        return (int) ((f * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Rect rectW;
        Drawable drawable = this.arh;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.lp;
        drawable.getPadding(rect);
        Drawable drawable2 = this.arc;
        if (drawable2 != null) {
            rectW = ad.w(drawable2);
        } else {
            rectW = ad.aiq;
        }
        return ((((this.arx - this.arz) - rect.left) - rect.right) - rectW.left) - rectW.right;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            mergeDrawableStates(iArrOnCreateDrawableState, ka);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.arc;
        boolean state = false;
        if (drawable != null && drawable.isStateful()) {
            state = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.arh;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f, float f2) {
        if (Build.VERSION.SDK_INT >= 21) {
            super.drawableHotspotChanged(f, f2);
        }
        Drawable drawable = this.arc;
        if (drawable != null) {
            android.support.v4.a.a.a.a(drawable, f, f2);
        }
        Drawable drawable2 = this.arh;
        if (drawable2 != null) {
            android.support.v4.a.a.a.a(drawable2, f, f2);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.arc || drawable == this.arh;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.arc;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.arh;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.arI;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.arI.end();
        this.arI = null;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        CharSequence charSequence = isChecked() ? this.arq : this.arr;
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        CharSequence text = accessibilityNodeInfo.getText();
        if (TextUtils.isEmpty(text)) {
            accessibilityNodeInfo.setText(charSequence);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(text);
        sb.append(' ');
        sb.append(charSequence);
        accessibilityNodeInfo.setText(sb);
    }
}
