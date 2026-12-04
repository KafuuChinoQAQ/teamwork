package android.support.v4.a;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f extends d {
    private static final Class Hp;
    private static final Constructor Hq;
    private static final Method Hs;
    private static final Method Ht;
    private static final Method Hu;
    private static final Method Hv;
    private static final Method Hw;

    static {
        Class<?> cls;
        Method declaredMethod;
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(new Class[0]);
            method = cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, Integer.TYPE, Boolean.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, FontVariationAxis[].class);
            method2 = cls.getMethod("addFontFromBuffer", ByteBuffer.class, Integer.TYPE, FontVariationAxis[].class, Integer.TYPE, Integer.TYPE);
            method3 = cls.getMethod("freeze", new Class[0]);
            method4 = cls.getMethod("abortCreation", new Class[0]);
            declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), Integer.TYPE, Integer.TYPE);
            declaredMethod.setAccessible(true);
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e.getClass().getName(), e);
            cls = null;
            declaredMethod = null;
            method = null;
            method2 = null;
            method3 = null;
            method4 = null;
        }
        Hq = constructor;
        Hp = cls;
        Ht = method;
        Hu = method2;
        Hv = method3;
        Hw = method4;
        Hs = declaredMethod;
    }

    private static boolean gA() {
        if (Ht == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return Ht != null;
    }

    private static Object gz() {
        try {
            return Hq.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    private static boolean a(Context context, Object obj, String str, int i, int i2, int i3) {
        try {
            return ((Boolean) Ht.invoke(obj, context.getAssets(), str, 0, false, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    private static boolean a(Object obj, ByteBuffer byteBuffer, int i, int i2, int i3) {
        try {
            return ((Boolean) Hu.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    private static Typeface v(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) Hp, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) Hs.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    private static boolean w(Object obj) {
        try {
            return ((Boolean) Hv.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    private static void x(Object obj) {
        try {
            Hw.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // android.support.v4.a.g, android.support.v4.a.c.a
    public Typeface a(Context context, android.support.v4.content.a.a.b bVar, Resources resources, int i) {
        if (!gA()) {
            return super.a(context, bVar, resources, i);
        }
        Object objGz = gz();
        for (android.support.v4.content.a.a.c cVar : bVar.gt()) {
            if (!a(context, objGz, cVar.getFileName(), 0, cVar.getWeight(), cVar.isItalic() ? 1 : 0)) {
                x(objGz);
                return null;
            }
        }
        if (w(objGz)) {
            return v(objGz);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x005a A[Catch: IOException -> 0x005e, TRY_ENTER, TryCatch #3 {IOException -> 0x005e, blocks: (B:8:0x0014, B:11:0x0022, B:15:0x0045, B:25:0x0056, B:27:0x005a, B:28:0x005d), top: B:52:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:? A[Catch: IOException -> 0x005e, SYNTHETIC, TRY_LEAVE, TryCatch #3 {IOException -> 0x005e, blocks: (B:8:0x0014, B:11:0x0022, B:15:0x0045, B:25:0x0056, B:27:0x005a, B:28:0x005d), top: B:52:0x0014 }] */
    @Override // android.support.v4.a.d, android.support.v4.a.g, android.support.v4.a.c.a
    public Typeface a(Context context, CancellationSignal cancellationSignal, android.support.v4.d.b.C0016b[] c0016bArr, int i) throws Throwable {
        Throwable th;
        if (c0016bArr.length < 1) {
            return null;
        }
        if (!gA()) {
            android.support.v4.d.b.C0016b c0016bA = a(c0016bArr, i);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(c0016bA.getUri(), "r", cancellationSignal);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(c0016bA.getWeight()).setItalic(c0016bA.isItalic()).build();
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return typefaceBuild;
                } catch (Throwable th2) {
                    th = th2;
                    th = null;
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        throw th;
                    }
                    if (th == null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        throw th;
                    }
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th;
                }
            } catch (IOException unused) {
                return null;
            }
        }
        Map<Uri, ByteBuffer> mapA = android.support.v4.d.b.a(context, c0016bArr, cancellationSignal);
        Object objGz = gz();
        boolean z = false;
        for (android.support.v4.d.b.C0016b c0016b : c0016bArr) {
            ByteBuffer byteBuffer = mapA.get(c0016b.getUri());
            if (byteBuffer != null) {
                if (!a(objGz, byteBuffer, c0016b.getTtcIndex(), c0016b.getWeight(), c0016b.isItalic() ? 1 : 0)) {
                    x(objGz);
                    return null;
                }
                z = true;
            }
        }
        if (!z) {
            x(objGz);
            return null;
        }
        if (w(objGz)) {
            return Typeface.create(v(objGz), i);
        }
        return null;
    }

    @Override // android.support.v4.a.g, android.support.v4.a.c.a
    public Typeface a(Context context, Resources resources, int i, String str, int i2) {
        if (!gA()) {
            return super.a(context, resources, i, str, i2);
        }
        Object objGz = gz();
        if (!a(context, objGz, str, 0, -1, -1)) {
            x(objGz);
            return null;
        }
        if (w(objGz)) {
            return v(objGz);
        }
        return null;
    }
}
