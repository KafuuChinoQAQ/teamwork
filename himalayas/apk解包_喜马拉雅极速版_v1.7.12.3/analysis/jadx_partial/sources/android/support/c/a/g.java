package android.support.c.a;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.animation.Interpolator;
import com.xiaomi.mipush.sdk.Constants;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class g implements Interpolator {
    private float[] uh;
    private float[] ui;

    public g(Context context, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        this(context.getResources(), context.getTheme(), attributeSet, xmlPullParser);
    }

    public g(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray typedArrayA = android.support.v4.content.a.c.a(resources, theme, attributeSet, a.tS);
        a(typedArrayA, xmlPullParser);
        typedArrayA.recycle();
    }

    private void a(TypedArray typedArray, XmlPullParser xmlPullParser) {
        if (android.support.v4.content.a.c.a(xmlPullParser, "pathData")) {
            String strA = android.support.v4.content.a.c.a(typedArray, xmlPullParser, "pathData", 4);
            Path pathAc = android.support.v4.a.b.ac(strA);
            if (pathAc == null) {
                throw new InflateException("The path is null, which is created from " + strA);
            }
            a(pathAc);
            return;
        }
        if (!android.support.v4.content.a.c.a(xmlPullParser, "controlX1")) {
            throw new InflateException("pathInterpolator requires the controlX1 attribute");
        }
        if (!android.support.v4.content.a.c.a(xmlPullParser, "controlY1")) {
            throw new InflateException("pathInterpolator requires the controlY1 attribute");
        }
        float fA = android.support.v4.content.a.c.a(typedArray, xmlPullParser, "controlX1", 0, 0.0f);
        float fA2 = android.support.v4.content.a.c.a(typedArray, xmlPullParser, "controlY1", 1, 0.0f);
        boolean zA = android.support.v4.content.a.c.a(xmlPullParser, "controlX2");
        if (zA != android.support.v4.content.a.c.a(xmlPullParser, "controlY2")) {
            throw new InflateException("pathInterpolator requires both controlX2 and controlY2 for cubic Beziers.");
        }
        if (!zA) {
            e(fA, fA2);
        } else {
            a(fA, fA2, android.support.v4.content.a.c.a(typedArray, xmlPullParser, "controlX2", 2, 0.0f), android.support.v4.content.a.c.a(typedArray, xmlPullParser, "controlY2", 3, 0.0f));
        }
    }

    private void e(float f, float f2) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.quadTo(f, f2, 1.0f, 1.0f);
        a(path);
    }

    private void a(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
        a(path);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void a(Path path) {
        int i = 0;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int iMin = Math.min(3000, ((int) (length / 0.002f)) + 1);
        if (iMin <= 0) {
            throw new IllegalArgumentException("The Path has a invalid length " + length);
        }
        this.uh = new float[iMin];
        this.ui = new float[iMin];
        float[] fArr = new float[2];
        for (int i2 = 0; i2 < iMin; i2++) {
            pathMeasure.getPosTan((i2 * length) / (iMin - 1), fArr, null);
            this.uh[i2] = fArr[0];
            this.ui[i2] = fArr[1];
        }
        if (Math.abs(this.uh[0]) <= 1.0E-5d && Math.abs(this.ui[0]) <= 1.0E-5d) {
            int i3 = iMin - 1;
            if (Math.abs(this.uh[i3] - 1.0f) <= 1.0E-5d && Math.abs(this.ui[i3] - 1.0f) <= 1.0E-5d) {
                int i4 = 0;
                float f = 0.0f;
                while (i < iMin) {
                    float[] fArr2 = this.uh;
                    int i5 = i4 + 1;
                    float f2 = fArr2[i4];
                    if (f2 < f) {
                        throw new IllegalArgumentException("The Path cannot loop back on itself, x :" + f2);
                    }
                    fArr2[i] = f2;
                    i++;
                    f = f2;
                    i4 = i5;
                }
                if (pathMeasure.nextContour()) {
                    throw new IllegalArgumentException("The Path should be continuous, can't have 2+ contours");
                }
                return;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("The Path must start at (0,0) and end at (1,1) start: ");
        sb.append(this.uh[0]);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.ui[0]);
        sb.append(" end:");
        int i6 = iMin - 1;
        sb.append(this.uh[i6]);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.ui[i6]);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        int i = 0;
        int length = this.uh.length - 1;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f < this.uh[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.uh;
        float f2 = fArr[length] - fArr[i];
        if (f2 == 0.0f) {
            return this.ui[i];
        }
        float f3 = (f - fArr[i]) / f2;
        float[] fArr2 = this.ui;
        float f4 = fArr2[i];
        return f4 + (f3 * (fArr2[length] - f4));
    }
}
