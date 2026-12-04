package com.airbnb.lottie.c.c;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import com.airbnb.lottie.a.b.o;
import com.airbnb.lottie.c.b.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements com.airbnb.lottie.a.a.d, com.airbnb.lottie.a.b.a.InterfaceC0039a, com.airbnb.lottie.c.f {
    final com.airbnb.lottie.g atD;
    final o awr;
    private final String azj;
    final d azl;
    private com.airbnb.lottie.a.b.g azm;
    private a azn;
    private a azo;
    private List<a> azp;
    private final Path avy = new Path();
    private final Matrix aul = new Matrix();
    private final Paint azb = new Paint(1);
    private final Paint azc = new Paint(1);
    private final Paint azd = new Paint(1);
    private final Paint aze = new Paint(1);
    private final Paint azf = new Paint();
    private final RectF avA = new RectF();
    private final RectF azg = new RectF();
    private final RectF azh = new RectF();
    private final RectF azi = new RectF();
    final Matrix azk = new Matrix();
    private final List<com.airbnb.lottie.a.b.a<?, ?>> azq = new ArrayList();
    private boolean azr = true;

    abstract void b(Canvas canvas, Matrix matrix, int i);

    void b(com.airbnb.lottie.c.e eVar, int i, List<com.airbnb.lottie.c.e> list, com.airbnb.lottie.c.e eVar2) {
    }

    @Override // com.airbnb.lottie.a.a.b
    public void c(List<com.airbnb.lottie.a.a.b> list, List<com.airbnb.lottie.a.a.b> list2) {
    }

    static a a(d dVar, com.airbnb.lottie.g gVar, com.airbnb.lottie.e eVar) {
        switch (dVar.tz()) {
            case Shape:
                return new f(gVar, dVar);
            case PreComp:
                return new b(gVar, dVar, eVar.au(dVar.tw()), eVar);
            case Solid:
                return new g(gVar, dVar);
            case Image:
                return new c(gVar, dVar);
            case Null:
                return new e(gVar, dVar);
            case Text:
                return new h(gVar, dVar);
            default:
                com.airbnb.lottie.d.ar("Unknown layer type " + dVar.tz());
                return null;
        }
    }

    a(com.airbnb.lottie.g gVar, d dVar) {
        this.atD = gVar;
        this.azl = dVar;
        this.azj = dVar.getName() + "#draw";
        this.azf.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.azc.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.azd.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        if (dVar.tA() == d.b.Invert) {
            this.aze.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            this.aze.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        }
        this.awr = dVar.tf().sF();
        this.awr.a((com.airbnb.lottie.a.b.a.InterfaceC0039a) this);
        if (dVar.sg() != null && !dVar.sg().isEmpty()) {
            this.azm = new com.airbnb.lottie.a.b.g(dVar.sg());
            Iterator<com.airbnb.lottie.a.b.a<l, Path>> it = this.azm.sh().iterator();
            while (it.hasNext()) {
                it.next().b(this);
            }
            for (com.airbnb.lottie.a.b.a<Integer, Integer> aVar : this.azm.si()) {
                a(aVar);
                aVar.b(this);
            }
        }
        tq();
    }

    @Override // com.airbnb.lottie.a.b.a.InterfaceC0039a
    public void rN() {
        invalidateSelf();
    }

    d to() {
        return this.azl;
    }

    void b(a aVar) {
        this.azn = aVar;
    }

    boolean tp() {
        return this.azn != null;
    }

    void c(a aVar) {
        this.azo = aVar;
    }

    private void tq() {
        if (!this.azl.tv().isEmpty()) {
            final com.airbnb.lottie.a.b.c cVar = new com.airbnb.lottie.a.b.c(this.azl.tv());
            cVar.sa();
            cVar.b(new com.airbnb.lottie.a.b.a.InterfaceC0039a() { // from class: com.airbnb.lottie.c.c.a.1
                @Override // com.airbnb.lottie.a.b.a.InterfaceC0039a
                public void rN() {
                    a.this.setVisible(cVar.getValue().floatValue() == 1.0f);
                }
            });
            setVisible(cVar.getValue().floatValue() == 1.0f);
            a(cVar);
            return;
        }
        setVisible(true);
    }

    private void invalidateSelf() {
        this.atD.invalidateSelf();
    }

    @SuppressLint({"WrongConstant"})
    private void a(Canvas canvas, RectF rectF, Paint paint, boolean z) {
        if (Build.VERSION.SDK_INT < 23) {
            canvas.saveLayer(rectF, paint, z ? 31 : 19);
        } else {
            canvas.saveLayer(rectF, paint);
        }
    }

    public void a(com.airbnb.lottie.a.b.a<?, ?> aVar) {
        this.azq.add(aVar);
    }

    @Override // com.airbnb.lottie.a.a.d
    public void a(RectF rectF, Matrix matrix) {
        this.azk.set(matrix);
        this.azk.preConcat(this.awr.getMatrix());
    }

    @Override // com.airbnb.lottie.a.a.d
    public void a(Canvas canvas, Matrix matrix, int i) {
        com.airbnb.lottie.d.beginSection(this.azj);
        if (!this.azr) {
            com.airbnb.lottie.d.as(this.azj);
            return;
        }
        ts();
        com.airbnb.lottie.d.beginSection("Layer#parentMatrix");
        this.aul.reset();
        this.aul.set(matrix);
        for (int size = this.azp.size() - 1; size >= 0; size--) {
            this.aul.preConcat(this.azp.get(size).awr.getMatrix());
        }
        com.airbnb.lottie.d.as("Layer#parentMatrix");
        int iIntValue = (int) ((((i / 255.0f) * this.awr.sk().getValue().intValue()) / 100.0f) * 255.0f);
        if (!tp() && !tr()) {
            this.aul.preConcat(this.awr.getMatrix());
            com.airbnb.lottie.d.beginSection("Layer#drawLayer");
            b(canvas, this.aul, iIntValue);
            com.airbnb.lottie.d.as("Layer#drawLayer");
            X(com.airbnb.lottie.d.as(this.azj));
            return;
        }
        com.airbnb.lottie.d.beginSection("Layer#computeBounds");
        this.avA.set(0.0f, 0.0f, 0.0f, 0.0f);
        a(this.avA, this.aul);
        c(this.avA, this.aul);
        this.aul.preConcat(this.awr.getMatrix());
        b(this.avA, this.aul);
        this.avA.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        com.airbnb.lottie.d.as("Layer#computeBounds");
        com.airbnb.lottie.d.beginSection("Layer#saveLayer");
        a(canvas, this.avA, this.azb, true);
        com.airbnb.lottie.d.as("Layer#saveLayer");
        k(canvas);
        com.airbnb.lottie.d.beginSection("Layer#drawLayer");
        b(canvas, this.aul, iIntValue);
        com.airbnb.lottie.d.as("Layer#drawLayer");
        if (tr()) {
            a(canvas, this.aul);
        }
        if (tp()) {
            com.airbnb.lottie.d.beginSection("Layer#drawMatte");
            com.airbnb.lottie.d.beginSection("Layer#saveLayer");
            a(canvas, this.avA, this.aze, false);
            com.airbnb.lottie.d.as("Layer#saveLayer");
            k(canvas);
            this.azn.a(canvas, matrix, iIntValue);
            com.airbnb.lottie.d.beginSection("Layer#restoreLayer");
            canvas.restore();
            com.airbnb.lottie.d.as("Layer#restoreLayer");
            com.airbnb.lottie.d.as("Layer#drawMatte");
        }
        com.airbnb.lottie.d.beginSection("Layer#restoreLayer");
        canvas.restore();
        com.airbnb.lottie.d.as("Layer#restoreLayer");
        X(com.airbnb.lottie.d.as(this.azj));
    }

    private void X(float f) {
        this.atD.getComposition().getPerformanceTracker().c(this.azl.getName(), f);
    }

    private void k(Canvas canvas) {
        com.airbnb.lottie.d.beginSection("Layer#clearLayer");
        canvas.drawRect(this.avA.left - 1.0f, this.avA.top - 1.0f, this.avA.right + 1.0f, this.avA.bottom + 1.0f, this.azf);
        com.airbnb.lottie.d.as("Layer#clearLayer");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0065  */
    /* JADX WARN: Code duplicated, block: B:19:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0052  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:7:0x001b
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private void b(android.graphics.RectF r10, android.graphics.Matrix r11) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.c.c.a.b(android.graphics.RectF, android.graphics.Matrix):void");
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.c.c.a$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] azv = new int[com.airbnb.lottie.c.b.g.a.values().length];

        static {
            try {
                azv[com.airbnb.lottie.c.b.g.a.MaskModeSubtract.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                azv[com.airbnb.lottie.c.b.g.a.MaskModeIntersect.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                azv[com.airbnb.lottie.c.b.g.a.MaskModeAdd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            azu = new int[d.a.values().length];
            try {
                azu[d.a.Shape.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                azu[d.a.PreComp.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                azu[d.a.Solid.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                azu[d.a.Image.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                azu[d.a.Null.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                azu[d.a.Text.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                azu[d.a.Unknown.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    private void c(RectF rectF, Matrix matrix) {
        if (tp() && this.azl.tA() != d.b.Invert) {
            this.azn.a(this.azh, matrix);
            rectF.set(Math.max(rectF.left, this.azh.left), Math.max(rectF.top, this.azh.top), Math.min(rectF.right, this.azh.right), Math.min(rectF.bottom, this.azh.bottom));
        }
    }

    private void a(Canvas canvas, Matrix matrix) {
        a(canvas, matrix, com.airbnb.lottie.c.b.g.a.MaskModeAdd);
        a(canvas, matrix, com.airbnb.lottie.c.b.g.a.MaskModeIntersect);
        a(canvas, matrix, com.airbnb.lottie.c.b.g.a.MaskModeSubtract);
    }

    private void a(Canvas canvas, Matrix matrix, com.airbnb.lottie.c.b.g.a aVar) {
        Paint paint;
        boolean z = true;
        if (AnonymousClass2.azv[aVar.ordinal()] == 1) {
            paint = this.azd;
        } else {
            paint = this.azc;
        }
        int size = this.azm.sg().size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = false;
                break;
            } else if (this.azm.sg().get(i).sT() == aVar) {
                break;
            } else {
                i++;
            }
        }
        if (z) {
            com.airbnb.lottie.d.beginSection("Layer#drawMask");
            com.airbnb.lottie.d.beginSection("Layer#saveLayer");
            a(canvas, this.avA, paint, false);
            com.airbnb.lottie.d.as("Layer#saveLayer");
            k(canvas);
            for (int i2 = 0; i2 < size; i2++) {
                if (this.azm.sg().get(i2).sT() == aVar) {
                    this.avy.set(this.azm.sh().get(i2).getValue());
                    this.avy.transform(matrix);
                    com.airbnb.lottie.a.b.a<Integer, Integer> aVar2 = this.azm.si().get(i2);
                    int alpha = this.azb.getAlpha();
                    this.azb.setAlpha((int) (aVar2.getValue().intValue() * 2.55f));
                    canvas.drawPath(this.avy, this.azb);
                    this.azb.setAlpha(alpha);
                }
            }
            com.airbnb.lottie.d.beginSection("Layer#restoreLayer");
            canvas.restore();
            com.airbnb.lottie.d.as("Layer#restoreLayer");
            com.airbnb.lottie.d.as("Layer#drawMask");
        }
    }

    boolean tr() {
        com.airbnb.lottie.a.b.g gVar = this.azm;
        return (gVar == null || gVar.sh().isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVisible(boolean z) {
        if (z != this.azr) {
            this.azr = z;
            invalidateSelf();
        }
    }

    void setProgress(float f) {
        this.awr.setProgress(f);
        if (this.azm != null) {
            for (int i = 0; i < this.azm.sh().size(); i++) {
                this.azm.sh().get(i).setProgress(f);
            }
        }
        if (this.azl.tt() != 0.0f) {
            f /= this.azl.tt();
        }
        a aVar = this.azn;
        if (aVar != null) {
            this.azn.setProgress(aVar.azl.tt() * f);
        }
        for (int i2 = 0; i2 < this.azq.size(); i2++) {
            this.azq.get(i2).setProgress(f);
        }
    }

    private void ts() {
        if (this.azp != null) {
            return;
        }
        if (this.azo == null) {
            this.azp = Collections.emptyList();
            return;
        }
        this.azp = new ArrayList();
        for (a aVar = this.azo; aVar != null; aVar = aVar.azo) {
            this.azp.add(aVar);
        }
    }

    @Override // com.airbnb.lottie.a.a.b
    public String getName() {
        return this.azl.getName();
    }

    @Override // com.airbnb.lottie.c.f
    public void a(com.airbnb.lottie.c.e eVar, int i, List<com.airbnb.lottie.c.e> list, com.airbnb.lottie.c.e eVar2) {
        if (eVar.e(getName(), i)) {
            if (!"__container".equals(getName())) {
                eVar2 = eVar2.aB(getName());
                if (eVar.g(getName(), i)) {
                    list.add(eVar2.a(this));
                }
            }
            if (eVar.h(getName(), i)) {
                b(eVar, i + eVar.f(getName(), i), list, eVar2);
            }
        }
    }

    @Override // com.airbnb.lottie.c.f
    public <T> void a(T t, com.airbnb.lottie.g.c<T> cVar) {
        this.awr.b(t, cVar);
    }
}
