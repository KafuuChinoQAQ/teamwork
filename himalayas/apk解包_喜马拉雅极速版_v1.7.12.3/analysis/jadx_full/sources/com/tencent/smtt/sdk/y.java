package com.tencent.smtt.sdk;

import android.content.Intent;
import com.tencent.smtt.export.external.interfaces.IX5WebChromeClient;

/* JADX INFO: loaded from: classes.dex */
class y extends WebChromeClient.FileChooserParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ IX5WebChromeClient.FileChooserParams f3821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ u f3822b;

    y(u uVar, IX5WebChromeClient.FileChooserParams fileChooserParams) {
        this.f3822b = uVar;
        this.f3821a = fileChooserParams;
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient.FileChooserParams
    public Intent createIntent() {
        return this.f3821a.createIntent();
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient.FileChooserParams
    public String[] getAcceptTypes() {
        return this.f3821a.getAcceptTypes();
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient.FileChooserParams
    public String getFilenameHint() {
        return this.f3821a.getFilenameHint();
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient.FileChooserParams
    public int getMode() {
        return this.f3821a.getMode();
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient.FileChooserParams
    public CharSequence getTitle() {
        return this.f3821a.getTitle();
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient.FileChooserParams
    public boolean isCaptureEnabled() {
        return this.f3821a.isCaptureEnabled();
    }
}
