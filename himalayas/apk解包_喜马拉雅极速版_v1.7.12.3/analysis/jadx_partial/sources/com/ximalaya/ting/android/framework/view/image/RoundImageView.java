package com.ximalaya.ting.android.framework.view.image;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.drawable.Drawable;
import android.support.rastermill.a;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.tencent.smtt.sdk.WebView;
import com.ximalaya.ting.android.framework.c;
import com.ximalaya.ting.android.framework.g.t;
import com.ximalaya.ting.android.framework.view.a.b;

/* JADX INFO: loaded from: classes2.dex */
public class RoundImageView extends ImageView {
    private static final ImageView.ScaleType[] bzT = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    private int bzI;
    private Drawable bzK;
    private int bzM;
    private int bzN;
    private boolean bzO;
    private boolean bzP;
    private boolean bzQ;
    private PaintFlagsDrawFilter bzR;
    private boolean bzS;
    private Drawable mDrawable;
    private int pF;
    private ImageView.ScaleType wd;

    public RoundImageView(Context context) {
        super(context);
        this.bzP = false;
        this.bzS = true;
        this.bzM = 0;
        this.pF = 0;
        this.bzI = WebView.NIGHT_MODE_COLOR;
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.bzP = false;
        this.bzS = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.l.RoundImageView, i, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(c.l.RoundImageView_android_scaleType, -1);
        if (i2 >= 0) {
            setScaleType(bzT[i2]);
        }
        this.bzP = typedArrayObtainStyledAttributes.getBoolean(c.l.RoundImageView_pressdown_shade, false);
        this.bzM = typedArrayObtainStyledAttributes.getDimensionPixelSize(c.l.RoundImageView_corner_radius, -1);
        this.pF = typedArrayObtainStyledAttributes.getDimensionPixelSize(c.l.RoundImageView_border_width, -1);
        if (this.bzM < 0) {
            this.bzM = 0;
        }
        if (this.pF < 0) {
            this.pF = 0;
        }
        this.bzI = typedArrayObtainStyledAttributes.getColor(c.l.RoundImageView_border_color, WebView.NIGHT_MODE_COLOR);
        this.bzN = typedArrayObtainStyledAttributes.getColor(c.l.RoundImageView_border_bg_color, WebView.NIGHT_MODE_COLOR);
        this.bzO = typedArrayObtainStyledAttributes.getBoolean(c.l.RoundImageView_round_background, false);
        setBackgroundDrawable(getBackground());
        setImageDrawable(getDrawable());
        typedArrayObtainStyledAttributes.recycle();
        this.bzR = new PaintFlagsDrawFilter(0, 3);
    }

    public int getBorder() {
        return this.pF;
    }

    public int getBorderColor() {
        return this.bzI;
    }

    public int getCornerRadius() {
        return this.bzM;
    }

    public void setBorderBgColor(int i) {
        this.bzN = i;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.wd;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.setDrawFilter(this.bzR);
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        switch (motionEvent.getAction()) {
            case 0:
                if (this.bzP) {
                    Drawable drawable = this.mDrawable;
                    if (drawable != null && (drawable instanceof b)) {
                        ((b) drawable).df(true);
                    } else {
                        Drawable drawable2 = this.bzK;
                        if (drawable2 != null && (drawable2 instanceof b)) {
                            ((b) drawable2).df(true);
                        }
                    }
                }
                break;
            case 1:
            case 3:
                if (this.bzP) {
                    Drawable drawable3 = this.mDrawable;
                    if (drawable3 != null && (drawable3 instanceof b)) {
                        ((b) drawable3).df(false);
                    } else {
                        Drawable drawable4 = this.bzK;
                        if (drawable4 != null && (drawable4 instanceof b)) {
                            ((b) drawable4).df(false);
                        }
                    }
                }
                break;
        }
        if (this.bzP) {
            super.onTouchEvent(motionEvent);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.bzO && drawable != null) {
            this.bzK = b.a(drawable, this.bzM, this.pF, this.bzN, this.bzQ);
            Drawable drawable2 = this.bzK;
            if (drawable2 instanceof b) {
                ((b) drawable2).setScaleType(this.wd);
                ((b) this.bzK).setCornerRadius(this.bzM);
                ((b) this.bzK).setBorderWidth(this.pF);
                ((b) this.bzK).setBorderColor(this.bzN);
            }
        } else {
            this.bzK = drawable;
        }
        super.setBackgroundDrawable(this.bzK);
    }

    public void setBorderColor(int i) {
        if (this.bzI == i) {
            return;
        }
        this.bzI = i;
        Drawable drawable = this.mDrawable;
        if (drawable instanceof b) {
            ((b) drawable).setBorderColor(i);
        }
        if (this.bzO) {
            Drawable drawable2 = this.bzK;
            if (drawable2 instanceof b) {
                ((b) drawable2).setBorderColor(i);
            }
        }
        if (this.pF > 0) {
            invalidate();
        }
    }

