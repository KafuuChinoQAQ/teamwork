package com.tencent.smtt.sdk;

/* JADX INFO: loaded from: classes.dex */
class f implements ValueCallback<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ android.webkit.ValueCallback f3791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ JsVirtualMachine.a f3792b;

    f(JsVirtualMachine.a aVar, android.webkit.ValueCallback valueCallback) {
        this.f3792b = aVar;
        this.f3791a = valueCallback;
    }

    @Override // com.tencent.smtt.sdk.ValueCallback, android.webkit.ValueCallback
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onReceiveValue(String str) {
        this.f3791a.onReceiveValue(null);
    }
}
