package android.support.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class PatternPathMotion extends PathMotion {
    private Path yp;
    private final Path yq = new Path();
    private final Matrix xk = new Matrix();

    public PatternPathMotion() {
        this.yq.lineTo(1.0f, 0.0f);
        this.yp = this.yq;
    }

    public PatternPathMotion(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.yN);
        try {
            String strA = android.support.v4.content.a.c.a(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "patternPathData", 0);
            if (strA == null) {
                throw new RuntimeException("pathData must be supplied for patternPathMotion");
            }
            setPatternPath(android.support.v4.a.b.ac(strA));
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void setPatternPath(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float[] fArr = new float[2];
        pathMeasure.getPosTan(pathMeasure.getLength(), fArr, null);
        float f = fArr[0];
        float f2 = fArr[1];
        pathMeasure.getPosTan(0.0f, fArr, null);
        float f3 = fArr[0];
        float f4 = fArr[1];
        if (f3 == f && f4 == f2) {
            throw new IllegalArgumentException("pattern must not end at the starting point");
        }
        this.xk.setTranslate(-f3, -f4);
        float f5 = f - f3;
        float f6 = f2 - f4;
        float fH = 1.0f / h(f5, f6);
        this.xk.postScale(fH, fH);
        this.xk.postRotate((float) Math.toDegrees(-Math.atan2(f6, f5)));
        path.transform(this.xk, this.yq);
        this.yp = path;
    }

    @Override // android.support.transition.PathMotion
    public Path getPath(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        float fH = h(f5, f6);
        double dAtan2 = Math.atan2(f6, f5);
        this.xk.setScale(fH, fH);
        this.xk.postRotate((float) Math.toDegrees(dAtan2));
        this.xk.postTranslate(f, f2);
        Path path = new Path();
        this.yq.transform(this.xk, path);
        return path;
    }

    private static float h(float f, float f2) {
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }
}
