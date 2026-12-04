package android.support.design.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.support.v4.view.AbsSavedState;
import android.support.v4.view.ab;
import android.support.v4.view.t;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.tencent.smtt.sdk.WebView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements android.support.v4.view.l {
    static final String oK;
    static final Class<?>[] oL;
    static final ThreadLocal<Map<String, Constructor<Behavior>>> oM;
    static final Comparator<View> oN;
    private static final android.support.v4.f.k.a<Rect> oO;
    private ab lG;
    private final List<View> oP;
    private final android.support.v4.widget.g<View> oQ;
    private final List<View> oR;
    private final List<View> oS;
    private final int[] oT;
    private Paint oU;
    private boolean oV;
    private boolean oW;
    private int[] oX;
    private View oY;
    private View oZ;
    private e pa;
    private boolean pb;
    private boolean pc;
    private Drawable pd;
    ViewGroup.OnHierarchyChangeListener pe;
    private android.support.v4.view.n pf;
    private final android.support.v4.view.m pg;

    public interface a {
        Behavior cY();
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface b {
        Class<? extends Behavior> value();
    }

    private static int au(int i) {
        if ((i & 7) == 0) {
            i |= 8388611;
        }
        return (i & 112) == 0 ? i | 48 : i;
    }

    private static int av(int i) {
        if (i == 0) {
            return 8388661;
        }
        return i;
    }

    private static int aw(int i) {
        if (i == 0) {
            return 17;
        }
        return i;
    }

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        oK = r0 != null ? r0.getName() : null;
        if (Build.VERSION.SDK_INT >= 21) {
            oN = new f();
        } else {
            oN = null;
        }
        oL = new Class[]{Context.class, AttributeSet.class};
        oM = new ThreadLocal<>();
        oO = new android.support.v4.f.k.c(12);
    }

    private static Rect cR() {
        Rect rectAP = oO.aP();
        return rectAP == null ? new Rect() : rectAP;
    }

    private static void a(Rect rect) {
        rect.setEmpty();
        oO.o(rect);
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.support.b.a.C0003a.coordinatorLayoutStyle);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet, i);
        this.oP = new ArrayList();
        this.oQ = new android.support.v4.widget.g<>();
        this.oR = new ArrayList();
        this.oS = new ArrayList();
        this.oT = new int[2];
        this.pg = new android.support.v4.view.m(this);
        if (i == 0) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.b.a.c.CoordinatorLayout, 0, android.support.b.a.b.Widget_Support_CoordinatorLayout);
        } else {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.b.a.c.CoordinatorLayout, i, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(android.support.b.a.c.CoordinatorLayout_keylines, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.oX = resources.getIntArray(resourceId);
            float f2 = resources.getDisplayMetrics().density;
            int length = this.oX.length;
            for (int i2 = 0; i2 < length; i2++) {
                int[] iArr = this.oX;
                iArr[i2] = (int) (iArr[i2] * f2);
            }
        }
        this.pd = typedArrayObtainStyledAttributes.getDrawable(android.support.b.a.c.CoordinatorLayout_statusBarBackground);
        typedArrayObtainStyledAttributes.recycle();
        cX();
        super.setOnHierarchyChangeListener(new c());
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.pe = onHierarchyChangeListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        v(false);
        if (this.pb) {
            if (this.pa == null) {
                this.pa = new e();
            }
            getViewTreeObserver().addOnPreDrawListener(this.pa);
        }
        if (this.lG == null && t.ax(this)) {
            t.aw(this);
        }
        this.oW = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v(false);
        if (this.pb && this.pa != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.pa);
        }
        View view = this.oZ;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.oW = false;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.pd;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.pd = drawable != null ? drawable.mutate() : null;
            Drawable drawable3 = this.pd;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.pd.setState(getDrawableState());
                }
                android.support.v4.a.a.a.b(this.pd, t.al(this));
                this.pd.setVisible(getVisibility() == 0, false);
                this.pd.setCallback(this);
            }
            t.aj(this);
        }
    }

    public Drawable getStatusBarBackground() {
        return this.pd;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.pd;
        boolean state = false;
        if (drawable != null && drawable.isStateful()) {
            state = false | drawable.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.pd;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.pd;
        if (drawable == null || drawable.isVisible() == z) {
            return;
        }
        this.pd.setVisible(z, false);
    }

    public void setStatusBarBackgroundResource(int i) {
        setStatusBarBackground(i != 0 ? android.support.v4.content.a.k(getContext(), i) : null);
    }

    public void setStatusBarBackgroundColor(int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }

    final ab d(ab abVar) {
        if (android.support.v4.f.i.equals(this.lG, abVar)) {
            return abVar;
        }
        this.lG = abVar;
        this.pc = abVar != null && abVar.getSystemWindowInsetTop() > 0;
        setWillNotDraw(!this.pc && getBackground() == null);
        ab abVarE = e(abVar);
        requestLayout();
        return abVarE;
    }

    public final ab getLastWindowInsets() {
        return this.lG;
    }

    private void v(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            Behavior behaviorCY = ((d) childAt.getLayoutParams()).cY();
            if (behaviorCY != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z) {
                    behaviorCY.a(this, childAt, motionEventObtain);
                } else {
                    behaviorCY.b(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            ((d) getChildAt(i2).getLayoutParams()).de();
        }
        this.oY = null;
        this.oV = false;
    }

    private void g(List<View> list) {
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i = childCount - 1; i >= 0; i--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i) : i));
        }
        Comparator<View> comparator = oN;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    private boolean a(MotionEvent motionEvent, int i) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.oR;
        g(list);
        int size = list.size();
        MotionEvent motionEventObtain = null;
        boolean zA = false;
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            View view = list.get(i2);
            d dVar = (d) view.getLayoutParams();
            Behavior behaviorCY = dVar.cY();
            if (!(zA || z) || actionMasked == 0) {
                if (!zA && behaviorCY != null) {
                    switch (i) {
                        case 0:
                            zA = behaviorCY.a(this, view, motionEvent);
                            break;
                        case 1:
                            zA = behaviorCY.b(this, view, motionEvent);
                            break;
                    }
                    if (zA) {
                        this.oY = view;
                    }
                }
                boolean zDd = dVar.dd();
                boolean zF = dVar.f(this, view);
                z = zF && !zDd;
                if (zF && !z) {
                    list.clear();
                    return zA;
                }
            } else if (behaviorCY != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                switch (i) {
                    case 0:
                        behaviorCY.a(this, view, motionEventObtain);
                        break;
                    case 1:
                        behaviorCY.b(this, view, motionEventObtain);
                        break;
                }
            }
        }
        list.clear();
        return zA;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            v(true);
        }
        boolean zA = a(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            v(true);
        }
        return zA;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    /* JADX WARN: Code duplicated, block: B:16:0x0039 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zA;
        boolean zB;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.oY == null) {
            zA = a(motionEvent, 1);
            if (!zA) {
                zB = false;
            }
            motionEventObtain = null;
            if (this.oY == null) {
                zB |= super.onTouchEvent(motionEvent);
            } else if (zA) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked != 1 || actionMasked == 3) {
                v(false);
            }
            return zB;
        }
        zA = false;
        Behavior behaviorCY = ((d) this.oY.getLayoutParams()).cY();
        zB = behaviorCY != null ? behaviorCY.b(this, this.oY, motionEvent) : false;
        motionEventObtain = null;
        if (this.oY == null) {
            zB |= super.onTouchEvent(motionEvent);
        } else if (zA) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked != 1) {
            v(false);
        } else {
            v(false);
        }
        return zB;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (!z || this.oV) {
            return;
        }
        v(false);
        this.oV = true;
    }

    private int at(int i) {
        int[] iArr = this.oX;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i);
            return 0;
        }
        if (i < 0 || i >= iArr.length) {
            Log.e("CoordinatorLayout", "Keyline index " + i + " out of range for " + this);
            return 0;
        }
        return iArr[i];
    }

    static Behavior a(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0 && !TextUtils.isEmpty(oK)) {
            str = oK + '.' + str;
        }
        try {
            Map map = oM.get();
            if (map == null) {
                map = new HashMap();
                oM.set((Map<String, Constructor<Behavior>>) map);
            }
            Constructor<?> constructor = (Constructor) map.get(str);
            if (constructor == null) {
                constructor = context.getClassLoader().loadClass(str).getConstructor(oL);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return (Behavior) constructor.newInstance(context, attributeSet);
        } catch (Exception e2) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    d v(View view) {
        d dVar = (d) view.getLayoutParams();
        if (!dVar.pj) {
            if (view instanceof a) {
                Behavior behaviorCY = ((a) view).cY();
                if (behaviorCY == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                dVar.a(behaviorCY);
                dVar.pj = true;
            } else {
                b bVar = null;
                for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                    bVar = (b) superclass.getAnnotation(b.class);
                    if (bVar != null) {
                        break;
                    }
                }
                if (bVar != null) {
                    try {
                        dVar.a(bVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception e2) {
                        Log.e("CoordinatorLayout", "Default behavior class " + bVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e2);
                    }
                }
                dVar.pj = true;
            }
        }
        return dVar;
    }

    private void cS() {
        this.oP.clear();
        this.oQ.clear();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            d dVarV = v(childAt);
            dVarV.g(this, childAt);
            this.oQ.ax(childAt);
            for (int i2 = 0; i2 < childCount; i2++) {
                if (i2 != i) {
                    View childAt2 = getChildAt(i2);
                    if (dVarV.f(this, childAt, childAt2)) {
                        if (!this.oQ.contains(childAt2)) {
                            this.oQ.ax(childAt2);
                        }
                        this.oQ.h(childAt2, childAt);
                    }
                }
            }
        }
        this.oP.addAll(this.oQ.it());
        Collections.reverse(this.oP);
    }

    void a(View view, Rect rect) {
        android.support.v4.widget.q.b(this, view, rect);
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    public void e(View view, int i, int i2, int i3, int i4) {
        measureChildWithMargins(view, i, i2, i3, i4);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:46:0x011e  */
    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int iMax;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        Behavior behaviorCY;
        d dVar;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        cS();
        cT();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int iAl = t.al(this);
        boolean z = iAl == 1;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int i9 = paddingLeft + paddingRight;
        int i10 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        boolean z2 = this.lG != null && t.ax(this);
        int size3 = this.oP.size();
        int i11 = suggestedMinimumWidth;
        int i12 = suggestedMinimumHeight;
        int iCombineMeasuredStates = 0;
        int i13 = 0;
        while (i13 < size3) {
            View view = this.oP.get(i13);
            if (view.getVisibility() == 8) {
                i8 = i13;
                i6 = size3;
            } else {
                d dVar2 = (d) view.getLayoutParams();
                if (dVar2.pm < 0 || mode == 0) {
                    i3 = i12;
                } else {
                    int iAt = at(dVar2.pm);
                    int absoluteGravity = android.support.v4.view.c.getAbsoluteGravity(av(dVar2.gravity), iAl) & 7;
                    i3 = i12;
                    if ((absoluteGravity == 3 && !z) || (absoluteGravity == 5 && z)) {
                        iMax = Math.max(0, (size - paddingRight) - iAt);
                    } else if ((absoluteGravity == 5 && !z) || (absoluteGravity == 3 && z)) {
                        iMax = Math.max(0, iAt - paddingLeft);
                    }
                    if (z2 || t.ax(view)) {
                        iMakeMeasureSpec = i;
                        iMakeMeasureSpec2 = i2;
                    } else {
                        int systemWindowInsetLeft = this.lG.getSystemWindowInsetLeft() + this.lG.getSystemWindowInsetRight();
                        int systemWindowInsetTop = this.lG.getSystemWindowInsetTop() + this.lG.getSystemWindowInsetBottom();
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - systemWindowInsetLeft, mode);
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - systemWindowInsetTop, mode2);
                    }
                    behaviorCY = dVar2.cY();
                    if (behaviorCY != null) {
                        dVar = dVar2;
                        i7 = i3;
                        i4 = iCombineMeasuredStates;
                        i5 = i11;
                        i8 = i13;
                        i6 = size3;
                        if (!behaviorCY.a(this, view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0)) {
                        }
                        d dVar3 = dVar;
                        int iMax2 = Math.max(i5, i9 + view.getMeasuredWidth() + dVar3.leftMargin + dVar3.rightMargin);
                        int iMax3 = Math.max(i7, i10 + view.getMeasuredHeight() + dVar3.topMargin + dVar3.bottomMargin);
                        i11 = iMax2;
                        iCombineMeasuredStates = View.combineMeasuredStates(i4, view.getMeasuredState());
                        i12 = iMax3;
                    } else {
                        dVar = dVar2;
                        i4 = iCombineMeasuredStates;
                        i5 = i11;
                        i6 = size3;
                        i7 = i3;
                        i8 = i13;
                    }
                    e(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                    d dVar4 = dVar;
                    int iMax4 = Math.max(i5, i9 + view.getMeasuredWidth() + dVar4.leftMargin + dVar4.rightMargin);
                    int iMax5 = Math.max(i7, i10 + view.getMeasuredHeight() + dVar4.topMargin + dVar4.bottomMargin);
                    i11 = iMax4;
                    iCombineMeasuredStates = View.combineMeasuredStates(i4, view.getMeasuredState());
                    i12 = iMax5;
                }
                iMax = 0;
                if (z2) {
                    iMakeMeasureSpec = i;
                    iMakeMeasureSpec2 = i2;
                } else {
                    iMakeMeasureSpec = i;
                    iMakeMeasureSpec2 = i2;
                }
                behaviorCY = dVar2.cY();
                if (behaviorCY != null) {
                    dVar = dVar2;
                    i7 = i3;
                    i4 = iCombineMeasuredStates;
                    i5 = i11;
                    i8 = i13;
                    i6 = size3;
                    if (!behaviorCY.a(this, view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0)) {
                    }
                    d dVar5 = dVar;
                    int iMax6 = Math.max(i5, i9 + view.getMeasuredWidth() + dVar5.leftMargin + dVar5.rightMargin);
                    int iMax7 = Math.max(i7, i10 + view.getMeasuredHeight() + dVar5.topMargin + dVar5.bottomMargin);
                    i11 = iMax6;
                    iCombineMeasuredStates = View.combineMeasuredStates(i4, view.getMeasuredState());
                    i12 = iMax7;
                } else {
                    dVar = dVar2;
                    i4 = iCombineMeasuredStates;
                    i5 = i11;
                    i6 = size3;
                    i7 = i3;
                    i8 = i13;
                }
                e(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                d dVar6 = dVar;
                int iMax8 = Math.max(i5, i9 + view.getMeasuredWidth() + dVar6.leftMargin + dVar6.rightMargin);
                int iMax9 = Math.max(i7, i10 + view.getMeasuredHeight() + dVar6.topMargin + dVar6.bottomMargin);
                i11 = iMax8;
                iCombineMeasuredStates = View.combineMeasuredStates(i4, view.getMeasuredState());
                i12 = iMax9;
            }
            i13 = i8 + 1;
            size3 = i6;
        }
        int i14 = iCombineMeasuredStates;
        setMeasuredDimension(View.resolveSizeAndState(i11, i, (-16777216) & i14), View.resolveSizeAndState(i12, i2, i14 << 16));
    }

    private ab e(ab abVar) {
        Behavior behaviorCY;
        if (abVar.isConsumed()) {
            return abVar;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (t.ax(childAt) && (behaviorCY = ((d) childAt.getLayoutParams()).cY()) != null) {
                abVar = behaviorCY.a(this, childAt, abVar);
                if (abVar.isConsumed()) {
                    break;
                }
            }
        }
        return abVar;
    }

    public void h(View view, int i) {
        d dVar = (d) view.getLayoutParams();
        if (dVar.dc()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        if (dVar.ps != null) {
            a(view, dVar.ps, i);
        } else if (dVar.pm >= 0) {
            f(view, dVar.pm, i);
        } else {
            i(view, i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Behavior behaviorCY;
        int iAl = t.al(this);
        int size = this.oP.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = this.oP.get(i5);
            if (view.getVisibility() != 8 && ((behaviorCY = ((d) view.getLayoutParams()).cY()) == null || !behaviorCY.a(this, view, iAl))) {
                h(view, iAl);
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.pc || this.pd == null) {
            return;
        }
        ab abVar = this.lG;
        int systemWindowInsetTop = abVar != null ? abVar.getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.pd.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.pd.draw(canvas);
        }
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        cX();
    }

    void b(View view, Rect rect) {
        ((d) view.getLayoutParams()).b(rect);
    }

    void c(View view, Rect rect) {
        rect.set(((d) view.getLayoutParams()).db());
    }

    void a(View view, boolean z, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            a(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    private void a(View view, int i, Rect rect, Rect rect2, d dVar, int i2, int i3) {
        int iWidth;
        int iHeight;
        int absoluteGravity = android.support.v4.view.c.getAbsoluteGravity(aw(dVar.gravity), i);
        int absoluteGravity2 = android.support.v4.view.c.getAbsoluteGravity(au(dVar.f974pl), i);
        int i4 = absoluteGravity & 7;
        int i5 = absoluteGravity & 112;
        int i6 = absoluteGravity2 & 7;
        int i7 = absoluteGravity2 & 112;
        if (i6 == 1) {
            iWidth = rect.left + (rect.width() / 2);
        } else if (i6 != 5) {
            iWidth = rect.left;
        } else {
            iWidth = rect.right;
        }
        if (i7 == 16) {
            iHeight = rect.top + (rect.height() / 2);
        } else if (i7 != 80) {
            iHeight = rect.top;
        } else {
            iHeight = rect.bottom;
        }
        if (i4 == 1) {
            iWidth -= i2 / 2;
        } else if (i4 != 5) {
            iWidth -= i2;
        }
        if (i5 == 16) {
            iHeight -= i3 / 2;
        } else if (i5 != 80) {
            iHeight -= i3;
        }
        rect2.set(iWidth, iHeight, i2 + iWidth, i3 + iHeight);
    }

    private void a(d dVar, Rect rect, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + dVar.leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - dVar.rightMargin));
        int iMax2 = Math.max(getPaddingTop() + dVar.topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - dVar.bottomMargin));
        rect.set(iMax, iMax2, i + iMax, i2 + iMax2);
    }

    void a(View view, int i, Rect rect, Rect rect2) {
        d dVar = (d) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        a(view, i, rect, rect2, dVar, measuredWidth, measuredHeight);
        a(dVar, rect2, measuredWidth, measuredHeight);
    }

    private void a(View view, View view2, int i) {
        Rect rectCR = cR();
        Rect rectCR2 = cR();
        try {
            a(view2, rectCR);
            a(view, i, rectCR, rectCR2);
            view.layout(rectCR2.left, rectCR2.top, rectCR2.right, rectCR2.bottom);
        } finally {
            a(rectCR);
            a(rectCR2);
        }
    }

    private void f(View view, int i, int i2) {
        d dVar = (d) view.getLayoutParams();
        int absoluteGravity = android.support.v4.view.c.getAbsoluteGravity(av(dVar.gravity), i2);
        int i3 = absoluteGravity & 7;
        int i4 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i2 == 1) {
            i = width - i;
        }
        int iAt = at(i) - measuredWidth;
        int i5 = 0;
        if (i3 == 1) {
            iAt += measuredWidth / 2;
        } else if (i3 == 5) {
            iAt += measuredWidth;
        }
        if (i4 == 16) {
            i5 = 0 + (measuredHeight / 2);
        } else if (i4 == 80) {
            i5 = measuredHeight + 0;
        }
        int iMax = Math.max(getPaddingLeft() + dVar.leftMargin, Math.min(iAt, ((width - getPaddingRight()) - measuredWidth) - dVar.rightMargin));
        int iMax2 = Math.max(getPaddingTop() + dVar.topMargin, Math.min(i5, ((height - getPaddingBottom()) - measuredHeight) - dVar.bottomMargin));
        view.layout(iMax, iMax2, measuredWidth + iMax, measuredHeight + iMax2);
    }

    private void i(View view, int i) {
        d dVar = (d) view.getLayoutParams();
        Rect rectCR = cR();
        rectCR.set(getPaddingLeft() + dVar.leftMargin, getPaddingTop() + dVar.topMargin, (getWidth() - getPaddingRight()) - dVar.rightMargin, (getHeight() - getPaddingBottom()) - dVar.bottomMargin);
        if (this.lG != null && t.ax(this) && !t.ax(view)) {
            rectCR.left += this.lG.getSystemWindowInsetLeft();
            rectCR.top += this.lG.getSystemWindowInsetTop();
            rectCR.right -= this.lG.getSystemWindowInsetRight();
            rectCR.bottom -= this.lG.getSystemWindowInsetBottom();
        }
        Rect rectCR2 = cR();
        android.support.v4.view.c.apply(au(dVar.gravity), view.getMeasuredWidth(), view.getMeasuredHeight(), rectCR, rectCR2, i);
        view.layout(rectCR2.left, rectCR2.top, rectCR2.right, rectCR2.bottom);
        a(rectCR);
        a(rectCR2);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        d dVar = (d) view.getLayoutParams();
        if (dVar.pi != null) {
            float fD = dVar.pi.d(this, view);
            if (fD > 0.0f) {
                if (this.oU == null) {
                    this.oU = new Paint();
                }
                this.oU.setColor(dVar.pi.c(this, view));
                this.oU.setAlpha(android.support.v4.c.a.d(Math.round(fD * 255.0f), 0, 255));
                int iSave = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.oU);
                canvas.restoreToCount(iSave);
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    final void ax(int i) {
        int i2;
        Behavior behaviorCY;
        boolean zB;
        int iAl = t.al(this);
        int size = this.oP.size();
        Rect rectCR = cR();
        Rect rectCR2 = cR();
        Rect rectCR3 = cR();
        for (int i3 = 0; i3 < size; i3++) {
            View view = this.oP.get(i3);
            d dVar = (d) view.getLayoutParams();
            if (i != 0 || view.getVisibility() != 8) {
                for (int i4 = 0; i4 < i3; i4++) {
                    if (dVar.pt == this.oP.get(i4)) {
                        l(view, iAl);
                    }
                }
                a(view, true, rectCR2);
                if (dVar.po != 0 && !rectCR2.isEmpty()) {
                    int absoluteGravity = android.support.v4.view.c.getAbsoluteGravity(dVar.po, iAl);
                    int i5 = absoluteGravity & 112;
                    if (i5 == 48) {
                        rectCR.top = Math.max(rectCR.top, rectCR2.bottom);
                    } else if (i5 == 80) {
                        rectCR.bottom = Math.max(rectCR.bottom, getHeight() - rectCR2.top);
                    }
                    int i6 = absoluteGravity & 7;
                    if (i6 == 3) {
                        rectCR.left = Math.max(rectCR.left, rectCR2.right);
                    } else if (i6 == 5) {
                        rectCR.right = Math.max(rectCR.right, getWidth() - rectCR2.left);
                    }
                }
                if (dVar.pp != 0 && view.getVisibility() == 0) {
                    a(view, rectCR, iAl);
                }
                if (i != 2) {
                    c(view, rectCR3);
                    if (!rectCR3.equals(rectCR2)) {
                        b(view, rectCR2);
                        for (i2 = i3 + 1; i2 < size; i2++) {
                            View view2 = this.oP.get(i2);
                            d dVar2 = (d) view2.getLayoutParams();
                            behaviorCY = dVar2.cY();
                            if (behaviorCY == null && behaviorCY.a(this, view2, view)) {
                                if (i == 0 && dVar2.df()) {
                                    dVar2.dg();
                                } else {
                                    if (i == 2) {
                                        behaviorCY.e(this, view2, view);
                                        zB = true;
                                    } else {
                                        zB = behaviorCY.b(this, view2, view);
                                    }
                                    if (i == 1) {
                                        dVar2.w(zB);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    while (i2 < size) {
                        View view3 = this.oP.get(i2);
                        d dVar3 = (d) view3.getLayoutParams();
                        behaviorCY = dVar3.cY();
                        if (behaviorCY == null) {
                        }
                    }
                }
            }
        }
        a(rectCR);
        a(rectCR2);
        a(rectCR3);
    }

    private void a(View view, Rect rect, int i) {
        boolean z;
        boolean z2;
        int width;
        int i2;
        int height;
        int i3;
        if (t.aE(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            d dVar = (d) view.getLayoutParams();
            Behavior behaviorCY = dVar.cY();
            Rect rectCR = cR();
            Rect rectCR2 = cR();
            rectCR2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (behaviorCY != null && behaviorCY.a(this, view, rectCR)) {
                if (!rectCR2.contains(rectCR)) {
                    throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectCR.toShortString() + " | Bounds:" + rectCR2.toShortString());
                }
            } else {
                rectCR.set(rectCR2);
            }
            a(rectCR2);
            if (rectCR.isEmpty()) {
                a(rectCR);
                return;
            }
            int absoluteGravity = android.support.v4.view.c.getAbsoluteGravity(dVar.pp, i);
            if ((absoluteGravity & 48) != 48 || (i3 = (rectCR.top - dVar.topMargin) - dVar.pr) >= rect.top) {
                z = false;
            } else {
                k(view, rect.top - i3);
                z = true;
            }
            if ((absoluteGravity & 80) == 80 && (height = ((getHeight() - rectCR.bottom) - dVar.bottomMargin) + dVar.pr) < rect.bottom) {
                k(view, height - rect.bottom);
                z = true;
            }
            if (!z) {
                k(view, 0);
            }
            if ((absoluteGravity & 3) != 3 || (i2 = (rectCR.left - dVar.leftMargin) - dVar.pq) >= rect.left) {
                z2 = false;
            } else {
                j(view, rect.left - i2);
                z2 = true;
            }
            if ((absoluteGravity & 5) == 5 && (width = ((getWidth() - rectCR.right) - dVar.rightMargin) + dVar.pq) < rect.right) {
                j(view, width - rect.right);
                z2 = true;
            }
            if (!z2) {
                j(view, 0);
            }
            a(rectCR);
        }
    }

    private void j(View view, int i) {
        d dVar = (d) view.getLayoutParams();
        if (dVar.pq != i) {
            t.u(view, i - dVar.pq);
            dVar.pq = i;
        }
    }

    private void k(View view, int i) {
        d dVar = (d) view.getLayoutParams();
        if (dVar.pr != i) {
            t.t(view, i - dVar.pr);
            dVar.pr = i;
        }
    }

    public void w(View view) {
        List listAy = this.oQ.ay(view);
        if (listAy == null || listAy.isEmpty()) {
            return;
        }
        for (int i = 0; i < listAy.size(); i++) {
            View view2 = (View) listAy.get(i);
            Behavior behaviorCY = ((d) view2.getLayoutParams()).cY();
            if (behaviorCY != null) {
                behaviorCY.b(this, view2, view);
            }
        }
    }

    public List<View> x(View view) {
        List<View> listAz = this.oQ.az(view);
        this.oS.clear();
        if (listAz != null) {
            this.oS.addAll(listAz);
        }
        return this.oS;
    }

    public List<View> y(View view) {
        List listAy = this.oQ.ay(view);
        this.oS.clear();
        if (listAy != null) {
            this.oS.addAll(listAy);
        }
        return this.oS;
    }

    final List<View> getDependencySortedChildren() {
        cS();
        return Collections.unmodifiableList(this.oP);
    }

    void cT() {
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            if (z(getChildAt(i))) {
                z = true;
                break;
            }
        }
        if (z != this.pb) {
            if (z) {
                cU();
            } else {
                cV();
            }
        }
    }

    private boolean z(View view) {
        return this.oQ.aA(view);
    }

    void cU() {
        if (this.oW) {
            if (this.pa == null) {
                this.pa = new e();
            }
            getViewTreeObserver().addOnPreDrawListener(this.pa);
        }
        this.pb = true;
    }

    void cV() {
        if (this.oW && this.pa != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.pa);
        }
        this.pb = false;
    }

    void l(View view, int i) {
        Behavior behaviorCY;
        d dVar = (d) view.getLayoutParams();
        if (dVar.ps != null) {
            Rect rectCR = cR();
            Rect rectCR2 = cR();
            Rect rectCR3 = cR();
            a(dVar.ps, rectCR);
            a(view, false, rectCR2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            a(view, i, rectCR, rectCR3, dVar, measuredWidth, measuredHeight);
            boolean z = (rectCR3.left == rectCR2.left && rectCR3.top == rectCR2.top) ? false : true;
            a(dVar, rectCR3, measuredWidth, measuredHeight);
            int i2 = rectCR3.left - rectCR2.left;
            int i3 = rectCR3.top - rectCR2.top;
            if (i2 != 0) {
                t.u(view, i2);
            }
            if (i3 != 0) {
                t.t(view, i3);
            }
            if (z && (behaviorCY = dVar.cY()) != null) {
                behaviorCY.b(this, view, dVar.ps);
            }
            a(rectCR);
            a(rectCR2);
            a(rectCR3);
        }
    }

    public boolean g(View view, int i, int i2) {
        Rect rectCR = cR();
        a(view, rectCR);
        try {
            return rectCR.contains(i, i2);
        } finally {
            a(rectCR);
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public d generateLayoutParams(AttributeSet attributeSet) {
        return new d(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public d generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof d) {
            return new d((d) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new d((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new d(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: cW, reason: merged with bridge method [inline-methods] */
    public d generateDefaultLayoutParams() {
        return new d(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof d) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return a(view, view2, i, 0);
    }

    @Override // android.support.v4.view.l
    public boolean a(View view, View view2, int i, int i2) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                Behavior behaviorCY = dVar.cY();
                if (behaviorCY != null) {
                    boolean zA = behaviorCY.a(this, childAt, view, view2, i, i2);
                    dVar.j(i2, zA);
                    z |= zA;
                } else {
                    dVar.j(i2, false);
                }
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public void onNestedScrollAccepted(View view, View view2, int i) {
        b(view, view2, i, 0);
    }

    @Override // android.support.v4.view.l
    public void b(View view, View view2, int i, int i2) {
        Behavior behaviorCY;
        this.pg.b(view, view2, i, i2);
        this.oZ = view2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            d dVar = (d) childAt.getLayoutParams();
            if (dVar.az(i2) && (behaviorCY = dVar.cY()) != null) {
                behaviorCY.b(this, childAt, view, view2, i, i2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public void onStopNestedScroll(View view) {
        m(view, 0);
    }

    @Override // android.support.v4.view.l
    public void m(View view, int i) {
        this.pg.m(view, i);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            d dVar = (d) childAt.getLayoutParams();
            if (dVar.az(i)) {
                Behavior behaviorCY = dVar.cY();
                if (behaviorCY != null) {
                    behaviorCY.a(this, childAt, view, i);
                }
                dVar.ay(i);
                dVar.dg();
            }
        }
        this.oZ = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        a(view, i, i2, i3, i4, 0);
    }

    @Override // android.support.v4.view.l
    public void a(View view, int i, int i2, int i3, int i4, int i5) {
        Behavior behaviorCY;
        int childCount = getChildCount();
        boolean z = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.az(i5) && (behaviorCY = dVar.cY()) != null) {
                    behaviorCY.a(this, childAt, view, i, i2, i3, i4, i5);
                    z = true;
                }
            }
        }
        if (z) {
            ax(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        a(view, i, i2, iArr, 0);
    }

    @Override // android.support.v4.view.l
    public void a(View view, int i, int i2, int[] iArr, int i3) {
        Behavior behaviorCY;
        int iMin;
        int iMin2;
        int childCount = getChildCount();
        boolean z = false;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.az(i3) && (behaviorCY = dVar.cY()) != null) {
                    int[] iArr2 = this.oT;
                    iArr2[1] = 0;
                    iArr2[0] = 0;
                    behaviorCY.a(this, childAt, view, i, i2, iArr2, i3);
                    if (i > 0) {
                        iMin = Math.max(i4, this.oT[0]);
                    } else {
                        iMin = Math.min(i4, this.oT[0]);
                    }
                    if (i2 > 0) {
                        iMin2 = Math.max(i5, this.oT[1]);
                    } else {
                        iMin2 = Math.min(i5, this.oT[1]);
                    }
                    i4 = iMin;
                    i5 = iMin2;
                    z = true;
                }
            }
        }
        iArr[0] = i4;
        iArr[1] = i5;
        if (z) {
            ax(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public boolean onNestedFling(View view, float f2, float f3, boolean z) {
        Behavior behaviorCY;
        int childCount = getChildCount();
        boolean zA = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.az(0) && (behaviorCY = dVar.cY()) != null) {
                    zA |= behaviorCY.a(this, childAt, view, f2, f3, z);
                }
            }
        }
        if (zA) {
            ax(1);
        }
        return zA;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public boolean onNestedPreFling(View view, float f2, float f3) {
        Behavior behaviorCY;
        int childCount = getChildCount();
        boolean zA = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.az(0) && (behaviorCY = dVar.cY()) != null) {
                    zA |= behaviorCY.a(this, childAt, view, f2, f3);
                }
            }
        }
        return zA;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.pg.getNestedScrollAxes();
    }

    class e implements ViewTreeObserver.OnPreDrawListener {
        e() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.ax(0);
            return true;
        }
    }

    static class f implements Comparator<View> {
        f() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float fAF = t.aF(view);
            float fAF2 = t.aF(view2);
            if (fAF > fAF2) {
                return -1;
            }
            return fAF < fAF2 ? 1 : 0;
        }
    }

    public static abstract class Behavior<V extends View> {
        public ab a(CoordinatorLayout coordinatorLayout, V v, ab abVar) {
            return abVar;
        }

        public void a(d dVar) {
        }

        public void a(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        }

        @Deprecated
        public void a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4) {
        }

        @Deprecated
        public void a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr) {
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v, int i) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3, int i4) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v, Rect rect) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v, Rect rect, boolean z) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v, View view) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2, boolean z) {
            return false;
        }

        @Deprecated
        public boolean a(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
            return false;
        }

        @Deprecated
        public void b(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        }

        public boolean b(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }

        public boolean b(CoordinatorLayout coordinatorLayout, V v, View view) {
            return false;
        }

        public int c(CoordinatorLayout coordinatorLayout, V v) {
            return WebView.NIGHT_MODE_COLOR;
        }

        public void cZ() {
        }

        public float d(CoordinatorLayout coordinatorLayout, V v) {
            return 0.0f;
        }

        @Deprecated
        public void d(CoordinatorLayout coordinatorLayout, V v, View view) {
        }

        public void e(CoordinatorLayout coordinatorLayout, V v, View view) {
        }

        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
        }

        public boolean e(CoordinatorLayout coordinatorLayout, V v) {
            return d(coordinatorLayout, v) > 0.0f;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
            if (i2 == 0) {
                return a(coordinatorLayout, v, view, view2, i);
            }
            return false;
        }

        public void b(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
            if (i2 == 0) {
                b(coordinatorLayout, v, view, view2, i);
            }
        }

        public void a(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
            if (i == 0) {
                d(coordinatorLayout, v, view);
            }
        }

        public void a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5) {
            if (i5 == 0) {
                a(coordinatorLayout, v, view, i, i2, i3, i4);
            }
        }

        public void a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
            if (i3 == 0) {
                a(coordinatorLayout, v, view, i, i2, iArr);
            }
        }

        public Parcelable b(CoordinatorLayout coordinatorLayout, V v) {
            return View.BaseSavedState.EMPTY_STATE;
        }
    }

    public static class d extends ViewGroup.MarginLayoutParams {
        public int gravity;
        Behavior pi;
        boolean pj;

        /* JADX INFO: renamed from: pl, reason: collision with root package name */
        public int f974pl;
        public int pm;
        int pn;
        public int po;
        public int pp;
        int pq;
        int pr;
        View ps;
        View pt;
        private boolean pu;
        private boolean pv;
        private boolean pw;
        private boolean px;
        final Rect py;
        Object pz;

        public d(int i, int i2) {
            super(i, i2);
            this.pj = false;
            this.gravity = 0;
            this.f974pl = 0;
            this.pm = -1;
            this.pn = -1;
            this.po = 0;
            this.pp = 0;
            this.py = new Rect();
        }

        d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.pj = false;
            this.gravity = 0;
            this.f974pl = 0;
            this.pm = -1;
            this.pn = -1;
            this.po = 0;
            this.pp = 0;
            this.py = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.b.a.c.CoordinatorLayout_Layout);
            this.gravity = typedArrayObtainStyledAttributes.getInteger(android.support.b.a.c.CoordinatorLayout_Layout_android_layout_gravity, 0);
            this.pn = typedArrayObtainStyledAttributes.getResourceId(android.support.b.a.c.CoordinatorLayout_Layout_layout_anchor, -1);
            this.f974pl = typedArrayObtainStyledAttributes.getInteger(android.support.b.a.c.CoordinatorLayout_Layout_layout_anchorGravity, 0);
            this.pm = typedArrayObtainStyledAttributes.getInteger(android.support.b.a.c.CoordinatorLayout_Layout_layout_keyline, -1);
            this.po = typedArrayObtainStyledAttributes.getInt(android.support.b.a.c.CoordinatorLayout_Layout_layout_insetEdge, 0);
            this.pp = typedArrayObtainStyledAttributes.getInt(android.support.b.a.c.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
            this.pj = typedArrayObtainStyledAttributes.hasValue(android.support.b.a.c.CoordinatorLayout_Layout_layout_behavior);
            if (this.pj) {
                this.pi = CoordinatorLayout.a(context, attributeSet, typedArrayObtainStyledAttributes.getString(android.support.b.a.c.CoordinatorLayout_Layout_layout_behavior));
            }
            typedArrayObtainStyledAttributes.recycle();
            Behavior behavior = this.pi;
            if (behavior != null) {
                behavior.a(this);
            }
        }

        public d(d dVar) {
            super((ViewGroup.MarginLayoutParams) dVar);
            this.pj = false;
            this.gravity = 0;
            this.f974pl = 0;
            this.pm = -1;
            this.pn = -1;
            this.po = 0;
            this.pp = 0;
            this.py = new Rect();
        }

        public d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.pj = false;
            this.gravity = 0;
            this.f974pl = 0;
            this.pm = -1;
            this.pn = -1;
            this.po = 0;
            this.pp = 0;
            this.py = new Rect();
        }

        public d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.pj = false;
            this.gravity = 0;
            this.f974pl = 0;
            this.pm = -1;
            this.pn = -1;
            this.po = 0;
            this.pp = 0;
            this.py = new Rect();
        }

        public int da() {
            return this.pn;
        }

        public Behavior cY() {
            return this.pi;
        }

        public void a(Behavior behavior) {
            Behavior behavior2 = this.pi;
            if (behavior2 != behavior) {
                if (behavior2 != null) {
                    behavior2.cZ();
                }
                this.pi = behavior;
                this.pz = null;
                this.pj = true;
                if (behavior != null) {
                    behavior.a(this);
                }
            }
        }

        void b(Rect rect) {
            this.py.set(rect);
        }

        Rect db() {
            return this.py;
        }

        boolean dc() {
            return this.ps == null && this.pn != -1;
        }

        boolean dd() {
            if (this.pi == null) {
                this.pu = false;
            }
            return this.pu;
        }

        boolean f(CoordinatorLayout coordinatorLayout, View view) {
            boolean z = this.pu;
            if (z) {
                return true;
            }
            Behavior behavior = this.pi;
            boolean zE = (behavior != null ? behavior.e(coordinatorLayout, view) : false) | z;
            this.pu = zE;
            return zE;
        }

        void de() {
            this.pu = false;
        }

        void ay(int i) {
            j(i, false);
        }

        void j(int i, boolean z) {
            switch (i) {
                case 0:
                    this.pv = z;
                    break;
                case 1:
                    this.pw = z;
                    break;
            }
        }

        boolean az(int i) {
            switch (i) {
                case 0:
                    return this.pv;
                case 1:
                    return this.pw;
                default:
                    return false;
            }
        }

        boolean df() {
            return this.px;
        }

        void w(boolean z) {
            this.px = z;
        }

        void dg() {
            this.px = false;
        }

        boolean f(CoordinatorLayout coordinatorLayout, View view, View view2) {
            Behavior behavior;
            return view2 == this.pt || n(view2, t.al(coordinatorLayout)) || ((behavior = this.pi) != null && behavior.a(coordinatorLayout, view, view2));
        }

        View g(CoordinatorLayout coordinatorLayout, View view) {
            if (this.pn == -1) {
                this.pt = null;
                this.ps = null;
                return null;
            }
            if (this.ps == null || !b(view, coordinatorLayout)) {
                a(view, coordinatorLayout);
            }
            return this.ps;
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        private void a(View view, CoordinatorLayout coordinatorLayout) {
            this.ps = coordinatorLayout.findViewById(this.pn);
            View view2 = this.ps;
            if (view2 == null) {
                if (coordinatorLayout.isInEditMode()) {
                    this.pt = null;
                    this.ps = null;
                    return;
                }
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.pn) + " to anchor view " + view);
            }
            if (view2 == coordinatorLayout) {
                if (coordinatorLayout.isInEditMode()) {
                    this.pt = null;
                    this.ps = null;
                    return;
                }
                throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
            }
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    if (coordinatorLayout.isInEditMode()) {
                        this.pt = null;
                        this.ps = null;
                        return;
                    }
                    throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            this.pt = view2;
        }

        private boolean b(View view, CoordinatorLayout coordinatorLayout) {
            if (this.ps.getId() != this.pn) {
                return false;
            }
            View view2 = this.ps;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.pt = null;
                    this.ps = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            this.pt = view2;
            return true;
        }

        private boolean n(View view, int i) {
            int absoluteGravity = android.support.v4.view.c.getAbsoluteGravity(((d) view.getLayoutParams()).po, i);
            return absoluteGravity != 0 && (android.support.v4.view.c.getAbsoluteGravity(this.pp, i) & absoluteGravity) == absoluteGravity;
        }
    }

    private class c implements ViewGroup.OnHierarchyChangeListener {
        c() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (CoordinatorLayout.this.pe != null) {
                CoordinatorLayout.this.pe.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.ax(2);
            if (CoordinatorLayout.this.pe != null) {
                CoordinatorLayout.this.pe.onChildViewRemoved(view, view2);
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        SparseArray<Parcelable> sparseArray = savedState.pA;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            Behavior behaviorCY = v(childAt).cY();
            if (id != -1 && behaviorCY != null && (parcelable2 = sparseArray.get(id)) != null) {
                behaviorCY.a(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableB;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            Behavior behaviorCY = ((d) childAt.getLayoutParams()).cY();
            if (id != -1 && behaviorCY != null && (parcelableB = behaviorCY.b(this, childAt)) != null) {
                sparseArray.append(id, parcelableB);
            }
        }
        savedState.pA = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        Behavior behaviorCY = ((d) view.getLayoutParams()).cY();
        if (behaviorCY == null || !behaviorCY.a(this, view, rect, z)) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return true;
    }

    private void cX() {
        if (Build.VERSION.SDK_INT < 21) {
            return;
        }
        if (t.ax(this)) {
            if (this.pf == null) {
                this.pf = new android.support.v4.view.n() { // from class: android.support.design.widget.CoordinatorLayout.1
                    @Override // android.support.v4.view.n
                    public ab a(View view, ab abVar) {
                        return CoordinatorLayout.this.d(abVar);
                    }
                };
            }
            t.a(this, this.pf);
            setSystemUiVisibility(1280);
            return;
        }
        t.a(this, (android.support.v4.view.n) null);
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: android.support.design.widget.CoordinatorLayout.SavedState.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aA, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        SparseArray<Parcelable> pA;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i = parcel.readInt();
            int[] iArr = new int[i];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.pA = new SparseArray<>(i);
            for (int i2 = 0; i2 < i; i2++) {
                this.pA.append(iArr[i2], parcelableArray[i2]);
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.support.v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            SparseArray<Parcelable> sparseArray = this.pA;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = this.pA.keyAt(i2);
                parcelableArr[i2] = this.pA.valueAt(i2);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i);
        }
    }
}
