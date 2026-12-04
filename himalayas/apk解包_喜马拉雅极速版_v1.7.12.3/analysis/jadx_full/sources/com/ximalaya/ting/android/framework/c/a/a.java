package com.ximalaya.ting.android.framework.c.a;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static int SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
    private static Method buR;
    private static Method buS;
    private static Field buT;

    static {
        try {
            buR = Activity.class.getMethod("setStatusBarDarkIcon", Integer.TYPE);
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
        try {
            buS = Activity.class.getMethod("setStatusBarDarkIcon", Boolean.TYPE);
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
        }
        try {
            buT = WindowManager.LayoutParams.class.getField("statusBarColor");
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
        }
        try {
            SYSTEM_UI_FLAG_LIGHT_STATUS_BAR = View.class.getField("SYSTEM_UI_FLAG_LIGHT_STATUS_BAR").getInt(null);
        } catch (IllegalAccessException e4) {
            e4.printStackTrace();
        } catch (NoSuchFieldException e5) {
            e5.printStackTrace();
        }
    }

    private static boolean a(WindowManager.LayoutParams layoutParams, String str, boolean z) throws Throwable {
        Field declaredField = layoutParams.getClass().getDeclaredField(str);
        declaredField.setAccessible(true);
        int i = declaredField.getInt(layoutParams);
        Field declaredField2 = layoutParams.getClass().getDeclaredField("meizuFlags");
        declaredField2.setAccessible(true);
        int i2 = declaredField2.getInt(layoutParams);
        int i3 = z ? i | i2 : (i ^ (-1)) & i2;
        if (i2 == i3) {
            return false;
        }
        declaredField2.setInt(layoutParams, i3);
        return true;
    }

    private static void l(View view, boolean z) {
        int i;
        int systemUiVisibility = view.getSystemUiVisibility();
        if (z) {
            i = SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | systemUiVisibility;
        } else {
            i = (SYSTEM_UI_FLAG_LIGHT_STATUS_BAR ^ (-1)) & systemUiVisibility;
        }
        if (i != systemUiVisibility) {
            view.setSystemUiVisibility(i);
        }
    }

    private static void a(Window window, int i) throws Throwable {
        WindowManager.LayoutParams attributes = window.getAttributes();
        Field field = buT;
        if (field != null) {
            try {
                if (field.getInt(attributes) != i) {
                    buT.set(attributes, Integer.valueOf(i));
                    window.setAttributes(attributes);
                }
            } catch (IllegalAccessException e) {
                throw e;
            }
        }
    }

    public static void g(Window window, boolean z) throws Throwable {
        if (Build.VERSION.SDK_INT < 23) {
            a(window.getAttributes(), "MEIZU_FLAG_DARK_STATUS_BAR_ICON", z);
            return;
        }
        View decorView = window.getDecorView();
        if (decorView != null) {
            l(decorView, z);
            a(window, 0);
        }
    }
}
