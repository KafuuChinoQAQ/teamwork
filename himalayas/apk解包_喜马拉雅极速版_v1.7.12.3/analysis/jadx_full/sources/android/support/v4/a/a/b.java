package android.support.v4.a.a;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.tencent.smtt.sdk.TbsListener;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends Drawable {
    final Bitmap HC;
    private int HD;
    private final BitmapShader HF;
    private boolean HJ;
    private int HK;
    private int HL;
    private float qI;
    private int HE = 119;
    private final Paint ng = new Paint(3);
    private final Matrix wf = new Matrix();
    final Rect HG = new Rect();
    private final RectF HH = new RectF();
    private boolean HI = true;

    private static boolean x(float f) {
        return f > 0.05f;
    }

    private void gB() {
        this.HK = this.HC.getScaledWidth(this.HD);
        this.HL = this.HC.getScaledHeight(this.HD);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.ng.setFilterBitmap(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.ng.setDither(z);
        invalidateSelf();
    }

    void a(int i, int i2, int i3, Rect rect, Rect rect2) {
        throw new UnsupportedOperationException();
    }

    void gC() {
        if (this.HI) {
            if (this.HJ) {
                int iMin = Math.min(this.HK, this.HL);
                a(this.HE, iMin, iMin, getBounds(), this.HG);
                int iMin2 = Math.min(this.HG.width(), this.HG.height());
                this.HG.inset(Math.max(0, (this.HG.width() - iMin2) / 2), Math.max(0, (this.HG.height() - iMin2) / 2));
                this.qI = iMin2 * 0.5f;
            } else {
                a(this.HE, this.HK, this.HL, getBounds(), this.HG);
            }
            this.HH.set(this.HG);
            if (this.HF != null) {
                this.wf.setTranslate(this.HH.left, this.HH.top);
                this.wf.preScale(this.HH.width() / this.HC.getWidth(), this.HH.height() / this.HC.getHeight());
                this.HF.setLocalMatrix(this.wf);
                this.ng.setShader(this.HF);
            }
            this.HI = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.HC;
        if (bitmap == null) {
            return;
        }
        gC();
        if (this.ng.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.HG, this.ng);
            return;
        }
        RectF rectF = this.HH;
        float f = this.qI;
        canvas.drawRoundRect(rectF, f, f, this.ng);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.ng.getAlpha()) {
            this.ng.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.ng.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.ng.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.ng.getColorFilter();
    }

    private void gD() {
        this.qI = Math.min(this.HL, this.HK) / 2;
    }

    public void setCornerRadius(float f) {
        if (this.qI == f) {
            return;
        }
        this.HJ = false;
        if (x(f)) {
            this.ng.setShader(this.HF);
        } else {
            this.ng.setShader(null);
        }
        this.qI = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.HJ) {
            gD();
        }
        this.HI = true;
    }

    public float getCornerRadius() {
        return this.qI;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.HK;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.HL;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.HE != 119 || this.HJ || (bitmap = this.HC) == null || bitmap.hasAlpha() || this.ng.getAlpha() < 255 || x(this.qI)) ? -3 : -1;
    }

    b(Resources resources, Bitmap bitmap) {
        this.HD = TbsListener.ErrorCode.STARTDOWNLOAD_1;
        if (resources != null) {
            this.HD = resources.getDisplayMetrics().densityDpi;
        }
        this.HC = bitmap;
        if (this.HC != null) {
            gB();
            this.HF = new BitmapShader(this.HC, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        } else {
            this.HL = -1;
            this.HK = -1;
            this.HF = null;
        }
    }
}
