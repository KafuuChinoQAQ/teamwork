package com.ximalaya.ting.android.framework.g.b;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.ximalaya.ting.android.framework.BaseApplication;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
class c {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private static WeakReference<ViewGroup> bxo;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ToastAnimationManager.java", c.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 59);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 119);
    }

    c() {
    }

    public static void a(int i, CharSequence charSequence) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (charSequence == null) {
            charSequence = "";
        }
        Activity topActivity = BaseApplication.getTopActivity();
        if (topActivity == null || topActivity.isFinishing() || (viewGroup = (ViewGroup) topActivity.getWindow().getDecorView()) == null) {
            return;
        }
        ViewGroup viewGroup4 = (ViewGroup) viewGroup.findViewById(com.ximalaya.ting.android.framework.c.g.framework_toast_lottie);
        if (viewGroup4 == null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(topActivity);
            int i2 = com.ximalaya.ting.android.framework.c.i.framework_subscription_success_toast;
            viewGroup4 = (ViewGroup) ((View) com.ximalaya.a.c.Hm().a(new d(new Object[]{layoutInflaterFrom, org.a.b.a.b.pc(i2), null, org.a.b.b.b.a(ajc$tjp_0, null, layoutInflaterFrom, org.a.b.a.b.pc(i2), null)}).linkClosureAndJoinPoint(16)));
        } else {
            viewGroup4.clearAnimation();
            viewGroup4.removeAllViews();
            viewGroup.removeView(viewGroup4);
        }
        WeakReference<ViewGroup> weakReference = bxo;
        if (weakReference != null && (viewGroup2 = weakReference.get()) != null && viewGroup2 != viewGroup && (viewGroup3 = (ViewGroup) viewGroup2.findViewById(com.ximalaya.ting.android.framework.c.g.framework_toast_lottie)) != null) {
            viewGroup3.clearAnimation();
            viewGroup3.removeAllViews();
            viewGroup2.removeView(viewGroup3);
        }
        bxo = new WeakReference<>(viewGroup);
        View viewA = a(i, topActivity, viewGroup4, charSequence);
        if (viewA == null) {
            return;
        }
        viewGroup4.addView(viewA);
        viewGroup.addView(viewGroup4);
    }

    static final View inflate_aroundBody0(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    private static View a(int i, Activity activity, ViewGroup viewGroup, CharSequence charSequence) {
        if (i != 1) {
            return null;
        }
        return a(activity, viewGroup, charSequence);
    }

    private static View a(Activity activity, ViewGroup viewGroup, CharSequence charSequence) {
        if (viewGroup == null || activity == null || activity.isFinishing()) {
            return null;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(activity);
        int i = com.ximalaya.ting.android.framework.c.i.framework_subscription_success_toast_item;
        View view = (View) com.ximalaya.a.c.Hm().a(new e(new Object[]{layoutInflaterFrom, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_1, (Object) null, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(16));
        final LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(com.ximalaya.ting.android.framework.c.g.framework_lottie_view_subscription);
        lottieAnimationView.setAnimation("xframeworklottie/toast/subscription/toast_subscription_success.json");
        lottieAnimationView.aQ(false);
        final TextView textView = (TextView) view.findViewById(com.ximalaya.ting.android.framework.c.g.framework_tv_toast_content);
        textView.setText(charSequence);
        lottieAnimationView.a(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ximalaya.ting.android.framework.g.b.c.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Object animatedValue;
                float f;
                if (valueAnimator == null || (animatedValue = valueAnimator.getAnimatedValue()) == null || !(animatedValue instanceof Float)) {
                    return;
                }
                com.ximalaya.ting.android.xmutil.d.d("ToastAnimationManager", "动画进度==" + animatedValue);
                float fFloatValue = ((Float) animatedValue).floatValue();
                if (fFloatValue <= 0.06f) {
                    f = 0.0f;
                } else if (fFloatValue <= 0.857f) {
                    f = fFloatValue * 2.8f;
                    com.ximalaya.ting.android.xmutil.d.d("ToastAnimationManager", "文字展示==" + f);
                } else {
                    f = (1.0f - fFloatValue) * 8.0f;
                    com.ximalaya.ting.android.xmutil.d.d("ToastAnimationManager", "文字消失==" + f);
                }
                if (f > 1.0f) {
                    f = 1.0f;
                }
                if (f <= 0.0f) {
                    f = 0.0f;
                }
                textView.setAlpha(f);
            }
        });
        lottieAnimationView.a(new Animator.AnimatorListener() { // from class: com.ximalaya.ting.android.framework.g.b.c.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                lottieAnimationView.rn();
                textView.clearAnimation();
                c.KM();
            }
        });
        if (lottieAnimationView.isAnimating()) {
            lottieAnimationView.rn();
        }
        lottieAnimationView.rl();
        return view;
    }

    static final View a(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    public static void KM() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        WeakReference<ViewGroup> weakReference = bxo;
        if (weakReference != null && (viewGroup3 = weakReference.get()) != null && (viewGroup4 = (ViewGroup) viewGroup3.findViewById(com.ximalaya.ting.android.framework.c.g.framework_toast_lottie)) != null) {
            viewGroup4.clearAnimation();
            viewGroup4.removeAllViews();
            viewGroup3.removeView(viewGroup4);
        }
        Activity topActivity = BaseApplication.getTopActivity();
        if (topActivity == null || (viewGroup = (ViewGroup) topActivity.getWindow().getDecorView()) == null || (viewGroup2 = (ViewGroup) viewGroup.findViewById(com.ximalaya.ting.android.framework.c.g.framework_toast_lottie)) == null) {
            return;
        }
        viewGroup2.clearAnimation();
        viewGroup2.removeAllViews();
        com.ximalaya.ting.android.xmutil.d.d("ToastManager", "移除=====11111");
        viewGroup.removeView(viewGroup2);
    }
}
