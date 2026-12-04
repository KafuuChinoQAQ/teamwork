package com.ximalaya.ting.android.hybridview;

import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    public static boolean bzS;
    public static boolean cEv;
    private static String cEw;

    public static void r(p pVar) {
        if (cEv) {
            if (bzS) {
                s(pVar);
                return;
            }
            InputStream inputStreamOpen = null;
            try {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    inputStreamOpen = f.aiX().getAssets().open("ya/ya.js");
                    String strO = com.ximalaya.ting.android.hybridview.component.a.b.o(inputStreamOpen);
                    Log.e("HybridInjecter", " read time : " + (System.currentTimeMillis() - jCurrentTimeMillis));
                    com.ximalaya.ting.android.hybridview.h.k.m(pVar.getWebView(), "javascript:" + strO);
                    Log.e("HybridInjecter", "inject time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                    Log.e("HybridInjecter", "加载----------: ");
                } catch (IOException e) {
                    Log.e("HybridInjecter", "inject script:'ya/ya.js' failed", e);
                }
            } finally {
                com.ximalaya.ting.android.hybridview.component.a.b.b(inputStreamOpen);
            }
        }
    }

    public static void s(p pVar) {
        if (cEv) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (TextUtils.isEmpty(cEw)) {
                InputStream inputStreamOpen = null;
                try {
                    try {
                        inputStreamOpen = f.aiX().getAssets().open("ya/ya.js");
                        cEw = com.ximalaya.ting.android.hybridview.component.a.b.o(inputStreamOpen);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    com.ximalaya.ting.android.hybridview.component.a.b.b(inputStreamOpen);
                    Log.e("HybridInjecter", "read time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                } catch (Throwable th) {
                    com.ximalaya.ting.android.hybridview.component.a.b.b(inputStreamOpen);
                    throw th;
                }
            }
            try {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                com.ximalaya.ting.android.hybridview.h.k.m(pVar.getWebView(), "javascript:" + cEw);
                Log.e("HybridInjecter", "inject time: " + (System.currentTimeMillis() - jCurrentTimeMillis2));
            } catch (Exception e2) {
                Log.e("HybridInjecter", "inject script:'ya/ya.js' failed", e2);
            }
        }
    }
}
