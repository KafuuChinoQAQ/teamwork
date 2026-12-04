package com.a.a.c;

import android.content.Context;
import android.os.Handler;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static ScheduledExecutorService aUt = Executors.newScheduledThreadPool(1);
    private static boolean aUu = false;
    private static int aUv = 0;

    public static void aL(Context context) {
        if (context == null) {
            com.a.a.b.a.a.h();
            return;
        }
        Handler handlerAf = com.a.a.b.a.a.Af();
        if (handlerAf != null) {
            handlerAf.post(new e(context, 2, System.currentTimeMillis()));
        }
        com.a.a.b.a.a.h();
    }

    public static void onEvent(Context context, String str, String str2) {
        if (context == null) {
            com.a.a.b.a.a.h();
            return;
        }
        if (str == null || str.equals("")) {
            com.a.a.b.a.a.h();
            return;
        }
        if (str2 == null || str2.equals("")) {
            com.a.a.b.a.a.h();
            return;
        }
        Handler handlerAf = com.a.a.b.a.a.Af();
        if (handlerAf != null) {
            handlerAf.post(new b(context, str, str2, System.currentTimeMillis()));
        }
        com.a.a.b.a.a.h();
    }
}
