package com.airbnb.lottie.f;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.a.a.j;
import com.airbnb.lottie.c.b.l;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static double a(double d, double d2, double d3) {
        return d + (d3 * (d2 - d));
    }

    public static float a(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    public static int a(int i, int i2, float f) {
        return (int) (i + (f * (i2 - i)));
    }

    public static boolean g(float f, float f2, float f3) {
        return f >= f2 && f <= f3;
    }

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static void a(l lVar, Path path) {
        path.reset();
        PointF pointFTg = lVar.tg();
        path.moveTo(pointFTg.x, pointFTg.y);
        PointF pointF = new PointF(pointFTg.x, pointFTg.y);
        for (int i = 0; i < lVar.th().size(); i++) {
            com.airbnb.lottie.c.a aVar = lVar.th().get(i);
            PointF pointFSn = aVar.sn();
            PointF pointFSo = aVar.so();
            PointF pointFSp = aVar.sp();
            if (pointFSn.equals(pointF) && pointFSo.equals(pointFSp)) {
                path.lineTo(pointFSp.x, pointFSp.y);
            } else {
                path.cubicTo(pointFSn.x, pointFSn.y, pointFSo.x, pointFSo.y, pointFSp.x, pointFSp.y);
            }
            pointF.set(pointFSp.x, pointFSp.y);
        }
        if (lVar.isClosed()) {
            path.close();
        }
    }

    static int B(float f, float f2) {
        return floorMod((int) f, (int) f2);
    }

    private static int floorMod(int i, int i2) {
        return i - (i2 * floorDiv(i, i2));
    }

    private static int floorDiv(int i, int i2) {
        int i3 = i / i2;
        return (((i ^ i2) >= 0) || i % i2 == 0) ? i3 : i3 - 1;
    }

    public static int d(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    public static float b(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static void a(com.airbnb.lottie.c.e eVar, int i, List<com.airbnb.lottie.c.e> list, com.airbnb.lottie.c.e eVar2, j jVar) {
        if (eVar.g(jVar.getName(), i)) {
            list.add(eVar2.aB(jVar.getName()).a(jVar));
        }
    }
}
