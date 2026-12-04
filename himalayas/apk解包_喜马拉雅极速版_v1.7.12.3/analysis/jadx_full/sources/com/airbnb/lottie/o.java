package com.airbnb.lottie;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class o {
    private boolean enabled = false;
    private final Set<a> avr = new android.support.v4.f.b();
    private final Map<String, com.airbnb.lottie.f.d> avs = new HashMap();
    private final Comparator<android.support.v4.f.j<String, Float>> avt = new Comparator<android.support.v4.f.j<String, Float>>() { // from class: com.airbnb.lottie.o.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(android.support.v4.f.j<String, Float> jVar, android.support.v4.f.j<String, Float> jVar2) {
            float fFloatValue = jVar.second.floatValue();
            float fFloatValue2 = jVar2.second.floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    };

    public interface a {
        void V(float f);
    }

    void setEnabled(boolean z) {
        this.enabled = z;
    }

    public void c(String str, float f) {
        if (this.enabled) {
            com.airbnb.lottie.f.d dVar = this.avs.get(str);
            if (dVar == null) {
                dVar = new com.airbnb.lottie.f.d();
                this.avs.put(str, dVar);
            }
            dVar.aa(f);
            if (str.equals("__container")) {
                Iterator<a> it = this.avr.iterator();
                while (it.hasNext()) {
                    it.next().V(f);
                }
            }
        }
    }
}
