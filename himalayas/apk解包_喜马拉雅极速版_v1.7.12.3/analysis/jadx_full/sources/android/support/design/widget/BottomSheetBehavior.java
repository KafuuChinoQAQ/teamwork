package android.support.design.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.view.AbsSavedState;
import android.support.v4.view.t;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    int mA;
    int mB;
    boolean mC;
    private boolean mD;
    int mE;
    android.support.v4.widget.p mF;
    private boolean mG;
    private int mH;
    private boolean mI;
    int mJ;
    WeakReference<V> mK;
    WeakReference<View> mL;
    private a mM;
    private VelocityTracker mN;
    int mO;
    private int mP;
    boolean mQ;
    private final android.support.v4.widget.p.a mR;
    private float mw;
    private int mx;
    private boolean my;
    private int mz;

    public static abstract class a {
        public abstract void b(View view, float f);

        public abstract void g(View view, int i);
    }

    public BottomSheetBehavior() {
        this.mE = 4;
        this.mR = new android.support.v4.widget.p.a() { // from class: android.support.design.widget.BottomSheetBehavior.2
            @Override // android.support.v4.widget.p.a
            public boolean f(View view, int i) {
                View view2;
                if (BottomSheetBehavior.this.mE == 1 || BottomSheetBehavior.this.mQ) {
                    return false;
                }
                return ((BottomSheetBehavior.this.mE == 3 && BottomSheetBehavior.this.mO == i && (view2 = BottomSheetBehavior.this.mL.get()) != null && view2.canScrollVertically(-1)) || BottomSheetBehavior.this.mK == null || BottomSheetBehavior.this.mK.get() != view) ? false : true;
            }

            @Override // android.support.v4.widget.p.a
            public void d(View view, int i, int i2, int i3, int i4) {
                BottomSheetBehavior.this.ak(i2);
            }

            @Override // android.support.v4.widget.p.a
            public void al(int i) {
                if (i == 1) {
                    BottomSheetBehavior.this.aj(1);
                }
            }

            @Override // android.support.v4.widget.p.a
            public void a(View view, float f, float f2) {
                int i;
                int i2 = 3;
                if (f2 < 0.0f) {
                    i = BottomSheetBehavior.this.mA;
                } else if (BottomSheetBehavior.this.mC && BottomSheetBehavior.this.a(view, f2)) {
                    i = BottomSheetBehavior.this.mJ;
                    i2 = 5;
                } else if (f2 == 0.0f) {
                    int top = view.getTop();
                    if (Math.abs(top - BottomSheetBehavior.this.mA) < Math.abs(top - BottomSheetBehavior.this.mB)) {
                        i = BottomSheetBehavior.this.mA;
                    } else {
                        i = BottomSheetBehavior.this.mB;
                        i2 = 4;
                    }
                } else {
                    i = BottomSheetBehavior.this.mB;
                    i2 = 4;
                }
                if (BottomSheetBehavior.this.mF.M(view.getLeft(), i)) {
                    BottomSheetBehavior.this.aj(2);
                    t.postOnAnimation(view, new b(view, i2));
                } else {
                    BottomSheetBehavior.this.aj(i2);
                }
            }

            @Override // android.support.v4.widget.p.a
            public int d(View view, int i, int i2) {
                return android.support.v4.c.a.d(i, BottomSheetBehavior.this.mA, BottomSheetBehavior.this.mC ? BottomSheetBehavior.this.mJ : BottomSheetBehavior.this.mB);
            }

            @Override // android.support.v4.widget.p.a
            public int e(View view, int i, int i2) {
                return view.getLeft();
            }

            @Override // android.support.v4.widget.p.a
            public int p(View view) {
                if (BottomSheetBehavior.this.mC) {
                    return BottomSheetBehavior.this.mJ - BottomSheetBehavior.this.mA;
                }
                return BottomSheetBehavior.this.mB - BottomSheetBehavior.this.mA;
            }
        };
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mE = 4;
        this.mR = new android.support.v4.widget.p.a() { // from class: android.support.design.widget.BottomSheetBehavior.2
            @Override // android.support.v4.widget.p.a
            public boolean f(View view, int i) {
                View view2;
                if (BottomSheetBehavior.this.mE == 1 || BottomSheetBehavior.this.mQ) {
                    return false;
                }
                return ((BottomSheetBehavior.this.mE == 3 && BottomSheetBehavior.this.mO == i && (view2 = BottomSheetBehavior.this.mL.get()) != null && view2.canScrollVertically(-1)) || BottomSheetBehavior.this.mK == null || BottomSheetBehavior.this.mK.get() != view) ? false : true;
            }

            @Override // android.support.v4.widget.p.a
            public void d(View view, int i, int i2, int i3, int i4) {
                BottomSheetBehavior.this.ak(i2);
            }

            @Override // android.support.v4.widget.p.a
            public void al(int i) {
                if (i == 1) {
                    BottomSheetBehavior.this.aj(1);
                }
            }

            @Override // android.support.v4.widget.p.a
            public void a(View view, float f, float f2) {
                int i;
                int i2 = 3;
                if (f2 < 0.0f) {
                    i = BottomSheetBehavior.this.mA;
                } else if (BottomSheetBehavior.this.mC && BottomSheetBehavior.this.a(view, f2)) {
                    i = BottomSheetBehavior.this.mJ;
                    i2 = 5;
                } else if (f2 == 0.0f) {
                    int top = view.getTop();
                    if (Math.abs(top - BottomSheetBehavior.this.mA) < Math.abs(top - BottomSheetBehavior.this.mB)) {
                        i = BottomSheetBehavior.this.mA;
                    } else {
                        i = BottomSheetBehavior.this.mB;
                        i2 = 4;
                    }
                } else {
                    i = BottomSheetBehavior.this.mB;
                    i2 = 4;
                }
                if (BottomSheetBehavior.this.mF.M(view.getLeft(), i)) {
                    BottomSheetBehavior.this.aj(2);
                    t.postOnAnimation(view, new b(view, i2));
                } else {
                    BottomSheetBehavior.this.aj(i2);
                }
            }

            @Override // android.support.v4.widget.p.a
            public int d(View view, int i, int i2) {
                return android.support.v4.c.a.d(i, BottomSheetBehavior.this.mA, BottomSheetBehavior.this.mC ? BottomSheetBehavior.this.mJ : BottomSheetBehavior.this.mB);
            }

            @Override // android.support.v4.widget.p.a
            public int e(View view, int i, int i2) {
                return view.getLeft();
            }

            @Override // android.support.v4.widget.p.a
            public int p(View view) {
                if (BottomSheetBehavior.this.mC) {
                    return BottomSheetBehavior.this.mJ - BottomSheetBehavior.this.mA;
                }
                return BottomSheetBehavior.this.mB - BottomSheetBehavior.this.mA;
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.design.a.k.BottomSheetBehavior_Layout);
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(android.support.design.a.k.BottomSheetBehavior_Layout_behavior_peekHeight);
        if (typedValuePeekValue != null && typedValuePeekValue.data == -1) {
            ai(typedValuePeekValue.data);
        } else {
            ai(typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.BottomSheetBehavior_Layout_behavior_peekHeight, -1));
        }
        t(typedArrayObtainStyledAttributes.getBoolean(android.support.design.a.k.BottomSheetBehavior_Layout_behavior_hideable, false));
        u(typedArrayObtainStyledAttributes.getBoolean(android.support.design.a.k.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        typedArrayObtainStyledAttributes.recycle();
        this.mw = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    public Parcelable b(CoordinatorLayout coordinatorLayout, V v) {
        return new SavedState(super.b(coordinatorLayout, v), this.mE);
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    public void a(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.a(coordinatorLayout, v, savedState.getSuperState());
        if (savedState.state == 1 || savedState.state == 2) {
            this.mE = 4;
        } else {
            this.mE = savedState.state;
        }
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    public boolean a(CoordinatorLayout coordinatorLayout, V v, int i) {
        int iMax;
        if (t.ax(coordinatorLayout) && !t.ax(v)) {
            t.f((View) v, true);
        }
        int top = v.getTop();
        coordinatorLayout.h(v, i);
        this.mJ = coordinatorLayout.getHeight();
        if (this.my) {
            if (this.mz == 0) {
                this.mz = coordinatorLayout.getResources().getDimensionPixelSize(android.support.design.a.d.design_bottom_sheet_peek_height_min);
            }
            iMax = Math.max(this.mz, this.mJ - ((coordinatorLayout.getWidth() * 9) / 16));
        } else {
            iMax = this.mx;
        }
        this.mA = Math.max(0, this.mJ - v.getHeight());
        this.mB = Math.max(this.mJ - iMax, this.mA);
        int i2 = this.mE;
        if (i2 == 3) {
            t.t(v, this.mA);
        } else if (this.mC && i2 == 5) {
            t.t(v, this.mJ);
        } else {
            int i3 = this.mE;
            if (i3 == 4) {
                t.t(v, this.mB);
            } else if (i3 == 1 || i3 == 2) {
                t.t(v, top - v.getTop());
            }
        }
        if (this.mF == null) {
            this.mF = android.support.v4.widget.p.a(coordinatorLayout, this.mR);
        }
        this.mK = new WeakReference<>(v);
        this.mL = new WeakReference<>(n(v));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    public boolean a(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            this.mG = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            reset();
        }
        if (this.mN == null) {
            this.mN = VelocityTracker.obtain();
        }
        this.mN.addMovement(motionEvent);
        if (actionMasked == 3) {
            this.mQ = false;
            this.mO = -1;
            if (this.mG) {
                this.mG = false;
                return false;
            }
        } else {
            switch (actionMasked) {
                case 0:
                    int x = (int) motionEvent.getX();
                    this.mP = (int) motionEvent.getY();
                    WeakReference<View> weakReference = this.mL;
                    View view = weakReference != null ? weakReference.get() : null;
                    if (view != null && coordinatorLayout.g(view, x, this.mP)) {
                        this.mO = motionEvent.getPointerId(motionEvent.getActionIndex());
                        this.mQ = true;
                    }
                    this.mG = this.mO == -1 && !coordinatorLayout.g(v, x, this.mP);
                    break;
                case 1:
                    this.mQ = false;
                    this.mO = -1;
                    if (this.mG) {
                        this.mG = false;
                        return false;
                    }
                    break;
            }
        }
        if (!this.mG && this.mF.h(motionEvent)) {
            return true;
        }
        View view2 = this.mL.get();
        return (actionMasked != 2 || view2 == null || this.mG || this.mE == 1 || coordinatorLayout.g(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || Math.abs(((float) this.mP) - motionEvent.getY()) <= ((float) this.mF.getTouchSlop())) ? false : true;
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    public boolean b(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.mE == 1 && actionMasked == 0) {
            return true;
        }
        android.support.v4.widget.p pVar = this.mF;
        if (pVar != null) {
            pVar.i(motionEvent);
        }
        if (actionMasked == 0) {
            reset();
        }
        if (this.mN == null) {
            this.mN = VelocityTracker.obtain();
        }
        this.mN.addMovement(motionEvent);
        if (actionMasked == 2 && !this.mG && Math.abs(this.mP - motionEvent.getY()) > this.mF.getTouchSlop()) {
            this.mF.y(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.mG;
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    public boolean a(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        this.mH = 0;
        this.mI = false;
        return (i & 2) != 0;
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    public void a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr) {
        if (view != this.mL.get()) {
            return;
        }
        int top = v.getTop();
        int i3 = top - i2;
        if (i2 > 0) {
            int i4 = this.mA;
            if (i3 < i4) {
                iArr[1] = top - i4;
                t.t(v, -iArr[1]);
                aj(3);
            } else {
                iArr[1] = i2;
                t.t(v, -i2);
                aj(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            int i5 = this.mB;
            if (i3 <= i5 || this.mC) {
                iArr[1] = i2;
                t.t(v, -i2);
                aj(1);
            } else {
                iArr[1] = top - i5;
                t.t(v, -iArr[1]);
                aj(4);
            }
        }
        ak(v.getTop());
        this.mH = i2;
        this.mI = true;
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    public void d(CoordinatorLayout coordinatorLayout, V v, View view) {
        int i;
        int i2 = 3;
        if (v.getTop() == this.mA) {
            aj(3);
            return;
        }
        WeakReference<View> weakReference = this.mL;
        if (weakReference != null && view == weakReference.get() && this.mI) {
            if (this.mH > 0) {
                i = this.mA;
            } else if (this.mC && a(v, getYVelocity())) {
                i = this.mJ;
                i2 = 5;
            } else if (this.mH == 0) {
                int top = v.getTop();
                if (Math.abs(top - this.mA) < Math.abs(top - this.mB)) {
                    i = this.mA;
                } else {
                    i = this.mB;
                    i2 = 4;
                }
            } else {
                i = this.mB;
                i2 = 4;
            }
            if (this.mF.k(v, v.getLeft(), i)) {
                aj(2);
                t.postOnAnimation(v, new b(v, i2));
            } else {
                aj(i2);
            }
            this.mI = false;
        }
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    public boolean a(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        return view == this.mL.get() && (this.mE != 3 || super.a(coordinatorLayout, v, view, f, f2));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    public final void ai(int i) {
        WeakReference<V> weakReference;
        V v;
        boolean z = true;
        if (i == -1) {
            if (this.my) {
                z = false;
            } else {
                this.my = true;
            }
        } else if (this.my || this.mx != i) {
            this.my = false;
            this.mx = Math.max(0, i);
            this.mB = this.mJ - i;
        } else {
            z = false;
        }
        if (!z || this.mE != 4 || (weakReference = this.mK) == null || (v = weakReference.get()) == null) {
            return;
        }
        v.requestLayout();
    }

    public void t(boolean z) {
        this.mC = z;
    }

    public void u(boolean z) {
        this.mD = z;
    }

    public void a(a aVar) {
        this.mM = aVar;
    }

    public final void setState(final int i) {
        if (i == this.mE) {
            return;
        }
        WeakReference<V> weakReference = this.mK;
        if (weakReference == null) {
            if (i == 4 || i == 3 || (this.mC && i == 5)) {
                this.mE = i;
                return;
            }
            return;
        }
        final V v = weakReference.get();
        if (v == null) {
            return;
        }
        ViewParent parent = v.getParent();
        if (parent != null && parent.isLayoutRequested() && t.aH(v)) {
            v.post(new Runnable() { // from class: android.support.design.widget.BottomSheetBehavior.1
                @Override // java.lang.Runnable
                public void run() {
                    BottomSheetBehavior.this.e(v, i);
                }
            });
        } else {
            e(v, i);
        }
    }

    void aj(int i) {
        a aVar;
        if (this.mE == i) {
            return;
        }
        this.mE = i;
        V v = this.mK.get();
        if (v == null || (aVar = this.mM) == null) {
            return;
        }
        aVar.g(v, i);
    }

    private void reset() {
        this.mO = -1;
        VelocityTracker velocityTracker = this.mN;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mN = null;
        }
    }

    boolean a(View view, float f) {
        if (this.mD) {
            return true;
        }
        return view.getTop() >= this.mB && Math.abs((((float) view.getTop()) + (f * 0.1f)) - ((float) this.mB)) / ((float) this.mx) > 0.5f;
    }

    View n(View view) {
        if (t.aC(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewN = n(viewGroup.getChildAt(i));
            if (viewN != null) {
                return viewN;
            }
        }
        return null;
    }

    private float getYVelocity() {
        this.mN.computeCurrentVelocity(1000, this.mw);
        return this.mN.getYVelocity(this.mO);
    }

    void e(View view, int i) {
        int i2;
        if (i == 4) {
            i2 = this.mB;
        } else if (i == 3) {
            i2 = this.mA;
        } else if (this.mC && i == 5) {
            i2 = this.mJ;
        } else {
            throw new IllegalArgumentException("Illegal state argument: " + i);
        }
        if (this.mF.k(view, view.getLeft(), i2)) {
            aj(2);
            t.postOnAnimation(view, new b(view, i));
        } else {
            aj(i);
        }
    }

    void ak(int i) {
        a aVar;
        V v = this.mK.get();
        if (v == null || (aVar = this.mM) == null) {
            return;
        }
        int i2 = this.mB;
        if (i > i2) {
            aVar.b(v, (i2 - i) / (this.mJ - i2));
        } else {
            aVar.b(v, (i2 - i) / (i2 - this.mA));
        }
    }

    private class b implements Runnable {
        private final View mV;
        private final int mW;

        b(View view, int i) {
            this.mV = view;
            this.mW = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BottomSheetBehavior.this.mF != null && BottomSheetBehavior.this.mF.ae(true)) {
                t.postOnAnimation(this.mV, this);
            } else {
                BottomSheetBehavior.this.aj(this.mW);
            }
        }
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: android.support.design.widget.BottomSheetBehavior.SavedState.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: am, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        final int state;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.state = parcel.readInt();
        }

        public SavedState(Parcelable parcelable, int i) {
            super(parcelable);
            this.state = i;
        }

        @Override // android.support.v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.state);
        }
    }

    public static <V extends View> BottomSheetBehavior<V> o(V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.d)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.Behavior behaviorCY = ((CoordinatorLayout.d) layoutParams).cY();
        if (!(behaviorCY instanceof BottomSheetBehavior)) {
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        return (BottomSheetBehavior) behaviorCY;
    }
}
