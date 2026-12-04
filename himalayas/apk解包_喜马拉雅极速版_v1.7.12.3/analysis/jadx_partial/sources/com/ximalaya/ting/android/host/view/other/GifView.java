package com.ximalaya.ting.android.host.view.other;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.os.Build;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import com.ximalaya.ting.android.host.manager.c.v;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes2.dex */
public class GifView extends View {
    private Movie cAW;
    private long cAX;
    private int cAY;
    private boolean cAZ;
    private boolean cBa;
    private boolean cBb;
    private float cBc;
    private float cBd;
    private int cBe;
    private int cBf;
    private boolean cBg;
    private a cBh;
    private float uM;
    private float uN;
    private volatile boolean zn;

    public interface a {
        void a(GifView gifView);
    }

    public GifView(Context context) {
        this(context, null);
    }

    public GifView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GifView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.cAZ = false;
        this.cBa = true;
        this.cBb = true;
        this.cBg = true;
        c(context, attributeSet, i);
    }

    private void c(Context context, AttributeSet attributeSet, int i) {
        if (Build.VERSION.SDK_INT >= 11) {
            setLayerType(1, null);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.ximalaya.ting.android.host.a.j.GifView, i, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(com.ximalaya.ting.android.host.a.j.GifView_gif, -1);
        this.zn = typedArrayObtainStyledAttributes.getBoolean(com.ximalaya.ting.android.host.a.j.GifView_paused, false);
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId != -1) {
            this.cAW = Movie.decodeStream(getResources().openRawResource(resourceId));
        }
    }

    public void setGifSource(File file, v vVar) {
        try {
            this.cAW = Movie.decodeStream(new FileInputStream(file));
            if (vVar != null && this.cAW != null) {
                vVar.bP(this.cAW.width(), this.cAW.height());
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        requestLayout();
    }

    public void setGifSource(int i) {
        try {
            this.cAW = Movie.decodeStream(getResources().openRawResource(i));
        } catch (Resources.NotFoundException e) {
            e.printStackTrace();
        }
        requestLayout();
    }

    public void setGifSource(byte[] bArr) {
        this.cAW = Movie.decodeByteArray(bArr, 0, bArr.length);
        requestLayout();
    }

    public void pause() {
        if (this.zn) {
            return;
        }
        this.zn = true;
        invalidate();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        Movie movie = this.cAW;
        if (movie != null) {
            int iWidth = movie.width();
            int iHeight = this.cAW.height();
            int mode = View.MeasureSpec.getMode(i);
            if (mode != 0) {
                this.cBe = View.MeasureSpec.getSize(i);
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            if (mode2 != 0) {
                this.cBf = View.MeasureSpec.getSize(i2);
            }
            if (mode != 0 && iWidth != 0) {
                this.uM = this.cBe / iWidth;
            }
            if (this.cBb) {
                if (!this.cBa && iHeight != 0 && iWidth != 0 && this.cBf != 0) {
                    this.cBf = (int) (this.cBe / (iWidth / iHeight));
                }
                if (mode2 != 0 && iHeight != 0) {
                    this.uN = this.cBf / iHeight;
                }
            } else {
                if (!this.cBa && iHeight != 0 && iWidth != 0 && (i3 = this.cBf) != 0) {
                    int i4 = (int) (this.cBe / (iWidth / iHeight));
                    if (i4 < i3) {
                        this.cBf = i4;
                    }
                }
                this.uN = this.uM;
            }
            setMeasuredDimension(this.cBe, this.cBf);
            return;
        }
        setMeasuredDimension(getSuggestedMinimumWidth(), getSuggestedMinimumHeight());
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.cBc = (getWidth() - this.cBe) / 2.0f;
        this.cBd = (getHeight() - this.cBf) / 2.0f;
        this.cBg = getVisibility() == 0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.cAW != null) {
            if (!this.zn) {
                aik();
                o(canvas);
                aij();
                return;
            }
            o(canvas);
        }
    }

    private void aij() {
        if (this.cBg) {
            if (Build.VERSION.SDK_INT >= 16) {
                postInvalidateOnAnimation();
            } else {
                invalidate();
            }
        }
    }

    private void aik() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.cAX == 0) {
            this.cAX = jUptimeMillis;
        }
        int iDuration = this.cAW.duration();
        int i = iDuration < 1000 ? 1000 : iDuration;
        int i2 = i != 0 ? i : 1000;
        if (this.cAZ && jUptimeMillis - this.cAX > i2) {
            pause();
            a aVar = this.cBh;
            if (aVar != null) {
                aVar.a(this);
                return;
            }
            return;
        }
        float f = i2;
        this.cAY = (int) ((((jUptimeMillis - this.cAX) * 1.0f) % f) * ((iDuration * 1.0f) / f));
    }

    private void o(Canvas canvas) {
        Movie movie = this.cAW;
        if (movie == null) {
            return;
        }
        movie.setTime(this.cAY);
        canvas.save();
        canvas.scale(this.uM, this.uN);
        this.cAW.draw(canvas, (this.cBc * 1.0f) / this.uM, (this.cBd * 1.0f) / this.uN);
        canvas.restore();
    }

    @Override // android.view.View
    public void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        if (Build.VERSION.SDK_INT >= 16) {
            this.cBg = i == 1;
        } else {
            this.cBg = i == 1;
        }
        aij();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        this.cBg = i == 0;
        aij();
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.cBg = i == 0;
        aij();
    }

    public void setOnlyLoadOne(boolean z) {
        this.cAZ = z;
    }

    public void setFullImageView(boolean z) {
        this.cBa = z;
    }

    public void setOldStrategy(boolean z) {
        this.cBb = z;
    }

    public void setPlayOnceCallBack(a aVar) {
        this.cBh = aVar;
    }

    public void release() {
        this.cAW = null;
    }

    public boolean agG() {
        return this.cAW != null;
    }
}
