package com.ximalaya.ting.android.xmloader;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class j {
    private static Collection<WeakReference<Resources>> cYD;
    private static Object cYE;
    private static AssetManager cYF;
    private static Method cYG;
    private static Method cYH;
    private static Field cYI;
    private static Field cYJ;
    private static Field cYK;
    private static Field cYL;
    private static Field cYM;
    private static Field cYN;
    private static Field cYO;

    public static void fy(Context context) throws Throwable {
        Class<?> cls;
        Class<?> cls2 = Class.forName("android.app.ActivityThread");
        cYE = f.b(context, cls2);
        try {
            cls = Class.forName("android.app.LoadedApk");
        } catch (ClassNotFoundException unused) {
            cls = Class.forName("android.app.ActivityThread$PackageInfo");
        }
        cYK = f.d(cls, "mResDir");
        cYL = f.d(cls2, "mPackages");
        if (Build.VERSION.SDK_INT < 27) {
            cYM = f.d(cls2, "mResourcePackages");
        }
        AssetManager assets = context.getAssets();
        cYG = f.b(assets, "addAssetPath", (Class<?>[]) new Class[]{String.class});
        try {
            cYO = f.c(assets, "mStringBlocks");
            cYH = f.b(assets, "ensureStringBlocks", (Class<?>[]) new Class[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
        cYF = (AssetManager) f.a(assets, new Class[0]).newInstance(new Object[0]);
        if (Build.VERSION.SDK_INT >= 19) {
            Class<?> cls3 = Class.forName("android.app.ResourcesManager");
            Object objInvoke = f.b(cls3, "getInstance", (Class<?>[]) new Class[0]).invoke(null, new Object[0]);
            try {
                cYD = ((ArrayMap) f.d(cls3, "mActiveResources").get(objInvoke)).values();
            } catch (NoSuchFieldException unused2) {
                cYD = (Collection) f.d(cls3, "mResourceReferences").get(objInvoke);
            }
        } else {
            cYD = ((HashMap) f.d(cls2, "mActiveResources").get(cYE)).values();
        }
        if (cYD == null) {
            throw new IllegalStateException("resource references is null");
        }
        Resources resources = context.getResources();
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                cYJ = f.c(resources, "mResourcesImpl");
            } catch (Throwable unused3) {
                cYI = f.c(resources, "mAssets");
            }
        } else {
            cYI = f.c(resources, "mAssets");
        }
        try {
            cYN = f.d(ApplicationInfo.class, "publicSourceDir");
        } catch (NoSuchFieldException unused4) {
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void aM(Context context, String str) throws Throwable {
        Field[] fieldArr;
        if (str == null) {
            return;
        }
        c.i("XMResourceLoader", "externalResourceFile = " + str);
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (Build.VERSION.SDK_INT < 27) {
            fieldArr = new Field[]{cYL, cYM};
        } else {
            fieldArr = new Field[]{cYL};
        }
        for (Field field : fieldArr) {
            Iterator it = ((Map) field.get(cYE)).entrySet().iterator();
            while (it.hasNext()) {
                Object obj = ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                if (obj != null) {
                    String str2 = (String) cYK.get(obj);
                    if (applicationInfo.sourceDir.equals(str2)) {
                        Log.i("XMResourceLoader", "sourcedir " + str2 + "   externalResourceFile = " + str);
                        cYK.set(obj, str);
                    }
                }
            }
        }
        if (((Integer) cYG.invoke(cYF, str)).intValue() == 0) {
            throw new IllegalStateException("Could not create new AssetManager");
        }
        Field field2 = cYO;
        if (field2 != null && cYH != null) {
            try {
                field2.set(cYF, null);
                cYH.invoke(cYF, new Object[0]);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        Iterator<WeakReference<Resources>> it2 = cYD.iterator();
        while (it2.hasNext()) {
            Resources resources = it2.next().get();
            if (resources != null) {
                try {
                    cYI.set(resources, cYF);
                } catch (Throwable unused) {
                    Object obj2 = cYJ.get(resources);
                    f.c(obj2, "mAssets").set(obj2, cYF);
                }
                f(resources);
                resources.updateConfiguration(resources.getConfiguration(), resources.getDisplayMetrics());
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                if (cYN != null) {
                    cYN.set(context.getApplicationInfo(), str);
                }
            } catch (Throwable unused2) {
            }
        }
        c.i("XMResourceLoader", "patch resource success");
    }

    private static void f(Resources resources) {
        c.w("XMResourceLoader", "try to clear typedArray cache!");
        try {
            Object obj = f.d(Resources.class, "mTypedArrayPool").get(resources);
            do {
            } while (f.b(obj, "acquire", (Class<?>[]) new Class[0]).invoke(obj, new Object[0]) != null);
        } catch (Throwable th) {
            c.e("XMResourceLoader", "clearPreloadTypedArrayIssue failed, ignore error: " + th);
        }
    }
}
