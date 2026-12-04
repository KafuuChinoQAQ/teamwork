package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v7.widget.AppCompatImageView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.JsonReader;
import android.util.Log;
import android.view.View;
import java.io.StringReader;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class LottieAnimationView extends AppCompatImageView {
    private static final String TAG = "LottieAnimationView";
    private final i<e> atB;
    private final i<Throwable> atC;
    private final g atD;
    private String atE;
    private int atF;
    private boolean atG;
    private boolean atH;
    private boolean atI;
    private Set<j> atJ;
    private m<e> atK;
    private e atL;

    public LottieAnimationView(Context context) {
        super(context);
        this.atB = new i<e>() { // from class: com.airbnb.lottie.LottieAnimationView.1
            @Override // com.airbnb.lottie.i
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResult(e eVar) {
                LottieAnimationView.this.setComposition(eVar);
            }
        };
        this.atC = new i<Throwable>() { // from class: com.airbnb.lottie.LottieAnimationView.2
            @Override // com.airbnb.lottie.i
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void onResult(Throwable th) {
                throw new IllegalStateException("Unable to parse composition", th);
            }
        };
        this.atD = new g();
        this.atG = false;
        this.atH = false;
        this.atI = false;
        this.atJ = new HashSet();
        b(null);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.atB = new i<e>() { // from class: com.airbnb.lottie.LottieAnimationView.1
            @Override // com.airbnb.lottie.i
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResult(e eVar) {
                LottieAnimationView.this.setComposition(eVar);
            }
        };
        this.atC = new i<Throwable>() { // from class: com.airbnb.lottie.LottieAnimationView.2
            @Override // com.airbnb.lottie.i
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void onResult(Throwable th) {
                throw new IllegalStateException("Unable to parse composition", th);
            }
        };
        this.atD = new g();
        this.atG = false;
        this.atH = false;
        this.atI = false;
        this.atJ = new HashSet();
        b(attributeSet);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.atB = new i<e>() { // from class: com.airbnb.lottie.LottieAnimationView.1
            @Override // com.airbnb.lottie.i
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResult(e eVar) {
                LottieAnimationView.this.setComposition(eVar);
            }
        };
        this.atC = new i<Throwable>() { // from class: com.airbnb.lottie.LottieAnimationView.2
            @Override // com.airbnb.lottie.i
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void onResult(Throwable th) {
                throw new IllegalStateException("Unable to parse composition", th);
            }
        };
        this.atD = new g();
        this.atG = false;
        this.atH = false;
        this.atI = false;
        this.atJ = new HashSet();
        b(attributeSet);
    }

    private void b(AttributeSet attributeSet) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p.a.LottieAnimationView);
        if (!isInEditMode()) {
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(p.a.LottieAnimationView_lottie_rawRes);
            boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(p.a.LottieAnimationView_lottie_fileName);
            boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(p.a.LottieAnimationView_lottie_url);
            if (zHasValue && zHasValue2) {
                throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
            }
            if (zHasValue) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(p.a.LottieAnimationView_lottie_rawRes, 0);
                if (resourceId != 0) {
                    setAnimation(resourceId);
                }
            } else if (zHasValue2) {
                String string2 = typedArrayObtainStyledAttributes.getString(p.a.LottieAnimationView_lottie_fileName);
                if (string2 != null) {
                    setAnimation(string2);
                }
            } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(p.a.LottieAnimationView_lottie_url)) != null) {
                setAnimationFromUrl(string);
            }
        }
        if (typedArrayObtainStyledAttributes.getBoolean(p.a.LottieAnimationView_lottie_autoPlay, false)) {
            this.atG = true;
            this.atH = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(p.a.LottieAnimationView_lottie_loop, false)) {
            this.atD.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(p.a.LottieAnimationView_lottie_repeatMode)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(p.a.LottieAnimationView_lottie_repeatMode, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(p.a.LottieAnimationView_lottie_repeatCount)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(p.a.LottieAnimationView_lottie_repeatCount, -1));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(p.a.LottieAnimationView_lottie_imageAssetsFolder));
        setProgress(typedArrayObtainStyledAttributes.getFloat(p.a.LottieAnimationView_lottie_progress, 0.0f));
        aP(typedArrayObtainStyledAttributes.getBoolean(p.a.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        if (typedArrayObtainStyledAttributes.hasValue(p.a.LottieAnimationView_lottie_colorFilter)) {
            a(new com.airbnb.lottie.c.e("**"), k.avh, new com.airbnb.lottie.g.c(new q(typedArrayObtainStyledAttributes.getColor(p.a.LottieAnimationView_lottie_colorFilter, 0))));
        }
        if (typedArrayObtainStyledAttributes.hasValue(p.a.LottieAnimationView_lottie_scale)) {
            this.atD.setScale(typedArrayObtainStyledAttributes.getFloat(p.a.LottieAnimationView_lottie_scale, 1.0f));
        }
        typedArrayObtainStyledAttributes.recycle();
        rq();
    }

    @Override // android.support.v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        rj();
        rk();
        super.setImageResource(i);
    }

    @Override // android.support.v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        c(drawable, true);
    }

    private void c(Drawable drawable, boolean z) {
        if (z && drawable != this.atD) {
            rj();
        }
        rk();
        super.setImageDrawable(drawable);
    }

    @Override // android.support.v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        rj();
        rk();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        g gVar = this.atD;
        if (drawable2 == gVar) {
            super.invalidateDrawable(gVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.atE = this.atE;
        savedState.atF = this.atF;
        savedState.atN = this.atD.getProgress();
        savedState.atO = this.atD.isAnimating();
        savedState.atP = this.atD.getImageAssetsFolder();
        savedState.repeatMode = this.atD.getRepeatMode();
        savedState.repeatCount = this.atD.getRepeatCount();
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.atE = savedState.atE;
        if (!TextUtils.isEmpty(this.atE)) {
            setAnimation(this.atE);
        }
        this.atF = savedState.atF;
        int i = this.atF;
        if (i != 0) {
            setAnimation(i);
        }
        setProgress(savedState.atN);
        if (savedState.atO) {
            rl();
        }
        this.atD.av(savedState.atP);
        setRepeatMode(savedState.repeatMode);
        setRepeatCount(savedState.repeatCount);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.atH && this.atG) {
            rl();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        if (isAnimating()) {
            rn();
            this.atG = true;
        }
        rj();
        super.onDetachedFromWindow();
    }

    void rj() {
        this.atD.rj();
    }

    public void aP(boolean z) {
        this.atD.aP(z);
    }

    public boolean getUseHardwareAcceleration() {
        return this.atI;
    }

    public void setAnimation(int i) {
        this.atF = i;
        this.atE = null;
        setCompositionTask(f.B(getContext(), i));
    }

    public void setAnimation(String str) {
        this.atE = str;
        this.atF = 0;
        setCompositionTask(f.t(getContext(), str));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        setAnimationFromJson(str, null);
    }

    public void setAnimationFromJson(String str, String str2) {
        setAnimation(new JsonReader(new StringReader(str)), str2);
    }

    public void setAnimation(JsonReader jsonReader, String str) {
        setCompositionTask(f.a(jsonReader, str));
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(f.s(getContext(), str));
    }

    private void setCompositionTask(m<e> mVar) {
        rp();
        rk();
        this.atK = mVar.a(this.atB).c(this.atC);
    }

    private void rk() {
        m<e> mVar = this.atK;
        if (mVar != null) {
            mVar.b(this.atB);
            this.atK.d(this.atC);
        }
    }

    public void setComposition(e eVar) {
        if (d.atu) {
            Log.v(TAG, "Set Composition \n" + eVar);
        }
        this.atD.setCallback(this);
        this.atL = eVar;
        boolean zB = this.atD.b(eVar);
        rq();
        if (getDrawable() != this.atD || zB) {
            setImageDrawable(null);
            setImageDrawable(this.atD);
            requestLayout();
            Iterator<j> it = this.atJ.iterator();
            while (it.hasNext()) {
                it.next().onCompositionLoaded(eVar);
            }
        }
    }

    public e getComposition() {
        return this.atL;
    }

    public void rl() {
        this.atD.rl();
        rq();
    }

    public void rm() {
        this.atD.rm();
        rq();
    }

    public void setMinFrame(int i) {
        this.atD.setMinFrame(i);
    }

    public float getMinFrame() {
        return this.atD.getMinFrame();
    }

    public void setMinProgress(float f) {
        this.atD.setMinProgress(f);
    }

    public void setMaxFrame(int i) {
        this.atD.setMaxFrame(i);
    }

    public float getMaxFrame() {
        return this.atD.getMaxFrame();
    }

    public void setMaxProgress(float f) {
        this.atD.setMaxProgress(f);
    }

    public void setMinAndMaxFrame(int i, int i2) {
        this.atD.setMinAndMaxFrame(i, i2);
    }

    public void setMinAndMaxProgress(float f, float f2) {
        this.atD.setMinAndMaxProgress(f, f2);
    }

    public void setSpeed(float f) {
        this.atD.setSpeed(f);
    }

    public float getSpeed() {
        return this.atD.getSpeed();
    }

    public void a(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.atD.a(animatorUpdateListener);
    }

    public void a(Animator.AnimatorListener animatorListener) {
        this.atD.a(animatorListener);
    }

    @Deprecated
    public void aQ(boolean z) {
        this.atD.setRepeatCount(z ? -1 : 0);
    }

    public void setRepeatMode(int i) {
        this.atD.setRepeatMode(i);
    }

    public int getRepeatMode() {
        return this.atD.getRepeatMode();
    }

    public void setRepeatCount(int i) {
        this.atD.setRepeatCount(i);
    }

    public int getRepeatCount() {
        return this.atD.getRepeatCount();
    }

    public boolean isAnimating() {
        return this.atD.isAnimating();
    }

    public void setImageAssetsFolder(String str) {
        this.atD.av(str);
    }

    public String getImageAssetsFolder() {
        return this.atD.getImageAssetsFolder();
    }

    public void setImageAssetDelegate(c cVar) {
        this.atD.setImageAssetDelegate(cVar);
    }

    public void setFontAssetDelegate(b bVar) {
        this.atD.setFontAssetDelegate(bVar);
    }

    public void setTextDelegate(r rVar) {
        this.atD.setTextDelegate(rVar);
    }

    public <T> void a(com.airbnb.lottie.c.e eVar, T t, com.airbnb.lottie.g.c<T> cVar) {
        this.atD.a(eVar, t, cVar);
    }

    public void setScale(float f) {
        this.atD.setScale(f);
        if (getDrawable() == this.atD) {
            c(null, false);
            c(this.atD, false);
        }
    }

    public float getScale() {
        return this.atD.getScale();
    }

    public void rn() {
        this.atD.rn();
        rq();
    }

    public void ro() {
        this.atD.ro();
        rq();
    }

    public void setFrame(int i) {
        this.atD.setFrame(i);
    }

    public int getFrame() {
        return this.atD.getFrame();
    }

    public void setProgress(float f) {
        this.atD.setProgress(f);
    }

    public float getProgress() {
        return this.atD.getProgress();
    }

    public long getDuration() {
        e eVar = this.atL;
        if (eVar != null) {
            return (long) eVar.rr();
        }
        return 0L;
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.atD.setPerformanceTrackingEnabled(z);
    }

    public o getPerformanceTracker() {
        return this.atD.getPerformanceTracker();
    }

    private void rp() {
        this.atL = null;
        this.atD.rp();
    }

    private void rq() {
        setLayerType(this.atI && this.atD.isAnimating() ? 2 : 1, null);
    }

    public boolean a(j jVar) {
        return this.atJ.add(jVar);
    }

    private static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.airbnb.lottie.LottieAnimationView.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eY, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        String atE;
        int atF;
        float atN;
        boolean atO;
        String atP;
        int repeatCount;
        int repeatMode;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.atE = parcel.readString();
            this.atN = parcel.readFloat();
            this.atO = parcel.readInt() == 1;
            this.atP = parcel.readString();
            this.repeatMode = parcel.readInt();
            this.repeatCount = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.atE);
            parcel.writeFloat(this.atN);
            parcel.writeInt(this.atO ? 1 : 0);
            parcel.writeString(this.atP);
            parcel.writeInt(this.repeatMode);
            parcel.writeInt(this.repeatCount);
        }
    }
}
