package com.airbnb.lottie.g;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private final float eo;
    private final float ep;

    public d(float f, float f2) {
        this.eo = f;
        this.ep = f2;
    }

    public d() {
        this(1.0f, 1.0f);
    }

    public float getScaleX() {
        return this.eo;
    }

    public float getScaleY() {
        return this.ep;
    }

    public String toString() {
        return getScaleX() + com.ximalaya.ting.android.host.hybrid.provider.h.c.b.bOu + getScaleY();
    }
}
