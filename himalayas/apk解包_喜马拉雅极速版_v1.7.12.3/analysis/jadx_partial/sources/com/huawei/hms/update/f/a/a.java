package com.huawei.hms.update.f.a;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public String a(int i) {
        return "";
    }

    public abstract int b();

    abstract Object c() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException;

    public abstract boolean d();

    public static a a() {
        b bVar = new b();
        if (bVar.d()) {
            com.huawei.hms.support.log.a.b("MultiCard", "Return HW instance.");
            return bVar;
        }
        c cVar = new c();
        if (!cVar.d()) {
            return null;
        }
        com.huawei.hms.support.log.a.b("MultiCard", "Return MTK instance.");
        return cVar;
    }

    public int b(int i) {
        try {
            Object objC = c();
            return ((Integer) objC.getClass().getDeclaredMethod("getSimState", Integer.TYPE).invoke(objC, Integer.valueOf(i))).intValue();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException unused) {
            com.huawei.hms.support.log.a.c("MultiCard", "Failed to call [TelephonyManager].getSimState()");
            return 0;
        }
    }

    public String c(int i) {
        try {
            Object objC = c();
            return (String) objC.getClass().getMethod("getSubscriberId", Integer.TYPE).invoke(objC, Integer.valueOf(i));
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException unused) {
            com.huawei.hms.support.log.a.c("MultiCard", "Failed to call [TelephonyManager].getSubscriberId()");
            return "";
        }
    }
}
