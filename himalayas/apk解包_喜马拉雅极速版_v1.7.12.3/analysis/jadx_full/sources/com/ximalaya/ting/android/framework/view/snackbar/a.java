package com.ximalaya.ting.android.framework.view.snackbar;

import android.app.Activity;
import android.graphics.Point;
import android.os.Build;
import android.view.Display;

/* JADX INFO: loaded from: classes2.dex */
class a {
    private static final AbstractC0194a bBe;

    /* JADX INFO: renamed from: com.ximalaya.ting.android.framework.view.snackbar.a$a, reason: collision with other inner class name */
    static abstract class AbstractC0194a {
        abstract void a(Display display, Point point);

        abstract void b(Display display, Point point);

        AbstractC0194a() {
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 17) {
            bBe = new c();
        } else if (Build.VERSION.SDK_INT >= 13) {
            bBe = new b();
        } else {
            bBe = new d();
        }
    }

    public static void a(Display display, Point point) {
        bBe.a(display, point);
    }

    public static void b(Display display, Point point) {
        bBe.b(display, point);
    }

    public static int a(Activity activity, Float f) {
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        b(defaultDisplay, point);
        return (int) (point.x * f.floatValue());
    }
}
