package com.airbnb.lottie.a.a;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g implements d, j, com.airbnb.lottie.a.b.a.InterfaceC0039a {
    private final com.airbnb.lottie.g atD;
    private final com.airbnb.lottie.c.c.a avB;
    private final com.airbnb.lottie.a.b.a<Integer, Integer> avG;
    private com.airbnb.lottie.a.b.a<ColorFilter, ColorFilter> avJ;
    private final com.airbnb.lottie.a.b.a<com.airbnb.lottie.c.b.c, com.airbnb.lottie.c.b.c> avT;
    private final com.airbnb.lottie.c.b.f avY;
    private final com.airbnb.lottie.a.b.a<PointF, PointF> avZ;
    private final com.airbnb.lottie.a.b.a<PointF, PointF> awa;
    private final int awb;
    private final String name;
    private final android.support.v4.f.f<LinearGradient> avU = new android.support.v4.f.f<>();
    private final android.support.v4.f.f<RadialGradient> avV = new android.support.v4.f.f<>();
    private final Matrix avW = new Matrix();
    private final Path avy = new Path();
    private final Paint avE = new Paint(1);
    private final RectF avX = new RectF();
    private final List<l> avK = new ArrayList();

    public g(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar, com.airbnb.lottie.c.b.d dVar) {
        this.avB = aVar;
        this.name = dVar.getName();
        this.atD = gVar;
        this.avY = dVar.sJ();
        this.avy.setFillType(dVar.getFillType());
        this.awb = (int) (gVar.getComposition().rr() / 32.0f);
        this.avT = dVar.sK().sw();
        this.avT.b(this);
        aVar.a(this.avT);
        this.avG = dVar.sC().sw();
        this.avG.b(this);
        aVar.a(this.avG);
        this.avZ = dVar.sL().sw();
        this.avZ.b(this);
        aVar.a(this.avZ);
        this.awa = dVar.sM().sw();
        this.awa.b(this);
        aVar.a(this.awa);
    }

    @Override // com.airbnb.lottie.a.b.a.InterfaceC0039a
    public void rN() {
        this.atD.invalidateSelf();
    }

    @Override // com.airbnb.lottie.a.a.b
    public void c(List<b> list, List<b> list2) {
        for (int i = 0; i < list2.size(); i++) {
            b bVar = list2.get(i);
            if (bVar instanceof l) {
                this.avK.add((l) bVar);
            }
        }
    }

    @Override // com.airbnb.lottie.a.a.d
    public void a(Canvas canvas, Matrix matrix, int i) {
        Shader shaderRR;
        com.airbnb.lottie.d.beginSection("GradientFillContent#draw");
        this.avy.reset();
        for (int i2 = 0; i2 < this.avK.size(); i2++) {
            this.avy.addPath(this.avK.get(i2).getPath(), matrix);
        }
        this.avy.computeBounds(this.avX, false);
        if (this.avY == com.airbnb.lottie.c.b.f.Linear) {
            shaderRR = rQ();
        } else {
            shaderRR = rR();
        }
        this.avW.set(matrix);
        shaderRR.setLocalMatrix(this.avW);
        this.avE.setShader(shaderRR);
        com.airbnb.lottie.a.b.a<ColorFilter, ColorFilter> aVar = this.avJ;
        if (aVar != null) {
            this.avE.setColorFilter(aVar.getValue());
        }
        this.avE.setAlpha(com.airbnb.lottie.f.e.d((int) ((((i / 255.0f) * this.avG.getValue().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.avy, this.avE);
        com.airbnb.lottie.d.as("GradientFillContent#draw");
    }

    @Override // com.airbnb.lottie.a.a.d
    public void a(RectF rectF, Matrix matrix) {
        this.avy.reset();
        for (int i = 0; i < this.avK.size(); i++) {
            this.avy.addPath(this.avK.get(i).getPath(), matrix);
        }
        this.avy.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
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
        LinearGradient linearGradient2 = new LinearGradient(value.x, value.y, value2.x, value2.y, value3.getColors(), value3.sI(), Shader.TileMode.CLAMP);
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
        float f = value.x;
        float f2 = value.y;
        RadialGradient radialGradient2 = new RadialGradient(f, f2, (float) Math.hypot(value2.x - f, value2.y - f2), colors, fArrSI, Shader.TileMode.CLAMP);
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

    @Override // com.airbnb.lottie.c.f
    public void a(com.airbnb.lottie.c.e eVar, int i, List<com.airbnb.lottie.c.e> list, com.airbnb.lottie.c.e eVar2) {
        com.airbnb.lottie.f.e.a(eVar, i, list, eVar2, this);
    }

    @Override // com.airbnb.lottie.c.f
    public <T> void a(T t, com.airbnb.lottie.g.c<T> cVar) {
        if (t == com.airbnb.lottie.k.avh) {
            if (cVar == null) {
                this.avJ = null;
                return;
            }
            this.avJ = new com.airbnb.lottie.a.b.p(cVar);
            this.avJ.b(this);
            this.avB.a(this.avJ);
        }
    }
}
