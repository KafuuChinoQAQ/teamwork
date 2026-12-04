package com.tencent.smtt.sdk;

/* JADX INFO: loaded from: classes.dex */
class ac implements ValueCallback<String[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ android.webkit.ValueCallback f3691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ SystemWebChromeClient f3692b;

    ac(SystemWebChromeClient systemWebChromeClient, android.webkit.ValueCallback valueCallback) {
        this.f3692b = systemWebChromeClient;
        this.f3691a = valueCallback;
    }

    @Override // com.tencent.smtt.sdk.ValueCallback, android.webkit.ValueCallback
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onReceiveValue(String[] strArr) {
        this.f3691a.onReceiveValue(strArr);
    }
}
