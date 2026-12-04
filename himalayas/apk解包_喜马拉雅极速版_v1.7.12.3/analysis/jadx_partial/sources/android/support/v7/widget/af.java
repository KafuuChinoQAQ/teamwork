package android.support.v7.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
class af extends RecyclerView.h implements RecyclerView.l {
    private final int aiH;
    private final StateListDrawable aiI;
    private final Drawable aiJ;
    private final int aiK;
    private final int aiL;
    private final StateListDrawable aiM;
    private final Drawable aiN;
    private final int aiO;
    private final int aiP;
    int aiQ;
    int aiR;
    float aiS;
    int aiT;
    int aiU;
    float aiV;
    private RecyclerView aiY;
    private final int gT;
    private static final int[] PRESSED_STATE_SET = {R.attr.state_pressed};
    private static final int[] EMPTY_STATE_SET = new int[0];
    private int aiW = 0;
    private int aiX = 0;
    private boolean aiZ = false;
    private boolean aja = false;
    private int mE = 0;
    private int Tl = 0;
    private final int[] ajb = new int[2];
    private final int[] ajc = new int[2];
    private final ValueAnimator ajd = ValueAnimator.ofFloat(0.0f, 1.0f);
    private int aje = 0;
    private final Runnable ajf = new Runnable() { // from class: android.support.v7.widget.af.1
        @Override // java.lang.Runnable
        public void run() {
            af.this.dJ(500);
        }
    };
    private final RecyclerView.m ajg = new RecyclerView.m() { // from class: android.support.v7.widget.af.2
        @Override // android.support.v7.widget.RecyclerView.m
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            af.this.am(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    };

    @Override // android.support.v7.widget.RecyclerView.l
    public void aB(boolean z) {
    }

    af(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i2, int i3) {
        this.aiI = stateListDrawable;
        this.aiJ = drawable;
        this.aiM = stateListDrawable2;
        this.aiN = drawable2;
        this.aiK = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.aiL = Math.max(i, drawable.getIntrinsicWidth());
        this.aiO = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.aiP = Math.max(i, drawable2.getIntrinsicWidth());
        this.aiH = i2;
        this.gT = i3;
        this.aiI.setAlpha(255);
        this.aiJ.setAlpha(255);
        this.ajd.addListener(new a());
        this.ajd.addUpdateListener(new b());
        a(recyclerView);
    }

    public void a(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.aiY;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            nu();
        }
        this.aiY = recyclerView;
        if (this.aiY != null) {
            nt();
        }
    }

    private void nt() {
        this.aiY.a((RecyclerView.h) this);
        this.aiY.a((RecyclerView.l) this);
        this.aiY.a(this.ajg);
    }

