package com.ximalaya.ting.android.host.util;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import com.coloros.mcssdk.mode.Message;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.ximalaya.ting.android.xmpushservice.model.XiaomiThirdSdkModel;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    public static void i(Window window, boolean z) {
        if (window == null) {
            return;
        }
        int i = 0;
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.flags |= WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        window.setAttributes(attributes);
        if (Build.VERSION.SDK_INT >= 16) {
            i = 1284;
            if (!z) {
                i = 1798;
            }
        }
        if (Build.VERSION.SDK_INT >= 19) {
            i |= Message.MESSAGE_BASE;
        }
        window.getDecorView().setSystemUiVisibility(i);
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            attributes2.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            if (Zr() && f(window)) {
                g(window);
            } else if (Zq()) {
                e(window);
            }
        }
    }

    private static void e(Window window) {
        if (Zp()) {
            try {
                Method method = Window.class.getMethod("addExtraFlags", Integer.TYPE);
                if (!method.isAccessible()) {
                    method.setAccessible(true);
                }
                method.invoke(window, 1792);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static boolean Zp() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return "1".equals(cls.getMethod("get", String.class, String.class).invoke(cls, "ro.miui.notch", "-1"));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private static boolean Zq() {
        return !TextUtils.isEmpty(com.ximalaya.ting.android.host.util.a.l.jO("ro.miui.ui.version.name"));
    }

    public static boolean Zr() {
        String str = Build.MANUFACTURER;
        return !TextUtils.isEmpty(str) && str.contains(XiaomiThirdSdkModel.BRAND_HUAWEI);
    }

    private static boolean f(Window window) {
        try {
            try {
                Class<?> clsLoadClass = window.getContext().getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
                return ((Boolean) clsLoadClass.getMethod("hasNotchInScreen", new Class[0]).invoke(clsLoadClass, new Object[0])).booleanValue();
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    private static void g(Window window) {
        WindowManager.LayoutParams attributes;
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        try {
            Class<?> cls = Class.forName("com.huawei.android.view.LayoutParamsEx");
            cls.getMethod("addHwFlags", Integer.TYPE).invoke(cls.getConstructor(WindowManager.LayoutParams.class).newInstance(attributes), 65536);
        } catch (Exception unused) {
            Log.e("test", "other Exception");
        }
    }
}
