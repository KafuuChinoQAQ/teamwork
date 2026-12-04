package com.sina.weibo.sdk.web.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class WbSdkProgressBar extends View {
    private float aAH;
    private int aYQ;
    private int aYR;
    private final int aYS;
    private long aYT;
    private long aYU;
    private long aYV;
    private double aYW;
    private double aYX;
    private boolean aYY;
    private boolean aYZ;
    int aZa;
    private float atN;
    private RectF avA;
    private Paint avE;
    private Handler handler;
    private float length;
    private final int maxLength;
    private int padding;

    public WbSdkProgressBar(Context context) {
        this(context, null);
    }

    public WbSdkProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WbSdkProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.aYS = 20;
        this.maxLength = 300;
        this.aYT = 0L;
        this.aAH = 200.0f;
        this.aYU = 180L;
        this.aYV = 0L;
        this.aYW = 490.0d;
        this.aYY = false;
        this.aYZ = true;
        this.aZa = 0;
        this.handler = new Handler() { // from class: com.sina.weibo.sdk.web.view.WbSdkProgressBar.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what != 0) {
                    return;
                }
                WbSdkProgressBar.this.aYZ = false;
            }
        };
        this.aYQ = E(context, 50);
        this.aYR = E(context, 5);
        this.padding = E(context, 3);
        this.avE = new Paint();
        this.avE.setAntiAlias(true);
        this.avE.setColor(-48861);
        this.avE.setStyle(Paint.Style.STROKE);
        this.avE.setStrokeWidth(this.aYR);
        int i2 = this.padding;
        int i3 = this.aYQ;
        this.avA = new RectF(i2, i2, i3 - i2, i3 - i2);
    }

    private int E(Context context, int i) {
        return (int) (context.getResources().getDisplayMetrics().density * i);
    }

    @Override // android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        long jAbs = Math.abs(SystemClock.uptimeMillis() - this.aYT) % 360;
        float f = (this.aAH * jAbs) / 1000.0f;
        H(jAbs);
        this.aYT = SystemClock.uptimeMillis();
        this.atN += f;
        if (this.atN >= 360.0f) {
            this.atN -= 360.0f;
        }
        canvas.drawArc(this.avA, this.atN - 90.0f, this.length + 20.0f, false, this.avE);
        if (this.aYZ) {
            if (Build.VERSION.SDK_INT >= 21) {
                postInvalidate();
            } else {
                invalidate();
            }
        }
    }

    public void setProgressColor(int i) {
        this.avE.setColor(i);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 8) {
            this.handler.sendEmptyMessageDelayed(0, 1000L);
        } else if (i == 0 && getVisibility() == 0) {
            this.handler.removeMessages(0);
            this.aYZ = true;
            invalidate();
        }
    }

    private void H(long j) {
        long j2 = this.aYV;
        if (j2 >= this.aYU) {
            double d = this.aYX;
            double d2 = j;
            Double.isNaN(d2);
            this.aYX = d + d2;
            double d3 = this.aYX;
            double d4 = this.aYW;
            if (d3 >= d4) {
                this.aYX = d3 - d4;
                this.aYV = 0L;
                this.aYY = !this.aYY;
            }
            float fCos = (((float) Math.cos(((this.aYX / this.aYW) + 1.0d) * 3.141592653589793d)) / 2.0f) + 0.5f;
            if (!this.aYY) {
                this.length = fCos * 280;
                return;
            }
            float f = 280 * (1.0f - fCos);
            this.atN += this.length - f;
            this.length = f;
            return;
        }
        this.aYV = j2 + j;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.aYQ;
        setMeasuredDimension(i3, i3);
    }
}
