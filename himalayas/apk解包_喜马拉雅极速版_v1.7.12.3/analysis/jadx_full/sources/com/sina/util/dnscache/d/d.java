package com.sina.util.dnscache.d;

import com.sina.util.dnscache.g;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class d implements b {
    public static boolean aXG = true;
    private static volatile d aXH;

    public static d AE() {
        if (aXH == null) {
            synchronized (d.class) {
                if (aXH == null) {
                    aXH = new d();
                }
            }
        }
        return aXH;
    }

    private d() {
    }

    @Override // com.sina.util.dnscache.d.b
    public String[] e(com.sina.util.dnscache.c.d dVar) {
        if (dVar.aWN.size() > 1) {
            if (aXG) {
                c.AD().g(dVar.aWN);
            } else {
                g.f(dVar.aWN);
            }
        }
        return i(dVar.aWN);
    }

    public String[] i(ArrayList<com.sina.util.dnscache.c.g> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return null;
        }
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null) {
                strArr[i] = arrayList.get(i).ip;
            }
        }
        return strArr;
    }
}
