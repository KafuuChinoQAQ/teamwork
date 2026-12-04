package com.airbnb.lottie.a.a;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e implements j, l, com.airbnb.lottie.a.b.a.InterfaceC0039a {
    private final com.airbnb.lottie.g atD;
    private r avL;
    private final com.airbnb.lottie.a.b.a<?, PointF> avP;
    private final com.airbnb.lottie.a.b.a<?, PointF> avQ;
    private final com.airbnb.lottie.c.b.a avR;
    private boolean avS;
    private final Path avy = new Path();
    private final String name;

    public e(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar, com.airbnb.lottie.c.b.a aVar2) {
        this.name = aVar2.getName();
        this.atD = gVar;
        this.avP = aVar2.sG().sw();
        this.avQ = aVar2.sz().sw();
        this.avR = aVar2;
        aVar.a(this.avP);
        aVar.a(this.avQ);
        this.avP.b(this);
        this.avQ.b(this);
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

    @Override // com.airbnb.lottie.a.a.b
    public String getName() {
        return this.name;
    }

    @Override // com.airbnb.lottie.a.a.l
    public Path getPath() {
        if (this.avS) {
            return this.avy;
        }
        this.avy.reset();
        PointF value = this.avP.getValue();
        float f = value.x / 2.0f;
        float f2 = value.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.avy.reset();
        if (this.avR.sH()) {
            float f5 = -f2;
            this.avy.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.avy.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.avy.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.avy.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.avy.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.avy.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.avy.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.avy.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.avy.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.avy.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF value2 = this.avQ.getValue();
        this.avy.offset(value2.x, value2.y);
        this.avy.close();
        com.airbnb.lottie.f.f.a(this.avy, this.avL);
        this.avS = true;
        return this.avy;
    }

    @Override // com.airbnb.lottie.c.f
    public void a(com.airbnb.lottie.c.e eVar, int i, List<com.airbnb.lottie.c.e> list, com.airbnb.lottie.c.e eVar2) {
        com.airbnb.lottie.f.e.a(eVar, i, list, eVar2, this);
    }

    @Override // com.airbnb.lottie.c.f
    public <T> void a(T t, com.airbnb.lottie.g.c<T> cVar) {
        if (t == com.airbnb.lottie.k.auQ) {
            this.avP.a(cVar);
        } else if (t == com.airbnb.lottie.k.auR) {
            this.avQ.a(cVar);
        }
    }
}
