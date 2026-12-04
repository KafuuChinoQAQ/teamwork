package com.airbnb.lottie.a.a;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class n implements j, l, com.airbnb.lottie.a.b.a.InterfaceC0039a {
    private final com.airbnb.lottie.g atD;
    private r avL;
    private final com.airbnb.lottie.a.b.a<?, PointF> avP;
    private final com.airbnb.lottie.a.b.a<?, PointF> avQ;
    private boolean avS;
    private final com.airbnb.lottie.a.b.a<?, Float> awo;
    private final String name;
    private final Path avy = new Path();
    private final RectF avA = new RectF();

    @Override // com.airbnb.lottie.c.f
    public <T> void a(T t, com.airbnb.lottie.g.c<T> cVar) {
    }

    public n(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar, com.airbnb.lottie.c.b.j jVar) {
        this.name = jVar.getName();
        this.atD = gVar;
        this.avQ = jVar.sz().sw();
        this.avP = jVar.sG().sw();
        this.awo = jVar.tc().sw();
        aVar.a(this.avQ);
        aVar.a(this.avP);
        aVar.a(this.awo);
        this.avQ.b(this);
        this.avP.b(this);
        this.awo.b(this);
    }

    @Override // com.airbnb.lottie.a.a.b
    public String getName() {
        return this.name;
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
        PointF value = this.avP.getValue();
        float f = value.x / 2.0f;
        float f2 = value.y / 2.0f;
        com.airbnb.lottie.a.b.a<?, Float> aVar = this.awo;
        float fFloatValue = aVar == null ? 0.0f : aVar.getValue().floatValue();
        float fMin = Math.min(f, f2);
        if (fFloatValue > fMin) {
            fFloatValue = fMin;
        }
        PointF value2 = this.avQ.getValue();
        this.avy.moveTo(value2.x + f, (value2.y - f2) + fFloatValue);
        this.avy.lineTo(value2.x + f, (value2.y + f2) - fFloatValue);
        if (fFloatValue > 0.0f) {
            float f3 = fFloatValue * 2.0f;
            this.avA.set((value2.x + f) - f3, (value2.y + f2) - f3, value2.x + f, value2.y + f2);
            this.avy.arcTo(this.avA, 0.0f, 90.0f, false);
        }
        this.avy.lineTo((value2.x - f) + fFloatValue, value2.y + f2);
        if (fFloatValue > 0.0f) {
            float f4 = fFloatValue * 2.0f;
            this.avA.set(value2.x - f, (value2.y + f2) - f4, (value2.x - f) + f4, value2.y + f2);
            this.avy.arcTo(this.avA, 90.0f, 90.0f, false);
        }
        this.avy.lineTo(value2.x - f, (value2.y - f2) + fFloatValue);
        if (fFloatValue > 0.0f) {
            float f5 = fFloatValue * 2.0f;
            this.avA.set(value2.x - f, value2.y - f2, (value2.x - f) + f5, (value2.y - f2) + f5);
            this.avy.arcTo(this.avA, 180.0f, 90.0f, false);
        }
        this.avy.lineTo((value2.x + f) - fFloatValue, value2.y - f2);
        if (fFloatValue > 0.0f) {
            float f6 = fFloatValue * 2.0f;
            this.avA.set((value2.x + f) - f6, value2.y - f2, value2.x + f, (value2.y - f2) + f6);
            this.avy.arcTo(this.avA, 270.0f, 90.0f, false);
        }
        this.avy.close();
        com.airbnb.lottie.f.f.a(this.avy, this.avL);
        this.avS = true;
        return this.avy;
    }

    @Override // com.airbnb.lottie.c.f
    public void a(com.airbnb.lottie.c.e eVar, int i, List<com.airbnb.lottie.c.e> list, com.airbnb.lottie.c.e eVar2) {
        com.airbnb.lottie.f.e.a(eVar, i, list, eVar2, this);
    }
}
