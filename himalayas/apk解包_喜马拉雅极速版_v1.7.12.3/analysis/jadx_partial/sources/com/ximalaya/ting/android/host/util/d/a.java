package com.ximalaya.ting.android.host.util.d;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static void f(Context context, View view) {
        a(context, view, 0, null);
    }

    public static void a(Context context, View view, int i, Animation.AnimationListener animationListener) {
        a(context, view, i, animationListener, new LinearInterpolator());
    }

    public static void a(Context context, View view, int i, Animation.AnimationListener animationListener, Interpolator interpolator) {
        if (view == null) {
            return;
        }
        try {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, com.ximalaya.ting.android.host.a.C0195a.host_loading_rotate);
            animationLoadAnimation.setInterpolator(interpolator);
            if (i > 0) {
                animationLoadAnimation.setDuration(i);
            }
            animationLoadAnimation.setAnimationListener(animationListener);
            view.startAnimation(animationLoadAnimation);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void dl(View view) {
        if (view != null) {
            view.clearAnimation();
        }
    }
}
