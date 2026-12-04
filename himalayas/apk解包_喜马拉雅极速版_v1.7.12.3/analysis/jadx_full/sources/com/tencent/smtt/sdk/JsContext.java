package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public final class JsContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JsVirtualMachine f3589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IX5JsContext f3590b;
    private ExceptionHandler c;
    private String d;

    public interface ExceptionHandler {
        void handleException(JsContext jsContext, JsError jsError);
    }

    public JsContext(Context context) {
        this(new JsVirtualMachine(context));
    }

    public JsContext(JsVirtualMachine jsVirtualMachine) {
        if (jsVirtualMachine == null) {
            throw new IllegalArgumentException("The virtualMachine value can not be null");
        }
        this.f3589a = jsVirtualMachine;
        this.f3590b = this.f3589a.a();
        try {
            this.f3590b.setPerContextData(this);
        } catch (AbstractMethodError unused) {
        }
    }

    public static JsContext current() {
        return (JsContext) X5JsCore.a();
    }

    public void addJavascriptInterface(Object obj, String str) {
        this.f3590b.addJavascriptInterface(obj, str);
    }

    public void destroy() {
        this.f3590b.destroy();
    }

    public void evaluateJavascript(String str, android.webkit.ValueCallback<String> valueCallback) {
        evaluateJavascript(str, valueCallback, null);
    }

    public void evaluateJavascript(String str, android.webkit.ValueCallback<String> valueCallback, URL url) {
        this.f3590b.evaluateJavascript(str, valueCallback, url);
    }

    public JsValue evaluateScript(String str) {
        return evaluateScript(str, null);
    }

    public JsValue evaluateScript(String str, URL url) {
        IX5JsValue iX5JsValueEvaluateScript = this.f3590b.evaluateScript(str, url);
        if (iX5JsValueEvaluateScript == null) {
            return null;
        }
        return new JsValue(this, iX5JsValueEvaluateScript);
    }

    public void evaluateScriptAsync(String str, android.webkit.ValueCallback<JsValue> valueCallback, URL url) {
        this.f3590b.evaluateScriptAsync(str, valueCallback == null ? null : new c(this, valueCallback), url);
    }

    public ExceptionHandler exceptionHandler() {
        return this.c;
    }

    public byte[] getNativeBuffer(int i) {
        return this.f3590b.getNativeBuffer(i);
    }

    public int getNativeBufferId() {
        return this.f3590b.getNativeBufferId();
    }

    public String name() {
        return this.d;
    }

    public void removeJavascriptInterface(String str) {
        this.f3590b.removeJavascriptInterface(str);
    }

    public void setExceptionHandler(ExceptionHandler exceptionHandler) {
        IX5JsContext iX5JsContext;
        d dVar;
        this.c = exceptionHandler;
        if (exceptionHandler == null) {
            iX5JsContext = this.f3590b;
            dVar = null;
        } else {
            iX5JsContext = this.f3590b;
            dVar = new d(this);
        }
        iX5JsContext.setExceptionHandler(dVar);
    }

    public void setName(String str) {
        this.d = str;
        this.f3590b.setName(str);
    }

    public int setNativeBuffer(int i, byte[] bArr) {
        return this.f3590b.setNativeBuffer(i, bArr);
    }

    public void stealValueFromOtherCtx(String str, JsContext jsContext, String str2) {
        this.f3590b.stealValueFromOtherCtx(str, jsContext.f3590b, str2);
    }

    public JsVirtualMachine virtualMachine() {
        return this.f3589a;
    }
}
