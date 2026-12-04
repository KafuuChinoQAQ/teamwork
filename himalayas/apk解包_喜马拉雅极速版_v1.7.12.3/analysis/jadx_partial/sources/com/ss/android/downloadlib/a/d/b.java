package com.ss.android.downloadlib.a.d;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.downloadlib.a.k;
import com.ss.android.socialbase.downloader.downloader.f;
import com.ss.android.socialbase.downloader.f.c;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static volatile b bcJ;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f3175b = 0;
    private HashMap<String, Integer> c = new HashMap<>();

    public static b Cz() {
        if (bcJ == null) {
            synchronized (b.class) {
                if (bcJ == null) {
                    bcJ = new b();
                }
            }
        }
        return bcJ;
    }

    public void a(c cVar) {
        if (cVar != null && System.currentTimeMillis() - this.f3175b >= 600000) {
            this.f3175b = System.currentTimeMillis();
            com.ss.android.downloadlib.d.b.a(new a(), cVar);
        }
    }

    public static void a(com.ss.android.b.a.b.a aVar, Context context) {
        c cVarGV;
        if (context == null || aVar == null || aVar.a() <= 0 || (cVarGV = f.bq(context).gV((int) aVar.k())) == null) {
            return;
        }
        b(cVarGV);
    }

    public static void b(c cVar) {
        if (k.h().optInt("delete_file_after_install", 0) == 0 || cVar == null) {
            return;
        }
        try {
            String str = cVar.k() + File.separator + cVar.h();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            File file = new File(str);
            if (file.isFile() && file.exists()) {
                file.delete();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
