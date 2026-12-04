package com.bytedance.sdk.openadsdk.h;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import com.bytedance.sdk.openadsdk.utils.t;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile com.bytedance.sdk.openadsdk.h.a.b f2145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static volatile com.bytedance.sdk.openadsdk.h.a.c f2146b;
    public static volatile boolean d;
    static volatile boolean f;
    public static volatile Integer i;
    private static volatile com.bytedance.sdk.openadsdk.h.b.c j;

    @SuppressLint({"StaticFieldLeak"})
    private static volatile Context k;
    public static final boolean c = t.c();
    static volatile boolean e = true;
    static volatile int g = 0;
    public static volatile int h = 3;

    public static Context a() {
        return k;
    }

    public static void a(boolean z) {
        e = z;
    }

    public static void b(boolean z) {
        f = z;
    }

    public static void a(int i2) {
        g = i2;
    }

    public static void a(com.bytedance.sdk.openadsdk.h.a.c cVar, Context context) {
        if (cVar == null || context == null) {
            throw new IllegalArgumentException("DiskLruCache and Context can't be null !!!");
        }
        k = context.getApplicationContext();
        if (f2146b != null) {
            return;
        }
        com.bytedance.sdk.openadsdk.h.a.b bVar = f2145a;
        if (bVar != null && bVar.f2107a.getAbsolutePath().equals(cVar.f2109a.getAbsolutePath())) {
            throw new IllegalArgumentException("DiskLruCache 和 DiskCache 不能使用相同的目录");
        }
        f2146b = cVar;
        j = com.bytedance.sdk.openadsdk.h.b.c.a(context);
        f2146b.a(new com.bytedance.sdk.openadsdk.h.a.c.a() { // from class: com.bytedance.sdk.openadsdk.h.e.1
            @Override // com.bytedance.sdk.openadsdk.h.a.c.a
            public void a(String str) {
                if (e.c) {
                    Log.i("TAG_PROXY_DiskLruCache", "new cache created: " + str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.h.a.c.a
            public void a(Set<String> set) {
                e.j.a(set, 0);
                if (e.c) {
                    Log.i("TAG_PROXY_DiskLruCache", "cache file removed, " + set);
                }
            }
        });
        f fVarA = f.a();
        fVarA.a(cVar);
        fVarA.a(j);
        d dVarC = d.c();
        dVarC.a(cVar);
        dVarC.a(j);
    }

    public static com.bytedance.sdk.openadsdk.h.a.c b() {
        return f2146b;
    }

    public static com.bytedance.sdk.openadsdk.h.a.b c() {
        return f2145a;
    }
}
