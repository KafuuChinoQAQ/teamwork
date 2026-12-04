package com.ximalaya.ting.android.framework.view;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.ximalaya.ting.android.xmutil.d;

/* JADX INFO: loaded from: classes2.dex */
public class XmLottieAnimationView extends LottieAnimationView {
    private static final String TAG = "XmLottieAnimationView";
    private static boolean byA = com.ximalaya.ting.android.opensdk.a.b.isDebug;
    private boolean byB;

    public XmLottieAnimationView(Context context) {
        super(context);
        this.byB = false;
        init();
    }

    public XmLottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.byB = false;
        init();
    }

    public XmLottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.byB = false;
        init();
    }

    private void init() {
        if (byA) {
            a(new a());
        }
    }

    @Override // android.view.View
    public void setLayerType(int i, Paint paint) {
        try {
            super.setLayerType(i, paint);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        try {
            if (i != 0) {
                this.byB = isAnimating();
                if (isAnimating()) {
                    super.ro();
                }
            } else if (this.byB) {
                super.rl();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView
    public void ro() {
        super.ro();
        this.byB = false;
    }

    @Override // com.airbnb.lottie.LottieAnimationView
    public void rl() {
        if (getVisibility() != 0) {
            this.byB = true;
        } else {
            super.rl();
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView
    public void rn() {
        super.rn();
        this.byB = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fL(String str) {
        if (byA) {
            String resourceName = null;
            try {
                resourceName = getResources().getResourceName(getId());
            } catch (Exception e) {
                e.printStackTrace();
            }
            String animationName = getAnimationName();
            d.i(TAG, str + " id: " + resourceName + ", animationName: " + animationName);
        }
    }

    private String getAnimationName() {
        try {
            return (String) com.ximalaya.ting.android.framework.f.a.g(this, "animationName");
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        }
    }

    private class a implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        private a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            XmLottieAnimationView.this.fL("onAnimationStart");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            XmLottieAnimationView.this.fL("onAnimationRepeat");
        }
    }
}