    private void nu() {
        this.aiY.b((RecyclerView.h) this);
        this.aiY.b((RecyclerView.l) this);
        this.aiY.b(this.ajg);
        nx();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nv() {
        this.aiY.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(int i) {
        if (i == 2 && this.mE != 2) {
            this.aiI.setState(PRESSED_STATE_SET);
            nx();
        }
        if (i == 0) {
            nv();
        } else {
            show();
        }
        if (this.mE == 2 && i != 2) {
            this.aiI.setState(EMPTY_STATE_SET);
            dK(1200);
        } else if (i == 1) {
            dK(1500);
        }
        this.mE = i;
    }

    private boolean nw() {
        return android.support.v4.view.t.al(this.aiY) == 1;
    }

    public void show() {
        int i = this.aje;
        if (i != 0) {
            if (i != 3) {
                return;
            } else {
                this.ajd.cancel();
            }
        }
        this.aje = 1;
        ValueAnimator valueAnimator = this.ajd;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.ajd.setDuration(500L);
        this.ajd.setStartDelay(0L);
        this.ajd.start();
    }

    void dJ(int i) {
        switch (this.aje) {
            case 1:
                this.ajd.cancel();
                break;
            case 2:
                break;
            default:
                return;
        }
        this.aje = 3;
        ValueAnimator valueAnimator = this.ajd;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.ajd.setDuration(i);
        this.ajd.start();
    }

    private void nx() {
        this.aiY.removeCallbacks(this.ajf);
    }

    private void dK(int i) {
        nx();
        this.aiY.postDelayed(this.ajf, i);
    }

    @Override // android.support.v7.widget.RecyclerView.h
    public void b(Canvas canvas, RecyclerView recyclerView, RecyclerView.s sVar) {
        if (this.aiW != this.aiY.getWidth() || this.aiX != this.aiY.getHeight()) {
            this.aiW = this.aiY.getWidth();
            this.aiX = this.aiY.getHeight();
            setState(0);
        } else if (this.aje != 0) {
            if (this.aiZ) {
                f(canvas);
            }
            if (this.aja) {
                g(canvas);
            }
        }
    }

    private void f(Canvas canvas) {
        int i = this.aiW;
        int i2 = this.aiK;
        int i3 = i - i2;
        int i4 = this.aiR;
        int i5 = this.aiQ;
        int i6 = i4 - (i5 / 2);
        this.aiI.setBounds(0, 0, i2, i5);
        this.aiJ.setBounds(0, 0, this.aiL, this.aiX);
        if (nw()) {
            this.aiJ.draw(canvas);
            canvas.translate(this.aiK, i6);
            canvas.scale(-1.0f, 1.0f);
            this.aiI.draw(canvas);
            canvas.scale(1.0f, 1.0f);
            canvas.translate(-this.aiK, -i6);
            return;
        }
        canvas.translate(i3, 0.0f);
        this.aiJ.draw(canvas);
        canvas.translate(0.0f, i6);
        this.aiI.draw(canvas);
        canvas.translate(-i3, -i6);
    }

    private void g(Canvas canvas) {
        int i = this.aiX;
        int i2 = this.aiO;
        int i3 = i - i2;
        int i4 = this.aiU;
        int i5 = this.aiT;
        int i6 = i4 - (i5 / 2);
        this.aiM.setBounds(0, 0, i5, i2);
        this.aiN.setBounds(0, 0, this.aiW, this.aiP);
        canvas.translate(0.0f, i3);
        this.aiN.draw(canvas);
        canvas.translate(i6, 0.0f);
        this.aiM.draw(canvas);
        canvas.translate(-i6, -i3);
    }

    void am(int i, int i2) {
        int iComputeVerticalScrollRange = this.aiY.computeVerticalScrollRange();
        int i3 = this.aiX;
        this.aiZ = iComputeVerticalScrollRange - i3 > 0 && i3 >= this.aiH;
        int iComputeHorizontalScrollRange = this.aiY.computeHorizontalScrollRange();
        int i4 = this.aiW;
        this.aja = iComputeHorizontalScrollRange - i4 > 0 && i4 >= this.aiH;
        if (!this.aiZ && !this.aja) {
            if (this.mE != 0) {
                setState(0);
                return;
            }
            return;
        }
        if (this.aiZ) {
            float f = i3;
            this.aiR = (int) ((f * (i2 + (f / 2.0f))) / iComputeVerticalScrollRange);
            this.aiQ = Math.min(i3, (i3 * i3) / iComputeVerticalScrollRange);
        }
        if (this.aja) {
            float f2 = i4;
            this.aiU = (int) ((f2 * (i + (f2 / 2.0f))) / iComputeHorizontalScrollRange);
            this.aiT = Math.min(i4, (i4 * i4) / iComputeHorizontalScrollRange);
        }
        int i5 = this.mE;
        if (i5 == 0 || i5 == 1) {
            setState(1);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.l
    public boolean a(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i = this.mE;
        if (i != 1) {
            return i == 2;
        }
        boolean zU = u(motionEvent.getX(), motionEvent.getY());
        boolean zV = v(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0) {
            return false;
        }
        if (!zU && !zV) {
            return false;
        }
        if (zV) {
            this.Tl = 1;
            this.aiV = (int) motionEvent.getX();
        } else if (zU) {
            this.Tl = 2;
            this.aiS = (int) motionEvent.getY();
        }
        setState(2);
        return true;
    }

    @Override // android.support.v7.widget.RecyclerView.l
    public void b(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.mE == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zU = u(motionEvent.getX(), motionEvent.getY());
            boolean zV = v(motionEvent.getX(), motionEvent.getY());
            if (zU || zV) {
                if (zV) {
                    this.Tl = 1;
                    this.aiV = (int) motionEvent.getX();
                } else if (zU) {
                    this.Tl = 2;
                    this.aiS = (int) motionEvent.getY();
                }
                setState(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.mE == 2) {
            this.aiS = 0.0f;
            this.aiV = 0.0f;
            setState(1);
            this.Tl = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.mE == 2) {
            show();
            if (this.Tl == 1) {
                T(motionEvent.getX());
            }
            if (this.Tl == 2) {
                S(motionEvent.getY());
            }
        }
    }

    private void S(float f) {
        int[] iArrNy = ny();
        float fMax = Math.max(iArrNy[0], Math.min(iArrNy[1], f));
        if (Math.abs(this.aiR - fMax) < 2.0f) {
            return;
        }
        int iA = a(this.aiS, fMax, iArrNy, this.aiY.computeVerticalScrollRange(), this.aiY.computeVerticalScrollOffset(), this.aiX);
        if (iA != 0) {
            this.aiY.scrollBy(0, iA);
        }
        this.aiS = fMax;
    }

    private void T(float f) {
        int[] iArrNz = nz();
        float fMax = Math.max(iArrNz[0], Math.min(iArrNz[1], f));
        if (Math.abs(this.aiU - fMax) < 2.0f) {
            return;
        }
        int iA = a(this.aiV, fMax, iArrNz, this.aiY.computeHorizontalScrollRange(), this.aiY.computeHorizontalScrollOffset(), this.aiW);
        if (iA != 0) {
            this.aiY.scrollBy(iA, 0);
        }
        this.aiV = fMax;
    }

    private int a(float f, float f2, int[] iArr, int i, int i2, int i3) {
        int i4 = iArr[1] - iArr[0];
        if (i4 == 0) {
            return 0;
        }
        int i5 = i - i3;
        int i6 = (int) (((f2 - f) / i4) * i5);
        int i7 = i2 + i6;
        if (i7 >= i5 || i7 < 0) {
            return 0;
        }
        return i6;
    }

    boolean u(float f, float f2) {
        if (!nw() ? f >= this.aiW - this.aiK : f <= this.aiK / 2) {
            int i = this.aiR;
            int i2 = this.aiQ;
            if (f2 >= i - (i2 / 2) && f2 <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    boolean v(float f, float f2) {
        if (f2 >= this.aiX - this.aiO) {
            int i = this.aiU;
            int i2 = this.aiT;
            if (f >= i - (i2 / 2) && f <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    private int[] ny() {
        int[] iArr = this.ajb;
        int i = this.gT;
        iArr[0] = i;
        iArr[1] = this.aiX - i;
        return iArr;
    }

    private int[] nz() {
        int[] iArr = this.ajc;
        int i = this.gT;
        iArr[0] = i;
        iArr[1] = this.aiW - i;
        return iArr;
    }

    private class a extends AnimatorListenerAdapter {
        private boolean wT;

        private a() {
            this.wT = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.wT) {
                this.wT = false;
            } else if (((Float) af.this.ajd.getAnimatedValue()).floatValue() == 0.0f) {
                af.this.aje = 0;
                af.this.setState(0);
            } else {
                af.this.aje = 2;
                af.this.nv();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.wT = true;
        }
    }

    private class b implements ValueAnimator.AnimatorUpdateListener {
        private b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            af.this.aiI.setAlpha(iFloatValue);
            af.this.aiJ.setAlpha(iFloatValue);
            af.this.nv();
        }
    }
}
