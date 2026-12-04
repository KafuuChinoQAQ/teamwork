package com.bytedance.sdk.openadsdk.h.g;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.n;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static c e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f2177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f2178b;
    private Method c;
    private Method d;

    public static c a() {
        if (e == null) {
            synchronized (c.class) {
                if (e == null) {
                    e = new c();
                }
            }
        }
        return e;
    }

    private c() {
        this.f2177a = null;
        this.f2178b = null;
        this.c = null;
        this.d = null;
        this.f2177a = n.a();
        Context context = this.f2177a;
        if (context != null) {
            this.f2178b = context.getSystemService("storage");
            try {
                this.c = this.f2178b.getClass().getMethod("getVolumeList", new Class[0]);
                this.d = this.f2178b.getClass().getMethod("getVolumeState", String.class);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public boolean b() {
        Method method;
        Object obj = this.f2178b;
        if (obj == null || (method = this.c) == null || this.d == null) {
            return false;
        }
        try {
            Object[] objArr = (Object[]) method.invoke(obj, new Object[0]);
            if (objArr != null && objArr.length != 0) {
                Method method2 = objArr[0].getClass().getMethod("getPath", new Class[0]);
                Method method3 = objArr[0].getClass().getMethod("isEmulated", new Class[0]);
                if (method2 != null && method3 != null) {
                    for (Object obj2 : objArr) {
                        if (((Boolean) method3.invoke(obj2, new Object[0])).booleanValue()) {
                            if (this.d.invoke(this.f2178b, (String) method2.invoke(obj2, new Object[0])).equals("mounted")) {
                                return true;
                            }
                        }
                    }
                    return false;
                }
                return false;
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
