package uk.co.senab.photoview;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.util.FloatMath;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    d dVw;

    public interface d {
        void F(float f, float f2);

        void h(float f, float f2, float f3);

        void j(float f, float f2, float f3, float f4);
    }

    public abstract boolean aiq();

    public abstract boolean onTouchEvent(MotionEvent motionEvent);

    public static e a(Context context, d dVar) {
        e cVar;
        int i = Build.VERSION.SDK_INT;
        if (i < 5) {
            cVar = new a(context);
        } else if (i < 8) {
            cVar = new b(context);
        } else {
            cVar = new c(context);
        }
        cVar.dVw = dVar;
        return cVar;
    }

    private static class a extends e {
        private boolean bAf;
        float cBV;
        float cBW;
        final float cBX;
        final float cBY;
        private VelocityTracker mN;

        @Override // uk.co.senab.photoview.e
        public boolean aiq() {
            return false;
        }

        public a(Context context) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.cBY = viewConfiguration.getScaledMinimumFlingVelocity();
            this.cBX = viewConfiguration.getScaledTouchSlop();
        }

        float z(MotionEvent motionEvent) {
            return motionEvent.getX();
        }

        float A(MotionEvent motionEvent) {
            return motionEvent.getY();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // uk.co.senab.photoview.e
        public boolean onTouchEvent(MotionEvent motionEvent) {
            switch (motionEvent.getAction()) {
                case 0:
                    this.mN = VelocityTracker.obtain();
                    this.mN.addMovement(motionEvent);
                    this.cBV = z(motionEvent);
                    this.cBW = A(motionEvent);
                    this.bAf = false;
                    return true;
                case 1:
                    if (this.bAf && this.mN != null) {
                        this.cBV = z(motionEvent);
                        this.cBW = A(motionEvent);
                        this.mN.addMovement(motionEvent);
                        this.mN.computeCurrentVelocity(1000);
                        float xVelocity = this.mN.getXVelocity();
                        float yVelocity = this.mN.getYVelocity();
                        if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.cBY) {
                            this.dVw.j(this.cBV, this.cBW, -xVelocity, -yVelocity);
                        }
                    }
                    VelocityTracker velocityTracker = this.mN;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.mN = null;
                    }
                    return true;
                case 2:
                    float fZ = z(motionEvent);
                    float fA = A(motionEvent);
                    float f = fZ - this.cBV;
                    float f2 = fA - this.cBW;
                    if (!this.bAf) {
                        this.bAf = FloatMath.sqrt((f * f) + (f2 * f2)) >= this.cBX;
                    }
                    if (this.bAf) {
                        this.dVw.F(f, f2);
                        this.cBV = fZ;
                        this.cBW = fA;
                        VelocityTracker velocityTracker2 = this.mN;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                    }
                    return true;
                case 3:
                    VelocityTracker velocityTracker3 = this.mN;
                    if (velocityTracker3 != null) {
                        velocityTracker3.recycle();
                        this.mN = null;
                    }
                    return true;
                default:
                    return true;
            }
        }
    }

    @TargetApi(5)
    private static class b extends a {
        private int cBT;
        private int mO;

        public b(Context context) {
            super(context);
            this.mO = -1;
            this.cBT = 0;
        }

        @Override // uk.co.senab.photoview.e.a
        float z(MotionEvent motionEvent) {
            try {
                return motionEvent.getX(this.cBT);
            } catch (Exception unused) {
                return motionEvent.getX();
            }
        }

        @Override // uk.co.senab.photoview.e.a
        float A(MotionEvent motionEvent) {
            try {
                return motionEvent.getY(this.cBT);
            } catch (Exception unused) {
                return motionEvent.getY();
            }
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0043  */
        @Override // uk.co.senab.photoview.e.a, uk.co.senab.photoview.e
        public boolean onTouchEvent(MotionEvent motionEvent) {
            int action = motionEvent.getAction() & 255;
            if (action == 3) {
                this.mO = -1;
            } else if (action != 6) {
                switch (action) {
                    case 0:
                        this.mO = motionEvent.getPointerId(0);
                        break;
                    case 1:
                        this.mO = -1;
                        break;
                }
            } else {
                int action2 = (motionEvent.getAction() & 65280) >> 8;
                if (motionEvent.getPointerId(action2) == this.mO) {
                    int i = action2 == 0 ? 1 : 0;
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
            return super.onTouchEvent(motionEvent);
        }
    }

    @TargetApi(8)
    private static class c extends b {
        private final ScaleGestureDetector cBU;
        private final ScaleGestureDetector.OnScaleGestureListener dVx;

        public c(Context context) {
            super(context);
            this.dVx = new ScaleGestureDetector.OnScaleGestureListener() { // from class: uk.co.senab.photoview.e.c.1
                @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
                public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                    return true;
                }

                @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
                public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
                }

                @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
                public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                    c.this.dVw.h(scaleGestureDetector.getScaleFactor(), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                    return true;
                }
            };
            this.cBU = new ScaleGestureDetector(context, this.dVx);
        }

        @Override // uk.co.senab.photoview.e.a, uk.co.senab.photoview.e
        public boolean aiq() {
            return this.cBU.isInProgress();
        }

        @Override // uk.co.senab.photoview.e.b, uk.co.senab.photoview.e.a, uk.co.senab.photoview.e
        public boolean onTouchEvent(MotionEvent motionEvent) {
            this.cBU.onTouchEvent(motionEvent);
            return super.onTouchEvent(motionEvent);
        }
    }
}
