package com.ximalaya.ting.android.xmloader;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexFile;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(14)
class a extends PathClassLoader {
    private static Object cYx = null;
    private static String packageName = "";
    private String bZV;
    private final ClassLoader cYy;

    private a(String str, ClassLoader classLoader, Application application) {
        super(str, classLoader.getParent());
        this.cYy = classLoader;
        String name = application.getClass().getName();
        if (name != null && !name.equals("android.app.Application")) {
            this.bZV = name;
        }
        packageName = application.getPackageName();
    }

    private static Object a(Object obj, ClassLoader classLoader, boolean z) throws Exception {
        Constructor<?> constructorA = f.a(obj, ClassLoader.class, String.class, String.class, File.class);
        if (z) {
            return constructorA.newInstance(classLoader, "", null, null);
        }
        Object[] objArr = (Object[]) f.c(obj, "dexElements").get(obj);
        List<File> list = (List) f.c(obj, "nativeLibraryDirectories").get(obj);
        StringBuilder sb = new StringBuilder();
        Field fieldD = f.d(objArr.getClass().getComponentType(), "dexFile");
        boolean z2 = true;
        for (Object obj2 : objArr) {
            DexFile dexFile = (DexFile) fieldD.get(obj2);
            if (dexFile != null) {
                if (z2) {
                    z2 = false;
                } else {
                    sb.append(File.pathSeparator);
                }
                sb.append(dexFile.getName());
            }
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        boolean z3 = true;
        for (File file : list) {
            if (file != null) {
                if (z3) {
                    z3 = false;
                } else {
                    sb2.append(File.pathSeparator);
                }
                sb2.append(file.getAbsolutePath());
            }
        }
        return constructorA.newInstance(classLoader, string, sb2.toString(), null);
    }

    private static a a(BaseDexClassLoader baseDexClassLoader, Application application) throws Exception {
        a aVar = new a("", baseDexClassLoader, application);
        Field fieldC = f.c(baseDexClassLoader, "pathList");
        Object obj = fieldC.get(baseDexClassLoader);
        fieldC.set(aVar, a(obj, aVar, false));
        f.c(obj, "definingContext").set(obj, aVar);
        cYx = obj;
        return aVar;
    }

    private static void a(Application application, ClassLoader classLoader) throws Exception {
        Context context = (Context) f.c(application, "mBase").get(application);
        try {
            f.c(context, "mClassLoader").set(context, classLoader);
        } catch (Throwable unused) {
        }
        Object obj = f.c(context, "mPackageInfo").get(context);
        f.c(obj, "mClassLoader").set(obj, classLoader);
        if (Build.VERSION.SDK_INT < 27) {
            Resources resources = application.getResources();
            f.c(resources, "mClassLoader").set(resources, classLoader);
            Object obj2 = f.c(resources, "mDrawableInflater").get(resources);
            if (obj2 != null) {
                f.c(obj2, "mClassLoader").set(obj2, classLoader);
            }
        }
        Thread.currentThread().setContextClassLoader(classLoader);
    }

    public static a a(PathClassLoader pathClassLoader, Application application) throws Exception {
        a aVarA = a((BaseDexClassLoader) pathClassLoader, application);
        a(application, aVarA);
        return aVarA;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public Class<?> findClass(String str) throws ClassNotFoundException {
        String str2;
        if ((str != null && str.startsWith("com.ximalaya.ting.android.xmloader.")) || ((str2 = this.bZV) != null && str2.equals(str))) {
            return this.cYy.loadClass(str);
        }
        if (str != null && (str.startsWith("org.apache.commons.codec.") || str.startsWith("org.apache.commons.logging.") || str.startsWith("org.apache.http."))) {
            return this.cYy.loadClass(str);
        }
        try {
            return super.findClass(str);
        } catch (ClassNotFoundException unused) {
            return this.cYy.loadClass(str);
        }
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public String findLibrary(String str) {
        return super.findLibrary(str);
    }
}
