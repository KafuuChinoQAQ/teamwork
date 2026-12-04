package com.ss.android.downloadlib;

import android.content.SharedPreferences;
import android.util.SparseArray;
import com.ss.android.downloadlib.a.k;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadPoolExecutor f3191a;

    private static class a {
        private static c bdp = new c();
    }

    public static c CP() {
        return a.bdp;
    }

    private c() {
        this.f3191a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new com.ss.android.socialbase.downloader.i.a(g.class.getName() + "-ThreadPool"));
    }

    public void a(Runnable runnable) {
        try {
            this.f3191a.submit(runnable);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public ThreadPoolExecutor CQ() {
        return this.f3191a;
    }

    public void c() {
        a(new Runnable() { // from class: com.ss.android.downloadlib.c.1
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // java.lang.Runnable
            public void run() {
                synchronized (c.class) {
                    try {
                        for (String str : new String[]{"sp_ad_download_event", "sp_download_finish_cache", "sp_delay_operation_info", "sp_ttdownloader_md5", "sp_name_installed_app", "misc_config", "sp_ad_install_back_dialog", "sp_appdownloader"}) {
                            SharedPreferences sharedPreferences = k.a().getSharedPreferences(str, 0);
                            if (sharedPreferences != null) {
                                sharedPreferences.edit().clear().apply();
                            }
                        }
                        com.ss.android.socialbase.downloader.downloader.k kVarDI = com.ss.android.socialbase.downloader.downloader.b.DI();
                        if (!(kVarDI instanceof com.ss.android.socialbase.downloader.impls.d)) {
                            return;
                        }
                        SparseArray<com.ss.android.socialbase.downloader.f.c> sparseArrayFI = ((com.ss.android.socialbase.downloader.impls.d) kVarDI).FG().FI();
                        for (int size = sparseArrayFI.size() - 1; size >= 0; size--) {
                            com.ss.android.socialbase.downloader.f.c cVar = sparseArrayFI.get(sparseArrayFI.keyAt(size));
                            if (cVar != null) {
                                com.ss.android.socialbase.downloader.downloader.f.bq(k.a()).i(cVar.g());
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        });
    }
}
