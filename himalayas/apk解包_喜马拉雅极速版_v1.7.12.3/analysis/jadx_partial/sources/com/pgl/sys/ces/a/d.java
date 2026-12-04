package com.pgl.sys.ces.a;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f2959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f2960b;
    public static int c;
    private static int d;
    private static int e;
    private static int f;

    public static String a(Context context) {
        try {
            b(context);
            c(context);
            d(context);
        } catch (Throwable unused) {
        }
        return "" + c + "[<!>]" + f2959a + "*" + f2960b + "[<!>]";
    }

    private static void b(Context context) {
        int height;
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            if (Build.VERSION.SDK_INT < 17) {
                if (Build.VERSION.SDK_INT >= 13) {
                    defaultDisplay.getSize(point);
                    f2959a = point.x;
                } else {
                    f2959a = defaultDisplay.getWidth();
                    height = defaultDisplay.getHeight();
                }
                f2960b = height;
            }
            defaultDisplay.getRealSize(point);
            f2959a = point.x;
            height = point.y;
            f2960b = height;
        } catch (Throwable unused) {
        }
    }

    private static void c(Context context) {
        if (context == null) {
            return;
        }
        try {
            new DisplayMetrics();
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            d = (int) displayMetrics.density;
            c = displayMetrics.densityDpi;
        } catch (Throwable unused) {
        }
    }

    private static void d(Context context) {
        try {
            new DisplayMetrics();
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            e = (int) displayMetrics.xdpi;
            f = (int) displayMetrics.ydpi;
        } catch (Throwable unused) {
        }
    }
}
