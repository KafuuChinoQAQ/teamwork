package com.tencent.smtt.sdk;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
class af implements ValueCallback<Uri[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ android.webkit.ValueCallback f3697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ SystemWebChromeClient f3698b;

    af(SystemWebChromeClient systemWebChromeClient, android.webkit.ValueCallback valueCallback) {
        this.f3698b = systemWebChromeClient;
        this.f3697a = valueCallback;
    }

    @Override // com.tencent.smtt.sdk.ValueCallback, android.webkit.ValueCallback
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onReceiveValue(Uri[] uriArr) {
        this.f3697a.onReceiveValue(uriArr);
    }
}
