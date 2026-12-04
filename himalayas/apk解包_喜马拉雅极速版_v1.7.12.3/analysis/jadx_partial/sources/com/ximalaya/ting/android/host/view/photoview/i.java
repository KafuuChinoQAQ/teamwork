package com.ximalaya.ting.android.host.view.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes2.dex */
public class i implements View.OnLayoutChangeListener, View.OnTouchListener, c {
    private static float cCc = 3.0f;
    private static float cCd = 1.75f;
    private static float cCe = 1.0f;
    private static int cCf = 200;
    private static int cCg = 1;
    private ImageView cAF;
    private float cCB;
    private boolean cCD;
    private GestureDetector cCn;
    private com.ximalaya.ting.android.host.view.photoview.b cCo;
    private d cCt;
    private f cCu;
    private e cCv;
    private View.OnLongClickListener cCw;
    private g cCx;
    private h cCy;
    private b cCz;
    private View.OnClickListener kr;
    private Interpolator mInterpolator = new AccelerateDecelerateInterpolator();
    private int cCh = cCf;
    private float cCi = cCe;
    private float cCj = cCd;
    private float cCk = cCc;
    private boolean cCl = true;
    private boolean cCm = false;
    private final Matrix cCp = new Matrix();
    private final Matrix cCq = new Matrix();
    private final Matrix cCr = new Matrix();
    private final RectF cCs = new RectF();
    private final float[] Ax = new float[9];
    private int cCA = 2;
    private boolean cCC = true;
    private ImageView.ScaleType wd = ImageView.ScaleType.FIT_CENTER;

