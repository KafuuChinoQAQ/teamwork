package com.airbnb.lottie;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e {
    private final o atQ = new o();
    private final HashSet<String> atR = new HashSet<>();
    private Map<String, List<com.airbnb.lottie.c.c.d>> atS;
    private Map<String, h> atT;
    private Map<String, com.airbnb.lottie.c.c> atU;
    private android.support.v4.f.n<com.airbnb.lottie.c.d> atV;
    private android.support.v4.f.f<com.airbnb.lottie.c.c.d> atW;
    private List<com.airbnb.lottie.c.c.d> atX;
    private Rect atY;
    private float atZ;
    private float aua;
    private float aub;

    public void a(Rect rect, float f, float f2, float f3, List<com.airbnb.lottie.c.c.d> list, android.support.v4.f.f<com.airbnb.lottie.c.c.d> fVar, Map<String, List<com.airbnb.lottie.c.c.d>> map, Map<String, h> map2, android.support.v4.f.n<com.airbnb.lottie.c.d> nVar, Map<String, com.airbnb.lottie.c.c> map3) {
        this.atY = rect;
        this.atZ = f;
        this.aua = f2;
        this.aub = f3;
        this.atX = list;
        this.atW = fVar;
        this.atS = map;
        this.atT = map2;
        this.atV = nVar;
        this.atU = map3;
    }

    public void at(String str) {
        Log.w("LOTTIE", str);
        this.atR.add(str);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.atQ.setEnabled(z);
    }

    public o getPerformanceTracker() {
        return this.atQ;
    }

    public com.airbnb.lottie.c.c.d t(long j) {
        return this.atW.get(j);
    }

    public Rect getBounds() {
        return this.atY;
    }

    public float rr() {
        return (long) ((ry() / this.aub) * 1000.0f);
    }

    public float rs() {
        return this.atZ;
    }

    public float rt() {
        return this.aua;
    }

    public float getFrameRate() {
        return this.aub;
    }

    public List<com.airbnb.lottie.c.c.d> ru() {
        return this.atX;
    }

    public List<com.airbnb.lottie.c.c.d> au(String str) {
        return this.atS.get(str);
    }

    public android.support.v4.f.n<com.airbnb.lottie.c.d> rv() {
        return this.atV;
    }

    public Map<String, com.airbnb.lottie.c.c> rw() {
        return this.atU;
    }

    public Map<String, h> rx() {
        return this.atT;
    }

    public float ry() {
        return this.aua - this.atZ;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<com.airbnb.lottie.c.c.d> it = this.atX.iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString("\t"));
        }
        return sb.toString();
    }

    @Deprecated
    public static class a {
        @Deprecated
        public static com.airbnb.lottie.a a(Context context, String str, n nVar) {
            C0040a c0040a = new C0040a(nVar);
            f.t(context, str).a(c0040a);
            return c0040a;
        }

        /* JADX INFO: renamed from: com.airbnb.lottie.e$a$a, reason: collision with other inner class name */
        private static final class C0040a implements com.airbnb.lottie.a, i<e> {
            private final n auc;
            private boolean aud;

            private C0040a(n nVar) {
                this.aud = false;
                this.auc = nVar;
            }

            @Override // com.airbnb.lottie.i
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResult(e eVar) {
                if (this.aud) {
                    return;
                }
                this.auc.onCompositionLoaded(eVar);
            }
        }
    }
}
