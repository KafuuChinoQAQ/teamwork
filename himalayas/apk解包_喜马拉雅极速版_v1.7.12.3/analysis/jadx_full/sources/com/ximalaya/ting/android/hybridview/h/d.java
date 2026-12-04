package com.ximalaya.ting.android.hybridview.h;

import android.os.Build;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.ximalaya.ting.android.hybridview.t;
import java.io.IOException;
import java.io.InputStream;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private static String cEw;
    private static String cIW;
    private static Pattern pattern = Pattern.compile("version:\\s?('|\")[0-9]+\\.[0-9]+\\.[0-9]+('|\")");
    public static boolean useCache;

    public static void m(WebView webView, String str) {
        if (webView != null) {
            if (Build.VERSION.SDK_INT >= 19) {
                try {
                    webView.evaluateJavascript(str, null);
                    return;
                } catch (IllegalStateException e) {
                    e.printStackTrace();
                    webView.loadUrl(str);
                    return;
                }
            }
            webView.loadUrl(str);
        }
    }

    public static void f(WebView webView) {
        if (useCache) {
            g(webView);
            return;
        }
        InputStream inputStreamOpen = null;
        String strQo = t.ajh().aji().Qo();
        if (TextUtils.isEmpty(strQo)) {
            return;
        }
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                inputStreamOpen = t.ajh().getContext().getAssets().open(strQo);
                String strO = c.o(inputStreamOpen);
                Log.e("WebUtils", " read time : " + (System.currentTimeMillis() - jCurrentTimeMillis));
                m(webView, "javascript:" + strO);
                Log.e("WebUtils", "inject time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (IOException e) {
                Log.e("WebUtils", "inject script:'" + strQo + "' failed", e);
            }
        } finally {
            c.b(inputStreamOpen);
        }
    }

    public static void g(WebView webView) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(cEw)) {
            InputStream inputStreamOpen = null;
            String strQo = t.ajh().aji().Qo();
            try {
                if (TextUtils.isEmpty(strQo)) {
                    return;
                }
                try {
                    inputStreamOpen = t.ajh().getContext().getAssets().open(strQo);
                    cEw = c.o(inputStreamOpen);
                    Log.e("WebUtils", " read time : " + (System.currentTimeMillis() - jCurrentTimeMillis));
                } catch (IOException e) {
                    Log.e("WebUtils", "inject script:'" + strQo + "' failed", e);
                }
                c.b(inputStreamOpen);
            } catch (Throwable th) {
                c.b(inputStreamOpen);
                throw th;
            }
        }
        try {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            m(webView, "javascript:" + cEw);
            Log.e("WebUtils", "inject time: " + (System.currentTimeMillis() - jCurrentTimeMillis2));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static String akC() {
        if (TextUtils.isEmpty(cIW)) {
            cIW = "1.0.0";
            InputStream inputStreamOpen = null;
            String strQo = t.ajh().aji().Qo();
            if (TextUtils.isEmpty(strQo)) {
                return cIW;
            }
            try {
                try {
                    inputStreamOpen = t.ajh().getContext().getAssets().open(strQo);
                    Matcher matcher = pattern.matcher(c.o(inputStreamOpen));
                    if (matcher.find()) {
                        String strGroup = matcher.group();
                        if (!TextUtils.isEmpty(strGroup)) {
                            cIW = strGroup.replaceAll("[^0-9.]", "");
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                c.b(inputStreamOpen);
            }
        }
        return cIW;
    }

    public static boolean l(com.ximalaya.ting.android.hybridview.l lVar) {
        return lVar != null && L(lVar.getAttachFragment());
    }

    public static boolean m(com.ximalaya.ting.android.hybridview.l lVar) {
        return (lVar == null || lVar.getWebView() == null || !L(lVar.getAttachFragment())) ? false : true;
    }

    public static boolean L(Fragment fragment) {
        if (fragment == null || fragment.isRemoving() || fragment.eY() == null || fragment.eY().isFinishing() || fragment.eY().isRestricted()) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 17) {
            return true;
        }
        try {
            return !fragment.eY().isDestroyed();
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    public static boolean aN(String str, String str2) {
        return str != null && str.startsWith("file") && str2 != null && str2.startsWith("file") && !str.equals(str2) && str.length() > 8 && str2.length() > 8;
    }
}
