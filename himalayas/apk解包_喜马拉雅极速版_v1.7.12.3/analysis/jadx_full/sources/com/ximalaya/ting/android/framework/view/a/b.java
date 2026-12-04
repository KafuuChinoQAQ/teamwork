package com.ximalaya.ting.android.framework.view.a;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.widget.ImageView;
import com.tencent.smtt.sdk.WebView;

/* JADX INFO: loaded from: classes2.dex */
public class b extends Drawable {
    private final BitmapShader HF;
    private int HK;
    private int HL;
    private final Paint bzE;
    private Paint bzF;
    private final Paint bzH;
    private int bzI;
    private int pF;
    private float qI;
    private final RectF bzC = new RectF();
    private final RectF bzD = new RectF();
    private final RectF we = new RectF();
    private final RectF bzG = new RectF();
    private ImageView.ScaleType wd = ImageView.ScaleType.FIT_XY;
    private final Matrix wf = new Matrix();
    private boolean isDown = false;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public static Bitmap G(Drawable drawable) {
        Bitmap bitmapCreateBitmap;
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth > 0 && intrinsicHeight > 0) {
            bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static Drawable a(Drawable drawable, float f, int i, int i2, boolean z) {
        if (drawable != null) {
            if (drawable instanceof TransitionDrawable) {
                TransitionDrawable transitionDrawable = (TransitionDrawable) drawable;
                int numberOfLayers = transitionDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i3 = 0; i3 < numberOfLayers; i3++) {
                    Drawable drawable2 = transitionDrawable.getDrawable(i3);
                    if (drawable2 instanceof ColorDrawable) {
                        drawableArr[i3] = drawable2;
                    } else {
                        drawableArr[i3] = new b(G(transitionDrawable.getDrawable(i3)), f, i, i2, z);
                    }
                }
                return new TransitionDrawable(drawableArr);
            }
            Bitmap bitmapG = G(drawable);
            if (bitmapG != null) {
                return new b(bitmapG, f, i, i2, z);
            }
        }
        return drawable;
    }

    public b(Bitmap bitmap, float f, int i, int i2, boolean z) {
        this.pF = i;
        this.bzI = i2;
        this.HK = bitmap.getWidth();
        this.HL = bitmap.getHeight();
        if (z) {
            float f2 = this.HK / f;
            float f3 = this.HL / f;
            if (f2 > 1.0f || f3 > 1.0f) {
                if (f2 > f3) {
                    this.HK = (int) (this.HK / f2);
                    this.HL = (int) (this.HL / f2);
                } else {
                    this.HK = (int) (this.HK / f3);
                    this.HL = (int) (this.HL / f3);
                }
            }
        }
        this.we.set(0.0f, 0.0f, this.HK, this.HL);
        this.qI = f;
        this.HF = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        this.HF.setLocalMatrix(this.wf);
        this.bzE = new Paint();
        this.bzE.setAntiAlias(true);
        this.bzE.setFlags(1);
        this.bzE.setShader(this.HF);
        this.bzH = new Paint();
        this.bzH.setAntiAlias(true);
        this.bzH.setFlags(1);
        this.bzH.setColor(this.bzI);
        this.bzH.setStrokeWidth(i);
        this.bzF = new Paint();
        this.bzF.setAntiAlias(true);
        this.bzF.setFlags(1);
        this.bzF.setColor(WebView.NIGHT_MODE_COLOR);
        this.bzF.setAlpha(100);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.pF > 0) {
            RectF rectF = this.bzG;
            float f = this.qI;
            canvas.drawRoundRect(rectF, f, f, this.bzH);
            canvas.drawRoundRect(this.bzD, Math.max(this.qI - this.pF, 0.0f), Math.max(this.qI - this.pF, 0.0f), this.bzE);
        } else {
            RectF rectF2 = this.bzD;
            float f2 = this.qI;
            canvas.drawRoundRect(rectF2, f2, f2, this.bzE);
        }
        if (this.isDown) {
            RectF rectF3 = this.bzD;
            float f3 = this.qI;
            canvas.drawRoundRect(rectF3, f3, f3, this.bzF);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.HL;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.HK;
    }

    public ImageView.ScaleType getScaleType() {
        return this.wd;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.bzC.set(rect);
        Lm();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.bzE.setAlpha(i);
    }

    public void setBorderColor(int i) {
        this.bzI = i;
        this.bzH.setColor(i);
    }

    public void setBorderWidth(int i) {
        this.pF = i;
        this.bzH.setStrokeWidth(this.pF);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.bzE.setColorFilter(colorFilter);
    }

    public void setCornerRadius(float f) {
        this.qI = f;
    }

