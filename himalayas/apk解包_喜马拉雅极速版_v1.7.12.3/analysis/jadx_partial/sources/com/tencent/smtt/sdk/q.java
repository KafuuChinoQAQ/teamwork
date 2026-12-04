package com.tencent.smtt.sdk;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
final class q implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ValueCallback f3808a;

    q(ValueCallback valueCallback) {
        this.f3808a = valueCallback;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        ValueCallback valueCallback = this.f3808a;
        if (valueCallback != null) {
            valueCallback.onReceiveValue("TbsReaderDialogClosed");
        }
    }
}
