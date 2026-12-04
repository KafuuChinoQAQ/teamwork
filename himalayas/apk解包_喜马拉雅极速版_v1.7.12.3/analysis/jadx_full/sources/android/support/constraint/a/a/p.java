package android.support.constraint.a.a;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class p {
    private int hZ;
    private int ia;
    private ArrayList<a> jV = new ArrayList<>();
    private int mHeight;
    private int mWidth;

    static class a {
        private e gS;
        private int gT;
        private e jC;
        private e.b jW;
        private int jX;

        public a(e eVar) {
            this.jC = eVar;
            this.gS = eVar.bc();
            this.gT = eVar.ba();
            this.jW = eVar.bb();
            this.jX = eVar.bd();
        }

        public void g(f fVar) {
            this.jC = fVar.a(this.jC.aZ());
            e eVar = this.jC;
            if (eVar != null) {
                this.gS = eVar.bc();
                this.gT = this.jC.ba();
                this.jW = this.jC.bb();
                this.jX = this.jC.bd();
                return;
            }
            this.gS = null;
            this.gT = 0;
            this.jW = e.b.STRONG;
            this.jX = 0;
        }

        public void h(f fVar) {
            fVar.a(this.jC.aZ()).a(this.gS, this.gT, this.jW, this.jX);
        }
    }

    public p(f fVar) {
        this.hZ = fVar.getX();
        this.ia = fVar.getY();
        this.mWidth = fVar.getWidth();
        this.mHeight = fVar.getHeight();
        ArrayList<e> arrayListBw = fVar.bw();
        int size = arrayListBw.size();
        for (int i = 0; i < size; i++) {
            this.jV.add(new a(arrayListBw.get(i)));
        }
    }

    public void g(f fVar) {
        this.hZ = fVar.getX();
        this.ia = fVar.getY();
        this.mWidth = fVar.getWidth();
        this.mHeight = fVar.getHeight();
        int size = this.jV.size();
        for (int i = 0; i < size; i++) {
            this.jV.get(i).g(fVar);
        }
    }

    public void h(f fVar) {
        fVar.setX(this.hZ);
        fVar.setY(this.ia);
        fVar.setWidth(this.mWidth);
        fVar.setHeight(this.mHeight);
        int size = this.jV.size();
        for (int i = 0; i < size; i++) {
            this.jV.get(i).h(fVar);
        }
    }
}
