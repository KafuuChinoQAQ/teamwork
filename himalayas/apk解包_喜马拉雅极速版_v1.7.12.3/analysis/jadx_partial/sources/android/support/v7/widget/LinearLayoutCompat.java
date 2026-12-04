package android.support.v7.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tencent.smtt.sdk.WebView;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {
    private int HE;
    private Drawable aip;
    private boolean ajZ;
    private int aka;
    private int akb;
    private int akc;
    private float akd;
    private boolean ake;
    private int[] akf;
    private int[] akg;
    private int akh;
    private int aki;
    private int akj;
    private int akk;
    private int gJ;

    int C(View view, int i) {
        return 0;
    }

    int bM(View view) {
        return 0;
    }

    int bN(View view) {
        return 0;
    }

    int dR(int i) {
        return 0;
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public LinearLayoutCompat(Context context) {
        this(context, null);
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ajZ = true;
        this.aka = -1;
        this.akb = 0;
        this.HE = 8388659;
        be beVarA = be.a(context, attributeSet, android.support.v7.a.a.j.LinearLayoutCompat, i, 0);
        int i2 = beVarA.getInt(android.support.v7.a.a.j.LinearLayoutCompat_android_orientation, -1);
        if (i2 >= 0) {
            setOrientation(i2);
        }
        int i3 = beVarA.getInt(android.support.v7.a.a.j.LinearLayoutCompat_android_gravity, -1);
        if (i3 >= 0) {
            setGravity(i3);
        }
        boolean z = beVarA.getBoolean(android.support.v7.a.a.j.LinearLayoutCompat_android_baselineAligned, true);
        if (!z) {
            setBaselineAligned(z);
        }
        this.akd = beVarA.getFloat(android.support.v7.a.a.j.LinearLayoutCompat_android_weightSum, -1.0f);
        this.aka = beVarA.getInt(android.support.v7.a.a.j.LinearLayoutCompat_android_baselineAlignedChildIndex, -1);
        this.ake = beVarA.getBoolean(android.support.v7.a.a.j.LinearLayoutCompat_measureWithLargestChild, false);
        setDividerDrawable(beVarA.getDrawable(android.support.v7.a.a.j.LinearLayoutCompat_divider));
        this.akj = beVarA.getInt(android.support.v7.a.a.j.LinearLayoutCompat_showDividers, 0);
        this.akk = beVarA.getDimensionPixelSize(android.support.v7.a.a.j.LinearLayoutCompat_dividerPadding, 0);
        beVarA.recycle();
    }

    public void setShowDividers(int i) {
        if (i != this.akj) {
            requestLayout();
        }
        this.akj = i;
    }

    public int getShowDividers() {
        return this.akj;
    }

    public Drawable getDividerDrawable() {
        return this.aip;
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.aip) {
            return;
        }
        this.aip = drawable;
        if (drawable != null) {
            this.akh = drawable.getIntrinsicWidth();
            this.aki = drawable.getIntrinsicHeight();
        } else {
            this.akh = 0;
            this.aki = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i) {
        this.akk = i;
    }

    public int getDividerPadding() {
        return this.akk;
    }

    public int getDividerWidth() {
        return this.akh;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.aip == null) {
            return;
        }
        if (this.gJ == 1) {
            h(canvas);
        } else {
            i(canvas);
        }
    }

    void h(Canvas canvas) {
        int bottom;
        int virtualChildCount = getVirtualChildCount();
        for (int i = 0; i < virtualChildCount; i++) {
            View virtualChildAt = getVirtualChildAt(i);
            if (virtualChildAt != null && virtualChildAt.getVisibility() != 8 && dQ(i)) {
                a(canvas, (virtualChildAt.getTop() - ((LayoutParams) virtualChildAt.getLayoutParams()).topMargin) - this.aki);
            }
        }
        if (dQ(virtualChildCount)) {
            View virtualChildAt2 = getVirtualChildAt(virtualChildCount - 1);
            if (virtualChildAt2 == null) {
                bottom = (getHeight() - getPaddingBottom()) - this.aki;
            } else {
                bottom = virtualChildAt2.getBottom() + ((LayoutParams) virtualChildAt2.getLayoutParams()).bottomMargin;
            }
            a(canvas, bottom);
        }
    }

    void i(Canvas canvas) {
        int right;
        int left;
        int virtualChildCount = getVirtualChildCount();
        boolean zCN = bo.cN(this);
        for (int i = 0; i < virtualChildCount; i++) {
            View virtualChildAt = getVirtualChildAt(i);
            if (virtualChildAt != null && virtualChildAt.getVisibility() != 8 && dQ(i)) {
                LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                if (zCN) {
                    left = virtualChildAt.getRight() + layoutParams.rightMargin;
                } else {
                    left = (virtualChildAt.getLeft() - layoutParams.leftMargin) - this.akh;
                }
                b(canvas, left);
            }
        }
        if (dQ(virtualChildCount)) {
            View virtualChildAt2 = getVirtualChildAt(virtualChildCount - 1);
            if (virtualChildAt2 != null) {
                LayoutParams layoutParams2 = (LayoutParams) virtualChildAt2.getLayoutParams();
                if (zCN) {
                    right = (virtualChildAt2.getLeft() - layoutParams2.leftMargin) - this.akh;
                } else {
                    right = virtualChildAt2.getRight() + layoutParams2.rightMargin;
                }
            } else if (zCN) {
                right = getPaddingLeft();
            } else {
                right = (getWidth() - getPaddingRight()) - this.akh;
            }
            b(canvas, right);
        }
    }

    void a(Canvas canvas, int i) {
        this.aip.setBounds(getPaddingLeft() + this.akk, i, (getWidth() - getPaddingRight()) - this.akk, this.aki + i);
        this.aip.draw(canvas);
    }

    void b(Canvas canvas, int i) {
        this.aip.setBounds(i, getPaddingTop() + this.akk, this.akh + i, (getHeight() - getPaddingBottom()) - this.akk);
        this.aip.draw(canvas);
    }

    public void setBaselineAligned(boolean z) {
        this.ajZ = z;
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.ake = z;
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.aka < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.aka;
        if (childCount <= i2) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.aka == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.akb;
        if (this.gJ == 1 && (i = this.HE & 112) != 48) {
            if (i == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.akc) / 2;
            } else if (i == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.akc;
            }
        }
        return bottom + ((LayoutParams) childAt.getLayoutParams()).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.aka;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i < 0 || i >= getChildCount()) {
            throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
        }
        this.aka = i;
    }

    View getVirtualChildAt(int i) {
        return getChildAt(i);
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.akd;
    }

    public void setWeightSum(float f) {
        this.akd = Math.max(0.0f, f);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.gJ == 1) {
            at(i, i2);
        } else {
            au(i, i2);
        }
    }

    protected boolean dQ(int i) {
        if (i == 0) {
            return (this.akj & 1) != 0;
        }
        if (i == getChildCount()) {
            return (this.akj & 4) != 0;
        }
        if ((this.akj & 2) == 0) {
            return false;
        }
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (getChildAt(i2).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:150:0x0333  */
    /* JADX WARN: Code duplicated, block: B:156:0x0340  */
    void at(int i, int i2) {
        int i3;
        int i4;
        int iCombineMeasuredStates;
        int iMax;
        int i5;
        float f;
        int i6;
        int i7;
        boolean z;
        boolean z2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iMax2;
        int i14;
        int i15;
        View view;
        int iMax3;
        boolean z3;
        int iMax4;
        this.akc = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int i16 = this.aka;
        boolean z4 = this.ake;
        float f2 = 0.0f;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int iC = 0;
        boolean z5 = false;
        boolean z6 = true;
        boolean z7 = false;
        while (true) {
            int i22 = 8;
            int i23 = i20;
            if (iC < virtualChildCount) {
                View virtualChildAt = getVirtualChildAt(iC);
                if (virtualChildAt == null) {
                    this.akc += dR(iC);
                    i12 = virtualChildCount;
                    i20 = i23;
                    i13 = mode2;
                } else {
                    int i24 = i17;
                    if (virtualChildAt.getVisibility() == 8) {
                        iC += C(virtualChildAt, iC);
                        i12 = virtualChildCount;
                        i20 = i23;
                        i17 = i24;
                        i13 = mode2;
                    } else {
                        if (dQ(iC)) {
                            this.akc += this.aki;
                        }
                        LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                        float f3 = f2 + layoutParams.weight;
                        if (mode2 == 1073741824 && layoutParams.height == 0 && layoutParams.weight > 0.0f) {
                            int i25 = this.akc;
                            this.akc = Math.max(i25, layoutParams.topMargin + i25 + layoutParams.bottomMargin);
                            iMax3 = i19;
                            view = virtualChildAt;
                            i14 = i21;
                            i12 = virtualChildCount;
                            i10 = i24;
                            i11 = i18;
                            z5 = true;
                            i15 = iC;
                            i13 = mode2;
                            iMax2 = i23;
                        } else {
                            int i26 = i18;
                            if (layoutParams.height != 0 || layoutParams.weight <= 0.0f) {
                                i9 = Integer.MIN_VALUE;
                            } else {
                                layoutParams.height = -2;
                                i9 = 0;
                            }
                            i10 = i24;
                            int i27 = i9;
                            i11 = i26;
                            int i28 = i19;
                            i12 = virtualChildCount;
                            i13 = mode2;
                            iMax2 = i23;
                            i14 = i21;
                            i15 = iC;
                            b(virtualChildAt, iC, i, 0, i2, f3 == 0.0f ? this.akc : 0);
                            if (i27 != Integer.MIN_VALUE) {
                                layoutParams.height = i27;
                            }
                            int measuredHeight = virtualChildAt.getMeasuredHeight();
                            int i29 = this.akc;
                            view = virtualChildAt;
                            this.akc = Math.max(i29, i29 + measuredHeight + layoutParams.topMargin + layoutParams.bottomMargin + bN(view));
                            iMax3 = z4 ? Math.max(measuredHeight, i28) : i28;
                        }
                        if (i16 >= 0 && i16 == i15 + 1) {
                            this.akb = this.akc;
                        }
                        if (i15 < i16 && layoutParams.weight > 0.0f) {
                            throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                        }
                        if (mode == 1073741824 || layoutParams.width != -1) {
                            z3 = false;
                        } else {
                            z3 = true;
                            z7 = true;
                        }
                        int i30 = layoutParams.leftMargin + layoutParams.rightMargin;
                        int measuredWidth = view.getMeasuredWidth() + i30;
                        int iMax5 = Math.max(i11, measuredWidth);
                        int iCombineMeasuredStates2 = View.combineMeasuredStates(i10, view.getMeasuredState());
                        boolean z8 = z6 && layoutParams.width == -1;
                        if (layoutParams.weight > 0.0f) {
                            if (!z3) {
                                i30 = measuredWidth;
                            }
                            iMax2 = Math.max(iMax2, i30);
                            iMax4 = i14;
                        } else {
                            if (!z3) {
                                i30 = measuredWidth;
                            }
                            iMax4 = Math.max(i14, i30);
                        }
                        int iC2 = C(view, i15) + i15;
                        i19 = iMax3;
                        z6 = z8;
                        i20 = iMax2;
                        f2 = f3;
                        i21 = iMax4;
                        i17 = iCombineMeasuredStates2;
                        iC = iC2;
                        i18 = iMax5;
                    }
                }
                iC++;
                mode2 = i13;
                virtualChildCount = i12;
            } else {
                int i31 = i17;
                int i32 = i19;
                int i33 = i21;
                int i34 = virtualChildCount;
                int iMax6 = i18;
                int i35 = mode2;
                if (this.akc > 0) {
                    i3 = i34;
                    if (dQ(i3)) {
                        this.akc += this.aki;
                    }
                } else {
                    i3 = i34;
                }
                if (z4) {
                    i4 = i35;
                    if (i4 == Integer.MIN_VALUE || i4 == 0) {
                        this.akc = 0;
                        int iC3 = 0;
                        while (iC3 < i3) {
                            View virtualChildAt2 = getVirtualChildAt(iC3);
                            if (virtualChildAt2 == null) {
                                this.akc += dR(iC3);
                            } else if (virtualChildAt2.getVisibility() == i22) {
                                iC3 += C(virtualChildAt2, iC3);
                            } else {
                                LayoutParams layoutParams2 = (LayoutParams) virtualChildAt2.getLayoutParams();
                                int i36 = this.akc;
                                this.akc = Math.max(i36, i36 + i32 + layoutParams2.topMargin + layoutParams2.bottomMargin + bN(virtualChildAt2));
                            }
                            iC3++;
                            i22 = 8;
                        }
                    }
                } else {
                    i4 = i35;
                }
                this.akc += getPaddingTop() + getPaddingBottom();
                int iResolveSizeAndState = View.resolveSizeAndState(Math.max(this.akc, getSuggestedMinimumHeight()), i2, 0);
                int i37 = (16777215 & iResolveSizeAndState) - this.akc;
                if (z5 || (i37 != 0 && f2 > 0.0f)) {
                    float f4 = this.akd;
                    if (f4 > 0.0f) {
                        f2 = f4;
                    }
                    this.akc = 0;
                    float f5 = f2;
                    int i38 = 0;
                    int iMax7 = i33;
                    iCombineMeasuredStates = i31;
                    while (i38 < i3) {
                        View virtualChildAt3 = getVirtualChildAt(i38);
                        if (virtualChildAt3.getVisibility() == 8) {
                            f = f5;
                        } else {
                            LayoutParams layoutParams3 = (LayoutParams) virtualChildAt3.getLayoutParams();
                            float f6 = layoutParams3.weight;
                            if (f6 > 0.0f) {
                                int i39 = (int) ((i37 * f6) / f5);
                                i5 = i37 - i39;
                                f = f5 - f6;
                                int childMeasureSpec = getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + layoutParams3.leftMargin + layoutParams3.rightMargin, layoutParams3.width);
                                if (layoutParams3.height == 0) {
                                    i8 = 1073741824;
                                    if (i4 == 1073741824) {
                                        if (i39 <= 0) {
                                            i39 = 0;
                                        }
                                        virtualChildAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i39, 1073741824));
                                    }
                                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, virtualChildAt3.getMeasuredState() & (-256));
                                } else {
                                    i8 = 1073741824;
                                }
                                int measuredHeight2 = virtualChildAt3.getMeasuredHeight() + i39;
                                if (measuredHeight2 < 0) {
                                    measuredHeight2 = 0;
                                }
                                virtualChildAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight2, i8));
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, virtualChildAt3.getMeasuredState() & (-256));
                            } else {
                                i5 = i37;
                                f = f5;
                            }
                            int i40 = layoutParams3.leftMargin + layoutParams3.rightMargin;
                            int measuredWidth2 = virtualChildAt3.getMeasuredWidth() + i40;
                            iMax6 = Math.max(iMax6, measuredWidth2);
                            if (mode != 1073741824) {
                                i6 = iCombineMeasuredStates;
                                i7 = -1;
                                z = layoutParams3.width == -1;
                                if (!z) {
                                    i40 = measuredWidth2;
                                }
                                iMax7 = Math.max(iMax7, i40);
                                if (z6 || layoutParams3.width != i7) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                int i41 = this.akc;
                                this.akc = Math.max(i41, virtualChildAt3.getMeasuredHeight() + i41 + layoutParams3.topMargin + layoutParams3.bottomMargin + bN(virtualChildAt3));
                                z6 = z2;
                                i37 = i5;
                                iCombineMeasuredStates = i6;
                            } else {
                                i6 = iCombineMeasuredStates;
                                i7 = -1;
                            }
                            if (!z) {
                                i40 = measuredWidth2;
                            }
                            iMax7 = Math.max(iMax7, i40);
                            if (z6) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            int i42 = this.akc;
                            this.akc = Math.max(i42, virtualChildAt3.getMeasuredHeight() + i42 + layoutParams3.topMargin + layoutParams3.bottomMargin + bN(virtualChildAt3));
                            z6 = z2;
                            i37 = i5;
                            iCombineMeasuredStates = i6;
                        }
                        i38++;
                        f5 = f;
                    }
                    this.akc += getPaddingTop() + getPaddingBottom();
                    iMax = iMax7;
                } else {
                    iMax = Math.max(i33, i23);
                    if (z4 && i4 != 1073741824) {
                        for (int i43 = 0; i43 < i3; i43++) {
                            View virtualChildAt4 = getVirtualChildAt(i43);
                            if (virtualChildAt4 != null && virtualChildAt4.getVisibility() != 8 && ((LayoutParams) virtualChildAt4.getLayoutParams()).weight > 0.0f) {
                                virtualChildAt4.measure(View.MeasureSpec.makeMeasureSpec(virtualChildAt4.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i32, 1073741824));
                            }
                        }
                    }
                    iCombineMeasuredStates = i31;
                }
                if (z6 || mode == 1073741824) {
                    iMax = iMax6;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, iCombineMeasuredStates), iResolveSizeAndState);
                if (z7) {
                    ak(i3, i2);
                    return;
                }
                return;
            }
        }
    }

    private void ak(int i, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        for (int i3 = 0; i3 < i; i3++) {
            View virtualChildAt = getVirtualChildAt(i3);
            if (virtualChildAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                if (layoutParams.width == -1) {
                    int i4 = layoutParams.height;
                    layoutParams.height = virtualChildAt.getMeasuredHeight();
                    measureChildWithMargins(virtualChildAt, iMakeMeasureSpec, 0, i2, 0);
                    layoutParams.height = i4;
                }
            }
        }
    }

    void au(int i, int i2) {
        int[] iArr;
        int i3;
        int i4;
        int iMax;
        int iMax2;
        int i5;
        int i6;
        int i7;
        int baseline;
        int i8;
        int i9;
        int i10;
        boolean z;
        boolean z2;
        View view;
        int i11;
        boolean z3;
        int baseline2;
        this.akc = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (this.akf == null || this.akg == null) {
            this.akf = new int[4];
            this.akg = new int[4];
        }
        int[] iArr2 = this.akf;
        int[] iArr3 = this.akg;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        iArr3[3] = -1;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        boolean z4 = this.ajZ;
        boolean z5 = this.ake;
        int i12 = 1073741824;
        boolean z6 = mode == 1073741824;
        float f = 0.0f;
        int iC = 0;
        int iMax3 = 0;
        int i13 = 0;
        int iMax4 = 0;
        int iMax5 = 0;
        boolean z7 = false;
        int i14 = 0;
        boolean z8 = true;
        boolean z9 = false;
        while (true) {
            iArr = iArr3;
            if (iC >= virtualChildCount) {
                break;
            }
            View virtualChildAt = getVirtualChildAt(iC);
            if (virtualChildAt == null) {
                this.akc += dR(iC);
                z = z5;
                z2 = z4;
            } else if (virtualChildAt.getVisibility() == 8) {
                iC += C(virtualChildAt, iC);
                z = z5;
                z2 = z4;
            } else {
                if (dQ(iC)) {
                    this.akc += this.akh;
                }
                LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                float f2 = f + layoutParams.weight;
                if (mode == i12 && layoutParams.width == 0 && layoutParams.weight > 0.0f) {
                    if (z6) {
                        this.akc += layoutParams.leftMargin + layoutParams.rightMargin;
                    } else {
                        int i15 = this.akc;
                        this.akc = Math.max(i15, layoutParams.leftMargin + i15 + layoutParams.rightMargin);
                    }
                    if (z4) {
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                        virtualChildAt.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        i10 = iC;
                        z = z5;
                        z2 = z4;
                        view = virtualChildAt;
                        i11 = 1073741824;
                    } else {
                        i10 = iC;
                        z = z5;
                        z2 = z4;
                        view = virtualChildAt;
                        i11 = 1073741824;
                        z7 = true;
                    }
                } else {
                    if (layoutParams.width != 0 || layoutParams.weight <= 0.0f) {
                        i9 = Integer.MIN_VALUE;
                    } else {
                        layoutParams.width = -2;
                        i9 = 0;
                    }
                    i10 = iC;
                    int i16 = i9;
                    z = z5;
                    z2 = z4;
                    b(virtualChildAt, i10, i, f2 == 0.0f ? this.akc : 0, i2, 0);
                    if (i16 != Integer.MIN_VALUE) {
                        layoutParams.width = i16;
                    }
                    int measuredWidth = virtualChildAt.getMeasuredWidth();
                    if (z6) {
                        view = virtualChildAt;
                        this.akc += layoutParams.leftMargin + measuredWidth + layoutParams.rightMargin + bN(view);
                    } else {
                        view = virtualChildAt;
                        int i17 = this.akc;
                        this.akc = Math.max(i17, i17 + measuredWidth + layoutParams.leftMargin + layoutParams.rightMargin + bN(view));
                    }
                    if (z) {
                        iMax3 = Math.max(measuredWidth, iMax3);
                        i11 = 1073741824;
                    } else {
                        i11 = 1073741824;
                    }
                }
                if (mode2 == i11 || layoutParams.height != -1) {
                    z3 = false;
                } else {
                    z3 = true;
                    z9 = true;
                }
                int i18 = layoutParams.topMargin + layoutParams.bottomMargin;
                int measuredHeight = view.getMeasuredHeight() + i18;
                int iCombineMeasuredStates = View.combineMeasuredStates(i14, view.getMeasuredState());
                if (z2 && (baseline2 = view.getBaseline()) != -1) {
                    int i19 = ((((layoutParams.gravity < 0 ? this.HE : layoutParams.gravity) & 112) >> 4) & (-2)) >> 1;
                    iArr2[i19] = Math.max(iArr2[i19], baseline2);
                    iArr[i19] = Math.max(iArr[i19], measuredHeight - baseline2);
                }
                int iMax6 = Math.max(i13, measuredHeight);
                boolean z10 = z8 && layoutParams.height == -1;
                if (layoutParams.weight > 0.0f) {
                    if (!z3) {
                        i18 = measuredHeight;
                    }
                    iMax5 = Math.max(iMax5, i18);
                } else {
                    int i20 = iMax5;
                    if (z3) {
                        measuredHeight = i18;
                    }
                    iMax4 = Math.max(iMax4, measuredHeight);
                    iMax5 = i20;
                }
                i13 = iMax6;
                i14 = iCombineMeasuredStates;
                z8 = z10;
                iC = C(view, i10) + i10;
                f = f2;
            }
            iC++;
            iArr3 = iArr;
            z5 = z;
            z4 = z2;
            i12 = 1073741824;
        }
        boolean z11 = z5;
        boolean z12 = z4;
        int iMax7 = i13;
        int i21 = iMax4;
        int i22 = iMax5;
        int i23 = i14;
        if (this.akc > 0 && dQ(virtualChildCount)) {
            this.akc += this.akh;
        }
        if (iArr2[1] != -1 || iArr2[0] != -1 || iArr2[2] != -1 || iArr2[3] != -1) {
            iMax7 = Math.max(iMax7, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
        }
        if (z11 && (mode == Integer.MIN_VALUE || mode == 0)) {
            this.akc = 0;
            int iC2 = 0;
            while (iC2 < virtualChildCount) {
                View virtualChildAt2 = getVirtualChildAt(iC2);
                if (virtualChildAt2 == null) {
                    this.akc += dR(iC2);
                } else if (virtualChildAt2.getVisibility() == 8) {
                    iC2 += C(virtualChildAt2, iC2);
                } else {
                    LayoutParams layoutParams2 = (LayoutParams) virtualChildAt2.getLayoutParams();
                    if (z6) {
                        this.akc += layoutParams2.leftMargin + iMax3 + layoutParams2.rightMargin + bN(virtualChildAt2);
                    } else {
                        int i24 = this.akc;
                        this.akc = Math.max(i24, i24 + iMax3 + layoutParams2.leftMargin + layoutParams2.rightMargin + bN(virtualChildAt2));
                    }
                }
                iC2++;
                iMax7 = iMax7;
            }
            i3 = iMax7;
        } else {
            i3 = iMax7;
        }
        this.akc += getPaddingLeft() + getPaddingRight();
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(this.akc, getSuggestedMinimumWidth()), i, 0);
        int i25 = (16777215 & iResolveSizeAndState) - this.akc;
        if (z7 || (i25 != 0 && f > 0.0f)) {
            float f3 = this.akd;
            if (f3 > 0.0f) {
                f = f3;
            }
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            this.akc = 0;
            int i26 = i21;
            int iCombineMeasuredStates2 = i23;
            int iMax8 = -1;
            float f4 = f;
            int i27 = 0;
            while (i27 < virtualChildCount) {
                View virtualChildAt3 = getVirtualChildAt(i27);
                if (virtualChildAt3 == null) {
                    i5 = i25;
                    virtualChildCount = virtualChildCount;
                } else if (virtualChildAt3.getVisibility() == 8) {
                    i5 = i25;
                    virtualChildCount = virtualChildCount;
                } else {
                    LayoutParams layoutParams3 = (LayoutParams) virtualChildAt3.getLayoutParams();
                    float f5 = layoutParams3.weight;
                    if (f5 > 0.0f) {
                        int i28 = (int) ((i25 * f5) / f4);
                        float f6 = f4 - f5;
                        int i29 = i25 - i28;
                        int childMeasureSpec = getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + layoutParams3.topMargin + layoutParams3.bottomMargin, layoutParams3.height);
                        if (layoutParams3.width == 0) {
                            i8 = 1073741824;
                            if (mode == 1073741824) {
                                if (i28 <= 0) {
                                    i28 = 0;
                                }
                                virtualChildAt3.measure(View.MeasureSpec.makeMeasureSpec(i28, 1073741824), childMeasureSpec);
                            }
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, virtualChildAt3.getMeasuredState() & WebView.NIGHT_MODE_COLOR);
                            f4 = f6;
                            i5 = i29;
                        } else {
                            i8 = 1073741824;
                        }
                        int measuredWidth2 = virtualChildAt3.getMeasuredWidth() + i28;
                        if (measuredWidth2 < 0) {
                            measuredWidth2 = 0;
                        }
                        virtualChildAt3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i8), childMeasureSpec);
                        iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, virtualChildAt3.getMeasuredState() & WebView.NIGHT_MODE_COLOR);
                        f4 = f6;
                        i5 = i29;
                    } else {
                        i5 = i25;
                    }
                    if (z6) {
                        this.akc += virtualChildAt3.getMeasuredWidth() + layoutParams3.leftMargin + layoutParams3.rightMargin + bN(virtualChildAt3);
                        i6 = 1073741824;
                    } else {
                        int i30 = this.akc;
                        this.akc = Math.max(i30, virtualChildAt3.getMeasuredWidth() + i30 + layoutParams3.leftMargin + layoutParams3.rightMargin + bN(virtualChildAt3));
                        i6 = 1073741824;
                    }
                    boolean z13 = mode2 != i6 && layoutParams3.height == -1;
                    int i31 = layoutParams3.topMargin + layoutParams3.bottomMargin;
                    int measuredHeight2 = virtualChildAt3.getMeasuredHeight() + i31;
                    iMax8 = Math.max(iMax8, measuredHeight2);
                    if (!z13) {
                        i31 = measuredHeight2;
                    }
                    int iMax9 = Math.max(i26, i31);
                    if (z8) {
                        i7 = -1;
                        boolean z14 = layoutParams3.height == -1;
                        if (!z12 && (baseline = virtualChildAt3.getBaseline()) != i7) {
                            int i32 = ((((layoutParams3.gravity < 0 ? this.HE : layoutParams3.gravity) & 112) >> 4) & (-2)) >> 1;
                            iArr2[i32] = Math.max(iArr2[i32], baseline);
                            iArr[i32] = Math.max(iArr[i32], measuredHeight2 - baseline);
                        }
                        i26 = iMax9;
                        z8 = z14;
                        f4 = f4;
                    } else {
                        i7 = -1;
                    }
                    if (!z12) {
                    }
                    i26 = iMax9;
                    z8 = z14;
                    f4 = f4;
                }
                i27++;
                i25 = i5;
                virtualChildCount = virtualChildCount;
            }
            i4 = virtualChildCount;
            this.akc += getPaddingLeft() + getPaddingRight();
            iMax = (iArr2[1] == -1 && iArr2[0] == -1 && iArr2[2] == -1 && iArr2[3] == -1) ? iMax8 : Math.max(iMax8, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
            i23 = iCombineMeasuredStates2;
            iMax2 = i26;
        } else {
            iMax2 = Math.max(i21, i22);
            if (z11 && mode != 1073741824) {
                for (int i33 = 0; i33 < virtualChildCount; i33++) {
                    View virtualChildAt4 = getVirtualChildAt(i33);
                    if (virtualChildAt4 != null && virtualChildAt4.getVisibility() != 8 && ((LayoutParams) virtualChildAt4.getLayoutParams()).weight > 0.0f) {
                        virtualChildAt4.measure(View.MeasureSpec.makeMeasureSpec(iMax3, 1073741824), View.MeasureSpec.makeMeasureSpec(virtualChildAt4.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i4 = virtualChildCount;
            iMax = i3;
        }
        if (z8 || mode2 == 1073741824) {
            iMax2 = iMax;
        }
        setMeasuredDimension(iResolveSizeAndState | (i23 & WebView.NIGHT_MODE_COLOR), View.resolveSizeAndState(Math.max(iMax2 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, i23 << 16));
        if (z9) {
            av(i4, i);
        }
    }

    private void av(int i, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        for (int i3 = 0; i3 < i; i3++) {
            View virtualChildAt = getVirtualChildAt(i3);
            if (virtualChildAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                if (layoutParams.height == -1) {
                    int i4 = layoutParams.width;
                    layoutParams.width = virtualChildAt.getMeasuredWidth();
                    measureChildWithMargins(virtualChildAt, i2, 0, iMakeMeasureSpec, 0);
                    layoutParams.width = i4;
                }
            }
        }
    }

    void b(View view, int i, int i2, int i3, int i4, int i5) {
        measureChildWithMargins(view, i2, i3, i4, i5);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.gJ == 1) {
            m(i, i2, i3, i4);
        } else {
            n(i, i2, i3, i4);
        }
    }

    void m(int i, int i2, int i3, int i4) {
        int paddingTop;
        int i5;
        int paddingLeft = getPaddingLeft();
        int i6 = i3 - i;
        int paddingRight = i6 - getPaddingRight();
        int paddingRight2 = (i6 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i7 = this.HE;
        int i8 = i7 & 112;
        int i9 = i7 & 8388615;
        if (i8 == 16) {
            paddingTop = getPaddingTop() + (((i4 - i2) - this.akc) / 2);
        } else if (i8 == 80) {
            paddingTop = ((getPaddingTop() + i4) - i2) - this.akc;
        } else {
            paddingTop = getPaddingTop();
        }
        int iC = 0;
        while (iC < virtualChildCount) {
            View virtualChildAt = getVirtualChildAt(iC);
            if (virtualChildAt == null) {
                paddingTop += dR(iC);
            } else if (virtualChildAt.getVisibility() != 8) {
                int measuredWidth = virtualChildAt.getMeasuredWidth();
                int measuredHeight = virtualChildAt.getMeasuredHeight();
                LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                int i10 = layoutParams.gravity;
                if (i10 < 0) {
                    i10 = i9;
                }
                int absoluteGravity = android.support.v4.view.c.getAbsoluteGravity(i10, android.support.v4.view.t.al(this)) & 7;
                if (absoluteGravity == 1) {
                    i5 = ((((paddingRight2 - measuredWidth) / 2) + paddingLeft) + layoutParams.leftMargin) - layoutParams.rightMargin;
                } else if (absoluteGravity == 5) {
                    i5 = (paddingRight - measuredWidth) - layoutParams.rightMargin;
                } else {
                    i5 = layoutParams.leftMargin + paddingLeft;
                }
                if (dQ(iC)) {
                    paddingTop += this.aki;
                }
                int i11 = paddingTop + layoutParams.topMargin;
                k(virtualChildAt, i5, i11 + bM(virtualChildAt), measuredWidth, measuredHeight);
                int iBN = i11 + measuredHeight + layoutParams.bottomMargin + bN(virtualChildAt);
                iC += C(virtualChildAt, iC);
                paddingTop = iBN;
            }
            iC++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:48:0x010e  */
    void n(int i, int i2, int i3, int i4) {
        int paddingLeft;
        int i5;
        int i6;
        int i7;
        int i8;
        int baseline;
        int i9;
        int i10;
        int measuredHeight;
        int i11;
        int i12;
        boolean zCN = bo.cN(this);
        int paddingTop = getPaddingTop();
        int i13 = i4 - i2;
        int paddingBottom = i13 - getPaddingBottom();
        int paddingBottom2 = (i13 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i14 = this.HE;
        int i15 = i14 & 112;
        boolean z = this.ajZ;
        int[] iArr = this.akf;
        int[] iArr2 = this.akg;
        int absoluteGravity = android.support.v4.view.c.getAbsoluteGravity(8388615 & i14, android.support.v4.view.t.al(this));
        if (absoluteGravity == 1) {
            paddingLeft = getPaddingLeft() + (((i3 - i) - this.akc) / 2);
        } else if (absoluteGravity == 5) {
            paddingLeft = ((getPaddingLeft() + i3) - i) - this.akc;
        } else {
            paddingLeft = getPaddingLeft();
        }
        if (zCN) {
            i5 = virtualChildCount - 1;
            i6 = -1;
        } else {
            i5 = 0;
            i6 = 1;
        }
        int iC = 0;
        while (iC < virtualChildCount) {
            int i16 = i5 + (i6 * iC);
            View virtualChildAt = getVirtualChildAt(i16);
            if (virtualChildAt == null) {
                paddingLeft += dR(i16);
                i7 = virtualChildCount;
            } else if (virtualChildAt.getVisibility() != 8) {
                int measuredWidth = virtualChildAt.getMeasuredWidth();
                int measuredHeight2 = virtualChildAt.getMeasuredHeight();
                LayoutParams layoutParams = (LayoutParams) virtualChildAt.getLayoutParams();
                if (z) {
                    i8 = iC;
                    i7 = virtualChildCount;
                    baseline = layoutParams.height != -1 ? virtualChildAt.getBaseline() : -1;
                    i9 = layoutParams.gravity;
                    if (i9 < 0) {
                        i9 = i15;
                    }
                    i10 = i9 & 112;
                    if (i10 != 16) {
                        measuredHeight = ((((paddingBottom2 - measuredHeight2) / 2) + paddingTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                    } else if (i10 != 48) {
                        i11 = layoutParams.topMargin + paddingTop;
                        if (baseline != -1) {
                            measuredHeight = i11 + (iArr[1] - baseline);
                        } else {
                            measuredHeight = i11;
                        }
                    } else if (i10 != 80) {
                        measuredHeight = paddingTop;
                    } else {
                        i12 = (paddingBottom - measuredHeight2) - layoutParams.bottomMargin;
                        if (baseline != -1) {
                            measuredHeight = i12 - (iArr2[2] - (virtualChildAt.getMeasuredHeight() - baseline));
                        } else {
                            measuredHeight = i12;
                        }
                    }
                    if (dQ(i16)) {
                        paddingLeft += this.akh;
                    }
                    int i17 = layoutParams.leftMargin + paddingLeft;
                    k(virtualChildAt, i17 + bM(virtualChildAt), measuredHeight, measuredWidth, measuredHeight2);
                    int iBN = i17 + measuredWidth + layoutParams.rightMargin + bN(virtualChildAt);
                    iC = i8 + C(virtualChildAt, i16);
                    paddingLeft = iBN;
                } else {
                    i8 = iC;
                    i7 = virtualChildCount;
                }
                i9 = layoutParams.gravity;
                if (i9 < 0) {
                    i9 = i15;
                }
                i10 = i9 & 112;
                if (i10 != 16) {
                    measuredHeight = ((((paddingBottom2 - measuredHeight2) / 2) + paddingTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                } else if (i10 != 48) {
                    i11 = layoutParams.topMargin + paddingTop;
                    if (baseline != -1) {
                        measuredHeight = i11 + (iArr[1] - baseline);
                    } else {
                        measuredHeight = i11;
                    }
                } else if (i10 != 80) {
                    measuredHeight = paddingTop;
                } else {
                    i12 = (paddingBottom - measuredHeight2) - layoutParams.bottomMargin;
                    if (baseline != -1) {
                        measuredHeight = i12 - (iArr2[2] - (virtualChildAt.getMeasuredHeight() - baseline));
                    } else {
                        measuredHeight = i12;
                    }
                }
                if (dQ(i16)) {
                    paddingLeft += this.akh;
                }
                int i18 = layoutParams.leftMargin + paddingLeft;
                k(virtualChildAt, i18 + bM(virtualChildAt), measuredHeight, measuredWidth, measuredHeight2);
                int iBN2 = i18 + measuredWidth + layoutParams.rightMargin + bN(virtualChildAt);
                iC = i8 + C(virtualChildAt, i16);
                paddingLeft = iBN2;
            } else {
                i7 = virtualChildCount;
            }
            iC++;
            virtualChildCount = i7;
            i15 = i15;
            paddingTop = paddingTop;
        }
    }

    private void k(View view, int i, int i2, int i3, int i4) {
        view.layout(i, i2, i3 + i, i4 + i2);
    }

    public void setOrientation(int i) {
        if (this.gJ != i) {
            this.gJ = i;
            requestLayout();
        }
    }

    public int getOrientation() {
        return this.gJ;
    }

    public void setGravity(int i) {
        if (this.HE != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.HE = i;
            requestLayout();
        }
    }

    public int getGravity() {
        return this.HE;
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.HE;
        if ((8388615 & i3) != i2) {
            this.HE = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setVerticalGravity(int i) {
        int i2 = i & 112;
        int i3 = this.HE;
        if ((i3 & 112) != i2) {
            this.HE = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: mo, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        int i = this.gJ;
        if (i == 0) {
            return new LayoutParams(-2, -2);
        }
        if (i == 1) {
            return new LayoutParams(-1, -2);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(LinearLayoutCompat.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(LinearLayoutCompat.class.getName());
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int gravity;
        public float weight;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.gravity = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.v7.a.a.j.LinearLayoutCompat_Layout);
            this.weight = typedArrayObtainStyledAttributes.getFloat(android.support.v7.a.a.j.LinearLayoutCompat_Layout_android_layout_weight, 0.0f);
            this.gravity = typedArrayObtainStyledAttributes.getInt(android.support.v7.a.a.j.LinearLayoutCompat_Layout_android_layout_gravity, -1);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.gravity = -1;
            this.weight = 0.0f;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.gravity = -1;
        }
    }
}
