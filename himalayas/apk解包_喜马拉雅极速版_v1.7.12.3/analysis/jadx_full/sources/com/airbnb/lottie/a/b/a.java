package com.airbnb.lottie.a.b;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<K, A> {
    private final List<? extends com.airbnb.lottie.g.a<K>> awA;
    protected com.airbnb.lottie.g.c<A> awB;
    private com.airbnb.lottie.g.a<K> awC;
    final List<InterfaceC0039a> awu = new ArrayList();
    private boolean awz = false;
    private float atN = 0.0f;

    /* JADX INFO: renamed from: com.airbnb.lottie.a.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC0039a {
        void rN();
    }

    abstract A a(com.airbnb.lottie.g.a<K> aVar, float f);

    a(List<? extends com.airbnb.lottie.g.a<K>> list) {
        this.awA = list;
    }

    public void sa() {
        this.awz = true;
    }

    public void b(InterfaceC0039a interfaceC0039a) {
        this.awu.add(interfaceC0039a);
    }

    public void setProgress(float f) {
        if (f < se()) {
            f = se();
        } else if (f > sf()) {
            f = sf();
        }
        if (f == this.atN) {
            return;
        }
        this.atN = f;
        rJ();
    }

    public void rJ() {
        for (int i = 0; i < this.awu.size(); i++) {
            this.awu.get(i).rN();
        }
    }

    private com.airbnb.lottie.g.a<K> sb() {
        com.airbnb.lottie.g.a<K> aVar = this.awC;
        if (aVar != null && aVar.ab(this.atN)) {
            return this.awC;
        }
        List<? extends com.airbnb.lottie.g.a<K>> list = this.awA;
        com.airbnb.lottie.g.a<K> aVar2 = list.get(list.size() - 1);
        if (this.atN < aVar2.tu()) {
            for (int size = this.awA.size() - 1; size >= 0; size--) {
                aVar2 = this.awA.get(size);
                if (aVar2.ab(this.atN)) {
                    break;
                }
            }
        }
        this.awC = aVar2;
        return aVar2;
    }

    float sc() {
        if (this.awz) {
            return 0.0f;
        }
        com.airbnb.lottie.g.a<K> aVarSb = sb();
        if (aVarSb.ua()) {
            return 0.0f;
        }
        return (this.atN - aVarSb.tu()) / (aVarSb.sf() - aVarSb.tu());
    }

    private float sd() {
        com.airbnb.lottie.g.a<K> aVarSb = sb();
        if (aVarSb.ua()) {
            return 0.0f;
        }
        return aVarSb.aAU.getInterpolation(sc());
    }

    private float se() {
        if (this.awA.isEmpty()) {
            return 0.0f;
        }
        return this.awA.get(0).tu();
    }

    float sf() {
        if (this.awA.isEmpty()) {
            return 1.0f;
        }
        List<? extends com.airbnb.lottie.g.a<K>> list = this.awA;
        return list.get(list.size() - 1).sf();
    }

    public A getValue() {
        return a(sb(), sd());
    }

    public float getProgress() {
        return this.atN;
    }

    public void a(com.airbnb.lottie.g.c<A> cVar) {
        com.airbnb.lottie.g.c<A> cVar2 = this.awB;
        if (cVar2 != null) {
            cVar2.b(null);
        }
        this.awB = cVar;
        if (cVar != null) {
            cVar.b(this);
        }
    }
}
