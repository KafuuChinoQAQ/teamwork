package com.airbnb.lottie.c.c;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import com.airbnb.lottie.a.b.n;
import com.airbnb.lottie.c.a.k;
import com.airbnb.lottie.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h extends a {
    private final char[] aAe;
    private final RectF aAf;
    private final Paint aAg;
    private final Paint aAh;
    private final Map<com.airbnb.lottie.c.d, List<com.airbnb.lottie.a.a.c>> aAi;
    private final n aAj;
    private com.airbnb.lottie.a.b.a<Integer, Integer> aAk;
    private com.airbnb.lottie.a.b.a<Float, Float> aAl;
    private com.airbnb.lottie.a.b.a<Float, Float> aAm;
    private final com.airbnb.lottie.g atD;
    private final com.airbnb.lottie.e atL;
    private final Matrix aul;
    private com.airbnb.lottie.a.b.a<Integer, Integer> avT;

    h(com.airbnb.lottie.g gVar, d dVar) {
        super(gVar, dVar);
        int i = 1;
        this.aAe = new char[1];
        this.aAf = new RectF();
        this.aul = new Matrix();
        this.aAg = new Paint(i) { // from class: com.airbnb.lottie.c.c.h.1
            {
                setStyle(Paint.Style.FILL);
            }
        };
        this.aAh = new Paint(i) { // from class: com.airbnb.lottie.c.c.h.2
            {
                setStyle(Paint.Style.STROKE);
            }
        };
        this.aAi = new HashMap();
        this.atD = gVar;
        this.atL = dVar.getComposition();
        this.aAj = dVar.tE().sw();
        this.aAj.b(this);
        a(this.aAj);
        k kVarTF = dVar.tF();
        if (kVarTF != null && kVarTF.axE != null) {
            this.avT = kVarTF.axE.sw();
            this.avT.b(this);
            a(this.avT);
        }
        if (kVarTF != null && kVarTF.axF != null) {
            this.aAk = kVarTF.axF.sw();
            this.aAk.b(this);
            a(this.aAk);
        }
        if (kVarTF != null && kVarTF.axG != null) {
            this.aAl = kVarTF.axG.sw();
            this.aAl.b(this);
            a(this.aAl);
        }
        if (kVarTF == null || kVarTF.axH == null) {
            return;
        }
        this.aAm = kVarTF.axH.sw();
        this.aAm.b(this);
        a(this.aAm);
    }

    @Override // com.airbnb.lottie.c.c.a
    void b(Canvas canvas, Matrix matrix, int i) {
        canvas.save();
        if (!this.atD.rF()) {
            canvas.setMatrix(matrix);
        }
        com.airbnb.lottie.c.b value = this.aAj.getValue();
        com.airbnb.lottie.c.c cVar = this.atL.rw().get(value.axk);
        if (cVar == null) {
            canvas.restore();
            return;
        }
        com.airbnb.lottie.a.b.a<Integer, Integer> aVar = this.avT;
        if (aVar != null) {
            this.aAg.setColor(aVar.getValue().intValue());
        } else {
            this.aAg.setColor(value.color);
        }
        com.airbnb.lottie.a.b.a<Integer, Integer> aVar2 = this.aAk;
        if (aVar2 != null) {
            this.aAh.setColor(aVar2.getValue().intValue());
        } else {
            this.aAh.setColor(value.strokeColor);
        }
        int iIntValue = (this.awr.sk().getValue().intValue() * 255) / 100;
        this.aAg.setAlpha(iIntValue);
        this.aAh.setAlpha(iIntValue);
        com.airbnb.lottie.a.b.a<Float, Float> aVar3 = this.aAl;
        if (aVar3 != null) {
            this.aAh.setStrokeWidth(aVar3.getValue().floatValue());
        } else {
            float fD = com.airbnb.lottie.f.f.d(matrix);
            Paint paint = this.aAh;
            double d = value.axq;
            double dTZ = com.airbnb.lottie.f.f.tZ();
            Double.isNaN(dTZ);
            double d2 = d * dTZ;
            double d3 = fD;
            Double.isNaN(d3);
            paint.setStrokeWidth((float) (d2 * d3));
        }
        if (this.atD.rF()) {
            a(value, matrix, cVar, canvas);
        } else {
            a(value, cVar, matrix, canvas);
        }
        canvas.restore();
    }

    private void a(com.airbnb.lottie.c.b bVar, Matrix matrix, com.airbnb.lottie.c.c cVar, Canvas canvas) {
        float f = ((float) bVar.axl) / 100.0f;
        float fD = com.airbnb.lottie.f.f.d(matrix);
        String str = bVar.text;
        for (int i = 0; i < str.length(); i++) {
            com.airbnb.lottie.c.d dVar = this.atL.rv().get(com.airbnb.lottie.c.d.a(str.charAt(i), cVar.getFamily(), cVar.sq()));
            if (dVar != null) {
                a(dVar, matrix, f, bVar, canvas);
                float fSs = ((float) dVar.ss()) * f * com.airbnb.lottie.f.f.tZ() * fD;
                float fFloatValue = bVar.axn / 10.0f;
                com.airbnb.lottie.a.b.a<Float, Float> aVar = this.aAm;
                if (aVar != null) {
                    fFloatValue += aVar.getValue().floatValue();
                }
                canvas.translate(fSs + (fFloatValue * fD), 0.0f);
            }
        }
    }

    private void a(com.airbnb.lottie.c.b bVar, com.airbnb.lottie.c.c cVar, Matrix matrix, Canvas canvas) {
        float fD = com.airbnb.lottie.f.f.d(matrix);
        Typeface typefaceG = this.atD.g(cVar.getFamily(), cVar.sq());
        if (typefaceG == null) {
            return;
        }
        String strAy = bVar.text;
        r rVarRE = this.atD.rE();
        if (rVarRE != null) {
            strAy = rVarRE.ay(strAy);
        }
        this.aAg.setTypeface(typefaceG);
        Paint paint = this.aAg;
        double d = bVar.axl;
        double dTZ = com.airbnb.lottie.f.f.tZ();
        Double.isNaN(dTZ);
        paint.setTextSize((float) (d * dTZ));
        this.aAh.setTypeface(this.aAg.getTypeface());
        this.aAh.setTextSize(this.aAg.getTextSize());
        for (int i = 0; i < strAy.length(); i++) {
            char cCharAt = strAy.charAt(i);
            a(cCharAt, bVar, canvas);
            char[] cArr = this.aAe;
            cArr[0] = cCharAt;
            float fMeasureText = this.aAg.measureText(cArr, 0, 1);
            float fFloatValue = bVar.axn / 10.0f;
            com.airbnb.lottie.a.b.a<Float, Float> aVar = this.aAm;
            if (aVar != null) {
                fFloatValue += aVar.getValue().floatValue();
            }
            canvas.translate(fMeasureText + (fFloatValue * fD), 0.0f);
        }
    }

    private void a(com.airbnb.lottie.c.d dVar, Matrix matrix, float f, com.airbnb.lottie.c.b bVar, Canvas canvas) {
        List<com.airbnb.lottie.a.a.c> listA = a(dVar);
        for (int i = 0; i < listA.size(); i++) {
            Path path = listA.get(i).getPath();
            path.computeBounds(this.aAf, false);
            this.aul.set(matrix);
            this.aul.preTranslate(0.0f, ((float) (-bVar.axp)) * com.airbnb.lottie.f.f.tZ());
            this.aul.preScale(f, f);
            path.transform(this.aul);
            if (bVar.axr) {
                a(path, this.aAg, canvas);
                a(path, this.aAh, canvas);
            } else {
                a(path, this.aAh, canvas);
                a(path, this.aAg, canvas);
            }
        }
    }

    private void a(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void a(char c, com.airbnb.lottie.c.b bVar, Canvas canvas) {
        this.aAe[0] = c;
        if (bVar.axr) {
            a(this.aAe, this.aAg, canvas);
            a(this.aAe, this.aAh, canvas);
        } else {
            a(this.aAe, this.aAh, canvas);
            a(this.aAe, this.aAg, canvas);
        }
    }

    private void a(char[] cArr, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(cArr, 0, 1, 0.0f, 0.0f, paint);
    }

    private List<com.airbnb.lottie.a.a.c> a(com.airbnb.lottie.c.d dVar) {
        if (this.aAi.containsKey(dVar)) {
            return this.aAi.get(dVar);
        }
        List<com.airbnb.lottie.c.b.n> listSr = dVar.sr();
        int size = listSr.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new com.airbnb.lottie.a.a.c(this.atD, this, listSr.get(i)));
        }
        this.aAi.put(dVar, arrayList);
        return arrayList;
    }

    @Override // com.airbnb.lottie.c.c.a, com.airbnb.lottie.c.f
    public <T> void a(T t, com.airbnb.lottie.g.c<T> cVar) {
        com.airbnb.lottie.a.b.a<Float, Float> aVar;
        com.airbnb.lottie.a.b.a<Float, Float> aVar2;
        com.airbnb.lottie.a.b.a<Integer, Integer> aVar3;
        com.airbnb.lottie.a.b.a<Integer, Integer> aVar4;
        super.a(t, cVar);
        if (t == com.airbnb.lottie.k.auK && (aVar4 = this.avT) != null) {
            aVar4.a(cVar);
            return;
        }
        if (t == com.airbnb.lottie.k.auL && (aVar3 = this.aAk) != null) {
            aVar3.a(cVar);
            return;
        }
        if (t == com.airbnb.lottie.k.auU && (aVar2 = this.aAl) != null) {
            aVar2.a(cVar);
        } else {
            if (t != com.airbnb.lottie.k.auV || (aVar = this.aAm) == null) {
                return;
            }
            aVar.a(cVar);
        }
    }
}
