package com.tencent.smtt.sdk;

import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
class ag extends WebChromeClient.FileChooserParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ android.webkit.WebChromeClient.FileChooserParams f3699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ SystemWebChromeClient f3700b;

    ag(SystemWebChromeClient systemWebChromeClient, android.webkit.WebChromeClient.FileChooserParams fileChooserParams) {
        this.f3700b = systemWebChromeClient;
        this.f3699a = fileChooserParams;
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient.FileChooserParams
    public Intent createIntent() {
        return this.f3699a.createIntent();
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient.FileChooserParams
    public String[] getAcceptTypes() {
        return this.f3699a.getAcceptTypes();
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient.FileChooserParams
    public String getFilenameHint() {
        return this.f3699a.getFilenameHint();
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient.FileChooserParams
    public int getMode() {
        return this.f3699a.getMode();
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient.FileChooserParams
    public CharSequence getTitle() {
        return this.f3699a.getTitle();
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient.FileChooserParams
    public boolean isCaptureEnabled() {
        return this.f3699a.isCaptureEnabled();
    }
}
