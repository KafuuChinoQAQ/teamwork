package android.support.constraint.a.a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class h {
    public boolean jl;
    public List<f> jp;
    int jq;
    int jr;
    public final int[] js;
    List<f> jt;
    List<f> ju;
    HashSet<f> jv;
    HashSet<f> jw;
    List<f> jx;
    List<f> jy;

    h(List<f> list) {
        this.jq = -1;
        this.jr = -1;
        this.jl = false;
        this.js = new int[]{this.jq, this.jr};
        this.jt = new ArrayList();
        this.ju = new ArrayList();
        this.jv = new HashSet<>();
        this.jw = new HashSet<>();
        this.jx = new ArrayList();
        this.jy = new ArrayList();
        this.jp = list;
    }

    h(List<f> list, boolean z) {
        this.jq = -1;
        this.jr = -1;
        this.jl = false;
        this.js = new int[]{this.jq, this.jr};
        this.jt = new ArrayList();
        this.ju = new ArrayList();
        this.jv = new HashSet<>();
        this.jw = new HashSet<>();
        this.jx = new ArrayList();
        this.jy = new ArrayList();
        this.jp = list;
        this.jl = z;
    }

    public List<f> O(int i) {
        if (i == 0) {
            return this.jt;
        }
        if (i == 1) {
            return this.ju;
        }
        return null;
    }

    Set<f> P(int i) {
        if (i == 0) {
            return this.jv;
        }
        if (i == 1) {
            return this.jw;
        }
        return null;
    }

    void d(f fVar, int i) {
        if (i == 0) {
            this.jv.add(fVar);
        } else if (i == 1) {
            this.jw.add(fVar);
        }
    }

    List<f> bN() {
        if (!this.jx.isEmpty()) {
            return this.jx;
        }
        int size = this.jp.size();
        for (int i = 0; i < size; i++) {
            f fVar = this.jp.get(i);
            if (!fVar.iD) {
                a((ArrayList) this.jx, fVar);
            }
        }
        this.jy.clear();
        this.jy.addAll(this.jp);
        this.jy.removeAll(this.jx);
        return this.jx;
    }

    private void a(ArrayList<f> arrayList, f fVar) {
        if (fVar.iF) {
            return;
        }
        arrayList.add(fVar);
        fVar.iF = true;
        if (fVar.bh()) {
            return;
        }
        if (fVar instanceof j) {
            j jVar = (j) fVar;
            int i = jVar.gG;
            for (int i2 = 0; i2 < i; i2++) {
                a(arrayList, jVar.jH[i2]);
            }
        }
        int length = fVar.hT.length;
        for (int i3 = 0; i3 < length; i3++) {
            e eVar = fVar.hT[i3].gS;
            if (eVar != null) {
                f fVar2 = eVar.gQ;
                if (eVar != null && fVar2 != fVar.bl()) {
                    a(arrayList, fVar2);
                }
            }
        }
    }

    void bO() {
        int size = this.jy.size();
        for (int i = 0; i < size; i++) {
            e(this.jy.get(i));
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004b  */
    private void e(f fVar) {
        e eVar;
        int width;
        int iBa;
        e eVar2;
        int iBa2;
        if (!fVar.iD || fVar.bh()) {
            return;
        }
        boolean z = fVar.hN.gS != null;
        if (z) {
            eVar = fVar.hN.gS;
        } else {
            eVar = fVar.hL.gS;
        }
        if (eVar == null) {
            width = 0;
        } else {
            if (!eVar.gQ.iE) {
                e(eVar.gQ);
            }
            if (eVar.gR == e.c.RIGHT) {
                width = eVar.gQ.getWidth() + eVar.gQ.hZ;
            } else if (eVar.gR == e.c.LEFT) {
                width = eVar.gQ.hZ;
            } else {
                width = 0;
            }
        }
        if (z) {
            iBa = width - fVar.hN.ba();
        } else {
            iBa = width + fVar.hL.ba() + fVar.getWidth();
        }
        fVar.i(iBa - fVar.getWidth(), iBa);
        if (fVar.hP.gS != null) {
            e eVar3 = fVar.hP.gS;
            if (!eVar3.gQ.iE) {
                e(eVar3.gQ);
            }
            int i = (eVar3.gQ.ia + eVar3.gQ.im) - fVar.im;
            fVar.j(i, fVar.mHeight + i);
            fVar.iE = true;
            return;
        }
        boolean z2 = fVar.hO.gS != null;
        if (z2) {
            eVar2 = fVar.hO.gS;
        } else {
            eVar2 = fVar.hM.gS;
        }
        if (eVar2 != null) {
            if (!eVar2.gQ.iE) {
                e(eVar2.gQ);
            }
            if (eVar2.gR == e.c.BOTTOM) {
                iBa = eVar2.gQ.ia + eVar2.gQ.getHeight();
            } else if (eVar2.gR == e.c.TOP) {
                iBa = eVar2.gQ.ia;
            }
        }
        if (z2) {
            iBa2 = iBa - fVar.hO.ba();
        } else {
            iBa2 = iBa + fVar.hM.ba() + fVar.getHeight();
        }
        fVar.j(iBa2 - fVar.getHeight(), iBa2);
        fVar.iE = true;
    }
}
