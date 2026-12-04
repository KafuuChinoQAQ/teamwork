package com.ximalaya.ting.android.framework.g;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.ximalaya.ting.android.framework.BaseApplication;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes.dex */
public class b extends com.ximalaya.ting.android.opensdk.util.c {
    public static int bvT = 0;
    private static boolean bvU = false;
    private static int bvV = 0;
    public static boolean bvW = false;
    private static String processName;

    public static int d(Context context, float f) {
        if (context == null) {
            double d = f;
            Double.isNaN(d);
            return (int) (d * 1.5d);
        }
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int e(Context context, float f) {
        if (context == null) {
            double d = f;
            Double.isNaN(d);
            return (int) (d * 1.5d);
        }
        return (int) ((f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    private static WindowManager cl(Context context) {
        Activity topActivity;
        WindowManager windowManager = ((context instanceof Activity) || (topActivity = BaseApplication.getTopActivity()) == null) ? null : topActivity.getWindowManager();
        return windowManager == null ? (WindowManager) context.getSystemService("window") : windowManager;
    }

    public static int cm(Context context) {
        if (context == null) {
            return 1;
        }
        if (r.w(BaseApplication.getTopActivity()) && !Kt()) {
            return r.v(BaseApplication.getTopActivity());
        }
        WindowManager windowManagerCl = cl(context);
        if (windowManagerCl == null) {
            return 1;
        }
        Point point = new Point();
        Display defaultDisplay = windowManagerCl.getDefaultDisplay();
        if (defaultDisplay == null) {
            return 1;
        }
        defaultDisplay.getSize(point);
        return point.x;
    }

    public static int cn(Context context) {
        if (context == null) {
            return 1;
        }
        if (r.cy(context)) {
            return r.u(BaseApplication.getTopActivity());
        }
        WindowManager windowManagerCl = cl(context);
        if (windowManagerCl == null) {
            return 1;
        }
        Point point = new Point();
        windowManagerCl.getDefaultDisplay().getSize(point);
        return point.y;
    }

    public static boolean Kt() {
        return "ANL-AN00".equals(Build.MODEL);
    }

    public static boolean co(Context context) {
        return Kt() && cm(context) >= 2200;
    }

    public static String cp(Context context) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(u.KH());
        stringBuffer.append("/");
        stringBuffer.append(u.KG());
        stringBuffer.append("/");
        stringBuffer.append(u.cA(context));
        return stringBuffer.toString();
    }

    public static int cq(Context context) {
        if (context == null) {
            return 0;
        }
        int i = bvT;
        if (i != 0) {
            return i;
        }
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            bvT = context.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (bvT == 0) {
            bvT = com.ximalaya.ting.android.opensdk.util.m.fr(context).getInt("status_bar_height", 0);
        } else if (!bvU) {
            bvU = true;
            com.ximalaya.ting.android.opensdk.util.m.fr(context).m("status_bar_height", bvT);
        }
        return bvT;
    }

    public static boolean cr(Context context) {
        return context != null && BaseApplication.sInstance.getAppCount() > 0;
    }

    public static String h(double d) {
        String str;
        double d2 = d / 1024.0d;
        if (d2 > 1024.0d) {
            str = new DecimalFormat("0.0").format(d2 / 1024.0d) + "MB/s";
            com.ximalaya.ting.android.xmutil.d.e("byteToMb", "1");
        } else {
            str = new DecimalFormat("0.0").format(d2) + "KB/s";
            com.ximalaya.ting.android.xmutil.d.e("byteToMb", "2");
        }
        com.ximalaya.ting.android.xmutil.d.e("byteToMb", str);
        return str;
    }

    public static void a(ViewGroup viewGroup, Context context, View[] viewArr) {
        if (viewGroup == null) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            CharSequence contentDescription = childAt.getContentDescription();
            if (!TextUtils.isEmpty(contentDescription)) {
                if (contentDescription.equals(context.getString(com.ximalaya.ting.android.framework.c.j.framework_title_bar_contentDescription)) && viewArr[0] == null) {
                    viewArr[0] = childAt;
                    if (!com.ximalaya.ting.android.framework.c.m.buu) {
                        return;
                    }
                }
                if (com.ximalaya.ting.android.framework.c.m.buu && contentDescription.equals(context.getString(com.ximalaya.ting.android.framework.c.j.framework_bang_screen_contentDescription))) {
                    viewArr[1] = childAt;
                    if (viewArr[0] != null) {
                        return;
                    }
                }
            } else if (childAt instanceof ViewGroup) {
                a((ViewGroup) childAt, context, viewArr);
            }
        }
    }

    public static synchronized boolean cs(Context context) {
        if (!bvW) {
            com.ximalaya.ting.android.opensdk.util.m mVarFr = com.ximalaya.ting.android.opensdk.util.m.fr(context);
            bvV = mVarFr.getInt("app_start_count", 0);
            mVarFr.m("app_start_count", bvV + 1);
            bvW = true;
            return bvV == 0;
        }
        return bvV == 0;
    }

    public static int ct(Context context) {
        WindowManager windowManager;
        Display defaultDisplay;
        if (context == null || (windowManager = (WindowManager) context.getApplicationContext().getSystemService("window")) == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return 0;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static int cu(Context context) {
        WindowManager windowManager;
        if (context == null || (windowManager = (WindowManager) context.getApplicationContext().getSystemService("window")) == null) {
            return 0;
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            Class.forName("android.view.Display").getMethod("getRealMetrics", DisplayMetrics.class).invoke(defaultDisplay, displayMetrics);
            return displayMetrics.heightPixels;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}
