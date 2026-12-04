package com.ximalaya.ting.android.downloadservice.a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.ximalaya.ting.android.downloadservice.base.IDownloadService;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static d bpY = null;
    private static String bpZ = "ximalaya.db";
    public static int bqa = 22;
    public static int bqb = 28;
    private static f.a bqc;

    public static synchronized f.a g(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            if (bqc == null) {
                bqc = new f.a(sQLiteDatabase, "newtrack");
            }
        }
        return bqc;
    }

    private static synchronized SQLiteDatabase getWritableDatabase() {
        return HP().getWritableDatabase();
    }

    public static SQLiteDatabase getDatabase() {
        return getWritableDatabase();
    }

    private static d HP() {
        if (bpY == null) {
            bpY = new d(((IDownloadService) com.ximalaya.ting.android.routeservice.a.arl().x(IDownloadService.class)).getContext(), bpZ, bqb);
        }
        return bpY;
    }

    public static void bG(Context context) {
        if (bpY == null) {
            bpY = new d(context, bpZ, null, bqb);
        }
    }
}
