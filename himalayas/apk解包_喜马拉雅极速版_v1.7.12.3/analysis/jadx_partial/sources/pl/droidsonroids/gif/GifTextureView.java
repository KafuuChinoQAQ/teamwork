package pl.droidsonroids.gif;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Surface;
import android.view.TextureView;
import android.widget.ImageView;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class GifTextureView extends TextureView {
    private static final ImageView.ScaleType[] bzT = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    private boolean dUn;
    private final Matrix dUq;
    private g dUr;
    private b dUs;
    private float dUt;
    private ImageView.ScaleType wd;

    public interface a {
        void r(Canvas canvas);
    }

    @Override // android.view.TextureView
    public TextureView.SurfaceTextureListener getSurfaceTextureListener() {
        return null;
    }

    public GifTextureView(Context context) {
        super(context);
        this.wd = ImageView.ScaleType.FIT_CENTER;
        this.dUq = new Matrix();
        this.dUt = 1.0f;
        a(null, 0, 0);
    }

    public GifTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.wd = ImageView.ScaleType.FIT_CENTER;
        this.dUq = new Matrix();
        this.dUt = 1.0f;
        a(attributeSet, 0, 0);
    }

    public GifTextureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.wd = ImageView.ScaleType.FIT_CENTER;
        this.dUq = new Matrix();
        this.dUt = 1.0f;
        a(attributeSet, i, 0);
    }

    private void a(AttributeSet attributeSet, int i, int i2) {
        if (attributeSet != null) {
            int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "scaleType", -1);
            if (attributeIntValue >= 0) {
                ImageView.ScaleType[] scaleTypeArr = bzT;
                if (attributeIntValue < scaleTypeArr.length) {
                    this.wd = scaleTypeArr[attributeIntValue];
                }
            }
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, k.a.GifTextureView, i, i2);
            this.dUr = c(typedArrayObtainStyledAttributes);
            super.setOpaque(typedArrayObtainStyledAttributes.getBoolean(k.a.GifTextureView_isOpaque, false));
            typedArrayObtainStyledAttributes.recycle();
            this.dUn = f.b(this, attributeSet, i, i2);
        } else {
            super.setOpaque(false);
        }
        if (isInEditMode()) {
            return;
        }
        this.dUs = new b(this);
        if (this.dUr != null) {
            this.dUs.start();
        }
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        throw new UnsupportedOperationException("Changing SurfaceTextureListener is not supported");
    }

    @Override // android.view.TextureView
    public void setSurfaceTexture(SurfaceTexture surfaceTexture) {
        throw new UnsupportedOperationException("Changing SurfaceTexture is not supported");
    }

    private static g c(TypedArray typedArray) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(k.a.GifTextureView_gifSource, typedValue)) {
            return null;
        }
        if (typedValue.resourceId != 0) {
            String resourceTypeName = typedArray.getResources().getResourceTypeName(typedValue.resourceId);
            if (f.dUC.contains(resourceTypeName)) {
                return new g.b(typedArray.getResources(), typedValue.resourceId);
            }
            if (!"string".equals(resourceTypeName)) {
                throw new IllegalArgumentException("Expected string, drawable, mipmap or raw resource type. '" + resourceTypeName + "' is not supported");
            }
        }
        return new g.a(typedArray.getResources().getAssets(), typedValue.string.toString());
    }

    private static class b extends Thread implements TextureView.SurfaceTextureListener {
        final pl.droidsonroids.gif.b dUu;
        private GifInfoHandle dUv;
        private IOException dUw;
        long[] dUx;
        private final WeakReference<GifTextureView> dUy;

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        b(GifTextureView gifTextureView) {
            super("GifRenderThread");
            this.dUu = new pl.droidsonroids.gif.b();
            this.dUv = new GifInfoHandle();
            this.dUy = new WeakReference<>(gifTextureView);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                GifTextureView gifTextureView = this.dUy.get();
                if (gifTextureView == null) {
                    return;
                }
                this.dUv = gifTextureView.dUr.aGV();
                this.dUv.a((char) 1, gifTextureView.isOpaque());
                final GifTextureView gifTextureView2 = this.dUy.get();
                if (gifTextureView2 != null) {
                    gifTextureView2.setSuperSurfaceTextureListener(this);
                    boolean zIsAvailable = gifTextureView2.isAvailable();
                    this.dUu.set(zIsAvailable);
                    if (zIsAvailable) {
                        gifTextureView2.post(new Runnable() { // from class: pl.droidsonroids.gif.GifTextureView.b.1
                            @Override // java.lang.Runnable
                            public void run() {
                                gifTextureView2.a(b.this.dUv);
                            }
                        });
                    }
                    this.dUv.ap(gifTextureView2.dUt);
                    while (!isInterrupted()) {
                        try {
                            this.dUu.block();
                            SurfaceTexture surfaceTexture = gifTextureView2.getSurfaceTexture();
                            if (surfaceTexture != null) {
                                Surface surface = new Surface(surfaceTexture);
                                try {
                                    this.dUv.a(surface, this.dUx);
                                    surface.release();
                                    surfaceTexture.release();
                                } catch (Throwable th) {
                                    surface.release();
                                    surfaceTexture.release();
                                    throw th;
                                }
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    this.dUv.recycle();
                    this.dUv = new GifInfoHandle();
                    return;
                }
                this.dUv.recycle();
            } catch (IOException e) {
                this.dUw = e;
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            GifTextureView gifTextureView = this.dUy.get();
            if (gifTextureView != null) {
                gifTextureView.a(this.dUv);
            }
            this.dUu.open();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            this.dUu.close();
            this.dUv.aGR();
            return false;
        }

        void a(GifTextureView gifTextureView, a aVar) {
            this.dUu.close();
            gifTextureView.setSuperSurfaceTextureListener(aVar != null ? new j(aVar) : null);
            this.dUv.aGR();
            interrupt();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSuperSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        super.setSurfaceTextureListener(surfaceTextureListener);
    }

    @Override // android.view.TextureView
    public void setOpaque(boolean z) {
        if (z != isOpaque()) {
            super.setOpaque(z);
            setInputSource(this.dUr);
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        this.dUs.a(this, null);
        super.onDetachedFromWindow();
        SurfaceTexture surfaceTexture = getSurfaceTexture();
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
    }

    public synchronized void setInputSource(g gVar) {
        setInputSource(gVar, null);
    }

    public synchronized void setInputSource(g gVar, a aVar) {
        this.dUs.a(this, aVar);
        this.dUr = gVar;
        this.dUs = new b(this);
        if (gVar != null) {
            this.dUs.start();
        }
    }

    public void setSpeed(float f) {
        this.dUt = f;
        this.dUs.dUv.ap(f);
    }

    public IOException getIOException() {
        return this.dUs.dUw != null ? this.dUs.dUw : GifIOException.pl(this.dUs.dUv.aGO());
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        this.wd = scaleType;
        a(this.dUs.dUv);
    }

    public ImageView.ScaleType getScaleType() {
        return this.wd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(GifInfoHandle gifInfoHandle) {
        Matrix matrix = new Matrix();
        float width = getWidth();
        float height = getHeight();
        float width2 = gifInfoHandle.getWidth() / width;
        float height2 = gifInfoHandle.getHeight() / height;
        RectF rectF = new RectF(0.0f, 0.0f, gifInfoHandle.getWidth(), gifInfoHandle.getHeight());
        RectF rectF2 = new RectF(0.0f, 0.0f, width, height);
        switch (AnonymousClass1.wh[this.wd.ordinal()]) {
            case 1:
                matrix.setScale(width2, height2, width / 2.0f, height / 2.0f);
                break;
            case 2:
                float fMin = 1.0f / Math.min(width2, height2);
                matrix.setScale(width2 * fMin, fMin * height2, width / 2.0f, height / 2.0f);
                break;
            case 3:
                float fMin2 = (((float) gifInfoHandle.getWidth()) > width || ((float) gifInfoHandle.getHeight()) > height) ? Math.min(1.0f / width2, 1.0f / height2) : 1.0f;
                matrix.setScale(width2 * fMin2, fMin2 * height2, width / 2.0f, height / 2.0f);
                break;
            case 4:
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                matrix.preScale(width2, height2);
                break;
            case 5:
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                matrix.preScale(width2, height2);
                break;
            case 6:
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                matrix.preScale(width2, height2);
                break;
            case 7:
                return;
            case 8:
                matrix.set(this.dUq);
                matrix.preScale(width2, height2);
                break;
        }
        super.setTransform(matrix);
    }

    /* JADX INFO: renamed from: pl.droidsonroids.gif.GifTextureView$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] wh = new int[ImageView.ScaleType.values().length];

        static {
            try {
                wh[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                wh[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                wh[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                wh[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                wh[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                wh[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                wh[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                wh[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public void setImageMatrix(Matrix matrix) {
        setTransform(matrix);
    }

    @Override // android.view.TextureView
    public void setTransform(Matrix matrix) {
        this.dUq.set(matrix);
        a(this.dUs.dUv);
    }

    @Override // android.view.TextureView
    public Matrix getTransform(Matrix matrix) {
        if (matrix == null) {
            matrix = new Matrix();
        }
        matrix.set(this.dUq);
        return matrix;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        b bVar = this.dUs;
        bVar.dUx = bVar.dUv.aGS();
        return new GifViewSavedState(super.onSaveInstanceState(), this.dUn ? this.dUs.dUx : null);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof GifViewSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        GifViewSavedState gifViewSavedState = (GifViewSavedState) parcelable;
        super.onRestoreInstanceState(gifViewSavedState.getSuperState());
        this.dUs.dUx = gifViewSavedState.dUB[0];
    }

    public void setFreezesAnimation(boolean z) {
        this.dUn = z;
    }
}
