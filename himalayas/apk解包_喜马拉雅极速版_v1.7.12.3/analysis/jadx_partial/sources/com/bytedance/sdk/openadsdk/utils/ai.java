package com.bytedance.sdk.openadsdk.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Picture;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.TextView;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ExecutorService f2302a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static float f2303b = -1.0f;
    private static int c = -1;
    private static float d = -1.0f;
    private static int e = -1;
    private static int f = -1;
    private static WindowManager g;

    private static boolean a(int i) {
        return i == 0 || i == 8 || i == 4;
    }

    static {
        a(com.bytedance.sdk.openadsdk.core.n.a());
        f2302a = Executors.newSingleThreadExecutor();
    }

    private static boolean a() {
        return f2303b < 0.0f || c < 0 || d < 0.0f || e < 0 || f < 0;
    }

    public static void a(Context context) {
        Context contextA = context == null ? com.bytedance.sdk.openadsdk.core.n.a() : context;
        g = (WindowManager) com.bytedance.sdk.openadsdk.core.n.a().getSystemService("window");
        if (contextA == null) {
            return;
        }
        if (a()) {
            DisplayMetrics displayMetrics = contextA.getResources().getDisplayMetrics();
            f2303b = displayMetrics.density;
            c = displayMetrics.densityDpi;
            d = displayMetrics.scaledDensity;
            e = displayMetrics.widthPixels;
            f = displayMetrics.heightPixels;
        }
        if (context == null || context.getResources() == null || context.getResources().getConfiguration() == null) {
            return;
        }
        if (context.getResources().getConfiguration().orientation == 1) {
            int i = e;
            int i2 = f;
            if (i > i2) {
                e = i2;
                f = i;
                return;
            }
            return;
        }
        int i3 = e;
        int i4 = f;
        if (i3 < i4) {
            e = i4;
            f = i3;
        }
    }

    public static float a(Context context, float f2) {
        a(context);
        return (f2 * e(context)) + 0.5f;
    }

    public static int b(Context context, float f2) {
        a(context);
        float fE = e(context);
        if (fE <= 0.0f) {
            fE = 1.0f;
        }
        return (int) ((f2 / fE) + 0.5f);
    }

    public static int[] b(Context context) {
        if (context == null) {
            return null;
        }
        if (g == null) {
            g = (WindowManager) com.bytedance.sdk.openadsdk.core.n.a().getSystemService("window");
        }
        int[] iArr = new int[2];
        WindowManager windowManager = g;
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            int iIntValue = displayMetrics.widthPixels;
            int iIntValue2 = displayMetrics.heightPixels;
            if (Build.VERSION.SDK_INT >= 14 && Build.VERSION.SDK_INT < 17) {
                try {
                    iIntValue = ((Integer) Display.class.getMethod("getRawWidth", new Class[0]).invoke(defaultDisplay, new Object[0])).intValue();
                    iIntValue2 = ((Integer) Display.class.getMethod("getRawHeight", new Class[0]).invoke(defaultDisplay, new Object[0])).intValue();
                } catch (Exception unused) {
                }
            }
            if (Build.VERSION.SDK_INT >= 17) {
                try {
                    Point point = new Point();
                    Display.class.getMethod("getRealSize", Point.class).invoke(defaultDisplay, point);
                    iIntValue = point.x;
                    iIntValue2 = point.y;
                } catch (Exception unused2) {
                }
            }
            iArr[0] = iIntValue;
            iArr[1] = iIntValue2;
        }
        if (iArr[0] <= 0 || iArr[1] <= 0) {
            DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
            iArr[0] = displayMetrics2.widthPixels;
            iArr[1] = displayMetrics2.heightPixels;
        }
        return iArr;
    }

    public static int c(Context context) {
        a(context);
        return e;
    }

    public static int d(Context context) {
        a(context);
        return f;
    }

    public static float e(Context context) {
        a(context);
        return f2303b;
    }

    public static int f(Context context) {
        a(context);
        return c;
    }

    public static void a(View view, int i, int i2, int i3, int i4) {
        Rect rect = new Rect();
        view.getHitRect(rect);
        rect.top -= i;
        rect.bottom += i2;
        rect.left -= i3;
        rect.right += i4;
        ((View) view.getParent()).setTouchDelegate(new m(rect, view));
    }

    public static int[] a(View view) {
        if (view == null || view.getVisibility() != 0) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    public static int[] b(View view) {
        if (view != null) {
            return new int[]{view.getWidth(), view.getHeight()};
        }
        return null;
    }

    public static void a(View view, int i) {
        if (view == null || view.getVisibility() == i || !a(i)) {
            return;
        }
        view.setVisibility(i);
    }

    public static boolean c(View view) {
        return view != null && view.getVisibility() == 0;
    }

    public static void a(TextView textView, CharSequence charSequence) {
        if (textView == null || TextUtils.isEmpty(charSequence)) {
            return;
        }
        textView.setText(charSequence);
    }

    public static void b(View view, int i, int i2, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        a(view, (ViewGroup.MarginLayoutParams) layoutParams, i, i2, i3, i4);
    }

    private static void a(View view, ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, int i3, int i4) {
        if (view == null || marginLayoutParams == null) {
            return;
        }
        if (marginLayoutParams.leftMargin == i && marginLayoutParams.topMargin == i2 && marginLayoutParams.rightMargin == i3 && marginLayoutParams.bottomMargin == i4) {
            return;
        }
        if (i != -3) {
            marginLayoutParams.leftMargin = i;
        }
        if (i2 != -3) {
            marginLayoutParams.topMargin = i2;
        }
        if (i3 != -3) {
            marginLayoutParams.rightMargin = i3;
        }
        if (i4 != -3) {
            marginLayoutParams.bottomMargin = i4;
        }
        view.setLayoutParams(marginLayoutParams);
    }

    public static Bitmap b(View view, int i) {
        if (view == null) {
            return null;
        }
        view.destroyDrawingCache();
        view.setDrawingCacheEnabled(true);
        view.buildDrawingCache();
        Bitmap drawingCache = view.getDrawingCache();
        if (i > 0 && drawingCache != null) {
            if (drawingCache.getRowBytes() * drawingCache.getHeight() >= i) {
                try {
                    drawingCache = f.a(drawingCache, 720, 0);
                } catch (Throwable unused) {
                }
            }
            try {
                if (drawingCache.getRowBytes() * drawingCache.getHeight() >= i) {
                    drawingCache = f.a(drawingCache, i);
                }
            } catch (Throwable unused2) {
            }
            if (drawingCache != null && t.c()) {
                t.a("size: " + (drawingCache.getRowBytes() * drawingCache.getHeight()));
            }
        }
        return drawingCache;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap b(WebView webView) {
        Bitmap bitmapCreateBitmap = null;
        try {
            Picture pictureCapturePicture = webView.capturePicture();
            bitmapCreateBitmap = Bitmap.createBitmap(pictureCapturePicture.getWidth(), pictureCapturePicture.getHeight(), Bitmap.Config.ARGB_8888);
            pictureCapturePicture.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            th.printStackTrace();
            return bitmapCreateBitmap;
        }
    }

    public static void d(final View view) {
        if (view == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.utils.ai.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                ai.a(view, 8);
                ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f).setDuration(0L).start();
            }
        });
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.start();
    }

    public static void e(View view) {
        if (view == null) {
            return;
        }
        a(view, 0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.utils.ai.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationEnd(animator);
            }
        });
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
    }

    public static int c(Context context, float f2) {
        return (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int g(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.n.a();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealMetrics(displayMetrics);
        } else {
            defaultDisplay.getMetrics(displayMetrics);
        }
        return displayMetrics.heightPixels;
    }

    public static int h(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.n.a();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealMetrics(displayMetrics);
        } else {
            defaultDisplay.getMetrics(displayMetrics);
        }
        return displayMetrics.widthPixels;
    }

    public static float i(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.n.a();
        }
        int identifier = context.getApplicationContext().getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getApplicationContext().getResources().getDimensionPixelSize(identifier);
        }
        return 0.0f;
    }

    public static void a(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT > 11 && Build.VERSION.SDK_INT < 19) {
                activity.getWindow().getDecorView().setSystemUiVisibility(8);
            } else if (Build.VERSION.SDK_INT >= 19) {
                activity.getWindow().getDecorView().setSystemUiVisibility(3842);
                activity.getWindow().addFlags(134217728);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static boolean b(Activity activity) {
        return a("ro.miui.notch", activity) == 1 || j(activity) || l(activity) || k(activity) || c(activity);
    }

    public static boolean c(Activity activity) {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        try {
            Class<?> cls = Class.forName("android.view.WindowInsets");
            return cls.getMethod("getDisplayCutout", new Class[0]).invoke(cls, new Object[0]) != null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static int a(String str, Activity activity) {
        if (!ac.e()) {
            return 0;
        }
        try {
            Class<?> clsLoadClass = activity.getClassLoader().loadClass("android.os.SystemProperties");
            return ((Integer) clsLoadClass.getMethod("getInt", String.class, Integer.TYPE).invoke(clsLoadClass, new String(str), new Integer(0))).intValue();
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            return 0;
        } catch (IllegalAccessException e3) {
            e3.printStackTrace();
            return 0;
        } catch (IllegalArgumentException e4) {
            e4.printStackTrace();
            return 0;
        } catch (NoSuchMethodException e5) {
            e5.printStackTrace();
            return 0;
        } catch (InvocationTargetException e6) {
            e6.printStackTrace();
            return 0;
        }
    }

    public static boolean j(Context context) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) clsLoadClass.getMethod("hasNotchInScreen", new Class[0]).invoke(clsLoadClass, new Object[0])).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean k(Context context) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("android.util.FtFeature");
            return ((Boolean) clsLoadClass.getMethod("isFeatureSupport", Integer.TYPE).invoke(clsLoadClass, 32)).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean l(Context context) {
        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    public static void a(final Context context, final com.bytedance.sdk.openadsdk.core.e.k kVar, final String str, final WebView webView) {
        if (webView == null || kVar == null || kVar.w() != null) {
            return;
        }
        webView.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.ai.3
            @Override // java.lang.Runnable
            public void run() {
                final Bitmap bitmapB = ai.b(webView, 0);
                if (bitmapB == null) {
                    bitmapB = ai.b(webView);
                }
                ai.f2302a.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.ai.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ai.b(context, kVar, str, bitmapB);
                    }
                });
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, Bitmap bitmap) {
        Bitmap bitmapA;
        t.b("checkWebViewIsTransparent", "checkWebViewIsTransparent start .....bitmap=" + bitmap + ",materialMeta=" + kVar);
        if (bitmap == null || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0 || (bitmapA = f.a(bitmap, bitmap.getWidth() / 6, bitmap.getHeight() / 6)) == null || bitmapA.isRecycled()) {
            return;
        }
        int width = bitmapA.getWidth();
        int height = bitmapA.getHeight();
        double d2 = width * height;
        Double.isNaN(d2);
        long j = (long) (0.05d * d2);
        Double.isNaN(d2);
        long j2 = (long) (d2 * 0.5d);
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < height) {
            int i4 = i3;
            int i5 = i2;
            for (int i6 = 0; i6 < width; i6++) {
                int pixel = bitmapA.getPixel(i6, i);
                int iRed = Color.red(pixel);
                int iGreen = Color.green(pixel);
                int iBlue = Color.blue(pixel);
                int iAlpha = Color.alpha(pixel);
                if (iRed != 0 || iGreen != 0 || iBlue != 0) {
                    i5++;
                }
                if (iRed == 0 && iGreen == 0 && iBlue == 0 && iAlpha == 0) {
                    i4++;
                }
                if (i5 > j && i4 != i5) {
                    t.b("checkWebViewIsTransparent", "wwww-TAG=" + str + ",checkWebViewIsTransparent....不满足透明不上报");
                    return;
                }
                if (i4 >= j2) {
                    t.b("checkWebViewIsTransparent", "TAG=" + str + ",checkWebViewIsTransparent....满足透明上报..");
                    com.bytedance.sdk.openadsdk.c.d.b(context, kVar, str, (Map<String, Object>) null);
                    return;
                }
            }
            i++;
            i2 = i5;
            i3 = i4;
        }
    }

    public static void a(View view, View.OnClickListener onClickListener, String str) {
        if (view == null) {
            t.e("OnclickListener ", str + " is null , can not set OnClickListener !!!");
            return;
        }
        view.setOnClickListener(onClickListener);
    }

    public static void a(View view, View.OnTouchListener onTouchListener, String str) {
        if (view == null) {
            t.e("OnTouchListener ", str + " is null , can not set OnTouchListener !!!");
            return;
        }
        view.setOnTouchListener(onTouchListener);
    }
}