    public void setBorderWidth(int i) {
        if (this.pF == i) {
            return;
        }
        this.pF = i;
        Drawable drawable = this.mDrawable;
        if (drawable instanceof b) {
            ((b) drawable).setBorderWidth(i);
        }
        if (this.bzO) {
            Drawable drawable2 = this.bzK;
            if (drawable2 instanceof b) {
                ((b) drawable2).setBorderWidth(i);
            }
        }
        invalidate();
    }

    public void setCornerRadius(int i) {
        if (this.bzM == i) {
            return;
        }
        this.bzM = i;
        Drawable drawable = this.mDrawable;
        if (drawable instanceof b) {
            ((b) drawable).setCornerRadius(i);
        }
        Drawable drawable2 = this.mDrawable;
        if (drawable2 instanceof a) {
            float f = i;
            ((a) drawable2).f(f, f);
        }
        if (this.bzO) {
            Drawable drawable3 = this.bzK;
            if (drawable3 instanceof b) {
                ((b) drawable3).setCornerRadius(i);
            }
        }
    }

    public void setHasPressDownShade(boolean z) {
        this.bzP = z;
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            if (!this.bzS) {
                this.mDrawable = new b(bitmap, this.bzM, this.pF, this.bzI, this.bzQ);
            } else {
                this.mDrawable = t.KE().a(bitmap, this.bzM, this.pF, this.bzI, this.bzQ);
            }
            ((b) this.mDrawable).setScaleType(this.wd);
            ((b) this.mDrawable).setCornerRadius(this.bzM);
            ((b) this.mDrawable).setBorderWidth(this.pF);
            ((b) this.mDrawable).setBorderColor(this.bzI);
        } else {
            this.mDrawable = null;
        }
        super.setImageDrawable(this.mDrawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        if (i > 0) {
            try {
                setImageDrawable(getResources().getDrawable(i));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (drawable != null) {
            if (drawable instanceof a) {
                this.mDrawable = drawable;
            } else {
                this.mDrawable = b.a(drawable, this.bzM, this.pF, this.bzI, this.bzQ);
            }
            Drawable drawable2 = this.mDrawable;
            if (drawable2 instanceof b) {
                ((b) drawable2).setScaleType(this.wd);
                ((b) this.mDrawable).setCornerRadius(this.bzM);
                ((b) this.mDrawable).setBorderWidth(this.pF);
                ((b) this.mDrawable).setBorderColor(this.bzI);
            }
            Drawable drawable3 = this.mDrawable;
            if (drawable3 instanceof a) {
                int i = this.bzM;
                ((a) drawable3).f(i, i);
                ((a) this.mDrawable).setScaleType(this.wd);
            }
        } else {
            this.mDrawable = null;
        }
        super.setImageDrawable(this.mDrawable);
    }

    public void setIsCircle(boolean z) {
        this.bzQ = z;
    }

    public void setRoundBackground(boolean z) {
        if (this.bzO == z) {
            return;
        }
        this.bzO = z;
        if (z) {
            Drawable drawable = this.bzK;
            if (drawable instanceof b) {
                ((b) drawable).setScaleType(this.wd);
                ((b) this.bzK).setCornerRadius(this.bzM);
                ((b) this.bzK).setBorderWidth(this.pF);
                ((b) this.bzK).setBorderColor(this.bzN);
            } else {
                setBackgroundDrawable(drawable);
            }
        } else {
            Drawable drawable2 = this.bzK;
            if (drawable2 instanceof b) {
                ((b) drawable2).setBorderWidth(0);
                ((b) this.bzK).setCornerRadius(0.0f);
            }
        }
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            throw new NullPointerException();
        }
        if (this.wd != scaleType) {
            this.wd = scaleType;
            switch (AnonymousClass1.wh[scaleType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    super.setScaleType(ImageView.ScaleType.FIT_XY);
                    break;
                default:
                    super.setScaleType(scaleType);
                    break;
            }
            Drawable drawable = this.mDrawable;
            if ((drawable instanceof b) && ((b) drawable).getScaleType() != scaleType) {
                ((b) this.mDrawable).setScaleType(scaleType);
            }
            Drawable drawable2 = this.mDrawable;
            if (drawable2 instanceof a) {
                ((a) drawable2).setScaleType(scaleType);
            }
            Drawable drawable3 = this.bzK;
            if ((drawable3 instanceof b) && ((b) drawable3).getScaleType() != scaleType) {
                ((b) this.bzK).setScaleType(scaleType);
            }
            setWillNotCacheDrawing(true);
            requestLayout();
            invalidate();
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.framework.view.image.RoundImageView$1, reason: invalid class name */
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
                wh[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                wh[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                wh[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public void setBorderColorWithOutInvalidate(int i) {
        if (this.bzI == i) {
            return;
        }
        this.bzI = i;
        Drawable drawable = this.mDrawable;
        if (drawable instanceof b) {
            ((b) drawable).setBorderColor(i);
        }
        if (this.bzO) {
            Drawable drawable2 = this.bzK;
            if (drawable2 instanceof b) {
                ((b) drawable2).setBorderColor(i);
            }
        }
    }

    public void setUseCache(boolean z) {
        this.bzS = z;
    }
}
