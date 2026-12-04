package android.support.v7.widget;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.i {
    private c akl;
    am akm;
    private boolean akn;
    private boolean ako;
    boolean akp;
    private boolean akq;
    private boolean akr;
    int aks;
    int akt;
    private boolean aku;
    SavedState akv;
    final a akw;
    private final b akx;
    private int aky;
    int gJ;

    void a(RecyclerView.o oVar, RecyclerView.s sVar, a aVar, int i) {
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public boolean nN() {
        return true;
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    public LinearLayoutManager(Context context, int i, boolean z) {
        this.gJ = 1;
        this.ako = false;
        this.akp = false;
        this.akq = false;
        this.akr = true;
        this.aks = -1;
        this.akt = Integer.MIN_VALUE;
        this.akv = null;
        this.akw = new a();
        this.akx = new b();
        this.aky = 2;
        setOrientation(i);
        aD(z);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.gJ = 1;
        this.ako = false;
        this.akp = false;
        this.akq = false;
        this.akr = true;
        this.aks = -1;
        this.akt = Integer.MIN_VALUE;
        this.akv = null;
        this.akw = new a();
        this.akx = new b();
        this.aky = 2;
        RecyclerView.i.b bVarB = b(context, attributeSet, i, i2);
        setOrientation(bVarB.orientation);
        aD(bVarB.anm);
        aC(bVarB.ann);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public RecyclerView.LayoutParams nG() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, RecyclerView.o oVar) {
        super.a(recyclerView, oVar);
        if (this.aku) {
            d(oVar);
            oVar.clear();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(nX());
            accessibilityEvent.setToIndex(nY());
        }
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public Parcelable onSaveInstanceState() {
        SavedState savedState = this.akv;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        if (getChildCount() > 0) {
            nR();
            boolean z = this.akn ^ this.akp;
            savedState2.akK = z;
            if (z) {
                View viewNW = nW();
                savedState2.akJ = this.akm.oj() - this.akm.bR(viewNW);
                savedState2.akI = ck(viewNW);
            } else {
                View viewNV = nV();
                savedState2.akI = ck(viewNV);
                savedState2.akJ = this.akm.bQ(viewNV) - this.akm.oi();
            }
        } else {
            savedState2.od();
        }
        return savedState2;
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.akv = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public boolean nO() {
        return this.gJ == 0;
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public boolean nP() {
        return this.gJ == 1;
    }

    public void aC(boolean z) {
        al(null);
        if (this.akq == z) {
            return;
        }
        this.akq = z;
        requestLayout();
    }

    public int getOrientation() {
        return this.gJ;
    }

    public void setOrientation(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i);
        }
        al(null);
        if (i != this.gJ || this.akm == null) {
            this.akm = am.a(this, i);
            this.akw.akm = this.akm;
            this.gJ = i;
            requestLayout();
        }
    }

    private void nQ() {
        if (this.gJ == 1 || !nw()) {
            this.akp = this.ako;
        } else {
            this.akp = !this.ako;
        }
    }

    public void aD(boolean z) {
        al(null);
        if (z == this.ako) {
            return;
        }
        this.ako = z;
        requestLayout();
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public View dS(int i) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int iCk = i - ck(getChildAt(0));
        if (iCk >= 0 && iCk < childCount) {
            View childAt = getChildAt(iCk);
            if (ck(childAt) == i) {
                return childAt;
            }
        }
        return super.dS(i);
    }

    protected int c(RecyclerView.s sVar) {
        if (sVar.pH()) {
            return this.akm.ok();
        }
        return 0;
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void c(RecyclerView.o oVar, RecyclerView.s sVar) {
        int i;
        int i2;
        int i3;
        int i4;
        View viewDS;
        int iBQ;
        int i5 = -1;
        if ((this.akv != null || this.aks != -1) && sVar.getItemCount() == 0) {
            d(oVar);
            return;
        }
        SavedState savedState = this.akv;
        if (savedState != null && savedState.oc()) {
            this.aks = this.akv.akI;
        }
        nR();
        this.akl.ajR = false;
        nQ();
        View focusedChild = getFocusedChild();
        if (!this.akw.akB || this.aks != -1 || this.akv != null) {
            this.akw.reset();
            a aVar = this.akw;
            aVar.akA = this.akp ^ this.akq;
            a(oVar, sVar, aVar);
            this.akw.akB = true;
        } else if (focusedChild != null && (this.akm.bQ(focusedChild) >= this.akm.oj() || this.akm.bR(focusedChild) <= this.akm.oi())) {
            this.akw.D(focusedChild, ck(focusedChild));
        }
        int iC = c(sVar);
        if (this.akl.akG >= 0) {
            i = iC;
            iC = 0;
        } else {
            i = 0;
        }
        int iOi = iC + this.akm.oi();
        int endPadding = i + this.akm.getEndPadding();
        if (sVar.pE() && (i4 = this.aks) != -1 && this.akt != Integer.MIN_VALUE && (viewDS = dS(i4)) != null) {
            if (this.akp) {
                iBQ = (this.akm.oj() - this.akm.bR(viewDS)) - this.akt;
            } else {
                iBQ = this.akt - (this.akm.bQ(viewDS) - this.akm.oi());
            }
            if (iBQ > 0) {
                iOi += iBQ;
            } else {
                endPadding -= iBQ;
            }
        }
        if (this.akw.akA) {
            if (this.akp) {
                i5 = 1;
            }
        } else if (!this.akp) {
            i5 = 1;
        }
        a(oVar, sVar, this.akw, i5);
        b(oVar);
        this.akl.ajY = nT();
        this.akl.akF = sVar.pE();
        if (this.akw.akA) {
            b(this.akw);
            c cVar = this.akl;
            cVar.mExtra = iOi;
            a(oVar, cVar, sVar, false);
            i3 = this.akl.Ls;
            int i6 = this.akl.ajT;
            if (this.akl.ajS > 0) {
                endPadding += this.akl.ajS;
            }
            a(this.akw);
            c cVar2 = this.akl;
            cVar2.mExtra = endPadding;
            cVar2.ajT += this.akl.ajU;
            a(oVar, this.akl, sVar, false);
            i2 = this.akl.Ls;
            if (this.akl.ajS > 0) {
                int i7 = this.akl.ajS;
                ax(i6, i3);
                c cVar3 = this.akl;
                cVar3.mExtra = i7;
                a(oVar, cVar3, sVar, false);
                i3 = this.akl.Ls;
            }
        } else {
            a(this.akw);
            c cVar4 = this.akl;
            cVar4.mExtra = endPadding;
            a(oVar, cVar4, sVar, false);
            i2 = this.akl.Ls;
            int i8 = this.akl.ajT;
            if (this.akl.ajS > 0) {
                iOi += this.akl.ajS;
            }
            b(this.akw);
            c cVar5 = this.akl;
            cVar5.mExtra = iOi;
            cVar5.ajT += this.akl.ajU;
            a(oVar, this.akl, sVar, false);
            i3 = this.akl.Ls;
            if (this.akl.ajS > 0) {
                int i9 = this.akl.ajS;
                aw(i8, i2);
                c cVar6 = this.akl;
                cVar6.mExtra = i9;
                a(oVar, cVar6, sVar, false);
                i2 = this.akl.Ls;
            }
        }
        if (getChildCount() > 0) {
            if (this.akp ^ this.akq) {
                int iA = a(i2, oVar, sVar, true);
                int i10 = i3 + iA;
                int i11 = i2 + iA;
                int iB = b(i10, oVar, sVar, false);
                i3 = i10 + iB;
                i2 = i11 + iB;
            } else {
                int iB2 = b(i3, oVar, sVar, true);
                int i12 = i3 + iB2;
                int i13 = i2 + iB2;
                int iA2 = a(i13, oVar, sVar, false);
                i3 = i12 + iA2;
                i2 = i13 + iA2;
            }
        }
        a(oVar, sVar, i3, i2);
        if (!sVar.pE()) {
            this.akm.og();
        } else {
            this.akw.reset();
        }
        this.akn = this.akq;
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void a(RecyclerView.s sVar) {
        super.a(sVar);
        this.akv = null;
        this.aks = -1;
        this.akt = Integer.MIN_VALUE;
        this.akw.reset();
    }

    private void a(RecyclerView.o oVar, RecyclerView.s sVar, int i, int i2) {
        if (!sVar.pF() || getChildCount() == 0 || sVar.pE() || !nJ()) {
            return;
        }
        List<RecyclerView.v> listPw = oVar.pw();
        int size = listPw.size();
        int iCk = ck(getChildAt(0));
        int iBU = 0;
        int iBU2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            RecyclerView.v vVar = listPw.get(i3);
            if (!vVar.isRemoved()) {
                if (((vVar.getLayoutPosition() < iCk) != this.akp ? (byte) -1 : (byte) 1) == -1) {
                    iBU += this.akm.bU(vVar.itemView);
                } else {
                    iBU2 += this.akm.bU(vVar.itemView);
                }
            }
        }
        this.akl.akH = listPw;
        if (iBU > 0) {
            ax(ck(nV()), i);
            c cVar = this.akl;
            cVar.mExtra = iBU;
            cVar.ajS = 0;
            cVar.ob();
            a(oVar, this.akl, sVar, false);
        }
        if (iBU2 > 0) {
            aw(ck(nW()), i2);
            c cVar2 = this.akl;
            cVar2.mExtra = iBU2;
            cVar2.ajS = 0;
            cVar2.ob();
            a(oVar, this.akl, sVar, false);
        }
        this.akl.akH = null;
    }

    private void a(RecyclerView.o oVar, RecyclerView.s sVar, a aVar) {
        if (a(sVar, aVar) || b(oVar, sVar, aVar)) {
            return;
        }
        aVar.nZ();
        aVar.mPosition = this.akq ? sVar.getItemCount() - 1 : 0;
    }

    private boolean b(RecyclerView.o oVar, RecyclerView.s sVar, a aVar) {
        View viewE;
        int iOi;
        if (getChildCount() == 0) {
            return false;
        }
        View focusedChild = getFocusedChild();
        if (focusedChild != null && aVar.a(focusedChild, sVar)) {
            aVar.D(focusedChild, ck(focusedChild));
            return true;
        }
        if (this.akn != this.akq) {
            return false;
        }
        if (aVar.akA) {
            viewE = d(oVar, sVar);
        } else {
            viewE = e(oVar, sVar);
        }
        if (viewE == null) {
            return false;
        }
        aVar.E(viewE, ck(viewE));
        if (!sVar.pE() && nJ()) {
            if (this.akm.bQ(viewE) >= this.akm.oj() || this.akm.bR(viewE) < this.akm.oi()) {
                if (aVar.akA) {
                    iOi = this.akm.oj();
                } else {
                    iOi = this.akm.oi();
                }
                aVar.akz = iOi;
            }
        }
        return true;
    }

    private boolean a(RecyclerView.s sVar, a aVar) {
        int i;
        int iBQ;
        if (sVar.pE() || (i = this.aks) == -1) {
            return false;
        }
        if (i < 0 || i >= sVar.getItemCount()) {
            this.aks = -1;
            this.akt = Integer.MIN_VALUE;
            return false;
        }
        aVar.mPosition = this.aks;
        SavedState savedState = this.akv;
        if (savedState != null && savedState.oc()) {
            aVar.akA = this.akv.akK;
            if (aVar.akA) {
                aVar.akz = this.akm.oj() - this.akv.akJ;
            } else {
                aVar.akz = this.akm.oi() + this.akv.akJ;
            }
            return true;
        }
        if (this.akt == Integer.MIN_VALUE) {
            View viewDS = dS(this.aks);
            if (viewDS != null) {
                if (this.akm.bU(viewDS) > this.akm.ok()) {
                    aVar.nZ();
                    return true;
                }
                if (this.akm.bQ(viewDS) - this.akm.oi() < 0) {
                    aVar.akz = this.akm.oi();
                    aVar.akA = false;
                    return true;
                }
                if (this.akm.oj() - this.akm.bR(viewDS) < 0) {
                    aVar.akz = this.akm.oj();
                    aVar.akA = true;
                    return true;
                }
                if (aVar.akA) {
                    iBQ = this.akm.bR(viewDS) + this.akm.oh();
                } else {
                    iBQ = this.akm.bQ(viewDS);
                }
                aVar.akz = iBQ;
            } else {
                if (getChildCount() > 0) {
                    aVar.akA = (this.aks < ck(getChildAt(0))) == this.akp;
                }
                aVar.nZ();
            }
            return true;
        }
        boolean z = this.akp;
        aVar.akA = z;
        if (z) {
            aVar.akz = this.akm.oj() - this.akt;
        } else {
            aVar.akz = this.akm.oi() + this.akt;
        }
        return true;
    }

    private int a(int i, RecyclerView.o oVar, RecyclerView.s sVar, boolean z) {
        int iOj;
        int iOj2 = this.akm.oj() - i;
        if (iOj2 <= 0) {
            return 0;
        }
        int i2 = -c(-iOj2, oVar, sVar);
        int i3 = i + i2;
        if (!z || (iOj = this.akm.oj() - i3) <= 0) {
            return i2;
        }
        this.akm.dW(iOj);
        return iOj + i2;
    }

    private int b(int i, RecyclerView.o oVar, RecyclerView.s sVar, boolean z) {
        int iOi;
        int iOi2 = i - this.akm.oi();
        if (iOi2 <= 0) {
            return 0;
        }
        int i2 = -c(iOi2, oVar, sVar);
        int i3 = i + i2;
        if (!z || (iOi = i3 - this.akm.oi()) <= 0) {
            return i2;
        }
        this.akm.dW(-iOi);
        return i2 - iOi;
    }

    private void a(a aVar) {
        aw(aVar.mPosition, aVar.akz);
    }

    private void aw(int i, int i2) {
        this.akl.ajS = this.akm.oj() - i2;
        this.akl.ajU = this.akp ? -1 : 1;
        c cVar = this.akl;
        cVar.ajT = i;
        cVar.sg = 1;
        cVar.Ls = i2;
        cVar.akE = Integer.MIN_VALUE;
    }

    private void b(a aVar) {
        ax(aVar.mPosition, aVar.akz);
    }

    private void ax(int i, int i2) {
        this.akl.ajS = i2 - this.akm.oi();
        c cVar = this.akl;
        cVar.ajT = i;
        cVar.ajU = this.akp ? 1 : -1;
        c cVar2 = this.akl;
        cVar2.sg = -1;
        cVar2.Ls = i2;
        cVar2.akE = Integer.MIN_VALUE;
    }

    protected boolean nw() {
        return getLayoutDirection() == 1;
    }

    void nR() {
        if (this.akl == null) {
            this.akl = nS();
        }
    }

    c nS() {
        return new c();
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void dT(int i) {
        this.aks = i;
        this.akt = Integer.MIN_VALUE;
        SavedState savedState = this.akv;
        if (savedState != null) {
            savedState.od();
        }
        requestLayout();
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public int a(int i, RecyclerView.o oVar, RecyclerView.s sVar) {
        if (this.gJ == 1) {
            return 0;
        }
        return c(i, oVar, sVar);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public int b(int i, RecyclerView.o oVar, RecyclerView.s sVar) {
        if (this.gJ == 0) {
            return 0;
        }
        return c(i, oVar, sVar);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public int d(RecyclerView.s sVar) {
        return j(sVar);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public int e(RecyclerView.s sVar) {
        return j(sVar);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public int f(RecyclerView.s sVar) {
        return k(sVar);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public int g(RecyclerView.s sVar) {
        return k(sVar);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public int h(RecyclerView.s sVar) {
        return l(sVar);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public int i(RecyclerView.s sVar) {
        return l(sVar);
    }

    private int j(RecyclerView.s sVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        nR();
        return as.a(sVar, this.akm, h(!this.akr, true), i(!this.akr, true), this, this.akr, this.akp);
    }

    private int k(RecyclerView.s sVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        nR();
        return as.a(sVar, this.akm, h(!this.akr, true), i(!this.akr, true), this, this.akr);
    }

    private int l(RecyclerView.s sVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        nR();
        return as.b(sVar, this.akm, h(!this.akr, true), i(!this.akr, true), this, this.akr);
    }

    private void a(int i, int i2, boolean z, RecyclerView.s sVar) {
        int iOi;
        this.akl.ajY = nT();
        this.akl.mExtra = c(sVar);
        c cVar = this.akl;
        cVar.sg = i;
        if (i == 1) {
            cVar.mExtra += this.akm.getEndPadding();
            View viewNW = nW();
            this.akl.ajU = this.akp ? -1 : 1;
            this.akl.ajT = ck(viewNW) + this.akl.ajU;
            this.akl.Ls = this.akm.bR(viewNW);
            iOi = this.akm.bR(viewNW) - this.akm.oj();
        } else {
            View viewNV = nV();
            this.akl.mExtra += this.akm.oi();
            this.akl.ajU = this.akp ? 1 : -1;
            this.akl.ajT = ck(viewNV) + this.akl.ajU;
            this.akl.Ls = this.akm.bQ(viewNV);
            iOi = (-this.akm.bQ(viewNV)) + this.akm.oi();
        }
        c cVar2 = this.akl;
        cVar2.ajS = i2;
        if (z) {
            cVar2.ajS -= iOi;
        }
        this.akl.akE = iOi;
    }

    boolean nT() {
        return this.akm.getMode() == 0 && this.akm.getEnd() == 0;
    }

    void a(RecyclerView.s sVar, c cVar, RecyclerView.i.a aVar) {
        int i = cVar.ajT;
        if (i < 0 || i >= sVar.getItemCount()) {
            return;
        }
        aVar.ao(i, Math.max(0, cVar.akE));
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void a(int i, RecyclerView.i.a aVar) {
        boolean z;
        int i2;
        SavedState savedState = this.akv;
        if (savedState != null && savedState.oc()) {
            z = this.akv.akK;
            i2 = this.akv.akI;
        } else {
            nQ();
            z = this.akp;
            i2 = this.aks;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.aky && i2 >= 0 && i2 < i; i4++) {
            aVar.ao(i2, 0);
            i2 += i3;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void a(int i, int i2, RecyclerView.s sVar, RecyclerView.i.a aVar) {
        if (this.gJ != 0) {
            i = i2;
        }
        if (getChildCount() == 0 || i == 0) {
            return;
        }
        nR();
        a(i > 0 ? 1 : -1, Math.abs(i), true, sVar);
        a(sVar, this.akl, aVar);
    }

    int c(int i, RecyclerView.o oVar, RecyclerView.s sVar) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        this.akl.ajR = true;
        nR();
        int i2 = i > 0 ? 1 : -1;
        int iAbs = Math.abs(i);
        a(i2, iAbs, true, sVar);
        int iA = this.akl.akE + a(oVar, this.akl, sVar, false);
        if (iA < 0) {
            return 0;
        }
        if (iAbs > iA) {
            i = i2 * iA;
        }
        this.akm.dW(-i);
        this.akl.akG = i;
        return i;
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void al(String str) {
        if (this.akv == null) {
            super.al(str);
        }
    }

    private void a(RecyclerView.o oVar, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                a(i, oVar);
                i--;
            }
        } else {
            for (int i3 = i2 - 1; i3 >= i; i3--) {
                a(i3, oVar);
            }
        }
    }

    private void a(RecyclerView.o oVar, int i) {
        if (i < 0) {
            return;
        }
        int childCount = getChildCount();
        if (!this.akp) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (this.akm.bR(childAt) > i || this.akm.bS(childAt) > i) {
                    a(oVar, 0, i2);
                    return;
                }
            }
            return;
        }
        int i3 = childCount - 1;
        for (int i4 = i3; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            if (this.akm.bR(childAt2) > i || this.akm.bS(childAt2) > i) {
                a(oVar, i3, i4);
                return;
            }
        }
    }

    private void b(RecyclerView.o oVar, int i) {
        int childCount = getChildCount();
        if (i < 0) {
            return;
        }
        int end = this.akm.getEnd() - i;
        if (this.akp) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (this.akm.bQ(childAt) < end || this.akm.bT(childAt) < end) {
                    a(oVar, 0, i2);
                    return;
                }
            }
            return;
        }
        int i3 = childCount - 1;
        for (int i4 = i3; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            if (this.akm.bQ(childAt2) < end || this.akm.bT(childAt2) < end) {
                a(oVar, i3, i4);
                return;
            }
        }
    }

    private void a(RecyclerView.o oVar, c cVar) {
        if (!cVar.ajR || cVar.ajY) {
            return;
        }
        if (cVar.sg == -1) {
            b(oVar, cVar.akE);
        } else {
            a(oVar, cVar.akE);
        }
    }

    int a(RecyclerView.o oVar, c cVar, RecyclerView.s sVar, boolean z) {
        int i = cVar.ajS;
        if (cVar.akE != Integer.MIN_VALUE) {
            if (cVar.ajS < 0) {
                cVar.akE += cVar.ajS;
            }
            a(oVar, cVar);
        }
        int i2 = cVar.ajS + cVar.mExtra;
        b bVar = this.akx;
        while (true) {
            if ((!cVar.ajY && i2 <= 0) || !cVar.b(sVar)) {
                break;
            }
            bVar.resetInternal();
            a(oVar, sVar, cVar, bVar);
            if (!bVar.Zm) {
                cVar.Ls += bVar.akC * cVar.sg;
                if (!bVar.akD || this.akl.akH != null || !sVar.pE()) {
                    cVar.ajS -= bVar.akC;
                    i2 -= bVar.akC;
                }
                if (cVar.akE != Integer.MIN_VALUE) {
                    cVar.akE += bVar.akC;
                    if (cVar.ajS < 0) {
                        cVar.akE += cVar.ajS;
                    }
                    a(oVar, cVar);
                }
                if (z && bVar.Zn) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - cVar.ajS;
    }

    void a(RecyclerView.o oVar, RecyclerView.s sVar, c cVar, b bVar) {
        int i;
        int i2;
        int i3;
        int paddingLeft;
        int iBV;
        View viewA = cVar.a(oVar);
        if (viewA == null) {
            bVar.Zm = true;
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewA.getLayoutParams();
        if (cVar.akH == null) {
            if (this.akp == (cVar.sg == -1)) {
                addView(viewA);
            } else {
                addView(viewA, 0);
            }
        } else {
            if (this.akp == (cVar.sg == -1)) {
                cj(viewA);
            } else {
                F(viewA, 0);
            }
        }
        m(viewA, 0, 0);
        bVar.akC = this.akm.bU(viewA);
        if (this.gJ == 1) {
            if (nw()) {
                iBV = getWidth() - getPaddingRight();
                paddingLeft = iBV - this.akm.bV(viewA);
            } else {
                paddingLeft = getPaddingLeft();
                iBV = this.akm.bV(viewA) + paddingLeft;
            }
            if (cVar.sg == -1) {
                int i4 = cVar.Ls;
                i2 = cVar.Ls - bVar.akC;
                i = iBV;
                i3 = i4;
            } else {
                int i5 = cVar.Ls;
                i3 = cVar.Ls + bVar.akC;
                i = iBV;
                i2 = i5;
            }
        } else {
            int paddingTop = getPaddingTop();
            int iBV2 = this.akm.bV(viewA) + paddingTop;
            if (cVar.sg == -1) {
                i2 = paddingTop;
                i = cVar.Ls;
                i3 = iBV2;
                paddingLeft = cVar.Ls - bVar.akC;
            } else {
                int i6 = cVar.Ls;
                i = cVar.Ls + bVar.akC;
                i2 = paddingTop;
                i3 = iBV2;
                paddingLeft = i6;
            }
        }
        l(viewA, paddingLeft, i2, i, i3);
        if (layoutParams.ps() || layoutParams.pt()) {
            bVar.akD = true;
        }
        bVar.Zn = viewA.hasFocusable();
    }

    @Override // android.support.v7.widget.RecyclerView.i
    boolean nU() {
        return (pl() == 1073741824 || pk() == 1073741824 || !po()) ? false : true;
    }

    int dU(int i) {
        if (i == 17) {
            return this.gJ == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.gJ == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 66) {
            return this.gJ == 0 ? 1 : Integer.MIN_VALUE;
        }
        if (i == 130) {
            return this.gJ == 1 ? 1 : Integer.MIN_VALUE;
        }
        switch (i) {
            case 1:
                return (this.gJ != 1 && nw()) ? 1 : -1;
            case 2:
                return (this.gJ != 1 && nw()) ? -1 : 1;
            default:
                return Integer.MIN_VALUE;
        }
    }

    private View nV() {
        return getChildAt(this.akp ? getChildCount() - 1 : 0);
    }

    private View nW() {
        return getChildAt(this.akp ? 0 : getChildCount() - 1);
    }

    private View h(boolean z, boolean z2) {
        if (this.akp) {
            return c(getChildCount() - 1, -1, z, z2);
        }
        return c(0, getChildCount(), z, z2);
    }

    private View i(boolean z, boolean z2) {
        if (this.akp) {
            return c(0, getChildCount(), z, z2);
        }
        return c(getChildCount() - 1, -1, z, z2);
    }

    private View d(RecyclerView.o oVar, RecyclerView.s sVar) {
        return this.akp ? f(oVar, sVar) : g(oVar, sVar);
    }

    private View e(RecyclerView.o oVar, RecyclerView.s sVar) {
        return this.akp ? g(oVar, sVar) : f(oVar, sVar);
    }

    private View f(RecyclerView.o oVar, RecyclerView.s sVar) {
        return a(oVar, sVar, 0, getChildCount(), sVar.getItemCount());
    }

    private View g(RecyclerView.o oVar, RecyclerView.s sVar) {
        return a(oVar, sVar, getChildCount() - 1, -1, sVar.getItemCount());
    }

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
            if (iCk >= 0 && iCk < i3) {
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

    private View h(RecyclerView.o oVar, RecyclerView.s sVar) {
        return this.akp ? j(oVar, sVar) : k(oVar, sVar);
    }

    private View i(RecyclerView.o oVar, RecyclerView.s sVar) {
        return this.akp ? k(oVar, sVar) : j(oVar, sVar);
    }

    private View j(RecyclerView.o oVar, RecyclerView.s sVar) {
        return ay(0, getChildCount());
    }

    private View k(RecyclerView.o oVar, RecyclerView.s sVar) {
        return ay(getChildCount() - 1, -1);
    }

    public int nX() {
        View viewC = c(0, getChildCount(), false, true);
        if (viewC == null) {
            return -1;
        }
        return ck(viewC);
    }

    public int nY() {
        View viewC = c(getChildCount() - 1, -1, false, true);
        if (viewC == null) {
            return -1;
        }
        return ck(viewC);
    }

    View c(int i, int i2, boolean z, boolean z2) {
        nR();
        int i3 = z ? 24579 : 320;
        int i4 = z2 ? 320 : 0;
        if (this.gJ == 0) {
            return this.ana.q(i, i2, i3, i4);
        }
        return this.anb.q(i, i2, i3, i4);
    }

    View ay(int i, int i2) {
        byte b2;
        int i3;
        int i4;
        nR();
        if (i2 > i) {
            b2 = 1;
        } else {
            b2 = i2 < i ? (byte) -1 : (byte) 0;
        }
        if (b2 == 0) {
            return getChildAt(i);
        }
        if (this.akm.bQ(getChildAt(i)) < this.akm.oi()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        if (this.gJ == 0) {
            return this.ana.q(i, i2, i3, i4);
        }
        return this.anb.q(i, i2, i3, i4);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public View a(View view, int i, RecyclerView.o oVar, RecyclerView.s sVar) {
        int iDU;
        View viewH;
        View viewNW;
        nQ();
        if (getChildCount() == 0 || (iDU = dU(i)) == Integer.MIN_VALUE) {
            return null;
        }
        nR();
        nR();
        a(iDU, (int) (this.akm.ok() * 0.33333334f), false, sVar);
        c cVar = this.akl;
        cVar.akE = Integer.MIN_VALUE;
        cVar.ajR = false;
        a(oVar, cVar, sVar, true);
        if (iDU == -1) {
            viewH = i(oVar, sVar);
        } else {
            viewH = h(oVar, sVar);
        }
        if (iDU == -1) {
            viewNW = nV();
        } else {
            viewNW = nW();
        }
        if (!viewNW.hasFocusable()) {
            return viewH;
        }
        if (viewH == null) {
            return null;
        }
        return viewNW;
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public boolean nJ() {
        return this.akv == null && this.akn == this.akq;
    }

    static class c {
        int Ls;
        int ajS;
        int ajT;
        int ajU;
        boolean ajY;
        int akE;
        int akG;
        int sg;
        boolean ajR = true;
        int mExtra = 0;
        boolean akF = false;
        List<RecyclerView.v> akH = null;

        c() {
        }

        boolean b(RecyclerView.s sVar) {
            int i = this.ajT;
            return i >= 0 && i < sVar.getItemCount();
        }

        View a(RecyclerView.o oVar) {
            if (this.akH != null) {
                return oa();
            }
            View viewEh = oVar.eh(this.ajT);
            this.ajT += this.ajU;
            return viewEh;
        }

        private View oa() {
            int size = this.akH.size();
            for (int i = 0; i < size; i++) {
                View view = this.akH.get(i).itemView;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                if (!layoutParams.ps() && this.ajT == layoutParams.pu()) {
                    bO(view);
                    return view;
                }
            }
            return null;
        }

        public void ob() {
            bO(null);
        }

        public void bO(View view) {
            View viewBP = bP(view);
            if (viewBP == null) {
                this.ajT = -1;
            } else {
                this.ajT = ((RecyclerView.LayoutParams) viewBP.getLayoutParams()).pu();
            }
        }

        public View bP(View view) {
            int iPu;
            int size = this.akH.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.akH.get(i2).itemView;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view3.getLayoutParams();
                if (view3 != view && !layoutParams.ps() && (iPu = (layoutParams.pu() - this.ajT) * this.ajU) >= 0 && iPu < i) {
                    if (iPu == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i = iPu;
                }
            }
            return view2;
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: android.support.v7.widget.LinearLayoutManager.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: dV, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        int akI;
        int akJ;
        boolean akK;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SavedState() {
        }

        SavedState(Parcel parcel) {
            this.akI = parcel.readInt();
            this.akJ = parcel.readInt();
            this.akK = parcel.readInt() == 1;
        }

        public SavedState(SavedState savedState) {
            this.akI = savedState.akI;
            this.akJ = savedState.akJ;
            this.akK = savedState.akK;
        }

        boolean oc() {
            return this.akI >= 0;
        }

        void od() {
            this.akI = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.akI);
            parcel.writeInt(this.akJ);
            parcel.writeInt(this.akK ? 1 : 0);
        }
    }

    static class a {
        boolean akA;
        boolean akB;
        am akm;
        int akz;
        int mPosition;

        a() {
            reset();
        }

        void reset() {
            this.mPosition = -1;
            this.akz = Integer.MIN_VALUE;
            this.akA = false;
            this.akB = false;
        }

        void nZ() {
            int iOi;
            if (this.akA) {
                iOi = this.akm.oj();
            } else {
                iOi = this.akm.oi();
            }
            this.akz = iOi;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.mPosition + ", mCoordinate=" + this.akz + ", mLayoutFromEnd=" + this.akA + ", mValid=" + this.akB + '}';
        }

        boolean a(View view, RecyclerView.s sVar) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return !layoutParams.ps() && layoutParams.pu() >= 0 && layoutParams.pu() < sVar.getItemCount();
        }

        public void D(View view, int i) {
            int iOh = this.akm.oh();
            if (iOh >= 0) {
                E(view, i);
                return;
            }
            this.mPosition = i;
            if (this.akA) {
                int iOj = (this.akm.oj() - iOh) - this.akm.bR(view);
                this.akz = this.akm.oj() - iOj;
                if (iOj > 0) {
                    int iBU = this.akz - this.akm.bU(view);
                    int iOi = this.akm.oi();
                    int iMin = iBU - (iOi + Math.min(this.akm.bQ(view) - iOi, 0));
                    if (iMin < 0) {
                        this.akz += Math.min(iOj, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iBQ = this.akm.bQ(view);
            int iOi2 = iBQ - this.akm.oi();
            this.akz = iBQ;
            if (iOi2 > 0) {
                int iOj2 = (this.akm.oj() - Math.min(0, (this.akm.oj() - iOh) - this.akm.bR(view))) - (iBQ + this.akm.bU(view));
                if (iOj2 < 0) {
                    this.akz -= Math.min(iOi2, -iOj2);
                }
            }
        }

        public void E(View view, int i) {
            if (this.akA) {
                this.akz = this.akm.bR(view) + this.akm.oh();
            } else {
                this.akz = this.akm.bQ(view);
            }
            this.mPosition = i;
        }
    }

    protected static class b {
        public boolean Zm;
        public boolean Zn;
        public int akC;
        public boolean akD;

        protected b() {
        }

        void resetInternal() {
            this.akC = 0;
            this.Zm = false;
            this.akD = false;
            this.Zn = false;
        }
    }
}
