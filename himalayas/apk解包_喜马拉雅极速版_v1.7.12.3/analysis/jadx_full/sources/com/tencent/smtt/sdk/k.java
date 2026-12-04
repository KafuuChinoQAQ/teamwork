package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.smtt.utils.TbsLog;

/* JADX INFO: loaded from: classes.dex */
final class k extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ QbSdk.PreInitCallback f3800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Context f3801b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    k(Looper looper, QbSdk.PreInitCallback preInitCallback, Context context) {
        super(looper);
        this.f3800a = preInitCallback;
        this.f3801b = context;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        QbSdk.PreInitCallback preInitCallback;
        boolean z;
        cb cbVarC;
        switch (message.what) {
            case 1:
                boolean unused = QbSdk.B = TbsExtensionFunctionManager.getInstance().canUseFunction(this.f3801b, TbsExtensionFunctionManager.DISABLE_UNPREINIT);
                if (QbSdk.j && (cbVarC = ca.a().c()) != null) {
                    cbVarC.a(this.f3801b);
                }
                preInitCallback = this.f3800a;
                if (preInitCallback != null) {
                    z = true;
                    preInitCallback.onViewInitFinished(z);
                }
                TbsLog.writeLogToDisk();
                break;
            case 2:
                preInitCallback = this.f3800a;
                if (preInitCallback != null) {
                    z = false;
                    preInitCallback.onViewInitFinished(z);
                }
                TbsLog.writeLogToDisk();
                break;
            case 3:
                QbSdk.PreInitCallback preInitCallback2 = this.f3800a;
                if (preInitCallback2 != null) {
                    preInitCallback2.onCoreInitFinished();
                }
                break;
        }
    }
}
