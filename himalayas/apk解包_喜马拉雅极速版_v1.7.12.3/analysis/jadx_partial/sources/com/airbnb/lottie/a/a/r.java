package com.airbnb.lottie.a.a;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class r implements b, com.airbnb.lottie.a.b.a.InterfaceC0039a {
    private final List<com.airbnb.lottie.a.b.a.InterfaceC0039a> awu = new ArrayList();
    private final com.airbnb.lottie.c.b.q.a awv;
    private final com.airbnb.lottie.a.b.a<?, Float> aww;
    private final com.airbnb.lottie.a.b.a<?, Float> awx;
    private final com.airbnb.lottie.a.b.a<?, Float> awy;
    private final String name;

    @Override // com.airbnb.lottie.a.a.b
    public void c(List<b> list, List<b> list2) {
    }

    public r(com.airbnb.lottie.c.c.a aVar, com.airbnb.lottie.c.b.q qVar) {
        this.name = qVar.getName();
        this.awv = qVar.rW();
        this.aww = qVar.tn().sw();
        this.awx = qVar.tm().sw();
        this.awy = qVar.te().sw();
        aVar.a(this.aww);
        aVar.a(this.awx);
        aVar.a(this.awy);
        this.aww.b(this);
        this.awx.b(this);
        this.awy.b(this);
    }

    @Override // com.airbnb.lottie.a.b.a.InterfaceC0039a
    public void rN() {
        for (int i = 0; i < this.awu.size(); i++) {
            this.awu.get(i).rN();
        }
    }

    @Override // com.airbnb.lottie.a.a.b
    public String getName() {
        return this.name;
    }

    void a(com.airbnb.lottie.a.b.a.InterfaceC0039a interfaceC0039a) {
        this.awu.add(interfaceC0039a);
    }

    com.airbnb.lottie.c.b.q.a rW() {
        return this.awv;
    }

    public com.airbnb.lottie.a.b.a<?, Float> rX() {
        return this.aww;
    }

    public com.airbnb.lottie.a.b.a<?, Float> rY() {
        return this.awx;
    }

    public com.airbnb.lottie.a.b.a<?, Float> rZ() {
        return this.awy;
    }
}
