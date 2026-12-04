package com.ximalaya.ting.android.hybridview;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import java.io.InputStream;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private static Application cEp = null;
    private static String cEq = "ximalaya_android";
    private static String cEr = null;
    private static boolean cEs = false;
    private static boolean cEt = true;
    private static a cEu;

    public interface a {
        boolean QN();
    }

    public static void setDebug(boolean z) {
        cEs = z;
    }

    public static boolean isDebug() {
        if (cEs && cEt != aiW()) {
            cEt = aiW();
            Log.i("HybridEnv", "should remove cache data zip file");
        }
        return cEs;
    }

    public static void a(a aVar) {
        cEu = aVar;
    }

    public static boolean aiW() {
        a aVar = cEu;
        if (aVar != null) {
            return aVar.QN();
        }
        return true;
    }

    public static String getUserAgent() {
        return cEq;
    }

    public static void setUserAgent(String str) {
        cEq = str;
    }

    public static void f(Application application) {
        cEp = application;
    }

    public static Application aiX() {
        return cEp;
    }

    public static int aC(String str, String str2) {
        Application applicationAiX = aiX();
        if (applicationAiX == null) {
            return -1;
        }
        return applicationAiX.getResources().getIdentifier(str, str2, applicationAiX.getPackageName());
    }

    public static String aiR() {
        if (TextUtils.isEmpty(cEr)) {
            cEr = "1.0.0";
            InputStream inputStreamOpen = null;
            try {
                try {
                    inputStreamOpen = aiX().getAssets().open("ya/ya.js");
                    Matcher matcher = Pattern.compile("version:\\s?('|\")[0-9]+\\.[0-9]+\\.[0-9]+('|\")").matcher(com.ximalaya.ting.android.hybridview.component.a.b.o(inputStreamOpen));
                    if (matcher.find()) {
                        String strGroup = matcher.group();
                        if (!TextUtils.isEmpty(strGroup)) {
                            cEr = strGroup.replaceAll("[^0-9.]", "");
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                com.ximalaya.ting.android.hybridview.component.a.b.b(inputStreamOpen);
            }
        }
        return cEr;
    }
}
