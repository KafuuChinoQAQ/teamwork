package android.support.design.widget;

import android.support.v4.view.t;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    android.support.v4.widget.p mF;
    a rh;
    private boolean ri;
    private boolean rk;
    private float rj = 0.0f;
    int rl = 2;
    float rm = 0.5f;
    float rn = 0.0f;
    float ro = 0.5f;
    private final android.support.v4.widget.p.a mR = new android.support.v4.widget.p.a() { // from class: android.support.design.widget.SwipeDismissBehavior.1
        private int mO = -1;
        private int rp;

        @Override // android.support.v4.widget.p.a
        public boolean f(View view, int i) {
            return this.mO == -1 && SwipeDismissBehavior.this.m(view);
        }

        @Override // android.support.v4.widget.p.a
        public void o(View view, int i) {
            this.mO = i;
            this.rp = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // android.support.v4.widget.p.a
        public void al(int i) {
            if (SwipeDismissBehavior.this.rh != null) {
                SwipeDismissBehavior.this.rh.af(i);
            }
        }

        @Override // android.support.v4.widget.p.a
        public void a(View view, float f, float f2) {
            int i;
            boolean z;
            this.mO = -1;
            int width = view.getWidth();
            if (c(view, f)) {
                int left = view.getLeft();
                int i2 = this.rp;
                i = left < i2 ? i2 - width : i2 + width;
                z = true;
            } else {
                i = this.rp;
                z = false;
            }
            if (SwipeDismissBehavior.this.mF.M(i, view.getTop())) {
                t.postOnAnimation(view, new b(view, z));
            } else {
                if (!z || SwipeDismissBehavior.this.rh == null) {
                    return;
                }
                SwipeDismissBehavior.this.rh.l(view);
            }
        }

        private boolean c(View view, float f) {
            if (f == 0.0f) {
                return Math.abs(view.getLeft() - this.rp) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.rm);
            }
            boolean z = t.al(view) == 1;
            if (SwipeDismissBehavior.this.rl == 2) {
                return true;
            }
            if (SwipeDismissBehavior.this.rl == 0) {
                if (z) {
                    if (f >= 0.0f) {
                        return false;
                    }
                } else if (f <= 0.0f) {
                    return false;
                }
                return true;
            }
            if (SwipeDismissBehavior.this.rl != 1) {
                return false;
            }
            if (z) {
                if (f <= 0.0f) {
                    return false;
                }
            } else if (f >= 0.0f) {
                return false;
            }
            return true;
        }

        @Override // android.support.v4.widget.p.a
        public int C(View view) {
            return view.getWidth();
        }

        @Override // android.support.v4.widget.p.a
        public int e(View view, int i, int i2) {
            int width;
            int width2;
            boolean z = t.al(view) == 1;
            if (SwipeDismissBehavior.this.rl == 0) {
                if (z) {
                    width = this.rp - view.getWidth();
                    width2 = this.rp;
                } else {
                    width = this.rp;
                    width2 = view.getWidth() + width;
                }
            } else if (SwipeDismissBehavior.this.rl != 1) {
                width = this.rp - view.getWidth();
                width2 = view.getWidth() + this.rp;
            } else if (z) {
                width = this.rp;
                width2 = view.getWidth() + width;
            } else {
                width = this.rp - view.getWidth();
                width2 = this.rp;
            }
            return SwipeDismissBehavior.d(width, i, width2);
        }

        @Override // android.support.v4.widget.p.a
        public int d(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // android.support.v4.widget.p.a
        public void d(View view, int i, int i2, int i3, int i4) {
            float width = this.rp + (view.getWidth() * SwipeDismissBehavior.this.rn);
            float width2 = this.rp + (view.getWidth() * SwipeDismissBehavior.this.ro);
            float f = i;
            if (f <= width) {
                view.setAlpha(1.0f);
            } else if (f >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.b(0.0f, 1.0f - SwipeDismissBehavior.c(width, width2, f), 1.0f));
            }
        }
    };

    public interface a {
        void af(int i);

        void l(View view);
    }

    static float c(float f, float f2, float f3) {
        return (f3 - f) / (f2 - f);
    }

    public boolean m(View view) {
        return true;
    }

    public void a(a aVar) {
        this.rh = aVar;
    }

    public void aG(int i) {
        this.rl = i;
    }

    public void t(float f) {
        this.rn = b(0.0f, f, 1.0f);
    }

    public void u(float f) {
        this.ro = b(0.0f, f, 1.0f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    public boolean a(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z = this.ri;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 3) {
            switch (actionMasked) {
                case 0:
                    this.ri = coordinatorLayout.g(v, (int) motionEvent.getX(), (int) motionEvent.getY());
                    z = this.ri;
                    break;
                case 1:
                    this.ri = false;
                    break;
            }
        } else {
            this.ri = false;
        }
        if (!z) {
            return false;
        }
        e(coordinatorLayout);
        return this.mF.h(motionEvent);
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    public boolean b(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        android.support.v4.widget.p pVar = this.mF;
        if (pVar == null) {
            return false;
        }
        pVar.i(motionEvent);
        return true;
    }

    private void e(ViewGroup viewGroup) {
        android.support.v4.widget.p pVarA;
        if (this.mF == null) {
            if (this.rk) {
                pVarA = android.support.v4.widget.p.a(viewGroup, this.rj, this.mR);
            } else {
                pVarA = android.support.v4.widget.p.a(viewGroup, this.mR);
            }
            this.mF = pVarA;
        }
    }

    private class b implements Runnable {
        private final View mV;
        private final boolean rs;

        b(View view, boolean z) {
            this.mV = view;
            this.rs = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SwipeDismissBehavior.this.mF != null && SwipeDismissBehavior.this.mF.ae(true)) {
                t.postOnAnimation(this.mV, this);
            } else {
                if (!this.rs || SwipeDismissBehavior.this.rh == null) {
                    return;
                }
                SwipeDismissBehavior.this.rh.l(this.mV);
            }
        }
    }

    static float b(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    static int d(int i, int i2, int i3) {
        return Math.min(Math.max(i, i2), i3);
    }
}