    public i(ImageView imageView) {
        this.cAF = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (imageView.isInEditMode()) {
            return;
        }
        this.cCB = 0.0f;
        this.cCo = new com.ximalaya.ting.android.host.view.photoview.b(imageView.getContext(), this);
        this.cCn = new GestureDetector(imageView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.ximalaya.ting.android.host.view.photoview.i.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                if (i.this.cCw != null) {
                    i.this.cCw.onLongClick(i.this.cAF);
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (i.this.cCy == null || i.this.getScale() > i.cCe || android.support.v4.view.g.e(motionEvent) > i.cCg || android.support.v4.view.g.e(motionEvent2) > i.cCg) {
                    return false;
                }
                return i.this.cCy.onFling(motionEvent, motionEvent2, f, f2);
            }
        });
        this.cCn.setOnDoubleTapListener(new GestureDetector.OnDoubleTapListener() { // from class: com.ximalaya.ting.android.host.view.photoview.i.2
            @Override // android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTapEvent(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                if (i.this.kr != null) {
                    i.this.kr.onClick(i.this.cAF);
                }
                RectF displayRect = i.this.getDisplayRect();
                if (displayRect == null) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (!displayRect.contains(x, y)) {
                    if (i.this.cCv == null) {
                        return false;
                    }
                    i.this.cCv.n(i.this.cAF);
                    return false;
                }
                float fWidth = (x - displayRect.left) / displayRect.width();
                float fHeight = (y - displayRect.top) / displayRect.height();
                if (i.this.cCu == null) {
                    return true;
                }
                i.this.cCu.a(i.this.cAF, fWidth, fHeight);
                return true;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                try {
                    float scale = i.this.getScale();
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (scale < i.this.getMediumScale()) {
                        i.this.setScale(i.this.getMediumScale(), x, y, true);
                    } else if (scale >= i.this.getMediumScale() && scale < i.this.getMaximumScale()) {
                        i.this.setScale(i.this.getMaximumScale(), x, y, true);
                    } else {
                        i.this.setScale(i.this.getMinimumScale(), x, y, true);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
                return true;
            }
        });
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.cCn.setOnDoubleTapListener(onDoubleTapListener);
    }

    public void setOnScaleChangeListener(g gVar) {
        this.cCx = gVar;
    }

    public void setOnSingleFlingListener(h hVar) {
        this.cCy = hVar;
    }

    public RectF getDisplayRect() {
        aiv();
        return f(ais());
    }

    public void setRotationTo(float f) {
        this.cCr.setRotate(f % 360.0f);
        aiu();
    }

    public void setRotationBy(float f) {
        this.cCr.postRotate(f % 360.0f);
        aiu();
    }

    public float getMinimumScale() {
        return this.cCi;
    }

    public float getMediumScale() {
        return this.cCj;
    }

    public float getMaximumScale() {
        return this.cCk;
    }

    public float getScale() {
        return (float) Math.sqrt(((float) Math.pow(a(this.cCr, 0), 2.0d)) + ((float) Math.pow(a(this.cCr, 3), 2.0d)));
    }

    public ImageView.ScaleType getScaleType() {
        return this.wd;
    }

    @Override // com.ximalaya.ting.android.host.view.photoview.c
    public void F(float f, float f2) {
        if (this.cCo.aiq()) {
            return;
        }
        this.cCr.postTranslate(f, f2);
        aiu();
        ViewParent parent = this.cAF.getParent();
        if (!this.cCl || this.cCo.aiq() || this.cCm) {
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
                return;
            }
            return;
        }
        int i = this.cCA;
        if ((i == 2 || ((i == 0 && f >= 1.0f) || (this.cCA == 1 && f <= -1.0f))) && parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
    }

    @Override // com.ximalaya.ting.android.host.view.photoview.c
    public void j(float f, float f2, float f3, float f4) {
        this.cCz = new b(this.cAF.getContext());
        this.cCz.u(o(this.cAF), p(this.cAF), (int) f3, (int) f4);
        this.cAF.post(this.cCz);
    }

    public void setNeedToFitScreen(boolean z) {
        this.cCD = z;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        H(this.cAF.getDrawable());
    }

    @Override // com.ximalaya.ting.android.host.view.photoview.c
    public void h(float f, float f2, float f3) {
        if (getScale() < this.cCk || f < 1.0f) {
            if (getScale() > this.cCi || f > 1.0f) {
                g gVar = this.cCx;
                if (gVar != null) {
                    gVar.i(f, f2, f3);
                }
                this.cCr.postScale(f, f, f2, f3);
                aiu();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    /* JADX WARN: Code duplicated, block: B:19:0x0051  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        RectF displayRect;
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (!this.cCC || !j.q((ImageView) view)) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 3) {
            switch (action) {
                case 0:
                    ViewParent parent = view.getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                    aiw();
                    z = false;
                    break;
                case 1:
                    if (getScale() >= this.cCi && (displayRect = getDisplayRect()) != null) {
                        view.post(new a(getScale(), this.cCi, displayRect.centerX(), displayRect.centerY()));
                        z = true;
                    } else {
                        z = false;
                    }
                    break;
                default:
                    z = false;
                    break;
            }
        } else if (getScale() >= this.cCi) {
            z = false;
        } else {
            z = false;
        }
        com.ximalaya.ting.android.host.view.photoview.b bVar = this.cCo;
        if (bVar != null) {
            boolean zAiq = bVar.aiq();
            boolean zAir = this.cCo.air();
            boolean zOnTouchEvent = this.cCo.onTouchEvent(motionEvent);
            boolean z4 = (zAiq || this.cCo.aiq()) ? false : true;
            boolean z5 = (zAir || this.cCo.air()) ? false : true;
            if (z4 && z5) {
                z3 = true;
            }
            this.cCm = z3;
            z2 = zOnTouchEvent;
        } else {
            z2 = z;
        }
        GestureDetector gestureDetector = this.cCn;
        if (gestureDetector == null || !gestureDetector.onTouchEvent(motionEvent)) {
            return z2;
        }
        return true;
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.cCl = z;
    }

    public void setMinimumScale(float f) {
        j.j(f, this.cCj, this.cCk);
        this.cCi = f;
    }

    public void setMediumScale(float f) {
        j.j(this.cCi, f, this.cCk);
        this.cCj = f;
    }

    public void setMaximumScale(float f) {
        j.j(this.cCi, this.cCj, f);
        this.cCk = f;
    }

    public void setScaleLevels(float f, float f2, float f3) {
        j.j(f, f2, f3);
        this.cCi = f;
        this.cCj = f2;
        this.cCk = f3;
    }

    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.cCw = onLongClickListener;
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.kr = onClickListener;
    }

    public void setOnMatrixChangeListener(d dVar) {
        this.cCt = dVar;
    }

    public void setOnPhotoTapListener(f fVar) {
        this.cCu = fVar;
    }

    public void setOnOutsidePhotoTapListener(e eVar) {
        this.cCv = eVar;
    }

    public void setScale(float f) {
        setScale(f, false);
    }

    public void setScale(float f, boolean z) {
        setScale(f, this.cAF.getRight() / 2, this.cAF.getBottom() / 2, z);
    }

    public void setScale(float f, float f2, float f3, boolean z) {
        if (f < this.cCi || f > this.cCk) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        }
        if (z) {
            this.cAF.post(new a(getScale(), f, f2, f3));
        } else {
            this.cCr.setScale(f, f, f2, f3);
            aiu();
        }
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        if (!j.a(scaleType) || scaleType == this.wd) {
            return;
        }
        this.wd = scaleType;
        update();
    }

    public void setZoomable(boolean z) {
        this.cCC = z;
        update();
    }

    public void update() {
        if (this.cCC) {
            H(this.cAF.getDrawable());
        } else {
            ait();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Matrix ais() {
        this.cCq.set(this.cCp);
        this.cCq.postConcat(this.cCr);
        return this.cCq;
    }

    public Matrix getImageMatrix() {
        return this.cCq;
    }

    public void setZoomTransitionDuration(int i) {
        this.cCh = i;
    }

    private float a(Matrix matrix, int i) {
        matrix.getValues(this.Ax);
        return this.Ax[i];
    }

    private void ait() {
        this.cCr.reset();
        setRotationBy(this.cCB);
        e(ais());
        aiv();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Matrix matrix) {
        RectF rectFF;
        this.cAF.setImageMatrix(matrix);
        if (this.cCt == null || (rectFF = f(matrix)) == null) {
            return;
        }
        this.cCt.b(rectFF);
    }

    private void aiu() {
        if (aiv()) {
            e(ais());
        }
    }

    private RectF f(Matrix matrix) {
        Drawable drawable = this.cAF.getDrawable();
        if (drawable == null) {
            return null;
        }
        this.cCs.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.cCs);
        return this.cCs;
    }

    private void H(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        float fO = o(this.cAF);
        float fP = p(this.cAF);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.cCp.reset();
        float f = intrinsicWidth;
        float f2 = fO / f;
        float f3 = intrinsicHeight;
        float f4 = fP / f3;
        if (this.wd == ImageView.ScaleType.CENTER) {
            this.cCp.postTranslate((fO - f) / 2.0f, (fP - f3) / 2.0f);
        } else if (this.wd == ImageView.ScaleType.CENTER_CROP) {
            float fMax = Math.max(f2, f4);
            this.cCp.postScale(fMax, fMax);
            this.cCp.postTranslate((fO - (f * fMax)) / 2.0f, (fP - (f3 * fMax)) / 2.0f);
        } else if (this.wd == ImageView.ScaleType.CENTER_INSIDE) {
            float fMin = Math.min(1.0f, Math.min(f2, f4));
            this.cCp.postScale(fMin, fMin);
            this.cCp.postTranslate((fO - (f * fMin)) / 2.0f, (fP - (f3 * fMin)) / 2.0f);
        } else {
            RectF rectF = new RectF(0.0f, 0.0f, f, f3);
            RectF rectF2 = new RectF(0.0f, 0.0f, fO, fP);
            if (((int) this.cCB) % 180 != 0) {
                rectF = new RectF(0.0f, 0.0f, f3, f);
            }
            switch (AnonymousClass3.wh[this.wd.ordinal()]) {
                case 1:
                    this.cCp.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                    break;
                case 2:
                    this.cCp.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                    break;
                case 3:
                    this.cCp.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                    break;
                case 4:
                    this.cCp.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                    break;
            }
        }
        ait();
        if (this.cCD) {
            setScale(this.cCj, this.cAF.getRight() / 2, this.cAF.getTop(), false);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.view.photoview.i$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] wh = new int[ImageView.ScaleType.values().length];

        static {
            try {
                wh[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                wh[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                wh[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                wh[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private boolean aiv() {
        float f;
        RectF rectFF = f(ais());
        if (rectFF == null) {
            return false;
        }
        float fHeight = rectFF.height();
        float fWidth = rectFF.width();
        float fP = p(this.cAF);
        float f2 = 0.0f;
        if (fHeight <= fP) {
            switch (AnonymousClass3.wh[this.wd.ordinal()]) {
                case 2:
                    f = -rectFF.top;
                    break;
                case 3:
                    f = (fP - fHeight) - rectFF.top;
                    break;
                default:
                    f = ((fP - fHeight) / 2.0f) - rectFF.top;
                    break;
            }
        } else if (rectFF.top > 0.0f) {
            f = -rectFF.top;
        } else {
            f = rectFF.bottom < fP ? fP - rectFF.bottom : 0.0f;
        }
        float fO = o(this.cAF);
        if (fWidth <= fO) {
            switch (AnonymousClass3.wh[this.wd.ordinal()]) {
                case 2:
                    f2 = -rectFF.left;
                    break;
                case 3:
                    f2 = (fO - fWidth) - rectFF.left;
                    break;
                default:
                    f2 = ((fO - fWidth) / 2.0f) - rectFF.left;
                    break;
            }
            this.cCA = 2;
        } else if (rectFF.left > 0.0f) {
            this.cCA = 0;
            f2 = -rectFF.left;
        } else if (rectFF.right < fO) {
            f2 = fO - rectFF.right;
            this.cCA = 1;
        } else {
            this.cCA = -1;
        }
        this.cCr.postTranslate(f2, f);
        return true;
    }

    private int o(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    private int p(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    private void aiw() {
        b bVar = this.cCz;
        if (bVar != null) {
            bVar.aiw();
            this.cCz = null;
        }
    }

    private class a implements Runnable {
        private final float cCF;
        private final float cCG;
        private final float cCH;
        private final float cCI;
        private final long mStartTime = System.currentTimeMillis();

        public a(float f, float f2, float f3, float f4) {
            this.cCF = f3;
            this.cCG = f4;
            this.cCH = f;
            this.cCI = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            float fAiz = aiz();
            float f = this.cCH;
            i.this.h((f + ((this.cCI - f) * fAiz)) / i.this.getScale(), this.cCF, this.cCG);
            if (fAiz < 1.0f) {
                com.ximalaya.ting.android.host.view.photoview.a.postOnAnimation(i.this.cAF, this);
            }
        }

        private float aiz() {
            return i.this.mInterpolator.getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.mStartTime) * 1.0f) / i.this.cCh));
        }
    }

    private class b implements Runnable {
        private int cCJ;
        private int mCurrentY;
        private final OverScroller qq;

        public b(Context context) {
            this.qq = new OverScroller(context);
        }

        public void aiw() {
            this.qq.forceFinished(true);
        }

        public void u(int i, int i2, int i3, int i4) {
            int i5;
            int iRound;
            int i6;
            int iRound2;
            RectF displayRect = i.this.getDisplayRect();
            if (displayRect == null) {
                return;
            }
            int iRound3 = Math.round(-displayRect.left);
            float f = i;
            if (f < displayRect.width()) {
                iRound = Math.round(displayRect.width() - f);
                i5 = 0;
            } else {
                i5 = iRound3;
                iRound = i5;
            }
            int iRound4 = Math.round(-displayRect.top);
            float f2 = i2;
            if (f2 < displayRect.height()) {
                iRound2 = Math.round(displayRect.height() - f2);
                i6 = 0;
            } else {
                i6 = iRound4;
                iRound2 = i6;
            }
            this.cCJ = iRound3;
            this.mCurrentY = iRound4;
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.qq.fling(iRound3, iRound4, i3, i4, i5, iRound, i6, iRound2, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.qq.isFinished() && this.qq.computeScrollOffset()) {
                int currX = this.qq.getCurrX();
                int currY = this.qq.getCurrY();
                i.this.cCr.postTranslate(this.cCJ - currX, this.mCurrentY - currY);
                i iVar = i.this;
                iVar.e(iVar.ais());
                this.cCJ = currX;
                this.mCurrentY = currY;
                com.ximalaya.ting.android.host.view.photoview.a.postOnAnimation(i.this.cAF, this);
            }
        }
    }
}
