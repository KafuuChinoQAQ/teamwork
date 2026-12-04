package com.tencent.smtt.sdk;

/* JADX INFO: loaded from: classes.dex */
class e implements ValueCallback<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ android.webkit.ValueCallback f3789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ JsVirtualMachine.a f3790b;

    e(JsVirtualMachine.a aVar, android.webkit.ValueCallback valueCallback) {
        this.f3790b = aVar;
        this.f3789a = valueCallback;
    }

    @Override // com.tencent.smtt.sdk.ValueCallback, android.webkit.ValueCallback
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onReceiveValue(String str) {
        this.f3789a.onReceiveValue(str);
    }
}
