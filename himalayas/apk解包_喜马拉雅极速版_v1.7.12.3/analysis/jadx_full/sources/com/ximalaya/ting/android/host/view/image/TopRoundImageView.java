package com.ximalaya.ting.android.host.view.image;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.ximalaya.ting.android.framework.g.b;
import com.ximalaya.ting.android.xmutil.d;

/* JADX INFO: loaded from: classes2.dex */
public class TopRoundImageView extends ImageView {
    private float cwR;

    public TopRoundImageView(Context context) {
        super(context);
        this.cwR = b.d(getContext(), 3.0f);
    }

    public TopRoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.cwR = b.d(getContext(), 3.0f);
    }

    public TopRoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.cwR = b.d(getContext(), 3.0f);
    }

    public void setRoundDimen(float f) {
        if (f <= 0.0f) {
            return;
        }
        this.cwR = b.d(getContext(), f);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 18) {
            float width = getWidth();
            float height = getHeight();
            float f = this.cwR;
            try {
                canvas.clipPath(a(0.0f, 0.0f, width, height, f, f, true));
            } catch (UnsupportedOperationException e) {
                d.e(e);
            }
        } else {
            setLayerType(1, null);
        }
        super.onDraw(canvas);
    }

    public static Path a(float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        Path path = new Path();
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        float f7 = f3 - f;
        float f8 = f4 - f2;
        float f9 = f7 / 2.0f;
        if (f5 > f9) {
            f5 = f9;
        }
        float f10 = f8 / 2.0f;
        if (f6 > f10) {
            f6 = f10;
        }
        float f11 = f7 - (f5 * 2.0f);
        float f12 = f8 - (2.0f * f6);
        path.moveTo(f3, f2 + f6);
        float f13 = -f6;
        float f14 = -f5;
        path.rQuadTo(0.0f, f13, f14, f13);
        path.rLineTo(-f11, 0.0f);
        path.rQuadTo(f14, 0.0f, f14, f6);
        path.rLineTo(0.0f, f12);
        if (z) {
            path.rLineTo(0.0f, f6);
            path.rLineTo(f7, 0.0f);
            path.rLineTo(0.0f, f13);
        } else {
            path.rQuadTo(0.0f, f6, f5, f6);
            path.rLineTo(f11, 0.0f);
            path.rQuadTo(f5, 0.0f, f5, f13);
        }
        path.rLineTo(0.0f, -f12);
        path.close();
        return path;
    }
}
