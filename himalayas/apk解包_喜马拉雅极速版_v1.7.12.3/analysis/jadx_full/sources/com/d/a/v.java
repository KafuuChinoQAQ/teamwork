package com.d.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
final class v extends BitmapDrawable {
    private static final Paint bbd = new Paint();
    private final u.d aZA;
    int alpha;
    private final boolean bbe;
    Drawable bbf;
    long bbg;
    boolean bbh;
    private final float density;

    static void a(ImageView imageView, Context context, Bitmap bitmap, u.d dVar, boolean z, boolean z2) {
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).stop();
        }
        imageView.setImageDrawable(new v(context, bitmap, drawable, dVar, z, z2));
    }

    static void a(ImageView imageView, Drawable drawable) {
        imageView.setImageDrawable(drawable);
        if (imageView.getDrawable() instanceof AnimationDrawable) {
            ((AnimationDrawable) imageView.getDrawable()).start();
        }
    }

    v(Context context, Bitmap bitmap, Drawable drawable, u.d dVar, boolean z, boolean z2) {
        super(context.getResources(), bitmap);
        this.alpha = 255;
        this.bbe = z2;
        this.density = context.getResources().getDisplayMetrics().density;
        this.aZA = dVar;
        if ((dVar == u.d.MEMORY || z) ? false : true) {
            this.bbf = drawable;
            this.bbh = true;
            this.bbg = SystemClock.uptimeMillis();
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!this.bbh) {
            super.draw(canvas);
        } else {
            float fUptimeMillis = (SystemClock.uptimeMillis() - this.bbg) / 200.0f;
            if (fUptimeMillis >= 1.0f) {
                this.bbh = false;
                this.bbf = null;
                super.draw(canvas);
            } else {
                Drawable drawable = this.bbf;
                if (drawable != null) {
                    drawable.draw(canvas);
                }
                super.setAlpha((int) (this.alpha * fUptimeMillis));
                super.draw(canvas);
                super.setAlpha(this.alpha);
                if (Build.VERSION.SDK_INT <= 10) {
                    invalidateSelf();
                }
            }
        }
        if (this.bbe) {
            l(canvas);
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.alpha = i;
        Drawable drawable = this.bbf;
        if (drawable != null) {
            drawable.setAlpha(i);
        }
        super.setAlpha(i);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.bbf;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
        super.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.bbf;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        super.onBoundsChange(rect);
    }

    private void l(Canvas canvas) {
        bbd.setColor(-1);
        canvas.drawPath(u(0, 0, (int) (this.density * 16.0f)), bbd);
        bbd.setColor(this.aZA.baW);
        canvas.drawPath(u(0, 0, (int) (this.density * 15.0f)), bbd);
    }

    private static Path u(int i, int i2, int i3) {
        Path path = new Path();
        float f = i;
        float f2 = i2;
        path.moveTo(f, f2);
        path.lineTo(i + i3, f2);
        path.lineTo(f, i2 + i3);
        return path;
    }
}
