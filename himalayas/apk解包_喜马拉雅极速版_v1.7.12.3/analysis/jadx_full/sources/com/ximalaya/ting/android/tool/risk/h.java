package com.ximalaya.ting.android.tool.risk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    public static int cm(Context context) {
        WindowManager windowManagerCl;
        if (context == null || (windowManagerCl = cl(context)) == null) {
            return 1;
        }
        Point point = new Point();
        windowManagerCl.getDefaultDisplay().getSize(point);
        return point.x;
    }

    public static int cn(Context context) {
        WindowManager windowManagerCl;
        if (context == null || (windowManagerCl = cl(context)) == null) {
            return 1;
        }
        Point point = new Point();
        windowManagerCl.getDefaultDisplay().getSize(point);
        return point.y;
    }

    private static WindowManager cl(Context context) {
        Activity activity;
        WindowManager windowManager = (!(context instanceof Activity) || (activity = (Activity) context) == null) ? null : activity.getWindowManager();
        return windowManager == null ? (WindowManager) context.getSystemService("window") : windowManager;
    }

    public static int d(Context context, float f) {
        if (context == null) {
            double d = f;
            Double.isNaN(d);
            return (int) (d * 1.5d);
        }
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
