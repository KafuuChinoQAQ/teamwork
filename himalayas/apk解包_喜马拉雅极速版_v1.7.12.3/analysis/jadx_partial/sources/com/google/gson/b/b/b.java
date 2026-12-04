package com.google.gson.b.b;

import com.google.gson.b.e;
import java.lang.reflect.AccessibleObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    private static final b aTM;

    public abstract void a(AccessibleObject accessibleObject);

    static {
        aTM = e.zq() < 9 ? new a() : new c();
    }

    public static b zI() {
        return aTM;
    }
}
