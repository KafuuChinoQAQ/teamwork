package android.support.v7.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    boolean ajF;
    int ajG;
    int[] ajH;
    View[] ajI;
    final SparseIntArray ajJ;
    final SparseIntArray ajK;
    b ajL;
    final Rect ajM;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.ajF = false;
        this.ajG = -1;
        this.ajJ = new SparseIntArray();
        this.ajK = new SparseIntArray();
        this.ajL = new a();
        this.ajM = new Rect();
        dN(b(context, attributeSet, i, i2).spanCount);
    }

    public GridLayoutManager(Context context, int i) {
        super(context);
        this.ajF = false;
        this.ajG = -1;
        this.ajJ = new SparseIntArray();
        this.ajK = new SparseIntArray();
        this.ajL = new a();
        this.ajM = new Rect();
        dN(i);
    }

    public GridLayoutManager(Context context, int i, int i2, boolean z) {
        super(context, i2, z);
        this.ajF = false;
        this.ajG = -1;
        this.ajJ = new SparseIntArray();
        this.ajK = new SparseIntArray();
        this.ajL = new a();
        this.ajM = new Rect();
        dN(i);
    }

    @Override // android.support.v7.widget.LinearLayoutManager
    public void aC(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.aC(false);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public int a(RecyclerView.o oVar, RecyclerView.s sVar) {
        if (this.gJ == 0) {
            return this.ajG;
        }
        if (sVar.getItemCount() < 1) {
            return 0;
        }
        return a(oVar, sVar, sVar.getItemCount() - 1) + 1;
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public int b(RecyclerView.o oVar, RecyclerView.s sVar) {
        if (this.gJ == 1) {
            return this.ajG;
        }
        if (sVar.getItemCount() < 1) {
            return 0;
        }
        return a(oVar, sVar, sVar.getItemCount() - 1) + 1;
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void a(RecyclerView.o oVar, RecyclerView.s sVar, View view, android.support.v4.view.a.b bVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.b(view, bVar);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        int iA = a(oVar, sVar, layoutParams2.pu());
        if (this.gJ == 0) {
            bVar.aw(android.support.v4.view.a.b.c.a(layoutParams2.nK(), layoutParams2.nL(), iA, 1, this.ajG > 1 && layoutParams2.nL() == this.ajG, false));
        } else {
            bVar.aw(android.support.v4.view.a.b.c.a(iA, 1, layoutParams2.nK(), layoutParams2.nL(), this.ajG > 1 && layoutParams2.nL() == this.ajG, false));
        }
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.i
    public void c(RecyclerView.o oVar, RecyclerView.s sVar) {
        if (sVar.pE()) {
            nF();
        }
        super.c(oVar, sVar);
        nE();
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.i
    public void a(RecyclerView.s sVar) {
        super.a(sVar);
        this.ajF = false;
    }

    private void nE() {
        this.ajJ.clear();
        this.ajK.clear();
    }

    private void nF() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i).getLayoutParams();
            int iPu = layoutParams.pu();
            this.ajJ.put(iPu, layoutParams.nL());
            this.ajK.put(iPu, layoutParams.nK());
        }
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void b(RecyclerView recyclerView, int i, int i2) {
        this.ajL.nM();
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void d(RecyclerView recyclerView) {
        this.ajL.nM();
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void c(RecyclerView recyclerView, int i, int i2) {
        this.ajL.nM();
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.ajL.nM();
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, int i, int i2, int i3) {
        this.ajL.nM();
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.i
    public RecyclerView.LayoutParams nG() {
        if (this.gJ == 0) {
            return new LayoutParams(-2, -1);
        }
        return new LayoutParams(-1, -2);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public RecyclerView.LayoutParams q(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public RecyclerView.LayoutParams f(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public boolean a(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void a(b bVar) {
        this.ajL = bVar;
    }

    private void nH() {
        int height;
        if (getOrientation() == 1) {
            height = (getWidth() - getPaddingRight()) - getPaddingLeft();
        } else {
            height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        }
        dM(height);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void a(Rect rect, int i, int i2) {
        int iP;
        int iP2;
        if (this.ajH == null) {
            super.a(rect, i, i2);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.gJ == 1) {
            iP2 = p(i2, rect.height() + paddingTop, getMinimumHeight());
            int[] iArr = this.ajH;
            iP = p(i, iArr[iArr.length - 1] + paddingLeft, getMinimumWidth());
        } else {
            iP = p(i, rect.width() + paddingLeft, getMinimumWidth());
            int[] iArr2 = this.ajH;
            iP2 = p(i2, iArr2[iArr2.length - 1] + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iP, iP2);
    }

    private void dM(int i) {
        this.ajH = d(this.ajH, this.ajG, i);
    }

    static int[] d(int[] iArr, int i, int i2) {
        int i3;
        if (iArr == null || iArr.length != i + 1 || iArr[iArr.length - 1] != i2) {
            iArr = new int[i + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i2 / i;
        int i6 = i2 % i;
        int i7 = 0;
        for (int i8 = 1; i8 <= i; i8++) {
            i4 += i6;
            if (i4 <= 0 || i - i4 >= i6) {
                i3 = i5;
            } else {
                i3 = i5 + 1;
                i4 -= i;
            }
            i7 += i3;
            iArr[i8] = i7;
        }
        return iArr;
    }

    int ap(int i, int i2) {
        if (this.gJ == 1 && nw()) {
            int[] iArr = this.ajH;
            int i3 = this.ajG;
            return iArr[i3 - i] - iArr[(i3 - i) - i2];
        }
        int[] iArr2 = this.ajH;
        return iArr2[i2 + i] - iArr2[i];
    }

    @Override // android.support.v7.widget.LinearLayoutManager
    void a(RecyclerView.o oVar, RecyclerView.s sVar, LinearLayoutManager.a aVar, int i) {
        super.a(oVar, sVar, aVar, i);
        nH();
        if (sVar.getItemCount() > 0 && !sVar.pE()) {
            b(oVar, sVar, aVar, i);
        }
        nI();
    }

    private void nI() {
        View[] viewArr = this.ajI;
        if (viewArr == null || viewArr.length != this.ajG) {
            this.ajI = new View[this.ajG];
        }
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.i
    public int a(int i, RecyclerView.o oVar, RecyclerView.s sVar) {
        nH();
        nI();
        return super.a(i, oVar, sVar);
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.i
    public int b(int i, RecyclerView.o oVar, RecyclerView.s sVar) {
        nH();
        nI();
        return super.b(i, oVar, sVar);
    }

    private void b(RecyclerView.o oVar, RecyclerView.s sVar, LinearLayoutManager.a aVar, int i) {
        boolean z = i == 1;
        int iB = b(oVar, sVar, aVar.mPosition);
        if (z) {
            while (iB > 0 && aVar.mPosition > 0) {
                aVar.mPosition--;
                iB = b(oVar, sVar, aVar.mPosition);
            }
            return;
        }
        int itemCount = sVar.getItemCount() - 1;
        int i2 = aVar.mPosition;
        while (i2 < itemCount) {
            int i3 = i2 + 1;
            int iB2 = b(oVar, sVar, i3);
            if (iB2 <= iB) {
                break;
            }
            i2 = i3;
            iB = iB2;
        }
        aVar.mPosition = i2;
    }

    @Override // android.support.v7.widget.LinearLayoutManager
    View a(RecyclerView.o oVar, RecyclerView.s sVar, int i, int i2, int i3) {
        nR();
        int iOi = this.akm.oi();
        int iOj = this.akm.oj();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            int iCk = ck(childAt);
            if (iCk >= 0 && iCk < i3 && b(oVar, sVar, iCk) == 0) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).ps()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.akm.bQ(childAt) < iOj && this.akm.bR(childAt) >= iOi) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    private int a(RecyclerView.o oVar, RecyclerView.s sVar, int i) {
        if (!sVar.pE()) {
            return this.ajL.as(i, this.ajG);
        }
        int iEg = oVar.eg(i);
        if (iEg == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
            return 0;
        }
        return this.ajL.as(iEg, this.ajG);
    }

    private int b(RecyclerView.o oVar, RecyclerView.s sVar, int i) {
        if (!sVar.pE()) {
            return this.ajL.ar(i, this.ajG);
        }
        int i2 = this.ajK.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iEg = oVar.eg(i);
        if (iEg == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
            return 0;
        }
        return this.ajL.ar(iEg, this.ajG);
    }

    private int c(RecyclerView.o oVar, RecyclerView.s sVar, int i) {
        if (!sVar.pE()) {
            return this.ajL.dO(i);
        }
        int i2 = this.ajJ.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iEg = oVar.eg(i);
        if (iEg == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
            return 1;
        }
        return this.ajL.dO(iEg);
    }

    @Override // android.support.v7.widget.LinearLayoutManager
    void a(RecyclerView.s sVar, LinearLayoutManager.c cVar, RecyclerView.i.a aVar) {
        int iDO = this.ajG;
        for (int i = 0; i < this.ajG && cVar.b(sVar) && iDO > 0; i++) {
            int i2 = cVar.ajT;
            aVar.ao(i2, Math.max(0, cVar.akE));
            iDO -= this.ajL.dO(i2);
            cVar.ajT += cVar.ajU;
        }
    }

    @Override // android.support.v7.widget.LinearLayoutManager
    void a(RecyclerView.o oVar, RecyclerView.s sVar, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int iBV;
        int iBV2;
        int i7;
        int iBV3;
        int iA;
        int iA2;
        boolean z;
        View viewA;
        int iOl = this.akm.ol();
        boolean z2 = iOl != 1073741824;
        int i8 = getChildCount() > 0 ? this.ajH[this.ajG] : 0;
        if (z2) {
            nH();
        }
        boolean z3 = cVar.ajU == 1;
        int iB = this.ajG;
        if (z3) {
            i = 0;
            i2 = 0;
        } else {
            iB = b(oVar, sVar, cVar.ajT) + c(oVar, sVar, cVar.ajT);
            i = 0;
            i2 = 0;
        }
        while (i2 < this.ajG && cVar.b(sVar) && iB > 0) {
            int i9 = cVar.ajT;
            int iC = c(oVar, sVar, i9);
            if (iC > this.ajG) {
                throw new IllegalArgumentException("Item at position " + i9 + " requires " + iC + " spans but GridLayoutManager has only " + this.ajG + " spans.");
            }
            iB -= iC;
            if (iB < 0 || (viewA = cVar.a(oVar)) == null) {
                break;
            }
            i += iC;
            this.ajI[i2] = viewA;
            i2++;
        }
        if (i2 == 0) {
            bVar.Zm = true;
            return;
        }
        float f = 0.0f;
        int i10 = i2;
        a(oVar, sVar, i2, i, z3);
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            View view = this.ajI[i12];
            if (cVar.akH != null) {
                z = false;
                if (z3) {
                    cj(view);
                } else {
                    F(view, 0);
                }
            } else if (z3) {
                addView(view);
                z = false;
            } else {
                z = false;
                addView(view, 0);
            }
            i(view, this.ajM);
            b(view, iOl, z);
            int iBU = this.akm.bU(view);
            if (iBU > i11) {
                i11 = iBU;
            }
            float fBV = (this.akm.bV(view) * 1.0f) / ((LayoutParams) view.getLayoutParams()).ajO;
            if (fBV > f) {
                f = fBV;
            }
        }
        if (z2) {
            c(f, i8);
            i11 = 0;
            for (int i13 = 0; i13 < i10; i13++) {
                View view2 = this.ajI[i13];
                b(view2, 1073741824, true);
                int iBU2 = this.akm.bU(view2);
                if (iBU2 > i11) {
                    i11 = iBU2;
                }
            }
        }
        for (int i14 = 0; i14 < i10; i14++) {
            View view3 = this.ajI[i14];
            if (this.akm.bU(view3) != i11) {
                LayoutParams layoutParams = (LayoutParams) view3.getLayoutParams();
                Rect rect = layoutParams.ajM;
                int i15 = rect.top + rect.bottom + layoutParams.topMargin + layoutParams.bottomMargin;
                int i16 = rect.left + rect.right + layoutParams.leftMargin + layoutParams.rightMargin;
                int iAp = ap(layoutParams.ajN, layoutParams.ajO);
                if (this.gJ == 1) {
                    iA2 = a(iAp, 1073741824, i16, layoutParams.width, false);
                    iA = View.MeasureSpec.makeMeasureSpec(i11 - i15, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11 - i16, 1073741824);
                    iA = a(iAp, 1073741824, i15, layoutParams.height, false);
                    iA2 = iMakeMeasureSpec;
                }
                a(view3, iA2, iA, true);
            }
        }
        int i17 = 0;
        bVar.akC = i11;
        if (this.gJ == 1) {
            if (cVar.sg == -1) {
                int i18 = cVar.Ls;
                i6 = i18;
                i5 = i18 - i11;
                i3 = 0;
                i4 = 0;
            } else {
                int i19 = cVar.Ls;
                i5 = i19;
                i6 = i11 + i19;
                i3 = 0;
                i4 = 0;
            }
        } else if (cVar.sg == -1) {
            int i20 = cVar.Ls;
            int i21 = i20 - i11;
            i5 = 0;
            i6 = 0;
            i4 = i20;
            i3 = i21;
        } else {
            i3 = cVar.Ls;
            i4 = i11 + i3;
            i5 = 0;
            i6 = 0;
        }
        while (i17 < i10) {
            View view4 = this.ajI[i17];
            LayoutParams layoutParams2 = (LayoutParams) view4.getLayoutParams();
            if (this.gJ == 1) {
                if (nw()) {
                    int paddingLeft = getPaddingLeft() + this.ajH[this.ajG - layoutParams2.ajN];
                    iBV2 = paddingLeft;
                    iBV = paddingLeft - this.akm.bV(view4);
                    i7 = i5;
                    iBV3 = i6;
                } else {
                    int paddingLeft2 = getPaddingLeft() + this.ajH[layoutParams2.ajN];
                    iBV = paddingLeft2;
                    iBV2 = this.akm.bV(view4) + paddingLeft2;
                    i7 = i5;
                    iBV3 = i6;
                }
            } else {
                int paddingTop = getPaddingTop() + this.ajH[layoutParams2.ajN];
                iBV = i3;
                iBV2 = i4;
                i7 = paddingTop;
                iBV3 = this.akm.bV(view4) + paddingTop;
            }
            l(view4, iBV, i7, iBV2, iBV3);
            if (layoutParams2.ps() || layoutParams2.pt()) {
                bVar.akD = true;
            }
            bVar.Zn |= view4.hasFocusable();
            i17++;
            i3 = iBV;
            i5 = i7;
            i4 = iBV2;
            i6 = iBV3;
        }
        Arrays.fill(this.ajI, (Object) null);
    }

    private void b(View view, int i, boolean z) {
        int iA;
        int iA2;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect = layoutParams.ajM;
        int i2 = rect.top + rect.bottom + layoutParams.topMargin + layoutParams.bottomMargin;
        int i3 = rect.left + rect.right + layoutParams.leftMargin + layoutParams.rightMargin;
        int iAp = ap(layoutParams.ajN, layoutParams.ajO);
        if (this.gJ == 1) {
            iA2 = a(iAp, i, i3, layoutParams.width, false);
            iA = a(this.akm.ok(), pl(), i2, layoutParams.height, true);
        } else {
            int iA3 = a(iAp, i, i2, layoutParams.height, false);
            int iA4 = a(this.akm.ok(), pk(), i3, layoutParams.width, true);
            iA = iA3;
            iA2 = iA4;
        }
        a(view, iA2, iA, z);
    }

    private void c(float f, int i) {
        dM(Math.max(Math.round(f * this.ajG), i));
    }

    private void a(View view, int i, int i2, boolean z) {
        boolean zB;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (z) {
            zB = a(view, i, i2, layoutParams);
        } else {
            zB = b(view, i, i2, layoutParams);
        }
        if (zB) {
            view.measure(i, i2);
        }
    }

    private void a(RecyclerView.o oVar, RecyclerView.s sVar, int i, int i2, boolean z) {
        int i3;
        int i4;
        int i5 = 0;
        int i6 = -1;
        if (z) {
            i6 = i;
            i3 = 0;
            i4 = 1;
        } else {
            i3 = i - 1;
            i4 = -1;
        }
        while (i3 != i6) {
            View view = this.ajI[i3];
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            layoutParams.ajO = c(oVar, sVar, ck(view));
            layoutParams.ajN = i5;
            i5 += layoutParams.ajO;
            i3 += i4;
        }
    }

    public void dN(int i) {
        if (i == this.ajG) {
            return;
        }
        this.ajF = true;
        if (i < 1) {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i);
        }
        this.ajG = i;
        this.ajL.nM();
        requestLayout();
    }

    public static abstract class b {
        final SparseIntArray ajP = new SparseIntArray();
        private boolean ajQ = false;

        public abstract int dO(int i);

        public void nM() {
            this.ajP.clear();
        }

        int ar(int i, int i2) {
            if (!this.ajQ) {
                return aq(i, i2);
            }
            int i3 = this.ajP.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int iAq = aq(i, i2);
            this.ajP.put(i, iAq);
            return iAq;
        }

        public int aq(int i, int i2) {
            int i3;
            int iDO;
            int iDP;
            int iDO2 = dO(i);
            if (iDO2 == i2) {
                return 0;
            }
            if (!this.ajQ || this.ajP.size() <= 0 || (iDP = dP(i)) < 0) {
                i3 = 0;
                iDO = 0;
            } else {
                iDO = this.ajP.get(iDP) + dO(iDP);
                i3 = iDP + 1;
            }
            while (i3 < i) {
                int iDO3 = dO(i3);
                iDO += iDO3;
                if (iDO == i2) {
                    iDO = 0;
                } else if (iDO > i2) {
                    iDO = iDO3;
                }
                i3++;
            }
            if (iDO2 + iDO <= i2) {
                return iDO;
            }
            return 0;
        }

        int dP(int i) {
            int size = this.ajP.size() - 1;
            int i2 = 0;
            while (i2 <= size) {
                int i3 = (i2 + size) >>> 1;
                if (this.ajP.keyAt(i3) < i) {
                    i2 = i3 + 1;
                } else {
                    size = i3 - 1;
                }
            }
            int i4 = i2 - 1;
            if (i4 < 0 || i4 >= this.ajP.size()) {
                return -1;
            }
            return this.ajP.keyAt(i4);
        }

        public int as(int i, int i2) {
            int iDO = dO(i);
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int iDO2 = dO(i5);
                i3 += iDO2;
                if (i3 == i2) {
                    i4++;
                    i3 = 0;
                } else if (i3 > i2) {
                    i4++;
                    i3 = iDO2;
                }
            }
            return i3 + iDO > i2 ? i4 + 1 : i4;
        }
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.i
    public View a(View view, int i, RecyclerView.o oVar, RecyclerView.s sVar) {
        int childCount;
        int childCount2;
        int i2;
        View view2;
        int i3;
        int i4;
        View view3;
        int iMin;
        int i5;
        boolean z;
        RecyclerView.o oVar2 = oVar;
        RecyclerView.s sVar2 = sVar;
        View viewBY = bY(view);
        View view4 = null;
        if (viewBY == null) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) viewBY.getLayoutParams();
        int i6 = layoutParams.ajN;
        int i7 = layoutParams.ajN + layoutParams.ajO;
        if (super.a(view, i, oVar, sVar) == null) {
            return null;
        }
        if ((dU(i) == 1) != this.akp) {
            childCount2 = getChildCount() - 1;
            childCount = -1;
            i2 = -1;
        } else {
            childCount = getChildCount();
            childCount2 = 0;
            i2 = 1;
        }
        boolean z2 = this.gJ == 1 && nw();
        int iA = a(oVar2, sVar2, childCount2);
        View view5 = null;
        int i8 = -1;
        int iMin2 = 0;
        int i9 = 0;
        int i10 = -1;
        while (childCount2 != childCount) {
            int iA2 = a(oVar2, sVar2, childCount2);
            View childAt = getChildAt(childCount2);
            if (childAt == viewBY) {
                break;
            }
            if (!childAt.hasFocusable() || iA2 == iA) {
                LayoutParams layoutParams2 = (LayoutParams) childAt.getLayoutParams();
                int i11 = layoutParams2.ajN;
                view2 = viewBY;
                i3 = childCount;
                int i12 = layoutParams2.ajN + layoutParams2.ajO;
                if (childAt.hasFocusable() && i11 == i6 && i12 == i7) {
                    return childAt;
                }
                if (!(childAt.hasFocusable() && view4 == null) && (childAt.hasFocusable() || view5 != null)) {
                    int iMin3 = Math.min(i12, i7) - Math.max(i11, i6);
                    if (!childAt.hasFocusable()) {
                        if (view4 == null) {
                            i4 = i8;
                            view3 = view5;
                            if (a(childAt, false, true)) {
                                iMin = i9;
                                if (iMin3 > iMin) {
                                    i5 = i10;
                                    z = true;
                                } else if (iMin3 == iMin) {
                                    i5 = i10;
                                    if (z2 == (i11 > i5)) {
                                        z = true;
                                    }
                                } else {
                                    i5 = i10;
                                }
                            } else {
                                iMin = i9;
                                i5 = i10;
                            }
                        } else {
                            i4 = i8;
                            view3 = view5;
                            iMin = i9;
                            i5 = i10;
                        }
                        z = false;
                    } else if (iMin3 > iMin2) {
                        i4 = i8;
                        view3 = view5;
                        iMin = i9;
                        i5 = i10;
                        z = true;
                    } else {
                        if (iMin3 == iMin2) {
                            if (z2 == (i11 > i8)) {
                                i4 = i8;
                                view3 = view5;
                                iMin = i9;
                                i5 = i10;
                                z = true;
                            }
                        }
                        i4 = i8;
                        view3 = view5;
                        iMin = i9;
                        i5 = i10;
                        z = false;
                    }
                } else {
                    i4 = i8;
                    view3 = view5;
                    iMin = i9;
                    i5 = i10;
                    z = true;
                }
                if (z) {
                    if (childAt.hasFocusable()) {
                        int i13 = layoutParams2.ajN;
                        view5 = view3;
                        iMin2 = Math.min(i12, i7) - Math.max(i11, i6);
                        i4 = i13;
                        i10 = i5;
                        view4 = childAt;
                    } else {
                        view5 = childAt;
                        i10 = layoutParams2.ajN;
                        iMin = Math.min(i12, i7) - Math.max(i11, i6);
                    }
                }
                childCount2 += i2;
                i9 = iMin;
                viewBY = view2;
                childCount = i3;
                i8 = i4;
                oVar2 = oVar;
                sVar2 = sVar;
            } else {
                if (view4 != null) {
                    break;
                }
                view2 = viewBY;
                i4 = i8;
                view3 = view5;
                i3 = childCount;
                iMin = i9;
                i5 = i10;
            }
            view5 = view3;
            i10 = i5;
            childCount2 += i2;
            i9 = iMin;
            viewBY = view2;
            childCount = i3;
            i8 = i4;
            oVar2 = oVar;
            sVar2 = sVar;
        }
        return view4 != null ? view4 : view5;
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.i
    public boolean nJ() {
        return this.akv == null && !this.ajF;
    }

    public static final class a extends b {
        @Override // android.support.v7.widget.GridLayoutManager.b
        public int dO(int i) {
            return 1;
        }

        @Override // android.support.v7.widget.GridLayoutManager.b
        public int aq(int i, int i2) {
            return i % i2;
        }
    }

    public static class LayoutParams extends RecyclerView.LayoutParams {
        int ajN;
        int ajO;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.ajN = -1;
            this.ajO = 0;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.ajN = -1;
            this.ajO = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.ajN = -1;
            this.ajO = 0;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.ajN = -1;
            this.ajO = 0;
        }

        public int nK() {
            return this.ajN;
        }

        public int nL() {
            return this.ajO;
        }
    }
}
