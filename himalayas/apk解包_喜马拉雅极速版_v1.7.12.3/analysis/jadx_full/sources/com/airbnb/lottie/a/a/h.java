package com.airbnb.lottie.a.a;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public class h extends a {
    private final com.airbnb.lottie.a.b.a<com.airbnb.lottie.c.b.c, com.airbnb.lottie.c.b.c> avT;
    private final android.support.v4.f.f<LinearGradient> avU;
    private final android.support.v4.f.f<RadialGradient> avV;
    private final RectF avX;
    private final com.airbnb.lottie.c.b.f avY;
    private final com.airbnb.lottie.a.b.a<PointF, PointF> avZ;
    private final com.airbnb.lottie.a.b.a<PointF, PointF> awa;
    private final int awb;
    private final String name;

    public h(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar, com.airbnb.lottie.c.b.e eVar) {
        super(gVar, aVar, eVar.sO().tk(), eVar.sP().tl(), eVar.sS(), eVar.sC(), eVar.sN(), eVar.sQ(), eVar.sR());
        this.avU = new android.support.v4.f.f<>();
        this.avV = new android.support.v4.f.f<>();
        this.avX = new RectF();
        this.name = eVar.getName();
        this.avY = eVar.sJ();
        this.awb = (int) (gVar.getComposition().rr() / 32.0f);
        this.avT = eVar.sK().sw();
        this.avT.b(this);
        aVar.a(this.avT);
        this.avZ = eVar.sL().sw();
        this.avZ.b(this);
        aVar.a(this.avZ);
        this.awa = eVar.sM().sw();
        this.awa.b(this);
        aVar.a(this.awa);
    }

    @Override // com.airbnb.lottie.a.a.a, com.airbnb.lottie.a.a.d
    public void a(Canvas canvas, Matrix matrix, int i) {
        a(this.avX, matrix);
        if (this.avY == com.airbnb.lottie.c.b.f.Linear) {
            this.avE.setShader(rQ());
        } else {
            this.avE.setShader(rR());
        }
        super.a(canvas, matrix, i);
    }

    @Override // com.airbnb.lottie.a.a.b
    public String getName() {
        return this.name;
    }

    private LinearGradient rQ() {
        long jRS = rS();
        LinearGradient linearGradient = this.avU.get(jRS);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF value = this.avZ.getValue();
        PointF value2 = this.awa.getValue();
        com.airbnb.lottie.c.b.c value3 = this.avT.getValue();
        LinearGradient linearGradient2 = new LinearGradient((int) (this.avX.left + (this.avX.width() / 2.0f) + value.x), (int) (this.avX.top + (this.avX.height() / 2.0f) + value.y), (int) (this.avX.left + (this.avX.width() / 2.0f) + value2.x), (int) (this.avX.top + (this.avX.height() / 2.0f) + value2.y), value3.getColors(), value3.sI(), Shader.TileMode.CLAMP);
        this.avU.put(jRS, linearGradient2);
        return linearGradient2;
    }

    private RadialGradient rR() {
        long jRS = rS();
        RadialGradient radialGradient = this.avV.get(jRS);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF value = this.avZ.getValue();
        PointF value2 = this.awa.getValue();
        com.airbnb.lottie.c.b.c value3 = this.avT.getValue();
        int[] colors = value3.getColors();
        float[] fArrSI = value3.sI();
        int iWidth = (int) (this.avX.left + (this.avX.width() / 2.0f) + value.x);
        int iHeight = (int) (this.avX.top + (this.avX.height() / 2.0f) + value.y);
        RadialGradient radialGradient2 = new RadialGradient(iWidth, iHeight, (float) Math.hypot(((int) ((this.avX.left + (this.avX.width() / 2.0f)) + value2.x)) - iWidth, ((int) ((this.avX.top + (this.avX.height() / 2.0f)) + value2.y)) - iHeight), colors, fArrSI, Shader.TileMode.CLAMP);
        this.avV.put(jRS, radialGradient2);
        return radialGradient2;
    }

    private int rS() {
        int iRound = Math.round(this.avZ.getProgress() * this.awb);
        int iRound2 = Math.round(this.awa.getProgress() * this.awb);
        int iRound3 = Math.round(this.avT.getProgress() * this.awb);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }
}
