package com.bytedance.tea.crash.e.a;

import android.annotation.SuppressLint;
import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile e aGK;
    private b aGH;
    private d aGI;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2380b;
    private Map<com.bytedance.tea.crash.c, c> c = new HashMap();

    private e(Context context) {
        this.f2380b = context;
        this.aGH = new b(this.f2380b);
        this.aGI = new d(this.f2380b);
    }

    public static e vo() {
        if (aGK == null) {
            throw new IllegalArgumentException("CrashContextAssembly not init");
        }
        return aGK;
    }

    public static void a(Context context) {
        if (aGK == null) {
            aGK = new e(context);
        }
    }

    private c c(com.bytedance.tea.crash.c cVar) {
        c gVar = this.c.get(cVar);
        if (gVar != null) {
            return gVar;
        }
        switch (cVar) {
            case JAVA:
                gVar = new g(this.f2380b, this.aGH, this.aGI);
                break;
            case ANR:
                gVar = new a(this.f2380b, this.aGH, this.aGI);
                break;
            case CUSTOM_JAVA:
                gVar = new f(this.f2380b, this.aGH, this.aGI);
                break;
        }
        if (gVar != null) {
            this.c.put(cVar, gVar);
        }
        return gVar;
    }

    public com.bytedance.tea.crash.c.a a(com.bytedance.tea.crash.c cVar, com.bytedance.tea.crash.c.a aVar) {
        c cVarC;
        return (cVar == null || (cVarC = c(cVar)) == null) ? aVar : cVarC.a(aVar);
    }
}
