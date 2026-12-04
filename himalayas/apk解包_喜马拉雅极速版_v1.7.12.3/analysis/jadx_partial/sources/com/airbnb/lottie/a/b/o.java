package com.airbnb.lottie.a.b;

import android.graphics.Matrix;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public class o {
    private final Matrix aul = new Matrix();
    private final a<PointF, PointF> awP;
    private final a<?, PointF> awQ;
    private final a<com.airbnb.lottie.g.d, com.airbnb.lottie.g.d> awR;
    private final a<Float, Float> awS;
    private final a<Integer, Integer> awT;
    private final a<?, Float> awU;
    private final a<?, Float> awV;

    public o(com.airbnb.lottie.c.a.l lVar) {
        this.awP = lVar.sy().sw();
        this.awQ = lVar.sz().sw();
        this.awR = lVar.sA().sw();
        this.awS = lVar.sB().sw();
        this.awT = lVar.sC().sw();
        if (lVar.sD() != null) {
            this.awU = lVar.sD().sw();
        } else {
            this.awU = null;
        }
        if (lVar.sE() != null) {
            this.awV = lVar.sE().sw();
        } else {
            this.awV = null;
        }
    }

    public void a(com.airbnb.lottie.c.c.a aVar) {
        aVar.a(this.awP);
        aVar.a(this.awQ);
        aVar.a(this.awR);
        aVar.a(this.awS);
        aVar.a(this.awT);
        a<?, Float> aVar2 = this.awU;
        if (aVar2 != null) {
            aVar.a(aVar2);
        }
        a<?, Float> aVar3 = this.awV;
        if (aVar3 != null) {
            aVar.a(aVar3);
        }
    }

    public void a(a.InterfaceC0039a interfaceC0039a) {
        this.awP.b(interfaceC0039a);
        this.awQ.b(interfaceC0039a);
        this.awR.b(interfaceC0039a);
        this.awS.b(interfaceC0039a);
        this.awT.b(interfaceC0039a);
        a<?, Float> aVar = this.awU;
        if (aVar != null) {
            aVar.b(interfaceC0039a);
        }
        a<?, Float> aVar2 = this.awV;
        if (aVar2 != null) {
            aVar2.b(interfaceC0039a);
        }
    }

    public void setProgress(float f) {
        this.awP.setProgress(f);
        this.awQ.setProgress(f);
        this.awR.setProgress(f);
        this.awS.setProgress(f);
        this.awT.setProgress(f);
        a<?, Float> aVar = this.awU;
        if (aVar != null) {
            aVar.setProgress(f);
        }
        a<?, Float> aVar2 = this.awV;
        if (aVar2 != null) {
            aVar2.setProgress(f);
        }
    }

    public a<?, Integer> sk() {
        return this.awT;
    }

    public a<?, Float> sl() {
        return this.awU;
    }

    public a<?, Float> sm() {
        return this.awV;
    }

    public Matrix getMatrix() {
        this.aul.reset();
        PointF value = this.awQ.getValue();
        if (value.x != 0.0f || value.y != 0.0f) {
            this.aul.preTranslate(value.x, value.y);
        }
        float fFloatValue = this.awS.getValue().floatValue();
        if (fFloatValue != 0.0f) {
            this.aul.preRotate(fFloatValue);
        }
        com.airbnb.lottie.g.d value2 = this.awR.getValue();
        if (value2.getScaleX() != 1.0f || value2.getScaleY() != 1.0f) {
            this.aul.preScale(value2.getScaleX(), value2.getScaleY());
        }
        PointF value3 = this.awP.getValue();
        if (value3.x != 0.0f || value3.y != 0.0f) {
            this.aul.preTranslate(-value3.x, -value3.y);
        }
        return this.aul;
    }

    public Matrix W(float f) {
        PointF value = this.awQ.getValue();
        PointF value2 = this.awP.getValue();
        com.airbnb.lottie.g.d value3 = this.awR.getValue();
        float fFloatValue = this.awS.getValue().floatValue();
        this.aul.reset();
        this.aul.preTranslate(value.x * f, value.y * f);
        double d = f;
        this.aul.preScale((float) Math.pow(value3.getScaleX(), d), (float) Math.pow(value3.getScaleY(), d));
        this.aul.preRotate(fFloatValue * f, value2.x, value2.y);
        return this.aul;
    }

    public <T> boolean b(T t, com.airbnb.lottie.g.c<T> cVar) {
        a<?, Float> aVar;
        a<?, Float> aVar2;
        if (t == com.airbnb.lottie.k.auO) {
            this.awP.a(cVar);
            return true;
        }
        if (t == com.airbnb.lottie.k.auP) {
            this.awQ.a(cVar);
            return true;
        }
        if (t == com.airbnb.lottie.k.auS) {
            this.awR.a(cVar);
            return true;
        }
        if (t == com.airbnb.lottie.k.auT) {
            this.awS.a(cVar);
            return true;
        }
        if (t == com.airbnb.lottie.k.auM) {
            this.awT.a(cVar);
            return true;
        }
        if (t == com.airbnb.lottie.k.ave && (aVar2 = this.awU) != null) {
            aVar2.a(cVar);
            return true;
        }
        if (t != com.airbnb.lottie.k.avf || (aVar = this.awV) == null) {
            return false;
        }
        aVar.a(cVar);
        return true;
    }
}
