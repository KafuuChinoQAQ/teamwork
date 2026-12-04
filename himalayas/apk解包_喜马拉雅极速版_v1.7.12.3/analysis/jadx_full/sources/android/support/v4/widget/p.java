package android.support.v4.widget;

import android.content.Context;
import android.support.v4.view.t;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class p {
    private static final Interpolator MT = new Interpolator() { // from class: android.support.v4.widget.p.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    private boolean TA;
    private final ViewGroup TB;
    private int Tl;
    private float[] Tm;
    private float[] Tn;
    private float[] To;
    private float[] Tp;
    private int[] Tq;
    private int[] Tr;
    private int[] Ts;
    private int Tt;
    private float Tu;
    private float Tv;
    private int Tw;
    private int Tx;
    private final a Ty;
    private View Tz;
    private VelocityTracker mN;
    private int mTouchSlop;
    private OverScroller qq;
    private int mO = -1;
    private final Runnable TC = new Runnable() { // from class: android.support.v4.widget.p.2
        @Override // java.lang.Runnable
        public void run() {
            p.this.cF(0);
        }
    };

    public static abstract class a {
        public int C(View view) {
            return 0;
        }

        public void H(int i, int i2) {
        }

        public void I(int i, int i2) {
        }

        public void a(View view, float f, float f2) {
        }

        public void al(int i) {
        }

        public int cI(int i) {
            return i;
        }

        public boolean cv(int i) {
            return false;
        }

        public int d(View view, int i, int i2) {
            return 0;
        }

        public void d(View view, int i, int i2, int i3, int i4) {
        }

        public int e(View view, int i, int i2) {
            return 0;
        }

        public abstract boolean f(View view, int i);

        public void o(View view, int i) {
        }

        public int p(View view) {
            return 0;
        }
    }

    public static p a(ViewGroup viewGroup, a aVar) {
        return new p(viewGroup.getContext(), viewGroup, aVar);
    }

    public static p a(ViewGroup viewGroup, float f, a aVar) {
        p pVarA = a(viewGroup, aVar);
        pVarA.mTouchSlop = (int) (pVarA.mTouchSlop * (1.0f / f));
        return pVarA;
    }

    private p(Context context, ViewGroup viewGroup, a aVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.TB = viewGroup;
        this.Ty = aVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.Tw = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.Tu = viewConfiguration.getScaledMaximumFlingVelocity();
        this.Tv = viewConfiguration.getScaledMinimumFlingVelocity();
        this.qq = new OverScroller(context, MT);
    }

    public void Q(float f) {
        this.Tv = f;
    }

    public int iV() {
        return this.Tl;
    }

    public void cB(int i) {
        this.Tx = i;
    }

    public int iW() {
        return this.Tw;
    }

    public void y(View view, int i) {
        if (view.getParent() != this.TB) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.TB + ")");
        }
        this.Tz = view;
        this.mO = i;
        this.Ty.o(view, i);
        cF(1);
    }

    public View iX() {
        return this.Tz;
    }

    public int getTouchSlop() {
        return this.mTouchSlop;
    }

    public void cancel() {
        this.mO = -1;
        iY();
        VelocityTracker velocityTracker = this.mN;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mN = null;
        }
    }

    public void abort() {
        cancel();
        if (this.Tl == 2) {
            int currX = this.qq.getCurrX();
            int currY = this.qq.getCurrY();
            this.qq.abortAnimation();
            int currX2 = this.qq.getCurrX();
            int currY2 = this.qq.getCurrY();
            this.Ty.d(this.Tz, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        cF(0);
    }

    public boolean k(View view, int i, int i2) {
        this.Tz = view;
        this.mO = -1;
        boolean zK = k(i, i2, 0, 0);
        if (!zK && this.Tl == 0 && this.Tz != null) {
            this.Tz = null;
        }
        return zK;
    }

    public boolean M(int i, int i2) {
        if (!this.TA) {
            throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
        }
        return k(i, i2, (int) this.mN.getXVelocity(this.mO), (int) this.mN.getYVelocity(this.mO));
    }

    private boolean k(int i, int i2, int i3, int i4) {
        int left = this.Tz.getLeft();
        int top = this.Tz.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.qq.abortAnimation();
            cF(0);
            return false;
        }
        this.qq.startScroll(left, top, i5, i6, i(this.Tz, i5, i6, i3, i4));
        cF(2);
        return true;
    }

    private int i(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int iJ = j(i3, (int) this.Tv, (int) this.Tu);
        int iJ2 = j(i4, (int) this.Tv, (int) this.Tu);
        int iAbs = Math.abs(i);
        int iAbs2 = Math.abs(i2);
        int iAbs3 = Math.abs(iJ);
        int iAbs4 = Math.abs(iJ2);
        int i5 = iAbs3 + iAbs4;
        int i6 = iAbs + iAbs2;
        if (iJ != 0) {
            f = iAbs3;
            f2 = i5;
        } else {
            f = iAbs;
            f2 = i6;
        }
        float f5 = f / f2;
        if (iJ2 != 0) {
            f3 = iAbs4;
            f4 = i5;
        } else {
            f3 = iAbs2;
            f4 = i6;
        }
        return (int) ((i(i, iJ, this.Ty.C(view)) * f5) + (i(i2, iJ2, this.Ty.p(view)) * (f3 / f4)));
    }

    private int i(int i, int i2, int i3) {
        int iAbs;
        if (i == 0) {
            return 0;
        }
        int width = this.TB.getWidth();
        float f = width / 2;
        float fY = f + (y(Math.min(1.0f, Math.abs(i) / width)) * f);
        int iAbs2 = Math.abs(i2);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fY / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(iAbs, 600);
    }

    private int j(int i, int i2, int i3) {
        int iAbs = Math.abs(i);
        if (iAbs < i2) {
            return 0;
        }
        if (iAbs > i3) {
            return i > 0 ? i3 : -i3;
        }
        return i;
    }

    private float e(float f, float f2, float f3) {
        float fAbs = Math.abs(f);
        if (fAbs < f2) {
            return 0.0f;
        }
        if (fAbs > f3) {
            return f > 0.0f ? f3 : -f3;
        }
        return f;
    }

    private float y(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    public boolean ae(boolean z) {
        if (this.Tl == 2) {
            boolean zComputeScrollOffset = this.qq.computeScrollOffset();
            int currX = this.qq.getCurrX();
            int currY = this.qq.getCurrY();
            int left = currX - this.Tz.getLeft();
            int top = currY - this.Tz.getTop();
            if (left != 0) {
                t.u(this.Tz, left);
            }
            if (top != 0) {
                t.t(this.Tz, top);
            }
            if (left != 0 || top != 0) {
                this.Ty.d(this.Tz, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.qq.getFinalX() && currY == this.qq.getFinalY()) {
                this.qq.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z) {
                    this.TB.post(this.TC);
                } else {
                    cF(0);
                }
            }
        }
        return this.Tl == 2;
    }

    private void s(float f, float f2) {
        this.TA = true;
        this.Ty.a(this.Tz, f, f2);
        this.TA = false;
        if (this.Tl == 1) {
            cF(0);
        }
    }

    private void iY() {
        float[] fArr = this.Tm;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.Tn, 0.0f);
        Arrays.fill(this.To, 0.0f);
        Arrays.fill(this.Tp, 0.0f);
        Arrays.fill(this.Tq, 0);
        Arrays.fill(this.Tr, 0);
        Arrays.fill(this.Ts, 0);
        this.Tt = 0;
    }

    private void cC(int i) {
        if (this.Tm == null || !cE(i)) {
            return;
        }
        this.Tm[i] = 0.0f;
        this.Tn[i] = 0.0f;
        this.To[i] = 0.0f;
        this.Tp[i] = 0.0f;
        this.Tq[i] = 0;
        this.Tr[i] = 0;
        this.Ts[i] = 0;
        this.Tt = ((1 << i) ^ (-1)) & this.Tt;
    }

    private void cD(int i) {
        float[] fArr = this.Tm;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            float[] fArr6 = this.Tm;
            if (fArr6 != null) {
                System.arraycopy(fArr6, 0, fArr2, 0, fArr6.length);
                float[] fArr7 = this.Tn;
                System.arraycopy(fArr7, 0, fArr3, 0, fArr7.length);
                float[] fArr8 = this.To;
                System.arraycopy(fArr8, 0, fArr4, 0, fArr8.length);
                float[] fArr9 = this.Tp;
                System.arraycopy(fArr9, 0, fArr5, 0, fArr9.length);
                int[] iArr4 = this.Tq;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.Tr;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.Ts;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.Tm = fArr2;
            this.Tn = fArr3;
            this.To = fArr4;
            this.Tp = fArr5;
            this.Tq = iArr;
            this.Tr = iArr2;
            this.Ts = iArr3;
        }
    }

    private void a(float f, float f2, int i) {
        cD(i);
        float[] fArr = this.Tm;
        this.To[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.Tn;
        this.Tp[i] = f2;
        fArr2[i] = f2;
        this.Tq[i] = Q((int) f, (int) f2);
        this.Tt |= 1 << i;
    }

    private void g(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (cH(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.To[pointerId] = x;
                this.Tp[pointerId] = y;
            }
        }
    }

    public boolean cE(int i) {
        return ((1 << i) & this.Tt) != 0;
    }

    void cF(int i) {
        this.TB.removeCallbacks(this.TC);
        if (this.Tl != i) {
            this.Tl = i;
            this.Ty.al(i);
            if (this.Tl == 0) {
                this.Tz = null;
            }
        }
    }

    boolean z(View view, int i) {
        if (view == this.Tz && this.mO == i) {
            return true;
        }
        if (view == null || !this.Ty.f(view, i)) {
            return false;
        }
        this.mO = i;
        y(view, i);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00e2  */
    public boolean h(MotionEvent motionEvent) {
        boolean z;
        View viewP;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            cancel();
        }
        if (this.mN == null) {
            this.mN = VelocityTracker.obtain();
        }
        this.mN.addMovement(motionEvent);
        switch (actionMasked) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                z = false;
                int pointerId = motionEvent.getPointerId(0);
                a(x, y, pointerId);
                View viewP2 = P((int) x, (int) y);
                if (viewP2 == this.Tz && this.Tl == 2) {
                    z(viewP2, pointerId);
                }
                int i = this.Tq[pointerId];
                int i2 = this.Tx;
                if ((i & i2) != 0) {
                    this.Ty.H(i & i2, pointerId);
                }
                break;
            case 1:
            case 3:
                cancel();
                z = false;
                break;
            case 2:
                if (this.Tm == null || this.Tn == null) {
                    z = false;
                } else {
                    int pointerCount = motionEvent.getPointerCount();
                    for (int i3 = 0; i3 < pointerCount; i3++) {
                        int pointerId2 = motionEvent.getPointerId(i3);
                        if (cH(pointerId2)) {
                            float x2 = motionEvent.getX(i3);
                            float y2 = motionEvent.getY(i3);
                            float f = x2 - this.Tm[pointerId2];
                            float f2 = y2 - this.Tn[pointerId2];
                            View viewP3 = P((int) x2, (int) y2);
                            boolean z2 = viewP3 != null && c(viewP3, f, f2);
                            if (z2) {
                                int left = viewP3.getLeft();
                                int i4 = (int) f;
                                int iE = this.Ty.e(viewP3, left + i4, i4);
                                int top = viewP3.getTop();
                                int i5 = (int) f2;
                                int iD = this.Ty.d(viewP3, top + i5, i5);
                                int iC = this.Ty.C(viewP3);
                                int iP = this.Ty.p(viewP3);
                                if ((iC != 0 && (iC <= 0 || iE != left)) || (iP != 0 && (iP <= 0 || iD != top))) {
                                    b(f, f2, pointerId2);
                                    if (this.Tl == 1 && (!z2 || !z(viewP3, pointerId2))) {
                                    }
                                }
                                g(motionEvent);
                                z = false;
                            } else {
                                b(f, f2, pointerId2);
                                if (this.Tl == 1) {
                                }
                                g(motionEvent);
                                z = false;
                            }
                            break;
                        }
                    }
                    g(motionEvent);
                    z = false;
                }
                break;
            case 4:
            default:
                z = false;
                break;
            case 5:
                int pointerId3 = motionEvent.getPointerId(actionIndex);
                float x3 = motionEvent.getX(actionIndex);
                float y3 = motionEvent.getY(actionIndex);
                a(x3, y3, pointerId3);
                int i6 = this.Tl;
                if (i6 == 0) {
                    int i7 = this.Tq[pointerId3];
                    int i8 = this.Tx;
                    if ((i7 & i8) != 0) {
                        this.Ty.H(i7 & i8, pointerId3);
                    }
                } else {
                    if (i6 == 2 && (viewP = P((int) x3, (int) y3)) == this.Tz) {
                        z(viewP, pointerId3);
                    }
                    z = false;
                }
                z = false;
                break;
            case 6:
                cC(motionEvent.getPointerId(actionIndex));
                z = false;
                break;
        }
        if (this.Tl == 1) {
            return true;
        }
        return z;
    }

    public void i(MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            cancel();
        }
        if (this.mN == null) {
            this.mN = VelocityTracker.obtain();
        }
        this.mN.addMovement(motionEvent);
        int i2 = 0;
        switch (actionMasked) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                int pointerId = motionEvent.getPointerId(0);
                View viewP = P((int) x, (int) y);
                a(x, y, pointerId);
                z(viewP, pointerId);
                int i3 = this.Tq[pointerId];
                int i4 = this.Tx;
                if ((i3 & i4) != 0) {
                    this.Ty.H(i3 & i4, pointerId);
                }
                break;
            case 1:
                if (this.Tl == 1) {
                    iZ();
                }
                cancel();
                break;
            case 2:
                if (this.Tl == 1) {
                    if (cH(this.mO)) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.mO);
                        float x2 = motionEvent.getX(iFindPointerIndex);
                        float y2 = motionEvent.getY(iFindPointerIndex);
                        float[] fArr = this.To;
                        int i5 = this.mO;
                        int i6 = (int) (x2 - fArr[i5]);
                        int i7 = (int) (y2 - this.Tp[i5]);
                        l(this.Tz.getLeft() + i6, this.Tz.getTop() + i7, i6, i7);
                        g(motionEvent);
                        break;
                    }
                } else {
                    int pointerCount = motionEvent.getPointerCount();
                    while (i2 < pointerCount) {
                        int pointerId2 = motionEvent.getPointerId(i2);
                        if (cH(pointerId2)) {
                            float x3 = motionEvent.getX(i2);
                            float y3 = motionEvent.getY(i2);
                            float f = x3 - this.Tm[pointerId2];
                            float f2 = y3 - this.Tn[pointerId2];
                            b(f, f2, pointerId2);
                            if (this.Tl != 1) {
                                View viewP2 = P((int) x3, (int) y3);
                                if (!c(viewP2, f, f2) || !z(viewP2, pointerId2)) {
                                }
                            }
                            g(motionEvent);
                            break;
                        }
                        i2++;
                    }
                    g(motionEvent);
                    break;
                }
                break;
            case 3:
                if (this.Tl == 1) {
                    s(0.0f, 0.0f);
                }
                cancel();
                break;
            case 5:
                int pointerId3 = motionEvent.getPointerId(actionIndex);
                float x4 = motionEvent.getX(actionIndex);
                float y4 = motionEvent.getY(actionIndex);
                a(x4, y4, pointerId3);
                if (this.Tl == 0) {
                    z(P((int) x4, (int) y4), pointerId3);
                    int i8 = this.Tq[pointerId3];
                    int i9 = this.Tx;
                    if ((i8 & i9) != 0) {
                        this.Ty.H(i8 & i9, pointerId3);
                    }
                } else if (O((int) x4, (int) y4)) {
                    z(this.Tz, pointerId3);
                }
                break;
            case 6:
                int pointerId4 = motionEvent.getPointerId(actionIndex);
                if (this.Tl == 1 && pointerId4 == this.mO) {
                    int pointerCount2 = motionEvent.getPointerCount();
                    while (true) {
                        if (i2 < pointerCount2) {
                            int pointerId5 = motionEvent.getPointerId(i2);
                            if (pointerId5 != this.mO) {
                                View viewP3 = P((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                                View view = this.Tz;
                                if (viewP3 == view && z(view, pointerId5)) {
                                    i = this.mO;
                                }
                            }
                            i2++;
                        } else {
                            i = -1;
                        }
                    }
                    if (i == -1) {
                        iZ();
                    }
                }
                cC(pointerId4);
                break;
        }
    }

    private void b(float f, float f2, int i) {
        int i2 = a(f, f2, i, 1) ? 1 : 0;
        if (a(f2, f, i, 4)) {
            i2 |= 4;
        }
        if (a(f, f2, i, 2)) {
            i2 |= 2;
        }
        if (a(f2, f, i, 8)) {
            i2 |= 8;
        }
        if (i2 != 0) {
            int[] iArr = this.Tr;
            iArr[i] = iArr[i] | i2;
            this.Ty.I(i2, i);
        }
    }

    private boolean a(float f, float f2, int i, int i2) {
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        if ((this.Tq[i] & i2) == i2 && (this.Tx & i2) != 0 && (this.Ts[i] & i2) != i2 && (this.Tr[i] & i2) != i2) {
            int i3 = this.mTouchSlop;
            if (fAbs > i3 || fAbs2 > i3) {
                if (fAbs >= fAbs2 * 0.5f || !this.Ty.cv(i2)) {
                    return (this.Tr[i] & i2) == 0 && fAbs > ((float) this.mTouchSlop);
                }
                int[] iArr = this.Ts;
                iArr[i] = iArr[i] | i2;
                return false;
            }
        }
        return false;
    }

    private boolean c(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.Ty.C(view) > 0;
        boolean z2 = this.Ty.p(view) > 0;
        if (z && z2) {
            float f3 = (f * f) + (f2 * f2);
            int i = this.mTouchSlop;
            return f3 > ((float) (i * i));
        }
        if (z) {
            return Math.abs(f) > ((float) this.mTouchSlop);
        }
        return z2 && Math.abs(f2) > ((float) this.mTouchSlop);
    }

    public boolean cG(int i) {
        int length = this.Tm.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (N(i, i2)) {
                return true;
            }
        }
        return false;
    }

    public boolean N(int i, int i2) {
        if (!cE(i2)) {
            return false;
        }
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        float f = this.To[i2] - this.Tm[i2];
        float f2 = this.Tp[i2] - this.Tn[i2];
        if (z && z2) {
            float f3 = (f * f) + (f2 * f2);
            int i3 = this.mTouchSlop;
            return f3 > ((float) (i3 * i3));
        }
        if (z) {
            return Math.abs(f) > ((float) this.mTouchSlop);
        }
        return z2 && Math.abs(f2) > ((float) this.mTouchSlop);
    }

    private void iZ() {
        this.mN.computeCurrentVelocity(1000, this.Tu);
        s(e(this.mN.getXVelocity(this.mO), this.Tv, this.Tu), e(this.mN.getYVelocity(this.mO), this.Tv, this.Tu));
    }

    private void l(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int left = this.Tz.getLeft();
        int top = this.Tz.getTop();
        if (i3 != 0) {
            int iE = this.Ty.e(this.Tz, i, i3);
            t.u(this.Tz, iE - left);
            i5 = iE;
        } else {
            i5 = i;
        }
        if (i4 != 0) {
            int iD = this.Ty.d(this.Tz, i2, i4);
            t.t(this.Tz, iD - top);
            i6 = iD;
        } else {
            i6 = i2;
        }
        if (i3 == 0 && i4 == 0) {
            return;
        }
        this.Ty.d(this.Tz, i5, i6, i5 - left, i6 - top);
    }

    public boolean O(int i, int i2) {
        return l(this.Tz, i, i2);
    }

    public boolean l(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    public View P(int i, int i2) {
        for (int childCount = this.TB.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.TB.getChildAt(this.Ty.cI(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    private int Q(int i, int i2) {
        int i3 = i < this.TB.getLeft() + this.Tw ? 1 : 0;
        if (i2 < this.TB.getTop() + this.Tw) {
            i3 |= 4;
        }
        if (i > this.TB.getRight() - this.Tw) {
            i3 |= 2;
        }
        return i2 > this.TB.getBottom() - this.Tw ? i3 | 8 : i3;
    }

    private boolean cH(int i) {
        if (cE(i)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }
}
