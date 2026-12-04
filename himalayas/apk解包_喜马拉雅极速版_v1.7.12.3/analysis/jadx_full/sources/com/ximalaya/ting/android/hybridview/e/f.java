package com.ximalaya.ting.android.hybridview.e;

import android.app.Application;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    public f(Application application) {
        b("common", com.ximalaya.ting.android.hybridview.e.a.c.class);
    }

    public static void a(String str, e eVar) {
        g.akk().c("oxm_" + str, eVar);
    }

    public static void b(String str, Class<? extends e> cls) {
        g.akk().d("oxm_" + str, cls);
    }

    public static void a(String str, String str2, d dVar) {
        g.akk().b("oxm_" + str, str2, dVar);
    }
}
