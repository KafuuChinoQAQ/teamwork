package android.support.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class ArcMotion extends PathMotion {
    private static final float wo = (float) Math.tan(Math.toRadians(35.0d));
    private float wp;
    private float wq;
    private float wr;
    private float ws;
    private float wt;
    private float wu;

    public ArcMotion() {
        this.wp = 0.0f;
        this.wq = 0.0f;
        this.wr = 70.0f;
        this.ws = 0.0f;
        this.wt = 0.0f;
        this.wu = wo;
    }

    public ArcMotion(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.wp = 0.0f;
        this.wq = 0.0f;
        this.wr = 70.0f;
        this.ws = 0.0f;
        this.wt = 0.0f;
        this.wu = wo;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.yM);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        setMinimumVerticalAngle(android.support.v4.content.a.c.a(typedArrayObtainStyledAttributes, xmlPullParser, "minimumVerticalAngle", 1, 0.0f));
        setMinimumHorizontalAngle(android.support.v4.content.a.c.a(typedArrayObtainStyledAttributes, xmlPullParser, "minimumHorizontalAngle", 0, 0.0f));
        setMaximumAngle(android.support.v4.content.a.c.a(typedArrayObtainStyledAttributes, xmlPullParser, "maximumAngle", 2, 70.0f));
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setMinimumHorizontalAngle(float f) {
        this.wp = f;
        this.ws = w(f);
    }

    public void setMinimumVerticalAngle(float f) {
        this.wq = f;
        this.wt = w(f);
    }

    public void setMaximumAngle(float f) {
        this.wr = f;
        this.wu = w(f);
    }

    private static float w(float f) {
        if (f < 0.0f || f > 90.0f) {
            throw new IllegalArgumentException("Arc must be between 0 and 90 degrees");
        }
        return (float) Math.tan(Math.toRadians(f / 2.0f));
    }

    @Override // android.support.transition.PathMotion
    public Path getPath(float f, float f2, float f3, float f4) {
        float f5;
        float f6;
        float f7;
        Path path = new Path();
        path.moveTo(f, f2);
        float f8 = f3 - f;
        float f9 = f4 - f2;
        float f10 = (f8 * f8) + (f9 * f9);
        float f11 = (f + f3) / 2.0f;
        float f12 = (f2 + f4) / 2.0f;
        float f13 = 0.25f * f10;
        boolean z = f2 > f4;
        if (Math.abs(f8) < Math.abs(f9)) {
            float fAbs = Math.abs(f10 / (f9 * 2.0f));
            if (z) {
                f6 = fAbs + f4;
                f5 = f3;
            } else {
                f6 = fAbs + f2;
                f5 = f;
            }
            float f14 = this.wt;
            f7 = f13 * f14 * f14;
        } else {
            float f15 = f10 / (f8 * 2.0f);
            if (z) {
                f6 = f2;
                f5 = f15 + f;
            } else {
                f5 = f3 - f15;
                f6 = f4;
            }
            float f16 = this.ws;
            f7 = f13 * f16 * f16;
        }
        float f17 = f11 - f5;
        float f18 = f12 - f6;
        float f19 = (f17 * f17) + (f18 * f18);
        float f20 = this.wu;
        float f21 = f13 * f20 * f20;
        if (f19 < f7) {
            f21 = f7;
        } else if (f19 <= f21) {
            f21 = 0.0f;
        }
        if (f21 != 0.0f) {
            float fSqrt = (float) Math.sqrt(f21 / f19);
            f5 = ((f5 - f11) * fSqrt) + f11;
            f6 = f12 + (fSqrt * (f6 - f12));
        }
        path.cubicTo((f + f5) / 2.0f, (f2 + f6) / 2.0f, (f5 + f3) / 2.0f, (f6 + f4) / 2.0f, f3, f4);
        return path;
    }
}
