package com.airbnb.lottie.f;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public class c extends a implements Choreographer.FrameCallback {
    private com.airbnb.lottie.e atL;
    private float aAH = 1.0f;
    private boolean aAI = false;
    private long aAJ = 0;
    private float aAK = 0.0f;
    private int repeatCount = 0;
    private float aAL = -2.14748365E9f;
    private float aAM = 2.14748365E9f;
    protected boolean aAN = false;

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(tS());
    }

    public float tS() {
        com.airbnb.lottie.e eVar = this.atL;
        if (eVar == null) {
            return 0.0f;
        }
        return (this.aAK - eVar.rs()) / (this.atL.rt() - this.atL.rs());
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        if (this.atL == null) {
            return 0.0f;
        }
        if (sH()) {
            return (getMaxFrame() - this.aAK) / (getMaxFrame() - getMinFrame());
        }
        return (this.aAK - getMinFrame()) / (getMaxFrame() - getMinFrame());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        com.airbnb.lottie.e eVar = this.atL;
        if (eVar == null) {
            return 0L;
        }
        return (long) eVar.rr();
    }

    public float tT() {
        return this.aAK;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.aAN;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        tW();
        if (this.atL == null || !isRunning()) {
            return;
        }
        long jNanoTime = System.nanoTime();
        float fTU = (jNanoTime - this.aAJ) / tU();
        float f = this.aAK;
        if (sH()) {
            fTU = -fTU;
        }
        this.aAK = f + fTU;
        boolean z = !e.g(this.aAK, getMinFrame(), getMaxFrame());
        this.aAK = e.b(this.aAK, getMinFrame(), getMaxFrame());
        this.aAJ = jNanoTime;
        tR();
        if (z) {
            if (getRepeatCount() != -1 && this.repeatCount >= getRepeatCount()) {
                this.aAK = getMaxFrame();
                tX();
                aS(sH());
            } else {
                tP();
                this.repeatCount++;
                if (getRepeatMode() == 2) {
                    this.aAI = !this.aAI;
                    tV();
                } else {
                    this.aAK = sH() ? getMaxFrame() : getMinFrame();
                }
                this.aAJ = jNanoTime;
            }
        }
        tY();
    }

    private float tU() {
        com.airbnb.lottie.e eVar = this.atL;
        if (eVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / eVar.getFrameRate()) / Math.abs(this.aAH);
    }

    public void rp() {
        this.atL = null;
        this.aAL = -2.14748365E9f;
        this.aAM = 2.14748365E9f;
    }

    public void setComposition(com.airbnb.lottie.e eVar) {
        boolean z = this.atL == null;
        this.atL = eVar;
        if (z) {
            aZ((int) Math.max(this.aAL, eVar.rs()), (int) Math.min(this.aAM, eVar.rt()));
        } else {
            aZ((int) eVar.rs(), (int) eVar.rt());
        }
        setFrame((int) this.aAK);
        this.aAJ = System.nanoTime();
    }

    public void setFrame(int i) {
        float f = i;
        if (this.aAK == f) {
            return;
        }
        this.aAK = e.b(f, getMinFrame(), getMaxFrame());
        this.aAJ = System.nanoTime();
        tR();
    }

    public void setMinFrame(int i) {
        aZ(i, (int) this.aAM);
    }

    public void setMaxFrame(int i) {
        aZ((int) this.aAL, i);
    }

    public void aZ(int i, int i2) {
        com.airbnb.lottie.e eVar = this.atL;
        float fRs = eVar == null ? -3.4028235E38f : eVar.rs();
        com.airbnb.lottie.e eVar2 = this.atL;
        float fRt = eVar2 == null ? Float.MAX_VALUE : eVar2.rt();
        float f = i;
        this.aAL = e.b(f, fRs, fRt);
        float f2 = i2;
        this.aAM = e.b(f2, fRs, fRt);
        setFrame((int) e.b(this.aAK, f, f2));
    }

    public void tV() {
        setSpeed(-getSpeed());
    }

    public void setSpeed(float f) {
        this.aAH = f;
    }

    public float getSpeed() {
        return this.aAH;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.aAI) {
            return;
        }
        this.aAI = false;
        tV();
    }

    public void rl() {
        this.aAN = true;
        aR(sH());
        setFrame((int) (sH() ? getMaxFrame() : getMinFrame()));
        this.aAJ = System.nanoTime();
        this.repeatCount = 0;
        tW();
    }

    public void rD() {
        tX();
        aS(sH());
    }

    public void ro() {
        tX();
    }

    public void rm() {
        this.aAN = true;
        tW();
        this.aAJ = System.nanoTime();
        if (sH() && tT() == getMinFrame()) {
            this.aAK = getMaxFrame();
        } else {
            if (sH() || tT() != getMaxFrame()) {
                return;
            }
            this.aAK = getMinFrame();
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        tQ();
        tX();
    }

    private boolean sH() {
        return getSpeed() < 0.0f;
    }

    public float getMinFrame() {
        com.airbnb.lottie.e eVar = this.atL;
        if (eVar == null) {
            return 0.0f;
        }
        float f = this.aAL;
        return f == -2.14748365E9f ? eVar.rs() : f;
    }

    public float getMaxFrame() {
        com.airbnb.lottie.e eVar = this.atL;
        if (eVar == null) {
            return 0.0f;
        }
        float f = this.aAM;
        return f == 2.14748365E9f ? eVar.rt() : f;
    }

    protected void tW() {
        if (isRunning()) {
            aT(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    protected void tX() {
        aT(true);
    }

    protected void aT(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.aAN = false;
        }
    }

    private void tY() {
        if (this.atL == null) {
            return;
        }
        float f = this.aAK;
        if (f < this.aAL || f > this.aAM) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.aAL), Float.valueOf(this.aAM), Float.valueOf(this.aAK)));
        }
    }
}
