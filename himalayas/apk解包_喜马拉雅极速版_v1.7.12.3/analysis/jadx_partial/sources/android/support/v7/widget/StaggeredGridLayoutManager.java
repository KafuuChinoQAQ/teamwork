package android.support.v7.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.i {
    b[] aqd;
    am aqe;
    am aqf;
    private int aqg;
    private final aj aqh;
    private BitSet aqi;
    private boolean aql;
    private boolean aqm;
    private SavedState aqn;
    private int aqo;
    private int[] aqr;
    private int gJ;
    private int ajG = -1;
    boolean ako = false;
    boolean akp = false;
    int aks = -1;
    int akt = Integer.MIN_VALUE;
    LazySpanLookup aqj = new LazySpanLookup();
    private int aqk = 2;
    private final Rect ou = new Rect();
    private final a aqp = new a();
    private boolean aqq = false;
    private boolean akr = true;
    private final Runnable aqs = new Runnable() { // from class: android.support.v7.widget.StaggeredGridLayoutManager.1
        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.qo();
        }
    };

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.i.b bVarB = b(context, attributeSet, i, i2);
        setOrientation(bVarB.orientation);
        dN(bVarB.spanCount);
        aD(bVarB.anm);
        this.aqh = new aj();
        qn();
    }

    public StaggeredGridLayoutManager(int i, int i2) {
        this.gJ = i2;
        dN(i);
        this.aqh = new aj();
        qn();
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public boolean nN() {
        return this.aqk != 0;
    }

    private void qn() {
        this.aqe = am.a(this, this.gJ);
        this.aqf = am.a(this, 1 - this.gJ);
    }

    boolean qo() {
        int iQw;
        int iQv;
        if (getChildCount() == 0 || this.aqk == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.akp) {
            iQw = qv();
            iQv = qw();
        } else {
            iQw = qw();
            iQv = qv();
        }
        if (iQw == 0 && qp() != null) {
            this.aqj.clear();
            pn();
            requestLayout();
            return true;
        }
        if (!this.aqq) {
            return false;
        }
        int i = this.akp ? -1 : 1;
        int i2 = iQv + 1;
        LazySpanLookup.FullSpanItem fullSpanItemB = this.aqj.b(iQw, i2, i, true);
        if (fullSpanItemB == null) {
            this.aqq = false;
            this.aqj.eE(i2);
            return false;
        }
        LazySpanLookup.FullSpanItem fullSpanItemB2 = this.aqj.b(iQw, fullSpanItemB.mPosition, i * (-1), true);
        if (fullSpanItemB2 == null) {
            this.aqj.eE(fullSpanItemB.mPosition);
        } else {
            this.aqj.eE(fullSpanItemB2.mPosition + 1);
        }
        pn();
        requestLayout();
        return true;
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void eb(int i) {
        if (i == 0) {
            qo();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, RecyclerView.o oVar) {
        super.a(recyclerView, oVar);
        removeCallbacks(this.aqs);
        for (int i = 0; i < this.ajG; i++) {
            this.aqd[i].clear();
        }
        recyclerView.requestLayout();
    }

    View qp() {
        int i;
        int i2;
        boolean z;
        int childCount = getChildCount() - 1;
        BitSet bitSet = new BitSet(this.ajG);
        bitSet.set(0, this.ajG, true);
        byte b2 = (this.gJ == 1 && nw()) ? (byte) 1 : (byte) -1;
        if (this.akp) {
            i = -1;
        } else {
            i = childCount + 1;
            childCount = 0;
        }
        int i3 = childCount < i ? 1 : -1;
        while (childCount != i) {
            View childAt = getChildAt(childCount);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (bitSet.get(layoutParams.aqw.Bq)) {
                if (a(layoutParams.aqw)) {
                    return childAt;
                }
                bitSet.clear(layoutParams.aqw.Bq);
            }
            if (!layoutParams.aqx && (i2 = childCount + i3) != i) {
                View childAt2 = getChildAt(i2);
                if (this.akp) {
                    int iBR = this.aqe.bR(childAt);
                    int iBR2 = this.aqe.bR(childAt2);
                    if (iBR < iBR2) {
                        return childAt;
                    }
                    z = iBR == iBR2;
                } else {
                    int iBQ = this.aqe.bQ(childAt);
                    int iBQ2 = this.aqe.bQ(childAt2);
                    if (iBQ > iBQ2) {
                        return childAt;
                    }
                    z = iBQ == iBQ2;
                }
                if (z) {
                    if ((layoutParams.aqw.Bq - ((LayoutParams) childAt2.getLayoutParams()).aqw.Bq < 0) != (b2 < 0)) {
                        return childAt;
                    }
                } else {
                    continue;
                }
            }
            childCount += i3;
        }
        return null;
    }

    private boolean a(b bVar) {
        if (this.akp) {
            if (bVar.qD() < this.aqe.oj()) {
                return !bVar.cH(bVar.aqH.get(bVar.aqH.size() - 1)).aqx;
            }
        } else if (bVar.qB() > this.aqe.oi()) {
            return !bVar.cH(bVar.aqH.get(0)).aqx;
        }
        return false;
    }

    public void dN(int i) {
        al(null);
        if (i != this.ajG) {
            qq();
            this.ajG = i;
            this.aqi = new BitSet(this.ajG);
            this.aqd = new b[this.ajG];
            for (int i2 = 0; i2 < this.ajG; i2++) {
                this.aqd[i2] = new b(i2);
            }
            requestLayout();
        }
    }

    public void setOrientation(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        al(null);
        if (i == this.gJ) {
            return;
        }
        this.gJ = i;
        am amVar = this.aqe;
        this.aqe = this.aqf;
        this.aqf = amVar;
        requestLayout();
    }

    public void aD(boolean z) {
        al(null);
        SavedState savedState = this.aqn;
        if (savedState != null && savedState.ako != z) {
            this.aqn.ako = z;
        }
        this.ako = z;
        requestLayout();
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void al(String str) {
        if (this.aqn == null) {
            super.al(str);
        }
    }

    public void qq() {
        this.aqj.clear();
        requestLayout();
    }

    private void nQ() {
        if (this.gJ == 1 || !nw()) {
            this.akp = this.ako;
        } else {
            this.akp = !this.ako;
        }
    }

    boolean nw() {
        return getLayoutDirection() == 1;
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void a(Rect rect, int i, int i2) {
        int iP;
        int iP2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.gJ == 1) {
            iP2 = p(i2, rect.height() + paddingTop, getMinimumHeight());
            iP = p(i, (this.aqg * this.ajG) + paddingLeft, getMinimumWidth());
        } else {
            iP = p(i, rect.width() + paddingLeft, getMinimumWidth());
            iP2 = p(i2, (this.aqg * this.ajG) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iP, iP2);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void c(RecyclerView.o oVar, RecyclerView.s sVar) {
        a(oVar, sVar, true);
    }

    /* JADX WARN: Code duplicated, block: B:89:0x0164  */
    private void a(RecyclerView.o oVar, RecyclerView.s sVar, boolean z) {
        boolean z2;
        SavedState savedState;
        a aVar = this.aqp;
        if ((this.aqn != null || this.aks != -1) && sVar.getItemCount() == 0) {
            d(oVar);
            aVar.reset();
            return;
        }
        boolean z3 = (aVar.akB && this.aks == -1 && this.aqn == null) ? false : true;
        if (z3) {
            aVar.reset();
            if (this.aqn != null) {
                a(aVar);
            } else {
                nQ();
                aVar.akA = this.akp;
            }
            a(sVar, aVar);
            aVar.akB = true;
        }
        if (this.aqn == null && this.aks == -1 && (aVar.akA != this.aql || nw() != this.aqm)) {
            this.aqj.clear();
            aVar.aqu = true;
        }
        if (getChildCount() > 0 && ((savedState = this.aqn) == null || savedState.aqD < 1)) {
            if (aVar.aqu) {
                for (int i = 0; i < this.ajG; i++) {
                    this.aqd[i].clear();
                    if (aVar.Ls != Integer.MIN_VALUE) {
                        this.aqd[i].setLine(aVar.Ls);
                    }
                }
            } else if (z3 || this.aqp.aqv == null) {
                for (int i2 = 0; i2 < this.ajG; i2++) {
                    this.aqd[i2].b(this.akp, aVar.Ls);
                }
                this.aqp.a(this.aqd);
            } else {
                for (int i3 = 0; i3 < this.ajG; i3++) {
                    b bVar = this.aqd[i3];
                    bVar.clear();
                    bVar.setLine(this.aqp.aqv[i3]);
                }
            }
        }
        b(oVar);
        this.aqh.ajR = false;
        this.aqq = false;
        er(this.aqf.ok());
        a(aVar.mPosition, sVar);
        if (aVar.akA) {
            es(-1);
            a(oVar, this.aqh, sVar);
            es(1);
            this.aqh.ajT = aVar.mPosition + this.aqh.ajU;
            a(oVar, this.aqh, sVar);
        } else {
            es(1);
            a(oVar, this.aqh, sVar);
            es(-1);
            this.aqh.ajT = aVar.mPosition + this.aqh.ajU;
            a(oVar, this.aqh, sVar);
        }
        qr();
        if (getChildCount() > 0) {
            if (this.akp) {
                b(oVar, sVar, true);
                c(oVar, sVar, false);
            } else {
                c(oVar, sVar, true);
                b(oVar, sVar, false);
            }
        }
        if (z && !sVar.pE()) {
            if (this.aqk != 0 && getChildCount() > 0 && (this.aqq || qp() != null)) {
                removeCallbacks(this.aqs);
                z2 = qo();
            }
        }
        if (sVar.pE()) {
            this.aqp.reset();
        }
        this.aql = aVar.akA;
        this.aqm = nw();
        if (z2) {
            this.aqp.reset();
            a(oVar, sVar, false);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void a(RecyclerView.s sVar) {
        super.a(sVar);
        this.aks = -1;
        this.akt = Integer.MIN_VALUE;
        this.aqn = null;
        this.aqp.reset();
    }

    private void qr() {
        if (this.aqf.getMode() == 1073741824) {
            return;
        }
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            float fBU = this.aqf.bU(childAt);
            if (fBU >= fMax) {
                if (((LayoutParams) childAt.getLayoutParams()).qx()) {
                    fBU = (fBU * 1.0f) / this.ajG;
                }
                fMax = Math.max(fMax, fBU);
            }
        }
        int i2 = this.aqg;
        int iRound = Math.round(fMax * this.ajG);
        if (this.aqf.getMode() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.aqf.ok());
        }
        er(iRound);
        if (this.aqg == i2) {
            return;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = getChildAt(i3);
            LayoutParams layoutParams = (LayoutParams) childAt2.getLayoutParams();
            if (!layoutParams.aqx) {
                if (nw() && this.gJ == 1) {
                    childAt2.offsetLeftAndRight(((-((this.ajG - 1) - layoutParams.aqw.Bq)) * this.aqg) - ((-((this.ajG - 1) - layoutParams.aqw.Bq)) * i2));
                } else {
                    int i4 = layoutParams.aqw.Bq * this.aqg;
                    int i5 = layoutParams.aqw.Bq * i2;
                    if (this.gJ == 1) {
                        childAt2.offsetLeftAndRight(i4 - i5);
                    } else {
                        childAt2.offsetTopAndBottom(i4 - i5);
                    }
                }
            }
        }
    }

    private void a(a aVar) {
        if (this.aqn.aqD > 0) {
            if (this.aqn.aqD == this.ajG) {
                for (int i = 0; i < this.ajG; i++) {
                    this.aqd[i].clear();
                    int iOi = this.aqn.aqE[i];
                    if (iOi != Integer.MIN_VALUE) {
                        if (this.aqn.akK) {
                            iOi += this.aqe.oj();
                        } else {
                            iOi += this.aqe.oi();
                        }
                    }
                    this.aqd[i].setLine(iOi);
                }
            } else {
                this.aqn.qy();
                SavedState savedState = this.aqn;
                savedState.akI = savedState.aqC;
            }
        }
        this.aqm = this.aqn.aqm;
        aD(this.aqn.ako);
        nQ();
        if (this.aqn.akI != -1) {
            this.aks = this.aqn.akI;
            aVar.akA = this.aqn.akK;
        } else {
            aVar.akA = this.akp;
        }
        if (this.aqn.aqF > 1) {
            this.aqj.mData = this.aqn.aqG;
            this.aqj.aqy = this.aqn.aqy;
        }
    }

    void a(RecyclerView.s sVar, a aVar) {
        if (c(sVar, aVar) || b(sVar, aVar)) {
            return;
        }
        aVar.nZ();
        aVar.mPosition = 0;
    }

    private boolean b(RecyclerView.s sVar, a aVar) {
        int iEB;
        if (this.aql) {
            iEB = eC(sVar.getItemCount());
        } else {
            iEB = eB(sVar.getItemCount());
        }
        aVar.mPosition = iEB;
        aVar.Ls = Integer.MIN_VALUE;
        return true;
    }

    boolean c(RecyclerView.s sVar, a aVar) {
        int i;
        int iOi;
        if (sVar.pE() || (i = this.aks) == -1) {
            return false;
        }
        if (i < 0 || i >= sVar.getItemCount()) {
            this.aks = -1;
            this.akt = Integer.MIN_VALUE;
            return false;
        }
        SavedState savedState = this.aqn;
        if (savedState == null || savedState.akI == -1 || this.aqn.aqD < 1) {
            View viewDS = dS(this.aks);
            if (viewDS != null) {
                aVar.mPosition = this.akp ? qv() : qw();
                if (this.akt != Integer.MIN_VALUE) {
                    if (aVar.akA) {
                        aVar.Ls = (this.aqe.oj() - this.akt) - this.aqe.bR(viewDS);
                    } else {
                        aVar.Ls = (this.aqe.oi() + this.akt) - this.aqe.bQ(viewDS);
                    }
                    return true;
                }
                if (this.aqe.bU(viewDS) > this.aqe.ok()) {
                    if (aVar.akA) {
                        iOi = this.aqe.oj();
                    } else {
                        iOi = this.aqe.oi();
                    }
                    aVar.Ls = iOi;
                    return true;
                }
                int iBQ = this.aqe.bQ(viewDS) - this.aqe.oi();
                if (iBQ < 0) {
                    aVar.Ls = -iBQ;
                    return true;
                }
                int iOj = this.aqe.oj() - this.aqe.bR(viewDS);
                if (iOj < 0) {
                    aVar.Ls = iOj;
                    return true;
                }
                aVar.Ls = Integer.MIN_VALUE;
            } else {
                aVar.mPosition = this.aks;
                int i2 = this.akt;
                if (i2 == Integer.MIN_VALUE) {
                    aVar.akA = eA(aVar.mPosition) == 1;
                    aVar.nZ();
                } else {
                    aVar.eD(i2);
                }
                aVar.aqu = true;
            }
        } else {
            aVar.Ls = Integer.MIN_VALUE;
            aVar.mPosition = this.aks;
        }
        return true;
    }

    void er(int i) {
        this.aqg = i / this.ajG;
        this.aqo = View.MeasureSpec.makeMeasureSpec(i, this.aqf.getMode());
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public boolean nJ() {
        return this.aqn == null;
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public int d(RecyclerView.s sVar) {
        return j(sVar);
    }

    private int j(RecyclerView.s sVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return as.a(sVar, this.aqe, aM(!this.akr), aN(!this.akr), this, this.akr, this.akp);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public int e(RecyclerView.s sVar) {
        return j(sVar);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public int f(RecyclerView.s sVar) {
        return k(sVar);
    }

    private int k(RecyclerView.s sVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return as.a(sVar, this.aqe, aM(!this.akr), aN(!this.akr), this, this.akr);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public int g(RecyclerView.s sVar) {
        return k(sVar);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public int h(RecyclerView.s sVar) {
        return l(sVar);
    }

    private int l(RecyclerView.s sVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return as.b(sVar, this.aqe, aM(!this.akr), aN(!this.akr), this, this.akr);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public int i(RecyclerView.s sVar) {
        return l(sVar);
    }

    private void a(View view, LayoutParams layoutParams, boolean z) {
        if (layoutParams.aqx) {
            if (this.gJ == 1) {
                a(view, this.aqo, a(getHeight(), pl(), getPaddingTop() + getPaddingBottom(), layoutParams.height, true), z);
                return;
            } else {
                a(view, a(getWidth(), pk(), getPaddingLeft() + getPaddingRight(), layoutParams.width, true), this.aqo, z);
                return;
            }
        }
        if (this.gJ == 1) {
            a(view, a(this.aqg, pk(), 0, layoutParams.width, false), a(getHeight(), pl(), getPaddingTop() + getPaddingBottom(), layoutParams.height, true), z);
        } else {
            a(view, a(getWidth(), pk(), getPaddingLeft() + getPaddingRight(), layoutParams.width, true), a(this.aqg, pl(), 0, layoutParams.height, false), z);
        }
    }

    private void a(View view, int i, int i2, boolean z) {
        boolean zB;
        i(view, this.ou);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int iS = s(i, layoutParams.leftMargin + this.ou.left, layoutParams.rightMargin + this.ou.right);
        int iS2 = s(i2, layoutParams.topMargin + this.ou.top, layoutParams.bottomMargin + this.ou.bottom);
        if (z) {
            zB = a(view, iS, iS2, layoutParams);
        } else {
            zB = b(view, iS, iS2, layoutParams);
        }
        if (zB) {
            view.measure(iS, iS2);
        }
    }

    private int s(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.aqn = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public Parcelable onSaveInstanceState() {
        int iEO;
        SavedState savedState = this.aqn;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        savedState2.ako = this.ako;
        savedState2.akK = this.aql;
        savedState2.aqm = this.aqm;
        LazySpanLookup lazySpanLookup = this.aqj;
        if (lazySpanLookup != null && lazySpanLookup.mData != null) {
            savedState2.aqG = this.aqj.mData;
            savedState2.aqF = savedState2.aqG.length;
            savedState2.aqy = this.aqj.aqy;
        } else {
            savedState2.aqF = 0;
        }
        if (getChildCount() > 0) {
            savedState2.akI = this.aql ? qv() : qw();
            savedState2.aqC = qs();
            int i = this.ajG;
            savedState2.aqD = i;
            savedState2.aqE = new int[i];
            for (int i2 = 0; i2 < this.ajG; i2++) {
                if (this.aql) {
                    iEO = this.aqd[i2].eP(Integer.MIN_VALUE);
                    if (iEO != Integer.MIN_VALUE) {
                        iEO -= this.aqe.oj();
                    }
                } else {
                    iEO = this.aqd[i2].eO(Integer.MIN_VALUE);
                    if (iEO != Integer.MIN_VALUE) {
                        iEO -= this.aqe.oi();
                    }
                }
                savedState2.aqE[i2] = iEO;
            }
        } else {
            savedState2.akI = -1;
            savedState2.aqC = -1;
            savedState2.aqD = 0;
        }
        return savedState2;
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void a(RecyclerView.o oVar, RecyclerView.s sVar, View view, android.support.v4.view.a.b bVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.b(view, bVar);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        if (this.gJ == 0) {
            bVar.aw(android.support.v4.view.a.b.c.a(layoutParams2.nK(), layoutParams2.aqx ? this.ajG : 1, -1, -1, layoutParams2.aqx, false));
        } else {
            bVar.aw(android.support.v4.view.a.b.c.a(-1, -1, layoutParams2.nK(), layoutParams2.aqx ? this.ajG : 1, layoutParams2.aqx, false));
        }
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View viewAM = aM(false);
            View viewAN = aN(false);
            if (viewAM == null || viewAN == null) {
                return;
            }
            int iCk = ck(viewAM);
            int iCk2 = ck(viewAN);
            if (iCk < iCk2) {
                accessibilityEvent.setFromIndex(iCk);
                accessibilityEvent.setToIndex(iCk2);
            } else {
                accessibilityEvent.setFromIndex(iCk2);
                accessibilityEvent.setToIndex(iCk);
            }
        }
    }

    int qs() {
        View viewAN = this.akp ? aN(true) : aM(true);
        if (viewAN == null) {
            return -1;
        }
        return ck(viewAN);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public int a(RecyclerView.o oVar, RecyclerView.s sVar) {
        if (this.gJ == 0) {
            return this.ajG;
        }
        return super.a(oVar, sVar);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public int b(RecyclerView.o oVar, RecyclerView.s sVar) {
        if (this.gJ == 1) {
            return this.ajG;
        }
        return super.b(oVar, sVar);
    }

    View aM(boolean z) {
        int iOi = this.aqe.oi();
        int iOj = this.aqe.oj();
        int childCount = getChildCount();
        View view = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int iBQ = this.aqe.bQ(childAt);
            if (this.aqe.bR(childAt) > iOi && iBQ < iOj) {
                if (iBQ >= iOi || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    View aN(boolean z) {
        int iOi = this.aqe.oi();
        int iOj = this.aqe.oj();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int iBQ = this.aqe.bQ(childAt);
            int iBR = this.aqe.bR(childAt);
            if (iBR > iOi && iBQ < iOj) {
                if (iBR <= iOj || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    private void b(RecyclerView.o oVar, RecyclerView.s sVar, boolean z) {
        int iOj;
        int iEx = ex(Integer.MIN_VALUE);
        if (iEx != Integer.MIN_VALUE && (iOj = this.aqe.oj() - iEx) > 0) {
            int i = iOj - (-c(-iOj, oVar, sVar));
            if (!z || i <= 0) {
                return;
            }
            this.aqe.dW(i);
        }
    }

    private void c(RecyclerView.o oVar, RecyclerView.s sVar, boolean z) {
        int iOi;
        int iEw = ew(Integer.MAX_VALUE);
        if (iEw != Integer.MAX_VALUE && (iOi = iEw - this.aqe.oi()) > 0) {
            int iC = iOi - c(iOi, oVar, sVar);
            if (!z || iC <= 0) {
                return;
            }
            this.aqe.dW(-iC);
        }
    }

    private void a(int i, RecyclerView.s sVar) {
        int iOk;
        int iOk2;
        int iPG;
        aj ajVar = this.aqh;
        boolean z = false;
        ajVar.ajS = 0;
        ajVar.ajT = i;
        if (!pj() || (iPG = sVar.pG()) == -1) {
            iOk = 0;
            iOk2 = 0;
        } else {
            if (this.akp == (iPG < i)) {
                iOk = this.aqe.ok();
                iOk2 = 0;
            } else {
                iOk2 = this.aqe.ok();
                iOk = 0;
            }
        }
        if (getClipToPadding()) {
            this.aqh.ajV = this.aqe.oi() - iOk2;
            this.aqh.ajW = this.aqe.oj() + iOk;
        } else {
            this.aqh.ajW = this.aqe.getEnd() + iOk;
            this.aqh.ajV = -iOk2;
        }
        aj ajVar2 = this.aqh;
        ajVar2.ajX = false;
        ajVar2.ajR = true;
        if (this.aqe.getMode() == 0 && this.aqe.getEnd() == 0) {
            z = true;
        }
        ajVar2.ajY = z;
    }

    private void es(int i) {
        aj ajVar = this.aqh;
        ajVar.sg = i;
        ajVar.ajU = this.akp != (i == -1) ? -1 : 1;
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void ea(int i) {
        super.ea(i);
        for (int i2 = 0; i2 < this.ajG; i2++) {
            this.aqd[i2].eQ(i);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void dZ(int i) {
        super.dZ(i);
        for (int i2 = 0; i2 < this.ajG; i2++) {
            this.aqd[i2].eQ(i);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void c(RecyclerView recyclerView, int i, int i2) {
        t(i, i2, 2);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void b(RecyclerView recyclerView, int i, int i2) {
        t(i, i2, 1);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void d(RecyclerView recyclerView) {
        this.aqj.clear();
        requestLayout();
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, int i, int i2, int i3) {
        t(i, i2, 8);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, int i, int i2, Object obj) {
        t(i, i2, 4);
    }

    private void t(int i, int i2, int i3) {
        int i4;
        int i5;
        int iQv = this.akp ? qv() : qw();
        if (i3 != 8) {
            i4 = i + i2;
            i5 = i;
        } else if (i < i2) {
            i4 = i2 + 1;
            i5 = i;
        } else {
            i4 = i + 1;
            i5 = i2;
        }
        this.aqj.eF(i5);
        if (i3 != 8) {
            switch (i3) {
                case 1:
                    this.aqj.aV(i, i2);
                    break;
                case 2:
                    this.aqj.aT(i, i2);
                    break;
            }
        } else {
            this.aqj.aT(i, 1);
            this.aqj.aV(i2, 1);
        }
        if (i4 <= iQv) {
            return;
        }
        if (i5 <= (this.akp ? qw() : qv())) {
            requestLayout();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v6 */
    private int a(RecyclerView.o oVar, aj ajVar, RecyclerView.s sVar) {
        int i;
        int iOi;
        int i2;
        int iEx;
        b bVar;
        int iBU;
        int i3;
        int iBU2;
        int iBU3;
        boolean z;
        ?? r9 = 0;
        this.aqi.set(0, this.ajG, true);
        if (this.aqh.ajY) {
            i = ajVar.sg == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else if (ajVar.sg == 1) {
            i = ajVar.ajW + ajVar.ajS;
        } else {
            i = ajVar.ajV - ajVar.ajS;
        }
        aS(ajVar.sg, i);
        if (this.akp) {
            iOi = this.aqe.oj();
        } else {
            iOi = this.aqe.oi();
        }
        boolean z2 = false;
        while (true) {
            if (!ajVar.b(sVar)) {
                i2 = 0;
                break;
            }
            if (!this.aqh.ajY && this.aqi.isEmpty()) {
                i2 = 0;
                break;
            }
            View viewA = ajVar.a(oVar);
            LayoutParams layoutParams = (LayoutParams) viewA.getLayoutParams();
            int iPu = layoutParams.pu();
            int iEG = this.aqj.eG(iPu);
            boolean z3 = iEG == -1;
            if (z3) {
                b bVarA = layoutParams.aqx ? this.aqd[r9] : a(ajVar);
                this.aqj.a(iPu, bVarA);
                bVar = bVarA;
            } else {
                bVar = this.aqd[iEG];
            }
            layoutParams.aqw = bVar;
            if (ajVar.sg == 1) {
                addView(viewA);
            } else {
                addView(viewA, r9);
            }
            a(viewA, layoutParams, (boolean) r9);
            if (ajVar.sg == 1) {
                int iEx2 = layoutParams.aqx ? ex(iOi) : bVar.eP(iOi);
                int iBU4 = this.aqe.bU(viewA) + iEx2;
                if (z3 && layoutParams.aqx) {
                    LazySpanLookup.FullSpanItem fullSpanItemEt = et(iEx2);
                    fullSpanItemEt.aqz = -1;
                    fullSpanItemEt.mPosition = iPu;
                    this.aqj.a(fullSpanItemEt);
                }
                i3 = iBU4;
                iBU = iEx2;
            } else {
                int iEw = layoutParams.aqx ? ew(iOi) : bVar.eO(iOi);
                iBU = iEw - this.aqe.bU(viewA);
                if (z3 && layoutParams.aqx) {
                    LazySpanLookup.FullSpanItem fullSpanItemEu = eu(iEw);
                    fullSpanItemEu.aqz = 1;
                    fullSpanItemEu.mPosition = iPu;
                    this.aqj.a(fullSpanItemEu);
                }
                i3 = iEw;
            }
            if (layoutParams.aqx && ajVar.ajU == -1) {
                if (z3) {
                    this.aqq = true;
                } else {
                    if (ajVar.sg == 1) {
                        z = !qt();
                    } else {
                        z = !qu();
                    }
                    if (z) {
                        LazySpanLookup.FullSpanItem fullSpanItemEK = this.aqj.eK(iPu);
                        if (fullSpanItemEK != null) {
                            fullSpanItemEK.aqB = true;
                        }
                        this.aqq = true;
                    }
                }
            }
            a(viewA, layoutParams, ajVar);
            if (nw() && this.gJ == 1) {
                int iOj = layoutParams.aqx ? this.aqf.oj() : this.aqf.oj() - (((this.ajG - 1) - bVar.Bq) * this.aqg);
                iBU3 = iOj;
                iBU2 = iOj - this.aqf.bU(viewA);
            } else {
                int iOi2 = layoutParams.aqx ? this.aqf.oi() : (bVar.Bq * this.aqg) + this.aqf.oi();
                iBU2 = iOi2;
                iBU3 = this.aqf.bU(viewA) + iOi2;
            }
            if (this.gJ == 1) {
                l(viewA, iBU2, iBU, iBU3, i3);
            } else {
                l(viewA, iBU, iBU2, i3, iBU3);
            }
            if (layoutParams.aqx) {
                aS(this.aqh.sg, i);
            } else {
                a(bVar, this.aqh.sg, i);
            }
            a(oVar, this.aqh);
            if (this.aqh.ajX && viewA.hasFocusable()) {
                if (layoutParams.aqx) {
                    this.aqi.clear();
                } else {
                    this.aqi.set(bVar.Bq, false);
                }
            }
            z2 = true;
            r9 = 0;
        }
        if (!z2) {
            a(oVar, this.aqh);
        }
        if (this.aqh.sg == -1) {
            iEx = this.aqe.oi() - ew(this.aqe.oi());
        } else {
            iEx = ex(this.aqe.oj()) - this.aqe.oj();
        }
        return iEx > 0 ? Math.min(ajVar.ajS, iEx) : i2;
    }

    private LazySpanLookup.FullSpanItem et(int i) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.aqA = new int[this.ajG];
        for (int i2 = 0; i2 < this.ajG; i2++) {
            fullSpanItem.aqA[i2] = i - this.aqd[i2].eP(i);
        }
        return fullSpanItem;
    }

    private LazySpanLookup.FullSpanItem eu(int i) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.aqA = new int[this.ajG];
        for (int i2 = 0; i2 < this.ajG; i2++) {
            fullSpanItem.aqA[i2] = this.aqd[i2].eO(i) - i;
        }
        return fullSpanItem;
    }

    private void a(View view, LayoutParams layoutParams, aj ajVar) {
        if (ajVar.sg == 1) {
            if (layoutParams.aqx) {
                cD(view);
                return;
            } else {
                layoutParams.aqw.cG(view);
                return;
            }
        }
        if (layoutParams.aqx) {
            cE(view);
        } else {
            layoutParams.aqw.cF(view);
        }
    }

    private void a(RecyclerView.o oVar, aj ajVar) {
        int iMin;
        int iMin2;
        if (!ajVar.ajR || ajVar.ajY) {
            return;
        }
        if (ajVar.ajS == 0) {
            if (ajVar.sg == -1) {
                d(oVar, ajVar.ajW);
                return;
            } else {
                c(oVar, ajVar.ajV);
                return;
            }
        }
        if (ajVar.sg == -1) {
            int iEv = ajVar.ajV - ev(ajVar.ajV);
            if (iEv < 0) {
                iMin2 = ajVar.ajW;
            } else {
                iMin2 = ajVar.ajW - Math.min(iEv, ajVar.ajS);
            }
            d(oVar, iMin2);
            return;
        }
        int iEy = ey(ajVar.ajW) - ajVar.ajW;
        if (iEy < 0) {
            iMin = ajVar.ajV;
        } else {
            iMin = Math.min(iEy, ajVar.ajS) + ajVar.ajV;
        }
        c(oVar, iMin);
    }

    private void cD(View view) {
        for (int i = this.ajG - 1; i >= 0; i--) {
            this.aqd[i].cG(view);
        }
    }

    private void cE(View view) {
        for (int i = this.ajG - 1; i >= 0; i--) {
            this.aqd[i].cF(view);
        }
    }

    private void aS(int i, int i2) {
        for (int i3 = 0; i3 < this.ajG; i3++) {
            if (!this.aqd[i3].aqH.isEmpty()) {
                a(this.aqd[i3], i, i2);
            }
        }
    }

    private void a(b bVar, int i, int i2) {
        int iQH = bVar.qH();
        if (i == -1) {
            if (bVar.qB() + iQH <= i2) {
                this.aqi.set(bVar.Bq, false);
            }
        } else if (bVar.qD() - iQH >= i2) {
            this.aqi.set(bVar.Bq, false);
        }
    }

    private int ev(int i) {
        int iEO = this.aqd[0].eO(i);
        for (int i2 = 1; i2 < this.ajG; i2++) {
            int iEO2 = this.aqd[i2].eO(i);
            if (iEO2 > iEO) {
                iEO = iEO2;
            }
        }
        return iEO;
    }

    private int ew(int i) {
        int iEO = this.aqd[0].eO(i);
        for (int i2 = 1; i2 < this.ajG; i2++) {
            int iEO2 = this.aqd[i2].eO(i);
            if (iEO2 < iEO) {
                iEO = iEO2;
            }
        }
        return iEO;
    }

    boolean qt() {
        int iEP = this.aqd[0].eP(Integer.MIN_VALUE);
        for (int i = 1; i < this.ajG; i++) {
            if (this.aqd[i].eP(Integer.MIN_VALUE) != iEP) {
                return false;
            }
        }
        return true;
    }

    boolean qu() {
        int iEO = this.aqd[0].eO(Integer.MIN_VALUE);
        for (int i = 1; i < this.ajG; i++) {
            if (this.aqd[i].eO(Integer.MIN_VALUE) != iEO) {
                return false;
            }
        }
        return true;
    }

    private int ex(int i) {
        int iEP = this.aqd[0].eP(i);
        for (int i2 = 1; i2 < this.ajG; i2++) {
            int iEP2 = this.aqd[i2].eP(i);
            if (iEP2 > iEP) {
                iEP = iEP2;
            }
        }
        return iEP;
    }

    private int ey(int i) {
        int iEP = this.aqd[0].eP(i);
        for (int i2 = 1; i2 < this.ajG; i2++) {
            int iEP2 = this.aqd[i2].eP(i);
            if (iEP2 < iEP) {
                iEP = iEP2;
            }
        }
        return iEP;
    }

    private void c(RecyclerView.o oVar, int i) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.aqe.bR(childAt) > i || this.aqe.bS(childAt) > i) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.aqx) {
                for (int i2 = 0; i2 < this.ajG; i2++) {
                    if (this.aqd[i2].aqH.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.ajG; i3++) {
                    this.aqd[i3].qG();
                }
            } else if (layoutParams.aqw.aqH.size() == 1) {
                return;
            } else {
                layoutParams.aqw.qG();
            }
            a(childAt, oVar);
        }
    }

    private void d(RecyclerView.o oVar, int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.aqe.bQ(childAt) < i || this.aqe.bT(childAt) < i) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.aqx) {
                for (int i2 = 0; i2 < this.ajG; i2++) {
                    if (this.aqd[i2].aqH.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.ajG; i3++) {
                    this.aqd[i3].qF();
                }
            } else if (layoutParams.aqw.aqH.size() == 1) {
                return;
            } else {
                layoutParams.aqw.qF();
            }
            a(childAt, oVar);
        }
    }

    private boolean ez(int i) {
        if (this.gJ == 0) {
            return (i == -1) != this.akp;
        }
        return ((i == -1) == this.akp) == nw();
    }

    private b a(aj ajVar) {
        int i;
        int i2;
        int i3 = -1;
        if (ez(ajVar.sg)) {
            i = this.ajG - 1;
            i2 = -1;
        } else {
            i = 0;
            i3 = this.ajG;
            i2 = 1;
        }
        b bVar = null;
        if (ajVar.sg == 1) {
            int i4 = Integer.MAX_VALUE;
            int iOi = this.aqe.oi();
            while (i != i3) {
                b bVar2 = this.aqd[i];
                int iEP = bVar2.eP(iOi);
                if (iEP < i4) {
                    bVar = bVar2;
                    i4 = iEP;
                }
                i += i2;
            }
            return bVar;
        }
        int i5 = Integer.MIN_VALUE;
        int iOj = this.aqe.oj();
        while (i != i3) {
            b bVar3 = this.aqd[i];
            int iEO = bVar3.eO(iOj);
            if (iEO > i5) {
                bVar = bVar3;
                i5 = iEO;
            }
            i += i2;
        }
        return bVar;
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public boolean nP() {
        return this.gJ == 1;
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public boolean nO() {
        return this.gJ == 0;
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public int a(int i, RecyclerView.o oVar, RecyclerView.s sVar) {
        return c(i, oVar, sVar);
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public int b(int i, RecyclerView.o oVar, RecyclerView.s sVar) {
        return c(i, oVar, sVar);
    }

    private int eA(int i) {
        if (getChildCount() == 0) {
            return this.akp ? 1 : -1;
        }
        return (i < qw()) != this.akp ? -1 : 1;
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void dT(int i) {
        SavedState savedState = this.aqn;
        if (savedState != null && savedState.akI != i) {
            this.aqn.qz();
        }
        this.aks = i;
        this.akt = Integer.MIN_VALUE;
        requestLayout();
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void a(int i, int i2, RecyclerView.s sVar, RecyclerView.i.a aVar) {
        int iEP;
        if (this.gJ != 0) {
            i = i2;
        }
        if (getChildCount() == 0 || i == 0) {
            return;
        }
        b(i, sVar);
        int[] iArr = this.aqr;
        if (iArr == null || iArr.length < this.ajG) {
            this.aqr = new int[this.ajG];
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.ajG; i4++) {
            if (this.aqh.ajU == -1) {
                iEP = this.aqh.ajV - this.aqd[i4].eO(this.aqh.ajV);
            } else {
                iEP = this.aqd[i4].eP(this.aqh.ajW) - this.aqh.ajW;
            }
            if (iEP >= 0) {
                this.aqr[i3] = iEP;
                i3++;
            }
        }
        Arrays.sort(this.aqr, 0, i3);
        for (int i5 = 0; i5 < i3 && this.aqh.b(sVar); i5++) {
            aVar.ao(this.aqh.ajT, this.aqr[i5]);
            this.aqh.ajT += this.aqh.ajU;
        }
    }

    void b(int i, RecyclerView.s sVar) {
        int iQw;
        int i2;
        if (i > 0) {
            iQw = qv();
            i2 = 1;
        } else {
            iQw = qw();
            i2 = -1;
        }
        this.aqh.ajR = true;
        a(iQw, sVar);
        es(i2);
        aj ajVar = this.aqh;
        ajVar.ajT = iQw + ajVar.ajU;
        this.aqh.ajS = Math.abs(i);
    }

    int c(int i, RecyclerView.o oVar, RecyclerView.s sVar) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        b(i, sVar);
        int iA = a(oVar, this.aqh, sVar);
        if (this.aqh.ajS >= iA) {
            i = i < 0 ? -iA : iA;
        }
        this.aqe.dW(-i);
        this.aql = this.akp;
        aj ajVar = this.aqh;
        ajVar.ajS = 0;
        a(oVar, ajVar);
        return i;
    }

    int qv() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return ck(getChildAt(childCount - 1));
    }

    int qw() {
        if (getChildCount() == 0) {
            return 0;
        }
        return ck(getChildAt(0));
    }

    private int eB(int i) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            int iCk = ck(getChildAt(i2));
            if (iCk >= 0 && iCk < i) {
                return iCk;
            }
        }
        return 0;
    }

    private int eC(int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            int iCk = ck(getChildAt(childCount));
            if (iCk >= 0 && iCk < i) {
                return iCk;
            }
        }
        return 0;
    }

    @Override // android.support.v7.widget.RecyclerView.i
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

    @Override // android.support.v7.widget.RecyclerView.i
    public View a(View view, int i, RecyclerView.o oVar, RecyclerView.s sVar) {
        View viewBY;
        int iQw;
        int iQJ;
        int iQJ2;
        int iQJ3;
        View viewAX;
        if (getChildCount() == 0 || (viewBY = bY(view)) == null) {
            return null;
        }
        nQ();
        int iDU = dU(i);
        if (iDU == Integer.MIN_VALUE) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) viewBY.getLayoutParams();
        boolean z = layoutParams.aqx;
        b bVar = layoutParams.aqw;
        if (iDU == 1) {
            iQw = qv();
        } else {
            iQw = qw();
        }
        a(iQw, sVar);
        es(iDU);
        aj ajVar = this.aqh;
        ajVar.ajT = ajVar.ajU + iQw;
        this.aqh.ajS = (int) (this.aqe.ok() * 0.33333334f);
        aj ajVar2 = this.aqh;
        ajVar2.ajX = true;
        ajVar2.ajR = false;
        a(oVar, ajVar2, sVar);
        this.aql = this.akp;
        if (!z && (viewAX = bVar.aX(iQw, iDU)) != null && viewAX != viewBY) {
            return viewAX;
        }
        if (ez(iDU)) {
            for (int i2 = this.ajG - 1; i2 >= 0; i2--) {
                View viewAX2 = this.aqd[i2].aX(iQw, iDU);
                if (viewAX2 != null && viewAX2 != viewBY) {
                    return viewAX2;
                }
            }
        } else {
            for (int i3 = 0; i3 < this.ajG; i3++) {
                View viewAX3 = this.aqd[i3].aX(iQw, iDU);
                if (viewAX3 != null && viewAX3 != viewBY) {
                    return viewAX3;
                }
            }
        }
        boolean z2 = (this.ako ^ true) == (iDU == -1);
        if (!z) {
            if (z2) {
                iQJ3 = bVar.qI();
            } else {
                iQJ3 = bVar.qJ();
            }
            View viewDS = dS(iQJ3);
            if (viewDS != null && viewDS != viewBY) {
                return viewDS;
            }
        }
        if (ez(iDU)) {
            for (int i4 = this.ajG - 1; i4 >= 0; i4--) {
                if (i4 != bVar.Bq) {
                    if (z2) {
                        iQJ2 = this.aqd[i4].qI();
                    } else {
                        iQJ2 = this.aqd[i4].qJ();
                    }
                    View viewDS2 = dS(iQJ2);
                    if (viewDS2 != null && viewDS2 != viewBY) {
                        return viewDS2;
                    }
                }
            }
        } else {
            for (int i5 = 0; i5 < this.ajG; i5++) {
                if (z2) {
                    iQJ = this.aqd[i5].qI();
                } else {
                    iQJ = this.aqd[i5].qJ();
                }
                View viewDS3 = dS(iQJ);
                if (viewDS3 != null && viewDS3 != viewBY) {
                    return viewDS3;
                }
            }
        }
        return null;
    }

    private int dU(int i) {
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

    public static class LayoutParams extends RecyclerView.LayoutParams {
        b aqw;
        boolean aqx;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public boolean qx() {
            return this.aqx;
        }

        public final int nK() {
            b bVar = this.aqw;
            if (bVar == null) {
                return -1;
            }
            return bVar.Bq;
        }
    }

    class b {
        final int Bq;
        ArrayList<View> aqH = new ArrayList<>();
        int aqI = Integer.MIN_VALUE;
        int aqJ = Integer.MIN_VALUE;
        int aqK = 0;

        b(int i) {
            this.Bq = i;
        }

        int eO(int i) {
            int i2 = this.aqI;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.aqH.size() == 0) {
                return i;
            }
            qA();
            return this.aqI;
        }

        void qA() {
            LazySpanLookup.FullSpanItem fullSpanItemEK;
            View view = this.aqH.get(0);
            LayoutParams layoutParamsCH = cH(view);
            this.aqI = StaggeredGridLayoutManager.this.aqe.bQ(view);
            if (layoutParamsCH.aqx && (fullSpanItemEK = StaggeredGridLayoutManager.this.aqj.eK(layoutParamsCH.pu())) != null && fullSpanItemEK.aqz == -1) {
                this.aqI -= fullSpanItemEK.eL(this.Bq);
            }
        }

        int qB() {
            int i = this.aqI;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            qA();
            return this.aqI;
        }

        int eP(int i) {
            int i2 = this.aqJ;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.aqH.size() == 0) {
                return i;
            }
            qC();
            return this.aqJ;
        }

        void qC() {
            LazySpanLookup.FullSpanItem fullSpanItemEK;
            ArrayList<View> arrayList = this.aqH;
            View view = arrayList.get(arrayList.size() - 1);
            LayoutParams layoutParamsCH = cH(view);
            this.aqJ = StaggeredGridLayoutManager.this.aqe.bR(view);
            if (layoutParamsCH.aqx && (fullSpanItemEK = StaggeredGridLayoutManager.this.aqj.eK(layoutParamsCH.pu())) != null && fullSpanItemEK.aqz == 1) {
                this.aqJ += fullSpanItemEK.eL(this.Bq);
            }
        }

        int qD() {
            int i = this.aqJ;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            qC();
            return this.aqJ;
        }

        void cF(View view) {
            LayoutParams layoutParamsCH = cH(view);
            layoutParamsCH.aqw = this;
            this.aqH.add(0, view);
            this.aqI = Integer.MIN_VALUE;
            if (this.aqH.size() == 1) {
                this.aqJ = Integer.MIN_VALUE;
            }
            if (layoutParamsCH.ps() || layoutParamsCH.pt()) {
                this.aqK += StaggeredGridLayoutManager.this.aqe.bU(view);
            }
        }

        void cG(View view) {
            LayoutParams layoutParamsCH = cH(view);
            layoutParamsCH.aqw = this;
            this.aqH.add(view);
            this.aqJ = Integer.MIN_VALUE;
            if (this.aqH.size() == 1) {
                this.aqI = Integer.MIN_VALUE;
            }
            if (layoutParamsCH.ps() || layoutParamsCH.pt()) {
                this.aqK += StaggeredGridLayoutManager.this.aqe.bU(view);
            }
        }

        void b(boolean z, int i) {
            int iEO;
            if (z) {
                iEO = eP(Integer.MIN_VALUE);
            } else {
                iEO = eO(Integer.MIN_VALUE);
            }
            clear();
            if (iEO == Integer.MIN_VALUE) {
                return;
            }
            if (!z || iEO >= StaggeredGridLayoutManager.this.aqe.oj()) {
                if (z || iEO <= StaggeredGridLayoutManager.this.aqe.oi()) {
                    if (i != Integer.MIN_VALUE) {
                        iEO += i;
                    }
                    this.aqJ = iEO;
                    this.aqI = iEO;
                }
            }
        }

        void clear() {
            this.aqH.clear();
            qE();
            this.aqK = 0;
        }

        void qE() {
            this.aqI = Integer.MIN_VALUE;
            this.aqJ = Integer.MIN_VALUE;
        }

        void setLine(int i) {
            this.aqI = i;
            this.aqJ = i;
        }

        void qF() {
            int size = this.aqH.size();
            View viewRemove = this.aqH.remove(size - 1);
            LayoutParams layoutParamsCH = cH(viewRemove);
            layoutParamsCH.aqw = null;
            if (layoutParamsCH.ps() || layoutParamsCH.pt()) {
                this.aqK -= StaggeredGridLayoutManager.this.aqe.bU(viewRemove);
            }
            if (size == 1) {
                this.aqI = Integer.MIN_VALUE;
            }
            this.aqJ = Integer.MIN_VALUE;
        }

        void qG() {
            View viewRemove = this.aqH.remove(0);
            LayoutParams layoutParamsCH = cH(viewRemove);
            layoutParamsCH.aqw = null;
            if (this.aqH.size() == 0) {
                this.aqJ = Integer.MIN_VALUE;
            }
            if (layoutParamsCH.ps() || layoutParamsCH.pt()) {
                this.aqK -= StaggeredGridLayoutManager.this.aqe.bU(viewRemove);
            }
            this.aqI = Integer.MIN_VALUE;
        }

        public int qH() {
            return this.aqK;
        }

        LayoutParams cH(View view) {
            return (LayoutParams) view.getLayoutParams();
        }

        void eQ(int i) {
            int i2 = this.aqI;
            if (i2 != Integer.MIN_VALUE) {
                this.aqI = i2 + i;
            }
            int i3 = this.aqJ;
            if (i3 != Integer.MIN_VALUE) {
                this.aqJ = i3 + i;
            }
        }

        public int qI() {
            if (StaggeredGridLayoutManager.this.ako) {
                return e(this.aqH.size() - 1, -1, true);
            }
            return e(0, this.aqH.size(), true);
        }

        public int qJ() {
            if (StaggeredGridLayoutManager.this.ako) {
                return e(0, this.aqH.size(), true);
            }
            return e(this.aqH.size() - 1, -1, true);
        }

        int a(int i, int i2, boolean z, boolean z2, boolean z3) {
            int iOi = StaggeredGridLayoutManager.this.aqe.oi();
            int iOj = StaggeredGridLayoutManager.this.aqe.oj();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.aqH.get(i);
                int iBQ = StaggeredGridLayoutManager.this.aqe.bQ(view);
                int iBR = StaggeredGridLayoutManager.this.aqe.bR(view);
                boolean z4 = false;
                boolean z5 = !z3 ? iBQ >= iOj : iBQ > iOj;
                if (!z3 ? iBR > iOi : iBR >= iOi) {
                    z4 = true;
                }
                if (z5 && z4) {
                    if (z && z2) {
                        if (iBQ >= iOi && iBR <= iOj) {
                            return StaggeredGridLayoutManager.this.ck(view);
                        }
                    } else {
                        if (z2) {
                            return StaggeredGridLayoutManager.this.ck(view);
                        }
                        if (iBQ < iOi || iBR > iOj) {
                            return StaggeredGridLayoutManager.this.ck(view);
                        }
                    }
                }
                i += i3;
            }
            return -1;
        }

        int e(int i, int i2, boolean z) {
            return a(i, i2, false, false, z);
        }

        public View aX(int i, int i2) {
            View view = null;
            if (i2 == -1) {
                int size = this.aqH.size();
                int i3 = 0;
                while (i3 < size) {
                    View view2 = this.aqH.get(i3);
                    if ((StaggeredGridLayoutManager.this.ako && StaggeredGridLayoutManager.this.ck(view2) <= i) || ((!StaggeredGridLayoutManager.this.ako && StaggeredGridLayoutManager.this.ck(view2) >= i) || !view2.hasFocusable())) {
                        break;
                    }
                    i3++;
                    view = view2;
                }
            } else {
                int size2 = this.aqH.size() - 1;
                while (size2 >= 0) {
                    View view3 = this.aqH.get(size2);
                    if ((StaggeredGridLayoutManager.this.ako && StaggeredGridLayoutManager.this.ck(view3) >= i) || ((!StaggeredGridLayoutManager.this.ako && StaggeredGridLayoutManager.this.ck(view3) <= i) || !view3.hasFocusable())) {
                        break;
                    }
                    size2--;
                    view = view3;
                }
            }
            return view;
        }
    }

    static class LazySpanLookup {
        List<FullSpanItem> aqy;
        int[] mData;

        LazySpanLookup() {
        }

        int eE(int i) {
            List<FullSpanItem> list = this.aqy;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.aqy.get(size).mPosition >= i) {
                        this.aqy.remove(size);
                    }
                }
            }
            return eF(i);
        }

        int eF(int i) {
            int[] iArr = this.mData;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            int iEJ = eJ(i);
            if (iEJ == -1) {
                int[] iArr2 = this.mData;
                Arrays.fill(iArr2, i, iArr2.length, -1);
                return this.mData.length;
            }
            int i2 = iEJ + 1;
            Arrays.fill(this.mData, i, i2, -1);
            return i2;
        }

        int eG(int i) {
            int[] iArr = this.mData;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            return iArr[i];
        }

        void a(int i, b bVar) {
            eI(i);
            this.mData[i] = bVar.Bq;
        }

        int eH(int i) {
            int length = this.mData.length;
            while (length <= i) {
                length *= 2;
            }
            return length;
        }

        void eI(int i) {
            int[] iArr = this.mData;
            if (iArr == null) {
                this.mData = new int[Math.max(i, 10) + 1];
                Arrays.fill(this.mData, -1);
            } else if (i >= iArr.length) {
                this.mData = new int[eH(i)];
                System.arraycopy(iArr, 0, this.mData, 0, iArr.length);
                int[] iArr2 = this.mData;
                Arrays.fill(iArr2, iArr.length, iArr2.length, -1);
            }
        }

        void clear() {
            int[] iArr = this.mData;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.aqy = null;
        }

        void aT(int i, int i2) {
            int[] iArr = this.mData;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            eI(i3);
            int[] iArr2 = this.mData;
            System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
            int[] iArr3 = this.mData;
            Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
            aU(i, i2);
        }

        private void aU(int i, int i2) {
            List<FullSpanItem> list = this.aqy;
            if (list == null) {
                return;
            }
            int i3 = i + i2;
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.aqy.get(size);
                if (fullSpanItem.mPosition >= i) {
                    if (fullSpanItem.mPosition < i3) {
                        this.aqy.remove(size);
                    } else {
                        fullSpanItem.mPosition -= i2;
                    }
                }
            }
        }

        void aV(int i, int i2) {
            int[] iArr = this.mData;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            eI(i3);
            int[] iArr2 = this.mData;
            System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
            Arrays.fill(this.mData, i, i3, -1);
            aW(i, i2);
        }

        private void aW(int i, int i2) {
            List<FullSpanItem> list = this.aqy;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.aqy.get(size);
                if (fullSpanItem.mPosition >= i) {
                    fullSpanItem.mPosition += i2;
                }
            }
        }

        private int eJ(int i) {
            if (this.aqy == null) {
                return -1;
            }
            FullSpanItem fullSpanItemEK = eK(i);
            if (fullSpanItemEK != null) {
                this.aqy.remove(fullSpanItemEK);
            }
            int size = this.aqy.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                }
                if (this.aqy.get(i2).mPosition >= i) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return -1;
            }
            FullSpanItem fullSpanItem = this.aqy.get(i2);
            this.aqy.remove(i2);
            return fullSpanItem.mPosition;
        }

        public void a(FullSpanItem fullSpanItem) {
            if (this.aqy == null) {
                this.aqy = new ArrayList();
            }
            int size = this.aqy.size();
            for (int i = 0; i < size; i++) {
                FullSpanItem fullSpanItem2 = this.aqy.get(i);
                if (fullSpanItem2.mPosition == fullSpanItem.mPosition) {
                    this.aqy.remove(i);
                }
                if (fullSpanItem2.mPosition >= fullSpanItem.mPosition) {
                    this.aqy.add(i, fullSpanItem);
                    return;
                }
            }
            this.aqy.add(fullSpanItem);
        }

        public FullSpanItem eK(int i) {
            List<FullSpanItem> list = this.aqy;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.aqy.get(size);
                if (fullSpanItem.mPosition == i) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        public FullSpanItem b(int i, int i2, int i3, boolean z) {
            List<FullSpanItem> list = this.aqy;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                FullSpanItem fullSpanItem = this.aqy.get(i4);
                if (fullSpanItem.mPosition >= i2) {
                    return null;
                }
                if (fullSpanItem.mPosition >= i && (i3 == 0 || fullSpanItem.aqz == i3 || (z && fullSpanItem.aqB))) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new Parcelable.Creator<FullSpanItem>() { // from class: android.support.v7.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem.1
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
                public FullSpanItem createFromParcel(Parcel parcel) {
                    return new FullSpanItem(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: eM, reason: merged with bridge method [inline-methods] */
                public FullSpanItem[] newArray(int i) {
                    return new FullSpanItem[i];
                }
            };
            int[] aqA;
            boolean aqB;
            int aqz;
            int mPosition;

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            FullSpanItem(Parcel parcel) {
                this.mPosition = parcel.readInt();
                this.aqz = parcel.readInt();
                this.aqB = parcel.readInt() == 1;
                int i = parcel.readInt();
                if (i > 0) {
                    this.aqA = new int[i];
                    parcel.readIntArray(this.aqA);
                }
            }

            FullSpanItem() {
            }

            int eL(int i) {
                int[] iArr = this.aqA;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i];
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.mPosition);
                parcel.writeInt(this.aqz);
                parcel.writeInt(this.aqB ? 1 : 0);
                int[] iArr = this.aqA;
                if (iArr != null && iArr.length > 0) {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.aqA);
                } else {
                    parcel.writeInt(0);
                }
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.mPosition + ", mGapDir=" + this.aqz + ", mHasUnwantedGapAfter=" + this.aqB + ", mGapPerSpan=" + Arrays.toString(this.aqA) + '}';
            }
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: android.support.v7.widget.StaggeredGridLayoutManager.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eN, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        int akI;
        boolean akK;
        boolean ako;
        int aqC;
        int aqD;
        int[] aqE;
        int aqF;
        int[] aqG;
        boolean aqm;
        List<LazySpanLookup.FullSpanItem> aqy;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SavedState() {
        }

        SavedState(Parcel parcel) {
            this.akI = parcel.readInt();
            this.aqC = parcel.readInt();
            this.aqD = parcel.readInt();
            int i = this.aqD;
            if (i > 0) {
                this.aqE = new int[i];
                parcel.readIntArray(this.aqE);
            }
            this.aqF = parcel.readInt();
            int i2 = this.aqF;
            if (i2 > 0) {
                this.aqG = new int[i2];
                parcel.readIntArray(this.aqG);
            }
            this.ako = parcel.readInt() == 1;
            this.akK = parcel.readInt() == 1;
            this.aqm = parcel.readInt() == 1;
            this.aqy = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.aqD = savedState.aqD;
            this.akI = savedState.akI;
            this.aqC = savedState.aqC;
            this.aqE = savedState.aqE;
            this.aqF = savedState.aqF;
            this.aqG = savedState.aqG;
            this.ako = savedState.ako;
            this.akK = savedState.akK;
            this.aqm = savedState.aqm;
            this.aqy = savedState.aqy;
        }

        void qy() {
            this.aqE = null;
            this.aqD = 0;
            this.aqF = 0;
            this.aqG = null;
            this.aqy = null;
        }

        void qz() {
            this.aqE = null;
            this.aqD = 0;
            this.akI = -1;
            this.aqC = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.akI);
            parcel.writeInt(this.aqC);
            parcel.writeInt(this.aqD);
            if (this.aqD > 0) {
                parcel.writeIntArray(this.aqE);
            }
            parcel.writeInt(this.aqF);
            if (this.aqF > 0) {
                parcel.writeIntArray(this.aqG);
            }
            parcel.writeInt(this.ako ? 1 : 0);
            parcel.writeInt(this.akK ? 1 : 0);
            parcel.writeInt(this.aqm ? 1 : 0);
            parcel.writeList(this.aqy);
        }
    }

    class a {
        int Ls;
        boolean akA;
        boolean akB;
        boolean aqu;
        int[] aqv;
        int mPosition;

        a() {
            reset();
        }

        void reset() {
            this.mPosition = -1;
            this.Ls = Integer.MIN_VALUE;
            this.akA = false;
            this.aqu = false;
            this.akB = false;
            int[] iArr = this.aqv;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void a(b[] bVarArr) {
            int length = bVarArr.length;
            int[] iArr = this.aqv;
            if (iArr == null || iArr.length < length) {
                this.aqv = new int[StaggeredGridLayoutManager.this.aqd.length];
            }
            for (int i = 0; i < length; i++) {
                this.aqv[i] = bVarArr[i].eO(Integer.MIN_VALUE);
            }
        }

        void nZ() {
            this.Ls = this.akA ? StaggeredGridLayoutManager.this.aqe.oj() : StaggeredGridLayoutManager.this.aqe.oi();
        }

        void eD(int i) {
            if (this.akA) {
                this.Ls = StaggeredGridLayoutManager.this.aqe.oj() - i;
            } else {
                this.Ls = StaggeredGridLayoutManager.this.aqe.oi() + i;
            }
        }
    }
}
