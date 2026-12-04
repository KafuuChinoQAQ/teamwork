package com.cmcm.cmgame.utils;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class f extends RecyclerView.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2617b;
    private int c;

    public f(int i, int i2, int i3) {
        this.f2616a = i;
        this.c = i2;
        this.f2617b = i3;
    }

    @Override // android.support.v7.widget.RecyclerView.h
    public void a(Rect rect, View view, RecyclerView recyclerView, RecyclerView.s sVar) {
        int iCb = recyclerView.cb(view);
        if (a(iCb)) {
            rect.top = this.f2616a;
        }
        int measuredWidth = (recyclerView.getMeasuredWidth() / this.f2617b) - this.c;
        if (measuredWidth > 0 && !b(iCb)) {
            if (c(iCb)) {
                rect.left = measuredWidth;
                rect.right = -measuredWidth;
            } else {
                rect.left = measuredWidth / 2;
                rect.right = (-measuredWidth) / 2;
            }
        }
    }

    private boolean a(int i) {
        return i >= this.f2617b;
    }

    private boolean b(int i) {
        return i % this.f2617b == 0;
    }

    private boolean c(int i) {
        return b(i + 1);
    }
}
