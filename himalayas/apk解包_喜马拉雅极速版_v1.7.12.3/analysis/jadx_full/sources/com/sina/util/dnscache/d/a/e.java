package com.sina.util.dnscache.d.a;

import com.sina.util.dnscache.c.g;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class e implements com.sina.util.dnscache.d.a {
    @Override // com.sina.util.dnscache.d.a
    public boolean isActivated() {
        return true;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.sina.util.dnscache.d.a
    public synchronized void g(ArrayList<g> arrayList) {
        float fAF = AF() / 1440.0f;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                g gVar = arrayList.get(i);
                if (gVar.aXb != null && !gVar.aXb.equals("")) {
                    float fCurrentTimeMillis = ((System.currentTimeMillis() - Long.parseLong(gVar.aXb)) / 1000) / 60;
                    if (fCurrentTimeMillis <= 1440.0f) {
                        gVar.aXd += AF() - (fCurrentTimeMillis * fAF);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public float AF() {
        return com.sina.util.dnscache.d.c.aXE;
    }
}
