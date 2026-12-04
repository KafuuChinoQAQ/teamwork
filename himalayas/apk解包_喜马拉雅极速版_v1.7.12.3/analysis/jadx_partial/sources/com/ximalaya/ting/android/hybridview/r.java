package com.ximalaya.ting.android.hybridview;

import android.app.Application;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    public r(Application application) {
        Log.i("InitProvider", "init Actions");
        b("page", (Class<? extends com.ximalaya.ting.android.hybridview.e.a>) com.ximalaya.ting.android.hybridview.e.f.c.class);
        b("localStorage", (Class<? extends com.ximalaya.ting.android.hybridview.e.a>) com.ximalaya.ting.android.hybridview.e.e.d.class);
        b("ui", (Class<? extends com.ximalaya.ting.android.hybridview.e.a>) com.ximalaya.ting.android.hybridview.e.g.d.class);
    }

    public static void b(String str, com.ximalaya.ting.android.hybridview.e.a aVar) {
        com.ximalaya.ting.android.hybridview.e.g.akk().c(str, aVar);
    }

    public static void b(String str, Class<? extends com.ximalaya.ting.android.hybridview.e.a> cls) {
        com.ximalaya.ting.android.hybridview.e.g.akk().d(str, cls);
    }

    public static void a(String str, String str2, com.ximalaya.ting.android.hybridview.e.c cVar) {
        com.ximalaya.ting.android.hybridview.e.g.akk().b(str, str2, cVar);
    }
}
