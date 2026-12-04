package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;

/* JADX INFO: loaded from: classes.dex */
class c implements android.webkit.ValueCallback<IX5JsValue> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ android.webkit.ValueCallback f3783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ JsContext f3784b;

    c(JsContext jsContext, android.webkit.ValueCallback valueCallback) {
        this.f3784b = jsContext;
        this.f3783a = valueCallback;
    }

    @Override // android.webkit.ValueCallback
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onReceiveValue(IX5JsValue iX5JsValue) {
        this.f3783a.onReceiveValue(iX5JsValue == null ? null : new JsValue(this.f3784b, iX5JsValue));
    }
}
