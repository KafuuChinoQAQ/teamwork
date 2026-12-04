package android.support.v7.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public abstract class ah implements View.OnAttachStateChangeListener, View.OnTouchListener {
    private final float ajj;
    private final int ajk;
    private final int ajl;
    final View ajm;
    private Runnable ajn;
    private Runnable ajo;
    private boolean ajp;
    private final int[] ajq = new int[2];
    private int mO;

    public abstract android.support.v7.view.menu.v lb();

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    public ah(View view) {
        this.ajm = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.ajj = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.ajk = ViewConfiguration.getTapTimeout();
        this.ajl = (this.ajk + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        boolean z2 = this.ajp;
        if (z2) {
            z = k(motionEvent) || !mj();
        } else {
            z = j(motionEvent) && lc();
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.ajm.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.ajp = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.ajp = false;
        this.mO = -1;
        Runnable runnable = this.ajn;
        if (runnable != null) {
            this.ajm.removeCallbacks(runnable);
        }
    }

    protected boolean lc() {
        android.support.v7.view.menu.v vVarLb = lb();
        if (vVarLb == null || vVarLb.isShowing()) {
            return true;
        }
        vVarLb.show();
        return true;
    }

    protected boolean mj() {
        android.support.v7.view.menu.v vVarLb = lb();
        if (vVarLb == null || !vVarLb.isShowing()) {
            return true;
        }
        vVarLb.dismiss();
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private boolean j(MotionEvent motionEvent) {
        View view = this.ajm;
        if (!view.isEnabled()) {
            return false;
        }
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.mO = motionEvent.getPointerId(0);
                if (this.ajn == null) {
                    this.ajn = new a();
                }
                view.postDelayed(this.ajn, this.ajk);
                if (this.ajo == null) {
                    this.ajo = new b();
                }
                view.postDelayed(this.ajo, this.ajl);
                return false;
            case 1:
            case 3:
                nA();
                return false;
            case 2:
                int iFindPointerIndex = motionEvent.findPointerIndex(this.mO);
                if (iFindPointerIndex >= 0 && !a(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.ajj)) {
                    nA();
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    private void nA() {
        Runnable runnable = this.ajo;
        if (runnable != null) {
            this.ajm.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.ajn;
        if (runnable2 != null) {
            this.ajm.removeCallbacks(runnable2);
        }
    }

    void nB() {
        nA();
        View view = this.ajm;
        if (view.isEnabled() && !view.isLongClickable() && lc()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.ajp = true;
        }
    }

    private boolean k(MotionEvent motionEvent) {
        ae aeVar;
        View view = this.ajm;
        android.support.v7.view.menu.v vVarLb = lb();
        if (vVarLb == null || !vVarLb.isShowing() || (aeVar = (ae) vVarLb.getListView()) == null || !aeVar.isShown()) {
            return false;
        }
        MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        b(view, motionEventObtainNoHistory);
        a(aeVar, motionEventObtainNoHistory);
        boolean zF = aeVar.f(motionEventObtainNoHistory, this.mO);
        motionEventObtainNoHistory.recycle();
        int actionMasked = motionEvent.getActionMasked();
        return zF && (actionMasked != 1 && actionMasked != 3);
    }

    private static boolean a(View view, float f, float f2, float f3) {
        float f4 = -f3;
        return f >= f4 && f2 >= f4 && f < ((float) (view.getRight() - view.getLeft())) + f3 && f2 < ((float) (view.getBottom() - view.getTop())) + f3;
    }

    private boolean a(View view, MotionEvent motionEvent) {
        int[] iArr = this.ajq;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    private boolean b(View view, MotionEvent motionEvent) {
        int[] iArr = this.ajq;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    private class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = ah.this.ajm.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ah.this.nB();
        }
    }
}
