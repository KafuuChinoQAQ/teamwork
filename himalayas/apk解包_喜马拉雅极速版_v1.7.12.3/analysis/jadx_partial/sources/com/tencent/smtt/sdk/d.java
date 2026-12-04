package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.jscore.interfaces.IX5JsError;

/* JADX INFO: loaded from: classes.dex */
class d implements android.webkit.ValueCallback<IX5JsError> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ JsContext f3788a;

    d(JsContext jsContext) {
        this.f3788a = jsContext;
    }

    @Override // android.webkit.ValueCallback
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onReceiveValue(IX5JsError iX5JsError) {
        this.f3788a.c.handleException(this.f3788a, new JsError(iX5JsError));
    }
}
