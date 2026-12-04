package com.ximalaya.ting.android.framework.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.ximalaya.ting.android.framework.c;

/* JADX INFO: loaded from: classes2.dex */
public class ForegroundImageView extends ImageView {
    private final int bxC;
    private final int bxD;
    private final int bxE;
    private Drawable bxF;
    private int bxG;
    private boolean bxH;
    private RectF bxI;
    private Paint ng;
    private Path uU;
    private final Paint uY;

    public ForegroundImageView(Context context) {
        this(context, null);
    }

    public ForegroundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.bxH = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.l.ForegroundImageView);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(c.l.ForegroundImageView_android_foreground);
        int color = typedArrayObtainStyledAttributes.getColor(c.l.ForegroundImageView_foreImgStrokeColor, Color.parseColor("#d8d8d8"));
        float dimension = typedArrayObtainStyledAttributes.getDimension(c.l.ForegroundImageView_foreImgStrokeWidth, 0.0f);
        if (drawable != null) {
            setForeground(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.uU = new Path();
        this.bxI = new RectF();
        this.ng = new Paint(1);
        this.uY = new Paint(1);
        this.uY.setStyle(Paint.Style.STROKE);
        this.uY.setStrokeWidth(dimension);
        this.uY.setColor(color);
        this.bxG = com.ximalaya.ting.android.framework.g.b.d(getContext(), 4.0f);
        this.bxE = com.ximalaya.ting.android.framework.g.b.d(getContext(), 7.0f);
        this.bxC = com.ximalaya.ting.android.framework.g.b.d(getContext(), 4.0f);
        this.bxD = com.ximalaya.ting.android.framework.g.b.d(getContext(), 5.0f);
    }

    public void setArrowIsRight(boolean z) {
        this.bxH = z;
    }

    public void setForegroundResource(int i) {
        setForeground(getContext().getResources().getDrawable(i));
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.bxF;
        if (drawable2 == drawable) {
            return;
        }
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.bxF);
        }
        this.bxF = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (drawable.isStateful()) {
                drawable.setState(getDrawableState());
            }
        }
        requestLayout();
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.bxF;
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.bxF;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.bxF;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.bxF.setState(getDrawableState());
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.uU.reset();
        if (this.bxH) {
            RectF rectF = this.bxI;
            rectF.left = 1.0f;
            rectF.top = 1.0f;
            rectF.right = getMeasuredWidth() - this.bxD;
            this.bxI.bottom = getMeasuredHeight() - 1;
            Path path = this.uU;
            RectF rectF2 = this.bxI;
            int i3 = this.bxG;
            path.addRoundRect(rectF2, i3, i3, Path.Direction.CCW);
            this.uU.moveTo(this.bxI.right, this.bxE);
            this.uU.lineTo(getMeasuredWidth(), this.bxE + this.bxC);
            Path path2 = this.uU;
            float f = this.bxI.right;
            int i4 = this.bxE;
            int i5 = this.bxC;
            path2.lineTo(f, i4 + i5 + i5);
        } else {
            RectF rectF3 = this.bxI;
            rectF3.left = this.bxD;
            rectF3.top = 1.0f;
            rectF3.right = getMeasuredWidth() - 1;
            this.bxI.bottom = getMeasuredHeight() - 1;
            Path path3 = this.uU;
            RectF rectF4 = this.bxI;
            int i6 = this.bxG;
            path3.addRoundRect(rectF4, i6, i6, Path.Direction.CCW);
            this.uU.moveTo(this.bxD, this.bxE);
            this.uU.lineTo(0.0f, this.bxE + this.bxC);
            Path path4 = this.uU;
            float f2 = this.bxD;
            int i7 = this.bxE;
            int i8 = this.bxC;
            path4.lineTo(f2, i7 + i8 + i8);
        }
        this.uU.close();
        Drawable drawable = this.bxF;
        if (drawable != null) {
            drawable.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.bxF;
        if (drawable != null) {
            drawable.setBounds(getPaddingLeft(), getPaddingTop(), i - getPaddingRight(), i2 - getPaddingBottom());
            invalidate();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int iSaveLayer;
        canvas.drawPath(this.uU, this.uY);
        if (Build.VERSION.SDK_INT >= 21) {
            iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        } else {
            iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        }
        super.draw(canvas);
        Drawable drawable = this.bxF;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        if (Build.VERSION.SDK_INT >= 14) {
            this.ng.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawPath(this.uU, this.ng);
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap).drawPath(this.uU, this.ng);
            this.ng.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.ng);
            this.ng.setXfermode(null);
        }
        canvas.restoreToCount(iSaveLayer);
    }
}
