package com.airbnb.lottie.g;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.e;

/* JADX INFO: loaded from: classes.dex */
public class a<T> {
    public final T aAS;
    public final T aAT;
    public final Interpolator aAU;
    public Float aAV;
    private float aAW;
    private float aAX;
    public PointF aAY;
    public PointF aAZ;
    private final e atL;
    public final float atZ;

    public a(e eVar, T t, T t2, Interpolator interpolator, float f, Float f2) {
        this.aAW = Float.MIN_VALUE;
        this.aAX = Float.MIN_VALUE;
        this.aAY = null;
        this.aAZ = null;
        this.atL = eVar;
        this.aAS = t;
        this.aAT = t2;
        this.aAU = interpolator;
        this.atZ = f;
        this.aAV = f2;
    }

    public a(T t) {
        this.aAW = Float.MIN_VALUE;
        this.aAX = Float.MIN_VALUE;
        this.aAY = null;
        this.aAZ = null;
        this.atL = null;
        this.aAS = t;
        this.aAT = t;
        this.aAU = null;
        this.atZ = Float.MIN_VALUE;
        this.aAV = Float.valueOf(Float.MAX_VALUE);
    }

    public float tu() {
        e eVar = this.atL;
        if (eVar == null) {
            return 0.0f;
        }
        if (this.aAW == Float.MIN_VALUE) {
            this.aAW = (this.atZ - eVar.rs()) / this.atL.ry();
        }
        return this.aAW;
    }

    public float sf() {
        if (this.atL == null) {
            return 1.0f;
        }
        if (this.aAX == Float.MIN_VALUE) {
            if (this.aAV == null) {
                this.aAX = 1.0f;
            } else {
                this.aAX = tu() + ((this.aAV.floatValue() - this.atZ) / this.atL.ry());
            }
        }
        return this.aAX;
    }

    public boolean ua() {
        return this.aAU == null;
    }

    public boolean ab(float f) {
        return f >= tu() && f < sf();
    }

    public String toString() {
        return "Keyframe{startValue=" + this.aAS + ", endValue=" + this.aAT + ", startFrame=" + this.atZ + ", endFrame=" + this.aAV + ", interpolator=" + this.aAU + '}';
    }
}
