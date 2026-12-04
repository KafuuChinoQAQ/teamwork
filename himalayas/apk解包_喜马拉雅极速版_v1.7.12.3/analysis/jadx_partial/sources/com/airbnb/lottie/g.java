package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.View;
import com.airbnb.lottie.e.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class g extends Drawable implements Animatable, Drawable.Callback {
    private static final String TAG = "g";
    private e atL;
    private String atP;
    private com.airbnb.lottie.b.b auq;
    private c aur;
    private com.airbnb.lottie.b.a aus;
    b aut;
    r auu;
    private boolean auv;
    private com.airbnb.lottie.c.c.b auw;
    private boolean aux;
    private final Matrix aul = new Matrix();
    private final com.airbnb.lottie.f.c aum = new com.airbnb.lottie.f.c();
    private float aun = 1.0f;
    private final Set<Object> auo = new HashSet();
    private final ArrayList<a> aup = new ArrayList<>();
    private int alpha = 255;

    private interface a {
        void c(e eVar);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public g() {
        this.aum.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.airbnb.lottie.g.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (g.this.auw != null) {
                    g.this.auw.setProgress(g.this.aum.tS());
                }
            }
        });
    }

    public boolean rB() {
        return this.auv;
    }

    public void aP(boolean z) {
        if (this.auv == z) {
            return;
        }
        if (Build.VERSION.SDK_INT < 19) {
            Log.w(TAG, "Merge paths are not supported pre-Kit Kat.");
            return;
        }
        this.auv = z;
        if (this.atL != null) {
            rC();
        }
    }

    public void av(String str) {
        this.atP = str;
    }

    public String getImageAssetsFolder() {
        return this.atP;
    }

    public void rj() {
        com.airbnb.lottie.b.b bVar = this.auq;
        if (bVar != null) {
            bVar.rj();
        }
    }

    public boolean b(e eVar) {
        if (this.atL == eVar) {
            return false;
        }
        rp();
        this.atL = eVar;
        rC();
        this.aum.setComposition(eVar);
        setProgress(this.aum.getAnimatedFraction());
        setScale(this.aun);
        rG();
        Iterator it = new ArrayList(this.aup).iterator();
        while (it.hasNext()) {
            ((a) it.next()).c(eVar);
            it.remove();
        }
        this.aup.clear();
        eVar.setPerformanceTrackingEnabled(this.aux);
        return true;
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.aux = z;
        e eVar = this.atL;
        if (eVar != null) {
            eVar.setPerformanceTrackingEnabled(z);
        }
    }

    public o getPerformanceTracker() {
        e eVar = this.atL;
        if (eVar != null) {
            return eVar.getPerformanceTracker();
        }
        return null;
    }

    private void rC() {
        this.auw = new com.airbnb.lottie.c.c.b(this, s.d(this.atL), this.atL.ru(), this.atL);
    }

    public void rp() {
        rj();
        if (this.aum.isRunning()) {
            this.aum.cancel();
        }
        this.atL = null;
        this.auw = null;
        this.auq = null;
        this.aum.rp();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.alpha = i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.alpha;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Log.w("LOTTIE", "Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f;
        d.beginSection("Drawable#draw");
        if (this.auw == null) {
            return;
        }
        float f2 = this.aun;
        float fJ = j(canvas);
        if (f2 > fJ) {
            f = this.aun / fJ;
        } else {
            fJ = f2;
            f = 1.0f;
        }
        if (f > 1.0f) {
            canvas.save();
            float fWidth = this.atL.getBounds().width() / 2.0f;
            float fHeight = this.atL.getBounds().height() / 2.0f;
            float f3 = fWidth * fJ;
            float f4 = fHeight * fJ;
            canvas.translate((getScale() * fWidth) - f3, (getScale() * fHeight) - f4);
            canvas.scale(f, f, f3, f4);
        }
        this.aul.reset();
        this.aul.preScale(fJ, fJ);
        this.auw.a(canvas, this.aul, this.alpha);
        d.as("Drawable#draw");
        if (f > 1.0f) {
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        rl();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        rD();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return isAnimating();
    }

    public void rl() {
        if (this.auw == null) {
            this.aup.add(new a() { // from class: com.airbnb.lottie.g.5
                @Override // com.airbnb.lottie.g.a
                public void c(e eVar) {
                    g.this.rl();
                }
            });
        } else {
            this.aum.rl();
        }
    }

    public void rD() {
        this.aup.clear();
        this.aum.rD();
    }

    public void rm() {
        if (this.auw == null) {
            this.aup.add(new a() { // from class: com.airbnb.lottie.g.6
                @Override // com.airbnb.lottie.g.a
                public void c(e eVar) {
                    g.this.rm();
                }
            });
        } else {
            this.aum.rm();
        }
    }

    public void setMinFrame(final int i) {
        if (this.atL == null) {
            this.aup.add(new a() { // from class: com.airbnb.lottie.g.7
                @Override // com.airbnb.lottie.g.a
                public void c(e eVar) {
                    g.this.setMinFrame(i);
                }
            });
        } else {
            this.aum.setMinFrame(i);
        }
    }

    public float getMinFrame() {
        return this.aum.getMinFrame();
    }

    public void setMinProgress(final float f) {
        e eVar = this.atL;
        if (eVar == null) {
            this.aup.add(new a() { // from class: com.airbnb.lottie.g.8
                @Override // com.airbnb.lottie.g.a
                public void c(e eVar2) {
                    g.this.setMinProgress(f);
                }
            });
        } else {
            setMinFrame((int) com.airbnb.lottie.f.e.a(eVar.rs(), this.atL.rt(), f));
        }
    }

    public void setMaxFrame(final int i) {
        if (this.atL == null) {
            this.aup.add(new a() { // from class: com.airbnb.lottie.g.9
                @Override // com.airbnb.lottie.g.a
                public void c(e eVar) {
                    g.this.setMaxFrame(i);
                }
            });
        } else {
            this.aum.setMaxFrame(i);
        }
    }

    public float getMaxFrame() {
        return this.aum.getMaxFrame();
    }

    public void setMaxProgress(final float f) {
        e eVar = this.atL;
        if (eVar == null) {
            this.aup.add(new a() { // from class: com.airbnb.lottie.g.10
                @Override // com.airbnb.lottie.g.a
                public void c(e eVar2) {
                    g.this.setMaxProgress(f);
                }
            });
        } else {
            setMaxFrame((int) com.airbnb.lottie.f.e.a(eVar.rs(), this.atL.rt(), f));
        }
    }

    public void setMinAndMaxFrame(final int i, final int i2) {
        if (this.atL == null) {
            this.aup.add(new a() { // from class: com.airbnb.lottie.g.11
                @Override // com.airbnb.lottie.g.a
                public void c(e eVar) {
                    g.this.setMinAndMaxFrame(i, i2);
                }
            });
        } else {
            this.aum.aZ(i, i2);
        }
    }

    public void setMinAndMaxProgress(final float f, final float f2) {
        e eVar = this.atL;
        if (eVar == null) {
            this.aup.add(new a() { // from class: com.airbnb.lottie.g.12
                @Override // com.airbnb.lottie.g.a
                public void c(e eVar2) {
                    g.this.setMinAndMaxProgress(f, f2);
                }
            });
        } else {
            setMinAndMaxFrame((int) com.airbnb.lottie.f.e.a(eVar.rs(), this.atL.rt(), f), (int) com.airbnb.lottie.f.e.a(this.atL.rs(), this.atL.rt(), f2));
        }
    }

    public void setSpeed(float f) {
        this.aum.setSpeed(f);
    }

    public float getSpeed() {
        return this.aum.getSpeed();
    }

    public void a(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.aum.addUpdateListener(animatorUpdateListener);
    }

    public void a(Animator.AnimatorListener animatorListener) {
        this.aum.addListener(animatorListener);
    }

    public void setFrame(final int i) {
        if (this.atL == null) {
            this.aup.add(new a() { // from class: com.airbnb.lottie.g.2
                @Override // com.airbnb.lottie.g.a
                public void c(e eVar) {
                    g.this.setFrame(i);
                }
            });
        } else {
            this.aum.setFrame(i);
        }
    }

    public int getFrame() {
        return (int) this.aum.tT();
    }

    public void setProgress(final float f) {
        e eVar = this.atL;
        if (eVar == null) {
            this.aup.add(new a() { // from class: com.airbnb.lottie.g.3
                @Override // com.airbnb.lottie.g.a
                public void c(e eVar2) {
                    g.this.setProgress(f);
                }
            });
        } else {
            setFrame((int) com.airbnb.lottie.f.e.a(eVar.rs(), this.atL.rt(), f));
        }
    }

    @Deprecated
    public void aQ(boolean z) {
        this.aum.setRepeatCount(z ? -1 : 0);
    }

    public void setRepeatMode(int i) {
        this.aum.setRepeatMode(i);
    }

    public int getRepeatMode() {
        return this.aum.getRepeatMode();
    }

    public void setRepeatCount(int i) {
        this.aum.setRepeatCount(i);
    }

    public int getRepeatCount() {
        return this.aum.getRepeatCount();
    }

    public boolean isAnimating() {
        return this.aum.isRunning();
    }

    public void setScale(float f) {
        this.aun = f;
        rG();
    }

    public void setImageAssetDelegate(c cVar) {
        this.aur = cVar;
        com.airbnb.lottie.b.b bVar = this.auq;
        if (bVar != null) {
            bVar.a(cVar);
        }
    }

    public void setFontAssetDelegate(b bVar) {
        this.aut = bVar;
        com.airbnb.lottie.b.a aVar = this.aus;
        if (aVar != null) {
            aVar.a(bVar);
        }
    }

    public void setTextDelegate(r rVar) {
        this.auu = rVar;
    }

    public r rE() {
        return this.auu;
    }

    public boolean rF() {
        return this.auu == null && this.atL.rv().size() > 0;
    }

    public float getScale() {
        return this.aun;
    }

    public e getComposition() {
        return this.atL;
    }

    private void rG() {
        if (this.atL == null) {
            return;
        }
        float scale = getScale();
        setBounds(0, 0, (int) (this.atL.getBounds().width() * scale), (int) (this.atL.getBounds().height() * scale));
    }

    public void rn() {
        this.aup.clear();
        this.aum.cancel();
    }

    public void ro() {
        this.aup.clear();
        this.aum.ro();
    }

    public float getProgress() {
        return this.aum.tS();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        e eVar = this.atL;
        if (eVar == null) {
            return -1;
        }
        return (int) (eVar.getBounds().width() * getScale());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        e eVar = this.atL;
        if (eVar == null) {
            return -1;
        }
        return (int) (eVar.getBounds().height() * getScale());
    }

    public List<com.airbnb.lottie.c.e> a(com.airbnb.lottie.c.e eVar) {
        if (this.auw == null) {
            Log.w("LOTTIE", "Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.auw.a(eVar, 0, arrayList, new com.airbnb.lottie.c.e(new String[0]));
        return arrayList;
    }

    public <T> void a(final com.airbnb.lottie.c.e eVar, final T t, final com.airbnb.lottie.g.c<T> cVar) {
        if (this.auw == null) {
            this.aup.add(new a() { // from class: com.airbnb.lottie.g.4
                @Override // com.airbnb.lottie.g.a
                public void c(e eVar2) {
                    g.this.a(eVar, t, cVar);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (eVar.st() != null) {
            eVar.st().a(t, cVar);
        } else {
            List<com.airbnb.lottie.c.e> listA = a(eVar);
            for (int i = 0; i < listA.size(); i++) {
                listA.get(i).st().a(t, cVar);
            }
            zIsEmpty = true ^ listA.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t == k.avg) {
                setProgress(getProgress());
            }
        }
    }

    public Bitmap aw(String str) {
        com.airbnb.lottie.b.b bVarRH = rH();
        if (bVarRH != null) {
            return bVarRH.aA(str);
        }
        return null;
    }

    private com.airbnb.lottie.b.b rH() {
        if (getCallback() == null) {
            return null;
        }
        com.airbnb.lottie.b.b bVar = this.auq;
        if (bVar != null && !bVar.ad(getContext())) {
            this.auq.rj();
            this.auq = null;
        }
        if (this.auq == null) {
            this.auq = new com.airbnb.lottie.b.b(getCallback(), this.atP, this.aur, this.atL.rx());
        }
        return this.auq;
    }

    public Typeface g(String str, String str2) {
        com.airbnb.lottie.b.a aVarRI = rI();
        if (aVarRI != null) {
            return aVarRI.g(str, str2);
        }
        return null;
    }

    private com.airbnb.lottie.b.a rI() {
        if (getCallback() == null) {
            return null;
        }
        if (this.aus == null) {
            this.aus = new com.airbnb.lottie.b.a(getCallback(), this.aut);
        }
        return this.aus;
    }

    private Context getContext() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    private float j(Canvas canvas) {
        return Math.min(canvas.getWidth() / this.atL.getBounds().width(), canvas.getHeight() / this.atL.getBounds().height());
    }
}
