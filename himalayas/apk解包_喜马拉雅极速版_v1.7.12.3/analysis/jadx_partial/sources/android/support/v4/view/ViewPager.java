package android.support.v4.view;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import com.coloros.mcssdk.mode.Message;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ViewPager extends ViewGroup {
    static final int[] MQ = {R.attr.layout_gravity};
    private static final Comparator<b> MS = new Comparator<b>() { // from class: android.support.v4.view.ViewPager.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            return bVar.position - bVar2.position;
        }
    };
    private static final Interpolator MT = new Interpolator() { // from class: android.support.v4.view.ViewPager.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f2) {
            float f3 = f2 - 1.0f;
            return (f3 * f3 * f3 * f3 * f3) + 1.0f;
        }
    };
    private static final h NL = new h();
    private boolean Cd;
    private int MR;
    private final b MU;
    o MV;
    int MW;
    private int MX;
    private Parcelable MY;
    private ClassLoader MZ;
    private boolean NA;
    private boolean NB;
    private int NC;
    private List<e> ND;
    private e NE;
    private e NF;
    private List<d> NG;
    private f NH;
    private int NI;
    private int NJ;
    private ArrayList<View> NK;
    private final Runnable NM;
    private Scroller Na;
    private boolean Nb;
    private g Nc;
    private int Nd;
    private Drawable Ne;
    private int Nf;
    private int Ng;
    private float Nh;
    private float Ni;
    private int Nj;
    private int Nk;
    private boolean Nl;
    private boolean Nm;
    private int Nn;
    private boolean No;
    private int Np;
    private int Nq;
    private int Nr;
    private int Ns;
    private int Nt;
    private int Nu;
    private boolean Nv;
    private long Nw;
    private EdgeEffect Nx;
    private EdgeEffect Ny;
    private boolean Nz;
    private final ArrayList<b> lj;
    private final Rect lp;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private boolean mIsBeingDragged;
    private float mLastMotionX;
    private float mLastMotionY;
    private VelocityTracker mN;
    private int mO;
    private int mTouchSlop;
    private int sy;

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface a {
    }

    public interface d {
        void a(ViewPager viewPager, o oVar, o oVar2);
    }

    public interface e {
        void onPageScrollStateChanged(int i);

        void onPageScrolled(int i, float f, int i2);

        void onPageSelected(int i);
    }

    public interface f {
        void h(View view, float f);
    }

    static class b {
        boolean NO;
        float NP;
        float jL;
        Object object;
        int position;

        b() {
        }
    }

    public ViewPager(Context context) {
        super(context);
        this.lj = new ArrayList<>();
        this.MU = new b();
        this.lp = new Rect();
        this.MX = -1;
        this.MY = null;
        this.MZ = null;
        this.Nh = -3.4028235E38f;
        this.Ni = Float.MAX_VALUE;
        this.Nn = 1;
        this.mO = -1;
        this.Nz = true;
        this.NA = false;
        this.NM = new Runnable() { // from class: android.support.v4.view.ViewPager.3
            @Override // java.lang.Runnable
            public void run() {
                ViewPager.this.setScrollState(0);
                ViewPager.this.hJ();
            }
        };
        this.sy = 0;
        hG();
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.lj = new ArrayList<>();
        this.MU = new b();
        this.lp = new Rect();
        this.MX = -1;
        this.MY = null;
        this.MZ = null;
        this.Nh = -3.4028235E38f;
        this.Ni = Float.MAX_VALUE;
        this.Nn = 1;
        this.mO = -1;
        this.Nz = true;
        this.NA = false;
        this.NM = new Runnable() { // from class: android.support.v4.view.ViewPager.3
            @Override // java.lang.Runnable
            public void run() {
                ViewPager.this.setScrollState(0);
                ViewPager.this.hJ();
            }
        };
        this.sy = 0;
        hG();
    }

    void hG() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.Na = new Scroller(context, MT);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        this.Nr = (int) (400.0f * f2);
        this.Ns = viewConfiguration.getScaledMaximumFlingVelocity();
        this.Nx = new EdgeEffect(context);
        this.Ny = new EdgeEffect(context);
        this.Nt = (int) (25.0f * f2);
        this.Nu = (int) (2.0f * f2);
        this.Np = (int) (f2 * 16.0f);
        t.a(this, new c());
        if (t.ak(this) == 0) {
            t.r(this, 1);
        }
        t.a(this, new n() { // from class: android.support.v4.view.ViewPager.4
            private final Rect lp = new Rect();

            @Override // android.support.v4.view.n
            public ab a(View view, ab abVar) {
                ab abVarA = t.a(view, abVar);
                if (abVarA.isConsumed()) {
                    return abVarA;
                }
                Rect rect = this.lp;
                rect.left = abVarA.getSystemWindowInsetLeft();
                rect.top = abVarA.getSystemWindowInsetTop();
                rect.right = abVarA.getSystemWindowInsetRight();
                rect.bottom = abVarA.getSystemWindowInsetBottom();
                int childCount = ViewPager.this.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    ab abVarB = t.b(ViewPager.this.getChildAt(i), abVarA);
                    rect.left = Math.min(abVarB.getSystemWindowInsetLeft(), rect.left);
                    rect.top = Math.min(abVarB.getSystemWindowInsetTop(), rect.top);
                    rect.right = Math.min(abVarB.getSystemWindowInsetRight(), rect.right);
                    rect.bottom = Math.min(abVarB.getSystemWindowInsetBottom(), rect.bottom);
                }
                return abVarA.j(rect.left, rect.top, rect.right, rect.bottom);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.NM);
        Scroller scroller = this.Na;
        if (scroller != null && !scroller.isFinished()) {
            this.Na.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    void setScrollState(int i) {
        if (this.sy == i) {
            return;
        }
        this.sy = i;
        if (this.NH != null) {
            Y(i != 0);
        }
        bZ(i);
    }

    public void setAdapter(o oVar) {
        o oVar2 = this.MV;
        if (oVar2 != null) {
            oVar2.a(null);
            this.MV.k(this);
            for (int i = 0; i < this.lj.size(); i++) {
                b bVar = this.lj.get(i);
                this.MV.a((ViewGroup) this, bVar.position, bVar.object);
            }
            this.MV.l(this);
            this.lj.clear();
            hH();
            this.MW = 0;
            scrollTo(0, 0);
        }
        o oVar3 = this.MV;
        this.MV = oVar;
        this.MR = 0;
        if (this.MV != null) {
            if (this.Nc == null) {
                this.Nc = new g();
            }
            this.MV.a(this.Nc);
            this.Nm = false;
            boolean z = this.Nz;
            this.Nz = true;
            this.MR = this.MV.getCount();
            if (this.MX >= 0) {
                this.MV.a(this.MY, this.MZ);
                a(this.MX, false, true);
                this.MX = -1;
                this.MY = null;
                this.MZ = null;
            } else if (!z) {
                hJ();
            } else {
                requestLayout();
            }
        }
        List<d> list = this.NG;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.NG.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.NG.get(i2).a(this, oVar3, oVar);
        }
    }

    private void hH() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((LayoutParams) getChildAt(i).getLayoutParams()).NQ) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    public o getAdapter() {
        return this.MV;
    }

    public void a(d dVar) {
        if (this.NG == null) {
            this.NG = new ArrayList();
        }
        this.NG.add(dVar);
    }

    public void b(d dVar) {
        List<d> list = this.NG;
        if (list != null) {
            list.remove(dVar);
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public void setCurrentItem(int i) {
        this.Nm = false;
        a(i, !this.Nz, false);
    }

    public void setCurrentItem(int i, boolean z) {
        this.Nm = false;
        a(i, z, false);
    }

    public int getCurrentItem() {
        return this.MW;
    }

    void a(int i, boolean z, boolean z2) {
        a(i, z, z2, 0);
    }

    void a(int i, boolean z, boolean z2, int i2) {
        o oVar = this.MV;
        if (oVar == null || oVar.getCount() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z2 && this.MW == i && this.lj.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i >= this.MV.getCount()) {
            i = this.MV.getCount() - 1;
        }
        int i3 = this.Nn;
        int i4 = this.MW;
        if (i > i4 + i3 || i < i4 - i3) {
            for (int i5 = 0; i5 < this.lj.size(); i5++) {
                this.lj.get(i5).NO = true;
            }
        }
        boolean z3 = this.MW != i;
        if (this.Nz) {
            this.MW = i;
            if (z3) {
                bY(i);
            }
            requestLayout();
            return;
        }
        bV(i);
        a(i, z, i2, z3);
    }

    private void a(int i, boolean z, int i2, boolean z2) {
        b bVarBW = bW(i);
        int clientWidth = bVarBW != null ? (int) (getClientWidth() * Math.max(this.Nh, Math.min(bVarBW.jL, this.Ni))) : 0;
        if (z) {
            f(clientWidth, 0, i2);
            if (z2) {
                bY(i);
                return;
            }
            return;
        }
        if (z2) {
            bY(i);
        }
        X(false);
        scrollTo(clientWidth, 0);
        bX(clientWidth);
    }

    @Deprecated
    public void setOnPageChangeListener(e eVar) {
        this.NE = eVar;
    }

    public void a(e eVar) {
        if (this.ND == null) {
            this.ND = new ArrayList();
        }
        this.ND.add(eVar);
    }

    public void b(e eVar) {
        List<e> list = this.ND;
        if (list != null) {
            list.remove(eVar);
        }
    }

    public void setPageTransformer(boolean z, f fVar) {
        setPageTransformer(z, fVar, 2);
    }

    public void setPageTransformer(boolean z, f fVar, int i) {
        boolean z2 = fVar != null;
        boolean z3 = z2 != (this.NH != null);
        this.NH = fVar;
        setChildrenDrawingOrderEnabled(z2);
        if (z2) {
            this.NJ = z ? 2 : 1;
            this.NI = i;
        } else {
            this.NJ = 0;
        }
        if (z3) {
            hJ();
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        if (this.NJ == 2) {
            i2 = (i - 1) - i2;
        }
        return ((LayoutParams) this.NK.get(i2).getLayoutParams()).NS;
    }

    e c(e eVar) {
        e eVar2 = this.NF;
        this.NF = eVar;
        return eVar2;
    }

    public int getOffscreenPageLimit() {
        return this.Nn;
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.Nn) {
            this.Nn = i;
            hJ();
        }
    }

    public void setPageMargin(int i) {
        int i2 = this.Nd;
        this.Nd = i;
        int width = getWidth();
        i(width, width, i, i2);
        requestLayout();
    }

    public int getPageMargin() {
        return this.Nd;
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.Ne = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(android.support.v4.content.a.k(getContext(), i));
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.Ne;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.Ne;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    float y(float f2) {
        return (float) Math.sin((f2 - 0.5f) * 0.47123894f);
    }

    void f(int i, int i2, int i3) {
        int scrollX;
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.Na;
        if ((scroller == null || scroller.isFinished()) ? false : true) {
            int currX = this.Nb ? this.Na.getCurrX() : this.Na.getStartX();
            this.Na.abortAnimation();
            setScrollingCacheEnabled(false);
            scrollX = currX;
        } else {
            scrollX = getScrollX();
        }
        int scrollY = getScrollY();
        int i4 = i - scrollX;
        int i5 = i2 - scrollY;
        if (i4 == 0 && i5 == 0) {
            X(false);
            hJ();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i6 = clientWidth / 2;
        float f2 = clientWidth;
        float f3 = i6;
        float fY = f3 + (y(Math.min(1.0f, (Math.abs(i4) * 1.0f) / f2)) * f3);
        int iAbs2 = Math.abs(i3);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fY / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i4) / ((f2 * this.MV.bU(this.MW)) + this.Nd)) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, 600);
        this.Nb = false;
        this.Na.startScroll(scrollX, scrollY, i4, i5, iMin);
        t.aj(this);
    }

    b F(int i, int i2) {
        b bVar = new b();
        bVar.position = i;
        bVar.object = this.MV.b(this, i);
        bVar.NP = this.MV.bU(i);
        if (i2 < 0 || i2 >= this.lj.size()) {
            this.lj.add(bVar);
        } else {
            this.lj.add(i2, bVar);
        }
        return bVar;
    }

    void hI() {
        int count = this.MV.getCount();
        this.MR = count;
        boolean z = this.lj.size() < (this.Nn * 2) + 1 && this.lj.size() < count;
        int iMax = this.MW;
        int i = 0;
        boolean z2 = false;
        while (i < this.lj.size()) {
            b bVar = this.lj.get(i);
            int iAt = this.MV.at(bVar.object);
            if (iAt != -1) {
                if (iAt == -2) {
                    this.lj.remove(i);
                    i--;
                    if (!z2) {
                        this.MV.k(this);
                        z2 = true;
                    }
                    this.MV.a((ViewGroup) this, bVar.position, bVar.object);
                    if (this.MW == bVar.position) {
                        iMax = Math.max(0, Math.min(this.MW, count - 1));
                        z = true;
                    } else {
                        z = true;
                    }
                } else if (bVar.position != iAt) {
                    if (bVar.position == this.MW) {
                        iMax = iAt;
                    }
                    bVar.position = iAt;
                    z = true;
                }
            }
            i++;
        }
        if (z2) {
            this.MV.l(this);
        }
        Collections.sort(this.lj, MS);
        if (z) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i2).getLayoutParams();
                if (!layoutParams.NQ) {
                    layoutParams.NP = 0.0f;
                }
            }
            a(iMax, false, true);
            requestLayout();
        }
    }

    void hJ() {
        bV(this.MW);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    void bV(int i) {
        b bVarBW;
        String hexString;
        b bVarF;
        b bVarAM;
        int i2 = this.MW;
        if (i2 != i) {
            bVarBW = bW(i2);
            this.MW = i;
        } else {
            bVarBW = null;
        }
        if (this.MV == null) {
            hK();
            return;
        }
        if (this.Nm) {
            hK();
            return;
        }
        if (getWindowToken() == null) {
            return;
        }
        this.MV.k(this);
        int i3 = this.Nn;
        int iMax = Math.max(0, this.MW - i3);
        int count = this.MV.getCount();
        int iMin = Math.min(count - 1, this.MW + i3);
        if (count != this.MR) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.MR + ", found: " + count + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.MV.getClass());
        }
        int i4 = 0;
        while (true) {
            if (i4 < this.lj.size()) {
                bVarF = this.lj.get(i4);
                if (bVarF.position >= this.MW) {
                    if (bVarF.position != this.MW) {
                        break;
                    } else {
                        break;
                    }
                }
                i4++;
            }
            bVarF = null;
            break;
        }
        if (bVarF == null && count > 0) {
            bVarF = F(this.MW, i4);
        }
        if (bVarF != null) {
            int i5 = i4 - 1;
            b bVar = i5 >= 0 ? this.lj.get(i5) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - bVarF.NP) + (getPaddingLeft() / clientWidth);
            int i6 = i5;
            int i7 = i4;
            float f2 = 0.0f;
            for (int i8 = this.MW - 1; i8 >= 0; i8--) {
                if (f2 >= paddingLeft && i8 < iMax) {
                    if (bVar == null) {
                        break;
                    }
                    if (i8 == bVar.position && !bVar.NO) {
                        this.lj.remove(i6);
                        this.MV.a((ViewGroup) this, i8, bVar.object);
                        i6--;
                        i7--;
                        bVar = i6 >= 0 ? this.lj.get(i6) : null;
                    }
                } else if (bVar != null && i8 == bVar.position) {
                    f2 += bVar.NP;
                    i6--;
                    bVar = i6 >= 0 ? this.lj.get(i6) : null;
                } else {
                    f2 += F(i8, i6 + 1).NP;
                    i7++;
                    bVar = i6 >= 0 ? this.lj.get(i6) : null;
                }
            }
            float f3 = bVarF.NP;
            int i9 = i7 + 1;
            if (f3 < 2.0f) {
                b bVar2 = i9 < this.lj.size() ? this.lj.get(i9) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i10 = this.MW;
                while (true) {
                    i10++;
                    if (i10 >= count) {
                        break;
                    }
                    if (f3 >= paddingRight && i10 > iMin) {
                        if (bVar2 == null) {
                            break;
                        }
                        if (i10 == bVar2.position && !bVar2.NO) {
                            this.lj.remove(i9);
                            this.MV.a((ViewGroup) this, i10, bVar2.object);
                            bVar2 = i9 < this.lj.size() ? this.lj.get(i9) : null;
                        }
                    } else if (bVar2 != null && i10 == bVar2.position) {
                        f3 += bVar2.NP;
                        i9++;
                        bVar2 = i9 < this.lj.size() ? this.lj.get(i9) : null;
                    } else {
                        b bVarF2 = F(i10, i9);
                        i9++;
                        f3 += bVarF2.NP;
                        bVar2 = i9 < this.lj.size() ? this.lj.get(i9) : null;
                    }
                }
            }
            a(bVarF, i7, bVarBW);
            this.MV.b((ViewGroup) this, this.MW, bVarF.object);
        }
        this.MV.l(this);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            layoutParams.NS = i11;
            if (!layoutParams.NQ && layoutParams.NP == 0.0f && (bVarAM = aM(childAt)) != null) {
                layoutParams.NP = bVarAM.NP;
                layoutParams.position = bVarAM.position;
            }
        }
        hK();
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            b bVarAN = viewFindFocus != null ? aN(viewFindFocus) : null;
            if (bVarAN == null || bVarAN.position != this.MW) {
                for (int i12 = 0; i12 < getChildCount(); i12++) {
                    View childAt2 = getChildAt(i12);
                    b bVarAM2 = aM(childAt2);
                    if (bVarAM2 != null && bVarAM2.position == this.MW && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    private void hK() {
        if (this.NJ != 0) {
            ArrayList<View> arrayList = this.NK;
            if (arrayList == null) {
                this.NK = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.NK.add(getChildAt(i));
            }
            Collections.sort(this.NK, NL);
        }
    }

    private void a(b bVar, int i, b bVar2) {
        b bVar3;
        b bVar4;
        int count = this.MV.getCount();
        int clientWidth = getClientWidth();
        float f2 = clientWidth > 0 ? this.Nd / clientWidth : 0.0f;
        if (bVar2 != null) {
            int i2 = bVar2.position;
            if (i2 < bVar.position) {
                float fBU = bVar2.jL + bVar2.NP + f2;
                int i3 = i2 + 1;
                int i4 = 0;
                while (i3 <= bVar.position && i4 < this.lj.size()) {
                    b bVar5 = this.lj.get(i4);
                    while (true) {
                        bVar4 = bVar5;
                        if (i3 <= bVar4.position || i4 >= this.lj.size() - 1) {
                            break;
                        }
                        i4++;
                        bVar5 = this.lj.get(i4);
                    }
                    while (i3 < bVar4.position) {
                        fBU += this.MV.bU(i3) + f2;
                        i3++;
                    }
                    bVar4.jL = fBU;
                    fBU += bVar4.NP + f2;
                    i3++;
                }
            } else if (i2 > bVar.position) {
                int size = this.lj.size() - 1;
                float fBU2 = bVar2.jL;
                while (true) {
                    i2--;
                    if (i2 < bVar.position || size < 0) {
                        break;
                    }
                    b bVar6 = this.lj.get(size);
                    while (true) {
                        bVar3 = bVar6;
                        if (i2 >= bVar3.position || size <= 0) {
                            break;
                        }
                        size--;
                        bVar6 = this.lj.get(size);
                    }
                    while (i2 > bVar3.position) {
                        fBU2 -= this.MV.bU(i2) + f2;
                        i2--;
                    }
                    fBU2 -= bVar3.NP + f2;
                    bVar3.jL = fBU2;
                }
            }
        }
        int size2 = this.lj.size();
        float fBU3 = bVar.jL;
        int i5 = bVar.position - 1;
        this.Nh = bVar.position == 0 ? bVar.jL : -3.4028235E38f;
        int i6 = count - 1;
        this.Ni = bVar.position == i6 ? (bVar.jL + bVar.NP) - 1.0f : Float.MAX_VALUE;
        int i7 = i - 1;
        while (i7 >= 0) {
            b bVar7 = this.lj.get(i7);
            while (i5 > bVar7.position) {
                fBU3 -= this.MV.bU(i5) + f2;
                i5--;
            }
            fBU3 -= bVar7.NP + f2;
            bVar7.jL = fBU3;
            if (bVar7.position == 0) {
                this.Nh = fBU3;
            }
            i7--;
            i5--;
        }
        float fBU4 = bVar.jL + bVar.NP + f2;
        int i8 = bVar.position + 1;
        int i9 = i + 1;
        while (i9 < size2) {
            b bVar8 = this.lj.get(i9);
            while (i8 < bVar8.position) {
                fBU4 += this.MV.bU(i8) + f2;
                i8++;
            }
            if (bVar8.position == i6) {
                this.Ni = (bVar8.NP + fBU4) - 1.0f;
            }
            bVar8.jL = fBU4;
            fBU4 += bVar8.NP + f2;
            i9++;
            i8++;
        }
        this.NA = false;
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: android.support.v4.view.ViewPager.SavedState.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ca, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        Parcelable NT;
        ClassLoader NU;
        int position;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.support.v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.position);
            parcel.writeParcelable(this.NT, i);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.position + "}";
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.position = parcel.readInt();
            this.NT = parcel.readParcelable(classLoader);
            this.NU = classLoader;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.position = this.MW;
        o oVar = this.MV;
        if (oVar != null) {
            savedState.NT = oVar.ge();
        }
        return savedState;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        o oVar = this.MV;
        if (oVar != null) {
            oVar.a(savedState.NT, savedState.NU);
            a(savedState.position, false, true);
        } else {
            this.MX = savedState.position;
            this.MY = savedState.NT;
            this.MZ = savedState.NU;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        layoutParams2.NQ |= aL(view);
        if (this.Cd) {
            if (layoutParams2 != null && layoutParams2.NQ) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            layoutParams2.NR = true;
            addViewInLayout(view, i, layoutParams);
            return;
        }
        super.addView(view, i, layoutParams);
    }

    private static boolean aL(View view) {
        return view.getClass().getAnnotation(a.class) != null;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.Cd) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    b aM(View view) {
        for (int i = 0; i < this.lj.size(); i++) {
            b bVar = this.lj.get(i);
            if (this.MV.a(view, bVar.object)) {
                return bVar;
            }
        }
        return null;
    }

    b aN(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent != this) {
                if (parent == null || !(parent instanceof View)) {
                    return null;
                }
                view = (View) parent;
            } else {
                return aM(view);
            }
        }
    }

    b bW(int i) {
        for (int i2 = 0; i2 < this.lj.size(); i2++) {
            b bVar = this.lj.get(i2);
            if (bVar.position == i) {
                return bVar;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Nz = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        int i3;
        int i4;
        int i5;
        setMeasuredDimension(getDefaultSize(0, i), getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.Nq = Math.min(measuredWidth / 10, this.Np);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int measuredHeight2 = measuredHeight;
        int measuredWidth2 = paddingLeft;
        int i6 = 0;
        while (true) {
            boolean z = true;
            int i7 = 1073741824;
            if (i6 >= childCount) {
                break;
            }
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8 && (layoutParams2 = (LayoutParams) childAt.getLayoutParams()) != null && layoutParams2.NQ) {
                int i8 = layoutParams2.gravity & 7;
                int i9 = layoutParams2.gravity & 112;
                boolean z2 = i9 == 48 || i9 == 80;
                if (i8 != 3 && i8 != 5) {
                    z = false;
                }
                int i10 = Integer.MIN_VALUE;
                if (z2) {
                    i10 = 1073741824;
                    i3 = Integer.MIN_VALUE;
                } else {
                    i3 = z ? 1073741824 : Integer.MIN_VALUE;
                }
                if (layoutParams2.width == -2) {
                    i4 = measuredWidth2;
                } else if (layoutParams2.width != -1) {
                    i4 = layoutParams2.width;
                    i10 = 1073741824;
                } else {
                    i4 = measuredWidth2;
                    i10 = 1073741824;
                }
                if (layoutParams2.height != -2) {
                    i5 = layoutParams2.height != -1 ? layoutParams2.height : measuredHeight2;
                } else {
                    i5 = measuredHeight2;
                    i7 = i3;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i4, i10), View.MeasureSpec.makeMeasureSpec(i5, i7));
                if (z2) {
                    measuredHeight2 -= childAt.getMeasuredHeight();
                } else if (z) {
                    measuredWidth2 -= childAt.getMeasuredWidth();
                }
            }
            i6++;
        }
        this.Nj = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
        this.Nk = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
        this.Cd = true;
        hJ();
        this.Cd = false;
        int childCount2 = getChildCount();
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if (childAt2.getVisibility() != 8 && ((layoutParams = (LayoutParams) childAt2.getLayoutParams()) == null || !layoutParams.NQ)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth2 * layoutParams.NP), 1073741824), this.Nk);
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.Nd;
            i(i, i3, i5, i5);
        }
    }

    private void i(int i, int i2, int i3, int i4) {
        if (i2 > 0 && !this.lj.isEmpty()) {
            if (!this.Na.isFinished()) {
                this.Na.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
                return;
            }
        }
        b bVarBW = bW(this.MW);
        int iMin = (int) ((bVarBW != null ? Math.min(bVarBW.jL, this.Ni) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            X(false);
            scrollTo(iMin, getScrollY());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        b bVarAM;
        int iMax;
        int iMax2;
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int measuredHeight = paddingBottom;
        int i7 = 0;
        int measuredHeight2 = paddingTop;
        int measuredWidth = paddingLeft;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.NQ) {
                    int i9 = layoutParams.gravity & 7;
                    int i10 = layoutParams.gravity & 112;
                    if (i9 == 1) {
                        iMax = Math.max((i5 - childAt.getMeasuredWidth()) / 2, measuredWidth);
                    } else if (i9 == 3) {
                        iMax = measuredWidth;
                        measuredWidth = childAt.getMeasuredWidth() + measuredWidth;
                    } else if (i9 != 5) {
                        iMax = measuredWidth;
                    } else {
                        iMax = (i5 - paddingRight) - childAt.getMeasuredWidth();
                        paddingRight += childAt.getMeasuredWidth();
                    }
                    if (i10 == 16) {
                        iMax2 = Math.max((i6 - childAt.getMeasuredHeight()) / 2, measuredHeight2);
                    } else if (i10 == 48) {
                        iMax2 = measuredHeight2;
                        measuredHeight2 = childAt.getMeasuredHeight() + measuredHeight2;
                    } else if (i10 != 80) {
                        iMax2 = measuredHeight2;
                    } else {
                        iMax2 = (i6 - measuredHeight) - childAt.getMeasuredHeight();
                        measuredHeight += childAt.getMeasuredHeight();
                    }
                    int i11 = iMax + scrollX;
                    childAt.layout(i11, iMax2, childAt.getMeasuredWidth() + i11, iMax2 + childAt.getMeasuredHeight());
                    i7++;
                }
            }
        }
        int i12 = (i5 - measuredWidth) - paddingRight;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt2 = getChildAt(i13);
            if (childAt2.getVisibility() != 8) {
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                if (!layoutParams2.NQ && (bVarAM = aM(childAt2)) != null) {
                    float f2 = i12;
                    int i14 = ((int) (bVarAM.jL * f2)) + measuredWidth;
                    if (layoutParams2.NR) {
                        layoutParams2.NR = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f2 * layoutParams2.NP), 1073741824), View.MeasureSpec.makeMeasureSpec((i6 - measuredHeight2) - measuredHeight, 1073741824));
                    }
                    childAt2.layout(i14, measuredHeight2, childAt2.getMeasuredWidth() + i14, childAt2.getMeasuredHeight() + measuredHeight2);
                }
            }
        }
        this.Nf = measuredHeight2;
        this.Ng = i6 - measuredHeight;
        this.NC = i7;
        if (this.Nz) {
            z2 = false;
            a(this.MW, false, 0, false);
        } else {
            z2 = false;
        }
        this.Nz = z2;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.Nb = true;
        if (!this.Na.isFinished() && this.Na.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.Na.getCurrX();
            int currY = this.Na.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
                if (!bX(currX)) {
                    this.Na.abortAnimation();
                    scrollTo(0, currY);
                }
            }
            t.aj(this);
            return;
        }
        X(true);
    }

    private boolean bX(int i) {
        if (this.lj.size() == 0) {
            if (this.Nz) {
                return false;
            }
            this.NB = false;
            onPageScrolled(0, 0.0f, 0);
            if (this.NB) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        b bVarHM = hM();
        int clientWidth = getClientWidth();
        int i2 = this.Nd;
        int i3 = clientWidth + i2;
        float f2 = clientWidth;
        int i4 = bVarHM.position;
        float f3 = ((i / f2) - bVarHM.jL) / (bVarHM.NP + (i2 / f2));
        this.NB = false;
        onPageScrolled(i4, f3, (int) (i3 * f3));
        if (this.NB) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    protected void onPageScrolled(int i, float f2, int i2) {
        int width;
        if (this.NC > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            int measuredWidth = paddingRight;
            int iMax = paddingLeft;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.NQ) {
                    int i4 = layoutParams.gravity & 7;
                    if (i4 == 1) {
                        width = iMax;
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, iMax);
                    } else if (i4 == 3) {
                        width = childAt.getWidth() + iMax;
                    } else if (i4 != 5) {
                        width = iMax;
                    } else {
                        int measuredWidth2 = (width2 - measuredWidth) - childAt.getMeasuredWidth();
                        measuredWidth += childAt.getMeasuredWidth();
                        width = iMax;
                        iMax = measuredWidth2;
                    }
                    int left = (iMax + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    iMax = width;
                }
            }
        }
        a(i, f2, i2);
        if (this.NH != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i5 = 0; i5 < childCount2; i5++) {
                View childAt2 = getChildAt(i5);
                if (!((LayoutParams) childAt2.getLayoutParams()).NQ) {
                    this.NH.h(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.NB = true;
    }

    private void a(int i, float f2, int i2) {
        e eVar = this.NE;
        if (eVar != null) {
            eVar.onPageScrolled(i, f2, i2);
        }
        List<e> list = this.ND;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                e eVar2 = this.ND.get(i3);
                if (eVar2 != null) {
                    eVar2.onPageScrolled(i, f2, i2);
                }
            }
        }
        e eVar3 = this.NF;
        if (eVar3 != null) {
            eVar3.onPageScrolled(i, f2, i2);
        }
    }

    private void bY(int i) {
        e eVar = this.NE;
        if (eVar != null) {
            eVar.onPageSelected(i);
        }
        List<e> list = this.ND;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar2 = this.ND.get(i2);
                if (eVar2 != null) {
                    eVar2.onPageSelected(i);
                }
            }
        }
        e eVar3 = this.NF;
        if (eVar3 != null) {
            eVar3.onPageSelected(i);
        }
    }

    private void bZ(int i) {
        e eVar = this.NE;
        if (eVar != null) {
            eVar.onPageScrollStateChanged(i);
        }
        List<e> list = this.ND;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar2 = this.ND.get(i2);
                if (eVar2 != null) {
                    eVar2.onPageScrollStateChanged(i);
                }
            }
        }
        e eVar3 = this.NF;
        if (eVar3 != null) {
            eVar3.onPageScrollStateChanged(i);
        }
    }

    private void X(boolean z) {
        boolean z2 = this.sy == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.Na.isFinished()) {
                this.Na.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.Na.getCurrX();
                int currY = this.Na.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        bX(currX);
                    }
                }
            }
        }
        this.Nm = false;
        boolean z3 = z2;
        for (int i = 0; i < this.lj.size(); i++) {
            b bVar = this.lj.get(i);
            if (bVar.NO) {
                bVar.NO = false;
                z3 = true;
            }
        }
        if (z3) {
            if (z) {
                t.postOnAnimation(this, this.NM);
            } else {
                this.NM.run();
            }
        }
    }

    private boolean i(float f2, float f3) {
        return (f2 < ((float) this.Nq) && f3 > 0.0f) || (f2 > ((float) (getWidth() - this.Nq)) && f3 < 0.0f);
    }

    private void Y(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.NI : 0, null);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            hL();
            return false;
        }
        if (action != 0) {
            if (this.mIsBeingDragged) {
                return true;
            }
            if (this.No) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.mInitialMotionX = x;
            this.mLastMotionX = x;
            float y = motionEvent.getY();
            this.mInitialMotionY = y;
            this.mLastMotionY = y;
            this.mO = motionEvent.getPointerId(0);
            this.No = false;
            this.Nb = true;
            this.Na.computeScrollOffset();
            if (this.sy == 2 && Math.abs(this.Na.getFinalX() - this.Na.getCurrX()) > this.Nu) {
                this.Na.abortAnimation();
                this.Nm = false;
                hJ();
                this.mIsBeingDragged = true;
                Z(true);
                setScrollState(1);
            } else {
                X(false);
                this.mIsBeingDragged = false;
            }
        } else if (action == 2) {
            int i = this.mO;
            if (i != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i);
                float x2 = motionEvent.getX(iFindPointerIndex);
                float f2 = x2 - this.mLastMotionX;
                float fAbs = Math.abs(f2);
                float y2 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y2 - this.mInitialMotionY);
                if (f2 != 0.0f && !i(this.mLastMotionX, f2) && a(this, false, (int) f2, (int) x2, (int) y2)) {
                    this.mLastMotionX = x2;
                    this.mLastMotionY = y2;
                    this.No = true;
                    return false;
                }
                if (fAbs > this.mTouchSlop && fAbs * 0.5f > fAbs2) {
                    this.mIsBeingDragged = true;
                    Z(true);
                    setScrollState(1);
                    this.mLastMotionX = f2 > 0.0f ? this.mInitialMotionX + this.mTouchSlop : this.mInitialMotionX - this.mTouchSlop;
                    this.mLastMotionY = y2;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > this.mTouchSlop) {
                    this.No = true;
                }
                if (this.mIsBeingDragged && z(x2)) {
                    t.aj(this);
                }
            }
        } else if (action == 6) {
            f(motionEvent);
        }
        if (this.mN == null) {
            this.mN = VelocityTracker.obtain();
        }
        this.mN.addMovement(motionEvent);
        return this.mIsBeingDragged;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00cf  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        o oVar;
        if (this.Nv) {
            return true;
        }
        boolean zHL = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (oVar = this.MV) == null || oVar.getCount() == 0) {
            return false;
        }
        if (this.mN == null) {
            this.mN = VelocityTracker.obtain();
        }
        this.mN.addMovement(motionEvent);
        switch (motionEvent.getAction() & 255) {
            case 0:
                this.Na.abortAnimation();
                this.Nm = false;
                hJ();
                float x = motionEvent.getX();
                this.mInitialMotionX = x;
                this.mLastMotionX = x;
                float y = motionEvent.getY();
                this.mInitialMotionY = y;
                this.mLastMotionY = y;
                this.mO = motionEvent.getPointerId(0);
                break;
            case 1:
                if (this.mIsBeingDragged) {
                    VelocityTracker velocityTracker = this.mN;
                    velocityTracker.computeCurrentVelocity(1000, this.Ns);
                    int xVelocity = (int) velocityTracker.getXVelocity(this.mO);
                    this.Nm = true;
                    int clientWidth = getClientWidth();
                    int scrollX = getScrollX();
                    b bVarHM = hM();
                    float f2 = clientWidth;
                    a(a(bVarHM.position, ((scrollX / f2) - bVarHM.jL) / (bVarHM.NP + (this.Nd / f2)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.mO)) - this.mInitialMotionX)), true, true, xVelocity);
                    zHL = hL();
                }
                break;
            case 2:
                if (!this.mIsBeingDragged) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.mO);
                    if (iFindPointerIndex == -1) {
                        zHL = hL();
                    } else {
                        float x2 = motionEvent.getX(iFindPointerIndex);
                        float fAbs = Math.abs(x2 - this.mLastMotionX);
                        float y2 = motionEvent.getY(iFindPointerIndex);
                        float fAbs2 = Math.abs(y2 - this.mLastMotionY);
                        if (fAbs > this.mTouchSlop && fAbs > fAbs2) {
                            this.mIsBeingDragged = true;
                            Z(true);
                            float f3 = this.mInitialMotionX;
                            this.mLastMotionX = x2 - f3 > 0.0f ? f3 + this.mTouchSlop : f3 - this.mTouchSlop;
                            this.mLastMotionY = y2;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                        if (this.mIsBeingDragged) {
                            zHL = false | z(motionEvent.getX(motionEvent.findPointerIndex(this.mO)));
                        }
                    }
                } else if (this.mIsBeingDragged) {
                    zHL = false | z(motionEvent.getX(motionEvent.findPointerIndex(this.mO)));
                }
                break;
            case 3:
                if (this.mIsBeingDragged) {
                    a(this.MW, true, 0, false);
                    zHL = hL();
                }
                break;
            case 5:
                int actionIndex = motionEvent.getActionIndex();
                this.mLastMotionX = motionEvent.getX(actionIndex);
                this.mO = motionEvent.getPointerId(actionIndex);
                break;
            case 6:
                f(motionEvent);
                this.mLastMotionX = motionEvent.getX(motionEvent.findPointerIndex(this.mO));
                break;
        }
        if (zHL) {
            t.aj(this);
        }
        return true;
    }

    private boolean hL() {
        this.mO = -1;
        hQ();
        this.Nx.onRelease();
        this.Ny.onRelease();
        return this.Nx.isFinished() || this.Ny.isFinished();
    }

    private void Z(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    private boolean z(float f2) {
        boolean z;
        boolean z2;
        float f3 = this.mLastMotionX - f2;
        this.mLastMotionX = f2;
        float scrollX = getScrollX() + f3;
        float clientWidth = getClientWidth();
        float f4 = this.Nh * clientWidth;
        float f5 = this.Ni * clientWidth;
        boolean z3 = false;
        b bVar = this.lj.get(0);
        ArrayList<b> arrayList = this.lj;
        b bVar2 = arrayList.get(arrayList.size() - 1);
        if (bVar.position != 0) {
            f4 = bVar.jL * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (bVar2.position != this.MV.getCount() - 1) {
            f5 = bVar2.jL * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f4) {
            if (z) {
                this.Nx.onPull(Math.abs(f4 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        } else if (scrollX > f5) {
            if (z2) {
                this.Ny.onPull(Math.abs(scrollX - f5) / clientWidth);
                z3 = true;
            }
            scrollX = f5;
        }
        int i = (int) scrollX;
        this.mLastMotionX += scrollX - i;
        scrollTo(i, getScrollY());
        bX(i);
        return z3;
    }

    private b hM() {
        int i;
        int clientWidth = getClientWidth();
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f2 = clientWidth > 0 ? this.Nd / clientWidth : 0.0f;
        b bVar = null;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        float f3 = 0.0f;
        float f4 = 0.0f;
        while (i2 < this.lj.size()) {
            b bVar2 = this.lj.get(i2);
            if (!z && bVar2.position != (i = i3 + 1)) {
                bVar2 = this.MU;
                bVar2.jL = f3 + f4 + f2;
                bVar2.position = i;
                bVar2.NP = this.MV.bU(bVar2.position);
                i2--;
            }
            f3 = bVar2.jL;
            float f5 = bVar2.NP + f3 + f2;
            if (!z && scrollX < f3) {
                return bVar;
            }
            if (scrollX < f5 || i2 == this.lj.size() - 1) {
                return bVar2;
            }
            i3 = bVar2.position;
            f4 = bVar2.NP;
            i2++;
            bVar = bVar2;
            z = false;
        }
        return bVar;
    }

    private int a(int i, float f2, int i2, int i3) {
        if (Math.abs(i3) <= this.Nt || Math.abs(i2) <= this.Nr) {
            i += (int) (f2 + (i >= this.MW ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.lj.size() <= 0) {
            return i;
        }
        b bVar = this.lj.get(0);
        ArrayList<b> arrayList = this.lj;
        return Math.max(bVar.position, Math.min(i, arrayList.get(arrayList.size() - 1).position));
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        o oVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (oVar = this.MV) != null && oVar.getCount() > 1)) {
            if (!this.Nx.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.Nh * width);
                this.Nx.setSize(height, width);
                zDraw = false | this.Nx.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.Ny.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.Ni + 1.0f)) * width2);
                this.Ny.setSize(height2, width2);
                zDraw |= this.Ny.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.Nx.finish();
            this.Ny.finish();
        }
        if (zDraw) {
            t.aj(this);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f2;
        float f3;
        super.onDraw(canvas);
        if (this.Nd <= 0 || this.Ne == null || this.lj.size() <= 0 || this.MV == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f4 = width;
        float f5 = this.Nd / f4;
        int i = 0;
        b bVar = this.lj.get(0);
        float f6 = bVar.jL;
        int size = this.lj.size();
        int i2 = bVar.position;
        int i3 = this.lj.get(size - 1).position;
        while (i2 < i3) {
            while (i2 > bVar.position && i < size) {
                i++;
                bVar = this.lj.get(i);
            }
            if (i2 == bVar.position) {
                f3 = (bVar.jL + bVar.NP) * f4;
                f2 = bVar.jL + bVar.NP + f5;
            } else {
                float fBU = this.MV.bU(i2);
                float f7 = (f6 + fBU) * f4;
                f2 = f6 + fBU + f5;
                f3 = f7;
            }
            if (this.Nd + f3 > scrollX) {
                this.Ne.setBounds(Math.round(f3), this.Nf, Math.round(this.Nd + f3), this.Ng);
                this.Ne.draw(canvas);
            }
            if (f3 > scrollX + width) {
                return;
            }
            i2++;
            f6 = f2;
            f5 = f5;
        }
    }

    public boolean hN() {
        if (this.mIsBeingDragged) {
            return false;
        }
        this.Nv = true;
        setScrollState(1);
        this.mLastMotionX = 0.0f;
        this.mInitialMotionX = 0.0f;
        VelocityTracker velocityTracker = this.mN;
        if (velocityTracker == null) {
            this.mN = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, 0.0f, 0.0f, 0);
        this.mN.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        this.Nw = jUptimeMillis;
        return true;
    }

    public void hO() {
        if (!this.Nv) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        if (this.MV != null) {
            VelocityTracker velocityTracker = this.mN;
            velocityTracker.computeCurrentVelocity(1000, this.Ns);
            int xVelocity = (int) velocityTracker.getXVelocity(this.mO);
            this.Nm = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            b bVarHM = hM();
            a(a(bVarHM.position, ((scrollX / clientWidth) - bVarHM.jL) / bVarHM.NP, xVelocity, (int) (this.mLastMotionX - this.mInitialMotionX)), true, true, xVelocity);
        }
        hQ();
        this.Nv = false;
    }

    public void A(float f2) {
        if (!this.Nv) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        if (this.MV == null) {
            return;
        }
        this.mLastMotionX += f2;
        float scrollX = getScrollX() - f2;
        float clientWidth = getClientWidth();
        float f3 = this.Nh * clientWidth;
        float f4 = this.Ni * clientWidth;
        b bVar = this.lj.get(0);
        ArrayList<b> arrayList = this.lj;
        b bVar2 = arrayList.get(arrayList.size() - 1);
        if (bVar.position != 0) {
            f3 = bVar.jL * clientWidth;
        }
        if (bVar2.position != this.MV.getCount() - 1) {
            f4 = bVar2.jL * clientWidth;
        }
        if (scrollX < f3) {
            scrollX = f3;
        } else if (scrollX > f4) {
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.mLastMotionX += scrollX - i;
        scrollTo(i, getScrollY());
        bX(i);
        MotionEvent motionEventObtain = MotionEvent.obtain(this.Nw, SystemClock.uptimeMillis(), 2, this.mLastMotionX, 0.0f, 0);
        this.mN.addMovement(motionEventObtain);
        motionEventObtain.recycle();
    }

    public boolean hP() {
        return this.Nv;
    }

    private void f(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mO) {
            int i = actionIndex == 0 ? 1 : 0;
            this.mLastMotionX = motionEvent.getX(i);
            this.mO = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.mN;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private void hQ() {
        this.mIsBeingDragged = false;
        this.No = false;
        VelocityTracker velocityTracker = this.mN;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mN = null;
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.Nl != z) {
            this.Nl = z;
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.MV == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.Nh));
        }
        return i > 0 && scrollX < ((int) (((float) clientWidth) * this.Ni));
    }

    protected boolean a(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && a(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || executeKeyEvent(keyEvent);
    }

    public boolean executeKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                switch (keyCode) {
                    case 21:
                        if (keyEvent.hasModifiers(2)) {
                            return hR();
                        }
                        return arrowScroll(17);
                    case 22:
                        if (keyEvent.hasModifiers(2)) {
                            return hS();
                        }
                        return arrowScroll(66);
                }
            }
            if (keyEvent.hasNoModifiers()) {
                return arrowScroll(2);
            }
            if (keyEvent.hasModifiers(1)) {
                return arrowScroll(1);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    public boolean arrowScroll(int i) {
        boolean z;
        View viewFindFocus = findFocus();
        boolean zHR = false;
        View view = null;
        if (viewFindFocus != this) {
            if (viewFindFocus != null) {
                ViewParent parent = viewFindFocus.getParent();
                while (true) {
                    if (!(parent instanceof ViewGroup)) {
                        z = false;
                        break;
                    }
                    if (parent == this) {
                        z = true;
                        break;
                    }
                    parent = parent.getParent();
                }
                if (z) {
                    view = viewFindFocus;
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(viewFindFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb.append(" => ");
                        sb.append(parent2.getClass().getSimpleName());
                    }
                    Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                }
            } else {
                view = viewFindFocus;
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i);
        if (viewFindNextFocus == null || viewFindNextFocus == view) {
            if (i == 17 || i == 1) {
                zHR = hR();
            } else if (i == 66 || i == 2) {
                zHR = hS();
            }
        } else if (i == 17) {
            int i2 = a(this.lp, viewFindNextFocus).left;
            int i3 = a(this.lp, view).left;
            if (view != null && i2 >= i3) {
                zHR = hR();
            } else {
                zHR = viewFindNextFocus.requestFocus();
            }
        } else if (i == 66) {
            int i4 = a(this.lp, viewFindNextFocus).left;
            int i5 = a(this.lp, view).left;
            if (view != null && i4 <= i5) {
                zHR = hS();
            } else {
                zHR = viewFindNextFocus.requestFocus();
            }
        }
        if (zHR) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return zHR;
    }

    private Rect a(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    boolean hR() {
        int i = this.MW;
        if (i <= 0) {
            return false;
        }
        setCurrentItem(i - 1, true);
        return true;
    }

    boolean hS() {
        o oVar = this.MV;
        if (oVar == null || this.MW >= oVar.getCount() - 1) {
            return false;
        }
        setCurrentItem(this.MW + 1, true);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        b bVarAM;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (bVarAM = aM(childAt)) != null && bVarAM.position == this.MW) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if (((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) || arrayList == null) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        b bVarAM;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (bVarAM = aM(childAt)) != null && bVarAM.position == this.MW) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        b bVarAM;
        int childCount = getChildCount();
        int i4 = -1;
        if ((i & 2) != 0) {
            i4 = childCount;
            i2 = 0;
            i3 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
        }
        while (i2 != i4) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (bVarAM = aM(childAt)) != null && bVarAM.position == this.MW && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        b bVarAM;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (bVarAM = aM(childAt)) != null && bVarAM.position == this.MW && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    class c extends android.support.v4.view.a {
        c() {
        }

        @Override // android.support.v4.view.a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(hT());
            if (accessibilityEvent.getEventType() != 4096 || ViewPager.this.MV == null) {
                return;
            }
            accessibilityEvent.setItemCount(ViewPager.this.MV.getCount());
            accessibilityEvent.setFromIndex(ViewPager.this.MW);
            accessibilityEvent.setToIndex(ViewPager.this.MW);
        }

        @Override // android.support.v4.view.a
        public void a(View view, android.support.v4.view.a.b bVar) {
            super.a(view, bVar);
            bVar.setClassName(ViewPager.class.getName());
            bVar.setScrollable(hT());
            if (ViewPager.this.canScrollHorizontally(1)) {
                bVar.addAction(Message.MESSAGE_BASE);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                bVar.addAction(8192);
            }
        }

        @Override // android.support.v4.view.a
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (i == 4096) {
                if (!ViewPager.this.canScrollHorizontally(1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.setCurrentItem(viewPager.MW + 1);
                return true;
            }
            if (i != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                return false;
            }
            ViewPager viewPager2 = ViewPager.this;
            viewPager2.setCurrentItem(viewPager2.MW - 1);
            return true;
        }

        private boolean hT() {
            return ViewPager.this.MV != null && ViewPager.this.MV.getCount() > 1;
        }
    }

    private class g extends DataSetObserver {
        g() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.hI();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.hI();
        }
    }

    public static class LayoutParams extends ViewGroup.LayoutParams {
        float NP;
        public boolean NQ;
        boolean NR;
        int NS;
        public int gravity;
        int position;

        public LayoutParams() {
            super(-1, -1);
            this.NP = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.NP = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.MQ);
            this.gravity = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static class h implements Comparator<View> {
        h() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            if (layoutParams.NQ != layoutParams2.NQ) {
                return layoutParams.NQ ? 1 : -1;
            }
            return layoutParams.position - layoutParams2.position;
        }
    }
}
