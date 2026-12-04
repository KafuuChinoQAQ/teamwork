package com.ximalaya.ting.android.host.manager.l;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static volatile b cca;
    private List<com.ximalaya.ting.android.host.manager.l.a.g> ccb = new ArrayList();

    private b() {
    }

    public static b VT() {
        if (cca == null) {
            synchronized (b.class) {
                if (cca == null) {
                    cca = new b();
                }
            }
        }
        return cca;
    }

    public void VU() {
        for (int i = 0; i < this.ccb.size(); i++) {
            com.ximalaya.ting.android.host.manager.l.a.g gVar = this.ccb.get(i);
            if (gVar != null) {
                gVar.VU();
            }
        }
    }

    public void kt(int i) {
        for (int i2 = 0; i2 < this.ccb.size(); i2++) {
            com.ximalaya.ting.android.host.manager.l.a.g gVar = this.ccb.get(i2);
            if (gVar != null) {
                gVar.kt(i);
            }
        }
    }

    public void a(com.ximalaya.ting.android.host.manager.l.a.g gVar) {
        if (gVar == null || this.ccb.contains(gVar)) {
            return;
        }
        this.ccb.add(gVar);
    }

    public void b(com.ximalaya.ting.android.host.manager.l.a.g gVar) {
        if (gVar != null && this.ccb.contains(gVar)) {
            this.ccb.remove(gVar);
        }
    }
}
