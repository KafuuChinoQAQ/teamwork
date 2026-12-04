package android.support.design.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.design.widget.b;
import android.support.v4.view.t;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<B extends b<B>> {
    static final Handler mb;
    private static final boolean mc;
    private final ViewGroup md;
    final f me;
    private final c mf;
    private List<a<B>> mg;
    private final AccessibilityManager mh;
    final m.a mi;

    public static abstract class a<B> {
        public void b(B b2, int i) {
        }

        public void q(B b2) {
        }
    }

    public interface c {
        void n(int i, int i2);

        void o(int i, int i2);
    }

    interface d {
        void onViewAttachedToWindow(View view);

        void onViewDetachedFromWindow(View view);
    }

    interface e {
        void c(View view, int i, int i2, int i3, int i4);
    }

    static {
        mc = Build.VERSION.SDK_INT >= 16 && Build.VERSION.SDK_INT <= 19;
        mb = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: android.support.design.widget.b.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                switch (message.what) {
                    case 0:
                        ((b) message.obj).cs();
                        return true;
                    case 1:
                        ((b) message.obj).ad(message.arg1);
                        return true;
                    default:
                        return false;
                }
            }
        });
    }

    void ab(int i) {
        m.dD().a(this.mi, i);
    }

    public boolean cr() {
        return m.dD().e(this.mi);
    }

    final void cs() {
        if (this.me.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.me.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.d) {
                CoordinatorLayout.d dVar = (CoordinatorLayout.d) layoutParams;
                C0009b c0009b = new C0009b();
                c0009b.t(0.1f);
                c0009b.u(0.6f);
                c0009b.aG(0);
                c0009b.a(new SwipeDismissBehavior.a() { // from class: android.support.design.widget.b.5
                    @Override // android.support.design.widget.SwipeDismissBehavior.a
                    public void l(View view) {
                        view.setVisibility(8);
                        b.this.ab(0);
                    }

                    @Override // android.support.design.widget.SwipeDismissBehavior.a
                    public void af(int i) {
                        switch (i) {
                            case 0:
                                m.dD().d(b.this.mi);
                                break;
                            case 1:
                            case 2:
                                m.dD().c(b.this.mi);
                                break;
                        }
                    }
                });
                dVar.a(c0009b);
                dVar.po = 80;
            }
            this.md.addView(this.me);
        }
        this.me.setOnAttachStateChangeListener(new d() { // from class: android.support.design.widget.b.6
            @Override // android.support.design.widget.b.d
            public void onViewAttachedToWindow(View view) {
            }

            @Override // android.support.design.widget.b.d
            public void onViewDetachedFromWindow(View view) {
                if (b.this.cr()) {
                    b.mb.post(new Runnable() { // from class: android.support.design.widget.b.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            b.this.ae(3);
                        }
                    });
                }
            }
        });
        if (t.aE(this.me)) {
            if (cv()) {
                ct();
                return;
            } else {
                cu();
                return;
            }
        }
        this.me.setOnLayoutChangeListener(new e() { // from class: android.support.design.widget.b.7
            @Override // android.support.design.widget.b.e
            public void c(View view, int i, int i2, int i3, int i4) {
                b.this.me.setOnLayoutChangeListener(null);
                if (b.this.cv()) {
                    b.this.ct();
                } else {
                    b.this.cu();
                }
            }
        });
    }

    void ct() {
        if (Build.VERSION.SDK_INT >= 12) {
            final int height = this.me.getHeight();
            if (mc) {
                t.t(this.me, height);
            } else {
                this.me.setTranslationY(height);
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setIntValues(height, 0);
            valueAnimator.setInterpolator(android.support.design.widget.a.lx);
            valueAnimator.setDuration(250L);
            valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: android.support.design.widget.b.8
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    b.this.mf.n(70, 180);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    b.this.cu();
                }
            });
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.widget.b.9
                private int ml;

                {
                    this.ml = height;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    int iIntValue = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                    if (b.mc) {
                        t.t(b.this.me, iIntValue - this.ml);
                    } else {
                        b.this.me.setTranslationY(iIntValue);
                    }
                    this.ml = iIntValue;
                }
            });
            valueAnimator.start();
            return;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.me.getContext(), android.support.design.a.C0007a.design_snackbar_in);
        animationLoadAnimation.setInterpolator(android.support.design.widget.a.lx);
        animationLoadAnimation.setDuration(250L);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: android.support.design.widget.b.10
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                b.this.cu();
            }
        });
        this.me.startAnimation(animationLoadAnimation);
    }

    private void ac(final int i) {
        if (Build.VERSION.SDK_INT >= 12) {
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setIntValues(0, this.me.getHeight());
            valueAnimator.setInterpolator(android.support.design.widget.a.lx);
            valueAnimator.setDuration(250L);
            valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: android.support.design.widget.b.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    b.this.mf.o(0, 180);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    b.this.ae(i);
                }
            });
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.widget.b.3
                private int ml = 0;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    int iIntValue = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                    if (b.mc) {
                        t.t(b.this.me, iIntValue - this.ml);
                    } else {
                        b.this.me.setTranslationY(iIntValue);
                    }
                    this.ml = iIntValue;
                }
            });
            valueAnimator.start();
            return;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.me.getContext(), android.support.design.a.C0007a.design_snackbar_out);
        animationLoadAnimation.setInterpolator(android.support.design.widget.a.lx);
        animationLoadAnimation.setDuration(250L);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: android.support.design.widget.b.4
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                b.this.ae(i);
            }
        });
        this.me.startAnimation(animationLoadAnimation);
    }

    final void ad(int i) {
        if (cv() && this.me.getVisibility() == 0) {
            ac(i);
        } else {
            ae(i);
        }
    }

    void cu() {
        m.dD().b(this.mi);
        List<a<B>> list = this.mg;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mg.get(size).q(this);
            }
        }
    }

    void ae(int i) {
        m.dD().a(this.mi);
        List<a<B>> list = this.mg;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mg.get(size).b(this, i);
            }
        }
        if (Build.VERSION.SDK_INT < 11) {
            this.me.setVisibility(8);
        }
        ViewParent parent = this.me.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.me);
        }
    }

    boolean cv() {
        return !this.mh.isEnabled();
    }

    static class f extends FrameLayout {
        private e mo;
        private d mp;

        f(Context context) {
            this(context, null);
        }

        f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.design.a.k.SnackbarLayout);
            if (typedArrayObtainStyledAttributes.hasValue(android.support.design.a.k.SnackbarLayout_elevation)) {
                t.f(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.SnackbarLayout_elevation, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
            setClickable(true);
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            e eVar = this.mo;
            if (eVar != null) {
                eVar.c(this, i, i2, i3, i4);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            d dVar = this.mp;
            if (dVar != null) {
                dVar.onViewAttachedToWindow(this);
            }
            t.aw(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            d dVar = this.mp;
            if (dVar != null) {
                dVar.onViewDetachedFromWindow(this);
            }
        }

        void setOnLayoutChangeListener(e eVar) {
            this.mo = eVar;
        }

        void setOnAttachStateChangeListener(d dVar) {
            this.mp = dVar;
        }
    }

    /* JADX INFO: renamed from: android.support.design.widget.b$b, reason: collision with other inner class name */
    final class C0009b extends SwipeDismissBehavior<f> {
        C0009b() {
        }

        @Override // android.support.design.widget.SwipeDismissBehavior
        public boolean m(View view) {
            return view instanceof f;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0027  */
        @Override // android.support.design.widget.SwipeDismissBehavior, android.support.design.widget.CoordinatorLayout.Behavior
        public boolean a(CoordinatorLayout coordinatorLayout, f fVar, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 3) {
                switch (actionMasked) {
                    case 0:
                        if (coordinatorLayout.g(fVar, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                            m.dD().c(b.this.mi);
                        }
                        break;
                    case 1:
                        m.dD().d(b.this.mi);
                        break;
                }
            } else {
                m.dD().d(b.this.mi);
            }
            return super.a(coordinatorLayout, fVar, motionEvent);
        }
    }
}
