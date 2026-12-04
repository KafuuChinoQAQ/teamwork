package android.support.v7.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.support.v4.view.AbsSavedState;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import com.coloros.mcssdk.mode.Message;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements android.support.v4.view.i {
    static final boolean alA;
    private static final boolean alB;
    private static final boolean alC;
    private static final boolean alD;
    private static final Class<?>[] alE;
    private static final int[] alw = {R.attr.nestedScrollingEnabled};
    private static final int[] alx = {R.attr.clipToPadding};
    static final boolean aly;
    static final boolean alz;
    static final Interpolator amP;
    private final int[] RA;
    private final int[] Rz;
    a YM;
    private final q alF;
    final o alG;
    private SavedState alH;
    android.support.v7.widget.h alI;
    y alJ;
    final bn alK;
    boolean alL;
    final Runnable alM;
    i alN;
    p alO;
    final ArrayList<h> alP;
    private final ArrayList<l> alQ;
    private l alR;
    boolean alS;
    boolean alT;
    boolean alU;
    boolean alV;
    private int alW;
    boolean alX;
    boolean alY;
    private boolean alZ;
    ai.a amA;
    final s amB;
    private m amC;
    private List<m> amD;
    boolean amE;
    boolean amF;
    private f.b amG;
    boolean amH;
    an amI;
    private d amJ;
    private final int[] amK;
    private android.support.v4.view.j amL;
    private final int[] amM;
    final List<v> amN;
    private Runnable amO;
    private final bn.b amQ;
    private int ama;
    boolean amb;
    private List<j> amc;
    boolean amd;
    boolean ame;
    private int amf;
    private int amg;
    private e amh;
    private EdgeEffect ami;
    private EdgeEffect amj;
    private EdgeEffect amk;
    private EdgeEffect aml;
    f amm;
    private int amn;
    private int amo;
    private int amp;
    private int amq;
    private int amr;
    private k ams;
    private final int amt;
    private final int amu;
    private float amv;
    private float amw;
    private boolean amx;
    final u amy;
    ai amz;
    final Rect lp;
    private VelocityTracker mN;
    private int mTouchSlop;
    private final AccessibilityManager mh;
    private final Rect qw;
    private int sy;
    final RectF vX;

    public interface d {
        int aI(int i, int i2);
    }

    public interface j {
        void cx(View view);

        void cy(View view);
    }

    public static abstract class k {
        public abstract boolean aM(int i, int i2);
    }

    public interface l {
        boolean a(RecyclerView recyclerView, MotionEvent motionEvent);

        void aB(boolean z);

        void b(RecyclerView recyclerView, MotionEvent motionEvent);
    }

    public static abstract class m {
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        }

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        }
    }

    public interface p {
        void onViewRecycled(v vVar);
    }

    public static abstract class t {
        public abstract View b(o oVar, int i, int i2);
    }

    public void aG(int i2, int i3) {
    }

    public void cd(View view) {
    }

    public void ce(View view) {
    }

    public void eb(int i2) {
    }

    static {
        aly = Build.VERSION.SDK_INT == 18 || Build.VERSION.SDK_INT == 19 || Build.VERSION.SDK_INT == 20;
        alz = Build.VERSION.SDK_INT >= 23;
        alA = Build.VERSION.SDK_INT >= 16;
        alB = Build.VERSION.SDK_INT >= 21;
        alC = Build.VERSION.SDK_INT <= 15;
        alD = Build.VERSION.SDK_INT <= 15;
        alE = new Class[]{Context.class, AttributeSet.class, Integer.TYPE, Integer.TYPE};
        amP = new Interpolator() { // from class: android.support.v7.widget.RecyclerView.3
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f2) {
                float f3 = f2 - 1.0f;
                return (f3 * f3 * f3 * f3 * f3) + 1.0f;
            }
        };
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.alF = new q();
        this.alG = new o();
        this.alK = new bn();
        this.alM = new Runnable() { // from class: android.support.v7.widget.RecyclerView.1
            @Override // java.lang.Runnable
            public void run() {
                if (!RecyclerView.this.alV || RecyclerView.this.isLayoutRequested()) {
                    return;
                }
                if (!RecyclerView.this.alS) {
                    RecyclerView.this.requestLayout();
                } else if (RecyclerView.this.alY) {
                    RecyclerView.this.alX = true;
                } else {
                    RecyclerView.this.oq();
                }
            }
        };
        this.lp = new Rect();
        this.qw = new Rect();
        this.vX = new RectF();
        this.alP = new ArrayList<>();
        this.alQ = new ArrayList<>();
        this.alW = 0;
        this.amd = false;
        this.ame = false;
        this.amf = 0;
        this.amg = 0;
        this.amh = new e();
        this.amm = new ab();
        this.sy = 0;
        this.amn = -1;
        this.amv = Float.MIN_VALUE;
        this.amw = Float.MIN_VALUE;
        boolean z = true;
        this.amx = true;
        this.amy = new u();
        this.amA = alB ? new ai.a() : null;
        this.amB = new s();
        this.amE = false;
        this.amF = false;
        this.amG = new g();
        this.amH = false;
        this.amK = new int[2];
        this.Rz = new int[2];
        this.RA = new int[2];
        this.amM = new int[2];
        this.amN = new ArrayList();
        this.amO = new Runnable() { // from class: android.support.v7.widget.RecyclerView.2
            @Override // java.lang.Runnable
            public void run() {
                if (RecyclerView.this.amm != null) {
                    RecyclerView.this.amm.nm();
                }
                RecyclerView.this.amH = false;
            }
        };
        this.amQ = new bn.b() { // from class: android.support.v7.widget.RecyclerView.4
            @Override // android.support.v7.widget.bn.b
            public void c(v vVar, f.c cVar, f.c cVar2) {
                RecyclerView.this.alG.v(vVar);
                RecyclerView.this.b(vVar, cVar, cVar2);
            }

            @Override // android.support.v7.widget.bn.b
            public void d(v vVar, f.c cVar, f.c cVar2) {
                RecyclerView.this.a(vVar, cVar, cVar2);
            }

            @Override // android.support.v7.widget.bn.b
            public void e(v vVar, f.c cVar, f.c cVar2) {
                vVar.setIsRecyclable(false);
                if (RecyclerView.this.amd) {
                    if (RecyclerView.this.amm.a(vVar, vVar, cVar, cVar2)) {
                        RecyclerView.this.oI();
                    }
                } else if (RecyclerView.this.amm.h(vVar, cVar, cVar2)) {
                    RecyclerView.this.oI();
                }
            }

            @Override // android.support.v7.widget.bn.b
            public void l(v vVar) {
                RecyclerView.this.alN.a(vVar.itemView, RecyclerView.this.alG);
            }
        };
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, alx, i2, 0);
            this.alL = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.alL = true;
        }
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.amv = android.support.v4.view.u.a(viewConfiguration, context);
        this.amw = android.support.v4.view.u.b(viewConfiguration, context);
        this.amt = viewConfiguration.getScaledMinimumFlingVelocity();
        this.amu = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.amm.a(this.amG);
        oo();
        on();
        if (android.support.v4.view.t.ak(this) == 0) {
            android.support.v4.view.t.r(this, 1);
        }
        this.mh = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new an(this));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, android.support.v7.e.a.b.RecyclerView, i2, 0);
            String string = typedArrayObtainStyledAttributes2.getString(android.support.v7.e.a.b.RecyclerView_layoutManager);
            if (typedArrayObtainStyledAttributes2.getInt(android.support.v7.e.a.b.RecyclerView_android_descendantFocusability, -1) == -1) {
                setDescendantFocusability(262144);
            }
            this.alU = typedArrayObtainStyledAttributes2.getBoolean(android.support.v7.e.a.b.RecyclerView_fastScrollEnabled, false);
            if (this.alU) {
                a((StateListDrawable) typedArrayObtainStyledAttributes2.getDrawable(android.support.v7.e.a.b.RecyclerView_fastScrollVerticalThumbDrawable), typedArrayObtainStyledAttributes2.getDrawable(android.support.v7.e.a.b.RecyclerView_fastScrollVerticalTrackDrawable), (StateListDrawable) typedArrayObtainStyledAttributes2.getDrawable(android.support.v7.e.a.b.RecyclerView_fastScrollHorizontalThumbDrawable), typedArrayObtainStyledAttributes2.getDrawable(android.support.v7.e.a.b.RecyclerView_fastScrollHorizontalTrackDrawable));
            }
            typedArrayObtainStyledAttributes2.recycle();
            a(context, string, attributeSet, i2, 0);
            if (Build.VERSION.SDK_INT >= 21) {
                TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, alw, i2, 0);
                boolean z2 = typedArrayObtainStyledAttributes3.getBoolean(0, true);
                typedArrayObtainStyledAttributes3.recycle();
                z = z2;
            }
        } else {
            setDescendantFocusability(262144);
        }
        setNestedScrollingEnabled(z);
    }

    String om() {
        return " " + super.toString() + ", adapter:" + this.YM + ", layout:" + this.alN + ", context:" + getContext();
    }

    public an getCompatAccessibilityDelegate() {
        return this.amI;
    }

    public void setAccessibilityDelegateCompat(an anVar) {
        this.amI = anVar;
        android.support.v4.view.t.a(this, this.amI);
    }

    private void a(Context context, String str, AttributeSet attributeSet, int i2, int i3) {
        ClassLoader classLoader;
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strR = r(context, strTrim);
            try {
                if (isInEditMode()) {
                    classLoader = getClass().getClassLoader();
                } else {
                    classLoader = context.getClassLoader();
                }
                Class<? extends U> clsAsSubclass = classLoader.loadClass(strR).asSubclass(i.class);
                Object[] objArr = null;
                try {
                    constructor = clsAsSubclass.getConstructor(alE);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i2), Integer.valueOf(i3)};
                } catch (NoSuchMethodException e2) {
                    try {
                        constructor = clsAsSubclass.getConstructor(new Class[0]);
                    } catch (NoSuchMethodException e3) {
                        e3.initCause(e2);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strR, e3);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((i) constructor.newInstance(objArr));
            } catch (ClassCastException e4) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strR, e4);
            } catch (ClassNotFoundException e5) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strR, e5);
            } catch (IllegalAccessException e6) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strR, e6);
            } catch (InstantiationException e7) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strR, e7);
            } catch (InvocationTargetException e8) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strR, e8);
            }
        }
    }

    private String r(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    private void on() {
        this.alJ = new y(new y.b() { // from class: android.support.v7.widget.RecyclerView.5
            @Override // android.support.v7.widget.y.b
            public int getChildCount() {
                return RecyclerView.this.getChildCount();
            }

            @Override // android.support.v7.widget.y.b
            public void addView(View view, int i2) {
                RecyclerView.this.addView(view, i2);
                RecyclerView.this.ci(view);
            }

            @Override // android.support.v7.widget.y.b
            public int indexOfChild(View view) {
                return RecyclerView.this.indexOfChild(view);
            }

            @Override // android.support.v7.widget.y.b
            public void removeViewAt(int i2) {
                View childAt = RecyclerView.this.getChildAt(i2);
                if (childAt != null) {
                    RecyclerView.this.ch(childAt);
                    childAt.clearAnimation();
                }
                RecyclerView.this.removeViewAt(i2);
            }

            @Override // android.support.v7.widget.y.b
            public View getChildAt(int i2) {
                return RecyclerView.this.getChildAt(i2);
            }

            @Override // android.support.v7.widget.y.b
            public void removeAllViews() {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    RecyclerView.this.ch(childAt);
                    childAt.clearAnimation();
                }
                RecyclerView.this.removeAllViews();
            }

            @Override // android.support.v7.widget.y.b
            public v bJ(View view) {
                return RecyclerView.ca(view);
            }

            @Override // android.support.v7.widget.y.b
            public void attachViewToParent(View view, int i2, ViewGroup.LayoutParams layoutParams) {
                v vVarCa = RecyclerView.ca(view);
                if (vVarCa != null) {
                    if (!vVarCa.isTmpDetached() && !vVarCa.shouldIgnore()) {
                        throw new IllegalArgumentException("Called attach on a child which is not detached: " + vVarCa + RecyclerView.this.om());
                    }
                    vVarCa.clearTmpDetachFlag();
                }
                RecyclerView.this.attachViewToParent(view, i2, layoutParams);
            }

            @Override // android.support.v7.widget.y.b
            public void detachViewFromParent(int i2) {
                v vVarCa;
                View childAt = getChildAt(i2);
                if (childAt != null && (vVarCa = RecyclerView.ca(childAt)) != null) {
                    if (vVarCa.isTmpDetached() && !vVarCa.shouldIgnore()) {
                        throw new IllegalArgumentException("called detach on an already detached child " + vVarCa + RecyclerView.this.om());
                    }
                    vVarCa.addFlags(256);
                }
                RecyclerView.this.detachViewFromParent(i2);
            }

            @Override // android.support.v7.widget.y.b
            public void bK(View view) {
                v vVarCa = RecyclerView.ca(view);
                if (vVarCa != null) {
                    vVarCa.onEnteredHiddenState(RecyclerView.this);
                }
            }

            @Override // android.support.v7.widget.y.b
            public void bL(View view) {
                v vVarCa = RecyclerView.ca(view);
                if (vVarCa != null) {
                    vVarCa.onLeftHiddenState(RecyclerView.this);
                }
            }
        });
    }

    void oo() {
        this.alI = new android.support.v7.widget.h(new android.support.v7.widget.h.a() { // from class: android.support.v7.widget.RecyclerView.6
            @Override // android.support.v7.widget.h.a
            public v dz(int i2) {
                v vVarR = RecyclerView.this.r(i2, true);
                if (vVarR == null || RecyclerView.this.alJ.bF(vVarR.itemView)) {
                    return null;
                }
                return vVarR;
            }

            @Override // android.support.v7.widget.h.a
            public void af(int i2, int i3) {
                RecyclerView.this.d(i2, i3, true);
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.amE = true;
                recyclerView.amB.anS += i3;
            }

            @Override // android.support.v7.widget.h.a
            public void ag(int i2, int i3) {
                RecyclerView.this.d(i2, i3, false);
                RecyclerView.this.amE = true;
            }

            @Override // android.support.v7.widget.h.a
            public void c(int i2, int i3, Object obj) {
                RecyclerView.this.d(i2, i3, obj);
                RecyclerView.this.amF = true;
            }

            @Override // android.support.v7.widget.h.a
            public void h(android.support.v7.widget.h.b bVar) {
                j(bVar);
            }

            void j(android.support.v7.widget.h.b bVar) {
                int i2 = bVar.Bz;
                if (i2 == 4) {
                    RecyclerView.this.alN.a(RecyclerView.this, bVar.afC, bVar.itemCount, bVar.afD);
                    return;
                }
                if (i2 != 8) {
                    switch (i2) {
                        case 1:
                            RecyclerView.this.alN.b(RecyclerView.this, bVar.afC, bVar.itemCount);
                            break;
                        case 2:
                            RecyclerView.this.alN.c(RecyclerView.this, bVar.afC, bVar.itemCount);
                            break;
                    }
                    return;
                }
                RecyclerView.this.alN.a(RecyclerView.this, bVar.afC, bVar.itemCount, 1);
            }

            @Override // android.support.v7.widget.h.a
            public void i(android.support.v7.widget.h.b bVar) {
                j(bVar);
            }

            @Override // android.support.v7.widget.h.a
            public void ah(int i2, int i3) {
                RecyclerView.this.aF(i2, i3);
                RecyclerView.this.amE = true;
            }

            @Override // android.support.v7.widget.h.a
            public void ai(int i2, int i3) {
                RecyclerView.this.aE(i2, i3);
                RecyclerView.this.amE = true;
            }
        });
    }

    public void setHasFixedSize(boolean z) {
        this.alT = z;
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.alL) {
            oA();
        }
        this.alL = z;
        super.setClipToPadding(z);
        if (this.alV) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.alL;
    }

    public void setScrollingTouchSlop(int i2) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        switch (i2) {
            case 0:
                break;
            case 1:
                this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                return;
            default:
                Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i2 + "; using default value");
                break;
        }
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
    }

    public void setAdapter(a aVar) {
        setLayoutFrozen(false);
        a(aVar, false, true);
        aH(false);
        requestLayout();
    }

    void op() {
        f fVar = this.amm;
        if (fVar != null) {
            fVar.no();
        }
        i iVar = this.alN;
        if (iVar != null) {
            iVar.d(this.alG);
            this.alN.c(this.alG);
        }
        this.alG.clear();
    }

    private void a(a aVar, boolean z, boolean z2) {
        a aVar2 = this.YM;
        if (aVar2 != null) {
            aVar2.unregisterAdapterDataObserver(this.alF);
            this.YM.onDetachedFromRecyclerView(this);
        }
        if (!z || z2) {
            op();
        }
        this.alI.reset();
        a aVar3 = this.YM;
        this.YM = aVar;
        if (aVar != null) {
            aVar.registerAdapterDataObserver(this.alF);
            aVar.onAttachedToRecyclerView(this);
        }
        i iVar = this.alN;
        if (iVar != null) {
            iVar.a(aVar3, this.YM);
        }
        this.alG.a(aVar3, this.YM, z);
        this.amB.anV = true;
    }

    public a getAdapter() {
        return this.YM;
    }

    public void setRecyclerListener(p pVar) {
        this.alO = pVar;
    }

    @Override // android.view.View
    public int getBaseline() {
        i iVar = this.alN;
        if (iVar != null) {
            return iVar.getBaseline();
        }
        return super.getBaseline();
    }

    public void setLayoutManager(i iVar) {
        if (iVar == this.alN) {
            return;
        }
        ot();
        if (this.alN != null) {
            f fVar = this.amm;
            if (fVar != null) {
                fVar.no();
            }
            this.alN.d(this.alG);
            this.alN.c(this.alG);
            this.alG.clear();
            if (this.alS) {
                this.alN.b(this, this.alG);
            }
            this.alN.g((RecyclerView) null);
            this.alN = null;
        } else {
            this.alG.clear();
        }
        this.alJ.ng();
        this.alN = iVar;
        if (iVar != null) {
            if (iVar.aiY != null) {
                throw new IllegalArgumentException("LayoutManager " + iVar + " is already attached to a RecyclerView:" + iVar.aiY.om());
            }
            this.alN.g(this);
            if (this.alS) {
                this.alN.h(this);
            }
        }
        this.alG.pv();
        requestLayout();
    }

    public void setOnFlingListener(k kVar) {
        this.ams = kVar;
    }

    public k getOnFlingListener() {
        return this.ams;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.alH;
        if (savedState2 != null) {
            savedState.a(savedState2);
        } else {
            i iVar = this.alN;
            if (iVar != null) {
                savedState.anF = iVar.onSaveInstanceState();
            } else {
                savedState.anF = null;
            }
        }
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        this.alH = (SavedState) parcelable;
        super.onRestoreInstanceState(this.alH.getSuperState());
        if (this.alN == null || this.alH.anF == null) {
            return;
        }
        this.alN.onRestoreInstanceState(this.alH.anF);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    private void g(v vVar) {
        View view = vVar.itemView;
        boolean z = view.getParent() == this;
        this.alG.v(bJ(view));
        if (vVar.isTmpDetached()) {
            this.alJ.a(view, -1, view.getLayoutParams(), true);
        } else if (!z) {
            this.alJ.j(view, true);
        } else {
            this.alJ.bG(view);
        }
    }

    boolean bW(View view) {
        os();
        boolean zBI = this.alJ.bI(view);
        if (zBI) {
            v vVarCa = ca(view);
            this.alG.v(vVarCa);
            this.alG.u(vVarCa);
        }
        aF(!zBI);
        return zBI;
    }

    public i getLayoutManager() {
        return this.alN;
    }

    public n getRecycledViewPool() {
        return this.alG.getRecycledViewPool();
    }

    public void setRecycledViewPool(n nVar) {
        this.alG.setRecycledViewPool(nVar);
    }

    public void setViewCacheExtension(t tVar) {
        this.alG.setViewCacheExtension(tVar);
    }

    public void setItemViewCacheSize(int i2) {
        this.alG.ef(i2);
    }

    public int getScrollState() {
        return this.sy;
    }

    void setScrollState(int i2) {
        if (i2 == this.sy) {
            return;
        }
        this.sy = i2;
        if (i2 != 2) {
            ou();
        }
        bZ(i2);
    }

    public void a(h hVar, int i2) {
        i iVar = this.alN;
        if (iVar != null) {
            iVar.al("Cannot add item decoration during a scroll  or layout");
        }
        if (this.alP.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i2 < 0) {
            this.alP.add(hVar);
        } else {
            this.alP.add(i2, hVar);
        }
        oT();
        requestLayout();
    }

    public void a(h hVar) {
        a(hVar, -1);
    }

    public int getItemDecorationCount() {
        return this.alP.size();
    }

    public void b(h hVar) {
        i iVar = this.alN;
        if (iVar != null) {
            iVar.al("Cannot remove item decoration during a scroll  or layout");
        }
        this.alP.remove(hVar);
        if (this.alP.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        oT();
        requestLayout();
    }

    public void setChildDrawingOrderCallback(d dVar) {
        if (dVar == this.amJ) {
            return;
        }
        this.amJ = dVar;
        setChildrenDrawingOrderEnabled(this.amJ != null);
    }

    @Deprecated
    public void setOnScrollListener(m mVar) {
        this.amC = mVar;
    }

    public void a(m mVar) {
        if (this.amD == null) {
            this.amD = new ArrayList();
        }
        this.amD.add(mVar);
    }

    public void b(m mVar) {
        List<m> list = this.amD;
        if (list != null) {
            list.remove(mVar);
        }
    }

    void dX(int i2) {
        i iVar = this.alN;
        if (iVar == null) {
            return;
        }
        iVar.dT(i2);
        awakenScrollBars();
    }

    @Override // android.view.View
    public void scrollTo(int i2, int i3) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View
    public void scrollBy(int i2, int i3) {
        i iVar = this.alN;
        if (iVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.alY) {
            return;
        }
        boolean zNO = iVar.nO();
        boolean zNP = this.alN.nP();
        if (zNO || zNP) {
            if (!zNO) {
                i2 = 0;
            }
            if (!zNP) {
                i3 = 0;
            }
            a(i2, i3, (MotionEvent) null);
        }
    }

    void oq() {
        if (!this.alV || this.amd) {
            android.support.v4.os.b.beginSection("RV FullInvalidate");
            oL();
            android.support.v4.os.b.endSection();
            return;
        }
        if (this.alI.mH()) {
            if (this.alI.dw(4) && !this.alI.dw(11)) {
                android.support.v4.os.b.beginSection("RV PartialInvalidate");
                os();
                oD();
                this.alI.mF();
                if (!this.alX) {
                    if (or()) {
                        oL();
                    } else {
                        this.alI.mG();
                    }
                }
                aF(true);
                oE();
                android.support.v4.os.b.endSection();
                return;
            }
            if (this.alI.mH()) {
                android.support.v4.os.b.beginSection("RV FullInvalidate");
                oL();
                android.support.v4.os.b.endSection();
            }
        }
    }

    private boolean or() {
        int childCount = this.alJ.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            v vVarCa = ca(this.alJ.getChildAt(i2));
            if (vVarCa != null && !vVarCa.shouldIgnore() && vVarCa.isUpdated()) {
                return true;
            }
        }
        return false;
    }

    boolean a(int i2, int i3, MotionEvent motionEvent) {
        int iA;
        int i4;
        int iB;
        int i5;
        oq();
        if (this.YM != null) {
            os();
            oD();
            android.support.v4.os.b.beginSection("RV Scroll");
            m(this.amB);
            if (i2 != 0) {
                iA = this.alN.a(i2, this.alG, this.amB);
                i4 = i2 - iA;
            } else {
                iA = 0;
                i4 = 0;
            }
            if (i3 != 0) {
                iB = this.alN.b(i3, this.alG, this.amB);
                i5 = i3 - iB;
            } else {
                iB = 0;
                i5 = 0;
            }
            android.support.v4.os.b.endSection();
            oY();
            oE();
            aF(false);
        } else {
            iA = 0;
            i4 = 0;
            iB = 0;
            i5 = 0;
        }
        if (!this.alP.isEmpty()) {
            invalidate();
        }
        if (a(iA, iB, i4, i5, this.Rz, 0)) {
            int i6 = this.amq;
            int[] iArr = this.Rz;
            this.amq = i6 - iArr[0];
            this.amr -= iArr[1];
            if (motionEvent != null) {
                motionEvent.offsetLocation(iArr[0], iArr[1]);
            }
            int[] iArr2 = this.amM;
            int i7 = iArr2[0];
            int[] iArr3 = this.Rz;
            iArr2[0] = i7 + iArr3[0];
            iArr2[1] = iArr2[1] + iArr3[1];
        } else if (getOverScrollMode() != 2) {
            if (motionEvent != null && !android.support.v4.view.g.e(motionEvent, com.umeng.analytics.pro.k.a.o)) {
                h(motionEvent.getX(), i4, motionEvent.getY(), i5);
            }
            aA(i2, i3);
        }
        if (iA != 0 || iB != 0) {
            aH(iA, iB);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (iA == 0 && iB == 0) ? false : true;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        i iVar = this.alN;
        if (iVar != null && iVar.nO()) {
            return this.alN.d(this.amB);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        i iVar = this.alN;
        if (iVar != null && iVar.nO()) {
            return this.alN.f(this.amB);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        i iVar = this.alN;
        if (iVar != null && iVar.nO()) {
            return this.alN.h(this.amB);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        i iVar = this.alN;
        if (iVar != null && iVar.nP()) {
            return this.alN.e(this.amB);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        i iVar = this.alN;
        if (iVar != null && iVar.nP()) {
            return this.alN.g(this.amB);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        i iVar = this.alN;
        if (iVar != null && iVar.nP()) {
            return this.alN.i(this.amB);
        }
        return 0;
    }

    void os() {
        this.alW++;
        if (this.alW != 1 || this.alY) {
            return;
        }
        this.alX = false;
    }

    void aF(boolean z) {
        if (this.alW < 1) {
            this.alW = 1;
        }
        if (!z && !this.alY) {
            this.alX = false;
        }
        if (this.alW == 1) {
            if (z && this.alX && !this.alY && this.alN != null && this.YM != null) {
                oL();
            }
            if (!this.alY) {
                this.alX = false;
            }
        }
        this.alW--;
    }

    public void setLayoutFrozen(boolean z) {
        if (z != this.alY) {
            al("Do not setLayoutFrozen in layout or scroll");
            if (!z) {
                this.alY = false;
                if (this.alX && this.alN != null && this.YM != null) {
                    requestLayout();
                }
                this.alX = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.alY = true;
            this.alZ = true;
            ot();
        }
    }

    public void smoothScrollBy(int i2, int i3) {
        a(i2, i3, (Interpolator) null);
    }

    public void a(int i2, int i3, Interpolator interpolator) {
        i iVar = this.alN;
        if (iVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.alY) {
            return;
        }
        if (!iVar.nO()) {
            i2 = 0;
        }
        if (!this.alN.nP()) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        this.amy.a(i2, i3, interpolator);
    }

    public boolean az(int i2, int i3) {
        i iVar = this.alN;
        if (iVar == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.alY) {
            return false;
        }
        boolean zNO = iVar.nO();
        boolean zNP = this.alN.nP();
        if (!zNO || Math.abs(i2) < this.amt) {
            i2 = 0;
        }
        if (!zNP || Math.abs(i3) < this.amt) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return false;
        }
        float f2 = i2;
        float f3 = i3;
        if (!dispatchNestedPreFling(f2, f3)) {
            boolean z = zNO || zNP;
            dispatchNestedFling(f2, f3, z);
            k kVar = this.ams;
            if (kVar != null && kVar.aM(i2, i3)) {
                return true;
            }
            if (z) {
                int i4 = zNO ? 1 : 0;
                if (zNP) {
                    i4 |= 2;
                }
                E(i4, 1);
                int i5 = this.amu;
                int iMax = Math.max(-i5, Math.min(i2, i5));
                int i6 = this.amu;
                this.amy.aP(iMax, Math.max(-i6, Math.min(i3, i6)));
                return true;
            }
        }
        return false;
    }

    public void ot() {
        setScrollState(0);
        ou();
    }

    private void ou() {
        this.amy.stop();
        i iVar = this.alN;
        if (iVar != null) {
            iVar.pm();
        }
    }

    public int getMinFlingVelocity() {
        return this.amt;
    }

    public int getMaxFlingVelocity() {
        return this.amu;
    }

    private void h(float f2, float f3, float f4, float f5) {
        boolean z;
        boolean z2 = true;
        if (f3 < 0.0f) {
            ow();
            android.support.v4.widget.h.a(this.ami, (-f3) / getWidth(), 1.0f - (f4 / getHeight()));
            z = true;
        } else if (f3 > 0.0f) {
            ox();
            android.support.v4.widget.h.a(this.amk, f3 / getWidth(), f4 / getHeight());
            z = true;
        } else {
            z = false;
        }
        if (f5 < 0.0f) {
            oy();
            android.support.v4.widget.h.a(this.amj, (-f5) / getHeight(), f2 / getWidth());
        } else if (f5 > 0.0f) {
            oz();
            android.support.v4.widget.h.a(this.aml, f5 / getHeight(), 1.0f - (f2 / getWidth()));
        } else {
            z2 = z;
        }
        if (!z2 && f3 == 0.0f && f5 == 0.0f) {
            return;
        }
        android.support.v4.view.t.aj(this);
    }

    private void ov() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.ami;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.ami.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.amj;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.amj.isFinished();
        }
        EdgeEffect edgeEffect3 = this.amk;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.amk.isFinished();
        }
        EdgeEffect edgeEffect4 = this.aml;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.aml.isFinished();
        }
        if (zIsFinished) {
            android.support.v4.view.t.aj(this);
        }
    }

    void aA(int i2, int i3) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.ami;
        if (edgeEffect == null || edgeEffect.isFinished() || i2 <= 0) {
            zIsFinished = false;
        } else {
            this.ami.onRelease();
            zIsFinished = this.ami.isFinished();
        }
        EdgeEffect edgeEffect2 = this.amk;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i2 < 0) {
            this.amk.onRelease();
            zIsFinished |= this.amk.isFinished();
        }
        EdgeEffect edgeEffect3 = this.amj;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i3 > 0) {
            this.amj.onRelease();
            zIsFinished |= this.amj.isFinished();
        }
        EdgeEffect edgeEffect4 = this.aml;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i3 < 0) {
            this.aml.onRelease();
            zIsFinished |= this.aml.isFinished();
        }
        if (zIsFinished) {
            android.support.v4.view.t.aj(this);
        }
    }

    void aB(int i2, int i3) {
        if (i2 < 0) {
            ow();
            this.ami.onAbsorb(-i2);
        } else if (i2 > 0) {
            ox();
            this.amk.onAbsorb(i2);
        }
        if (i3 < 0) {
            oy();
            this.amj.onAbsorb(-i3);
        } else if (i3 > 0) {
            oz();
            this.aml.onAbsorb(i3);
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        android.support.v4.view.t.aj(this);
    }

    void ow() {
        if (this.ami != null) {
            return;
        }
        this.ami = this.amh.c(this, 0);
        if (this.alL) {
            this.ami.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            this.ami.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void ox() {
        if (this.amk != null) {
            return;
        }
        this.amk = this.amh.c(this, 2);
        if (this.alL) {
            this.amk.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            this.amk.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void oy() {
        if (this.amj != null) {
            return;
        }
        this.amj = this.amh.c(this, 1);
        if (this.alL) {
            this.amj.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            this.amj.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void oz() {
        if (this.aml != null) {
            return;
        }
        this.aml = this.amh.c(this, 3);
        if (this.alL) {
            this.aml.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            this.aml.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void oA() {
        this.aml = null;
        this.amj = null;
        this.amk = null;
        this.ami = null;
    }

    public void setEdgeEffectFactory(e eVar) {
        android.support.v4.f.l.as(eVar);
        this.amh = eVar;
        oA();
    }

    public e getEdgeEffectFactory() {
        return this.amh;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i2) {
        View viewA;
        boolean z;
        View viewH = this.alN.H(view, i2);
        if (viewH != null) {
            return viewH;
        }
        boolean z2 = (this.YM == null || this.alN == null || oH() || this.alY) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z2 && (i2 == 2 || i2 == 1)) {
            if (this.alN.nP()) {
                int i3 = i2 == 2 ? 130 : 33;
                z = focusFinder.findNextFocus(this, view, i3) == null;
                if (alC) {
                    i2 = i3;
                }
            } else {
                z = false;
            }
            if (!z && this.alN.nO()) {
                int i4 = (this.alN.getLayoutDirection() == 1) ^ (i2 == 2) ? 66 : 17;
                z = focusFinder.findNextFocus(this, view, i4) == null;
                if (alC) {
                    i2 = i4;
                }
            }
            if (z) {
                oq();
                if (bY(view) == null) {
                    return null;
                }
                os();
                this.alN.a(view, i2, this.alG, this.amB);
                aF(false);
            }
            viewA = focusFinder.findNextFocus(this, view, i2);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i2);
            if (viewFindNextFocus == null && z2) {
                oq();
                if (bY(view) == null) {
                    return null;
                }
                os();
                viewA = this.alN.a(view, i2, this.alG, this.amB);
                aF(false);
            } else {
                viewA = viewFindNextFocus;
            }
        }
        if (viewA == null || viewA.hasFocusable()) {
            return b(view, viewA, i2) ? viewA : super.focusSearch(view, i2);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i2);
        }
        e(viewA, null);
        return view;
    }

    private boolean b(View view, View view2, int i2) {
        int i3;
        if (view2 == null || view2 == this || bY(view2) == null) {
            return false;
        }
        if (view == null || bY(view) == null) {
            return true;
        }
        this.lp.set(0, 0, view.getWidth(), view.getHeight());
        this.qw.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.lp);
        offsetDescendantRectToMyCoords(view2, this.qw);
        byte b2 = -1;
        int i4 = this.alN.getLayoutDirection() == 1 ? -1 : 1;
        if ((this.lp.left < this.qw.left || this.lp.right <= this.qw.left) && this.lp.right < this.qw.right) {
            i3 = 1;
        } else {
            i3 = ((this.lp.right > this.qw.right || this.lp.left >= this.qw.right) && this.lp.left > this.qw.left) ? -1 : 0;
        }
        if ((this.lp.top < this.qw.top || this.lp.bottom <= this.qw.top) && this.lp.bottom < this.qw.bottom) {
            b2 = 1;
        } else if ((this.lp.bottom <= this.qw.bottom && this.lp.top < this.qw.bottom) || this.lp.top <= this.qw.top) {
            b2 = 0;
        }
        if (i2 == 17) {
            return i3 < 0;
        }
        if (i2 == 33) {
            return b2 < 0;
        }
        if (i2 == 66) {
            return i3 > 0;
        }
        if (i2 == 130) {
            return b2 > 0;
        }
        switch (i2) {
            case 1:
                return b2 < 0 || (b2 == 0 && i3 * i4 <= 0);
            case 2:
                return b2 > 0 || (b2 == 0 && i3 * i4 >= 0);
            default:
                throw new IllegalArgumentException("Invalid direction: " + i2 + om());
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.alN.a(this, this.amB, view, view2) && view2 != null) {
            e(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    private void e(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.lp.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            if (!layoutParams2.anp) {
                Rect rect = layoutParams2.ajM;
                this.lp.left -= rect.left;
                this.lp.right += rect.right;
                this.lp.top -= rect.top;
                this.lp.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.lp);
            offsetRectIntoDescendantCoords(view, this.lp);
        }
        this.alN.a(this, view, this.lp, !this.alV, view2 == null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.alN.b(this, view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        i iVar = this.alN;
        if (iVar == null || !iVar.a(this, arrayList, i2, i3)) {
            super.addFocusables(arrayList, i2, i3);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i2, Rect rect) {
        if (oH()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i2, rect);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.amf = 0;
        this.alS = true;
        this.alV = this.alV && !isLayoutRequested();
        i iVar = this.alN;
        if (iVar != null) {
            iVar.h(this);
        }
        this.amH = false;
        if (alB) {
            this.amz = ai.ajs.get();
            if (this.amz == null) {
                this.amz = new ai();
                Display displayAJ = android.support.v4.view.t.aJ(this);
                if (isInEditMode() || displayAJ == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = displayAJ.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                this.amz.ajv = (long) (1.0E9f / refreshRate);
                ai.ajs.set(this.amz);
            }
            this.amz.b(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ai aiVar;
        super.onDetachedFromWindow();
        f fVar = this.amm;
        if (fVar != null) {
            fVar.no();
        }
        ot();
        this.alS = false;
        i iVar = this.alN;
        if (iVar != null) {
            iVar.b(this, this.alG);
        }
        this.amN.clear();
        removeCallbacks(this.amO);
        this.alK.onDetach();
        if (!alB || (aiVar = this.amz) == null) {
            return;
        }
        aiVar.c(this);
        this.amz = null;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.alS;
    }

    void al(String str) {
        if (oH()) {
            if (str == null) {
                throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + om());
            }
            throw new IllegalStateException(str);
        }
        if (this.amg > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + om()));
        }
    }

    public void a(l lVar) {
        this.alQ.add(lVar);
    }

    public void b(l lVar) {
        this.alQ.remove(lVar);
        if (this.alR == lVar) {
            this.alR = null;
        }
    }

    private boolean l(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 3 || action == 0) {
            this.alR = null;
        }
        int size = this.alQ.size();
        for (int i2 = 0; i2 < size; i2++) {
            l lVar = this.alQ.get(i2);
            if (lVar.a(this, motionEvent) && action != 3) {
                this.alR = lVar;
                return true;
            }
        }
        return false;
    }

    private boolean m(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        l lVar = this.alR;
        if (lVar != null) {
            if (action == 0) {
                this.alR = null;
            } else {
                lVar.b(this, motionEvent);
                if (action == 3 || action == 1) {
                    this.alR = null;
                }
                return true;
            }
        }
        if (action != 0) {
            int size = this.alQ.size();
            for (int i2 = 0; i2 < size; i2++) {
                l lVar2 = this.alQ.get(i2);
                if (lVar2.a(this, motionEvent)) {
                    this.alR = lVar2;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.alY) {
            return false;
        }
        if (l(motionEvent)) {
            oC();
            return true;
        }
        i iVar = this.alN;
        if (iVar == null) {
            return false;
        }
        boolean zNO = iVar.nO();
        boolean zNP = this.alN.nP();
        if (this.mN == null) {
            this.mN = VelocityTracker.obtain();
        }
        this.mN.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        switch (actionMasked) {
            case 0:
                if (this.alZ) {
                    this.alZ = false;
                }
                this.amn = motionEvent.getPointerId(0);
                int x = (int) (motionEvent.getX() + 0.5f);
                this.amq = x;
                this.amo = x;
                int y = (int) (motionEvent.getY() + 0.5f);
                this.amr = y;
                this.amp = y;
                if (this.sy == 2) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    setScrollState(1);
                }
                int[] iArr = this.amM;
                iArr[1] = 0;
                iArr[0] = 0;
                int i2 = zNO ? 1 : 0;
                if (zNP) {
                    i2 |= 2;
                }
                E(i2, 0);
                break;
            case 1:
                this.mN.clear();
                bR(0);
                break;
            case 2:
                int iFindPointerIndex = motionEvent.findPointerIndex(this.amn);
                if (iFindPointerIndex < 0) {
                    Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.amn + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                if (this.sy != 1) {
                    int i3 = x2 - this.amo;
                    int i4 = y2 - this.amp;
                    if (!zNO || Math.abs(i3) <= this.mTouchSlop) {
                        z = false;
                    } else {
                        this.amq = x2;
                        z = true;
                    }
                    if (zNP && Math.abs(i4) > this.mTouchSlop) {
                        this.amr = y2;
                        z = true;
                    }
                    if (z) {
                        setScrollState(1);
                    }
                }
                break;
                break;
            case 3:
                oC();
                break;
            case 5:
                this.amn = motionEvent.getPointerId(actionIndex);
                int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.amq = x3;
                this.amo = x3;
                int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.amr = y3;
                this.amp = y3;
                break;
            case 6:
                n(motionEvent);
                break;
        }
        return this.sy == 1;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.alQ.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.alQ.get(i2).aB(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00fc  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2 = false;
        if (this.alY || this.alZ) {
            return false;
        }
        if (m(motionEvent)) {
            oC();
            return true;
        }
        i iVar = this.alN;
        if (iVar == null) {
            return false;
        }
        boolean zNO = iVar.nO();
        boolean zNP = this.alN.nP();
        if (this.mN == null) {
            this.mN = VelocityTracker.obtain();
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.amM;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        int[] iArr2 = this.amM;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        switch (actionMasked) {
            case 0:
                this.amn = motionEvent.getPointerId(0);
                int x = (int) (motionEvent.getX() + 0.5f);
                this.amq = x;
                this.amo = x;
                int y = (int) (motionEvent.getY() + 0.5f);
                this.amr = y;
                this.amp = y;
                int i2 = zNO ? 1 : 0;
                if (zNP) {
                    i2 |= 2;
                }
                E(i2, 0);
                break;
            case 1:
                this.mN.addMovement(motionEventObtain);
                this.mN.computeCurrentVelocity(1000, this.amu);
                float f2 = zNO ? -this.mN.getXVelocity(this.amn) : 0.0f;
                float f3 = zNP ? -this.mN.getYVelocity(this.amn) : 0.0f;
                if ((f2 == 0.0f && f3 == 0.0f) || !az((int) f2, (int) f3)) {
                    setScrollState(0);
                }
                oB();
                z2 = true;
                break;
            case 2:
                int iFindPointerIndex = motionEvent.findPointerIndex(this.amn);
                if (iFindPointerIndex < 0) {
                    Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.amn + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int i3 = this.amq - x2;
                int i4 = this.amr - y2;
                if (a(i3, i4, this.RA, this.Rz, 0)) {
                    int[] iArr3 = this.RA;
                    i3 -= iArr3[0];
                    i4 -= iArr3[1];
                    int[] iArr4 = this.Rz;
                    motionEventObtain.offsetLocation(iArr4[0], iArr4[1]);
                    int[] iArr5 = this.amM;
                    int i5 = iArr5[0];
                    int[] iArr6 = this.Rz;
                    iArr5[0] = i5 + iArr6[0];
                    iArr5[1] = iArr5[1] + iArr6[1];
                }
                if (this.sy != 1) {
                    if (zNO) {
                        int iAbs = Math.abs(i3);
                        int i6 = this.mTouchSlop;
                        if (iAbs > i6) {
                            i3 = i3 > 0 ? i3 - i6 : i3 + i6;
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (zNP) {
                        int iAbs2 = Math.abs(i4);
                        int i7 = this.mTouchSlop;
                        if (iAbs2 > i7) {
                            i4 = i4 > 0 ? i4 - i7 : i4 + i7;
                            z = true;
                        }
                    }
                    if (z) {
                        setScrollState(1);
                    }
                }
                if (this.sy == 1) {
                    int[] iArr7 = this.Rz;
                    this.amq = x2 - iArr7[0];
                    this.amr = y2 - iArr7[1];
                    if (a(zNO ? i3 : 0, zNP ? i4 : 0, motionEventObtain)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    if (this.amz != null && (i3 != 0 || i4 != 0)) {
                        this.amz.a(this, i3, i4);
                    }
                }
                break;
                break;
            case 3:
                oC();
                break;
            case 5:
                this.amn = motionEvent.getPointerId(actionIndex);
                int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.amq = x3;
                this.amo = x3;
                int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.amr = y3;
                this.amp = y3;
                break;
            case 6:
                n(motionEvent);
                break;
        }
        if (!z2) {
            this.mN.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    private void oB() {
        VelocityTracker velocityTracker = this.mN;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        bR(0);
        ov();
    }

    private void oC() {
        oB();
        setScrollState(0);
    }

    private void n(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.amn) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.amn = motionEvent.getPointerId(i2);
            int x = (int) (motionEvent.getX(i2) + 0.5f);
            this.amq = x;
            this.amo = x;
            int y = (int) (motionEvent.getY(i2) + 0.5f);
            this.amr = y;
            this.amp = y;
        }
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f2;
        float axisValue;
        if (this.alN != null && !this.alY && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f2 = this.alN.nP() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.alN.nO() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.alN.nP()) {
                    f2 = -axisValue2;
                    axisValue = 0.0f;
                } else if (this.alN.nO()) {
                    axisValue = axisValue2;
                    f2 = 0.0f;
                } else {
                    f2 = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f2 = 0.0f;
                axisValue = 0.0f;
            }
            if (f2 != 0.0f || axisValue != 0.0f) {
                a((int) (axisValue * this.amv), (int) (f2 * this.amw), motionEvent);
            }
        }
        return false;
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        i iVar = this.alN;
        if (iVar == null) {
            aC(i2, i3);
            return;
        }
        boolean z = false;
        if (iVar.nN()) {
            int mode = View.MeasureSpec.getMode(i2);
            int mode2 = View.MeasureSpec.getMode(i3);
            this.alN.b(this.alG, this.amB, i2, i3);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            if (z || this.YM == null) {
                return;
            }
            if (this.amB.anT == 1) {
                oQ();
            }
            this.alN.aJ(i2, i3);
            this.amB.anY = true;
            oR();
            this.alN.aK(i2, i3);
            if (this.alN.nU()) {
                this.alN.aJ(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.amB.anY = true;
                oR();
                this.alN.aK(i2, i3);
                return;
            }
            return;
        }
        if (this.alT) {
            this.alN.b(this.alG, this.amB, i2, i3);
            return;
        }
        if (this.amb) {
            os();
            oD();
            oK();
            oE();
            if (this.amB.aoa) {
                this.amB.anW = true;
            } else {
                this.alI.mI();
                this.amB.anW = false;
            }
            this.amb = false;
            aF(false);
        } else if (this.amB.aoa) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        a aVar = this.YM;
        if (aVar != null) {
            this.amB.anU = aVar.getItemCount();
        } else {
            this.amB.anU = 0;
        }
        os();
        this.alN.b(this.alG, this.amB, i2, i3);
        aF(false);
        this.amB.anW = false;
    }

    void aC(int i2, int i3) {
        setMeasuredDimension(i.p(i2, getPaddingLeft() + getPaddingRight(), android.support.v4.view.t.ap(this)), i.p(i3, getPaddingTop() + getPaddingBottom(), android.support.v4.view.t.aq(this)));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 == i4 && i3 == i5) {
            return;
        }
        oA();
    }

    public void setItemAnimator(f fVar) {
        f fVar2 = this.amm;
        if (fVar2 != null) {
            fVar2.no();
            this.amm.a(null);
        }
        this.amm = fVar;
        f fVar3 = this.amm;
        if (fVar3 != null) {
            fVar3.a(this.amG);
        }
    }

    void oD() {
        this.amf++;
    }

    void oE() {
        aG(true);
    }

    void aG(boolean z) {
        this.amf--;
        if (this.amf < 1) {
            this.amf = 0;
            if (z) {
                oG();
                oZ();
            }
        }
    }

    boolean oF() {
        AccessibilityManager accessibilityManager = this.mh;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    private void oG() {
        int i2 = this.ama;
        this.ama = 0;
        if (i2 == 0 || !oF()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        android.support.v4.view.a.a.a(accessibilityEventObtain, i2);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    public boolean oH() {
        return this.amf > 0;
    }

    boolean c(AccessibilityEvent accessibilityEvent) {
        if (!oH()) {
            return false;
        }
        int iB = accessibilityEvent != null ? android.support.v4.view.a.a.b(accessibilityEvent) : 0;
        if (iB == 0) {
            iB = 0;
        }
        this.ama = iB | this.ama;
        return true;
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (c(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public f getItemAnimator() {
        return this.amm;
    }

    void oI() {
        if (this.amH || !this.alS) {
            return;
        }
        android.support.v4.view.t.postOnAnimation(this, this.amO);
        this.amH = true;
    }

    private boolean oJ() {
        return this.amm != null && this.alN.nJ();
    }

    private void oK() {
        if (this.amd) {
            this.alI.reset();
            if (this.ame) {
                this.alN.d(this);
            }
        }
        if (oJ()) {
            this.alI.mF();
        } else {
            this.alI.mI();
        }
        boolean z = false;
        boolean z2 = this.amE || this.amF;
        this.amB.anZ = this.alV && this.amm != null && (this.amd || z2 || this.alN.and) && (!this.amd || this.YM.hasStableIds());
        s sVar = this.amB;
        if (sVar.anZ && z2 && !this.amd && oJ()) {
            z = true;
        }
        sVar.aoa = z;
    }

    void oL() {
        if (this.YM == null) {
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.alN == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        s sVar = this.amB;
        sVar.anY = false;
        if (sVar.anT == 1) {
            oQ();
            this.alN.k(this);
            oR();
        } else if (this.alI.mJ() || this.alN.getWidth() != getWidth() || this.alN.getHeight() != getHeight()) {
            this.alN.k(this);
            oR();
        } else {
            this.alN.k(this);
        }
        oS();
    }

    private void oM() {
        int adapterPosition;
        View focusedChild = (this.amx && hasFocus() && this.YM != null) ? getFocusedChild() : null;
        v vVarBZ = focusedChild != null ? bZ(focusedChild) : null;
        if (vVarBZ == null) {
            oN();
            return;
        }
        this.amB.aoc = this.YM.hasStableIds() ? vVarBZ.getItemId() : -1L;
        s sVar = this.amB;
        if (this.amd) {
            adapterPosition = -1;
        } else {
            adapterPosition = vVarBZ.isRemoved() ? vVarBZ.mOldPosition : vVarBZ.getAdapterPosition();
        }
        sVar.aob = adapterPosition;
        this.amB.aod = bX(vVarBZ.itemView);
    }

    private void oN() {
        s sVar = this.amB;
        sVar.aoc = -1L;
        sVar.aob = -1;
        sVar.aod = -1;
    }

    private View oO() {
        v vVarDY;
        int i2 = this.amB.aob != -1 ? this.amB.aob : 0;
        int itemCount = this.amB.getItemCount();
        for (int i3 = i2; i3 < itemCount; i3++) {
            v vVarDY2 = dY(i3);
            if (vVarDY2 == null) {
                break;
            }
            if (vVarDY2.itemView.hasFocusable()) {
                return vVarDY2.itemView;
            }
        }
        int iMin = Math.min(itemCount, i2);
        do {
            iMin--;
            if (iMin < 0 || (vVarDY = dY(iMin)) == null) {
                return null;
            }
        } while (!vVarDY.itemView.hasFocusable());
        return vVarDY.itemView;
    }

    private void oP() {
        View viewFindViewById;
        if (!this.amx || this.YM == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (alD && (focusedChild.getParent() == null || !focusedChild.hasFocus())) {
                if (this.alJ.getChildCount() == 0) {
                    requestFocus();
                    return;
                }
            } else if (!this.alJ.bF(focusedChild)) {
                return;
            }
        }
        View viewOO = null;
        v vVarR = (this.amB.aoc == -1 || !this.YM.hasStableIds()) ? null : r(this.amB.aoc);
        if (vVarR == null || this.alJ.bF(vVarR.itemView) || !vVarR.itemView.hasFocusable()) {
            if (this.alJ.getChildCount() > 0) {
                viewOO = oO();
            }
        } else {
            viewOO = vVarR.itemView;
        }
        if (viewOO != null) {
            if (this.amB.aod == -1 || (viewFindViewById = viewOO.findViewById(this.amB.aod)) == null || !viewFindViewById.isFocusable()) {
                viewFindViewById = viewOO;
            }
            viewFindViewById.requestFocus();
        }
    }

    private int bX(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    final void m(s sVar) {
        if (getScrollState() != 2) {
            sVar.aoe = 0;
            sVar.aof = 0;
        } else {
            OverScroller overScroller = this.amy.qq;
            sVar.aoe = overScroller.getFinalX() - overScroller.getCurrX();
            sVar.aof = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    private void oQ() {
        this.amB.en(1);
        m(this.amB);
        this.amB.anY = false;
        os();
        this.alK.clear();
        oD();
        oK();
        oM();
        s sVar = this.amB;
        sVar.anX = sVar.anZ && this.amF;
        this.amF = false;
        this.amE = false;
        s sVar2 = this.amB;
        sVar2.anW = sVar2.aoa;
        this.amB.anU = this.YM.getItemCount();
        k(this.amK);
        if (this.amB.anZ) {
            int childCount = this.alJ.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                v vVarCa = ca(this.alJ.getChildAt(i2));
                if (!vVarCa.shouldIgnore() && (!vVarCa.isInvalid() || this.YM.hasStableIds())) {
                    this.alK.b(vVarCa, this.amm.a(this.amB, vVarCa, f.m(vVarCa), vVarCa.getUnmodifiedPayloads()));
                    if (this.amB.anX && vVarCa.isUpdated() && !vVarCa.isRemoved() && !vVarCa.shouldIgnore() && !vVarCa.isInvalid()) {
                        this.alK.a(h(vVarCa), vVarCa);
                    }
                }
            }
        }
        if (this.amB.aoa) {
            oU();
            boolean z = this.amB.anV;
            s sVar3 = this.amB;
            sVar3.anV = false;
            this.alN.c(this.alG, sVar3);
            this.amB.anV = z;
            for (int i3 = 0; i3 < this.alJ.getChildCount(); i3++) {
                v vVarCa2 = ca(this.alJ.getChildAt(i3));
                if (!vVarCa2.shouldIgnore() && !this.alK.M(vVarCa2)) {
                    int iM = f.m(vVarCa2);
                    boolean zHasAnyOfTheFlags = vVarCa2.hasAnyOfTheFlags(8192);
                    if (!zHasAnyOfTheFlags) {
                        iM |= Message.MESSAGE_BASE;
                    }
                    f.c cVarA = this.amm.a(this.amB, vVarCa2, iM, vVarCa2.getUnmodifiedPayloads());
                    if (zHasAnyOfTheFlags) {
                        a(vVarCa2, cVarA);
                    } else {
                        this.alK.c(vVarCa2, cVarA);
                    }
                }
            }
            oV();
        } else {
            oV();
        }
        oE();
        aF(false);
        this.amB.anT = 2;
    }

    private void oR() {
        os();
        oD();
        this.amB.en(6);
        this.alI.mI();
        this.amB.anU = this.YM.getItemCount();
        s sVar = this.amB;
        sVar.anS = 0;
        sVar.anW = false;
        this.alN.c(this.alG, sVar);
        s sVar2 = this.amB;
        sVar2.anV = false;
        this.alH = null;
        sVar2.anZ = sVar2.anZ && this.amm != null;
        this.amB.anT = 4;
        oE();
        aF(false);
    }

    private void oS() {
        this.amB.en(4);
        os();
        oD();
        s sVar = this.amB;
        sVar.anT = 1;
        if (sVar.anZ) {
            for (int childCount = this.alJ.getChildCount() - 1; childCount >= 0; childCount--) {
                v vVarCa = ca(this.alJ.getChildAt(childCount));
                if (!vVarCa.shouldIgnore()) {
                    long jH = h(vVarCa);
                    f.c cVarA = this.amm.a(this.amB, vVarCa);
                    v vVarS = this.alK.s(jH);
                    if (vVarS != null && !vVarS.shouldIgnore()) {
                        boolean zJ = this.alK.J(vVarS);
                        boolean zJ2 = this.alK.J(vVarCa);
                        if (zJ && vVarS == vVarCa) {
                            this.alK.d(vVarCa, cVarA);
                        } else {
                            f.c cVarK = this.alK.K(vVarS);
                            this.alK.d(vVarCa, cVarA);
                            f.c cVarL = this.alK.L(vVarCa);
                            if (cVarK == null) {
                                a(jH, vVarCa, vVarS);
                            } else {
                                a(vVarS, vVarCa, cVarK, cVarL, zJ, zJ2);
                            }
                        }
                    } else {
                        this.alK.d(vVarCa, cVarA);
                    }
                }
            }
            this.alK.a(this.amQ);
        }
        this.alN.c(this.alG);
        s sVar2 = this.amB;
        sVar2.anR = sVar2.anU;
        this.amd = false;
        this.ame = false;
        s sVar3 = this.amB;
        sVar3.anZ = false;
        sVar3.aoa = false;
        this.alN.and = false;
        if (this.alG.any != null) {
            this.alG.any.clear();
        }
        if (this.alN.ani) {
            i iVar = this.alN;
            iVar.anh = 0;
            iVar.ani = false;
            this.alG.pv();
        }
        this.alN.a(this.amB);
        oE();
        aF(false);
        this.alK.clear();
        int[] iArr = this.amK;
        if (aD(iArr[0], iArr[1])) {
            aH(0, 0);
        }
        oP();
        oN();
    }

    private void a(long j2, v vVar, v vVar2) {
        int childCount = this.alJ.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            v vVarCa = ca(this.alJ.getChildAt(i2));
            if (vVarCa != vVar && h(vVarCa) == j2) {
                a aVar = this.YM;
                if (aVar != null && aVar.hasStableIds()) {
                    throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + vVarCa + " \n View Holder 2:" + vVar + om());
                }
                throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + vVarCa + " \n View Holder 2:" + vVar + om());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + vVar2 + " cannot be found but it is necessary for " + vVar + om());
    }

    void a(v vVar, f.c cVar) {
        vVar.setFlags(0, 8192);
        if (this.amB.anX && vVar.isUpdated() && !vVar.isRemoved() && !vVar.shouldIgnore()) {
            this.alK.a(h(vVar), vVar);
        }
        this.alK.b(vVar, cVar);
    }

    private void k(int[] iArr) {
        int childCount = this.alJ.getChildCount();
        if (childCount == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i2 = Integer.MAX_VALUE;
        int i3 = Integer.MIN_VALUE;
        for (int i4 = 0; i4 < childCount; i4++) {
            v vVarCa = ca(this.alJ.getChildAt(i4));
            if (!vVarCa.shouldIgnore()) {
                int layoutPosition = vVarCa.getLayoutPosition();
                if (layoutPosition < i2) {
                    i2 = layoutPosition;
                }
                if (layoutPosition > i3) {
                    i3 = layoutPosition;
                }
            }
        }
        iArr[0] = i2;
        iArr[1] = i3;
    }

    private boolean aD(int i2, int i3) {
        k(this.amK);
        int[] iArr = this.amK;
        return (iArr[0] == i2 && iArr[1] == i3) ? false : true;
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z) {
        v vVarCa = ca(view);
        if (vVarCa != null) {
            if (vVarCa.isTmpDetached()) {
                vVarCa.clearTmpDetachFlag();
            } else if (!vVarCa.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + vVarCa + om());
            }
        }
        view.clearAnimation();
        ch(view);
        super.removeDetachedView(view, z);
    }

    long h(v vVar) {
        return this.YM.hasStableIds() ? vVar.getItemId() : vVar.mPosition;
    }

    void a(v vVar, f.c cVar, f.c cVar2) {
        vVar.setIsRecyclable(false);
        if (this.amm.g(vVar, cVar, cVar2)) {
            oI();
        }
    }

    void b(v vVar, f.c cVar, f.c cVar2) {
        g(vVar);
        vVar.setIsRecyclable(false);
        if (this.amm.f(vVar, cVar, cVar2)) {
            oI();
        }
    }

    private void a(v vVar, v vVar2, f.c cVar, f.c cVar2, boolean z, boolean z2) {
        vVar.setIsRecyclable(false);
        if (z) {
            g(vVar);
        }
        if (vVar != vVar2) {
            if (z2) {
                g(vVar2);
            }
            vVar.mShadowedHolder = vVar2;
            g(vVar);
            this.alG.v(vVar);
            vVar2.setIsRecyclable(false);
            vVar2.mShadowingHolder = vVar;
        }
        if (this.amm.a(vVar, vVar2, cVar, cVar2)) {
            oI();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        android.support.v4.os.b.beginSection("RV OnLayout");
        oL();
        android.support.v4.os.b.endSection();
        this.alV = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.alW == 0 && !this.alY) {
            super.requestLayout();
        } else {
            this.alX = true;
        }
    }

    void oT() {
        int iNh = this.alJ.nh();
        for (int i2 = 0; i2 < iNh; i2++) {
            ((LayoutParams) this.alJ.dG(i2).getLayoutParams()).anp = true;
        }
        this.alG.oT();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        boolean z2;
        super.draw(canvas);
        int size = this.alP.size();
        boolean z3 = false;
        for (int i2 = 0; i2 < size; i2++) {
            this.alP.get(i2).b(canvas, this, this.amB);
        }
        EdgeEffect edgeEffect = this.ami;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.alL ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.ami;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.amj;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.alL) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.amj;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.amk;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.alL ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.amk;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.aml;
        if (edgeEffect7 == null || edgeEffect7.isFinished()) {
            z2 = z;
        } else {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.alL) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.aml;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z3 = true;
            }
            z2 = z3 | z;
            canvas.restoreToCount(iSave4);
        }
        if (!z2 && this.amm != null && this.alP.size() > 0 && this.amm.isRunning()) {
            z2 = true;
        }
        if (z2) {
            android.support.v4.view.t.aj(this);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.alP.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.alP.get(i2).a(canvas, this, this.amB);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && this.alN.a((LayoutParams) layoutParams);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        i iVar = this.alN;
        if (iVar == null) {
            throw new IllegalStateException("RecyclerView has no LayoutManager" + om());
        }
        return iVar.nG();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        i iVar = this.alN;
        if (iVar == null) {
            throw new IllegalStateException("RecyclerView has no LayoutManager" + om());
        }
        return iVar.q(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        i iVar = this.alN;
        if (iVar == null) {
            throw new IllegalStateException("RecyclerView has no LayoutManager" + om());
        }
        return iVar.f(layoutParams);
    }

    void oU() {
        int iNh = this.alJ.nh();
        for (int i2 = 0; i2 < iNh; i2++) {
            v vVarCa = ca(this.alJ.dG(i2));
            if (!vVarCa.shouldIgnore()) {
                vVarCa.saveOldPosition();
            }
        }
    }

    void oV() {
        int iNh = this.alJ.nh();
        for (int i2 = 0; i2 < iNh; i2++) {
            v vVarCa = ca(this.alJ.dG(i2));
            if (!vVarCa.shouldIgnore()) {
                vVarCa.clearOldPosition();
            }
        }
        this.alG.oV();
    }

    void aE(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int iNh = this.alJ.nh();
        if (i2 < i3) {
            i5 = i2;
            i4 = i3;
            i6 = -1;
        } else {
            i4 = i2;
            i5 = i3;
            i6 = 1;
        }
        for (int i7 = 0; i7 < iNh; i7++) {
            v vVarCa = ca(this.alJ.dG(i7));
            if (vVarCa != null && vVarCa.mPosition >= i5 && vVarCa.mPosition <= i4) {
                if (vVarCa.mPosition == i2) {
                    vVarCa.offsetPosition(i3 - i2, false);
                } else {
                    vVarCa.offsetPosition(i6, false);
                }
                this.amB.anV = true;
            }
        }
        this.alG.aE(i2, i3);
        requestLayout();
    }

    void aF(int i2, int i3) {
        int iNh = this.alJ.nh();
        for (int i4 = 0; i4 < iNh; i4++) {
            v vVarCa = ca(this.alJ.dG(i4));
            if (vVarCa != null && !vVarCa.shouldIgnore() && vVarCa.mPosition >= i2) {
                vVarCa.offsetPosition(i3, false);
                this.amB.anV = true;
            }
        }
        this.alG.aF(i2, i3);
        requestLayout();
    }

    void d(int i2, int i3, boolean z) {
        int i4 = i2 + i3;
        int iNh = this.alJ.nh();
        for (int i5 = 0; i5 < iNh; i5++) {
            v vVarCa = ca(this.alJ.dG(i5));
            if (vVarCa != null && !vVarCa.shouldIgnore()) {
                if (vVarCa.mPosition >= i4) {
                    vVarCa.offsetPosition(-i3, z);
                    this.amB.anV = true;
                } else if (vVarCa.mPosition >= i2) {
                    vVarCa.flagRemovedAndOffsetPosition(i2 - 1, -i3, z);
                    this.amB.anV = true;
                }
            }
        }
        this.alG.d(i2, i3, z);
        requestLayout();
    }

    void d(int i2, int i3, Object obj) {
        int iNh = this.alJ.nh();
        int i4 = i2 + i3;
        for (int i5 = 0; i5 < iNh; i5++) {
            View viewDG = this.alJ.dG(i5);
            v vVarCa = ca(viewDG);
            if (vVarCa != null && !vVarCa.shouldIgnore() && vVarCa.mPosition >= i2 && vVarCa.mPosition < i4) {
                vVarCa.addFlags(2);
                vVarCa.addChangePayload(obj);
                ((LayoutParams) viewDG.getLayoutParams()).anp = true;
            }
        }
        this.alG.aN(i2, i3);
    }

    boolean i(v vVar) {
        f fVar = this.amm;
        return fVar == null || fVar.a(vVar, vVar.getUnmodifiedPayloads());
    }

    void aH(boolean z) {
        this.ame = z | this.ame;
        this.amd = true;
        oW();
    }

    void oW() {
        int iNh = this.alJ.nh();
        for (int i2 = 0; i2 < iNh; i2++) {
            v vVarCa = ca(this.alJ.dG(i2));
            if (vVarCa != null && !vVarCa.shouldIgnore()) {
                vVarCa.addFlags(6);
            }
        }
        oT();
        this.alG.oW();
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.amx;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.amx = z;
    }

    public v bJ(View view) {
        ViewParent parent = view.getParent();
        if (parent != null && parent != this) {
            throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
        }
        return ca(view);
    }

    public View bY(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public v bZ(View view) {
        View viewBY = bY(view);
        if (viewBY == null) {
            return null;
        }
        return bJ(viewBY);
    }

    static v ca(View view) {
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).ano;
    }

    public int cb(View view) {
        v vVarCa = ca(view);
        if (vVarCa != null) {
            return vVarCa.getAdapterPosition();
        }
        return -1;
    }

    public int cc(View view) {
        v vVarCa = ca(view);
        if (vVarCa != null) {
            return vVarCa.getLayoutPosition();
        }
        return -1;
    }

    public v dY(int i2) {
        v vVar = null;
        if (this.amd) {
            return null;
        }
        int iNh = this.alJ.nh();
        for (int i3 = 0; i3 < iNh; i3++) {
            v vVarCa = ca(this.alJ.dG(i3));
            if (vVarCa != null && !vVarCa.isRemoved() && k(vVarCa) == i2) {
                if (!this.alJ.bF(vVarCa.itemView)) {
                    return vVarCa;
                }
                vVar = vVarCa;
            }
        }
        return vVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[SYNTHETIC] */
    v r(int i2, boolean z) {
        int iNh = this.alJ.nh();
        v vVar = null;
        for (int i3 = 0; i3 < iNh; i3++) {
            v vVarCa = ca(this.alJ.dG(i3));
            if (vVarCa != null && !vVarCa.isRemoved()) {
                if (z) {
                    if (vVarCa.mPosition != i2) {
                        continue;
                    } else {
                        if (this.alJ.bF(vVarCa.itemView)) {
                            return vVarCa;
                        }
                        vVar = vVarCa;
                    }
                } else if (vVarCa.getLayoutPosition() != i2) {
                    continue;
                } else {
                    if (this.alJ.bF(vVarCa.itemView)) {
                        return vVarCa;
                    }
                    vVar = vVarCa;
                }
            }
        }
        return vVar;
    }

    public v r(long j2) {
        a aVar = this.YM;
        v vVar = null;
        if (aVar == null || !aVar.hasStableIds()) {
            return null;
        }
        int iNh = this.alJ.nh();
        for (int i2 = 0; i2 < iNh; i2++) {
            v vVarCa = ca(this.alJ.dG(i2));
            if (vVarCa != null && !vVarCa.isRemoved() && vVarCa.getItemId() == j2) {
                if (!this.alJ.bF(vVarCa.itemView)) {
                    return vVarCa;
                }
                vVar = vVarCa;
            }
        }
        return vVar;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j2) {
        return super.drawChild(canvas, view, j2);
    }

    public void dZ(int i2) {
        int childCount = this.alJ.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            this.alJ.getChildAt(i3).offsetTopAndBottom(i2);
        }
    }

    public void ea(int i2) {
        int childCount = this.alJ.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            this.alJ.getChildAt(i3).offsetLeftAndRight(i2);
        }
    }

    public void g(View view, Rect rect) {
        h(view, rect);
    }

    static void h(View view, Rect rect) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect2 = layoutParams.ajM;
        rect.set((view.getLeft() - rect2.left) - layoutParams.leftMargin, (view.getTop() - rect2.top) - layoutParams.topMargin, view.getRight() + rect2.right + layoutParams.rightMargin, view.getBottom() + rect2.bottom + layoutParams.bottomMargin);
    }

    Rect cf(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (!layoutParams.anp) {
            return layoutParams.ajM;
        }
        if (this.amB.pE() && (layoutParams.pt() || layoutParams.pr())) {
            return layoutParams.ajM;
        }
        Rect rect = layoutParams.ajM;
        rect.set(0, 0, 0, 0);
        int size = this.alP.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.lp.set(0, 0, 0, 0);
            this.alP.get(i2).a(this.lp, view, this, this.amB);
            rect.left += this.lp.left;
            rect.top += this.lp.top;
            rect.right += this.lp.right;
            rect.bottom += this.lp.bottom;
        }
        layoutParams.anp = false;
        return rect;
    }

    void aH(int i2, int i3) {
        this.amg++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX, scrollY);
        aG(i2, i3);
        m mVar = this.amC;
        if (mVar != null) {
            mVar.onScrolled(this, i2, i3);
        }
        List<m> list = this.amD;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.amD.get(size).onScrolled(this, i2, i3);
            }
        }
        this.amg--;
    }

    void bZ(int i2) {
        i iVar = this.alN;
        if (iVar != null) {
            iVar.eb(i2);
        }
        eb(i2);
        m mVar = this.amC;
        if (mVar != null) {
            mVar.onScrollStateChanged(this, i2);
        }
        List<m> list = this.amD;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.amD.get(size).onScrollStateChanged(this, i2);
            }
        }
    }

    public boolean oX() {
        return !this.alV || this.amd || this.alI.mH();
    }

    class u implements Runnable {
        private int aog;
        private int aoh;
        private OverScroller qq;
        Interpolator mInterpolator = RecyclerView.amP;
        private boolean aoi = false;
        private boolean aoj = false;

        u() {
            this.qq = new OverScroller(RecyclerView.this.getContext(), RecyclerView.amP);
        }

        @Override // java.lang.Runnable
        public void run() {
            int iA;
            int i;
            int iB;
            int i2;
            int i3;
            if (RecyclerView.this.alN == null) {
                stop();
                return;
            }
            pI();
            RecyclerView.this.oq();
            OverScroller overScroller = this.qq;
            r rVar = RecyclerView.this.alN.anc;
            if (overScroller.computeScrollOffset()) {
                int[] iArr = RecyclerView.this.RA;
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i4 = currX - this.aog;
                int i5 = currY - this.aoh;
                this.aog = currX;
                this.aoh = currY;
                if (RecyclerView.this.a(i4, i5, iArr, (int[]) null, 1)) {
                    i4 -= iArr[0];
                    i5 -= iArr[1];
                }
                if (RecyclerView.this.YM != null) {
                    RecyclerView.this.os();
                    RecyclerView.this.oD();
                    android.support.v4.os.b.beginSection("RV Scroll");
                    RecyclerView recyclerView = RecyclerView.this;
                    recyclerView.m(recyclerView.amB);
                    if (i4 != 0) {
                        iA = RecyclerView.this.alN.a(i4, RecyclerView.this.alG, RecyclerView.this.amB);
                        i = i4 - iA;
                    } else {
                        iA = 0;
                        i = 0;
                    }
                    if (i5 != 0) {
                        iB = RecyclerView.this.alN.b(i5, RecyclerView.this.alG, RecyclerView.this.amB);
                        i2 = i5 - iB;
                    } else {
                        iB = 0;
                        i2 = 0;
                    }
                    android.support.v4.os.b.endSection();
                    RecyclerView.this.oY();
                    RecyclerView.this.oE();
                    RecyclerView.this.aF(false);
                    if (rVar != null && !rVar.pB() && rVar.isRunning()) {
                        int itemCount = RecyclerView.this.amB.getItemCount();
                        if (itemCount == 0) {
                            rVar.stop();
                        } else if (rVar.pC() >= itemCount) {
                            rVar.em(itemCount - 1);
                            rVar.aO(i4 - i, i5 - i2);
                        } else {
                            rVar.aO(i4 - i, i5 - i2);
                        }
                    }
                } else {
                    iA = 0;
                    i = 0;
                    iB = 0;
                    i2 = 0;
                }
                if (!RecyclerView.this.alP.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.aA(i4, i5);
                }
                if (!RecyclerView.this.a(iA, iB, i, i2, (int[]) null, 1) && (i != 0 || i2 != 0)) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i == currX) {
                        i3 = 0;
                    } else if (i < 0) {
                        i3 = -currVelocity;
                    } else {
                        i3 = i > 0 ? currVelocity : 0;
                    }
                    if (i2 == currY) {
                        currVelocity = 0;
                    } else if (i2 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i2 <= 0) {
                        currVelocity = 0;
                    }
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        RecyclerView.this.aB(i3, currVelocity);
                    }
                    if ((i3 != 0 || i == currX || overScroller.getFinalX() == 0) && (currVelocity != 0 || i2 == currY || overScroller.getFinalY() == 0)) {
                        overScroller.abortAnimation();
                    }
                }
                if (iA != 0 || iB != 0) {
                    RecyclerView.this.aH(iA, iB);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z = (i4 == 0 && i5 == 0) || (i4 != 0 && RecyclerView.this.alN.nO() && iA == i4) || (i5 != 0 && RecyclerView.this.alN.nP() && iB == i5);
                if (overScroller.isFinished() || (!z && !RecyclerView.this.bQ(1))) {
                    RecyclerView.this.setScrollState(0);
                    if (RecyclerView.alB) {
                        RecyclerView.this.amA.nD();
                    }
                    RecyclerView.this.bR(1);
                } else {
                    pK();
                    if (RecyclerView.this.amz != null) {
                        RecyclerView.this.amz.a(RecyclerView.this, i4, i5);
                    }
                }
            }
            if (rVar != null) {
                if (rVar.pB()) {
                    rVar.aO(0, 0);
                }
                if (!this.aoj) {
                    rVar.stop();
                }
            }
            pJ();
        }

        private void pI() {
            this.aoj = false;
            this.aoi = true;
        }

        private void pJ() {
            this.aoi = false;
            if (this.aoj) {
                pK();
            }
        }

        void pK() {
            if (this.aoi) {
                this.aoj = true;
            } else {
                RecyclerView.this.removeCallbacks(this);
                android.support.v4.view.t.postOnAnimation(RecyclerView.this, this);
            }
        }

        public void aP(int i, int i2) {
            RecyclerView.this.setScrollState(2);
            this.aoh = 0;
            this.aog = 0;
            this.qq.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            pK();
        }

        public void smoothScrollBy(int i, int i2) {
            o(i, i2, 0, 0);
        }

        public void o(int i, int i2, int i3, int i4) {
            r(i, i2, p(i, i2, i3, i4));
        }

        private float y(float f) {
            return (float) Math.sin((f - 0.5f) * 0.47123894f);
        }

        private int p(int i, int i2, int i3, int i4) {
            int iRound;
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z = iAbs > iAbs2;
            int iSqrt = (int) Math.sqrt((i3 * i3) + (i4 * i4));
            int iSqrt2 = (int) Math.sqrt((i * i) + (i2 * i2));
            int width = z ? RecyclerView.this.getWidth() : RecyclerView.this.getHeight();
            int i5 = width / 2;
            float f = width;
            float f2 = i5;
            float fY = f2 + (y(Math.min(1.0f, (iSqrt2 * 1.0f) / f)) * f2);
            if (iSqrt > 0) {
                iRound = Math.round(Math.abs(fY / iSqrt) * 1000.0f) * 4;
            } else {
                if (!z) {
                    iAbs = iAbs2;
                }
                iRound = (int) (((iAbs / f) + 1.0f) * 300.0f);
            }
            return Math.min(iRound, 2000);
        }

        public void r(int i, int i2, int i3) {
            a(i, i2, i3, RecyclerView.amP);
        }

        public void a(int i, int i2, Interpolator interpolator) {
            int iP = p(i, i2, 0, 0);
            if (interpolator == null) {
                interpolator = RecyclerView.amP;
            }
            a(i, i2, iP, interpolator);
        }

        public void a(int i, int i2, int i3, Interpolator interpolator) {
            if (this.mInterpolator != interpolator) {
                this.mInterpolator = interpolator;
                this.qq = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            RecyclerView.this.setScrollState(2);
            this.aoh = 0;
            this.aog = 0;
            this.qq.startScroll(0, 0, i, i2, i3);
            if (Build.VERSION.SDK_INT < 23) {
                this.qq.computeScrollOffset();
            }
            pK();
        }

        public void stop() {
            RecyclerView.this.removeCallbacks(this);
            this.qq.abortAnimation();
        }
    }

    void oY() {
        int childCount = this.alJ.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.alJ.getChildAt(i2);
            v vVarBJ = bJ(childAt);
            if (vVarBJ != null && vVarBJ.mShadowingHolder != null) {
                View view = vVarBJ.mShadowingHolder.itemView;
                int left = childAt.getLeft();
                int top = childAt.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    private class q extends c {
        q() {
        }

        @Override // android.support.v7.widget.RecyclerView.c
        public void onChanged() {
            RecyclerView.this.al(null);
            RecyclerView.this.amB.anV = true;
            RecyclerView.this.aH(true);
            if (RecyclerView.this.alI.mH()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // android.support.v7.widget.RecyclerView.c
        public void onItemRangeChanged(int i, int i2, Object obj) {
            RecyclerView.this.al(null);
            if (RecyclerView.this.alI.b(i, i2, obj)) {
                pA();
            }
        }

        @Override // android.support.v7.widget.RecyclerView.c
        public void onItemRangeInserted(int i, int i2) {
            RecyclerView.this.al(null);
            if (RecyclerView.this.alI.ad(i, i2)) {
                pA();
            }
        }

        @Override // android.support.v7.widget.RecyclerView.c
        public void onItemRangeRemoved(int i, int i2) {
            RecyclerView.this.al(null);
            if (RecyclerView.this.alI.ae(i, i2)) {
                pA();
            }
        }

        @Override // android.support.v7.widget.RecyclerView.c
        public void onItemRangeMoved(int i, int i2, int i3) {
            RecyclerView.this.al(null);
            if (RecyclerView.this.alI.o(i, i2, i3)) {
                pA();
            }
        }

        void pA() {
            if (RecyclerView.alA && RecyclerView.this.alT && RecyclerView.this.alS) {
                RecyclerView recyclerView = RecyclerView.this;
                android.support.v4.view.t.postOnAnimation(recyclerView, recyclerView.alM);
            } else {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.amb = true;
                recyclerView2.requestLayout();
            }
        }
    }

    public static class e {
        protected EdgeEffect c(RecyclerView recyclerView, int i) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    public static class n {
        SparseArray<a> anr = new SparseArray<>();
        private int ans = 0;

        static class a {
            final ArrayList<v> ant = new ArrayList<>();
            int anu = 5;
            long anv = 0;
            long anw = 0;

            a() {
            }
        }

        public void clear() {
            for (int i = 0; i < this.anr.size(); i++) {
                this.anr.valueAt(i).ant.clear();
            }
        }

        public v ed(int i) {
            a aVar = this.anr.get(i);
            if (aVar == null || aVar.ant.isEmpty()) {
                return null;
            }
            ArrayList<v> arrayList = aVar.ant;
            return arrayList.remove(arrayList.size() - 1);
        }

        public void q(v vVar) {
            int itemViewType = vVar.getItemViewType();
            ArrayList<v> arrayList = ee(itemViewType).ant;
            if (this.anr.get(itemViewType).anu <= arrayList.size()) {
                return;
            }
            vVar.resetInternal();
            arrayList.add(vVar);
        }

        long b(long j, long j2) {
            return j == 0 ? j2 : ((j / 4) * 3) + (j2 / 4);
        }

        void e(int i, long j) {
            a aVarEe = ee(i);
            aVarEe.anv = b(aVarEe.anv, j);
        }

        void f(int i, long j) {
            a aVarEe = ee(i);
            aVarEe.anw = b(aVarEe.anw, j);
        }

        boolean a(int i, long j, long j2) {
            long j3 = ee(i).anv;
            return j3 == 0 || j + j3 < j2;
        }

        boolean b(int i, long j, long j2) {
            long j3 = ee(i).anw;
            return j3 == 0 || j + j3 < j2;
        }

        void b(a aVar) {
            this.ans++;
        }

        void detach() {
            this.ans--;
        }

        void a(a aVar, a aVar2, boolean z) {
            if (aVar != null) {
                detach();
            }
            if (!z && this.ans == 0) {
                clear();
            }
            if (aVar2 != null) {
                b(aVar2);
            }
        }

        private a ee(int i) {
            a aVar = this.anr.get(i);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.anr.put(i, aVar2);
            return aVar2;
        }
    }

    static RecyclerView cg(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            RecyclerView recyclerViewCg = cg(viewGroup.getChildAt(i2));
            if (recyclerViewCg != null) {
                return recyclerViewCg;
            }
        }
        return null;
    }

    static void j(v vVar) {
        if (vVar.mNestedRecyclerView != null) {
            RecyclerView recyclerView = vVar.mNestedRecyclerView.get();
            while (recyclerView != null) {
                if (recyclerView == vVar.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            vVar.mNestedRecyclerView = null;
        }
    }

    long getNanoTime() {
        if (alB) {
            return System.nanoTime();
        }
        return 0L;
    }

    public final class o {
        n anD;
        private t anE;
        final ArrayList<v> anx = new ArrayList<>();
        ArrayList<v> any = null;
        final ArrayList<v> anz = new ArrayList<>();
        private final List<v> anA = Collections.unmodifiableList(this.anx);
        private int anB = 2;
        int anC = 2;

        public o() {
        }

        public void clear() {
            this.anx.clear();
            px();
        }

        public void ef(int i) {
            this.anB = i;
            pv();
        }

        void pv() {
            this.anC = this.anB + (RecyclerView.this.alN != null ? RecyclerView.this.alN.anh : 0);
            for (int size = this.anz.size() - 1; size >= 0 && this.anz.size() > this.anC; size--) {
                ei(size);
            }
        }

        public List<v> pw() {
            return this.anA;
        }

        boolean r(v vVar) {
            if (vVar.isRemoved()) {
                return RecyclerView.this.amB.pE();
            }
            if (vVar.mPosition < 0 || vVar.mPosition >= RecyclerView.this.YM.getItemCount()) {
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + vVar + RecyclerView.this.om());
            }
            if (RecyclerView.this.amB.pE() || RecyclerView.this.YM.getItemViewType(vVar.mPosition) == vVar.getItemViewType()) {
                return !RecyclerView.this.YM.hasStableIds() || vVar.getItemId() == RecyclerView.this.YM.getItemId(vVar.mPosition);
            }
            return false;
        }

        private boolean a(v vVar, int i, int i2, long j) {
            vVar.mOwnerRecyclerView = RecyclerView.this;
            int itemViewType = vVar.getItemViewType();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j != Long.MAX_VALUE && !this.anD.b(itemViewType, nanoTime, j)) {
                return false;
            }
            RecyclerView.this.YM.bindViewHolder(vVar, i);
            this.anD.f(vVar.getItemViewType(), RecyclerView.this.getNanoTime() - nanoTime);
            s(vVar);
            if (!RecyclerView.this.amB.pE()) {
                return true;
            }
            vVar.mPreLayoutPosition = i2;
            return true;
        }

        public int eg(int i) {
            if (i >= 0 && i < RecyclerView.this.amB.getItemCount()) {
                return !RecyclerView.this.amB.pE() ? i : RecyclerView.this.alI.dx(i);
            }
            throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + RecyclerView.this.amB.getItemCount() + RecyclerView.this.om());
        }

        public View eh(int i) {
            return s(i, false);
        }

        View s(int i, boolean z) {
            return b(i, z, Long.MAX_VALUE).itemView;
        }

        /* JADX WARN: Code duplicated, block: B:101:0x0224  */
        /* JADX WARN: Code duplicated, block: B:102:0x0232  */
        /* JADX WARN: Code duplicated, block: B:107:0x023b  */
        /* JADX WARN: Code duplicated, block: B:98:0x020e  */
        /* JADX WARN: Code duplicated, block: B:99:0x021c  */
        v b(int i, boolean z, long j) {
            v vVarEd;
            boolean z2;
            v vVar;
            boolean z3;
            ViewGroup.LayoutParams layoutParams;
            LayoutParams layoutParams2;
            RecyclerView recyclerViewCg;
            t tVar;
            View viewB;
            if (i < 0 || i >= RecyclerView.this.amB.getItemCount()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i + "(" + i + "). Item count:" + RecyclerView.this.amB.getItemCount() + RecyclerView.this.om());
            }
            if (RecyclerView.this.amB.pE()) {
                vVarEd = ek(i);
                z2 = vVarEd != null;
            } else {
                vVarEd = null;
                z2 = false;
            }
            if (vVarEd == null && (vVarEd = t(i, z)) != null) {
                if (r(vVarEd)) {
                    z2 = true;
                } else {
                    if (!z) {
                        vVarEd.addFlags(4);
                        if (vVarEd.isScrap()) {
                            RecyclerView.this.removeDetachedView(vVarEd.itemView, false);
                            vVarEd.unScrap();
                        } else if (vVarEd.wasReturnedFromScrap()) {
                            vVarEd.clearReturnedFromScrapFlag();
                        }
                        u(vVarEd);
                    }
                    vVarEd = null;
                }
            }
            if (vVarEd == null) {
                int iDx = RecyclerView.this.alI.dx(i);
                if (iDx < 0 || iDx >= RecyclerView.this.YM.getItemCount()) {
                    throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + iDx + ").state:" + RecyclerView.this.amB.getItemCount() + RecyclerView.this.om());
                }
                int itemViewType = RecyclerView.this.YM.getItemViewType(iDx);
                if (RecyclerView.this.YM.hasStableIds() && (vVarEd = b(RecyclerView.this.YM.getItemId(iDx), itemViewType, z)) != null) {
                    vVarEd.mPosition = iDx;
                    z2 = true;
                }
                if (vVarEd == null && (tVar = this.anE) != null && (viewB = tVar.b(this, i, itemViewType)) != null) {
                    vVarEd = RecyclerView.this.bJ(viewB);
                    if (vVarEd == null) {
                        throw new IllegalArgumentException("getViewForPositionAndType returned a view which does not have a ViewHolder" + RecyclerView.this.om());
                    }
                    if (vVarEd.shouldIgnore()) {
                        throw new IllegalArgumentException("getViewForPositionAndType returned a view that is ignored. You must call stopIgnoring before returning this view." + RecyclerView.this.om());
                    }
                }
                if (vVarEd == null && (vVarEd = getRecycledViewPool().ed(itemViewType)) != null) {
                    vVarEd.resetInternal();
                    if (RecyclerView.aly) {
                        t(vVarEd);
                    }
                }
                if (vVarEd == null) {
                    long nanoTime = RecyclerView.this.getNanoTime();
                    if (j != Long.MAX_VALUE && !this.anD.a(itemViewType, nanoTime, j)) {
                        return null;
                    }
                    v vVarCreateViewHolder = RecyclerView.this.YM.createViewHolder(RecyclerView.this, itemViewType);
                    if (RecyclerView.alB && (recyclerViewCg = RecyclerView.cg(vVarCreateViewHolder.itemView)) != null) {
                        vVarCreateViewHolder.mNestedRecyclerView = new WeakReference<>(recyclerViewCg);
                    }
                    this.anD.e(itemViewType, RecyclerView.this.getNanoTime() - nanoTime);
                    vVar = vVarCreateViewHolder;
                    z3 = z2;
                } else {
                    vVar = vVarEd;
                    z3 = z2;
                }
            } else {
                vVar = vVarEd;
                z3 = z2;
            }
            if (z3 && !RecyclerView.this.amB.pE() && vVar.hasAnyOfTheFlags(8192)) {
                vVar.setFlags(0, 8192);
                if (RecyclerView.this.amB.anZ) {
                    RecyclerView.this.a(vVar, RecyclerView.this.amm.a(RecyclerView.this.amB, vVar, f.m(vVar) | Message.MESSAGE_BASE, vVar.getUnmodifiedPayloads()));
                }
            }
            if (RecyclerView.this.amB.pE() && vVar.isBound()) {
                vVar.mPreLayoutPosition = i;
            } else {
                boolean zA = (!vVar.isBound() || vVar.needsUpdate() || vVar.isInvalid()) ? a(vVar, RecyclerView.this.alI.dx(i), i, j) : false;
                layoutParams = vVar.itemView.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams2 = (LayoutParams) RecyclerView.this.generateDefaultLayoutParams();
                    vVar.itemView.setLayoutParams(layoutParams2);
                } else if (!RecyclerView.this.checkLayoutParams(layoutParams)) {
                    layoutParams2 = (LayoutParams) RecyclerView.this.generateLayoutParams(layoutParams);
                    vVar.itemView.setLayoutParams(layoutParams2);
                } else {
                    layoutParams2 = (LayoutParams) layoutParams;
                }
                layoutParams2.ano = vVar;
                layoutParams2.anq = !z3 && zA;
                return vVar;
            }
            layoutParams = vVar.itemView.getLayoutParams();
            if (layoutParams == null) {
                layoutParams2 = (LayoutParams) RecyclerView.this.generateDefaultLayoutParams();
                vVar.itemView.setLayoutParams(layoutParams2);
            } else if (!RecyclerView.this.checkLayoutParams(layoutParams)) {
                layoutParams2 = (LayoutParams) RecyclerView.this.generateLayoutParams(layoutParams);
                vVar.itemView.setLayoutParams(layoutParams2);
            } else {
                layoutParams2 = (LayoutParams) layoutParams;
            }
            layoutParams2.ano = vVar;
            layoutParams2.anq = !z3 && zA;
            return vVar;
        }

        private void s(v vVar) {
            if (RecyclerView.this.oF()) {
                View view = vVar.itemView;
                if (android.support.v4.view.t.ak(view) == 0) {
                    android.support.v4.view.t.r(view, 1);
                }
                if (android.support.v4.view.t.ah(view)) {
                    return;
                }
                vVar.addFlags(16384);
                android.support.v4.view.t.a(view, RecyclerView.this.amI.pL());
            }
        }

        private void t(v vVar) {
            if (vVar.itemView instanceof ViewGroup) {
                d((ViewGroup) vVar.itemView, false);
            }
        }

        private void d(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    d((ViewGroup) childAt, true);
                }
            }
            if (z) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        public void cz(View view) {
            v vVarCa = RecyclerView.ca(view);
            if (vVarCa.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (vVarCa.isScrap()) {
                vVarCa.unScrap();
            } else if (vVarCa.wasReturnedFromScrap()) {
                vVarCa.clearReturnedFromScrapFlag();
            }
            u(vVarCa);
        }

        void px() {
            for (int size = this.anz.size() - 1; size >= 0; size--) {
                ei(size);
            }
            this.anz.clear();
            if (RecyclerView.alB) {
                RecyclerView.this.amA.nD();
            }
        }

        void ei(int i) {
            a(this.anz.get(i), true);
            this.anz.remove(i);
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        void u(v vVar) {
            boolean z;
            boolean z2 = false;
            if (vVar.isScrap() || vVar.itemView.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(vVar.isScrap());
                sb.append(" isAttached:");
                sb.append(vVar.itemView.getParent() != null);
                sb.append(RecyclerView.this.om());
                throw new IllegalArgumentException(sb.toString());
            }
            if (vVar.isTmpDetached()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + vVar + RecyclerView.this.om());
            }
            if (vVar.shouldIgnore()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.om());
            }
            boolean zDoesTransientStatePreventRecycling = vVar.doesTransientStatePreventRecycling();
            if ((RecyclerView.this.YM != null && zDoesTransientStatePreventRecycling && RecyclerView.this.YM.onFailedToRecycleView(vVar)) || vVar.isRecyclable()) {
                if (this.anC <= 0 || vVar.hasAnyOfTheFlags(526)) {
                    z = false;
                } else {
                    int size = this.anz.size();
                    if (size >= this.anC && size > 0) {
                        ei(0);
                        size--;
                    }
                    if (RecyclerView.alB && size > 0 && !RecyclerView.this.amA.dL(vVar.mPosition)) {
                        int i = size - 1;
                        while (i >= 0) {
                            if (!RecyclerView.this.amA.dL(this.anz.get(i).mPosition)) {
                                break;
                            } else {
                                i--;
                            }
                        }
                        size = i + 1;
                    }
                    this.anz.add(size, vVar);
                    z = true;
                }
                if (!z) {
                    a(vVar, true);
                    z2 = true;
                }
            } else {
                z = false;
            }
            RecyclerView.this.alK.P(vVar);
            if (z || z2 || !zDoesTransientStatePreventRecycling) {
                return;
            }
            vVar.mOwnerRecyclerView = null;
        }

        void a(v vVar, boolean z) {
            RecyclerView.j(vVar);
            if (vVar.hasAnyOfTheFlags(16384)) {
                vVar.setFlags(0, 16384);
                android.support.v4.view.t.a(vVar.itemView, (android.support.v4.view.a) null);
            }
            if (z) {
                w(vVar);
            }
            vVar.mOwnerRecyclerView = null;
            getRecycledViewPool().q(vVar);
        }

        void cA(View view) {
            v vVarCa = RecyclerView.ca(view);
            vVarCa.mScrapContainer = null;
            vVarCa.mInChangeScrap = false;
            vVarCa.clearReturnedFromScrapFlag();
            u(vVarCa);
        }

        void cB(View view) {
            v vVarCa = RecyclerView.ca(view);
            if (vVarCa.hasAnyOfTheFlags(12) || !vVarCa.isUpdated() || RecyclerView.this.i(vVarCa)) {
                if (vVarCa.isInvalid() && !vVarCa.isRemoved() && !RecyclerView.this.YM.hasStableIds()) {
                    throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.om());
                }
                vVarCa.setScrapContainer(this, false);
                this.anx.add(vVarCa);
                return;
            }
            if (this.any == null) {
                this.any = new ArrayList<>();
            }
            vVarCa.setScrapContainer(this, true);
            this.any.add(vVarCa);
        }

        void v(v vVar) {
            if (vVar.mInChangeScrap) {
                this.any.remove(vVar);
            } else {
                this.anx.remove(vVar);
            }
            vVar.mScrapContainer = null;
            vVar.mInChangeScrap = false;
            vVar.clearReturnedFromScrapFlag();
        }

        int py() {
            return this.anx.size();
        }

        View ej(int i) {
            return this.anx.get(i).itemView;
        }

        void pz() {
            this.anx.clear();
            ArrayList<v> arrayList = this.any;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        v ek(int i) {
            int size;
            int iDx;
            ArrayList<v> arrayList = this.any;
            if (arrayList == null || (size = arrayList.size()) == 0) {
                return null;
            }
            for (int i2 = 0; i2 < size; i2++) {
                v vVar = this.any.get(i2);
                if (!vVar.wasReturnedFromScrap() && vVar.getLayoutPosition() == i) {
                    vVar.addFlags(32);
                    return vVar;
                }
            }
            if (RecyclerView.this.YM.hasStableIds() && (iDx = RecyclerView.this.alI.dx(i)) > 0 && iDx < RecyclerView.this.YM.getItemCount()) {
                long itemId = RecyclerView.this.YM.getItemId(iDx);
                for (int i3 = 0; i3 < size; i3++) {
                    v vVar2 = this.any.get(i3);
                    if (!vVar2.wasReturnedFromScrap() && vVar2.getItemId() == itemId) {
                        vVar2.addFlags(32);
                        return vVar2;
                    }
                }
            }
            return null;
        }

        v t(int i, boolean z) {
            View viewDF;
            int size = this.anx.size();
            for (int i2 = 0; i2 < size; i2++) {
                v vVar = this.anx.get(i2);
                if (!vVar.wasReturnedFromScrap() && vVar.getLayoutPosition() == i && !vVar.isInvalid() && (RecyclerView.this.amB.anW || !vVar.isRemoved())) {
                    vVar.addFlags(32);
                    return vVar;
                }
            }
            if (!z && (viewDF = RecyclerView.this.alJ.dF(i)) != null) {
                v vVarCa = RecyclerView.ca(viewDF);
                RecyclerView.this.alJ.bH(viewDF);
                int iIndexOfChild = RecyclerView.this.alJ.indexOfChild(viewDF);
                if (iIndexOfChild == -1) {
                    throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + vVarCa + RecyclerView.this.om());
                }
                RecyclerView.this.alJ.detachViewFromParent(iIndexOfChild);
                cB(viewDF);
                vVarCa.addFlags(8224);
                return vVarCa;
            }
            int size2 = this.anz.size();
            for (int i3 = 0; i3 < size2; i3++) {
                v vVar2 = this.anz.get(i3);
                if (!vVar2.isInvalid() && vVar2.getLayoutPosition() == i) {
                    if (!z) {
                        this.anz.remove(i3);
                    }
                    return vVar2;
                }
            }
            return null;
        }

        v b(long j, int i, boolean z) {
            for (int size = this.anx.size() - 1; size >= 0; size--) {
                v vVar = this.anx.get(size);
                if (vVar.getItemId() == j && !vVar.wasReturnedFromScrap()) {
                    if (i == vVar.getItemViewType()) {
                        vVar.addFlags(32);
                        if (vVar.isRemoved() && !RecyclerView.this.amB.pE()) {
                            vVar.setFlags(2, 14);
                        }
                        return vVar;
                    }
                    if (!z) {
                        this.anx.remove(size);
                        RecyclerView.this.removeDetachedView(vVar.itemView, false);
                        cA(vVar.itemView);
                    }
                }
            }
            int size2 = this.anz.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                v vVar2 = this.anz.get(size2);
                if (vVar2.getItemId() == j) {
                    if (i == vVar2.getItemViewType()) {
                        if (!z) {
                            this.anz.remove(size2);
                        }
                        return vVar2;
                    }
                    if (!z) {
                        ei(size2);
                        return null;
                    }
                }
            }
        }

        void w(v vVar) {
            if (RecyclerView.this.alO != null) {
                RecyclerView.this.alO.onViewRecycled(vVar);
            }
            if (RecyclerView.this.YM != null) {
                RecyclerView.this.YM.onViewRecycled(vVar);
            }
            if (RecyclerView.this.amB != null) {
                RecyclerView.this.alK.P(vVar);
            }
        }

        void a(a aVar, a aVar2, boolean z) {
            clear();
            getRecycledViewPool().a(aVar, aVar2, z);
        }

        void aE(int i, int i2) {
            int i3;
            int i4;
            int i5;
            if (i < i2) {
                i4 = i;
                i3 = i2;
                i5 = -1;
            } else {
                i3 = i;
                i4 = i2;
                i5 = 1;
            }
            int size = this.anz.size();
            for (int i6 = 0; i6 < size; i6++) {
                v vVar = this.anz.get(i6);
                if (vVar != null && vVar.mPosition >= i4 && vVar.mPosition <= i3) {
                    if (vVar.mPosition == i) {
                        vVar.offsetPosition(i2 - i, false);
                    } else {
                        vVar.offsetPosition(i5, false);
                    }
                }
            }
        }

        void aF(int i, int i2) {
            int size = this.anz.size();
            for (int i3 = 0; i3 < size; i3++) {
                v vVar = this.anz.get(i3);
                if (vVar != null && vVar.mPosition >= i) {
                    vVar.offsetPosition(i2, true);
                }
            }
        }

        void d(int i, int i2, boolean z) {
            int i3 = i + i2;
            for (int size = this.anz.size() - 1; size >= 0; size--) {
                v vVar = this.anz.get(size);
                if (vVar != null) {
                    if (vVar.mPosition >= i3) {
                        vVar.offsetPosition(-i2, z);
                    } else if (vVar.mPosition >= i) {
                        vVar.addFlags(8);
                        ei(size);
                    }
                }
            }
        }

        void setViewCacheExtension(t tVar) {
            this.anE = tVar;
        }

        void setRecycledViewPool(n nVar) {
            n nVar2 = this.anD;
            if (nVar2 != null) {
                nVar2.detach();
            }
            this.anD = nVar;
            if (nVar != null) {
                this.anD.b(RecyclerView.this.getAdapter());
            }
        }

        n getRecycledViewPool() {
            if (this.anD == null) {
                this.anD = new n();
            }
            return this.anD;
        }

        void aN(int i, int i2) {
            int i3;
            int i4 = i2 + i;
            for (int size = this.anz.size() - 1; size >= 0; size--) {
                v vVar = this.anz.get(size);
                if (vVar != null && (i3 = vVar.mPosition) >= i && i3 < i4) {
                    vVar.addFlags(2);
                    ei(size);
                }
            }
        }

        void oW() {
            int size = this.anz.size();
            for (int i = 0; i < size; i++) {
                v vVar = this.anz.get(i);
                if (vVar != null) {
                    vVar.addFlags(6);
                    vVar.addChangePayload(null);
                }
            }
            if (RecyclerView.this.YM == null || !RecyclerView.this.YM.hasStableIds()) {
                px();
            }
        }

        void oV() {
            int size = this.anz.size();
            for (int i = 0; i < size; i++) {
                this.anz.get(i).clearOldPosition();
            }
            int size2 = this.anx.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.anx.get(i2).clearOldPosition();
            }
            ArrayList<v> arrayList = this.any;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    this.any.get(i3).clearOldPosition();
                }
            }
        }

        void oT() {
            int size = this.anz.size();
            for (int i = 0; i < size; i++) {
                LayoutParams layoutParams = (LayoutParams) this.anz.get(i).itemView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.anp = true;
                }
            }
        }
    }

    public static abstract class a<VH extends v> {
        private final b mObservable = new b();
        private boolean mHasStableIds = false;

        public abstract int getItemCount();

        public long getItemId(int i) {
            return -1L;
        }

        public int getItemViewType(int i) {
            return 0;
        }

        public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        }

        public abstract void onBindViewHolder(VH vh, int i);

        public abstract VH onCreateViewHolder(ViewGroup viewGroup, int i);

        public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        }

        public boolean onFailedToRecycleView(VH vh) {
            return false;
        }

        public void onViewAttachedToWindow(VH vh) {
        }

        public void onViewDetachedFromWindow(VH vh) {
        }

        public void onViewRecycled(VH vh) {
        }

        public void onBindViewHolder(VH vh, int i, List<Object> list) {
            onBindViewHolder(vh, i);
        }

        public final VH createViewHolder(ViewGroup viewGroup, int i) {
            try {
                android.support.v4.os.b.beginSection("RV CreateView");
                VH vh = (VH) onCreateViewHolder(viewGroup, i);
                if (vh.itemView.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                vh.mItemViewType = i;
                android.support.v4.os.b.endSection();
                return vh;
            } catch (Throwable th) {
                android.support.v4.os.b.endSection();
                throw th;
            }
        }

        public final void bindViewHolder(VH vh, int i) {
            vh.mPosition = i;
            if (hasStableIds()) {
                vh.mItemId = getItemId(i);
            }
            vh.setFlags(1, 519);
            android.support.v4.os.b.beginSection("RV OnBindView");
            onBindViewHolder(vh, i, vh.getUnmodifiedPayloads());
            vh.clearPayload();
            ViewGroup.LayoutParams layoutParams = vh.itemView.getLayoutParams();
            if (layoutParams instanceof LayoutParams) {
                ((LayoutParams) layoutParams).anp = true;
            }
            android.support.v4.os.b.endSection();
        }

        public void setHasStableIds(boolean z) {
            if (hasObservers()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.mHasStableIds = z;
        }

        public final boolean hasStableIds() {
            return this.mHasStableIds;
        }

        public final boolean hasObservers() {
            return this.mObservable.hasObservers();
        }

        public void registerAdapterDataObserver(c cVar) {
            this.mObservable.registerObserver(cVar);
        }

        public void unregisterAdapterDataObserver(c cVar) {
            this.mObservable.unregisterObserver(cVar);
        }

        public final void notifyDataSetChanged() {
            this.mObservable.notifyChanged();
        }

        public final void notifyItemChanged(int i) {
            this.mObservable.notifyItemRangeChanged(i, 1);
        }

        public final void notifyItemChanged(int i, Object obj) {
            this.mObservable.notifyItemRangeChanged(i, 1, obj);
        }

        public final void notifyItemRangeChanged(int i, int i2) {
            this.mObservable.notifyItemRangeChanged(i, i2);
        }

        public final void notifyItemRangeChanged(int i, int i2, Object obj) {
            this.mObservable.notifyItemRangeChanged(i, i2, obj);
        }

        public final void notifyItemInserted(int i) {
            this.mObservable.notifyItemRangeInserted(i, 1);
        }

        public final void notifyItemMoved(int i, int i2) {
            this.mObservable.notifyItemMoved(i, i2);
        }

        public final void notifyItemRangeInserted(int i, int i2) {
            this.mObservable.notifyItemRangeInserted(i, i2);
        }

        public final void notifyItemRemoved(int i) {
            this.mObservable.notifyItemRangeRemoved(i, 1);
        }

        public final void notifyItemRangeRemoved(int i, int i2) {
            this.mObservable.notifyItemRangeRemoved(i, i2);
        }
    }

    void ch(View view) {
        v vVarCa = ca(view);
        ce(view);
        a aVar = this.YM;
        if (aVar != null && vVarCa != null) {
            aVar.onViewDetachedFromWindow(vVarCa);
        }
        List<j> list = this.amc;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.amc.get(size).cy(view);
            }
        }
    }

    void ci(View view) {
        v vVarCa = ca(view);
        cd(view);
        a aVar = this.YM;
        if (aVar != null && vVarCa != null) {
            aVar.onViewAttachedToWindow(vVarCa);
        }
        List<j> list = this.amc;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.amc.get(size).cx(view);
            }
        }
    }

    public static abstract class i {
        RecyclerView aiY;
        y alJ;
        r anc;
        int anh;
        boolean ani;
        private int anj;
        private int ank;
        private int mHeight;
        private int mWidth;
        private final bm.b amY = new bm.b() { // from class: android.support.v7.widget.RecyclerView.i.1
            @Override // android.support.v7.widget.bm.b
            public View getChildAt(int i) {
                return i.this.getChildAt(i);
            }

            @Override // android.support.v7.widget.bm.b
            public int pp() {
                return i.this.getPaddingLeft();
            }

            @Override // android.support.v7.widget.bm.b
            public int pq() {
                return i.this.getWidth() - i.this.getPaddingRight();
            }

            @Override // android.support.v7.widget.bm.b
            public int cv(View view) {
                return i.this.cn(view) - ((LayoutParams) view.getLayoutParams()).leftMargin;
            }

            @Override // android.support.v7.widget.bm.b
            public int cw(View view) {
                return i.this.cp(view) + ((LayoutParams) view.getLayoutParams()).rightMargin;
            }
        };
        private final bm.b amZ = new bm.b() { // from class: android.support.v7.widget.RecyclerView.i.2
            @Override // android.support.v7.widget.bm.b
            public View getChildAt(int i) {
                return i.this.getChildAt(i);
            }

            @Override // android.support.v7.widget.bm.b
            public int pp() {
                return i.this.getPaddingTop();
            }

            @Override // android.support.v7.widget.bm.b
            public int pq() {
                return i.this.getHeight() - i.this.getPaddingBottom();
            }

            @Override // android.support.v7.widget.bm.b
            public int cv(View view) {
                return i.this.co(view) - ((LayoutParams) view.getLayoutParams()).topMargin;
            }

            @Override // android.support.v7.widget.bm.b
            public int cw(View view) {
                return i.this.cq(view) + ((LayoutParams) view.getLayoutParams()).bottomMargin;
            }
        };
        bm ana = new bm(this.amY);
        bm anb = new bm(this.amZ);
        boolean and = false;
        boolean oW = false;
        boolean ane = false;
        private boolean anf = true;
        private boolean ang = true;

        public interface a {
            void ao(int i, int i2);
        }

        public static class b {
            public boolean anm;
            public boolean ann;
            public int orientation;
            public int spanCount;
        }

        public View H(View view, int i) {
            return null;
        }

        public int a(int i, o oVar, s sVar) {
            return 0;
        }

        public View a(View view, int i, o oVar, s sVar) {
            return null;
        }

        public void a(int i, int i2, s sVar, a aVar) {
        }

        public void a(int i, a aVar) {
        }

        public void a(a aVar, a aVar2) {
        }

        public void a(s sVar) {
        }

        public void a(RecyclerView recyclerView, int i, int i2, int i3) {
        }

        public boolean a(LayoutParams layoutParams) {
            return layoutParams != null;
        }

        public boolean a(o oVar, s sVar, View view, int i, Bundle bundle) {
            return false;
        }

        public boolean a(RecyclerView recyclerView, ArrayList<View> arrayList, int i, int i2) {
            return false;
        }

        public int b(int i, o oVar, s sVar) {
            return 0;
        }

        public void b(RecyclerView recyclerView, int i, int i2) {
        }

        public void c(RecyclerView recyclerView, int i, int i2) {
        }

        public int d(s sVar) {
            return 0;
        }

        public void d(RecyclerView recyclerView) {
        }

        public void dT(int i) {
        }

        public int e(s sVar) {
            return 0;
        }

        public void eb(int i) {
        }

        public int f(s sVar) {
            return 0;
        }

        public void f(RecyclerView recyclerView, int i, int i2) {
        }

        public int g(s sVar) {
            return 0;
        }

        public int getBaseline() {
            return -1;
        }

        public int h(s sVar) {
            return 0;
        }

        public int i(s sVar) {
            return 0;
        }

        public void i(RecyclerView recyclerView) {
        }

        @Deprecated
        public void j(RecyclerView recyclerView) {
        }

        public int l(o oVar, s sVar) {
            return 0;
        }

        public boolean m(o oVar, s sVar) {
            return false;
        }

        public abstract LayoutParams nG();

        public boolean nJ() {
            return false;
        }

        public boolean nO() {
            return false;
        }

        public boolean nP() {
            return false;
        }

        boolean nU() {
            return false;
        }

        public void onRestoreInstanceState(Parcelable parcelable) {
        }

        public Parcelable onSaveInstanceState() {
            return null;
        }

        void g(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.aiY = null;
                this.alJ = null;
                this.mWidth = 0;
                this.mHeight = 0;
            } else {
                this.aiY = recyclerView;
                this.alJ = recyclerView.alJ;
                this.mWidth = recyclerView.getWidth();
                this.mHeight = recyclerView.getHeight();
            }
            this.anj = 1073741824;
            this.ank = 1073741824;
        }

        void aJ(int i, int i2) {
            this.mWidth = View.MeasureSpec.getSize(i);
            this.anj = View.MeasureSpec.getMode(i);
            if (this.anj == 0 && !RecyclerView.alz) {
                this.mWidth = 0;
            }
            this.mHeight = View.MeasureSpec.getSize(i2);
            this.ank = View.MeasureSpec.getMode(i2);
            if (this.ank != 0 || RecyclerView.alz) {
                return;
            }
            this.mHeight = 0;
        }

        void aK(int i, int i2) {
            int childCount = getChildCount();
            if (childCount == 0) {
                this.aiY.aC(i, i2);
                return;
            }
            int i3 = Integer.MAX_VALUE;
            int i4 = Integer.MAX_VALUE;
            int i5 = Integer.MIN_VALUE;
            int i6 = Integer.MIN_VALUE;
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                Rect rect = this.aiY.lp;
                g(childAt, rect);
                if (rect.left < i3) {
                    i3 = rect.left;
                }
                if (rect.right > i5) {
                    i5 = rect.right;
                }
                if (rect.top < i4) {
                    i4 = rect.top;
                }
                if (rect.bottom > i6) {
                    i6 = rect.bottom;
                }
            }
            this.aiY.lp.set(i3, i4, i5, i6);
            a(this.aiY.lp, i, i2);
        }

        public void a(Rect rect, int i, int i2) {
            setMeasuredDimension(p(i, rect.width() + getPaddingLeft() + getPaddingRight(), getMinimumWidth()), p(i2, rect.height() + getPaddingTop() + getPaddingBottom(), getMinimumHeight()));
        }

        public void requestLayout() {
            RecyclerView recyclerView = this.aiY;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public static int p(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i2, i3) : size;
            }
            return Math.min(size, Math.max(i2, i3));
        }

        public void al(String str) {
            RecyclerView recyclerView = this.aiY;
            if (recyclerView != null) {
                recyclerView.al(str);
            }
        }

        public boolean nN() {
            return this.ane;
        }

        public final boolean pi() {
            return this.ang;
        }

        void h(RecyclerView recyclerView) {
            this.oW = true;
            i(recyclerView);
        }

        void b(RecyclerView recyclerView, o oVar) {
            this.oW = false;
            a(recyclerView, oVar);
        }

        public boolean isAttachedToWindow() {
            return this.oW;
        }

        public boolean removeCallbacks(Runnable runnable) {
            RecyclerView recyclerView = this.aiY;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public void a(RecyclerView recyclerView, o oVar) {
            j(recyclerView);
        }

        public boolean getClipToPadding() {
            RecyclerView recyclerView = this.aiY;
            return recyclerView != null && recyclerView.alL;
        }

        public void c(o oVar, s sVar) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public LayoutParams f(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof LayoutParams) {
                return new LayoutParams((LayoutParams) layoutParams);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            }
            return new LayoutParams(layoutParams);
        }

        public LayoutParams q(Context context, AttributeSet attributeSet) {
            return new LayoutParams(context, attributeSet);
        }

        public boolean pj() {
            r rVar = this.anc;
            return rVar != null && rVar.isRunning();
        }

        public int getLayoutDirection() {
            return android.support.v4.view.t.al(this.aiY);
        }

        public void cj(View view) {
            F(view, -1);
        }

        public void F(View view, int i) {
            c(view, i, true);
        }

        public void addView(View view) {
            addView(view, -1);
        }

        public void addView(View view, int i) {
            c(view, i, false);
        }

        private void c(View view, int i, boolean z) {
            v vVarCa = RecyclerView.ca(view);
            if (z || vVarCa.isRemoved()) {
                this.aiY.alK.N(vVarCa);
            } else {
                this.aiY.alK.O(vVarCa);
            }
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (vVarCa.wasReturnedFromScrap() || vVarCa.isScrap()) {
                if (vVarCa.isScrap()) {
                    vVarCa.unScrap();
                } else {
                    vVarCa.clearReturnedFromScrapFlag();
                }
                this.alJ.a(view, i, view.getLayoutParams(), false);
            } else if (view.getParent() == this.aiY) {
                int iIndexOfChild = this.alJ.indexOfChild(view);
                if (i == -1) {
                    i = this.alJ.getChildCount();
                }
                if (iIndexOfChild == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.aiY.indexOfChild(view) + this.aiY.om());
                }
                if (iIndexOfChild != i) {
                    this.aiY.alN.aL(iIndexOfChild, i);
                }
            } else {
                this.alJ.a(view, i, false);
                layoutParams.anp = true;
                r rVar = this.anc;
                if (rVar != null && rVar.isRunning()) {
                    this.anc.cd(view);
                }
            }
            if (layoutParams.anq) {
                vVarCa.itemView.invalidate();
                layoutParams.anq = false;
            }
        }

        public void removeView(View view) {
            this.alJ.removeView(view);
        }

        public void removeViewAt(int i) {
            if (getChildAt(i) != null) {
                this.alJ.removeViewAt(i);
            }
        }

        public int ck(View view) {
            return ((LayoutParams) view.getLayoutParams()).pu();
        }

        public View bY(View view) {
            View viewBY;
            RecyclerView recyclerView = this.aiY;
            if (recyclerView == null || (viewBY = recyclerView.bY(view)) == null || this.alJ.bF(viewBY)) {
                return null;
            }
            return viewBY;
        }

        public View dS(int i) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                v vVarCa = RecyclerView.ca(childAt);
                if (vVarCa != null && vVarCa.getLayoutPosition() == i && !vVarCa.shouldIgnore() && (this.aiY.amB.pE() || !vVarCa.isRemoved())) {
                    return childAt;
                }
            }
            return null;
        }

        public void ec(int i) {
            c(i, getChildAt(i));
        }

        private void c(int i, View view) {
            this.alJ.detachViewFromParent(i);
        }

        public void a(View view, int i, LayoutParams layoutParams) {
            v vVarCa = RecyclerView.ca(view);
            if (vVarCa.isRemoved()) {
                this.aiY.alK.N(vVarCa);
            } else {
                this.aiY.alK.O(vVarCa);
            }
            this.alJ.a(view, i, layoutParams, vVarCa.isRemoved());
        }

        public void G(View view, int i) {
            a(view, i, (LayoutParams) view.getLayoutParams());
        }

        public void aL(int i, int i2) {
            View childAt = getChildAt(i);
            if (childAt == null) {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i + this.aiY.toString());
            }
            ec(i);
            G(childAt, i2);
        }

        public void a(View view, o oVar) {
            removeView(view);
            oVar.cz(view);
        }

        public void a(int i, o oVar) {
            View childAt = getChildAt(i);
            removeViewAt(i);
            oVar.cz(childAt);
        }

        public int getChildCount() {
            y yVar = this.alJ;
            if (yVar != null) {
                return yVar.getChildCount();
            }
            return 0;
        }

        public View getChildAt(int i) {
            y yVar = this.alJ;
            if (yVar != null) {
                return yVar.getChildAt(i);
            }
            return null;
        }

        public int pk() {
            return this.anj;
        }

        public int pl() {
            return this.ank;
        }

        public int getWidth() {
            return this.mWidth;
        }

        public int getHeight() {
            return this.mHeight;
        }

        public int getPaddingLeft() {
            RecyclerView recyclerView = this.aiY;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public int getPaddingTop() {
            RecyclerView recyclerView = this.aiY;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int getPaddingRight() {
            RecyclerView recyclerView = this.aiY;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public int getPaddingBottom() {
            RecyclerView recyclerView = this.aiY;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public View getFocusedChild() {
            View focusedChild;
            RecyclerView recyclerView = this.aiY;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.alJ.bF(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public void ea(int i) {
            RecyclerView recyclerView = this.aiY;
            if (recyclerView != null) {
                recyclerView.ea(i);
            }
        }

        public void dZ(int i) {
            RecyclerView recyclerView = this.aiY;
            if (recyclerView != null) {
                recyclerView.dZ(i);
            }
        }

        public void b(o oVar) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                a(oVar, childCount, getChildAt(childCount));
            }
        }

        private void a(o oVar, int i, View view) {
            v vVarCa = RecyclerView.ca(view);
            if (vVarCa.shouldIgnore()) {
                return;
            }
            if (vVarCa.isInvalid() && !vVarCa.isRemoved() && !this.aiY.YM.hasStableIds()) {
                removeViewAt(i);
                oVar.u(vVarCa);
            } else {
                ec(i);
                oVar.cB(view);
                this.aiY.alK.Q(vVarCa);
            }
        }

        void c(o oVar) {
            int iPy = oVar.py();
            for (int i = iPy - 1; i >= 0; i--) {
                View viewEj = oVar.ej(i);
                v vVarCa = RecyclerView.ca(viewEj);
                if (!vVarCa.shouldIgnore()) {
                    vVarCa.setIsRecyclable(false);
                    if (vVarCa.isTmpDetached()) {
                        this.aiY.removeDetachedView(viewEj, false);
                    }
                    if (this.aiY.amm != null) {
                        this.aiY.amm.e(vVarCa);
                    }
                    vVarCa.setIsRecyclable(true);
                    oVar.cA(viewEj);
                }
            }
            oVar.pz();
            if (iPy > 0) {
                this.aiY.invalidate();
            }
        }

        boolean a(View view, int i, int i2, LayoutParams layoutParams) {
            return (this.anf && q(view.getMeasuredWidth(), i, layoutParams.width) && q(view.getMeasuredHeight(), i2, layoutParams.height)) ? false : true;
        }

        boolean b(View view, int i, int i2, LayoutParams layoutParams) {
            return (!view.isLayoutRequested() && this.anf && q(view.getWidth(), i, layoutParams.width) && q(view.getHeight(), i2, layoutParams.height)) ? false : true;
        }

        private static boolean q(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        public void m(View view, int i, int i2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect rectCf = this.aiY.cf(view);
            int i3 = i + rectCf.left + rectCf.right;
            int i4 = i2 + rectCf.top + rectCf.bottom;
            int iA = a(getWidth(), pk(), getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin + i3, layoutParams.width, nO());
            int iA2 = a(getHeight(), pl(), getPaddingTop() + getPaddingBottom() + layoutParams.topMargin + layoutParams.bottomMargin + i4, layoutParams.height, nP());
            if (b(view, iA, iA2, layoutParams)) {
                view.measure(iA, iA2);
            }
        }

        /* JADX WARN: Code duplicated, block: B:24:0x003d  */
        public static int a(int i, int i2, int i3, int i4, boolean z) {
            int i5;
            int i6 = i - i3;
            int i7 = 0;
            int iMax = Math.max(0, i6);
            if (z) {
                if (i4 >= 0) {
                    iMax = i4;
                    i7 = 1073741824;
                } else if (i4 == -1) {
                    if (i2 == Integer.MIN_VALUE || (i2 != 0 && i2 == 1073741824)) {
                        i5 = iMax;
                    } else {
                        i2 = 0;
                        i5 = 0;
                    }
                    i7 = i2;
                    iMax = i5;
                } else if (i4 == -2) {
                    iMax = 0;
                } else {
                    iMax = 0;
                }
            } else if (i4 >= 0) {
                iMax = i4;
                i7 = 1073741824;
            } else if (i4 == -1) {
                i7 = i2;
            } else if (i4 != -2) {
                iMax = 0;
            } else if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
                i7 = Integer.MIN_VALUE;
            }
            return View.MeasureSpec.makeMeasureSpec(iMax, i7);
        }

        public int cl(View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).ajM;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int cm(View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).ajM;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public void l(View view, int i, int i2, int i3, int i4) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect rect = layoutParams.ajM;
            view.layout(i + rect.left + layoutParams.leftMargin, i2 + rect.top + layoutParams.topMargin, (i3 - rect.right) - layoutParams.rightMargin, (i4 - rect.bottom) - layoutParams.bottomMargin);
        }

        public void b(View view, boolean z, Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((LayoutParams) view.getLayoutParams()).ajM;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.aiY != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.aiY.vX;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void g(View view, Rect rect) {
            RecyclerView.h(view, rect);
        }

        public int cn(View view) {
            return view.getLeft() - ct(view);
        }

        public int co(View view) {
            return view.getTop() - cr(view);
        }

        public int cp(View view) {
            return view.getRight() + cu(view);
        }

        public int cq(View view) {
            return view.getBottom() + cs(view);
        }

        public void i(View view, Rect rect) {
            RecyclerView recyclerView = this.aiY;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.cf(view));
            }
        }

        public int cr(View view) {
            return ((LayoutParams) view.getLayoutParams()).ajM.top;
        }

        public int cs(View view) {
            return ((LayoutParams) view.getLayoutParams()).ajM.bottom;
        }

        public int ct(View view) {
            return ((LayoutParams) view.getLayoutParams()).ajM.left;
        }

        public int cu(View view) {
            return ((LayoutParams) view.getLayoutParams()).ajM.right;
        }

        private int[] a(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            int[] iArr = new int[2];
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i = left - paddingLeft;
            int iMin = Math.min(0, i);
            int i2 = top - paddingTop;
            int iMin2 = Math.min(0, i2);
            int i3 = iWidth - width;
            int iMax = Math.max(0, i3);
            int iMax2 = Math.max(0, iHeight - height);
            if (getLayoutDirection() != 1) {
                iMax = iMin != 0 ? iMin : Math.min(i, iMax);
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i3);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i2, iMax2);
            }
            iArr[0] = iMax;
            iArr[1] = iMin2;
            return iArr;
        }

        public boolean b(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            return a(recyclerView, view, rect, z, false);
        }

        public boolean a(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            int[] iArrA = a(recyclerView, view, rect, z);
            int i = iArrA[0];
            int i2 = iArrA[1];
            if ((z2 && !e(recyclerView, i, i2)) || (i == 0 && i2 == 0)) {
                return false;
            }
            if (z) {
                recyclerView.scrollBy(i, i2);
            } else {
                recyclerView.smoothScrollBy(i, i2);
            }
            return true;
        }

        public boolean a(View view, boolean z, boolean z2) {
            boolean z3 = this.ana.J(view, 24579) && this.anb.J(view, 24579);
            return z ? z3 : !z3;
        }

        private boolean e(RecyclerView recyclerView, int i, int i2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            Rect rect = this.aiY.lp;
            g(focusedChild, rect);
            return rect.left - i < width && rect.right - i > paddingLeft && rect.top - i2 < height && rect.bottom - i2 > paddingTop;
        }

        @Deprecated
        public boolean a(RecyclerView recyclerView, View view, View view2) {
            return pj() || recyclerView.oH();
        }

        public boolean a(RecyclerView recyclerView, s sVar, View view, View view2) {
            return a(recyclerView, view, view2);
        }

        public void a(RecyclerView recyclerView, int i, int i2, Object obj) {
            f(recyclerView, i, i2);
        }

        public void b(o oVar, s sVar, int i, int i2) {
            this.aiY.aC(i, i2);
        }

        public void setMeasuredDimension(int i, int i2) {
            this.aiY.setMeasuredDimension(i, i2);
        }

        public int getMinimumWidth() {
            return android.support.v4.view.t.ap(this.aiY);
        }

        public int getMinimumHeight() {
            return android.support.v4.view.t.aq(this.aiY);
        }

        void pm() {
            r rVar = this.anc;
            if (rVar != null) {
                rVar.stop();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(r rVar) {
            if (this.anc == rVar) {
                this.anc = null;
            }
        }

        public void d(o oVar) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                if (!RecyclerView.ca(getChildAt(childCount)).shouldIgnore()) {
                    a(childCount, oVar);
                }
            }
        }

        void b(android.support.v4.view.a.b bVar) {
            a(this.aiY.alG, this.aiY.amB, bVar);
        }

        public void a(o oVar, s sVar, android.support.v4.view.a.b bVar) {
            if (this.aiY.canScrollVertically(-1) || this.aiY.canScrollHorizontally(-1)) {
                bVar.addAction(8192);
                bVar.setScrollable(true);
            }
            if (this.aiY.canScrollVertically(1) || this.aiY.canScrollHorizontally(1)) {
                bVar.addAction(Message.MESSAGE_BASE);
                bVar.setScrollable(true);
            }
            bVar.av(android.support.v4.view.a.b.C0025b.a(a(oVar, sVar), b(oVar, sVar), m(oVar, sVar), l(oVar, sVar)));
        }

        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            a(this.aiY.alG, this.aiY.amB, accessibilityEvent);
        }

        public void a(o oVar, s sVar, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.aiY;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z = true;
            if (!recyclerView.canScrollVertically(1) && !this.aiY.canScrollVertically(-1) && !this.aiY.canScrollHorizontally(-1) && !this.aiY.canScrollHorizontally(1)) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            if (this.aiY.YM != null) {
                accessibilityEvent.setItemCount(this.aiY.YM.getItemCount());
            }
        }

        void b(View view, android.support.v4.view.a.b bVar) {
            v vVarCa = RecyclerView.ca(view);
            if (vVarCa == null || vVarCa.isRemoved() || this.alJ.bF(vVarCa.itemView)) {
                return;
            }
            a(this.aiY.alG, this.aiY.amB, view, bVar);
        }

        public void a(o oVar, s sVar, View view, android.support.v4.view.a.b bVar) {
            bVar.aw(android.support.v4.view.a.b.c.a(nP() ? ck(view) : 0, 1, nO() ? ck(view) : 0, 1, false, false));
        }

        public void pn() {
            this.and = true;
        }

        public int a(o oVar, s sVar) {
            RecyclerView recyclerView = this.aiY;
            if (recyclerView == null || recyclerView.YM == null || !nP()) {
                return 1;
            }
            return this.aiY.YM.getItemCount();
        }

        public int b(o oVar, s sVar) {
            RecyclerView recyclerView = this.aiY;
            if (recyclerView == null || recyclerView.YM == null || !nO()) {
                return 1;
            }
            return this.aiY.YM.getItemCount();
        }

        boolean performAccessibilityAction(int i, Bundle bundle) {
            return a(this.aiY.alG, this.aiY.amB, i, bundle);
        }

        public boolean a(o oVar, s sVar, int i, Bundle bundle) {
            int height;
            int width;
            RecyclerView recyclerView = this.aiY;
            if (recyclerView == null) {
                return false;
            }
            if (i == 4096) {
                height = recyclerView.canScrollVertically(1) ? (getHeight() - getPaddingTop()) - getPaddingBottom() : 0;
                width = this.aiY.canScrollHorizontally(1) ? (getWidth() - getPaddingLeft()) - getPaddingRight() : 0;
            } else if (i != 8192) {
                height = 0;
                width = 0;
            } else {
                height = recyclerView.canScrollVertically(-1) ? -((getHeight() - getPaddingTop()) - getPaddingBottom()) : 0;
                width = this.aiY.canScrollHorizontally(-1) ? -((getWidth() - getPaddingLeft()) - getPaddingRight()) : 0;
            }
            if (height == 0 && width == 0) {
                return false;
            }
            this.aiY.scrollBy(width, height);
            return true;
        }

        boolean a(View view, int i, Bundle bundle) {
            return a(this.aiY.alG, this.aiY.amB, view, i, bundle);
        }

        public static b b(Context context, AttributeSet attributeSet, int i, int i2) {
            b bVar = new b();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.v7.e.a.b.RecyclerView, i, i2);
            bVar.orientation = typedArrayObtainStyledAttributes.getInt(android.support.v7.e.a.b.RecyclerView_android_orientation, 1);
            bVar.spanCount = typedArrayObtainStyledAttributes.getInt(android.support.v7.e.a.b.RecyclerView_spanCount, 1);
            bVar.anm = typedArrayObtainStyledAttributes.getBoolean(android.support.v7.e.a.b.RecyclerView_reverseLayout, false);
            bVar.ann = typedArrayObtainStyledAttributes.getBoolean(android.support.v7.e.a.b.RecyclerView_stackFromEnd, false);
            typedArrayObtainStyledAttributes.recycle();
            return bVar;
        }

        void k(RecyclerView recyclerView) {
            aJ(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        boolean po() {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                ViewGroup.LayoutParams layoutParams = getChildAt(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }
    }

    public static abstract class h {
        @Deprecated
        public void c(Canvas canvas, RecyclerView recyclerView) {
        }

        @Deprecated
        public void d(Canvas canvas, RecyclerView recyclerView) {
        }

        public void a(Canvas canvas, RecyclerView recyclerView, s sVar) {
            c(canvas, recyclerView);
        }

        public void b(Canvas canvas, RecyclerView recyclerView, s sVar) {
            d(canvas, recyclerView);
        }

        @Deprecated
        public void a(Rect rect, int i, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void a(Rect rect, View view, RecyclerView recyclerView, s sVar) {
            a(rect, ((LayoutParams) view.getLayoutParams()).pu(), recyclerView);
        }
    }

    public static abstract class v {
        static final int FLAG_ADAPTER_FULLUPDATE = 1024;
        static final int FLAG_ADAPTER_POSITION_UNKNOWN = 512;
        static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        static final int FLAG_BOUNCED_FROM_HIDDEN_LIST = 8192;
        static final int FLAG_BOUND = 1;
        static final int FLAG_IGNORE = 128;
        static final int FLAG_INVALID = 4;
        static final int FLAG_MOVED = 2048;
        static final int FLAG_NOT_RECYCLABLE = 16;
        static final int FLAG_REMOVED = 8;
        static final int FLAG_RETURNED_FROM_SCRAP = 32;
        static final int FLAG_SET_A11Y_ITEM_DELEGATE = 16384;
        static final int FLAG_TMP_DETACHED = 256;
        static final int FLAG_UPDATE = 2;
        private static final List<Object> FULLUPDATE_PAYLOADS = Collections.EMPTY_LIST;
        static final int PENDING_ACCESSIBILITY_STATE_NOT_SET = -1;
        public final View itemView;
        private int mFlags;
        WeakReference<RecyclerView> mNestedRecyclerView;
        RecyclerView mOwnerRecyclerView;
        int mPosition = -1;
        int mOldPosition = -1;
        long mItemId = -1;
        int mItemViewType = -1;
        int mPreLayoutPosition = -1;
        v mShadowedHolder = null;
        v mShadowingHolder = null;
        List<Object> mPayloads = null;
        List<Object> mUnmodifiedPayloads = null;
        private int mIsRecyclableCount = 0;
        private o mScrapContainer = null;
        private boolean mInChangeScrap = false;
        private int mWasImportantForAccessibilityBeforeHidden = 0;
        int mPendingAccessibilityState = -1;

        public v(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.itemView = view;
        }

        void flagRemovedAndOffsetPosition(int i, int i2, boolean z) {
            addFlags(8);
            offsetPosition(i2, z);
            this.mPosition = i;
        }

        void offsetPosition(int i, boolean z) {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
            if (this.mPreLayoutPosition == -1) {
                this.mPreLayoutPosition = this.mPosition;
            }
            if (z) {
                this.mPreLayoutPosition += i;
            }
            this.mPosition += i;
            if (this.itemView.getLayoutParams() != null) {
                ((LayoutParams) this.itemView.getLayoutParams()).anp = true;
            }
        }

        void clearOldPosition() {
            this.mOldPosition = -1;
            this.mPreLayoutPosition = -1;
        }

        void saveOldPosition() {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
        }

        boolean shouldIgnore() {
            return (this.mFlags & 128) != 0;
        }

        @Deprecated
        public final int getPosition() {
            int i = this.mPreLayoutPosition;
            return i == -1 ? this.mPosition : i;
        }

        public final int getLayoutPosition() {
            int i = this.mPreLayoutPosition;
            return i == -1 ? this.mPosition : i;
        }

        public final int getAdapterPosition() {
            RecyclerView recyclerView = this.mOwnerRecyclerView;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.k(this);
        }

        public final int getOldPosition() {
            return this.mOldPosition;
        }

        public final long getItemId() {
            return this.mItemId;
        }

        public final int getItemViewType() {
            return this.mItemViewType;
        }

        boolean isScrap() {
            return this.mScrapContainer != null;
        }

        void unScrap() {
            this.mScrapContainer.v(this);
        }

        boolean wasReturnedFromScrap() {
            return (this.mFlags & 32) != 0;
        }

        void clearReturnedFromScrapFlag() {
            this.mFlags &= -33;
        }

        void clearTmpDetachFlag() {
            this.mFlags &= -257;
        }

        void stopIgnoring() {
            this.mFlags &= -129;
        }

        void setScrapContainer(o oVar, boolean z) {
            this.mScrapContainer = oVar;
            this.mInChangeScrap = z;
        }

        boolean isInvalid() {
            return (this.mFlags & 4) != 0;
        }

        boolean needsUpdate() {
            return (this.mFlags & 2) != 0;
        }

        boolean isBound() {
            return (this.mFlags & 1) != 0;
        }

        boolean isRemoved() {
            return (this.mFlags & 8) != 0;
        }

        boolean hasAnyOfTheFlags(int i) {
            return (i & this.mFlags) != 0;
        }

        boolean isTmpDetached() {
            return (this.mFlags & FLAG_TMP_DETACHED) != 0;
        }

        boolean isAdapterPositionUnknown() {
            return (this.mFlags & 512) != 0 || isInvalid();
        }

        void setFlags(int i, int i2) {
            this.mFlags = (i & i2) | (this.mFlags & (i2 ^ (-1)));
        }

        void addFlags(int i) {
            this.mFlags = i | this.mFlags;
        }

        void addChangePayload(Object obj) {
            if (obj == null) {
                addFlags(1024);
            } else if ((1024 & this.mFlags) == 0) {
                createPayloadsIfNeeded();
                this.mPayloads.add(obj);
            }
        }

        private void createPayloadsIfNeeded() {
            if (this.mPayloads == null) {
                this.mPayloads = new ArrayList();
                this.mUnmodifiedPayloads = Collections.unmodifiableList(this.mPayloads);
            }
        }

        void clearPayload() {
            List<Object> list = this.mPayloads;
            if (list != null) {
                list.clear();
            }
            this.mFlags &= -1025;
        }

        List<Object> getUnmodifiedPayloads() {
            if ((this.mFlags & 1024) == 0) {
                List<Object> list = this.mPayloads;
                if (list == null || list.size() == 0) {
                    return FULLUPDATE_PAYLOADS;
                }
                return this.mUnmodifiedPayloads;
            }
            return FULLUPDATE_PAYLOADS;
        }

        void resetInternal() {
            this.mFlags = 0;
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1L;
            this.mPreLayoutPosition = -1;
            this.mIsRecyclableCount = 0;
            this.mShadowedHolder = null;
            this.mShadowingHolder = null;
            clearPayload();
            this.mWasImportantForAccessibilityBeforeHidden = 0;
            this.mPendingAccessibilityState = -1;
            RecyclerView.j(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onEnteredHiddenState(RecyclerView recyclerView) {
            int i = this.mPendingAccessibilityState;
            if (i != -1) {
                this.mWasImportantForAccessibilityBeforeHidden = i;
            } else {
                this.mWasImportantForAccessibilityBeforeHidden = android.support.v4.view.t.ak(this.itemView);
            }
            recyclerView.a(this, 4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onLeftHiddenState(RecyclerView recyclerView) {
            recyclerView.a(this, this.mWasImportantForAccessibilityBeforeHidden);
            this.mWasImportantForAccessibilityBeforeHidden = 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ViewHolder{" + Integer.toHexString(hashCode()) + " position=" + this.mPosition + " id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
            if (isScrap()) {
                sb.append(" scrap ");
                sb.append(this.mInChangeScrap ? "[changeScrap]" : "[attachedScrap]");
            }
            if (isInvalid()) {
                sb.append(" invalid");
            }
            if (!isBound()) {
                sb.append(" unbound");
            }
            if (needsUpdate()) {
                sb.append(" update");
            }
            if (isRemoved()) {
                sb.append(" removed");
            }
            if (shouldIgnore()) {
                sb.append(" ignored");
            }
            if (isTmpDetached()) {
                sb.append(" tmpDetached");
            }
            if (!isRecyclable()) {
                sb.append(" not recyclable(" + this.mIsRecyclableCount + ")");
            }
            if (isAdapterPositionUnknown()) {
                sb.append(" undefined adapter position");
            }
            if (this.itemView.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        public final void setIsRecyclable(boolean z) {
            this.mIsRecyclableCount = z ? this.mIsRecyclableCount - 1 : this.mIsRecyclableCount + 1;
            int i = this.mIsRecyclableCount;
            if (i < 0) {
                this.mIsRecyclableCount = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z && i == 1) {
                this.mFlags |= 16;
            } else if (z && this.mIsRecyclableCount == 0) {
                this.mFlags &= -17;
            }
        }

        public final boolean isRecyclable() {
            return (this.mFlags & 16) == 0 && !android.support.v4.view.t.ai(this.itemView);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean shouldBeKeptAsChild() {
            return (this.mFlags & 16) != 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean doesTransientStatePreventRecycling() {
            return (this.mFlags & 16) == 0 && android.support.v4.view.t.ai(this.itemView);
        }

        boolean isUpdated() {
            return (this.mFlags & 2) != 0;
        }
    }

    boolean a(v vVar, int i2) {
        if (oH()) {
            vVar.mPendingAccessibilityState = i2;
            this.amN.add(vVar);
            return false;
        }
        android.support.v4.view.t.r(vVar.itemView, i2);
        return true;
    }

    void oZ() {
        int i2;
        for (int size = this.amN.size() - 1; size >= 0; size--) {
            v vVar = this.amN.get(size);
            if (vVar.itemView.getParent() == this && !vVar.shouldIgnore() && (i2 = vVar.mPendingAccessibilityState) != -1) {
                android.support.v4.view.t.r(vVar.itemView, i2);
                vVar.mPendingAccessibilityState = -1;
            }
        }
        this.amN.clear();
    }

    int k(v vVar) {
        if (vVar.hasAnyOfTheFlags(524) || !vVar.isBound()) {
            return -1;
        }
        return this.alI.dy(vVar.mPosition);
    }

    void a(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + om());
        }
        Resources resources = getContext().getResources();
        new af(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(android.support.v7.e.a.C0033a.fastscroll_default_thickness), resources.getDimensionPixelSize(android.support.v7.e.a.C0033a.fastscroll_minimum_range), resources.getDimensionPixelOffset(android.support.v7.e.a.C0033a.fastscroll_margin));
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().setNestedScrollingEnabled(z);
    }

    @Override // android.view.View, android.support.v4.view.h
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().isNestedScrollingEnabled();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i2) {
        return getScrollingChildHelper().startNestedScroll(i2);
    }

    public boolean E(int i2, int i3) {
        return getScrollingChildHelper().E(i2, i3);
    }

    @Override // android.view.View, android.support.v4.view.h
    public void stopNestedScroll() {
        getScrollingChildHelper().stopNestedScroll();
    }

    public void bR(int i2) {
        getScrollingChildHelper().bR(i2);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().hasNestedScrollingParent();
    }

    public boolean bQ(int i2) {
        return getScrollingChildHelper().bQ(i2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return getScrollingChildHelper().dispatchNestedScroll(i2, i3, i4, i5, iArr);
    }

    public boolean a(int i2, int i3, int i4, int i5, int[] iArr, int i6) {
        return getScrollingChildHelper().a(i2, i3, i4, i5, iArr, i6);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().dispatchNestedPreScroll(i2, i3, iArr, iArr2);
    }

    public boolean a(int i2, int i3, int[] iArr, int[] iArr2, int i4) {
        return getScrollingChildHelper().a(i2, i3, iArr, iArr2, i4);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f2, float f3, boolean z) {
        return getScrollingChildHelper().dispatchNestedFling(f2, f3, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f2, float f3) {
        return getScrollingChildHelper().dispatchNestedPreFling(f2, f3);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        final Rect ajM;
        v ano;
        boolean anp;
        boolean anq;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.ajM = new Rect();
            this.anp = true;
            this.anq = false;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.ajM = new Rect();
            this.anp = true;
            this.anq = false;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.ajM = new Rect();
            this.anp = true;
            this.anq = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.ajM = new Rect();
            this.anp = true;
            this.anq = false;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.LayoutParams) layoutParams);
            this.ajM = new Rect();
            this.anp = true;
            this.anq = false;
        }

        public boolean pr() {
            return this.ano.isInvalid();
        }

        public boolean ps() {
            return this.ano.isRemoved();
        }

        public boolean pt() {
            return this.ano.isUpdated();
        }

        public int pu() {
            return this.ano.getLayoutPosition();
        }
    }

    public static abstract class c {
        public void onChanged() {
        }

        public void onItemRangeChanged(int i, int i2) {
        }

        public void onItemRangeInserted(int i, int i2) {
        }

        public void onItemRangeMoved(int i, int i2, int i3) {
        }

        public void onItemRangeRemoved(int i, int i2) {
        }

        public void onItemRangeChanged(int i, int i2, Object obj) {
            onItemRangeChanged(i, i2);
        }
    }

    public static abstract class r {
        private RecyclerView aiY;
        private i alu;
        private int anG;
        private boolean anH;
        private boolean anI;
        private View anJ;
        private final a anK;

        protected abstract void a(int i, int i2, s sVar, a aVar);

        protected abstract void a(View view, s sVar, a aVar);

        protected abstract void onStop();

        public void em(int i) {
            this.anG = i;
        }

        protected final void stop() {
            if (this.anI) {
                this.anI = false;
                onStop();
                this.aiY.amB.anG = -1;
                this.anJ = null;
                this.anG = -1;
                this.anH = false;
                this.alu.a(this);
                this.alu = null;
                this.aiY = null;
            }
        }

        public boolean pB() {
            return this.anH;
        }

        public boolean isRunning() {
            return this.anI;
        }

        public int pC() {
            return this.anG;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void aO(int i, int i2) {
            RecyclerView recyclerView = this.aiY;
            if (!this.anI || this.anG == -1 || recyclerView == null) {
                stop();
            }
            this.anH = false;
            View view = this.anJ;
            if (view != null) {
                if (cC(view) == this.anG) {
                    a(this.anJ, recyclerView.amB, this.anK);
                    this.anK.l(recyclerView);
                    stop();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.anJ = null;
                }
            }
            if (this.anI) {
                a(i, i2, recyclerView.amB, this.anK);
                boolean zPD = this.anK.pD();
                this.anK.l(recyclerView);
                if (zPD) {
                    if (this.anI) {
                        this.anH = true;
                        recyclerView.amy.pK();
                    } else {
                        stop();
                    }
                }
            }
        }

        public int cC(View view) {
            return this.aiY.cc(view);
        }

        protected void cd(View view) {
            if (cC(view) == pC()) {
                this.anJ = view;
            }
        }

        public static class a {
            private int anL;
            private int anM;
            private int anN;
            private boolean anO;
            private int anP;
            private int mDuration;
            private Interpolator mInterpolator;

            boolean pD() {
                return this.anN >= 0;
            }

            void l(RecyclerView recyclerView) {
                int i = this.anN;
                if (i >= 0) {
                    this.anN = -1;
                    recyclerView.dX(i);
                    this.anO = false;
                } else {
                    if (this.anO) {
                        validate();
                        if (this.mInterpolator == null) {
                            if (this.mDuration == Integer.MIN_VALUE) {
                                recyclerView.amy.smoothScrollBy(this.anL, this.anM);
                            } else {
                                recyclerView.amy.r(this.anL, this.anM, this.mDuration);
                            }
                        } else {
                            recyclerView.amy.a(this.anL, this.anM, this.mDuration, this.mInterpolator);
                        }
                        this.anP++;
                        if (this.anP > 10) {
                            Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                        }
                        this.anO = false;
                        return;
                    }
                    this.anP = 0;
                }
            }

            private void validate() {
                if (this.mInterpolator != null && this.mDuration < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.mDuration < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }
        }
    }

    static class b extends Observable<c> {
        b() {
        }

        public boolean hasObservers() {
            return !this.mObservers.isEmpty();
        }

        public void notifyChanged() {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((c) this.mObservers.get(size)).onChanged();
            }
        }

        public void notifyItemRangeChanged(int i, int i2) {
            notifyItemRangeChanged(i, i2, null);
        }

        public void notifyItemRangeChanged(int i, int i2, Object obj) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((c) this.mObservers.get(size)).onItemRangeChanged(i, i2, obj);
            }
        }

        public void notifyItemRangeInserted(int i, int i2) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((c) this.mObservers.get(size)).onItemRangeInserted(i, i2);
            }
        }

        public void notifyItemRangeRemoved(int i, int i2) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((c) this.mObservers.get(size)).onItemRangeRemoved(i, i2);
            }
        }

        public void notifyItemMoved(int i, int i2) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((c) this.mObservers.get(size)).onItemRangeMoved(i, i2, 1);
            }
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: android.support.v7.widget.RecyclerView.SavedState.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: el, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        Parcelable anF;

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.anF = parcel.readParcelable(classLoader == null ? i.class.getClassLoader() : classLoader);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.support.v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.anF, 0);
        }

        void a(SavedState savedState) {
            this.anF = savedState.anF;
        }
    }

    public static class s {
        private SparseArray<Object> anQ;
        int aob;
        long aoc;
        int aod;
        int aoe;
        int aof;
        private int anG = -1;
        int anR = 0;
        int anS = 0;
        int anT = 1;
        int anU = 0;
        boolean anV = false;
        boolean anW = false;
        boolean anX = false;
        boolean anY = false;
        boolean anZ = false;
        boolean aoa = false;

        void en(int i) {
            if ((this.anT & i) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.anT));
        }

        void c(a aVar) {
            this.anT = 1;
            this.anU = aVar.getItemCount();
            this.anW = false;
            this.anX = false;
            this.anY = false;
        }

        public boolean pE() {
            return this.anW;
        }

        public boolean pF() {
            return this.aoa;
        }

        public int pG() {
            return this.anG;
        }

        public boolean pH() {
            return this.anG != -1;
        }

        public int getItemCount() {
            return this.anW ? this.anR - this.anS : this.anU;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.anG + ", mData=" + this.anQ + ", mItemCount=" + this.anU + ", mIsMeasuring=" + this.anY + ", mPreviousLayoutItemCount=" + this.anR + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.anS + ", mStructureChanged=" + this.anV + ", mInPreLayout=" + this.anW + ", mRunSimpleAnimations=" + this.anZ + ", mRunPredictiveAnimations=" + this.aoa + '}';
        }
    }

    private class g implements f.b {
        g() {
        }

        @Override // android.support.v7.widget.RecyclerView.f.b
        public void o(v vVar) {
            vVar.setIsRecyclable(true);
            if (vVar.mShadowedHolder != null && vVar.mShadowingHolder == null) {
                vVar.mShadowedHolder = null;
            }
            vVar.mShadowingHolder = null;
            if (vVar.shouldBeKeptAsChild() || RecyclerView.this.bW(vVar.itemView) || !vVar.isTmpDetached()) {
                return;
            }
            RecyclerView.this.removeDetachedView(vVar.itemView, false);
        }
    }

    public static abstract class f {
        private b amS = null;
        private ArrayList<a> amT = new ArrayList<>();
        private long amU = 120;
        private long amV = 120;
        private long amW = 250;
        private long amX = 250;

        public interface a {
            void ph();
        }

        interface b {
            void o(v vVar);
        }

        public abstract boolean a(v vVar, v vVar2, c cVar, c cVar2);

        public abstract void e(v vVar);

        public abstract boolean f(v vVar, c cVar, c cVar2);

        public abstract boolean g(v vVar, c cVar, c cVar2);

        public abstract boolean h(v vVar, c cVar, c cVar2);

        public boolean i(v vVar) {
            return true;
        }

        public abstract boolean isRunning();

        public abstract void nm();

        public abstract void no();

        public void o(v vVar) {
        }

        public long pb() {
            return this.amW;
        }

        public long pc() {
            return this.amU;
        }

        public long pd() {
            return this.amV;
        }

        public long pe() {
            return this.amX;
        }

        void a(b bVar) {
            this.amS = bVar;
        }

        public c a(s sVar, v vVar, int i, List<Object> list) {
            return pg().p(vVar);
        }

        public c a(s sVar, v vVar) {
            return pg().p(vVar);
        }

        static int m(v vVar) {
            int i = vVar.mFlags & 14;
            if (vVar.isInvalid()) {
                return 4;
            }
            if ((i & 4) != 0) {
                return i;
            }
            int oldPosition = vVar.getOldPosition();
            int adapterPosition = vVar.getAdapterPosition();
            return (oldPosition == -1 || adapterPosition == -1 || oldPosition == adapterPosition) ? i : i | 2048;
        }

        public final void n(v vVar) {
            o(vVar);
            b bVar = this.amS;
            if (bVar != null) {
                bVar.o(vVar);
            }
        }

        public boolean a(v vVar, List<Object> list) {
            return i(vVar);
        }

        public final void pf() {
            int size = this.amT.size();
            for (int i = 0; i < size; i++) {
                this.amT.get(i).ph();
            }
            this.amT.clear();
        }

        public c pg() {
            return new c();
        }

        public static class c {
            public int bottom;
            public int left;
            public int right;
            public int top;

            public c p(v vVar) {
                return b(vVar, 0);
            }

            public c b(v vVar, int i) {
                View view = vVar.itemView;
                this.left = view.getLeft();
                this.top = view.getTop();
                this.right = view.getRight();
                this.bottom = view.getBottom();
                return this;
            }
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i2, int i3) {
        d dVar = this.amJ;
        if (dVar == null) {
            return super.getChildDrawingOrder(i2, i3);
        }
        return dVar.aI(i2, i3);
    }

    private android.support.v4.view.j getScrollingChildHelper() {
        if (this.amL == null) {
            this.amL = new android.support.v4.view.j(this);
        }
        return this.amL;
    }
}
