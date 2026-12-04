package android.support.v4.widget;

import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    private static final b Ro;

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            Ro = new a();
        } else {
            Ro = new b();
        }
    }

    static class b {
        b() {
        }

        public void a(EdgeEffect edgeEffect, float f, float f2) {
            edgeEffect.onPull(f);
        }
    }

    static class a extends b {
        a() {
        }

        @Override // android.support.v4.widget.h.b
        public void a(EdgeEffect edgeEffect, float f, float f2) {
            edgeEffect.onPull(f, f2);
        }
    }

    public static void a(EdgeEffect edgeEffect, float f, float f2) {
        Ro.a(edgeEffect, f, f2);
    }
}
