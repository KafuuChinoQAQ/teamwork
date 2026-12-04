package com.ximalaya.ting.android.hybridview;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JsPromptResult;
import com.ximalaya.ting.android.hybridview.model.JsCmdArgs;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class s {
    public static boolean cFq = true;
    private Handler mHandler;

    private static class a {
        private static s cFA = new s();
    }

    private s() {
        this.mHandler = new Handler(Looper.getMainLooper());
    }

    public static s ajf() {
        return a.cFA;
    }

    public z a(l lVar, String str, JsCmdArgs jsCmdArgs) throws Exception {
        try {
            if (jsCmdArgs == null) {
                throw new com.ximalaya.ting.android.hybridview.c.b(new Exception());
            }
            if (v.isDebug) {
                v.d("JsSdkBridge", "jsCmdArgs:" + jsCmdArgs.toString());
            }
            if (!jsCmdArgs.isJsSdkArgs && !cFq) {
                throw new com.ximalaya.ting.android.hybridview.c.c();
            }
            t.ajh().aiQ();
            com.ximalaya.ting.android.hybridview.e.a aVarA = com.ximalaya.ting.android.hybridview.e.g.akk().a(jsCmdArgs);
            if (aVarA == null) {
                throw new com.ximalaya.ting.android.hybridview.c.a(String.format("No suitable service: %1$s, %2$s", jsCmdArgs.service, jsCmdArgs.action), jsCmdArgs.action, jsCmdArgs.service);
            }
            if (jsCmdArgs.isSync) {
                return aVarA.a(lVar, jsCmdArgs, str);
            }
            final WeakReference weakReference = new WeakReference(lVar);
            final String str2 = jsCmdArgs.callBackKey;
            final boolean z = jsCmdArgs.isJsSdkArgs;
            aVarA.a(lVar, jsCmdArgs, str, new com.ximalaya.ting.android.hybridview.e.d.a() { // from class: com.ximalaya.ting.android.hybridview.s.1
                @Override // com.ximalaya.ting.android.hybridview.e.d.a
                public void c(z zVar) {
                    WeakReference weakReference2 = weakReference;
                    l lVar2 = weakReference2 != null ? (l) weakReference2.get() : null;
                    if (!com.ximalaya.ting.android.hybridview.h.d.l(lVar2)) {
                        v.w("JsSdkBridge", "callNative callback:cannot access WebView now, probably already destroyed..");
                        return;
                    }
                    if (v.isDebug) {
                        v.d("JsSdkBridge", "callback:" + zVar);
                    }
                    if (z) {
                        s.this.b(lVar2, zVar, str2);
                    } else {
                        s.this.a(lVar2, zVar, str2);
                    }
                }
            });
            return z.ajq();
        } catch (Exception e) {
            throw e;
        }
    }

    public void a(l lVar, String str, String str2, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar) throws Exception {
        com.ximalaya.ting.android.hybridview.e.a aVarKR = com.ximalaya.ting.android.hybridview.e.g.akk().kR(str);
        String url = lVar.getWebView().getUrl();
        if (aVarKR != null) {
            aVarKR.a(lVar, str2, jSONObject, url, aVar);
            return;
        }
        throw new com.ximalaya.ting.android.hybridview.c.a(String.format("No suitable service: %1$s, %2$s", str, str2), str2, str);
    }

    public void a(final l lVar, final z zVar, final String str) {
        if (lVar == null || zVar == null) {
            return;
        }
        AsyncTask.execute(new Runnable() { // from class: com.ximalaya.ting.android.hybridview.s.2
            @Override // java.lang.Runnable
            public void run() {
                z zVar2 = zVar;
                final String strAju = zVar2 instanceof aa ? ((aa) zVar2).aju() : zVar2.toString();
                com.ximalaya.ting.android.hybridview.h.h.a(new Runnable() { // from class: com.ximalaya.ting.android.hybridview.s.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!lVar.aiU()) {
                            v.w("JsSdkBridge", "callbackJS:cannot access WebView now, probably already destroyed..");
                            return;
                        }
                        if (v.isDebug) {
                            v.d("JsSdkBridge", "callbackJSSdk: " + strAju);
                        }
                        com.ximalaya.ting.android.hybridview.h.d.m(lVar.getWebView(), String.format("javascript:YA.callH5('%s',%s)", str, strAju));
                    }
                }, s.this.mHandler);
            }
        });
    }

    public void b(final l lVar, final z zVar, final String str) {
        if (lVar == null || zVar == null) {
            return;
        }
        AsyncTask.execute(new Runnable() { // from class: com.ximalaya.ting.android.hybridview.s.3
            @Override // java.lang.Runnable
            public void run() {
                z zVar2 = zVar;
                final String strAju = zVar2 instanceof aa ? ((aa) zVar2).aju() : zVar2.toString();
                com.ximalaya.ting.android.hybridview.h.h.a(new Runnable() { // from class: com.ximalaya.ting.android.hybridview.s.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!lVar.aiU()) {
                            v.w("JsSdkBridge", "callbackJS:cannot access WebView now, probably already destroyed..");
                            return;
                        }
                        if (v.isDebug) {
                            v.d("JsSdkBridge", "callbackJSSdk: " + strAju);
                        }
                        com.ximalaya.ting.android.hybridview.h.d.m(lVar.getWebView(), String.format("javascript:_xmJsBridge.callH5('%s',%s)", str, strAju));
                    }
                }, s.this.mHandler);
            }
        });
    }

    public void c(final l lVar, final String str) {
        if (v.isDebug) {
            v.d("JsSdkBridge", "loadJavascript:" + str);
        }
        if (str == null || !com.ximalaya.ting.android.hybridview.h.d.l(lVar)) {
            v.w("JsSdkBridge", "loadJavascript:cannot access WebView now, probably already destroyed..");
            return;
        }
        if (!str.startsWith("javascript")) {
            str = ";javascript:" + str;
        }
        com.ximalaya.ting.android.hybridview.h.h.a(new Runnable() { // from class: com.ximalaya.ting.android.hybridview.s.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (!com.ximalaya.ting.android.hybridview.h.d.m(lVar)) {
                        v.w("JsSdkBridge", "loadJavascript:cannot access WebView now, probably already destroyed..");
                    } else {
                        lVar.getWebView().loadUrl(str);
                    }
                } catch (Exception e) {
                    v.e("JsSdkBridge", "loadJavascript failed..", e);
                }
            }
        }, this.mHandler);
    }

    public boolean a(l lVar, JsCmdArgs jsCmdArgs, JsPromptResult jsPromptResult, z zVar) {
        if (zVar == null) {
            return false;
        }
        if (jsPromptResult != null) {
            jsPromptResult.confirm(zVar.toString());
        }
        if (jsCmdArgs == null || jsCmdArgs.isSync || TextUtils.isEmpty(jsCmdArgs.callBackKey)) {
            return true;
        }
        if (jsCmdArgs.isJsSdkArgs) {
            b(lVar, zVar, jsCmdArgs.callBackKey);
            return true;
        }
        a(lVar, zVar, jsCmdArgs.callBackKey);
        return true;
    }
}
