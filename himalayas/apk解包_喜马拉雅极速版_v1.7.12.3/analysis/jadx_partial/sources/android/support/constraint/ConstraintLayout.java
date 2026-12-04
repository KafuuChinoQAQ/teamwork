package android.support.constraint;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.support.constraint.a.a.e;
import android.support.constraint.a.a.g;
import android.support.constraint.a.a.i;
import android.support.constraint.a.a.m;
import android.support.constraint.a.f;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    g cA;
    private int cB;
    private int cC;
    private int cD;
    private int cE;
    private boolean cF;
    private int cG;
    private a cH;
    private int cI;
    private HashMap<String, Integer> cJ;
    private int cK;
    private int cL;
    int cM;
    int cN;
    int cO;
    int cP;
    private f cQ;
    SparseArray<View> cx;
    private ArrayList<ConstraintHelper> cy;
    private final ArrayList<android.support.constraint.a.a.f> cz;

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public void setDesignInformation(int i, Object obj, Object obj2) {
        if (i == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.cJ == null) {
                this.cJ = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.cJ.put(strSubstring, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    public Object b(int i, Object obj) {
        if (i != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.cJ;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.cJ.get(str);
    }

    public ConstraintLayout(Context context) {
        super(context);
        this.cx = new SparseArray<>();
        this.cy = new ArrayList<>(4);
        this.cz = new ArrayList<>(100);
        this.cA = new g();
        this.cB = 0;
        this.cC = 0;
        this.cD = Integer.MAX_VALUE;
        this.cE = Integer.MAX_VALUE;
        this.cF = true;
        this.cG = 7;
        this.cH = null;
        this.cI = -1;
        this.cJ = new HashMap<>();
        this.cK = -1;
        this.cL = -1;
        this.cM = -1;
        this.cN = -1;
        this.cO = 0;
        this.cP = 0;
        b(null);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.cx = new SparseArray<>();
        this.cy = new ArrayList<>(4);
        this.cz = new ArrayList<>(100);
        this.cA = new g();
        this.cB = 0;
        this.cC = 0;
        this.cD = Integer.MAX_VALUE;
        this.cE = Integer.MAX_VALUE;
        this.cF = true;
        this.cG = 7;
        this.cH = null;
        this.cI = -1;
        this.cJ = new HashMap<>();
        this.cK = -1;
        this.cL = -1;
        this.cM = -1;
        this.cN = -1;
        this.cO = 0;
        this.cP = 0;
        b(attributeSet);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.cx = new SparseArray<>();
        this.cy = new ArrayList<>(4);
        this.cz = new ArrayList<>(100);
        this.cA = new g();
        this.cB = 0;
        this.cC = 0;
        this.cD = Integer.MAX_VALUE;
        this.cE = Integer.MAX_VALUE;
        this.cF = true;
        this.cG = 7;
        this.cH = null;
        this.cI = -1;
        this.cJ = new HashMap<>();
        this.cK = -1;
        this.cL = -1;
        this.cM = -1;
        this.cN = -1;
        this.cO = 0;
        this.cP = 0;
        b(attributeSet);
    }

    @Override // android.view.View
    public void setId(int i) {
        this.cx.remove(getId());
        super.setId(i);
        this.cx.put(getId(), this);
    }

    private void b(AttributeSet attributeSet) {
        this.cA.p(this);
        this.cx.put(getId(), this);
        this.cH = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.C0005b.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == b.C0005b.ConstraintLayout_Layout_android_minWidth) {
                    this.cB = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.cB);
                } else if (index == b.C0005b.ConstraintLayout_Layout_android_minHeight) {
                    this.cC = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.cC);
                } else if (index == b.C0005b.ConstraintLayout_Layout_android_maxWidth) {
                    this.cD = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.cD);
                } else if (index == b.C0005b.ConstraintLayout_Layout_android_maxHeight) {
                    this.cE = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.cE);
                } else if (index == b.C0005b.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.cG = typedArrayObtainStyledAttributes.getInt(index, this.cG);
                } else if (index == b.C0005b.ConstraintLayout_Layout_constraintSet) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        this.cH = new a();
                        this.cH.i(getContext(), resourceId);
                    } catch (Resources.NotFoundException unused) {
                        this.cH = null;
                    }
                    this.cI = resourceId;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.cA.setOptimizationLevel(this.cG);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (Build.VERSION.SDK_INT < 14) {
            onViewAdded(view);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
        if (Build.VERSION.SDK_INT < 14) {
            onViewRemoved(view);
        }
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        if (Build.VERSION.SDK_INT >= 14) {
            super.onViewAdded(view);
        }
        android.support.constraint.a.a.f fVarF = f(view);
        if ((view instanceof Guideline) && !(fVarF instanceof i)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            layoutParams.dZ = new i();
            layoutParams.dM = true;
            ((i) layoutParams.dZ).setOrientation(layoutParams.orientation);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.at();
            ((LayoutParams) view.getLayoutParams()).dN = true;
            if (!this.cy.contains(constraintHelper)) {
                this.cy.add(constraintHelper);
            }
        }
        this.cx.put(view.getId(), view);
        this.cF = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        if (Build.VERSION.SDK_INT >= 14) {
            super.onViewRemoved(view);
        }
        this.cx.remove(view.getId());
        android.support.constraint.a.a.f fVarF = f(view);
        this.cA.i(fVarF);
        this.cy.remove(view);
        this.cz.remove(fVarF);
        this.cF = true;
    }

    public void setMinWidth(int i) {
        if (i == this.cB) {
            return;
        }
        this.cB = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.cC) {
            return;
        }
        this.cC = i;
        requestLayout();
    }

    public int getMinWidth() {
        return this.cB;
    }

    public int getMinHeight() {
        return this.cC;
    }

    public void setMaxWidth(int i) {
        if (i == this.cD) {
            return;
        }
        this.cD = i;
        requestLayout();
    }

    public void setMaxHeight(int i) {
        if (i == this.cE) {
            return;
        }
        this.cE = i;
        requestLayout();
    }

    public int getMaxWidth() {
        return this.cD;
    }

    public int getMaxHeight() {
        return this.cE;
    }

    private void au() {
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            if (getChildAt(i).isLayoutRequested()) {
                z = true;
                break;
            }
        }
        if (z) {
            this.cz.clear();
            av();
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:131:0x0205  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v0, types: [android.support.constraint.ConstraintLayout] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v67 */
    private void av() {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        int i5;
        int i6;
        android.support.constraint.a.a.f fVarX;
        android.support.constraint.a.a.f fVarX2;
        android.support.constraint.a.a.f fVarX3;
        android.support.constraint.a.a.f fVarX4;
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        ?? r3 = 0;
        if (zIsInEditMode) {
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    x(childAt.getId()).S(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        for (int i8 = 0; i8 < childCount; i8++) {
            android.support.constraint.a.a.f fVarF = f(getChildAt(i8));
            if (fVarF != null) {
                fVarF.reset();
            }
        }
        if (this.cI != -1) {
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt2 = getChildAt(i9);
                if (childAt2.getId() == this.cI && (childAt2 instanceof Constraints)) {
                    this.cH = ((Constraints) childAt2).getConstraintSet();
                }
            }
        }
        a aVar = this.cH;
        if (aVar != null) {
            aVar.d(this);
        }
        this.cA.bU();
        int size = this.cy.size();
        if (size > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                this.cy.get(i10).a(this);
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt3 = getChildAt(i11);
            if (childAt3 instanceof Placeholder) {
                ((Placeholder) childAt3).a(this);
            }
        }
        int i12 = 0;
        while (i12 < childCount) {
            View childAt4 = getChildAt(i12);
            android.support.constraint.a.a.f fVarF2 = f(childAt4);
            if (fVarF2 != null) {
                LayoutParams layoutParams = (LayoutParams) childAt4.getLayoutParams();
                layoutParams.validate();
                if (layoutParams.ea) {
                    layoutParams.ea = r3;
                } else if (zIsInEditMode) {
                    try {
                        String resourceName2 = getResources().getResourceName(childAt4.getId());
                        setDesignInformation(r3, resourceName2, Integer.valueOf(childAt4.getId()));
                        x(childAt4.getId()).S(resourceName2.substring(resourceName2.indexOf("id/") + 3));
                    } catch (Resources.NotFoundException unused2) {
                    }
                }
                fVarF2.setVisibility(childAt4.getVisibility());
                if (layoutParams.dO) {
                    fVarF2.setVisibility(8);
                }
                fVarF2.p(childAt4);
                this.cA.f(fVarF2);
                if (!layoutParams.dK || !layoutParams.dJ) {
                    this.cz.add(fVarF2);
                }
                if (layoutParams.dM) {
                    i iVar = (i) fVarF2;
                    int i13 = layoutParams.dW;
                    int i14 = layoutParams.dX;
                    float f2 = layoutParams.dY;
                    if (Build.VERSION.SDK_INT < 17) {
                        i13 = layoutParams.cR;
                        i14 = layoutParams.cS;
                        f2 = layoutParams.cT;
                    }
                    if (f2 != -1.0f) {
                        iVar.h(f2);
                    } else if (i13 != -1) {
                        iVar.Q(i13);
                    } else if (i14 != -1) {
                        iVar.R(i14);
                    }
                } else if (layoutParams.cU != -1 || layoutParams.cV != -1 || layoutParams.cW != -1 || layoutParams.cX != -1 || layoutParams.dh != -1 || layoutParams.dg != -1 || layoutParams.di != -1 || layoutParams.dj != -1 || layoutParams.cY != -1 || layoutParams.cZ != -1 || layoutParams.da != -1 || layoutParams.db != -1 || layoutParams.dc != -1 || layoutParams.dF != -1 || layoutParams.dG != -1 || layoutParams.dd != -1 || layoutParams.width == -1 || layoutParams.height == -1) {
                    int i15 = layoutParams.dP;
                    int i16 = layoutParams.dQ;
                    int i17 = layoutParams.dR;
                    int i18 = layoutParams.dS;
                    int i19 = layoutParams.dT;
                    int i20 = layoutParams.dU;
                    float f3 = layoutParams.dV;
                    if (Build.VERSION.SDK_INT < 17) {
                        int i21 = layoutParams.cU;
                        int i22 = layoutParams.cV;
                        int i23 = layoutParams.cW;
                        int i24 = layoutParams.cX;
                        int i25 = layoutParams.dk;
                        int i26 = layoutParams.dm;
                        float f4 = layoutParams.dq;
                        if (i21 != -1 || i22 != -1) {
                            i15 = i21;
                            i = i22;
                        } else if (layoutParams.dh != -1) {
                            i15 = layoutParams.dh;
                            i = i22;
                        } else if (layoutParams.dg != -1) {
                            i15 = i21;
                            i = layoutParams.dg;
                        } else {
                            i15 = i21;
                            i = i22;
                        }
                        if (i23 != -1 || i24 != -1) {
                            i3 = i25;
                            i2 = i26;
                            i4 = i24;
                            f = f4;
                            i5 = i23;
                        } else if (layoutParams.di != -1) {
                            i3 = i25;
                            i2 = i26;
                            i4 = i24;
                            f = f4;
                            i5 = layoutParams.di;
                        } else if (layoutParams.dj != -1) {
                            i3 = i25;
                            i2 = i26;
                            i4 = layoutParams.dj;
                            f = f4;
                            i5 = i23;
                        } else {
                            i3 = i25;
                            i2 = i26;
                            i4 = i24;
                            f = f4;
                            i5 = i23;
                        }
                    } else {
                        i = i16;
                        i2 = i20;
                        i3 = i19;
                        i4 = i18;
                        f = f3;
                        i5 = i17;
                    }
                    if (layoutParams.dd != -1) {
                        android.support.constraint.a.a.f fVarX5 = x(layoutParams.dd);
                        if (fVarX5 != null) {
                            fVarF2.a(fVarX5, layoutParams.df, layoutParams.de);
                        }
                    } else {
                        if (i15 != -1) {
                            android.support.constraint.a.a.f fVarX6 = x(i15);
                            if (fVarX6 != null) {
                                fVarF2.a(e.c.LEFT, fVarX6, e.c.LEFT, layoutParams.leftMargin, i3);
                            }
                            i6 = i4;
                        } else {
                            f = f;
                            i6 = i4;
                            if (i != -1 && (fVarX = x(i)) != null) {
                                fVarF2.a(e.c.LEFT, fVarX, e.c.RIGHT, layoutParams.leftMargin, i3);
                            }
                        }
                        if (i5 != -1) {
                            android.support.constraint.a.a.f fVarX7 = x(i5);
                            if (fVarX7 != null) {
                                fVarF2.a(e.c.RIGHT, fVarX7, e.c.LEFT, layoutParams.rightMargin, i2);
                            }
                        } else if (i6 != -1 && (fVarX2 = x(i6)) != null) {
                            fVarF2.a(e.c.RIGHT, fVarX2, e.c.RIGHT, layoutParams.rightMargin, i2);
                        }
                        if (layoutParams.cY != -1) {
                            android.support.constraint.a.a.f fVarX8 = x(layoutParams.cY);
                            if (fVarX8 != null) {
                                fVarF2.a(e.c.TOP, fVarX8, e.c.TOP, layoutParams.topMargin, layoutParams.dl);
                            }
                        } else if (layoutParams.cZ != -1 && (fVarX3 = x(layoutParams.cZ)) != null) {
                            fVarF2.a(e.c.TOP, fVarX3, e.c.BOTTOM, layoutParams.topMargin, layoutParams.dl);
                        }
                        if (layoutParams.da != -1) {
                            android.support.constraint.a.a.f fVarX9 = x(layoutParams.da);
                            if (fVarX9 != null) {
                                fVarF2.a(e.c.BOTTOM, fVarX9, e.c.TOP, layoutParams.bottomMargin, layoutParams.dn);
                            }
                        } else if (layoutParams.db != -1 && (fVarX4 = x(layoutParams.db)) != null) {
                            fVarF2.a(e.c.BOTTOM, fVarX4, e.c.BOTTOM, layoutParams.bottomMargin, layoutParams.dn);
                        }
                        if (layoutParams.dc != -1) {
                            View view = this.cx.get(layoutParams.dc);
                            android.support.constraint.a.a.f fVarX10 = x(layoutParams.dc);
                            if (fVarX10 != null && view != null && (view.getLayoutParams() instanceof LayoutParams)) {
                                LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
                                layoutParams.dL = true;
                                layoutParams2.dL = true;
                                fVarF2.a(e.c.BASELINE).a(fVarX10.a(e.c.BASELINE), 0, -1, e.b.STRONG, 0, true);
                                fVarF2.a(e.c.TOP).reset();
                                fVarF2.a(e.c.BOTTOM).reset();
                            }
                        }
                        float f5 = f;
                        if (f5 >= 0.0f && f5 != 0.5f) {
                            fVarF2.d(f5);
                        }
                        if (layoutParams.dr >= 0.0f && layoutParams.dr != 0.5f) {
                            fVarF2.e(layoutParams.dr);
                        }
                    }
                    if (zIsInEditMode && (layoutParams.dF != -1 || layoutParams.dG != -1)) {
                        fVarF2.g(layoutParams.dF, layoutParams.dG);
                    }
                    if (!layoutParams.dJ) {
                        if (layoutParams.width == -1) {
                            fVarF2.a(android.support.constraint.a.a.f.a.MATCH_PARENT);
                            fVarF2.a(e.c.LEFT).gT = layoutParams.leftMargin;
                            fVarF2.a(e.c.RIGHT).gT = layoutParams.rightMargin;
                        } else {
                            fVarF2.a(android.support.constraint.a.a.f.a.MATCH_CONSTRAINT);
                            fVarF2.setWidth(0);
                        }
                    } else {
                        fVarF2.a(android.support.constraint.a.a.f.a.FIXED);
                        fVarF2.setWidth(layoutParams.width);
                    }
                    if (!layoutParams.dK) {
                        if (layoutParams.height == -1) {
                            fVarF2.b(android.support.constraint.a.a.f.a.MATCH_PARENT);
                            fVarF2.a(e.c.TOP).gT = layoutParams.topMargin;
                            fVarF2.a(e.c.BOTTOM).gT = layoutParams.bottomMargin;
                            r3 = 0;
                        } else {
                            fVarF2.b(android.support.constraint.a.a.f.a.MATCH_CONSTRAINT);
                            r3 = 0;
                            fVarF2.setHeight(0);
                        }
                    } else {
                        r3 = 0;
                        fVarF2.b(android.support.constraint.a.a.f.a.FIXED);
                        fVarF2.setHeight(layoutParams.height);
                    }
                    if (layoutParams.ds != null) {
                        fVarF2.T(layoutParams.ds);
                    }
                    fVarF2.f(layoutParams.horizontalWeight);
                    fVarF2.g(layoutParams.verticalWeight);
                    fVarF2.J(layoutParams.dv);
                    fVarF2.K(layoutParams.dw);
                    fVarF2.a(layoutParams.dx, layoutParams.dz, layoutParams.dB, layoutParams.dD);
                    fVarF2.b(layoutParams.dy, layoutParams.dA, layoutParams.dC, layoutParams.dE);
                }
            }
            i12++;
            r3 = r3;
        }
    }

    private final android.support.constraint.a.a.f x(int i) {
        if (i == 0) {
            return this.cA;
        }
        View viewFindViewById = this.cx.get(i);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.cA;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((LayoutParams) viewFindViewById.getLayoutParams()).dZ;
    }

    public final android.support.constraint.a.a.f f(View view) {
        if (view == this) {
            return this.cA;
        }
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).dZ;
    }

    private void d(int i, int i2) {
        boolean z;
        boolean z2;
        int baseline;
        int childMeasureSpec;
        int childMeasureSpec2;
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                android.support.constraint.a.a.f fVar = layoutParams.dZ;
                if (!layoutParams.dM && !layoutParams.dN) {
                    fVar.setVisibility(childAt.getVisibility());
                    int measuredWidth = layoutParams.width;
                    int measuredHeight = layoutParams.height;
                    if (layoutParams.dJ || layoutParams.dK || (!layoutParams.dJ && layoutParams.dx == 1) || layoutParams.width == -1 || (!layoutParams.dK && (layoutParams.dy == 1 || layoutParams.height == -1))) {
                        if (measuredWidth == 0) {
                            childMeasureSpec = getChildMeasureSpec(i, paddingLeft, -2);
                            z = true;
                        } else if (measuredWidth == -1) {
                            childMeasureSpec = getChildMeasureSpec(i, paddingLeft, -1);
                            z = false;
                        } else {
                            z = measuredWidth == -2;
                            childMeasureSpec = getChildMeasureSpec(i, paddingLeft, measuredWidth);
                        }
                        if (measuredHeight == 0) {
                            childMeasureSpec2 = getChildMeasureSpec(i2, paddingTop, -2);
                            z2 = true;
                        } else if (measuredHeight == -1) {
                            childMeasureSpec2 = getChildMeasureSpec(i2, paddingTop, -1);
                            z2 = false;
                        } else {
                            z2 = measuredHeight == -2;
                            childMeasureSpec2 = getChildMeasureSpec(i2, paddingTop, measuredHeight);
                        }
                        childAt.measure(childMeasureSpec, childMeasureSpec2);
                        f fVar2 = this.cQ;
                        if (fVar2 != null) {
                            fVar2.fw++;
                        }
                        fVar.l(measuredWidth == -2);
                        fVar.m(measuredHeight == -2);
                        measuredWidth = childAt.getMeasuredWidth();
                        measuredHeight = childAt.getMeasuredHeight();
                    } else {
                        z = false;
                        z2 = false;
                    }
                    fVar.setWidth(measuredWidth);
                    fVar.setHeight(measuredHeight);
                    if (z) {
                        fVar.F(measuredWidth);
                    }
                    if (z2) {
                        fVar.G(measuredHeight);
                    }
                    if (layoutParams.dL && (baseline = childAt.getBaseline()) != -1) {
                        fVar.I(baseline);
                    }
                }
            }
        }
    }

    private void aw() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof Placeholder) {
                ((Placeholder) childAt).c(this);
            }
        }
        int size = this.cy.size();
        if (size > 0) {
            for (int i2 = 0; i2 < size; i2++) {
                this.cy.get(i2).c(this);
            }
        }
    }

    private void e(int i, int i2) {
        long j;
        int i3;
        int i4;
        int i5;
        long j2;
        boolean z;
        int childMeasureSpec;
        boolean z2;
        boolean z3;
        int childMeasureSpec2;
        int i6;
        int baseline;
        int i7;
        int baseline2;
        ConstraintLayout constraintLayout = this;
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int childCount = getChildCount();
        int i8 = 0;
        while (true) {
            j = 1;
            i3 = 8;
            if (i8 >= childCount) {
                break;
            }
            View childAt = constraintLayout.getChildAt(i8);
            if (childAt.getVisibility() == 8) {
                paddingTop = paddingTop;
            } else {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                android.support.constraint.a.a.f fVar = layoutParams.dZ;
                if (layoutParams.dM) {
                    paddingTop = paddingTop;
                } else if (layoutParams.dN) {
                    paddingTop = paddingTop;
                } else {
                    fVar.setVisibility(childAt.getVisibility());
                    int i9 = layoutParams.width;
                    int i10 = layoutParams.height;
                    if (i9 == 0 || i10 == 0) {
                        paddingTop = paddingTop;
                        fVar.bi().invalidate();
                        fVar.bj().invalidate();
                    } else {
                        boolean z4 = i9 == -2;
                        int childMeasureSpec3 = getChildMeasureSpec(i, paddingLeft, i9);
                        boolean z5 = i10 == -2;
                        childAt.measure(childMeasureSpec3, getChildMeasureSpec(i2, paddingTop, i10));
                        f fVar2 = constraintLayout.cQ;
                        if (fVar2 != null) {
                            fVar2.fw++;
                            i7 = -2;
                        } else {
                            i7 = -2;
                        }
                        fVar.l(i9 == i7);
                        fVar.m(i10 == i7);
                        int measuredWidth = childAt.getMeasuredWidth();
                        int measuredHeight = childAt.getMeasuredHeight();
                        fVar.setWidth(measuredWidth);
                        fVar.setHeight(measuredHeight);
                        if (z4) {
                            fVar.F(measuredWidth);
                        }
                        if (z5) {
                            fVar.G(measuredHeight);
                        }
                        if (layoutParams.dL && (baseline2 = childAt.getBaseline()) != -1) {
                            fVar.I(baseline2);
                        }
                        if (layoutParams.dJ && layoutParams.dK) {
                            fVar.bi().T(measuredWidth);
                            fVar.bj().T(measuredHeight);
                        }
                    }
                }
            }
            i8++;
            paddingTop = paddingTop;
        }
        int i11 = paddingTop;
        constraintLayout.cA.bI();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt2 = constraintLayout.getChildAt(i12);
            if (childAt2.getVisibility() == i3) {
                i4 = i12;
                i5 = childCount;
                j2 = j;
            } else {
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                android.support.constraint.a.a.f fVar3 = layoutParams2.dZ;
                if (layoutParams2.dM) {
                    i4 = i12;
                    i5 = childCount;
                    j2 = j;
                } else if (layoutParams2.dN) {
                    i4 = i12;
                    i5 = childCount;
                    j2 = j;
                } else {
                    fVar3.setVisibility(childAt2.getVisibility());
                    int iBQ = layoutParams2.width;
                    int iBQ2 = layoutParams2.height;
                    if (iBQ == 0 || iBQ2 == 0) {
                        m mVarAW = fVar3.a(e.c.LEFT).aW();
                        m mVarAW2 = fVar3.a(e.c.RIGHT).aW();
                        boolean z6 = (fVar3.a(e.c.LEFT).bc() == null || fVar3.a(e.c.RIGHT).bc() == null) ? false : true;
                        m mVarAW3 = fVar3.a(e.c.TOP).aW();
                        m mVarAW4 = fVar3.a(e.c.BOTTOM).aW();
                        i5 = childCount;
                        boolean z7 = (fVar3.a(e.c.TOP).bc() == null || fVar3.a(e.c.BOTTOM).bc() == null) ? false : true;
                        if (iBQ == 0 && iBQ2 == 0 && z6 && z7) {
                            i4 = i12;
                            j2 = 1;
                        } else {
                            i4 = i12;
                            boolean z8 = constraintLayout.cA.bz() != android.support.constraint.a.a.f.a.WRAP_CONTENT;
                            boolean z9 = constraintLayout.cA.bA() != android.support.constraint.a.a.f.a.WRAP_CONTENT;
                            if (!z8) {
                                fVar3.bi().invalidate();
                            }
                            if (!z9) {
                                fVar3.bj().invalidate();
                            }
                            if (iBQ == 0) {
                                if (z8 && fVar3.be() && z6 && mVarAW.bS() && mVarAW2.bS()) {
                                    iBQ = (int) (mVarAW2.bQ() - mVarAW.bQ());
                                    fVar3.bi().T(iBQ);
                                    childMeasureSpec = getChildMeasureSpec(i, paddingLeft, iBQ);
                                    z = false;
                                } else {
                                    childMeasureSpec = getChildMeasureSpec(i, paddingLeft, -2);
                                    z = true;
                                    z8 = false;
                                }
                            } else if (iBQ == -1) {
                                childMeasureSpec = getChildMeasureSpec(i, paddingLeft, -1);
                                z = false;
                            } else {
                                z = iBQ == -2;
                                childMeasureSpec = getChildMeasureSpec(i, paddingLeft, iBQ);
                            }
                            if (iBQ2 == 0) {
                                if (z9 && fVar3.bf() && z7 && mVarAW3.bS() && mVarAW4.bS()) {
                                    iBQ2 = (int) (mVarAW4.bQ() - mVarAW3.bQ());
                                    fVar3.bj().T(iBQ2);
                                    z3 = z9;
                                    childMeasureSpec2 = getChildMeasureSpec(i2, i11, iBQ2);
                                    z2 = false;
                                } else {
                                    childMeasureSpec2 = getChildMeasureSpec(i2, i11, -2);
                                    z2 = true;
                                    z3 = false;
                                }
                            } else if (iBQ2 == -1) {
                                z3 = z9;
                                childMeasureSpec2 = getChildMeasureSpec(i2, i11, -1);
                                z2 = false;
                            } else {
                                z2 = iBQ2 == -2;
                                z3 = z9;
                                childMeasureSpec2 = getChildMeasureSpec(i2, i11, iBQ2);
                            }
                            childAt2.measure(childMeasureSpec, childMeasureSpec2);
                            constraintLayout = this;
                            f fVar4 = constraintLayout.cQ;
                            if (fVar4 != null) {
                                j2 = 1;
                                fVar4.fw++;
                                i6 = -2;
                            } else {
                                j2 = 1;
                                i6 = -2;
                            }
                            fVar3.l(iBQ == i6);
                            fVar3.m(iBQ2 == i6);
                            int measuredWidth2 = childAt2.getMeasuredWidth();
                            int measuredHeight2 = childAt2.getMeasuredHeight();
                            fVar3.setWidth(measuredWidth2);
                            fVar3.setHeight(measuredHeight2);
                            if (z) {
                                fVar3.F(measuredWidth2);
                            }
                            if (z2) {
                                fVar3.G(measuredHeight2);
                            }
                            if (z8) {
                                fVar3.bi().T(measuredWidth2);
                            } else {
                                fVar3.bi().remove();
                            }
                            if (z3) {
                                fVar3.bj().T(measuredHeight2);
                            } else {
                                fVar3.bj().remove();
                            }
                            if (layoutParams2.dL && (baseline = childAt2.getBaseline()) != -1) {
                                fVar3.I(baseline);
                            }
                        }
                    } else {
                        i4 = i12;
                        i5 = childCount;
                        j2 = j;
                    }
                }
            }
            i12 = i4 + 1;
            childCount = i5;
            j = j2;
            i3 = 8;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        boolean z4;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int baseline;
        System.currentTimeMillis();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        this.cA.setX(paddingLeft);
        this.cA.setY(paddingTop);
        this.cA.setMaxWidth(this.cD);
        this.cA.setMaxHeight(this.cE);
        if (Build.VERSION.SDK_INT >= 17) {
            this.cA.n(getLayoutDirection() == 1);
        }
        f(i, i2);
        int width = this.cA.getWidth();
        int height = this.cA.getHeight();
        if (this.cF) {
            this.cF = false;
            au();
            z = true;
        } else {
            z = false;
        }
        boolean z5 = (this.cG & 8) == 8;
        if (z5) {
            this.cA.bH();
            this.cA.l(width, height);
            e(i, i2);
        } else {
            d(i, i2);
        }
        aw();
        if (getChildCount() > 0 && z) {
            android.support.constraint.a.a.a.a(this.cA);
        }
        if (this.cA.jg) {
            if (this.cA.jh && mode == Integer.MIN_VALUE) {
                if (this.cA.jj < size) {
                    g gVar = this.cA;
                    gVar.setWidth(gVar.jj);
                }
                this.cA.a(android.support.constraint.a.a.f.a.FIXED);
            }
            if (this.cA.ji && mode2 == Integer.MIN_VALUE) {
                if (this.cA.jk < size2) {
                    g gVar2 = this.cA;
                    gVar2.setHeight(gVar2.jk);
                }
                this.cA.b(android.support.constraint.a.a.f.a.FIXED);
            }
        }
        if ((this.cG & 32) == 32) {
            int width2 = this.cA.getWidth();
            int height2 = this.cA.getHeight();
            if (this.cK != width2 && mode == 1073741824) {
                android.support.constraint.a.a.a.a(this.cA.jf, 0, width2);
            }
            if (this.cL != height2 && mode2 == 1073741824) {
                android.support.constraint.a.a.a.a(this.cA.jf, 1, height2);
            }
            if (this.cA.jh && this.cA.jj > size) {
                android.support.constraint.a.a.a.a(this.cA.jf, 0, size);
            }
            if (this.cA.ji && this.cA.jk > size2) {
                android.support.constraint.a.a.a.a(this.cA.jf, 1, size2);
            }
        }
        if (getChildCount() > 0) {
            R("First pass");
        }
        int size3 = this.cz.size();
        int paddingBottom = paddingTop + getPaddingBottom();
        int paddingRight = paddingLeft + getPaddingRight();
        if (size3 > 0) {
            boolean z6 = this.cA.bz() == android.support.constraint.a.a.f.a.WRAP_CONTENT;
            boolean z7 = this.cA.bA() == android.support.constraint.a.a.f.a.WRAP_CONTENT;
            int iMax = Math.max(this.cA.getWidth(), this.cB);
            int iMax2 = Math.max(this.cA.getHeight(), this.cC);
            int i6 = 0;
            boolean z8 = false;
            int iCombineMeasuredStates = 0;
            while (i6 < size3) {
                android.support.constraint.a.a.f fVar = this.cz.get(i6);
                int i7 = size3;
                View view = (View) fVar.bv();
                if (view == null) {
                    i5 = width;
                    z4 = z8;
                    i4 = height;
                } else {
                    i4 = height;
                    LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
                    i5 = width;
                    if (layoutParams.dN || layoutParams.dM) {
                        z4 = z8;
                    } else {
                        z4 = z8;
                        if (view.getVisibility() != 8 && (!z5 || !fVar.bi().bS() || !fVar.bj().bS())) {
                            if (layoutParams.width == -2 && layoutParams.dJ) {
                                iMakeMeasureSpec = getChildMeasureSpec(i, paddingRight, layoutParams.width);
                            } else {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(fVar.getWidth(), 1073741824);
                            }
                            if (layoutParams.height == -2 && layoutParams.dK) {
                                iMakeMeasureSpec2 = getChildMeasureSpec(i2, paddingBottom, layoutParams.height);
                            } else {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(fVar.getHeight(), 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            f fVar2 = this.cQ;
                            if (fVar2 != null) {
                                fVar2.fx++;
                            }
                            int measuredWidth = view.getMeasuredWidth();
                            int measuredHeight = view.getMeasuredHeight();
                            if (measuredWidth != fVar.getWidth()) {
                                fVar.setWidth(measuredWidth);
                                if (z5) {
                                    fVar.bi().T(measuredWidth);
                                }
                                if (z6 && fVar.getRight() > iMax) {
                                    iMax = Math.max(iMax, fVar.getRight() + fVar.a(e.c.RIGHT).ba());
                                }
                                z4 = true;
                            }
                            if (measuredHeight != fVar.getHeight()) {
                                fVar.setHeight(measuredHeight);
                                if (z5) {
                                    fVar.bj().T(measuredHeight);
                                }
                                if (z7 && fVar.getBottom() > iMax2) {
                                    iMax2 = Math.max(iMax2, fVar.getBottom() + fVar.a(e.c.BOTTOM).ba());
                                }
                                z4 = true;
                            }
                            if (layoutParams.dL && (baseline = view.getBaseline()) != -1 && baseline != fVar.bu()) {
                                fVar.I(baseline);
                                z4 = true;
                            }
                            if (Build.VERSION.SDK_INT >= 11) {
                                iCombineMeasuredStates = combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                            }
                        }
                        z8 = z4;
                        i6++;
                        width = i5;
                        size3 = i7;
                        height = i4;
                    }
                }
                iCombineMeasuredStates = iCombineMeasuredStates;
                z8 = z4;
                i6++;
                width = i5;
                size3 = i7;
                height = i4;
            }
            int i8 = size3;
            int i9 = width;
            int i10 = height;
            i3 = iCombineMeasuredStates;
            if (z8) {
                this.cA.setWidth(i9);
                this.cA.setHeight(i10);
                if (z5) {
                    this.cA.bI();
                }
                R("2nd pass");
                if (this.cA.getWidth() < iMax) {
                    this.cA.setWidth(iMax);
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.cA.getHeight() < iMax2) {
                    this.cA.setHeight(iMax2);
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (z3) {
                    R("3rd pass");
                }
            }
            for (int i11 = 0; i11 < i8; i11++) {
                android.support.constraint.a.a.f fVar3 = this.cz.get(i11);
                View view2 = (View) fVar3.bv();
                if (view2 != null && ((view2.getMeasuredWidth() != fVar3.getWidth() || view2.getMeasuredHeight() != fVar3.getHeight()) && fVar3.getVisibility() != 8)) {
                    view2.measure(View.MeasureSpec.makeMeasureSpec(fVar3.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(fVar3.getHeight(), 1073741824));
                    f fVar4 = this.cQ;
                    if (fVar4 != null) {
                        fVar4.fx++;
                    }
                }
            }
        } else {
            i3 = 0;
        }
        int width3 = this.cA.getWidth() + paddingRight;
        int height3 = this.cA.getHeight() + paddingBottom;
        if (Build.VERSION.SDK_INT >= 11) {
            int iResolveSizeAndState = resolveSizeAndState(width3, i, i3);
            int iResolveSizeAndState2 = resolveSizeAndState(height3, i2, i3 << 16) & 16777215;
            int iMin = Math.min(this.cD, iResolveSizeAndState & 16777215);
            int iMin2 = Math.min(this.cE, iResolveSizeAndState2);
            if (this.cA.bD()) {
                iMin |= 16777216;
            }
            if (this.cA.bE()) {
                iMin2 |= 16777216;
            }
            setMeasuredDimension(iMin, iMin2);
            this.cK = iMin;
            this.cL = iMin2;
            return;
        }
        setMeasuredDimension(width3, height3);
        this.cK = width3;
        this.cL = height3;
    }

    private void f(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        android.support.constraint.a.a.f.a aVar = android.support.constraint.a.a.f.a.FIXED;
        android.support.constraint.a.a.f.a aVar2 = android.support.constraint.a.a.f.a.FIXED;
        getLayoutParams();
        if (mode == Integer.MIN_VALUE) {
            aVar = android.support.constraint.a.a.f.a.WRAP_CONTENT;
        } else if (mode == 0) {
            aVar = android.support.constraint.a.a.f.a.WRAP_CONTENT;
            size = 0;
        } else {
            size = mode != 1073741824 ? 0 : Math.min(this.cD, size) - paddingLeft;
        }
        if (mode2 == Integer.MIN_VALUE) {
            aVar2 = android.support.constraint.a.a.f.a.WRAP_CONTENT;
        } else if (mode2 == 0) {
            aVar2 = android.support.constraint.a.a.f.a.WRAP_CONTENT;
            size2 = 0;
        } else {
            size2 = mode2 != 1073741824 ? 0 : Math.min(this.cE, size2) - paddingTop;
        }
        this.cA.setMinWidth(0);
        this.cA.setMinHeight(0);
        this.cA.a(aVar);
        this.cA.setWidth(size);
        this.cA.b(aVar2);
        this.cA.setHeight(size2);
        this.cA.setMinWidth((this.cB - getPaddingLeft()) - getPaddingRight());
        this.cA.setMinHeight((this.cC - getPaddingTop()) - getPaddingBottom());
    }

    protected void R(String str) {
        this.cA.bG();
        f fVar = this.cQ;
        if (fVar != null) {
            fVar.fy++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            android.support.constraint.a.a.f fVar = layoutParams.dZ;
            if ((childAt.getVisibility() != 8 || layoutParams.dM || layoutParams.dN || zIsInEditMode) && !layoutParams.dO) {
                int iBp = fVar.bp();
                int iBq = fVar.bq();
                int width = fVar.getWidth() + iBp;
                int height = fVar.getHeight() + iBq;
                childAt.layout(iBp, iBq, width, height);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iBp, iBq, width, height);
                }
            }
        }
        int size = this.cy.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                this.cy.get(i6).b(this);
            }
        }
    }

    public void setOptimizationLevel(int i) {
        this.cA.setOptimizationLevel(i);
    }

    public int getOptimizationLevel() {
        return this.cA.getOptimizationLevel();
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ax, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void setConstraintSet(a aVar) {
        this.cH = aVar;
    }

    public View y(int i) {
        return this.cx.get(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit.length == 4) {
                        int i2 = Integer.parseInt(strArrSplit[0]);
                        int i3 = Integer.parseInt(strArrSplit[1]);
                        int i4 = Integer.parseInt(strArrSplit[2]);
                        int i5 = (int) ((i2 / 1080.0f) * width);
                        int i6 = (int) ((i3 / 1920.0f) * height);
                        int i7 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i5;
                        float f2 = i6;
                        float f3 = i5 + ((int) ((i4 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i6 + i7;
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int cR;
        public int cS;
        public float cT;
        public int cU;
        public int cV;
        public int cW;
        public int cX;
        public int cY;
        public int cZ;
        public int dA;
        public int dB;
        public int dC;
        public float dD;
        public float dE;
        public int dF;
        public int dG;
        public boolean dH;
        public boolean dI;
        boolean dJ;
        boolean dK;
        boolean dL;
        boolean dM;
        boolean dN;
        boolean dO;
        int dP;
        int dQ;
        int dR;
        int dS;
        int dT;
        int dU;
        float dV;
        int dW;
        int dX;
        float dY;
        android.support.constraint.a.a.f dZ;
        public int da;
        public int db;
        public int dc;
        public int dd;
        public int de;
        public float df;
        public int dg;
        public int dh;
        public int di;
        public int dj;
        public int dk;
        public int dl;
        public int dm;
        public int dn;

        /* JADX INFO: renamed from: do, reason: not valid java name */
        public int f0do;
        public int dp;
        public float dq;
        public float dr;
        public String ds;
        float dt;
        int du;
        public int dv;
        public int dw;
        public int dx;
        public int dy;
        public int dz;
        public boolean ea;
        public float horizontalWeight;
        public int orientation;
        public float verticalWeight;

        private static class a {
            public static final SparseIntArray eb = new SparseIntArray();

            static {
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintCircle, 2);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                eb.append(b.C0005b.ConstraintLayout_Layout_android_orientation, 1);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                eb.append(b.C0005b.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            int i;
            super(context, attributeSet);
            this.cR = -1;
            this.cS = -1;
            this.cT = -1.0f;
            this.cU = -1;
            this.cV = -1;
            this.cW = -1;
            this.cX = -1;
            this.cY = -1;
            this.cZ = -1;
            this.da = -1;
            this.db = -1;
            this.dc = -1;
            this.dd = -1;
            this.de = 0;
            this.df = 0.0f;
            this.dg = -1;
            this.dh = -1;
            this.di = -1;
            this.dj = -1;
            this.dk = -1;
            this.dl = -1;
            this.dm = -1;
            this.dn = -1;
            this.f0do = -1;
            this.dp = -1;
            this.dq = 0.5f;
            this.dr = 0.5f;
            this.ds = null;
            this.dt = 0.0f;
            this.du = 1;
            this.horizontalWeight = -1.0f;
            this.verticalWeight = -1.0f;
            this.dv = 0;
            this.dw = 0;
            this.dx = 0;
            this.dy = 0;
            this.dz = 0;
            this.dA = 0;
            this.dB = 0;
            this.dC = 0;
            this.dD = 1.0f;
            this.dE = 1.0f;
            this.dF = -1;
            this.dG = -1;
            this.orientation = -1;
            this.dH = false;
            this.dI = false;
            this.dJ = true;
            this.dK = true;
            this.dL = false;
            this.dM = false;
            this.dN = false;
            this.dO = false;
            this.dP = -1;
            this.dQ = -1;
            this.dR = -1;
            this.dS = -1;
            this.dT = -1;
            this.dU = -1;
            this.dV = 0.5f;
            this.dZ = new android.support.constraint.a.a.f();
            this.ea = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.C0005b.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                switch (a.eb.get(index)) {
                    case 1:
                        this.orientation = typedArrayObtainStyledAttributes.getInt(index, this.orientation);
                        break;
                    case 2:
                        this.dd = typedArrayObtainStyledAttributes.getResourceId(index, this.dd);
                        if (this.dd == -1) {
                            this.dd = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.de = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.de);
                        break;
                    case 4:
                        this.df = typedArrayObtainStyledAttributes.getFloat(index, this.df) % 360.0f;
                        float f = this.df;
                        if (f < 0.0f) {
                            this.df = (360.0f - f) % 360.0f;
                        }
                        break;
                    case 5:
                        this.cR = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.cR);
                        break;
                    case 6:
                        this.cS = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.cS);
                        break;
                    case 7:
                        this.cT = typedArrayObtainStyledAttributes.getFloat(index, this.cT);
                        break;
                    case 8:
                        this.cU = typedArrayObtainStyledAttributes.getResourceId(index, this.cU);
                        if (this.cU == -1) {
                            this.cU = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        this.cV = typedArrayObtainStyledAttributes.getResourceId(index, this.cV);
                        if (this.cV == -1) {
                            this.cV = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        this.cW = typedArrayObtainStyledAttributes.getResourceId(index, this.cW);
                        if (this.cW == -1) {
                            this.cW = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        this.cX = typedArrayObtainStyledAttributes.getResourceId(index, this.cX);
                        if (this.cX == -1) {
                            this.cX = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        this.cY = typedArrayObtainStyledAttributes.getResourceId(index, this.cY);
                        if (this.cY == -1) {
                            this.cY = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        this.cZ = typedArrayObtainStyledAttributes.getResourceId(index, this.cZ);
                        if (this.cZ == -1) {
                            this.cZ = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        this.da = typedArrayObtainStyledAttributes.getResourceId(index, this.da);
                        if (this.da == -1) {
                            this.da = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        this.db = typedArrayObtainStyledAttributes.getResourceId(index, this.db);
                        if (this.db == -1) {
                            this.db = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        this.dc = typedArrayObtainStyledAttributes.getResourceId(index, this.dc);
                        if (this.dc == -1) {
                            this.dc = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        this.dg = typedArrayObtainStyledAttributes.getResourceId(index, this.dg);
                        if (this.dg == -1) {
                            this.dg = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        this.dh = typedArrayObtainStyledAttributes.getResourceId(index, this.dh);
                        if (this.dh == -1) {
                            this.dh = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        this.di = typedArrayObtainStyledAttributes.getResourceId(index, this.di);
                        if (this.di == -1) {
                            this.di = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        this.dj = typedArrayObtainStyledAttributes.getResourceId(index, this.dj);
                        if (this.dj == -1) {
                            this.dj = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.dk = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.dk);
                        break;
                    case 22:
                        this.dl = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.dl);
                        break;
                    case 23:
                        this.dm = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.dm);
                        break;
                    case 24:
                        this.dn = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.dn);
                        break;
                    case 25:
                        this.f0do = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f0do);
                        break;
                    case 26:
                        this.dp = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.dp);
                        break;
                    case 27:
                        this.dH = typedArrayObtainStyledAttributes.getBoolean(index, this.dH);
                        break;
                    case 28:
                        this.dI = typedArrayObtainStyledAttributes.getBoolean(index, this.dI);
                        break;
                    case 29:
                        this.dq = typedArrayObtainStyledAttributes.getFloat(index, this.dq);
                        break;
                    case 30:
                        this.dr = typedArrayObtainStyledAttributes.getFloat(index, this.dr);
                        break;
                    case 31:
                        this.dx = typedArrayObtainStyledAttributes.getInt(index, 0);
                        if (this.dx == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case 32:
                        this.dy = typedArrayObtainStyledAttributes.getInt(index, 0);
                        if (this.dy == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case 33:
                        try {
                            this.dz = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.dz);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.dz) == -2) {
                                this.dz = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.dB = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.dB);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.dB) == -2) {
                                this.dB = -2;
                            }
                        }
                        break;
                    case 35:
                        this.dD = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.dD));
                        break;
                    case 36:
                        try {
                            this.dA = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.dA);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.dA) == -2) {
                                this.dA = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.dC = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.dC);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.dC) == -2) {
                                this.dC = -2;
                            }
                        }
                        break;
                    case 38:
                        this.dE = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.dE));
                        break;
                    case 44:
                        this.ds = typedArrayObtainStyledAttributes.getString(index);
                        this.dt = Float.NaN;
                        this.du = -1;
                        String str = this.ds;
                        if (str != null) {
                            int length = str.length();
                            int iIndexOf = this.ds.indexOf(44);
                            if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                i = 0;
                            } else {
                                String strSubstring = this.ds.substring(0, iIndexOf);
                                if (strSubstring.equalsIgnoreCase("W")) {
                                    this.du = 0;
                                } else if (strSubstring.equalsIgnoreCase("H")) {
                                    this.du = 1;
                                }
                                i = iIndexOf + 1;
                            }
                            int iIndexOf2 = this.ds.indexOf(58);
                            if (iIndexOf2 >= 0 && iIndexOf2 < length - 1) {
                                String strSubstring2 = this.ds.substring(i, iIndexOf2);
                                String strSubstring3 = this.ds.substring(iIndexOf2 + 1);
                                if (strSubstring2.length() > 0 && strSubstring3.length() > 0) {
                                    try {
                                        float f2 = Float.parseFloat(strSubstring2);
                                        float f3 = Float.parseFloat(strSubstring3);
                                        if (f2 > 0.0f && f3 > 0.0f) {
                                            if (this.du == 1) {
                                                this.dt = Math.abs(f3 / f2);
                                            } else {
                                                this.dt = Math.abs(f2 / f3);
                                            }
                                        }
                                    } catch (NumberFormatException unused5) {
                                    }
                                }
                            } else {
                                String strSubstring4 = this.ds.substring(i);
                                if (strSubstring4.length() > 0) {
                                    this.dt = Float.parseFloat(strSubstring4);
                                }
                            }
                        }
                        break;
                    case 45:
                        this.horizontalWeight = typedArrayObtainStyledAttributes.getFloat(index, this.horizontalWeight);
                        break;
                    case 46:
                        this.verticalWeight = typedArrayObtainStyledAttributes.getFloat(index, this.verticalWeight);
                        break;
                    case 47:
                        this.dv = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 48:
                        this.dw = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 49:
                        this.dF = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.dF);
                        break;
                    case 50:
                        this.dG = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.dG);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            validate();
        }

        public void validate() {
            this.dM = false;
            this.dJ = true;
            this.dK = true;
            if (this.width == -2 && this.dH) {
                this.dJ = false;
                this.dx = 1;
            }
            if (this.height == -2 && this.dI) {
                this.dK = false;
                this.dy = 1;
            }
            if (this.width == 0 || this.width == -1) {
                this.dJ = false;
                if (this.width == 0 && this.dx == 1) {
                    this.width = -2;
                    this.dH = true;
                }
            }
            if (this.height == 0 || this.height == -1) {
                this.dK = false;
                if (this.height == 0 && this.dy == 1) {
                    this.height = -2;
                    this.dI = true;
                }
            }
            if (this.cT == -1.0f && this.cR == -1 && this.cS == -1) {
                return;
            }
            this.dM = true;
            this.dJ = true;
            this.dK = true;
            if (!(this.dZ instanceof i)) {
                this.dZ = new i();
            }
            ((i) this.dZ).setOrientation(this.orientation);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.cR = -1;
            this.cS = -1;
            this.cT = -1.0f;
            this.cU = -1;
            this.cV = -1;
            this.cW = -1;
            this.cX = -1;
            this.cY = -1;
            this.cZ = -1;
            this.da = -1;
            this.db = -1;
            this.dc = -1;
            this.dd = -1;
            this.de = 0;
            this.df = 0.0f;
            this.dg = -1;
            this.dh = -1;
            this.di = -1;
            this.dj = -1;
            this.dk = -1;
            this.dl = -1;
            this.dm = -1;
            this.dn = -1;
            this.f0do = -1;
            this.dp = -1;
            this.dq = 0.5f;
            this.dr = 0.5f;
            this.ds = null;
            this.dt = 0.0f;
            this.du = 1;
            this.horizontalWeight = -1.0f;
            this.verticalWeight = -1.0f;
            this.dv = 0;
            this.dw = 0;
            this.dx = 0;
            this.dy = 0;
            this.dz = 0;
            this.dA = 0;
            this.dB = 0;
            this.dC = 0;
            this.dD = 1.0f;
            this.dE = 1.0f;
            this.dF = -1;
            this.dG = -1;
            this.orientation = -1;
            this.dH = false;
            this.dI = false;
            this.dJ = true;
            this.dK = true;
            this.dL = false;
            this.dM = false;
            this.dN = false;
            this.dO = false;
            this.dP = -1;
            this.dQ = -1;
            this.dR = -1;
            this.dS = -1;
            this.dT = -1;
            this.dU = -1;
            this.dV = 0.5f;
            this.dZ = new android.support.constraint.a.a.f();
            this.ea = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.cR = -1;
            this.cS = -1;
            this.cT = -1.0f;
            this.cU = -1;
            this.cV = -1;
            this.cW = -1;
            this.cX = -1;
            this.cY = -1;
            this.cZ = -1;
            this.da = -1;
            this.db = -1;
            this.dc = -1;
            this.dd = -1;
            this.de = 0;
            this.df = 0.0f;
            this.dg = -1;
            this.dh = -1;
            this.di = -1;
            this.dj = -1;
            this.dk = -1;
            this.dl = -1;
            this.dm = -1;
            this.dn = -1;
            this.f0do = -1;
            this.dp = -1;
            this.dq = 0.5f;
            this.dr = 0.5f;
            this.ds = null;
            this.dt = 0.0f;
            this.du = 1;
            this.horizontalWeight = -1.0f;
            this.verticalWeight = -1.0f;
            this.dv = 0;
            this.dw = 0;
            this.dx = 0;
            this.dy = 0;
            this.dz = 0;
            this.dA = 0;
            this.dB = 0;
            this.dC = 0;
            this.dD = 1.0f;
            this.dE = 1.0f;
            this.dF = -1;
            this.dG = -1;
            this.orientation = -1;
            this.dH = false;
            this.dI = false;
            this.dJ = true;
            this.dK = true;
            this.dL = false;
            this.dM = false;
            this.dN = false;
            this.dO = false;
            this.dP = -1;
            this.dQ = -1;
            this.dR = -1;
            this.dS = -1;
            this.dT = -1;
            this.dU = -1;
            this.dV = 0.5f;
            this.dZ = new android.support.constraint.a.a.f();
            this.ea = false;
        }

        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @TargetApi(17)
        public void resolveLayoutDirection(int i) {
            int i2 = this.leftMargin;
            int i3 = this.rightMargin;
            super.resolveLayoutDirection(i);
            this.dR = -1;
            this.dS = -1;
            this.dP = -1;
            this.dQ = -1;
            this.dT = -1;
            this.dU = -1;
            this.dT = this.dk;
            this.dU = this.dm;
            this.dV = this.dq;
            this.dW = this.cR;
            this.dX = this.cS;
            this.dY = this.cT;
            boolean z = false;
            if (1 == getLayoutDirection()) {
                int i4 = this.dg;
                if (i4 != -1) {
                    this.dR = i4;
                    z = true;
                } else {
                    int i5 = this.dh;
                    if (i5 != -1) {
                        this.dS = i5;
                        z = true;
                    }
                }
                int i6 = this.di;
                if (i6 != -1) {
                    this.dQ = i6;
                    z = true;
                }
                int i7 = this.dj;
                if (i7 != -1) {
                    this.dP = i7;
                    z = true;
                }
                int i8 = this.f0do;
                if (i8 != -1) {
                    this.dU = i8;
                }
                int i9 = this.dp;
                if (i9 != -1) {
                    this.dT = i9;
                }
                if (z) {
                    this.dV = 1.0f - this.dq;
                }
                if (this.dM && this.orientation == 1) {
                    float f = this.cT;
                    if (f != -1.0f) {
                        this.dY = 1.0f - f;
                        this.dW = -1;
                        this.dX = -1;
                    } else {
                        int i10 = this.cR;
                        if (i10 != -1) {
                            this.dX = i10;
                            this.dW = -1;
                            this.dY = -1.0f;
                        } else {
                            int i11 = this.cS;
                            if (i11 != -1) {
                                this.dW = i11;
                                this.dX = -1;
                                this.dY = -1.0f;
                            }
                        }
                    }
                }
            } else {
                int i12 = this.dg;
                if (i12 != -1) {
                    this.dQ = i12;
                }
                int i13 = this.dh;
                if (i13 != -1) {
                    this.dP = i13;
                }
                int i14 = this.di;
                if (i14 != -1) {
                    this.dR = i14;
                }
                int i15 = this.dj;
                if (i15 != -1) {
                    this.dS = i15;
                }
                int i16 = this.f0do;
                if (i16 != -1) {
                    this.dT = i16;
                }
                int i17 = this.dp;
                if (i17 != -1) {
                    this.dU = i17;
                }
            }
            if (this.di == -1 && this.dj == -1 && this.dh == -1 && this.dg == -1) {
                int i18 = this.cW;
                if (i18 != -1) {
                    this.dR = i18;
                    if (this.rightMargin <= 0 && i3 > 0) {
                        this.rightMargin = i3;
                    }
                } else {
                    int i19 = this.cX;
                    if (i19 != -1) {
                        this.dS = i19;
                        if (this.rightMargin <= 0 && i3 > 0) {
                            this.rightMargin = i3;
                        }
                    }
                }
                int i20 = this.cU;
                if (i20 != -1) {
                    this.dP = i20;
                    if (this.leftMargin > 0 || i2 <= 0) {
                        return;
                    }
                    this.leftMargin = i2;
                    return;
                }
                int i21 = this.cV;
                if (i21 != -1) {
                    this.dQ = i21;
                    if (this.leftMargin > 0 || i2 <= 0) {
                        return;
                    }
                    this.leftMargin = i2;
                }
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        this.cF = true;
        this.cK = -1;
        this.cL = -1;
        this.cM = -1;
        this.cN = -1;
        this.cO = 0;
        this.cP = 0;
    }
}
