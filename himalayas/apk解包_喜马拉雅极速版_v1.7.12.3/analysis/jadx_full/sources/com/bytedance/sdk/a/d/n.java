package com.bytedance.sdk.a.d;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class n {
    public static o as(Context context) {
        return a(context, (com.bytedance.sdk.a.g.a) null);
    }

    public static o a(Context context, com.bytedance.sdk.a.g.a aVar) {
        if (aVar == null) {
            aVar = new k();
        }
        return a(context, new d(aVar));
    }

    private static o a(Context context, com.bytedance.sdk.a.g.c cVar) {
        o oVar = new o(new i(new File(com.bytedance.sdk.a.a.b(context), "reqQueue")), cVar);
        oVar.a();
        return oVar;
    }
}
