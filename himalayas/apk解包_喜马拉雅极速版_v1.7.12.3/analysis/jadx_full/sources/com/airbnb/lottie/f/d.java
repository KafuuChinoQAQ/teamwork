package com.airbnb.lottie.f;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private float aAO;
    private int n;

    public void aa(float f) {
        this.aAO += f;
        this.n++;
        int i = this.n;
        if (i == Integer.MAX_VALUE) {
            this.aAO /= 2.0f;
            this.n = i / 2;
        }
    }
}
