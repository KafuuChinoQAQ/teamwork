package com.bytedance.sdk.openadsdk.core.widget.gif;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.Movie;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.k;
import com.bytedance.sdk.openadsdk.utils.t;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class GifView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Movie f1938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f1939b;
    private int c;
    private AnimatedImageDrawable d;
    private boolean e;
    private boolean f;
    private float g;
    private float h;
    private float i;
    private int j;
    private int k;
    private volatile boolean l;
    private boolean m;

    public GifView(Context context) {
        super(context);
        this.e = Build.VERSION.SDK_INT >= 28;
        this.f = false;
        this.m = true;
        a();
    }

    public GifView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = Build.VERSION.SDK_INT >= 28;
        this.f = false;
        this.m = true;
        a();
    }

    public GifView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = Build.VERSION.SDK_INT >= 28;
        this.f = false;
        this.m = true;
        a();
    }

    public GifView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.e = Build.VERSION.SDK_INT >= 28;
        this.f = false;
        this.m = true;
        a();
    }

    void a() {
        if (!this.e) {
            setLayerType(1, null);
            return;
        }
        this.f = aa.a();
        t.b("GifView", "android p 反射解锁：exempt result: " + this.f);
    }

    public void a(byte[] bArr, boolean z) {
        this.l = z;
        if (bArr != null) {
            if (!this.e) {
                this.f1938a = a(bArr);
            } else {
                this.d = b(bArr);
            }
        }
    }

    private Movie a(byte[] bArr) {
        try {
            return Movie.decodeByteArray(bArr, 0, bArr.length);
        } catch (Throwable th) {
            t.a("GifView", "createMovieWithByteArrayBySafely error1", th);
            return null;
        }
    }

    @TargetApi(28)
    private AnimatedImageDrawable b(byte[] bArr) throws Throwable {
        ImageDecoder.Source sourceC = null;
        if (bArr == null) {
            return null;
        }
        if (this.f) {
            try {
                sourceC = (ImageDecoder.Source) ImageDecoder.class.getMethod("createSource", Resources.class, InputStream.class).invoke(null, getResources(), new ByteArrayInputStream(bArr));
            } catch (Throwable th) {
                t.c("GifView", "GifView android P  : Use Reflection fail : ", th);
            }
        }
        if (sourceC == null) {
            sourceC = c(bArr);
        }
        return a(sourceC);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x003c: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:23:0x003c */
    private ImageDecoder.Source c(byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        FileOutputStream fileOutputStream3 = null;
        try {
            try {
                File fileA = a(getContext(), b.b() ? "GIF_AD_CACHE/" : "/GIF_CACHE/", "TT_GIF_FILE");
                fileOutputStream = new FileOutputStream(fileA);
                try {
                    fileOutputStream.write(bArr, 0, bArr.length);
                    ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(fileA);
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused) {
                    }
                    return sourceCreateSource;
                } catch (Throwable th) {
                    th = th;
                    t.c("GifView", "GifView  getSourceByFile fail : ", th);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream3 = fileOutputStream2;
                if (fileOutputStream3 != null) {
                    try {
                        fileOutputStream3.close();
                    } catch (Throwable unused3) {
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            if (fileOutputStream3 != null) {
                fileOutputStream3.close();
            }
            throw th;
        }
    }

    private AnimatedImageDrawable a(ImageDecoder.Source source) {
        try {
            Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source);
            setImageDrawable(drawableDecodeDrawable);
            if (!(drawableDecodeDrawable instanceof AnimatedImageDrawable)) {
                return null;
            }
            AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) drawableDecodeDrawable;
            if (!this.l) {
                animatedImageDrawable.start();
            }
            return animatedImageDrawable;
        } catch (Throwable th) {
            t.a("GifView", "getAnimatedImageDrawable error", th);
            return null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        Movie movie;
        int size;
        int size2;
        super.onMeasure(i, i2);
        if (this.e || (movie = this.f1938a) == null) {
            return;
        }
        int iWidth = movie.width();
        int iHeight = this.f1938a.height();
        this.i = 1.0f / Math.max((View.MeasureSpec.getMode(i) == 0 || iWidth <= (size2 = View.MeasureSpec.getSize(i))) ? 1.0f : iWidth / size2, (View.MeasureSpec.getMode(i2) == 0 || iHeight <= (size = View.MeasureSpec.getSize(i2))) ? 1.0f : iHeight / size);
        float f = this.i;
        this.j = (int) (iWidth * f);
        this.k = (int) (iHeight * f);
        setMeasuredDimension(this.j, this.k);
    }

    private File a(Context context, String str, String str2) {
        if (context == null) {
            return null;
        }
        return k.a(context, b.b(), str, str2);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f1938a != null && !this.e) {
            this.g = (getWidth() - this.j) / 2.0f;
            this.h = (getHeight() - this.k) / 2.0f;
        }
        this.m = getVisibility() == 0;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f1938a != null && !this.e) {
            try {
                if (!this.l) {
                    c();
                    a(canvas);
                    b();
                } else {
                    a(canvas);
                }
                return;
            } catch (Throwable th) {
                t.c("GifView", "onDraw->Throwable->", th);
                return;
            }
        }
        super.onDraw(canvas);
    }

    private void b() {
        if (this.f1938a == null || this.e || !this.m) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            postInvalidateOnAnimation();
        } else {
            invalidate();
        }
    }

    private void c() {
        if (this.f1938a == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f1939b == 0) {
            this.f1939b = jUptimeMillis;
        }
        int iDuration = this.f1938a.duration();
        if (iDuration == 0) {
            iDuration = 1000;
        }
        this.c = (int) ((jUptimeMillis - this.f1939b) % ((long) iDuration));
    }

    private void a(Canvas canvas) {
        Movie movie = this.f1938a;
        if (movie == null) {
            return;
        }
        movie.setTime(this.c);
        float f = this.i;
        canvas.scale(f, f);
        Movie movie2 = this.f1938a;
        float f2 = this.g;
        float f3 = this.i;
        movie2.draw(canvas, f2 / f3, this.h / f3);
        canvas.restore();
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        if (this.f1938a != null) {
            this.m = i == 1;
            b();
        }
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (this.f1938a != null) {
            this.m = i == 0;
            b();
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (this.f1938a != null) {
            this.m = i == 0;
            b();
        }
    }
}
