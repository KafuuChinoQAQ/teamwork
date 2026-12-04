package com.ximalaya.ting.android.host.view.bar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.ximalaya.ting.android.host.a;

/* JADX INFO: loaded from: classes2.dex */
public class RoundProgressBar extends View {
    private Paint avE;
    private int bIc;
    private int csZ;
    private int cta;
    private float ctb;
    private float ctc;
    private boolean ctd;
    private int cte;
    RectF ctf;
    private int max;
    private int progress;
    private int textColor;

    public RoundProgressBar(Context context) {
        this(context, null);
    }

    public RoundProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.avE = new Paint();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.j.RoundProgressBar);
        this.csZ = typedArrayObtainStyledAttributes.getColor(a.j.RoundProgressBar_roundColor, -65536);
        this.cta = typedArrayObtainStyledAttributes.getColor(a.j.RoundProgressBar_roundProgressColor, -16711936);
        this.textColor = typedArrayObtainStyledAttributes.getColor(a.j.RoundProgressBar_textColor, -16711936);
        this.ctb = typedArrayObtainStyledAttributes.getDimension(a.j.RoundProgressBar_textSize, 15.0f);
        this.ctc = typedArrayObtainStyledAttributes.getDimension(a.j.RoundProgressBar_roundWidth, 5.0f);
        this.max = typedArrayObtainStyledAttributes.getInteger(a.j.RoundProgressBar_max, 100);
        this.ctd = typedArrayObtainStyledAttributes.getBoolean(a.j.RoundProgressBar_textIsDisplayable, true);
        this.bIc = typedArrayObtainStyledAttributes.getInt(a.j.RoundProgressBar_style, 0);
        this.cte = typedArrayObtainStyledAttributes.getInt(a.j.RoundProgressBar_cap, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.ctf = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth() / 2;
        float f = width;
        int i = ((int) (f - (this.ctc / 2.0f))) - 2;
        this.avE.setColor(this.csZ);
        this.avE.setStyle(Paint.Style.STROKE);
        this.avE.setStrokeWidth(this.ctc - 2.0f);
        this.avE.setAntiAlias(true);
        canvas.drawCircle(f, f, i, this.avE);
        this.avE.setStrokeWidth(0.0f);
        this.avE.setColor(this.textColor);
        this.avE.setTextSize(this.ctb);
        this.avE.setTypeface(Typeface.DEFAULT_BOLD);
        int i2 = (int) ((this.progress / this.max) * 100.0f);
        float fMeasureText = this.avE.measureText(i2 + "%");
        if (this.ctd && this.bIc == 0) {
            canvas.drawText(i2 + "%", f - (fMeasureText / 2.0f), f + (this.ctb / 2.0f), this.avE);
        }
        this.avE.setStrokeWidth(this.ctc);
        this.avE.setColor(this.cta);
        float f2 = (width - i) - 1;
        float f3 = width + i + 1;
        this.ctf.set(f2, f2, f3, f3);
        switch (this.bIc) {
            case 0:
                this.avE.setStyle(Paint.Style.STROKE);
                this.avE.setStrokeCap(Paint.Cap.values()[this.cte]);
                canvas.drawArc(this.ctf, 270.0f, (this.progress * 360) / this.max, false, this.avE);
                break;
            case 1:
                this.avE.setStyle(Paint.Style.FILL_AND_STROKE);
                int i3 = this.progress;
                if (i3 != 0) {
                    canvas.drawArc(this.ctf, 270.0f, (i3 * 360) / this.max, true, this.avE);
                }
                break;
        }
    }

    public synchronized int getMax() {
        return this.max;
    }

    public synchronized void setMax(int i) {
        try {
            if (i < 0) {
                throw new IllegalArgumentException("max not less than 0");
            }
            this.max = i;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized int getProgress() {
        return this.progress;
    }

    public synchronized void setProgress(int i) {
        try {
            if (i < 0) {
                throw new IllegalArgumentException("progress not less than 0");
            }
            if (i > this.max) {
                i = this.max;
            }
            if (i <= this.max) {
                this.progress = i;
                postInvalidate();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public int getCricleColor() {
        return this.csZ;
    }

    public void setCricleColor(int i) {
        this.csZ = i;
    }

    public int getCricleProgressColor() {
        return this.cta;
    }

    public void setCricleProgressColor(int i) {
        this.cta = i;
    }

    public int getTextColor() {
        return this.textColor;
    }

    public void setTextColor(int i) {
        this.textColor = i;
    }

    public float getTextSize() {
        return this.ctb;
    }

    public void setTextSize(float f) {
        this.ctb = f;
    }

    public float getRoundWidth() {
        return this.ctc;
    }

    public void setRoundWidth(float f) {
        this.ctc = f;
    }
}
