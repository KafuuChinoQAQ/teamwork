package com.sina.util.dnscache.d.a;

import com.sina.util.dnscache.c.g;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b implements com.sina.util.dnscache.d.a {
    @Override // com.sina.util.dnscache.d.a
    public boolean isActivated() {
        return true;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.sina.util.dnscache.d.a
    public synchronized void g(ArrayList<g> arrayList) {
        float fMax = 0.0f;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                g gVar = arrayList.get(i);
                if (gVar.aWV != null && !gVar.aWV.equals("")) {
                    fMax = Math.max(fMax, Float.parseFloat(gVar.aWV));
                }
            } catch (Exception unused) {
                fMax = 0.0f;
            }
        }
        if (fMax == 0.0f) {
            return;
        }
        float fAF = AF() / fMax;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            g gVar2 = arrayList.get(i2);
            if (gVar2.aWV != null && !gVar2.aWV.equals("")) {
                gVar2.aXd += Float.parseFloat(gVar2.aWV) * fAF;
            }
        }
    }

    public float AF() {
        return com.sina.util.dnscache.d.c.aXB;
    }
}
