package android.support.v4.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class x {
    private WeakReference<View> NW;
    Runnable NX = null;
    Runnable NY = null;
    int NZ = -1;

    x(View view) {
        this.NW = new WeakReference<>(view);
    }

    static class a implements y {
        x Od;
        boolean Oe;

        a(x xVar) {
            this.Od = xVar;
        }

        @Override // android.support.v4.view.y
        public void aO(View view) {
            this.Oe = false;
            if (this.Od.NZ > -1) {
                view.setLayerType(2, null);
            }
            if (this.Od.NX != null) {
                Runnable runnable = this.Od.NX;
                this.Od.NX = null;
                runnable.run();
            }
            Object tag = view.getTag(2113929216);
            y yVar = tag instanceof y ? (y) tag : null;
            if (yVar != null) {
                yVar.aO(view);
            }
        }

        @Override // android.support.v4.view.y
        public void aP(View view) {
            if (this.Od.NZ > -1) {
                view.setLayerType(this.Od.NZ, null);
                this.Od.NZ = -1;
            }
            if (Build.VERSION.SDK_INT >= 16 || !this.Oe) {
                if (this.Od.NY != null) {
                    Runnable runnable = this.Od.NY;
                    this.Od.NY = null;
                    runnable.run();
                }
                Object tag = view.getTag(2113929216);
                y yVar = tag instanceof y ? (y) tag : null;
                if (yVar != null) {
                    yVar.aP(view);
                }
                this.Oe = true;
            }
        }

        @Override // android.support.v4.view.y
        public void aQ(View view) {
            Object tag = view.getTag(2113929216);
            y yVar = tag instanceof y ? (y) tag : null;
            if (yVar != null) {
                yVar.aQ(view);
            }
        }
    }

    public x l(long j) {
        View view = this.NW.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    public x B(float f) {
        View view = this.NW.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    public x C(float f) {
        View view = this.NW.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }

    public long getDuration() {
        View view = this.NW.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public x c(Interpolator interpolator) {
        View view = this.NW.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public x m(long j) {
        View view = this.NW.get();
        if (view != null) {
            view.animate().setStartDelay(j);
        }
        return this;
    }

    public x D(float f) {
        View view = this.NW.get();
        if (view != null) {
            view.animate().scaleX(f);
        }
        return this;
    }

    public x E(float f) {
        View view = this.NW.get();
        if (view != null) {
            view.animate().scaleY(f);
        }
        return this;
    }

    public void cancel() {
        View view = this.NW.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public void start() {
        View view = this.NW.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public x a(y yVar) {
        View view = this.NW.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                a(view, yVar);
            } else {
                view.setTag(2113929216, yVar);
                a(view, new a(this));
            }
        }
        return this;
    }

    private void a(final View view, final y yVar) {
        if (yVar != null) {
            view.animate().setListener(new AnimatorListenerAdapter() { // from class: android.support.v4.view.x.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    yVar.aQ(view);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    yVar.aP(view);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    yVar.aO(view);
                }
            });
        } else {
            view.animate().setListener(null);
        }
    }

    public x a(final aa aaVar) {
        final View view = this.NW.get();
        if (view != null && Build.VERSION.SDK_INT >= 19) {
            view.animate().setUpdateListener(aaVar != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.v4.view.x.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    aaVar.aR(view);
                }
            } : null);
        }
        return this;
    }
}
