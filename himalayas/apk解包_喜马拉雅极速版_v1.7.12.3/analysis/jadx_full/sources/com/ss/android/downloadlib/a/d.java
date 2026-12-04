package com.ss.android.downloadlib.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private static volatile d bcG;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f3174b = null;

    public static d Cy() {
        if (bcG == null) {
            synchronized (d.class) {
                if (bcG == null) {
                    bcG = new d();
                }
            }
        }
        return bcG;
    }

    public void a(Context context, final com.ss.android.socialbase.downloader.f.c cVar) {
        if (b()) {
            try {
                File file = new File(cVar.k(), cVar.h());
                if (file.isFile() && file.exists()) {
                    file.delete();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (this.f3174b == null) {
                this.f3174b = new Handler(Looper.getMainLooper());
            }
            com.ss.android.socialbase.downloader.downloader.f.bq(context).i(cVar.g());
            this.f3174b.post(new Runnable() { // from class: com.ss.android.downloadlib.a.d.1
                @Override // java.lang.Runnable
                public void run() {
                    f fVarDR;
                    k.CH().a(k.a(), "下载失败，请重试！", null, 0);
                    com.ss.android.socialbase.downloader.f.c cVar2 = cVar;
                    if (cVar2 == null || TextUtils.isEmpty(cVar2.j()) || (fVarDR = com.ss.android.downloadlib.f.CT().dR(cVar.j())) == null) {
                        return;
                    }
                    fVarDR.e();
                }
            });
        }
    }

    public boolean b() {
        return k.h().optInt("forbid_invalidte_download_file_install", 0) == 1;
    }
}
