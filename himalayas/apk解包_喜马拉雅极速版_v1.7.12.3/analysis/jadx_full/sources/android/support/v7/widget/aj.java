package android.support.v7.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class aj {
    int ajS;
    int ajT;
    int ajU;
    boolean ajX;
    boolean ajY;
    int sg;
    boolean ajR = true;
    int ajV = 0;
    int ajW = 0;

    aj() {
    }

    boolean b(RecyclerView.s sVar) {
        int i = this.ajT;
        return i >= 0 && i < sVar.getItemCount();
    }

    View a(RecyclerView.o oVar) {
        View viewEh = oVar.eh(this.ajT);
        this.ajT += this.ajU;
        return viewEh;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.ajS + ", mCurrentPosition=" + this.ajT + ", mItemDirection=" + this.ajU + ", mLayoutDirection=" + this.sg + ", mStartLine=" + this.ajV + ", mEndLine=" + this.ajW + '}';
    }
}
