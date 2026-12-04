package com.tencent.smtt.sdk;

import com.tencent.smtt.utils.TbsLog;

/* JADX INFO: loaded from: classes.dex */
final class by extends Thread {
    by() {
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        if (WebView.j == null) {
            TbsLog.d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--mAppContext == null");
            return;
        }
        s sVarA = s.a(true);
        if (s.f3809a) {
            TbsLog.d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--needReboot = true");
            return;
        }
        am amVarA = am.a(WebView.j);
        int iC = amVarA.c();
        TbsLog.d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--installStatus = " + iC);
        if (iC == 2) {
            TbsLog.d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--install setTbsNeedReboot true");
            sVarA.a(String.valueOf(amVarA.b()));
            sVarA.b(true);
            return;
        }
        int iB = amVarA.b("copy_status");
        TbsLog.d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--copyStatus = " + iB);
        if (iB == 1) {
            TbsLog.d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--copy setTbsNeedReboot true");
            sVarA.a(String.valueOf(amVarA.c("copy_core_ver")));
            sVarA.b(true);
        } else {
            if (ca.a().b()) {
                return;
            }
            if (iC == 3 || iB == 3) {
                TbsLog.d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--setTbsNeedReboot true");
                sVarA.a(String.valueOf(s.d()));
                sVarA.b(true);
            }
        }
    }
}
