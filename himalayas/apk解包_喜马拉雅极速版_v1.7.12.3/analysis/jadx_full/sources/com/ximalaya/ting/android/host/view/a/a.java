package com.ximalaya.ting.android.host.view.a;

import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes2.dex */
public class a extends LinearInterpolator {
    @Override // android.view.animation.LinearInterpolator, android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return super.getInterpolation(f) * 2.0f;
    }
}
