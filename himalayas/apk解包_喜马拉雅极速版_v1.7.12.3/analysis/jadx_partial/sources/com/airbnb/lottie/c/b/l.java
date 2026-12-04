package com.airbnb.lottie.c.b;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class l {
    private final List<com.airbnb.lottie.c.a> ayI = new ArrayList();
    private PointF ayJ;
    private boolean closed;

    public l(PointF pointF, boolean z, List<com.airbnb.lottie.c.a> list) {
        this.ayJ = pointF;
        this.closed = z;
        this.ayI.addAll(list);
    }

    public l() {
    }

    private void A(float f, float f2) {
        if (this.ayJ == null) {
            this.ayJ = new PointF();
        }
        this.ayJ.set(f, f2);
    }

    public PointF tg() {
        return this.ayJ;
    }

    public boolean isClosed() {
        return this.closed;
    }

    public List<com.airbnb.lottie.c.a> th() {
        return this.ayI;
    }

    public void a(l lVar, l lVar2, float f) {
        if (this.ayJ == null) {
            this.ayJ = new PointF();
        }
        this.closed = lVar.isClosed() || lVar2.isClosed();
        if (lVar.th().size() != lVar2.th().size()) {
            com.airbnb.lottie.d.ar("Curves must have the same number of control points. Shape 1: " + lVar.th().size() + "\tShape 2: " + lVar2.th().size());
        }
        if (this.ayI.isEmpty()) {
            int iMin = Math.min(lVar.th().size(), lVar2.th().size());
            for (int i = 0; i < iMin; i++) {
                this.ayI.add(new com.airbnb.lottie.c.a());
            }
        }
        PointF pointFTg = lVar.tg();
        PointF pointFTg2 = lVar2.tg();
        A(com.airbnb.lottie.f.e.a(pointFTg.x, pointFTg2.x, f), com.airbnb.lottie.f.e.a(pointFTg.y, pointFTg2.y, f));
        for (int size = this.ayI.size() - 1; size >= 0; size--) {
            com.airbnb.lottie.c.a aVar = lVar.th().get(size);
            com.airbnb.lottie.c.a aVar2 = lVar2.th().get(size);
            PointF pointFSn = aVar.sn();
            PointF pointFSo = aVar.so();
            PointF pointFSp = aVar.sp();
            PointF pointFSn2 = aVar2.sn();
            PointF pointFSo2 = aVar2.so();
            PointF pointFSp2 = aVar2.sp();
            this.ayI.get(size).x(com.airbnb.lottie.f.e.a(pointFSn.x, pointFSn2.x, f), com.airbnb.lottie.f.e.a(pointFSn.y, pointFSn2.y, f));
            this.ayI.get(size).y(com.airbnb.lottie.f.e.a(pointFSo.x, pointFSo2.x, f), com.airbnb.lottie.f.e.a(pointFSo.y, pointFSo2.y, f));
            this.ayI.get(size).z(com.airbnb.lottie.f.e.a(pointFSp.x, pointFSp2.x, f), com.airbnb.lottie.f.e.a(pointFSp.y, pointFSp2.y, f));
        }
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.ayI.size() + "closed=" + this.closed + '}';
    }
}
