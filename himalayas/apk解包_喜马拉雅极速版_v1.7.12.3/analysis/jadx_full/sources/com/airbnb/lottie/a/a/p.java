package com.airbnb.lottie.a.a;

import android.graphics.Path;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class p implements l, com.airbnb.lottie.a.b.a.InterfaceC0039a {
    private final com.airbnb.lottie.g atD;
    private r avL;
    private boolean avS;
    private final Path avy = new Path();
    private final com.airbnb.lottie.a.b.a<?, Path> awt;
    private final String name;

    public p(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar, com.airbnb.lottie.c.b.o oVar) {
        this.name = oVar.getName();
        this.atD = gVar;
        this.awt = oVar.tj().sw();
        aVar.a(this.awt);
        this.awt.b(this);
    }

    @Override // com.airbnb.lottie.a.b.a.InterfaceC0039a
    public void rN() {
        invalidate();
    }

    private void invalidate() {
        this.avS = false;
        this.atD.invalidateSelf();
    }

    @Override // com.airbnb.lottie.a.a.b
    public void c(List<b> list, List<b> list2) {
        for (int i = 0; i < list.size(); i++) {
            b bVar = list.get(i);
            if (bVar instanceof r) {
                r rVar = (r) bVar;
                if (rVar.rW() == com.airbnb.lottie.c.b.q.a.Simultaneously) {
                    this.avL = rVar;
                    this.avL.a(this);
                }
            }
        }
    }

    @Override // com.airbnb.lottie.a.a.l
    public Path getPath() {
        if (this.avS) {
            return this.avy;
        }
        this.avy.reset();
        this.avy.set(this.awt.getValue());
        this.avy.setFillType(Path.FillType.EVEN_ODD);
        com.airbnb.lottie.f.f.a(this.avy, this.avL);
        this.avS = true;
        return this.avy;
    }

    @Override // com.airbnb.lottie.a.a.b
    public String getName() {
        return this.name;
    }
}
