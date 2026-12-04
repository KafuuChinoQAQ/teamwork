package com.vivo.push.cache;

import android.content.Context;
import com.vivo.push.util.o;
import com.vivo.push.util.y;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f4310a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile b f4311b;
    private e c;

    private b() {
    }

    public static b a() {
        if (f4311b == null) {
            synchronized (f4310a) {
                if (f4311b == null) {
                    f4311b = new b();
                }
            }
        }
        return f4311b;
    }

    public final e a(Context context) {
        e eVar = this.c;
        if (eVar != null) {
            return eVar;
        }
        try {
            String str = y.a(context) ? "com.vivo.push.cache.ServerConfigManagerImpl" : "com.vivo.push.cache.ClientConfigManagerImpl";
            Method method = Class.forName(str).getMethod("getInstance", Context.class);
            o.d("ConfigManagerFactory", "createConfig success is " + str);
            this.c = (e) method.invoke(null, context);
            return this.c;
        } catch (Exception e) {
            e.printStackTrace();
            o.b("ConfigManagerFactory", "createConfig error", e);
            return null;
        }
    }
}
