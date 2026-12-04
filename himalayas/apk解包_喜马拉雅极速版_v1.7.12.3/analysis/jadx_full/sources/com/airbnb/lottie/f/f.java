package com.airbnb.lottie.f;

import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.a.a.r;
import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    private static final PathMeasure awK = new PathMeasure();
    private static final Path awM = new Path();
    private static final Path aAP = new Path();
    private static final float[] points = new float[4];
    private static final float aAQ = (float) Math.sqrt(2.0d);
    private static float aAR = -1.0f;

    public static boolean a(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i < i4) {
            return false;
        }
        if (i > i4) {
            return true;
        }
        if (i2 < i5) {
            return false;
        }
        return i2 > i5 || i3 >= i6;
    }

    public static int i(float f, float f2, float f3, float f4) {
        int i = f != 0.0f ? (int) (527 * f) : 17;
        if (f2 != 0.0f) {
            i = (int) (i * 31 * f2);
        }
        if (f3 != 0.0f) {
            i = (int) (i * 31 * f3);
        }
        return f4 != 0.0f ? (int) (i * 31 * f4) : i;
    }

    public static Path a(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 != null && pointF4 != null && (pointF3.length() != 0.0f || pointF4.length() != 0.0f)) {
            path.cubicTo(pointF3.x + pointF.x, pointF.y + pointF3.y, pointF2.x + pointF4.x, pointF2.y + pointF4.y, pointF2.x, pointF2.y);
        } else {
            path.lineTo(pointF2.x, pointF2.y);
        }
        return path;
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static float d(Matrix matrix) {
        float[] fArr = points;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f = aAQ;
        fArr[2] = f;
        fArr[3] = f;
        matrix.mapPoints(fArr);
        float[] fArr2 = points;
        return ((float) Math.hypot(fArr2[2] - fArr2[0], fArr2[3] - fArr2[1])) / 2.0f;
    }

    public static void a(Path path, r rVar) {
        if (rVar == null) {
            return;
        }
        a(path, rVar.rX().getValue().floatValue() / 100.0f, rVar.rY().getValue().floatValue() / 100.0f, rVar.rZ().getValue().floatValue() / 360.0f);
    }

    public static void a(Path path, float f, float f2, float f3) {
        com.airbnb.lottie.d.beginSection("applyTrimPathIfNeeded");
        awK.setPath(path, false);
        float length = awK.getLength();
        if (f == 1.0f && f2 == 0.0f) {
            com.airbnb.lottie.d.as("applyTrimPathIfNeeded");
            return;
        }
        if (length < 1.0f || Math.abs((f2 - f) - 1.0f) < 0.01d) {
            com.airbnb.lottie.d.as("applyTrimPathIfNeeded");
            return;
        }
        float f4 = f * length;
        float f5 = f2 * length;
        float f6 = f3 * length;
        float fMin = Math.min(f4, f5) + f6;
        float fMax = Math.max(f4, f5) + f6;
        if (fMin >= length && fMax >= length) {
            fMin = e.B(fMin, length);
            fMax = e.B(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = e.B(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = e.B(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            com.airbnb.lottie.d.as("applyTrimPathIfNeeded");
            return;
        }
        if (fMin >= fMax) {
            fMin -= length;
        }
        awM.reset();
        awK.getSegment(fMin, fMax, awM, true);
        if (fMax > length) {
            aAP.reset();
            awK.getSegment(0.0f, fMax % length, aAP, true);
            awM.addPath(aAP);
        } else if (fMin < 0.0f) {
            aAP.reset();
            awK.getSegment(fMin + length, length, aAP, true);
            awM.addPath(aAP);
        }
        path.set(awM);
        com.airbnb.lottie.d.as("applyTrimPathIfNeeded");
    }

    public static float tZ() {
        if (aAR == -1.0f) {
            aAR = Resources.getSystem().getDisplayMetrics().density;
        }
        return aAR;
    }
}
