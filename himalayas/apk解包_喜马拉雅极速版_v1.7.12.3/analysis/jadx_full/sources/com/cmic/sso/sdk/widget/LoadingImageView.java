package com.cmic.sso.sdk.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.cmic.sso.sdk.utils.o;

/* JADX INFO: loaded from: classes.dex */
public class LoadingImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Animation f2783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LinearInterpolator f2784b;

    public LoadingImageView(Context context) {
        super(context);
        this.f2783a = null;
        this.f2784b = null;
        a();
    }

    public LoadingImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2783a = null;
        this.f2784b = null;
        a();
    }

    public LoadingImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2783a = null;
        this.f2784b = null;
        a();
    }

    protected void a() {
        this.f2783a = AnimationUtils.loadAnimation(getContext(), o.b(getContext(), "umcsdk_anim_loading"));
        this.f2784b = new LinearInterpolator();
        this.f2783a.setInterpolator(this.f2784b);
    }

    public void b() {
        setVisibility(0);
        startAnimation(this.f2783a);
    }

    public void c() {
        setVisibility(8);
        clearAnimation();
    }
}
