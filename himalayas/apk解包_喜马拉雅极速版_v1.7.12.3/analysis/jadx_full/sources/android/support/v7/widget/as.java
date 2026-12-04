package android.support.v7.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class as {
    static int a(RecyclerView.s sVar, am amVar, View view, View view2, RecyclerView.i iVar, boolean z, boolean z2) {
        int iMax;
        if (iVar.getChildCount() == 0 || sVar.getItemCount() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMin = Math.min(iVar.ck(view), iVar.ck(view2));
        int iMax2 = Math.max(iVar.ck(view), iVar.ck(view2));
        if (z2) {
            iMax = Math.max(0, (sVar.getItemCount() - iMax2) - 1);
        } else {
            iMax = Math.max(0, iMin);
        }
        if (!z) {
            return iMax;
        }
        return Math.round((iMax * (Math.abs(amVar.bR(view2) - amVar.bQ(view)) / (Math.abs(iVar.ck(view) - iVar.ck(view2)) + 1))) + (amVar.oi() - amVar.bQ(view)));
    }

    static int a(RecyclerView.s sVar, am amVar, View view, View view2, RecyclerView.i iVar, boolean z) {
        if (iVar.getChildCount() == 0 || sVar.getItemCount() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(iVar.ck(view) - iVar.ck(view2)) + 1;
        }
        return Math.min(amVar.ok(), amVar.bR(view2) - amVar.bQ(view));
    }

    static int b(RecyclerView.s sVar, am amVar, View view, View view2, RecyclerView.i iVar, boolean z) {
        if (iVar.getChildCount() == 0 || sVar.getItemCount() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return sVar.getItemCount();
        }
        return (int) (((amVar.bR(view2) - amVar.bQ(view)) / (Math.abs(iVar.ck(view) - iVar.ck(view2)) + 1)) * sVar.getItemCount());
    }
}
