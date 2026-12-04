package org.a.b.b;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Hashtable;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    static Hashtable dSY = new Hashtable();
    private static Object[] dSZ;
    static Class dTa;
    int count = 0;
    Class dSW;
    ClassLoader dSX;
    String filename;

    static {
        dSY.put("void", Void.TYPE);
        dSY.put("boolean", Boolean.TYPE);
        dSY.put("byte", Byte.TYPE);
        dSY.put("char", Character.TYPE);
        dSY.put("short", Short.TYPE);
        dSY.put("int", Integer.TYPE);
        dSY.put("long", Long.TYPE);
        dSY.put("float", Float.TYPE);
        dSY.put("double", Double.TYPE);
        dSZ = new Object[0];
    }

    static Class a(String str, ClassLoader classLoader) {
        if (str.equals("*")) {
            return null;
        }
        Class cls = (Class) dSY.get(str);
        if (cls != null) {
            return cls;
        }
        try {
            if (classLoader == null) {
                return Class.forName(str);
            }
            return Class.forName(str, false, classLoader);
        } catch (ClassNotFoundException unused) {
            Class cls2 = dTa;
            if (cls2 != null) {
                return cls2;
            }
            Class clsClass$ = class$("java.lang.ClassNotFoundException");
            dTa = clsClass$;
            return clsClass$;
        }
    }

    static Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public b(String str, Class cls) {
        this.filename = str;
        this.dSW = cls;
        this.dSX = cls.getClassLoader();
    }

    public org.a.a.a.InterfaceC0333a a(String str, org.a.a.d dVar, int i) {
        int i2 = this.count;
        this.count = i2 + 1;
        return new c.a(i2, str, dVar, cP(i, -1));
    }

    public static org.a.a.a a(org.a.a.a.InterfaceC0333a interfaceC0333a, Object obj, Object obj2) {
        return new c(interfaceC0333a, obj, obj2, dSZ);
    }

    public static org.a.a.a a(org.a.a.a.InterfaceC0333a interfaceC0333a, Object obj, Object obj2, Object obj3) {
        return new c(interfaceC0333a, obj, obj2, new Object[]{obj3});
    }

    public static org.a.a.a a(org.a.a.a.InterfaceC0333a interfaceC0333a, Object obj, Object obj2, Object obj3, Object obj4) {
        return new c(interfaceC0333a, obj, obj2, new Object[]{obj3, obj4});
    }

    public static org.a.a.a a(org.a.a.a.InterfaceC0333a interfaceC0333a, Object obj, Object obj2, Object[] objArr) {
        return new c(interfaceC0333a, obj, obj2, objArr);
    }

    public org.a.a.a.c b(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        int i = Integer.parseInt(str, 16);
        Class clsA = a(str3, this.dSX);
        StringTokenizer stringTokenizer = new StringTokenizer(str4, Constants.COLON_SEPARATOR);
        int iCountTokens = stringTokenizer.countTokens();
        Class[] clsArr = new Class[iCountTokens];
        for (int i2 = 0; i2 < iCountTokens; i2++) {
            clsArr[i2] = a(stringTokenizer.nextToken(), this.dSX);
        }
        StringTokenizer stringTokenizer2 = new StringTokenizer(str5, Constants.COLON_SEPARATOR);
        int iCountTokens2 = stringTokenizer2.countTokens();
        String[] strArr = new String[iCountTokens2];
        for (int i3 = 0; i3 < iCountTokens2; i3++) {
            strArr[i3] = stringTokenizer2.nextToken();
        }
        StringTokenizer stringTokenizer3 = new StringTokenizer(str6, Constants.COLON_SEPARATOR);
        int iCountTokens3 = stringTokenizer3.countTokens();
        Class[] clsArr2 = new Class[iCountTokens3];
        for (int i4 = 0; i4 < iCountTokens3; i4++) {
            clsArr2[i4] = a(stringTokenizer3.nextToken(), this.dSX);
        }
        return new e(i, str2, clsA, clsArr, strArr, clsArr2, a(str7, this.dSX));
    }

    public org.a.a.a.d cP(int i, int i2) {
        return new g(this.dSW, this.filename, i);
    }
}