    private void Lm() {
        float fWidth;
        float fWidth2;
        this.bzG.set(this.bzC);
        RectF rectF = this.bzD;
        int i = this.pF;
        rectF.set(i + 0, i + 0, this.bzG.width() - this.pF, this.bzG.height() - this.pF);
        switch (AnonymousClass1.wh[this.wd.ordinal()]) {
            case 1:
                this.bzG.set(this.bzC);
                RectF rectF2 = this.bzD;
                int i2 = this.pF;
                rectF2.set(i2 + 0, i2 + 0, this.bzG.width() - this.pF, this.bzG.height() - this.pF);
                this.wf.set(null);
                this.wf.setTranslate((int) (((this.bzD.width() - this.HK) * 0.5f) + 0.5f), (int) (((this.bzD.height() - this.HL) * 0.5f) + 0.5f));
                break;
            case 2:
                this.bzG.set(this.bzC);
                RectF rectF3 = this.bzD;
                int i3 = this.pF;
                rectF3.set(i3 + 0, i3 + 0, this.bzG.width() - this.pF, this.bzG.height() - this.pF);
                this.wf.set(null);
                float fHeight = 0.0f;
                if (this.HK * this.bzD.height() > this.bzD.width() * this.HL) {
                    fWidth = this.bzD.height() / this.HL;
                    fWidth2 = (this.bzD.width() - (this.HK * fWidth)) * 0.5f;
                } else {
                    fWidth = this.bzD.width() / this.HK;
                    fHeight = (this.bzD.height() - (this.HL * fWidth)) * 0.5f;
                    fWidth2 = 0.0f;
                }
                this.wf.setScale(fWidth, fWidth);
                Matrix matrix = this.wf;
                int i4 = this.pF;
                matrix.postTranslate(((int) (fWidth2 + 0.5f)) + i4, ((int) (fHeight + 0.5f)) + i4);
                break;
            case 3:
                this.wf.set(null);
                float fMin = (((float) this.HK) > this.bzC.width() || ((float) this.HL) > this.bzC.height()) ? Math.min(this.bzC.width() / this.HK, this.bzC.height() / this.HL) : 1.0f;
                float fWidth3 = (int) (((this.bzC.width() - (this.HK * fMin)) * 0.5f) + 0.5f);
                float fHeight2 = (int) (((this.bzC.height() - (this.HL * fMin)) * 0.5f) + 0.5f);
                this.wf.setScale(fMin, fMin);
                this.wf.postTranslate(fWidth3, fHeight2);
                this.bzG.set(this.we);
                this.wf.mapRect(this.bzG);
                this.bzD.set(this.bzG.left + this.pF, this.bzG.top + this.pF, this.bzG.right - this.pF, this.bzG.bottom - this.pF);
                this.wf.setRectToRect(this.we, this.bzD, Matrix.ScaleToFit.FILL);
                break;
            case 4:
                this.bzG.set(this.we);
                this.wf.setRectToRect(this.we, this.bzC, Matrix.ScaleToFit.CENTER);
                this.wf.mapRect(this.bzG);
                this.bzD.set(this.bzG.left + this.pF, this.bzG.top + this.pF, this.bzG.right - this.pF, this.bzG.bottom - this.pF);
                this.wf.setRectToRect(this.we, this.bzD, Matrix.ScaleToFit.FILL);
                break;
            case 5:
                this.bzG.set(this.we);
                this.wf.setRectToRect(this.we, this.bzC, Matrix.ScaleToFit.END);
                this.wf.mapRect(this.bzG);
                this.bzD.set(this.bzG.left + this.pF, this.bzG.top + this.pF, this.bzG.right - this.pF, this.bzG.bottom - this.pF);
                this.wf.setRectToRect(this.we, this.bzD, Matrix.ScaleToFit.FILL);
                break;
            case 6:
                this.bzG.set(this.we);
                this.wf.setRectToRect(this.we, this.bzC, Matrix.ScaleToFit.START);
                this.wf.mapRect(this.bzG);
                this.bzD.set(this.bzG.left + this.pF, this.bzG.top + this.pF, this.bzG.right - this.pF, this.bzG.bottom - this.pF);
                this.wf.setRectToRect(this.we, this.bzD, Matrix.ScaleToFit.FILL);
                break;
            default:
                this.bzG.set(this.bzC);
                RectF rectF4 = this.bzD;
                int i5 = this.pF;
                rectF4.set(i5 + 0, i5 + 0, this.bzG.width() - this.pF, this.bzG.height() - this.pF);
                this.wf.set(null);
                this.wf.setRectToRect(this.we, this.bzD, Matrix.ScaleToFit.FILL);
                break;
        }
        this.HF.setLocalMatrix(this.wf);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.framework.view.a.b$1, reason: invalid class name */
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
        }
    }

    public void df(boolean z) {
        this.isDown = z;
        invalidateSelf();
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_XY;
        }
        if (this.wd != scaleType) {
            this.wd = scaleType;
            Lm();
        }
    }
}
