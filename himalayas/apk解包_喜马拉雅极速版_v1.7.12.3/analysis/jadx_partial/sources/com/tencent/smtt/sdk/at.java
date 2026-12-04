package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
class at extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ aq f3724a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    at(aq aqVar, Looper looper) {
        super(looper);
        this.f3724a = aqVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws Throwable {
        QbSdk.setTBSInstallingStatus(true);
        switch (message.what) {
            case 1:
                TbsLog.i("TbsInstaller", "TbsInstaller--handleMessage--MSG_INSTALL_TBS_CORE");
                Object[] objArr = (Object[]) message.obj;
                this.f3724a.b((Context) objArr[0], (String) objArr[1], ((Integer) objArr[2]).intValue());
                break;
            case 2:
                TbsLog.i("TbsInstaller", "TbsInstaller--handleMessage--MSG_COPY_TBS_CORE");
                Object[] objArr2 = (Object[]) message.obj;
                this.f3724a.a((Context) objArr2[0], (Context) objArr2[1], ((Integer) objArr2[2]).intValue());
                break;
            case 3:
                TbsLog.i("TbsInstaller", "TbsInstaller--handleMessage--MSG_INSTALL_TBS_CORE_EX");
                Object[] objArr3 = (Object[]) message.obj;
                this.f3724a.b((Context) objArr3[0], (Bundle) objArr3[1]);
                break;
            case 4:
                TbsLog.i("TbsInstaller", "TbsInstaller--handleMessage--MSG_UNZIP_TBS_CORE");
                Object[] objArr4 = (Object[]) message.obj;
                this.f3724a.b((Context) objArr4[0], (File) objArr4[1], ((Integer) objArr4[2]).intValue());
                QbSdk.setTBSInstallingStatus(false);
                super.handleMessage(message);
                break;
        }
    }
}
