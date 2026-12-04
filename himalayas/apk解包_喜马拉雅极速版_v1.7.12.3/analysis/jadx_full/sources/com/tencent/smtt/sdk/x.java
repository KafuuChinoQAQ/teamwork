package com.tencent.smtt.sdk;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
class x implements ValueCallback<Uri[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ android.webkit.ValueCallback f3819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ u f3820b;

    x(u uVar, android.webkit.ValueCallback valueCallback) {
        this.f3820b = uVar;
        this.f3819a = valueCallback;
    }

    @Override // com.tencent.smtt.sdk.ValueCallback, android.webkit.ValueCallback
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onReceiveValue(Uri[] uriArr) {
        this.f3819a.onReceiveValue(uriArr);
    }
}
