package com.airbnb.lottie.e;

import android.graphics.PointF;
import android.util.JsonReader;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class q {
    private static android.support.v4.f.n<WeakReference<Interpolator>> aAA;
    private static final Interpolator lw = new LinearInterpolator();

    q() {
    }

    private static android.support.v4.f.n<WeakReference<Interpolator>> tO() {
        if (aAA == null) {
            aAA = new android.support.v4.f.n<>();
        }
        return aAA;
    }

    private static WeakReference<Interpolator> fd(int i) {
        WeakReference<Interpolator> weakReference;
        synchronized (q.class) {
            weakReference = tO().get(i);
        }
        return weakReference;
    }

    private static void a(int i, WeakReference<Interpolator> weakReference) {
        synchronized (q.class) {
            aAA.put(i, weakReference);
        }
    }

    static <T> com.airbnb.lottie.g.a<T> a(JsonReader jsonReader, com.airbnb.lottie.e eVar, float f, aj<T> ajVar, boolean z) throws IOException {
        if (z) {
            return a(eVar, jsonReader, f, ajVar);
        }
        return a(jsonReader, f, ajVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x0077  */
    private static <T> com.airbnb.lottie.g.a<T> a(com.airbnb.lottie.e eVar, JsonReader jsonReader, float f, aj<T> ajVar) throws IOException {
        Interpolator interpolator;
        T t;
        jsonReader.beginObject();
        PointF pointFG = null;
        PointF pointFG2 = null;
        T tB = null;
        T tB2 = null;
        PointF pointFG3 = null;
        PointF pointFG4 = null;
        boolean z = false;
        float fNextDouble = 0.0f;
        while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "t":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case "s":
                    tB2 = ajVar.b(jsonReader, f);
                    break;
                case "e":
                    tB = ajVar.b(jsonReader, f);
                    break;
                case "o":
                    pointFG = p.g(jsonReader, f);
                    break;
                case "i":
                    pointFG2 = p.g(jsonReader, f);
                    break;
                case "h":
                    z = jsonReader.nextInt() == 1;
                    break;
                case "to":
                    pointFG3 = p.g(jsonReader, f);
                    break;
                case "ti":
                    pointFG4 = p.g(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (z) {
            interpolator = lw;
            t = tB2;
        } else if (pointFG != null && pointFG2 != null) {
            float f2 = -f;
            pointFG.x = com.airbnb.lottie.f.e.b(pointFG.x, f2, f);
            pointFG.y = com.airbnb.lottie.f.e.b(pointFG.y, -100.0f, 100.0f);
            pointFG2.x = com.airbnb.lottie.f.e.b(pointFG2.x, f2, f);
            pointFG2.y = com.airbnb.lottie.f.e.b(pointFG2.y, -100.0f, 100.0f);
            int i = com.airbnb.lottie.f.f.i(pointFG.x, pointFG.y, pointFG2.x, pointFG2.y);
            WeakReference<Interpolator> weakReferenceFd = fd(i);
            Interpolator interpolatorE = weakReferenceFd != null ? weakReferenceFd.get() : null;
            if (weakReferenceFd == null || interpolatorE == null) {
                interpolatorE = android.support.v4.view.b.f.e(pointFG.x / f, pointFG.y / f, pointFG2.x / f, pointFG2.y / f);
                try {
                    a(i, new WeakReference(interpolatorE));
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
            interpolator = interpolatorE;
            t = tB;
        } else {
            interpolator = lw;
            t = tB;
        }
        com.airbnb.lottie.g.a<T> aVar = new com.airbnb.lottie.g.a<>(eVar, tB2, t, interpolator, fNextDouble, null);
        aVar.aAY = pointFG3;
        aVar.aAZ = pointFG4;
        return aVar;
    }

    private static <T> com.airbnb.lottie.g.a<T> a(JsonReader jsonReader, float f, aj<T> ajVar) throws IOException {
        return new com.airbnb.lottie.g.a<>(ajVar.b(jsonReader, f));
    }
}
