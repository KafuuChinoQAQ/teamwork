package com.tencent.smtt.sdk;

import android.graphics.Bitmap;
import com.tencent.smtt.export.external.interfaces.IconListener;

/* JADX INFO: loaded from: classes.dex */
class bp implements IconListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ WebIconDatabase.a f3766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ WebIconDatabase f3767b;

    bp(WebIconDatabase webIconDatabase, WebIconDatabase.a aVar) {
        this.f3767b = webIconDatabase;
        this.f3766a = aVar;
    }

    @Override // com.tencent.smtt.export.external.interfaces.IconListener
    public void onReceivedIcon(String str, Bitmap bitmap) {
        this.f3766a.a(str, bitmap);
    }
}
