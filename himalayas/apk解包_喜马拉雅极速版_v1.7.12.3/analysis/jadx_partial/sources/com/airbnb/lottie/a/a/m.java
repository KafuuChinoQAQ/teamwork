package com.airbnb.lottie.a.a;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class m implements j, l, com.airbnb.lottie.a.b.a.InterfaceC0039a {
    private final com.airbnb.lottie.g atD;
    private r avL;
    private final com.airbnb.lottie.a.b.a<?, PointF> avQ;
    private boolean avS;
    private final Path avy = new Path();
    private final com.airbnb.lottie.c.b.i.a awg;
    private final com.airbnb.lottie.a.b.a<?, Float> awh;
    private final com.airbnb.lottie.a.b.a<?, Float> awi;
    private final com.airbnb.lottie.a.b.a<?, Float> awj;
    private final com.airbnb.lottie.a.b.a<?, Float> awk;
    private final com.airbnb.lottie.a.b.a<?, Float> awl;
    private final com.airbnb.lottie.a.b.a<?, Float> awm;
    private final String name;

    public m(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar, com.airbnb.lottie.c.b.i iVar) {
        this.atD = gVar;
        this.name = iVar.getName();
        this.awg = iVar.sW();
        this.awh = iVar.sX().sw();
        this.avQ = iVar.sz().sw();
        this.awi = iVar.sB().sw();
        this.awk = iVar.sZ().sw();
        this.awm = iVar.tb().sw();
        if (this.awg == com.airbnb.lottie.c.b.i.a.Star) {
            this.awj = iVar.sY().sw();
            this.awl = iVar.ta().sw();
        } else {
            this.awj = null;
            this.awl = null;
        }
        aVar.a(this.awh);
        aVar.a(this.avQ);
        aVar.a(this.awi);
        aVar.a(this.awk);
        aVar.a(this.awm);
        if (this.awg == com.airbnb.lottie.c.b.i.a.Star) {
            aVar.a(this.awj);
            aVar.a(this.awl);
        }
        this.awh.b(this);
        this.avQ.b(this);
        this.awi.b(this);
        this.awk.b(this);
        this.awm.b(this);
        if (this.awg == com.airbnb.lottie.c.b.i.a.Star) {
            this.awj.b(this);
            this.awl.b(this);
        }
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
        switch (this.awg) {
            case Star:
                rU();
                break;
            case Polygon:
                rV();
                break;
        }
        this.avy.close();
        com.airbnb.lottie.f.f.a(this.avy, this.avL);
        this.avS = true;
        return this.avy;
    }

    @Override // com.airbnb.lottie.a.a.b
    public String getName() {
        return this.name;
    }

    private void rU() {
        float f;
        float f2;
        float f3;
        float f4;
        double d;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float fFloatValue = this.awh.getValue().floatValue();
        com.airbnb.lottie.a.b.a<?, Float> aVar = this.awi;
        double radians = Math.toRadians((aVar == null ? 0.0d : aVar.getValue().floatValue()) - 90.0d);
        double d2 = fFloatValue;
        Double.isNaN(d2);
        float f11 = (float) (6.283185307179586d / d2);
        float f12 = f11 / 2.0f;
        float f13 = fFloatValue - ((int) fFloatValue);
        if (f13 != 0.0f) {
            double d3 = (1.0f - f13) * f12;
            Double.isNaN(d3);
            radians += d3;
        }
        float fFloatValue2 = this.awk.getValue().floatValue();
        float fFloatValue3 = this.awj.getValue().floatValue();
        com.airbnb.lottie.a.b.a<?, Float> aVar2 = this.awl;
        float fFloatValue4 = aVar2 != null ? aVar2.getValue().floatValue() / 100.0f : 0.0f;
        com.airbnb.lottie.a.b.a<?, Float> aVar3 = this.awm;
        float fFloatValue5 = aVar3 != null ? aVar3.getValue().floatValue() / 100.0f : 0.0f;
        if (f13 != 0.0f) {
            float f14 = ((fFloatValue2 - fFloatValue3) * f13) + fFloatValue3;
            double d4 = f14;
            double dCos = Math.cos(radians);
            Double.isNaN(d4);
            float f15 = (float) (d4 * dCos);
            double dSin = Math.sin(radians);
            Double.isNaN(d4);
            float f16 = (float) (d4 * dSin);
            this.avy.moveTo(f15, f16);
            double d5 = (f11 * f13) / 2.0f;
            Double.isNaN(d5);
            d = radians + d5;
            f3 = f15;
            f5 = f14;
            f = fFloatValue2;
            f4 = f16;
            f2 = f12;
        } else {
            f = fFloatValue2;
            double d6 = f;
            double dCos2 = Math.cos(radians);
            Double.isNaN(d6);
            f2 = f12;
            f3 = (float) (d6 * dCos2);
            double dSin2 = Math.sin(radians);
            Double.isNaN(d6);
            f4 = (float) (d6 * dSin2);
            this.avy.moveTo(f3, f4);
            double d7 = f2;
            Double.isNaN(d7);
            d = radians + d7;
            f5 = 0.0f;
        }
        double dCeil = Math.ceil(d2) * 2.0d;
        int i = 0;
        double d8 = d;
        boolean z = false;
        while (true) {
            double d9 = i;
            if (d9 < dCeil) {
                float f17 = z ? f : fFloatValue3;
                float f18 = (f5 == 0.0f || d9 != dCeil - 2.0d) ? f2 : (f11 * f13) / 2.0f;
                double d10 = (f5 == 0.0f || d9 != dCeil - 1.0d) ? f17 : f5;
                double dCos3 = Math.cos(d8);
                Double.isNaN(d10);
                float f19 = (float) (d10 * dCos3);
                double dSin3 = Math.sin(d8);
                Double.isNaN(d10);
                float f20 = (float) (d10 * dSin3);
                if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                    this.avy.lineTo(f19, f20);
                    f9 = f20;
                    f6 = fFloatValue3;
                    f7 = fFloatValue4;
                    f8 = fFloatValue5;
                    f10 = f18;
                } else {
                    f6 = fFloatValue3;
                    f7 = fFloatValue4;
                    double dAtan2 = (float) (Math.atan2(f4, f3) - 1.5707963267948966d);
                    float fCos = (float) Math.cos(dAtan2);
                    float fSin = (float) Math.sin(dAtan2);
                    f8 = fFloatValue5;
                    float f21 = f18;
                    f9 = f20;
                    double dAtan3 = (float) (Math.atan2(f20, f19) - 1.5707963267948966d);
                    float fCos2 = (float) Math.cos(dAtan3);
                    float fSin2 = (float) Math.sin(dAtan3);
                    float f22 = z ? f7 : f8;
                    float f23 = z ? f8 : f7;
                    float f24 = (z ? f6 : f) * f22 * 0.47829f;
                    float f25 = fCos * f24;
                    float f26 = f24 * fSin;
                    float f27 = (z ? f : f6) * f23 * 0.47829f;
                    float f28 = fCos2 * f27;
                    float f29 = f27 * fSin2;
                    if (f13 != 0.0f) {
                        if (i == 0) {
                            f25 *= f13;
                            f26 *= f13;
                        } else if (d9 == dCeil - 1.0d) {
                            f28 *= f13;
                            f29 *= f13;
                        }
                    }
                    this.avy.cubicTo(f3 - f25, f4 - f26, f19 + f28, f9 + f29, f19, f9);
                    f10 = f21;
                }
                double d11 = f10;
                Double.isNaN(d11);
                d8 += d11;
                z = !z;
                i++;
                fFloatValue5 = f8;
                f3 = f19;
                f2 = f2;
                f = f;
                f11 = f11;
                fFloatValue3 = f6;
                fFloatValue4 = f7;
                f4 = f9;
            } else {
                PointF value = this.avQ.getValue();
                this.avy.offset(value.x, value.y);
                this.avy.close();
                return;
            }
        }
    }

    private void rV() {
        int iFloor = (int) Math.floor(this.awh.getValue().floatValue());
        com.airbnb.lottie.a.b.a<?, Float> aVar = this.awi;
        double radians = Math.toRadians((aVar == null ? 0.0d : aVar.getValue().floatValue()) - 90.0d);
        double d = iFloor;
        Double.isNaN(d);
        float fFloatValue = this.awm.getValue().floatValue() / 100.0f;
        float fFloatValue2 = this.awk.getValue().floatValue();
        double d2 = fFloatValue2;
        double dCos = Math.cos(radians);
        Double.isNaN(d2);
        float f = (float) (dCos * d2);
        double dSin = Math.sin(radians);
        Double.isNaN(d2);
        float f2 = (float) (dSin * d2);
        this.avy.moveTo(f, f2);
        double d3 = (float) (6.283185307179586d / d);
        Double.isNaN(d3);
        double d4 = radians + d3;
        double dCeil = Math.ceil(d);
        int i = 0;
        while (i < dCeil) {
            double dCos2 = Math.cos(d4);
            Double.isNaN(d2);
            float f3 = (float) (dCos2 * d2);
            double dSin2 = Math.sin(d4);
            Double.isNaN(d2);
            double d5 = dCeil;
            float f4 = (float) (d2 * dSin2);
            if (fFloatValue != 0.0f) {
                double dAtan2 = (float) (Math.atan2(f2, f) - 1.5707963267948966d);
                float fCos = (float) Math.cos(dAtan2);
                float fSin = (float) Math.sin(dAtan2);
                double dAtan3 = (float) (Math.atan2(f4, f3) - 1.5707963267948966d);
                float f5 = fFloatValue2 * fFloatValue * 0.25f;
                this.avy.cubicTo(f - (fCos * f5), f2 - (fSin * f5), f3 + (((float) Math.cos(dAtan3)) * f5), f4 + (f5 * ((float) Math.sin(dAtan3))), f3, f4);
            } else {
                this.avy.lineTo(f3, f4);
            }
            Double.isNaN(d3);
            d4 += d3;
            i++;
            f2 = f4;
            f = f3;
            dCeil = d5;
            d2 = d2;
            d3 = d3;
        }
        PointF value = this.avQ.getValue();
        this.avy.offset(value.x, value.y);
        this.avy.close();
    }

    @Override // com.airbnb.lottie.c.f
    public void a(com.airbnb.lottie.c.e eVar, int i, List<com.airbnb.lottie.c.e> list, com.airbnb.lottie.c.e eVar2) {
        com.airbnb.lottie.f.e.a(eVar, i, list, eVar2, this);
    }

    @Override // com.airbnb.lottie.c.f
    public <T> void a(T t, com.airbnb.lottie.g.c<T> cVar) {
        com.airbnb.lottie.a.b.a<?, Float> aVar;
        com.airbnb.lottie.a.b.a<?, Float> aVar2;
        if (t == com.airbnb.lottie.k.auY) {
            this.awh.a(cVar);
            return;
        }
        if (t == com.airbnb.lottie.k.auZ) {
            this.awi.a(cVar);
            return;
        }
        if (t == com.airbnb.lottie.k.auR) {
            this.avQ.a(cVar);
            return;
        }
        if (t == com.airbnb.lottie.k.ava && (aVar2 = this.awj) != null) {
            aVar2.a(cVar);
            return;
        }
        if (t == com.airbnb.lottie.k.avb) {
            this.awk.a(cVar);
            return;
        }
        if (t == com.airbnb.lottie.k.avc && (aVar = this.awl) != null) {
            aVar.a(cVar);
        } else if (t == com.airbnb.lottie.k.avd) {
            this.awm.a(cVar);
        }
    }
}
