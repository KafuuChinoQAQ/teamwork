package com.ximalaya.ting.android.framework.view.snackbar;

import android.graphics.Point;
import android.view.Display;

/* JADX INFO: loaded from: classes2.dex */
class d extends a.AbstractC0194a {
    d() {
    }

    @Override // com.ximalaya.ting.android.framework.view.snackbar.a.AbstractC0194a
    void a(Display display, Point point) {
        point.x = display.getWidth();
        point.y = display.getHeight();
    }

    @Override // com.ximalaya.ting.android.framework.view.snackbar.a.AbstractC0194a
    void b(Display display, Point point) {
        point.x = display.getWidth();
        point.y = display.getHeight();
    }
}
