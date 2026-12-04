package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.interfaces.WebResourceError;

/* JADX INFO: loaded from: classes.dex */
class aj extends WebResourceError {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ android.webkit.WebResourceError f3712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ah f3713b;

    aj(ah ahVar, android.webkit.WebResourceError webResourceError) {
        this.f3713b = ahVar;
        this.f3712a = webResourceError;
    }

    @Override // com.tencent.smtt.export.external.interfaces.WebResourceError
    public CharSequence getDescription() {
        return this.f3712a.getDescription();
    }

    @Override // com.tencent.smtt.export.external.interfaces.WebResourceError
    public int getErrorCode() {
        return this.f3712a.getErrorCode();
    }
}
