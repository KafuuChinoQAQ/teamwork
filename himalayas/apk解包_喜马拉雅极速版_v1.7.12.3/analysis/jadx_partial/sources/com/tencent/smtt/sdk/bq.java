package com.tencent.smtt.sdk;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
class bq implements android.webkit.WebIconDatabase.IconListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ WebIconDatabase.a f3768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ WebIconDatabase f3769b;

    bq(WebIconDatabase webIconDatabase, WebIconDatabase.a aVar) {
        this.f3769b = webIconDatabase;
        this.f3768a = aVar;
    }

    @Override // android.webkit.WebIconDatabase.IconListener
    public void onReceivedIcon(String str, Bitmap bitmap) {
        this.f3768a.a(str, bitmap);
    }
}
