package com.ss.android.socialbase.downloader.notification;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import com.ss.android.socialbase.downloader.downloader.f;
import com.ss.android.socialbase.downloader.downloader.k;
import com.ss.android.socialbase.downloader.f.c;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static volatile b biT;
    private static final Object c = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<String> f3334b = new HashSet();
    private final SparseArray<a> bgE = new SparseArray<>();

    static boolean b(int i) {
        return i == 1 || i == 3;
    }

    private b() {
    }

    public static b FL() {
        if (biT == null) {
            synchronized (b.class) {
                if (biT == null) {
                    biT = new b();
                }
            }
        }
        return biT;
    }

    public void a(int i) {
        c cVarGV = f.bq(com.ss.android.socialbase.downloader.downloader.b.DQ()).gV(i);
        if (cVarGV == null) {
            return;
        }
        a(cVarGV);
        b(cVarGV);
    }

    void a(c cVar) {
        k kVarDI = com.ss.android.socialbase.downloader.downloader.b.DI();
        if (kVarDI != null && cVar.EX()) {
            cVar.c(3);
            try {
                kVarDI.c(cVar);
            } catch (SQLiteException e) {
                e.printStackTrace();
            }
        }
    }

    void b(c cVar) {
        if (t(cVar)) {
            f(cVar.g());
        }
    }

    static boolean t(c cVar) {
        return cVar.EX() && b(cVar.EF());
    }

    public void a(int i, int i2, Notification notification) {
        Context contextDQ = com.ss.android.socialbase.downloader.downloader.b.DQ();
        if (contextDQ == null || i == 0 || notification == null) {
            return;
        }
        try {
            Intent intent = new Intent(contextDQ, (Class<?>) DownloadNotificationService.class);
            intent.setAction("android.ss.intent.action.DOWNLOAD_NOTIFICATION_NOTIFY");
            intent.putExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA", notification);
            intent.putExtra("DOWNLOAD_NOTIFICATION_EXTRA_STATUS", i2);
            intent.putExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA_ID", i);
            contextDQ.startService(intent);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void c(int i) {
        Context contextDQ = com.ss.android.socialbase.downloader.downloader.b.DQ();
        if (contextDQ == null || i == 0) {
            return;
        }
        try {
            Intent intent = new Intent(contextDQ, (Class<?>) DownloadNotificationService.class);
            intent.setAction("android.ss.intent.action.DOWNLOAD_NOTIFICATION_CANCEL");
            intent.putExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA_ID", i);
            contextDQ.startService(intent);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void a(a aVar) {
        if (aVar == null) {
            return;
        }
        synchronized (this.bgE) {
            this.bgE.put(aVar.a(), aVar);
        }
    }

    public a hG(int i) {
        a aVar;
        if (i == 0) {
            return null;
        }
        synchronized (this.bgE) {
            aVar = this.bgE.get(i);
            if (aVar != null) {
                this.bgE.remove(i);
                com.ss.android.socialbase.downloader.e.a.a("removeNotificationId " + i);
            }
        }
        return aVar;
    }

    public a hH(int i) {
        a aVar;
        if (i == 0) {
            return null;
        }
        synchronized (this.bgE) {
            aVar = this.bgE.get(i);
        }
        return aVar;
    }

    public void f(int i) {
        hG(i);
        if (i != 0) {
            FL().c(i);
        }
    }
}
