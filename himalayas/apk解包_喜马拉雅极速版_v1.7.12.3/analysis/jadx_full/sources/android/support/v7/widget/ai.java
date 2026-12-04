package android.support.v7.widget;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class ai implements Runnable {
    static final ThreadLocal<ai> ajs = new ThreadLocal<>();
    static Comparator<b> ajx = new Comparator<b>() { // from class: android.support.v7.widget.ai.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            if ((bVar.ajE == null) != (bVar2.ajE == null)) {
                return bVar.ajE == null ? 1 : -1;
            }
            if (bVar.ajB != bVar2.ajB) {
                return bVar.ajB ? -1 : 1;
            }
            int i = bVar2.ajC - bVar.ajC;
            if (i != 0) {
                return i;
            }
            int i2 = bVar.ajD - bVar2.ajD;
            if (i2 != 0) {
                return i2;
            }
            return 0;
        }
    };
    long aju;
    long ajv;
    ArrayList<RecyclerView> ajt = new ArrayList<>();
    private ArrayList<b> ajw = new ArrayList<>();

    ai() {
    }

    static class b {
        public boolean ajB;
        public int ajC;
        public int ajD;
        public RecyclerView ajE;
        public int position;

        b() {
        }

        public void clear() {
            this.ajB = false;
            this.ajC = 0;
            this.ajD = 0;
            this.ajE = null;
            this.position = 0;
        }
    }

    static class a implements RecyclerView.i.a {
        int[] ajA;
        int ajy;
        int ajz;
        int cs;

        a() {
        }

        void an(int i, int i2) {
            this.ajy = i;
            this.ajz = i2;
        }

        void a(RecyclerView recyclerView, boolean z) {
            this.cs = 0;
            int[] iArr = this.ajA;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.i iVar = recyclerView.alN;
            if (recyclerView.YM == null || iVar == null || !iVar.pi()) {
                return;
            }
            if (z) {
                if (!recyclerView.alI.mH()) {
                    iVar.a(recyclerView.YM.getItemCount(), this);
                }
            } else if (!recyclerView.oX()) {
                iVar.a(this.ajy, this.ajz, recyclerView.amB, this);
            }
            if (this.cs > iVar.anh) {
                iVar.anh = this.cs;
                iVar.ani = z;
                recyclerView.alG.pv();
            }
        }

        @Override // android.support.v7.widget.RecyclerView.i.a
        public void ao(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i2 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i3 = this.cs * 2;
            int[] iArr = this.ajA;
            if (iArr == null) {
                this.ajA = new int[4];
                Arrays.fill(this.ajA, -1);
            } else if (i3 >= iArr.length) {
                this.ajA = new int[i3 * 2];
                System.arraycopy(iArr, 0, this.ajA, 0, iArr.length);
            }
            int[] iArr2 = this.ajA;
            iArr2[i3] = i;
            iArr2[i3 + 1] = i2;
            this.cs++;
        }

        boolean dL(int i) {
            if (this.ajA != null) {
                int i2 = this.cs * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.ajA[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }

        void nD() {
            int[] iArr = this.ajA;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.cs = 0;
        }
    }

    public void b(RecyclerView recyclerView) {
        this.ajt.add(recyclerView);
    }

    public void c(RecyclerView recyclerView) {
        this.ajt.remove(recyclerView);
    }

    void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.aju == 0) {
            this.aju = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.amA.an(i, i2);
    }

    private void nC() {
        b bVar;
        int size = this.ajt.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView = this.ajt.get(i2);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.amA.a(recyclerView, false);
                i += recyclerView.amA.cs;
            }
        }
        this.ajw.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView2 = this.ajt.get(i4);
            if (recyclerView2.getWindowVisibility() == 0) {
                a aVar = recyclerView2.amA;
                int iAbs = Math.abs(aVar.ajy) + Math.abs(aVar.ajz);
                int i5 = i3;
                for (int i6 = 0; i6 < aVar.cs * 2; i6 += 2) {
                    if (i5 >= this.ajw.size()) {
                        bVar = new b();
                        this.ajw.add(bVar);
                    } else {
                        bVar = this.ajw.get(i5);
                    }
                    int i7 = aVar.ajA[i6 + 1];
                    bVar.ajB = i7 <= iAbs;
                    bVar.ajC = iAbs;
                    bVar.ajD = i7;
                    bVar.ajE = recyclerView2;
                    bVar.position = aVar.ajA[i6];
                    i5++;
                }
                i3 = i5;
            }
        }
        Collections.sort(this.ajw, ajx);
    }

    static boolean a(RecyclerView recyclerView, int i) {
        int iNh = recyclerView.alJ.nh();
        for (int i2 = 0; i2 < iNh; i2++) {
            RecyclerView.v vVarCa = RecyclerView.ca(recyclerView.alJ.dG(i2));
            if (vVarCa.mPosition == i && !vVarCa.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    private RecyclerView.v a(RecyclerView recyclerView, int i, long j) {
        if (a(recyclerView, i)) {
            return null;
        }
        RecyclerView.o oVar = recyclerView.alG;
        try {
            recyclerView.oD();
            RecyclerView.v vVarB = oVar.b(i, false, j);
            if (vVarB != null) {
                if (vVarB.isBound() && !vVarB.isInvalid()) {
                    oVar.cz(vVarB.itemView);
                } else {
                    oVar.a(vVarB, false);
                }
            }
            return vVarB;
        } finally {
            recyclerView.aG(false);
        }
    }

    private void a(RecyclerView recyclerView, long j) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.amd && recyclerView.alJ.nh() != 0) {
            recyclerView.op();
        }
        a aVar = recyclerView.amA;
        aVar.a(recyclerView, true);
        if (aVar.cs != 0) {
            try {
                android.support.v4.os.b.beginSection("RV Nested Prefetch");
                recyclerView.amB.c(recyclerView.YM);
                for (int i = 0; i < aVar.cs * 2; i += 2) {
                    a(recyclerView, aVar.ajA[i], j);
                }
                android.support.v4.os.b.endSection();
            } catch (Throwable th) {
                android.support.v4.os.b.endSection();
                throw th;
            }
        }
    }

    private void a(b bVar, long j) {
        RecyclerView.v vVarA = a(bVar.ajE, bVar.position, bVar.ajB ? Long.MAX_VALUE : j);
        if (vVarA == null || vVarA.mNestedRecyclerView == null || !vVarA.isBound() || vVarA.isInvalid()) {
            return;
        }
        a(vVarA.mNestedRecyclerView.get(), j);
    }

    private void p(long j) {
        for (int i = 0; i < this.ajw.size(); i++) {
            b bVar = this.ajw.get(i);
            if (bVar.ajE == null) {
                return;
            }
            a(bVar, j);
            bVar.clear();
        }
    }

    void q(long j) {
        nC();
        p(j);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public void run() {
        try {
            android.support.v4.os.b.beginSection("RV Prefetch");
            if (this.ajt.isEmpty()) {
                return;
            }
            int size = this.ajt.size();
            long jMax = 0;
            for (int i = 0; i < size; i++) {
                RecyclerView recyclerView = this.ajt.get(i);
                if (recyclerView.getWindowVisibility() == 0) {
                    jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                return;
            }
            q(TimeUnit.MILLISECONDS.toNanos(jMax) + this.ajv);
        } finally {
            this.aju = 0L;
            android.support.v4.os.b.endSection();
        }
    }
}
