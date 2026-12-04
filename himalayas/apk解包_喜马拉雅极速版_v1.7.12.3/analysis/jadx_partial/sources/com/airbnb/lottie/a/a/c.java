package com.airbnb.lottie.a.a;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c implements d, l, com.airbnb.lottie.a.b.a.InterfaceC0039a, com.airbnb.lottie.c.f {
    private final com.airbnb.lottie.g atD;
    private final Matrix aul;
    private final RectF avA;
    private final List<b> avM;
    private List<l> avN;
    private com.airbnb.lottie.a.b.o avO;
    private final Path avy;
    private final String name;

    private static List<b> a(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar, List<com.airbnb.lottie.c.b.b> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            b bVarA = list.get(i).a(gVar, aVar);
            if (bVarA != null) {
                arrayList.add(bVarA);
            }
        }
        return arrayList;
    }

    static com.airbnb.lottie.c.a.l q(List<com.airbnb.lottie.c.b.b> list) {
        for (int i = 0; i < list.size(); i++) {
            com.airbnb.lottie.c.b.b bVar = list.get(i);
            if (bVar instanceof com.airbnb.lottie.c.a.l) {
                return (com.airbnb.lottie.c.a.l) bVar;
            }
        }
        return null;
    }

    public c(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar, com.airbnb.lottie.c.b.n nVar) {
        this(gVar, aVar, nVar.getName(), a(gVar, aVar, nVar.getItems()), q(nVar.getItems()));
    }

    c(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar, String str, List<b> list, com.airbnb.lottie.c.a.l lVar) {
        this.aul = new Matrix();
        this.avy = new Path();
        this.avA = new RectF();
        this.name = str;
        this.atD = gVar;
        this.avM = list;
        if (lVar != null) {
            this.avO = lVar.sF();
            this.avO.a(aVar);
            this.avO.a(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            b bVar = list.get(size);
            if (bVar instanceof i) {
                arrayList.add((i) bVar);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((i) arrayList.get(size2)).a(list.listIterator(list.size()));
        }
    }

    @Override // com.airbnb.lottie.a.b.a.InterfaceC0039a
    public void rN() {
        this.atD.invalidateSelf();
    }

    @Override // com.airbnb.lottie.a.a.b
    public String getName() {
        return this.name;
    }

    @Override // com.airbnb.lottie.a.a.b
    public void c(List<b> list, List<b> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.avM.size());
        arrayList.addAll(list);
        for (int size = this.avM.size() - 1; size >= 0; size--) {
            b bVar = this.avM.get(size);
            bVar.c(arrayList, this.avM.subList(0, size));
            arrayList.add(bVar);
        }
    }

    List<l> rO() {
        if (this.avN == null) {
            this.avN = new ArrayList();
            for (int i = 0; i < this.avM.size(); i++) {
                b bVar = this.avM.get(i);
                if (bVar instanceof l) {
                    this.avN.add((l) bVar);
                }
            }
        }
        return this.avN;
    }

    Matrix rP() {
        com.airbnb.lottie.a.b.o oVar = this.avO;
        if (oVar != null) {
            return oVar.getMatrix();
        }
        this.aul.reset();
        return this.aul;
    }

    @Override // com.airbnb.lottie.a.a.l
    public Path getPath() {
        this.aul.reset();
        com.airbnb.lottie.a.b.o oVar = this.avO;
        if (oVar != null) {
            this.aul.set(oVar.getMatrix());
        }
        this.avy.reset();
        for (int size = this.avM.size() - 1; size >= 0; size--) {
            b bVar = this.avM.get(size);
            if (bVar instanceof l) {
                this.avy.addPath(((l) bVar).getPath(), this.aul);
            }
        }
        return this.avy;
    }

    @Override // com.airbnb.lottie.a.a.d
    public void a(Canvas canvas, Matrix matrix, int i) {
        this.aul.set(matrix);
        com.airbnb.lottie.a.b.o oVar = this.avO;
        if (oVar != null) {
            this.aul.preConcat(oVar.getMatrix());
            i = (int) ((((this.avO.sk().getValue().intValue() / 100.0f) * i) / 255.0f) * 255.0f);
        }
        for (int size = this.avM.size() - 1; size >= 0; size--) {
            b bVar = this.avM.get(size);
            if (bVar instanceof d) {
                ((d) bVar).a(canvas, this.aul, i);
            }
        }
    }

    @Override // com.airbnb.lottie.a.a.d
    public void a(RectF rectF, Matrix matrix) {
        this.aul.set(matrix);
        com.airbnb.lottie.a.b.o oVar = this.avO;
        if (oVar != null) {
            this.aul.preConcat(oVar.getMatrix());
        }
        this.avA.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.avM.size() - 1; size >= 0; size--) {
            b bVar = this.avM.get(size);
            if (bVar instanceof d) {
                ((d) bVar).a(this.avA, this.aul);
                if (rectF.isEmpty()) {
                    rectF.set(this.avA);
                } else {
                    rectF.set(Math.min(rectF.left, this.avA.left), Math.min(rectF.top, this.avA.top), Math.max(rectF.right, this.avA.right), Math.max(rectF.bottom, this.avA.bottom));
                }
            }
        }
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
                int iF = i + eVar.f(getName(), i);
                for (int i2 = 0; i2 < this.avM.size(); i2++) {
                    b bVar = this.avM.get(i2);
                    if (bVar instanceof com.airbnb.lottie.c.f) {
                        ((com.airbnb.lottie.c.f) bVar).a(eVar, iF, list, eVar2);
                    }
                }
            }
        }
    }

    @Override // com.airbnb.lottie.c.f
    public <T> void a(T t, com.airbnb.lottie.g.c<T> cVar) {
        com.airbnb.lottie.a.b.o oVar = this.avO;
        if (oVar != null) {
            oVar.b(t, cVar);
        }
    }
}
