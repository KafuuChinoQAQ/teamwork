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
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes2.dex */
public class a extends Drawable {
    private Paint avE;
    private RectF bxI = new RectF();
    private BitmapShader bzA;
    private int bzB;
    private float bzz;
    private RectF we;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public static a a(Drawable drawable, int i, int i2) {
        if (drawable == null) {
            return null;
        }
        return new a(drawable, i, i2);
    }

    public a(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return;
        }
        this.bzz = i;
        this.bzB = i2;
        this.bzA = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        this.we = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        this.avE = new Paint();
        this.avE.setAntiAlias(true);
        this.avE.setShader(this.bzA);
    }

    public a(Drawable drawable, int i, int i2) {
        if (drawable == null) {
            return;
        }
        Bitmap bitmapG = G(drawable);
        this.bzz = i;
        this.bzB = i2;
        this.bzA = new BitmapShader(bitmapG, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        this.we = new RectF(0.0f, 0.0f, bitmapG.getWidth(), bitmapG.getHeight());
        this.avE = new Paint();
        this.avE.setAntiAlias(true);
        this.avE.setShader(this.bzA);
    }

    private Bitmap G(Drawable drawable) {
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

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.bxI.set(0.0f, 0.0f, rect.width(), rect.height());
        Matrix matrix = new Matrix();
        matrix.setRectToRect(this.we, this.bxI, Matrix.ScaleToFit.FILL);
        this.bzA.setLocalMatrix(matrix);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        RectF rectF = this.bxI;
        float f = this.bzz;
        canvas.drawRoundRect(rectF, f, f, this.avE);
        int i = this.bzB ^ 15;
        if ((i & 1) != 0) {
            float f2 = this.bzz;
            canvas.drawRect(0.0f, 0.0f, f2, f2, this.avE);
        }
        if ((i & 2) != 0) {
            canvas.drawRect(this.bxI.right - this.bzz, 0.0f, this.bxI.right, this.bzz, this.avE);
        }
        if ((i & 4) != 0) {
            float f3 = this.bxI.bottom;
            float f4 = this.bzz;
            canvas.drawRect(0.0f, f3 - f4, f4, this.bxI.bottom, this.avE);
        }
        if ((i & 8) != 0) {
            canvas.drawRect(this.bxI.right - this.bzz, this.bxI.bottom - this.bzz, this.bxI.right, this.bxI.bottom, this.avE);
        }
    }

    public void setCornerRadius(float f) {
        this.bzz = f;
    }

    public void setCorners(int i) {
        this.bzB = i;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.avE.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.avE.setColorFilter(colorFilter);
    }
}
