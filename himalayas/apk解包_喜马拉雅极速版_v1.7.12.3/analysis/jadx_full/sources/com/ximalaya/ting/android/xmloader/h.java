package com.ximalaya.ting.android.xmloader;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Build;
import android.util.Log;
import dalvik.system.DexFile;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class h {
    private static int cYB;

    @SuppressLint({"NewApi"})
    public static void a(Application application, PathClassLoader pathClassLoader, File file, List<File> list) throws Throwable {
        com.ximalaya.ting.android.xmloader.c.i("Tinker.ClassLoaderAdder", "installDexes dexOptDir: " + file.getAbsolutePath() + ", dex size:" + list.size());
        if (list.isEmpty()) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            pathClassLoader = com.ximalaya.ting.android.xmloader.a.a(pathClassLoader, application);
        }
        if (Build.VERSION.SDK_INT < 23) {
            if (Build.VERSION.SDK_INT < 19) {
                if (Build.VERSION.SDK_INT >= 14) {
                    a.a(pathClassLoader, list, file);
                } else {
                    d.a(pathClassLoader, list, file);
                }
            } else {
                b.a(pathClassLoader, list, file);
            }
        } else {
            c.a(pathClassLoader, list, file);
        }
        cYB = list.size();
        Log.i("Tinker.ClassLoaderAdder", "after loaded classloader: " + pathClassLoader + ", dex size:" + cYB);
    }

    private static final class c {
        /* JADX INFO: Access modifiers changed from: private */
        public static void a(ClassLoader classLoader, List<File> list, File file) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, IOException, IllegalArgumentException, InvocationTargetException {
            Object obj = f.c(classLoader, "pathList").get(classLoader);
            ArrayList arrayList = new ArrayList();
            f.c(obj, "dexElements", c(obj, new ArrayList(list), file, arrayList));
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    IOException iOException = (IOException) it.next();
                    Log.w("Tinker.ClassLoaderAdder", "Exception in makePathElement", iOException);
                    throw iOException;
                }
            }
        }

        private static Object[] c(Object obj, ArrayList<File> arrayList, File file, ArrayList<IOException> arrayList2) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
            Method methodB;
            try {
                methodB = f.b(obj, "makePathElements", (Class<?>[]) new Class[]{List.class, File.class, List.class});
            } catch (NoSuchMethodException unused) {
                com.ximalaya.ting.android.xmloader.c.e("Tinker.ClassLoaderAdder", "NoSuchMethodException: makePathElements(List,File,List) failure");
                try {
                    methodB = f.b(obj, "makePathElements", (Class<?>[]) new Class[]{ArrayList.class, File.class, ArrayList.class});
                } catch (NoSuchMethodException unused2) {
                    com.ximalaya.ting.android.xmloader.c.e("Tinker.ClassLoaderAdder", "NoSuchMethodException: makeDexElements(ArrayList,File,ArrayList) failure");
                    try {
                        com.ximalaya.ting.android.xmloader.c.e("Tinker.ClassLoaderAdder", "NoSuchMethodException: try use v19 instead");
                        return b.a(obj, arrayList, file, arrayList2);
                    } catch (NoSuchMethodException e) {
                        com.ximalaya.ting.android.xmloader.c.e("Tinker.ClassLoaderAdder", "NoSuchMethodException: makeDexElements(List,File,List) failure");
                        throw e;
                    }
                }
            }
            return (Object[]) methodB.invoke(obj, arrayList, file, arrayList2);
        }
    }

    private static final class b {
        /* JADX INFO: Access modifiers changed from: private */
        public static void a(ClassLoader classLoader, List<File> list, File file) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, IOException, IllegalArgumentException, InvocationTargetException {
            Object obj = f.c(classLoader, "pathList").get(classLoader);
            ArrayList arrayList = new ArrayList();
            f.c(obj, "dexElements", a(obj, new ArrayList(list), file, arrayList));
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    IOException iOException = (IOException) it.next();
                    Log.w("Tinker.ClassLoaderAdder", "Exception in makeDexElement", iOException);
                    throw iOException;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Object[] a(Object obj, ArrayList<File> arrayList, File file, ArrayList<IOException> arrayList2) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
            Method methodB;
            try {
                methodB = f.b(obj, "makeDexElements", (Class<?>[]) new Class[]{ArrayList.class, File.class, ArrayList.class});
            } catch (NoSuchMethodException unused) {
                com.ximalaya.ting.android.xmloader.c.e("Tinker.ClassLoaderAdder", "NoSuchMethodException: makeDexElements(ArrayList,File,ArrayList) failure");
                try {
                    methodB = f.b(obj, "makeDexElements", (Class<?>[]) new Class[]{List.class, File.class, List.class});
                } catch (NoSuchMethodException e) {
                    com.ximalaya.ting.android.xmloader.c.e("Tinker.ClassLoaderAdder", "NoSuchMethodException: makeDexElements(List,File,List) failure");
                    throw e;
                }
            }
            return (Object[]) methodB.invoke(obj, arrayList, file, arrayList2);
        }
    }

    private static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static void a(ClassLoader classLoader, List<File> list, File file) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, IllegalArgumentException, InvocationTargetException {
            Object obj = f.c(classLoader, "pathList").get(classLoader);
            f.c(obj, "dexElements", a(obj, (ArrayList<File>) new ArrayList(list), file));
        }

        private static Object[] a(Object obj, ArrayList<File> arrayList, File file) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
            return (Object[]) f.b(obj, "makeDexElements", (Class<?>[]) new Class[]{ArrayList.class, File.class}).invoke(obj, arrayList, file);
        }
    }

    private static final class d {
        /* JADX INFO: Access modifiers changed from: private */
        public static void a(ClassLoader classLoader, List<File> list, File file) throws IllegalAccessException, NoSuchFieldException, IOException, IllegalArgumentException {
            int size = list.size();
            Field fieldC = f.c(classLoader, "path");
            StringBuilder sb = new StringBuilder((String) fieldC.get(classLoader));
            String[] strArr = new String[size];
            File[] fileArr = new File[size];
            ZipFile[] zipFileArr = new ZipFile[size];
            DexFile[] dexFileArr = new DexFile[size];
            ListIterator<File> listIterator = list.listIterator();
            while (listIterator.hasNext()) {
                File next = listIterator.next();
                String absolutePath = next.getAbsolutePath();
                sb.append(':');
                sb.append(absolutePath);
                int iPreviousIndex = listIterator.previousIndex();
                strArr[iPreviousIndex] = absolutePath;
                fileArr[iPreviousIndex] = next;
                zipFileArr[iPreviousIndex] = new ZipFile(next);
                dexFileArr[iPreviousIndex] = DexFile.loadDex(absolutePath, e.f(next, file), 0);
            }
            fieldC.set(classLoader, sb.toString());
            f.c(classLoader, "mPaths", strArr);
            f.c(classLoader, "mFiles", fileArr);
            f.c(classLoader, "mZips", zipFileArr);
            try {
                f.c(classLoader, "mDexs", dexFileArr);
            } catch (Exception unused) {
            }
        }
    }
}
