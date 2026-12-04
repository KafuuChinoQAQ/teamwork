package com.ximalaya.ting.android.host.view.photoview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes2.dex */
class b {
    private boolean bAf;
    private final ScaleGestureDetector cBU;
    private float cBV;
    private float cBW;
    private final float cBX;
    private final float cBY;
    private c cBZ;
    private VelocityTracker mN;
    private int mO = -1;
    private int cBT = 0;

    b(Context context, c cVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.cBY = viewConfiguration.getScaledMinimumFlingVelocity();
        this.cBX = viewConfiguration.getScaledTouchSlop();
        this.cBZ = cVar;
        this.cBU = new ScaleGestureDetector(context, new ScaleGestureDetector.OnScaleGestureListener() { // from class: com.ximalaya.ting.android.host.view.photoview.b.1
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                    return false;
                }
                b.this.cBZ.h(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            }
        });
    }

    private float z(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.cBT);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    private float A(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.cBT);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    public boolean aiq() {
        return this.cBU.isInProgress();
    }

    public boolean air() {
        return this.bAf;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            this.cBU.onTouchEvent(motionEvent);
            return B(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    private boolean B(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action != 6) {
            switch (action) {
                case 0:
                    this.mO = motionEvent.getPointerId(0);
                    this.mN = VelocityTracker.obtain();
                    VelocityTracker velocityTracker = this.mN;
                    if (velocityTracker != null) {
                        velocityTracker.addMovement(motionEvent);
                    }
                    this.cBV = z(motionEvent);
                    this.cBW = A(motionEvent);
                    this.bAf = false;
                    break;
                case 1:
                    this.mO = -1;
                    if (this.bAf && this.mN != null) {
                        this.cBV = z(motionEvent);
                        this.cBW = A(motionEvent);
                        this.mN.addMovement(motionEvent);
                        this.mN.computeCurrentVelocity(1000);
                        float xVelocity = this.mN.getXVelocity();
                        float yVelocity = this.mN.getYVelocity();
                        if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.cBY) {
                            this.cBZ.j(this.cBV, this.cBW, -xVelocity, -yVelocity);
                        }
                    }
                    VelocityTracker velocityTracker2 = this.mN;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.mN = null;
                    }
                    break;
                case 2:
                    float fZ = z(motionEvent);
                    float fA = A(motionEvent);
                    float f = fZ - this.cBV;
                    float f2 = fA - this.cBW;
                    if (!this.bAf) {
                        this.bAf = Math.sqrt((double) ((f * f) + (f2 * f2))) >= ((double) this.cBX);
                    }
                    if (this.bAf) {
                        this.cBZ.F(f, f2);
                        this.cBV = fZ;
                        this.cBW = fA;
                        VelocityTracker velocityTracker3 = this.mN;
                        if (velocityTracker3 != null) {
                            velocityTracker3.addMovement(motionEvent);
                        }
                    }
                    break;
                case 3:
                    this.mO = -1;
                    VelocityTracker velocityTracker4 = this.mN;
                    if (velocityTracker4 != null) {
                        velocityTracker4.recycle();
                        this.mN = null;
                    }
                    break;
            }
        } else {
            int iLP = j.lP(motionEvent.getAction());
            if (motionEvent.getPointerId(iLP) == this.mO) {
                int i = iLP == 0 ? 1 : 0;
                this.mO = motionEvent.getPointerId(i);
                this.cBV = motionEvent.getX(i);
                this.cBW = motionEvent.getY(i);
            }
        }
        int i2 = this.mO;
        if (i2 == -1) {
            i2 = 0;
        }
        this.cBT = motionEvent.findPointerIndex(i2);
        return true;
    }
}
