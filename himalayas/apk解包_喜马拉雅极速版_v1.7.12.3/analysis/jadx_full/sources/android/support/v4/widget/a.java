package android.support.v4.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.support.v4.view.t;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {
    private static final int Pm = ViewConfiguration.getTapTimeout();
    private Runnable Gu;
    final View OY;
    private int Pb;
    private int Pc;
    private boolean Pg;
    boolean Ph;
    boolean Pi;
    boolean Pj;
    private boolean Pk;
    private boolean Pl;
    final C0027a OW = new C0027a();
    private final Interpolator OX = new AccelerateInterpolator();
    private float[] OZ = {0.0f, 0.0f};
    private float[] Pa = {Float.MAX_VALUE, Float.MAX_VALUE};
    private float[] Pd = {0.0f, 0.0f};
    private float[] Pe = {0.0f, 0.0f};
    private float[] Pf = {Float.MAX_VALUE, Float.MAX_VALUE};

    static float d(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        return f < f2 ? f2 : f;
    }

    static int g(int i, int i2, int i3) {
        if (i > i3) {
            return i3;
        }
        return i < i2 ? i2 : i;
    }

    public abstract void G(int i, int i2);

    public abstract boolean ci(int i);

    public abstract boolean cj(int i);

    public a(View view) {
        this.OY = view;
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        int i = (int) ((displayMetrics.density * 1575.0f) + 0.5f);
        int i2 = (int) ((displayMetrics.density * 315.0f) + 0.5f);
        float f = i;
        j(f, f);
        float f2 = i2;
        k(f2, f2);
        ce(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        m(0.2f, 0.2f);
        l(1.0f, 1.0f);
        cf(Pm);
        cg(500);
        ch(500);
    }

    public a aa(boolean z) {
        if (this.Pk && !z) {
            hY();
        }
        this.Pk = z;
        return this;
    }

    public a j(float f, float f2) {
        float[] fArr = this.Pf;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    public a k(float f, float f2) {
        float[] fArr = this.Pe;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    public a l(float f, float f2) {
        float[] fArr = this.Pd;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    public a ce(int i) {
        this.Pb = i;
        return this;
    }

    public a m(float f, float f2) {
        float[] fArr = this.OZ;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    public a n(float f, float f2) {
        float[] fArr = this.Pa;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    public a cf(int i) {
        this.Pc = i;
        return this;
    }

    public a cg(int i) {
        this.OW.ck(i);
        return this;
    }

    public a ch(int i) {
        this.OW.cl(i);
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.Pk) {
            return false;
        }
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.Pi = true;
                this.Pg = false;
                this.OW.p(a(0, motionEvent.getX(), view.getWidth(), this.OY.getWidth()), a(1, motionEvent.getY(), view.getHeight(), this.OY.getHeight()));
                if (!this.Pj && cv()) {
                    hX();
                }
                break;
            case 1:
            case 3:
                hY();
                break;
            case 2:
                this.OW.p(a(0, motionEvent.getX(), view.getWidth(), this.OY.getWidth()), a(1, motionEvent.getY(), view.getHeight(), this.OY.getHeight()));
                if (!this.Pj) {
                    hX();
                }
                break;
        }
        return this.Pl && this.Pj;
    }

    boolean cv() {
        C0027a c0027a = this.OW;
        int iIc = c0027a.ic();
        int iIb = c0027a.ib();
        return (iIc != 0 && cj(iIc)) || (iIb != 0 && ci(iIb));
    }

    private void hX() {
        int i;
        if (this.Gu == null) {
            this.Gu = new b();
        }
        this.Pj = true;
        this.Ph = true;
        if (!this.Pg && (i = this.Pc) > 0) {
            t.a(this.OY, this.Gu, i);
        } else {
            this.Gu.run();
        }
        this.Pg = true;
    }

    private void hY() {
        if (this.Ph) {
            this.Pj = false;
        } else {
            this.OW.hY();
        }
    }

    private float a(int i, float f, float f2, float f3) {
        float f4 = f(this.OZ[i], f2, this.Pa[i], f);
        if (f4 == 0.0f) {
            return 0.0f;
        }
        float f5 = this.Pd[i];
        float f6 = this.Pe[i];
        float f7 = this.Pf[i];
        float f8 = f5 * f3;
        if (f4 > 0.0f) {
            return d(f4 * f8, f6, f7);
        }
        return -d((-f4) * f8, f6, f7);
    }

    private float f(float f, float f2, float f3, float f4) {
        float interpolation;
        float fD = d(f * f2, 0.0f, f3);
        float fO = o(f2 - f4, fD) - o(f4, fD);
        if (fO < 0.0f) {
            interpolation = -this.OX.getInterpolation(-fO);
        } else {
            if (fO <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.OX.getInterpolation(fO);
        }
        return d(interpolation, -1.0f, 1.0f);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private float o(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.Pb;
        switch (i) {
            case 0:
            case 1:
                if (f < f2) {
                    if (f >= 0.0f) {
                        return 1.0f - (f / f2);
                    }
                    if (this.Pj && i == 1) {
                        return 1.0f;
                    }
                }
                return 0.0f;
            case 2:
                if (f < 0.0f) {
                    return f / (-f2);
                }
                return 0.0f;
            default:
                return 0.0f;
        }
    }

    void hZ() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.OY.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.Pj) {
                if (a.this.Ph) {
                    a aVar = a.this;
                    aVar.Ph = false;
                    aVar.OW.start();
                }
                C0027a c0027a = a.this.OW;
                if (c0027a.isFinished() || !a.this.cv()) {
                    a.this.Pj = false;
                    return;
                }
                if (a.this.Pi) {
                    a aVar2 = a.this;
                    aVar2.Pi = false;
                    aVar2.hZ();
                }
                c0027a.ia();
                a.this.G(c0027a.id(), c0027a.ie());
                t.postOnAnimation(a.this.OY, this);
            }
        }
    }

    /* JADX INFO: renamed from: android.support.v4.widget.a$a, reason: collision with other inner class name */
    private static class C0027a {
        private int Pn;
        private int Po;
        private float Pp;
        private float Pq;
        private float Pt;
        private int Pu;
        private long mStartTime = Long.MIN_VALUE;
        private long Ps = -1;
        private long Pr = 0;
        private int xR = 0;
        private int xS = 0;

        private float F(float f) {
            return ((-4.0f) * f * f) + (f * 4.0f);
        }

        C0027a() {
        }

        public void ck(int i) {
            this.Pn = i;
        }

        public void cl(int i) {
            this.Po = i;
        }

        public void start() {
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.Ps = -1L;
            this.Pr = this.mStartTime;
            this.Pt = 0.5f;
            this.xR = 0;
            this.xS = 0;
        }

        public void hY() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.Pu = a.g((int) (jCurrentAnimationTimeMillis - this.mStartTime), 0, this.Po);
            this.Pt = n(jCurrentAnimationTimeMillis);
            this.Ps = jCurrentAnimationTimeMillis;
        }

        public boolean isFinished() {
            return this.Ps > 0 && AnimationUtils.currentAnimationTimeMillis() > this.Ps + ((long) this.Pu);
        }

        private float n(long j) {
            if (j < this.mStartTime) {
                return 0.0f;
            }
            long j2 = this.Ps;
            if (j2 < 0 || j < j2) {
                return a.d((j - this.mStartTime) / this.Pn, 0.0f, 1.0f) * 0.5f;
            }
            long j3 = j - j2;
            float f = this.Pt;
            return (1.0f - f) + (f * a.d(j3 / this.Pu, 0.0f, 1.0f));
        }

        public void ia() {
            if (this.Pr == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float F = F(n(jCurrentAnimationTimeMillis));
            long j = jCurrentAnimationTimeMillis - this.Pr;
            this.Pr = jCurrentAnimationTimeMillis;
            float f = j * F;
            this.xR = (int) (this.Pp * f);
            this.xS = (int) (f * this.Pq);
        }

        public void p(float f, float f2) {
            this.Pp = f;
            this.Pq = f2;
        }

        public int ib() {
            float f = this.Pp;
            return (int) (f / Math.abs(f));
        }

        public int ic() {
            float f = this.Pq;
            return (int) (f / Math.abs(f));
        }

        public int id() {
            return this.xR;
        }

        public int ie() {
            return this.xS;
        }
    }
}
