package com.ximalaya.ting.android.framework.c;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.tencent.smtt.sdk.WebView;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    public static boolean but = false;
    public static boolean buu = false;
    private static boolean buv = false;
    private static boolean buw = false;
    private static WeakReference<Window> bux = null;
    private static boolean buy = false;
    private static boolean buz = false;

    public static void a(Window window) {
        if (but) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            but = true;
        } else if (Build.VERSION.SDK_INT >= 21) {
            if (c(window) || b(window)) {
                but = true;
            }
        } else {
            but = false;
        }
        buu = cc(window.getContext());
    }

    private static boolean cc(Context context) {
        if (context == null || !"oppo".equals(Build.MANUFACTURER.toLowerCase())) {
            return false;
        }
        return cd(context);
    }

    private static boolean cd(Context context) {
        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    static boolean b(Window window) {
        if (!"Xiaomi".equals(Build.MANUFACTURER)) {
            return false;
        }
        Class<?> cls = window.getClass();
        try {
            Class.forName("android.view.MiuiWindowManager$LayoutParams").getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE");
            cls.getMethod("setExtraFlags", Integer.TYPE, Integer.TYPE);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    static boolean c(Window window) {
        try {
            WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
            WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void p(Activity activity) {
        if (but) {
            if (Build.VERSION.SDK_INT >= 21) {
                Window window = activity.getWindow();
                window.clearFlags(67108864);
                window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 1280);
                window.addFlags(Integer.MIN_VALUE);
                window.setStatusBarColor(0);
                return;
            }
            if (Build.VERSION.SDK_INT >= 19) {
                activity.getWindow().setFlags(67108864, 67108864);
            }
        }
    }

    public static void b(Window window, boolean z) {
        View decorView;
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility | 4 : systemUiVisibility & (-5));
    }

    public static void c(Window window, boolean z) {
        WeakReference<Window> weakReference;
        if (window == null) {
            return;
        }
        if (buv) {
            z = true;
        }
        if (buy && buw == z && (weakReference = bux) != null && weakReference.get() != null && bux.get() == window) {
            return;
        }
        buy = true;
        buw = z;
        bux = new WeakReference<>(window);
        if (but) {
            if (Build.VERSION.SDK_INT >= 23) {
                f(window, z);
                if (c.Jp()) {
                    d(window, z);
                }
                if (c.Jo()) {
                    e(window, z);
                    return;
                }
                return;
            }
            if (d(window, z)) {
                return;
            }
            e(window, z);
        }
    }

    public static void a(final Window window, final boolean z, final BaseFragment baseFragment) {
        View view;
        if (baseFragment == null || !baseFragment.IX() || baseFragment.isHidden() || (view = baseFragment.getView()) == null) {
            return;
        }
        view.postDelayed(new Runnable() { // from class: com.ximalaya.ting.android.framework.c.m.1
            @Override // java.lang.Runnable
            public void run() {
                if ((baseFragment.getClass().getName().contains("MySpaceFragment") || baseFragment.getClass().getName().contains("PlayFragment") || baseFragment.getClass().getName().contains("AnchorSpaceFragment") || baseFragment.getClass().getName().contains("FindingFragment") || baseFragment.getClass().getName().contains("LiveAudioPlayFragment") || baseFragment.getClass().getName().contains("LiveScrollPlayFragment2") || baseFragment.getClass().getName().contains("LiveAudioHostFragment") || baseFragment.getClass().getName().contains("LiveHostFinishFragment")) && baseFragment.bsd) {
                    return;
                }
                m.c(window, z);
            }
        }, 500L);
    }

    private static boolean d(Window window, boolean z) {
        if (window == null) {
            return false;
        }
        Class<?> cls = window.getClass();
        try {
            Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            int i = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
            Method method = cls.getMethod("setExtraFlags", Integer.TYPE, Integer.TYPE);
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(z ? i : 0);
            objArr[1] = Integer.valueOf(i);
            method.invoke(window, objArr);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean e(Window window, boolean z) {
        try {
            com.ximalaya.ting.android.framework.c.a.a.g(window, z);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    private static void f(Window window, boolean z) {
        if (Build.VERSION.SDK_INT < 21) {
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        int i = systemUiVisibility & 8192;
        if (i == 8192 && z) {
            return;
        }
        if (i != 0 || z) {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            decorView.setSystemUiVisibility(z ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
            View viewFindViewById = window.findViewById(R.id.content);
            if (viewFindViewById != null) {
                viewFindViewById.setForeground(null);
            }
            if (buz) {
                return;
            }
            try {
                Method method = window.getClass().getMethod("setStatusBarIconColor", Integer.TYPE);
                Object[] objArr = new Object[1];
                if (z) {
                    objArr[0] = Integer.valueOf(WebView.NIGHT_MODE_COLOR);
                } else {
                    objArr[0] = -1;
                }
                method.invoke(window, objArr);
            } catch (Exception e) {
                e.printStackTrace();
                buz = true;
            }
        }
    }
}
