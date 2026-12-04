package uk.co.senab.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class b implements GestureDetector.OnDoubleTapListener, View.OnTouchListener, ViewTreeObserver.OnGlobalLayoutListener, uk.co.senab.photoview.e.d {
    static final boolean DEBUG = Log.isLoggable("PhotoViewAttacher", 3);
    private static /* synthetic */ int[] dVr;
    private ViewTreeObserver Gt;
    private boolean cCC;
    private GestureDetector cCn;
    private View.OnLongClickListener cCw;
    private WeakReference<ImageView> dVh;
    private uk.co.senab.photoview.e dVi;
    private c dVj;
    private d dVk;
    private e dVl;
    private int dVm;
    private int dVn;
    private int dVo;
    private int dVp;
    private RunnableC0334b dVq;
    private float cCi = 1.0f;
    private float cCj = 1.75f;
    private float cCk = 3.0f;
    private boolean cCl = true;
    private final Matrix cCp = new Matrix();
    private final Matrix cCq = new Matrix();
    private final Matrix cCr = new Matrix();
    private final RectF cCs = new RectF();
    private final float[] Ax = new float[9];
    private int cCA = 2;
    private ImageView.ScaleType wd = ImageView.ScaleType.FIT_CENTER;

    public interface c {
        void b(RectF rectF);
    }

    public interface d {
        void d(View view, float f, float f2);
    }

    public interface e {
        void e(View view, float f, float f2);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    static /* synthetic */ int[] aHl() {
        int[] iArr = dVr;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[ImageView.ScaleType.values().length];
        try {
            iArr2[ImageView.ScaleType.CENTER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[ImageView.ScaleType.FIT_END.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[ImageView.ScaleType.FIT_START.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[ImageView.ScaleType.MATRIX.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        dVr = iArr2;
        return iArr2;
    }

    private static void j(float f, float f2, float f3) {
        if (f >= f2) {
            throw new IllegalArgumentException("MinZoom should be less than MidZoom");
        }
        if (f2 >= f3) {
            throw new IllegalArgumentException("MidZoom should be less than MaxZoom");
        }
    }

    private static boolean q(ImageView imageView) {
        return (imageView == null || imageView.getDrawable() == null) ? false : true;
    }

    private static boolean a(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (aHl()[scaleType.ordinal()] != 8) {
            return true;
        }
        throw new IllegalArgumentException(String.valueOf(scaleType.name()) + " is not supported in PhotoView");
    }

    private static void t(ImageView imageView) {
        if (imageView == null || (imageView instanceof PhotoView)) {
            return;
        }
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
    }

    public b(ImageView imageView) {
        this.dVh = new WeakReference<>(imageView);
        imageView.setOnTouchListener(this);
        this.Gt = imageView.getViewTreeObserver();
        this.Gt.addOnGlobalLayoutListener(this);
        t(imageView);
        if (imageView.isInEditMode()) {
            return;
        }
        this.dVi = uk.co.senab.photoview.e.a(imageView.getContext(), this);
        this.cCn = new GestureDetector(imageView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: uk.co.senab.photoview.b.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                if (b.this.cCw != null) {
                    b.this.cCw.onLongClick((View) b.this.dVh.get());
                }
            }
        });
        this.cCn.setOnDoubleTapListener(this);
        setZoomable(true);
    }

    public final void jy() {
        WeakReference<ImageView> weakReference = this.dVh;
        if (weakReference != null && weakReference.get() != null) {
            this.dVh.get().getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
        this.Gt = null;
        this.dVj = null;
        this.dVk = null;
        this.dVl = null;
        this.dVh = null;
    }

    public final RectF getDisplayRect() {
        aHk();
        return f(aHi());
    }

    public final ImageView aHh() {
        WeakReference<ImageView> weakReference = this.dVh;
        ImageView imageView = weakReference != null ? weakReference.get() : null;
        if (imageView == null) {
            jy();
        }
        return imageView;
    }

    public float getMinScale() {
        return this.cCi;
    }

    public float getMidScale() {
        return this.cCj;
    }

    public float getMaxScale() {
        return this.cCk;
    }

    public final float getScale() {
        return a(this.cCr, 0);
    }

    public final ImageView.ScaleType getScaleType() {
        return this.wd;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        try {
            float scale = getScale();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (scale < this.cCj) {
                l(this.cCj, x, y);
            } else if (scale >= this.cCj && scale < this.cCk) {
                l(this.cCk, x, y);
            } else {
                l(this.cCi, x, y);
            }
            return true;
        } catch (ArrayIndexOutOfBoundsException unused) {
            return true;
        }
    }

    @Override // uk.co.senab.photoview.e.d
    public final void F(float f, float f2) {
        if (DEBUG) {
            Log.d("PhotoViewAttacher", String.format("onDrag: dx: %.2f. dy: %.2f", Float.valueOf(f), Float.valueOf(f2)));
        }
        ImageView imageViewAHh = aHh();
        if (imageViewAHh == null || !q(imageViewAHh)) {
            return;
        }
        this.cCr.postTranslate(f, f2);
        aiu();
        if (!this.cCl || this.dVi.aiq()) {
            return;
        }
        int i = this.cCA;
        if (i == 2 || ((i == 0 && f >= 1.0f) || (this.cCA == 1 && f <= -1.0f))) {
            imageViewAHh.getParent().requestDisallowInterceptTouchEvent(false);
        }
    }

    @Override // uk.co.senab.photoview.e.d
    public final void j(float f, float f2, float f3, float f4) {
        if (DEBUG) {
            Log.d("PhotoViewAttacher", "onFling. sX: " + f + " sY: " + f2 + " Vx: " + f3 + " Vy: " + f4);
        }
        ImageView imageViewAHh = aHh();
        if (q(imageViewAHh)) {
            this.dVq = new RunnableC0334b(imageViewAHh.getContext());
            this.dVq.u(imageViewAHh.getWidth(), imageViewAHh.getHeight(), (int) f3, (int) f4);
            imageViewAHh.post(this.dVq);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ImageView imageViewAHh = aHh();
        if (imageViewAHh == null || !this.cCC) {
            return;
        }
        int top = imageViewAHh.getTop();
        int right = imageViewAHh.getRight();
        int bottom = imageViewAHh.getBottom();
        int left = imageViewAHh.getLeft();
        if (top == this.dVm && bottom == this.dVo && left == this.dVp && right == this.dVn) {
            return;
        }
        H(imageViewAHh.getDrawable());
        this.dVm = top;
        this.dVn = right;
        this.dVo = bottom;
        this.dVp = left;
    }

    @Override // uk.co.senab.photoview.e.d
    public final void h(float f, float f2, float f3) {
        if (DEBUG) {
            Log.d("PhotoViewAttacher", String.format("onScale: scale: %.2f. fX: %.2f. fY: %.2f", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)));
        }
        if (q(aHh())) {
            if (getScale() < this.cCk || f < 1.0f) {
                this.cCr.postScale(f, f, f2, f3);
                aiu();
            }
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        RectF displayRect;
        ImageView imageViewAHh = aHh();
        if (imageViewAHh == null) {
            return false;
        }
        if (this.dVk != null && (displayRect = getDisplayRect()) != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (displayRect.contains(x, y)) {
                this.dVk.d(imageViewAHh, (x - displayRect.left) / displayRect.width(), (y - displayRect.top) / displayRect.height());
                return true;
            }
        }
        e eVar = this.dVl;
        if (eVar == null) {
            return false;
        }
        eVar.e(imageViewAHh, motionEvent.getX(), motionEvent.getY());
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        RectF displayRect;
        boolean z = false;
        if (!this.cCC) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 3) {
            switch (action) {
                case 0:
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    aiw();
                    break;
                case 1:
                    if (getScale() < this.cCi && (displayRect = getDisplayRect()) != null) {
                        view.post(new a(getScale(), this.cCi, displayRect.centerX(), displayRect.centerY()));
                        z = true;
                    }
                    break;
            }
        } else if (getScale() < this.cCi) {
            view.post(new a(getScale(), this.cCi, displayRect.centerX(), displayRect.centerY()));
            z = true;
        }
        GestureDetector gestureDetector = this.cCn;
        if (gestureDetector != null && gestureDetector.onTouchEvent(motionEvent)) {
            z = true;
        }
        uk.co.senab.photoview.e eVar = this.dVi;
        if (eVar == null || !eVar.onTouchEvent(motionEvent)) {
            return z;
        }
        return true;
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.cCl = z;
    }

    public void setMinScale(float f) {
        j(f, this.cCj, this.cCk);
        this.cCi = f;
    }

    public void setMidScale(float f) {
        j(this.cCi, f, this.cCk);
        this.cCj = f;
    }

    public void setMaxScale(float f) {
        j(this.cCi, this.cCj, f);
        this.cCk = f;
    }

    public final void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.cCw = onLongClickListener;
    }

    public final void setOnMatrixChangeListener(c cVar) {
        this.dVj = cVar;
    }

    public final void setOnPhotoTapListener(d dVar) {
        this.dVk = dVar;
    }

    public final void setOnViewTapListener(e eVar) {
        this.dVl = eVar;
    }

    public final void setScaleType(ImageView.ScaleType scaleType) {
        if (!a(scaleType) || scaleType == this.wd) {
            return;
        }
        this.wd = scaleType;
        update();
    }

    public final void setZoomable(boolean z) {
        this.cCC = z;
        update();
    }

    public final void update() {
        ImageView imageViewAHh = aHh();
        if (imageViewAHh != null) {
            if (this.cCC) {
                t(imageViewAHh);
                H(imageViewAHh.getDrawable());
            } else {
                ait();
            }
        }
    }

    public final void l(float f, float f2, float f3) {
        ImageView imageViewAHh = aHh();
        if (imageViewAHh != null) {
            imageViewAHh.post(new a(getScale(), f, f2, f3));
        }
    }

    protected Matrix aHi() {
        this.cCq.set(this.cCp);
        this.cCq.postConcat(this.cCr);
        return this.cCq;
    }

    private void aiw() {
        RunnableC0334b runnableC0334b = this.dVq;
        if (runnableC0334b != null) {
            runnableC0334b.aiw();
            this.dVq = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aiu() {
        aHk();
        e(aHi());
    }

    private void aHj() {
        ImageView imageViewAHh = aHh();
        if (imageViewAHh != null && !(imageViewAHh instanceof PhotoView) && imageViewAHh.getScaleType() != ImageView.ScaleType.MATRIX) {
            throw new IllegalStateException("The ImageView's ScaleType has been changed since attaching a PhotoViewAttacher");
        }
    }

    private void aHk() {
        RectF rectFF;
        float f;
        ImageView imageViewAHh = aHh();
        if (imageViewAHh == null || (rectFF = f(aHi())) == null) {
            return;
        }
        float fHeight = rectFF.height();
        float fWidth = rectFF.width();
        float height = imageViewAHh.getHeight();
        float f2 = 0.0f;
        if (fHeight <= height) {
            switch (aHl()[this.wd.ordinal()]) {
                case 5:
                    f = (height - fHeight) - rectFF.top;
                    break;
                case 6:
                    f = -rectFF.top;
                    break;
                default:
                    f = ((height - fHeight) / 2.0f) - rectFF.top;
                    break;
            }
        } else if (rectFF.top > 0.0f) {
            f = -rectFF.top;
        } else {
            f = rectFF.bottom < height ? height - rectFF.bottom : 0.0f;
        }
        float width = imageViewAHh.getWidth();
        if (fWidth <= width) {
            switch (aHl()[this.wd.ordinal()]) {
                case 5:
                    f2 = (width - fWidth) - rectFF.left;
                    break;
                case 6:
                    f2 = -rectFF.left;
                    break;
                default:
                    f2 = ((width - fWidth) / 2.0f) - rectFF.left;
                    break;
            }
            this.cCA = 2;
        } else if (rectFF.left > 0.0f) {
            this.cCA = 0;
            f2 = -rectFF.left;
        } else if (rectFF.right < width) {
            f2 = width - rectFF.right;
            this.cCA = 1;
        } else {
            this.cCA = -1;
        }
        this.cCr.postTranslate(f2, f);
    }

    private RectF f(Matrix matrix) {
        Drawable drawable;
        ImageView imageViewAHh = aHh();
        if (imageViewAHh == null || (drawable = imageViewAHh.getDrawable()) == null) {
            return null;
        }
        this.cCs.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.cCs);
        return this.cCs;
    }

    private float a(Matrix matrix, int i) {
        matrix.getValues(this.Ax);
        return this.Ax[i];
    }

    private void ait() {
        this.cCr.reset();
        e(aHi());
        aHk();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Matrix matrix) {
        RectF rectFF;
        ImageView imageViewAHh = aHh();
        if (imageViewAHh != null) {
            aHj();
            imageViewAHh.setImageMatrix(matrix);
            if (this.dVj == null || (rectFF = f(matrix)) == null) {
                return;
            }
            this.dVj.b(rectFF);
        }
    }

    private void H(Drawable drawable) {
        ImageView imageViewAHh = aHh();
        if (imageViewAHh == null || drawable == null) {
            return;
        }
        float width = imageViewAHh.getWidth();
        float height = imageViewAHh.getHeight();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.cCp.reset();
        float f = intrinsicWidth;
        float f2 = width / f;
        float f3 = intrinsicHeight;
        float f4 = height / f3;
        if (this.wd == ImageView.ScaleType.CENTER) {
            this.cCp.postTranslate((width - f) / 2.0f, (height - f3) / 2.0f);
        } else if (this.wd == ImageView.ScaleType.CENTER_CROP) {
            float fMax = Math.max(f2, f4);
            this.cCp.postScale(fMax, fMax);
            this.cCp.postTranslate((width - (f * fMax)) / 2.0f, (height - (f3 * fMax)) / 2.0f);
        } else if (this.wd == ImageView.ScaleType.CENTER_INSIDE) {
            float fMin = Math.min(1.0f, Math.min(f2, f4));
            this.cCp.postScale(fMin, fMin);
            this.cCp.postTranslate((width - (f * fMin)) / 2.0f, (height - (f3 * fMin)) / 2.0f);
        } else {
            RectF rectF = new RectF(0.0f, 0.0f, f, f3);
            RectF rectF2 = new RectF(0.0f, 0.0f, width, height);
            switch (aHl()[this.wd.ordinal()]) {
                case 4:
                    this.cCp.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                    break;
                case 5:
                    this.cCp.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                    break;
                case 6:
                    this.cCp.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                    break;
                case 7:
                    this.cCp.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                    break;
            }
        }
        ait();
    }

    private class a implements Runnable {
        private final float cCF;
        private final float cCG;
        private final float dVt;
        private final float dVu;

        public a(float f, float f2, float f3, float f4) {
            this.dVt = f2;
            this.cCF = f3;
            this.cCG = f4;
            if (f < f2) {
                this.dVu = 1.07f;
            } else {
                this.dVu = 0.93f;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView imageViewAHh = b.this.aHh();
            if (imageViewAHh != null) {
                Matrix matrix = b.this.cCr;
                float f = this.dVu;
                matrix.postScale(f, f, this.cCF, this.cCG);
                b.this.aiu();
                float scale = b.this.getScale();
                if ((this.dVu > 1.0f && scale < this.dVt) || (this.dVu < 1.0f && this.dVt < scale)) {
                    uk.co.senab.photoview.a.postOnAnimation(imageViewAHh, this);
                    return;
                }
                float f2 = this.dVt / scale;
                b.this.cCr.postScale(f2, f2, this.cCF, this.cCG);
                b.this.aiu();
            }
        }
    }

    /* JADX INFO: renamed from: uk.co.senab.photoview.b$b, reason: collision with other inner class name */
    private class RunnableC0334b implements Runnable {
        private int cCJ;
        private final uk.co.senab.photoview.d dVv;
        private int mCurrentY;

        public RunnableC0334b(Context context) {
            this.dVv = uk.co.senab.photoview.d.gd(context);
        }

        public void aiw() {
            if (b.DEBUG) {
                Log.d("PhotoViewAttacher", "Cancel Fling");
            }
            this.dVv.forceFinished(true);
        }

        public void u(int i, int i2, int i3, int i4) {
            int i5;
            int iRound;
            int i6;
            int iRound2;
            RectF displayRect = b.this.getDisplayRect();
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
            if (b.DEBUG) {
                Log.d("PhotoViewAttacher", "fling. StartX:" + iRound3 + " StartY:" + iRound4 + " MaxX:" + iRound + " MaxY:" + iRound2);
            }
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.dVv.fling(iRound3, iRound4, i3, i4, i5, iRound, i6, iRound2, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView imageViewAHh = b.this.aHh();
            if (imageViewAHh == null || !this.dVv.computeScrollOffset()) {
                return;
            }
            int currX = this.dVv.getCurrX();
            int currY = this.dVv.getCurrY();
            if (b.DEBUG) {
                Log.d("PhotoViewAttacher", "fling run(). CurrentX:" + this.cCJ + " CurrentY:" + this.mCurrentY + " NewX:" + currX + " NewY:" + currY);
            }
            b.this.cCr.postTranslate(this.cCJ - currX, this.mCurrentY - currY);
            b bVar = b.this;
            bVar.e(bVar.aHi());
            this.cCJ = currX;
            this.mCurrentY = currY;
            uk.co.senab.photoview.a.postOnAnimation(imageViewAHh, this);
        }
    }
}
