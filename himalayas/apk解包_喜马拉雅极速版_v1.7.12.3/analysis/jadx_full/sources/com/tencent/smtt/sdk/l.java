package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Handler;
import com.tencent.smtt.utils.TbsLog;

/* JADX INFO: loaded from: classes.dex */
final class l extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f3802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Handler f3803b;

    l(Context context, Handler handler) {
        this.f3802a = context;
        this.f3803b = handler;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        int iA = aq.a().a(true, this.f3802a);
        TbsDownloader.setAppContext(this.f3802a);
        TbsLog.i("QbSdk", "QbSdk preinit ver is " + iA);
        if (iA == 0) {
            aq.a().b(this.f3802a, true);
        }
        TbsLog.i("QbSdk", "preInit -- prepare initAndLoadSo");
        s.a(true).a(this.f3802a, false, false);
        ca caVarA = ca.a();
        caVarA.a(this.f3802a);
        boolean zB = caVarA.b();
        this.f3803b.sendEmptyMessage(3);
        if (zB) {
            this.f3803b.sendEmptyMessage(1);
        } else {
            this.f3803b.sendEmptyMessage(2);
        }
    }
}
