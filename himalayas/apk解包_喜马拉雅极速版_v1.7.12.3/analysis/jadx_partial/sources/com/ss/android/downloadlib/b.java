package com.ss.android.downloadlib;

import android.text.TextUtils;
import com.ss.android.downloadlib.a.k;
import com.ss.android.downloadlib.d.h;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b implements com.ss.android.socialbase.appdownloader.b.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f3186a = "b";

    @Override // com.ss.android.socialbase.appdownloader.b.g
    public void a(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar, int i) {
        if (cVar == null) {
            return;
        }
        try {
            if (i == -1 && aVar != null) {
                String strY = cVar.y();
                if (!TextUtils.isEmpty(strY)) {
                    long jD = h.d(new JSONObject(strY), "extra");
                    if (jD > 0) {
                        a.Cs().a(jD, aVar.a(), h.a(aVar.getMessage(), k.h().optInt("exception_msg_length", TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE)), cVar.ET(), cVar);
                        if (h.a(aVar)) {
                            a(cVar);
                        }
                    }
                }
                f.CT().a(cVar, aVar, "");
                com.ss.android.downloadlib.d.g.b(f3186a, "onAppDownloadMonitorSend, downloadUrl: " + cVar.j() + " fail status:" + aVar.a() + ", fail message:" + aVar.b(), null);
                return;
            }
            if (i == -3) {
                com.ss.android.downloadlib.d.g.a(f3186a, "onAppDownloadMonitorSend, download success start", null);
                if (cVar.EG()) {
                    com.ss.android.downloadlib.d.g.a(f3186a, "onAppDownloadMonitorSend, download success canShowNotification", null);
                    return;
                }
                String strY2 = cVar.y();
                if (!TextUtils.isEmpty(strY2)) {
                    long jD2 = h.d(new JSONObject(strY2), "extra");
                    com.ss.android.downloadlib.d.g.a(f3186a, "onAppDownloadMonitorSend, download success step url: " + cVar.j() + ", adId: " + jD2, null);
                    if (jD2 > 0) {
                        a.a(cVar, jD2);
                        a.Cs().a(jD2);
                        a(Long.valueOf(jD2), cVar);
                    }
                }
                f.CT().a(cVar, "");
                com.ss.android.downloadlib.d.g.a(f3186a, "onAppDownloadMonitorSend, download success: " + cVar.j(), null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            com.ss.android.downloadlib.d.g.c(f3186a, "onAppDownloadMonitorSend, exception: " + e.getMessage(), null);
        }
    }

    private void a(com.ss.android.socialbase.downloader.f.c cVar) {
        if (k.h().optInt("exec_clear_space_switch", 0) == 0) {
            return;
        }
        com.ss.android.downloadlib.a.d.b.Cz().a(cVar);
    }

    private void a(Long l, com.ss.android.socialbase.downloader.f.c cVar) {
        String strP = h.P(k.a(), cVar.k() + File.separator + cVar.h());
        if (TextUtils.isEmpty(strP)) {
            strP = "";
        }
        com.ss.android.downloadlib.c.a.CR().a(l, strP);
    }
}
