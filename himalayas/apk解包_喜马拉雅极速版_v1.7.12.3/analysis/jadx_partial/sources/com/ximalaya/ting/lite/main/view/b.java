package com.ximalaya.ting.lite.main.view;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class b extends RecyclerView.h {
    private int dES;
    private int gT;

    public b(int i, int i2) {
        this.dES = i / 2;
        this.gT = i2;
    }

    @Override // android.support.v7.widget.RecyclerView.h
    public void a(Rect rect, View view, RecyclerView recyclerView, RecyclerView.s sVar) {
        super.a(rect, view, recyclerView, sVar);
        int iCb = recyclerView.cb(view);
        int i = this.dES;
        rect.left = i;
        rect.right = i;
        if (iCb == 0) {
            rect.left = this.gT;
        } else if (iCb == recyclerView.getAdapter().getItemCount() - 1) {
            rect.right = this.gT;
        }
    }
}
