package com.tencent.smtt.sdk;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
class ae implements ValueCallback<Uri> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ android.webkit.ValueCallback f3695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ SystemWebChromeClient f3696b;

    ae(SystemWebChromeClient systemWebChromeClient, android.webkit.ValueCallback valueCallback) {
        this.f3696b = systemWebChromeClient;
        this.f3695a = valueCallback;
    }

    @Override // com.tencent.smtt.sdk.ValueCallback, android.webkit.ValueCallback
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onReceiveValue(Uri uri) {
        this.f3695a.onReceiveValue(uri);
    }
}
