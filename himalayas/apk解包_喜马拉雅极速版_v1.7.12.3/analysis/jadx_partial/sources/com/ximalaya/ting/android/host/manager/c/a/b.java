package com.ximalaya.ting.android.host.manager.c.a;

import com.ximalaya.ting.android.host.MainApplication;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static e bZb;

    public static e TM() {
        if (bZb == null) {
            synchronized (b.class) {
                if (bZb == null) {
                    d dVar = new d();
                    if (dVar.dk(MainApplication.getMyApplicationContext())) {
                        bZb = dVar;
                    } else {
                        c cVar = new c();
                        if (cVar.dk(MainApplication.getMyApplicationContext())) {
                            bZb = cVar;
                        } else {
                            bZb = new a();
                        }
                    }
                }
            }
        }
        return bZb;
    }
}
