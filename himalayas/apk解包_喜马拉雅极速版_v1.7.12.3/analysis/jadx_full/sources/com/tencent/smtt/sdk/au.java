package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Build;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
class au extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f3725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Context f3726b;
    final /* synthetic */ aq c;

    au(aq aqVar, Context context, Context context2) {
        this.c = aqVar;
        this.f3725a = context;
        this.f3726b = context2;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        File fileQ;
        TbsLog.i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp thread start");
        try {
            if (this.f3725a == null) {
                fileQ = new File(TbsShareManager.getHostCorePathAppDefined());
            } else if (TbsShareManager.isThirdPartyApp(this.f3726b) && TbsShareManager.c(this.f3726b) != null && TbsShareManager.c(this.f3726b).contains("decouple")) {
                fileQ = this.c.p(this.f3725a);
            } else {
                aq aqVar = this.c;
                Context context = this.f3725a;
                fileQ = aqVar.q(context);
            }
            File fileQ2 = this.c.q(this.f3726b);
            int i = Build.VERSION.SDK_INT;
            if (i != 19 && i < 21) {
                com.tencent.smtt.utils.k.a(fileQ, fileQ2, new av(this));
            }
            com.tencent.smtt.utils.k.a(fileQ, fileQ2, new aw(this));
            TbsLog.i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp thread done");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
