package com.bytedance.sdk.openadsdk.core.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.support.v4.view.t;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ab;

/* JADX INFO: loaded from: classes.dex */
public class c extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1927b;
    private int[] c;
    private float[] d;
    private LinearGradient e;
    private int f;
    private int g;
    private int h;
    private int i;
    private RectF j;
    private Paint k;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public c(int i, int[] iArr, float[] fArr, int i2, LinearGradient linearGradient, int i3, int i4, int i5, int i6) {
        this.f1926a = i;
        this.c = iArr;
        this.d = fArr;
        this.f1927b = i2;
        this.e = linearGradient;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = i6;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.j == null) {
            Rect bounds = getBounds();
            this.j = new RectF((bounds.left + this.g) - this.h, (bounds.top + this.g) - this.i, (bounds.right - this.g) - this.h, (bounds.bottom - this.g) - this.i);
        }
        if (this.k == null) {
            a();
        }
        RectF rectF = this.j;
        int i = this.f;
        canvas.drawRoundRect(rectF, i, i, this.k);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Paint paint = this.k;
        if (paint != null) {
            paint.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Paint paint = this.k;
        if (paint != null) {
            paint.setColorFilter(colorFilter);
        }
    }

    private void a() {
        int[] iArr;
        this.k = new Paint();
        this.k.setAntiAlias(true);
        this.k.setShadowLayer(this.g, this.h, this.i, this.f1927b);
        if (this.j != null && (iArr = this.c) != null && iArr.length > 1) {
            float[] fArr = this.d;
            boolean z = fArr != null && fArr.length > 0 && fArr.length == iArr.length;
            Paint paint = this.k;
            LinearGradient linearGradient = this.e;
            if (linearGradient == null) {
                linearGradient = new LinearGradient(this.j.left, 0.0f, this.j.right, 0.0f, this.c, z ? this.d : null, Shader.TileMode.CLAMP);
            }
            paint.setShader(linearGradient);
            return;
        }
        this.k.setColor(this.f1926a);
    }

    public static void a(View view, a aVar) {
        if (view == null || aVar == null) {
            return;
        }
        view.setLayerType(1, null);
        t.setBackground(view, aVar.a());
    }

    public static class a {
        private int[] c;
        private float[] d;
        private LinearGradient e;
        private int h;
        private int i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f1928a = ab.j(n.a(), "tt_ssxinmian8");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1929b = ab.j(n.a(), "tt_ssxinxian3");
        private int f = 10;
        private int g = 16;

        public a() {
            this.h = 0;
            this.i = 0;
            this.h = 0;
            this.i = 0;
        }

        public a a(int i) {
            this.f1928a = i;
            return this;
        }

        public a b(int i) {
            this.f1929b = i;
            return this;
        }

        public a a(int[] iArr) {
            this.c = iArr;
            return this;
        }

        public a c(int i) {
            this.f = i;
            return this;
        }

        public a d(int i) {
            this.h = i;
            return this;
        }

        public a e(int i) {
            this.i = i;
            return this;
        }

        public c a() {
            return new c(this.f1928a, this.c, this.d, this.f1929b, this.e, this.f, this.g, this.h, this.i);
        }
    }
}
