package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Looper;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsError;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsVirtualMachine;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class JsVirtualMachine {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IX5JsVirtualMachine f3595b;
    private final HashSet<WeakReference<a>> c;

    /* JADX INFO: Access modifiers changed from: private */
    static class a implements IX5JsContext {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WebView f3596a;

        public a(Context context) {
            this.f3596a = new WebView(context);
            this.f3596a.getSettings().setJavaScriptEnabled(true);
        }

        public void a() {
            WebView webView = this.f3596a;
            if (webView == null) {
                return;
            }
            webView.onPause();
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void addJavascriptInterface(Object obj, String str) {
            WebView webView = this.f3596a;
            if (webView == null) {
                return;
            }
            webView.addJavascriptInterface(obj, str);
            this.f3596a.loadUrl("about:blank");
        }

        public void b() {
            WebView webView = this.f3596a;
            if (webView == null) {
                return;
            }
            webView.onResume();
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void destroy() throws Throwable {
            WebView webView = this.f3596a;
            if (webView == null) {
                return;
            }
            webView.clearHistory();
            this.f3596a.clearCache(true);
            this.f3596a.loadUrl("about:blank");
            this.f3596a.freeMemory();
            this.f3596a.pauseTimers();
            this.f3596a.destroy();
            this.f3596a = null;
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void evaluateJavascript(String str, android.webkit.ValueCallback<String> valueCallback, URL url) {
            WebView webView = this.f3596a;
            if (webView == null) {
                return;
            }
            webView.evaluateJavascript(str, valueCallback == null ? null : new e(this, valueCallback));
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public IX5JsValue evaluateScript(String str, URL url) {
            WebView webView = this.f3596a;
            if (webView == null) {
                return null;
            }
            webView.evaluateJavascript(str, null);
            return null;
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void evaluateScriptAsync(String str, android.webkit.ValueCallback<IX5JsValue> valueCallback, URL url) {
            WebView webView = this.f3596a;
            if (webView == null) {
                return;
            }
            webView.evaluateJavascript(str, valueCallback == null ? null : new f(this, valueCallback));
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public byte[] getNativeBuffer(int i) {
            return null;
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public int getNativeBufferId() {
            return -1;
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void removeJavascriptInterface(String str) {
            WebView webView = this.f3596a;
            if (webView == null) {
                return;
            }
            webView.removeJavascriptInterface(str);
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void setExceptionHandler(android.webkit.ValueCallback<IX5JsError> valueCallback) {
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void setName(String str) {
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public int setNativeBuffer(int i, byte[] bArr) {
            return -1;
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void setPerContextData(Object obj) {
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void stealValueFromOtherCtx(String str, IX5JsContext iX5JsContext, String str2) {
        }
    }

    public JsVirtualMachine(Context context) {
        this(context, null);
    }

    public JsVirtualMachine(Context context, Looper looper) {
        this.c = new HashSet<>();
        this.f3594a = context;
        this.f3595b = X5JsCore.a(context, looper);
    }

    protected IX5JsContext a() {
        IX5JsVirtualMachine iX5JsVirtualMachine = this.f3595b;
        if (iX5JsVirtualMachine != null) {
            return iX5JsVirtualMachine.createJsContext();
        }
        a aVar = new a(this.f3594a);
        this.c.add(new WeakReference<>(aVar));
        return aVar;
    }

    public void destroy() throws Throwable {
        IX5JsVirtualMachine iX5JsVirtualMachine = this.f3595b;
        if (iX5JsVirtualMachine != null) {
            iX5JsVirtualMachine.destroy();
            return;
        }
        for (WeakReference<a> weakReference : this.c) {
            if (weakReference.get() != null) {
                weakReference.get().destroy();
            }
        }
    }

    public Looper getLooper() {
        IX5JsVirtualMachine iX5JsVirtualMachine = this.f3595b;
        return iX5JsVirtualMachine != null ? iX5JsVirtualMachine.getLooper() : Looper.myLooper();
    }

    public boolean isFallback() {
        return this.f3595b == null;
    }

    public void onPause() {
        IX5JsVirtualMachine iX5JsVirtualMachine = this.f3595b;
        if (iX5JsVirtualMachine != null) {
            iX5JsVirtualMachine.onPause();
            return;
        }
        for (WeakReference<a> weakReference : this.c) {
            if (weakReference.get() != null) {
                weakReference.get().a();
            }
        }
    }

    public void onResume() {
        IX5JsVirtualMachine iX5JsVirtualMachine = this.f3595b;
        if (iX5JsVirtualMachine != null) {
            iX5JsVirtualMachine.onResume();
            return;
        }
        for (WeakReference<a> weakReference : this.c) {
            if (weakReference.get() != null) {
                weakReference.get().b();
            }
        }
    }
}
