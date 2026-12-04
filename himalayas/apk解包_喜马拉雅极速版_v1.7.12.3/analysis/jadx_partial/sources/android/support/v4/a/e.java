package android.support.v4.a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.support.v4.f.m;
import android.util.Log;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class e extends g {
    private static final Class Hp;
    private static final Constructor Hq;
    private static final Method Hr;
    private static final Method Hs;

    e() {
    }

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, Integer.TYPE, List.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
            cls = null;
            method = null;
            method2 = null;
        }
        Hq = constructor;
        Hp = cls;
        Hr = method2;
        Hs = method;
    }

    public static boolean gy() {
        if (Hr == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return Hr != null;
    }

    private static Object gz() {
        try {
            return Hq.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    private static boolean a(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) Hr.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    private static Typeface v(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) Hp, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) Hs.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // android.support.v4.a.g, android.support.v4.a.c.a
    public Typeface a(Context context, CancellationSignal cancellationSignal, android.support.v4.d.b.C0016b[] c0016bArr, int i) throws Throwable {
        Object objGz = gz();
        m mVar = new m();
        for (android.support.v4.d.b.C0016b c0016b : c0016bArr) {
            Uri uri = c0016b.getUri();
            ByteBuffer byteBufferA = (ByteBuffer) mVar.get(uri);
            if (byteBufferA == null) {
                byteBufferA = h.a(context, cancellationSignal, uri);
                mVar.put(uri, byteBufferA);
            }
            if (!a(objGz, byteBufferA, c0016b.getTtcIndex(), c0016b.getWeight(), c0016b.isItalic())) {
                return null;
            }
        }
        return Typeface.create(v(objGz), i);
    }

    @Override // android.support.v4.a.g, android.support.v4.a.c.a
    public Typeface a(Context context, android.support.v4.content.a.a.b bVar, Resources resources, int i) {
        Object objGz = gz();
        for (android.support.v4.content.a.a.c cVar : bVar.gt()) {
            ByteBuffer byteBufferA = h.a(context, resources, cVar.gu());
            if (byteBufferA == null || !a(objGz, byteBufferA, 0, cVar.getWeight(), cVar.isItalic())) {
                return null;
            }
        }
        return v(objGz);
    }
}
