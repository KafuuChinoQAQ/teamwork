package android.support.constraint.a.a;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class q extends f {
    protected ArrayList<f> jY = new ArrayList<>();

    @Override // android.support.constraint.a.a.f
    public void reset() {
        this.jY.clear();
        super.reset();
    }

    public void f(f fVar) {
        this.jY.add(fVar);
        if (fVar.bl() != null) {
            ((q) fVar.bl()).i(fVar);
        }
        fVar.b(this);
    }

    public void i(f fVar) {
        this.jY.remove(fVar);
        fVar.b((f) null);
    }

    public g bT() {
        f fVarBl = bl();
        g gVar = this instanceof g ? (g) this : null;
        while (fVarBl != null) {
            fVarBl = fVarBl.bl();
            if (fVarBl instanceof g) {
                gVar = (g) fVarBl;
            }
        }
        return gVar;
    }

    @Override // android.support.constraint.a.a.f
    public void h(int i, int i2) {
        super.h(i, i2);
        int size = this.jY.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.jY.get(i3).h(br(), bs());
        }
    }

    @Override // android.support.constraint.a.a.f
    public void bx() {
        super.bx();
        ArrayList<f> arrayList = this.jY;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            f fVar = this.jY.get(i);
            fVar.h(bp(), bq());
            if (!(fVar instanceof g)) {
                fVar.bx();
            }
        }
    }

    public void bG() {
        bx();
        ArrayList<f> arrayList = this.jY;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            f fVar = this.jY.get(i);
            if (fVar instanceof q) {
                ((q) fVar).bG();
            }
        }
    }

    @Override // android.support.constraint.a.a.f
    public void b(android.support.constraint.a.c cVar) {
        super.b(cVar);
        int size = this.jY.size();
        for (int i = 0; i < size; i++) {
            this.jY.get(i).b(cVar);
        }
    }

    public void bU() {
        this.jY.clear();
    }
}
