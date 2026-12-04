package com.tencent.smtt.sdk;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
class w implements ValueCallback<Uri> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ android.webkit.ValueCallback f3817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ u f3818b;

    w(u uVar, android.webkit.ValueCallback valueCallback) {
        this.f3818b = uVar;
        this.f3817a = valueCallback;
    }

    @Override // com.tencent.smtt.sdk.ValueCallback, android.webkit.ValueCallback
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onReceiveValue(Uri uri) {
        this.f3817a.onReceiveValue(new Uri[]{uri});
    }
}
