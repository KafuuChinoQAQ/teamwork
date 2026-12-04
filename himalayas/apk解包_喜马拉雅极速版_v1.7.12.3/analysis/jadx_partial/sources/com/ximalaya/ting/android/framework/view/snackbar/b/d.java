package com.ximalaya.ting.android.framework.view.snackbar.b;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public class d implements View.OnTouchListener {
    private int amt;
    private int amu;
    private int aqa;
    private long bCC;
    private a bCD;
    private int bCE = 1;
    private float bCF;
    private float bCG;
    private boolean bCH;
    private int bCI;
    private Object bCJ;
    private View brW;
    private View.OnClickListener kr;
    private VelocityTracker mN;
    private float xs;

    public interface a {
        boolean bh(Object obj);

        void c(View view, Object obj);

        void dm(boolean z);
    }

    public d(View view, Object obj, View.OnClickListener onClickListener, a aVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        this.aqa = viewConfiguration.getScaledTouchSlop();
        this.amt = viewConfiguration.getScaledMinimumFlingVelocity() * 16;
        this.amu = viewConfiguration.getScaledMaximumFlingVelocity();
        this.bCC = view.getContext().getResources().getInteger(R.integer.config_shortAnimTime);
        this.brW = view;
        this.bCJ = obj;
        this.bCD = aVar;
        this.kr = onClickListener;
    }

    public d(View view, Object obj, a aVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        this.aqa = viewConfiguration.getScaledTouchSlop();
        this.amt = viewConfiguration.getScaledMinimumFlingVelocity() * 16;
        this.amu = viewConfiguration.getScaledMaximumFlingVelocity();
        this.bCC = view.getContext().getResources().getInteger(R.integer.config_shortAnimTime);
        this.brW = view;
        this.bCJ = obj;
        this.bCD = aVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(final View view, MotionEvent motionEvent) {
        boolean z;
        motionEvent.offsetLocation(this.xs, 0.0f);
        if (this.bCE < 2) {
            this.bCE = view.getWidth();
        }
        boolean z2 = true;
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.bCF = motionEvent.getRawX();
                this.bCG = motionEvent.getRawY();
                if (this.bCD.bh(this.bCJ)) {
                    this.bCD.dm(true);
                    this.mN = VelocityTracker.obtain();
                    this.mN.addMovement(motionEvent);
                }
                return false;
            case 1:
                if (this.mN != null) {
                    this.bCD.dm(false);
                    float rawX = motionEvent.getRawX() - this.bCF;
                    this.mN.addMovement(motionEvent);
                    this.mN.computeCurrentVelocity(1000);
                    float xVelocity = this.mN.getXVelocity();
                    float fAbs = Math.abs(xVelocity);
                    float fAbs2 = Math.abs(this.mN.getYVelocity());
                    if (Math.abs(rawX) > this.bCE / 2 && this.bCH) {
                        z2 = rawX > 0.0f;
                        z = true;
                    } else if (this.amt > fAbs || fAbs > this.amu || fAbs2 >= fAbs || fAbs2 >= fAbs || !this.bCH) {
                        z = false;
                        z2 = false;
                    } else {
                        z = ((xVelocity > 0.0f ? 1 : (xVelocity == 0.0f ? 0 : -1)) < 0) == ((rawX > 0.0f ? 1 : (rawX == 0.0f ? 0 : -1)) < 0);
                        if (this.mN.getXVelocity() <= 0.0f) {
                            z2 = false;
                        }
                    }
                    if (z) {
                        view.animate().translationX(z2 ? this.bCE : -this.bCE).alpha(0.0f).setDuration(this.bCC).setListener(null);
                        this.brW.animate().alpha(0.0f).setDuration(this.bCC).setListener(new AnimatorListenerAdapter() { // from class: com.ximalaya.ting.android.framework.view.snackbar.b.d.1
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animator) {
                                d.this.da(view);
                            }
                        });
                    } else if (this.bCH) {
                        view.animate().translationX(0.0f).alpha(1.0f).setDuration(this.bCC).setListener(null);
                        this.brW.animate().alpha(1.0f).setDuration(this.bCC);
                    } else {
                        View.OnClickListener onClickListener = this.kr;
                        if (onClickListener != null) {
                            onClickListener.onClick(view);
                        }
                    }
                    VelocityTracker velocityTracker = this.mN;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.mN = null;
                    }
                    this.xs = 0.0f;
                    this.bCF = 0.0f;
                    this.bCG = 0.0f;
                    this.bCH = false;
                }
                return false;
            case 2:
                VelocityTracker velocityTracker2 = this.mN;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                    float rawX2 = motionEvent.getRawX() - this.bCF;
                    float rawY = motionEvent.getRawY() - this.bCG;
                    if (Math.abs(rawX2) > this.aqa && Math.abs(rawY) < Math.abs(rawX2) / 2.0f) {
                        this.bCH = true;
                        this.bCI = rawX2 > 0.0f ? this.aqa : -this.aqa;
                        if (view.getParent() != null) {
                            view.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.setAction((motionEvent.getActionIndex() << 8) | 3);
                        view.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (this.bCH) {
                        this.xs = rawX2;
                        view.setTranslationX(rawX2 - this.bCI);
                        view.setAlpha(Math.max(0.0f, Math.min(1.0f, 1.0f - ((Math.abs(rawX2) * 2.0f) / this.bCE))));
                        this.brW.setAlpha(Math.max(0.2f, Math.min(1.0f, 1.0f - (Math.abs(rawX2) / this.bCE))));
                        return true;
                    }
                }
                return false;
            case 3:
                if (this.mN != null) {
                    view.animate().translationX(0.0f).alpha(1.0f).setDuration(this.bCC).setListener(null);
                    this.brW.animate().alpha(1.0f).setDuration(this.bCC);
                    this.mN.recycle();
                    this.mN = null;
                    this.xs = 0.0f;
                    this.bCF = 0.0f;
                    this.bCG = 0.0f;
                    this.bCH = false;
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void da(View view) {
        this.bCD.c(view, this.bCJ);
    }
}
