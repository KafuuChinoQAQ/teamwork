package com.ximalaya.ting.android.framework.view.snackbar;

import android.annotation.TargetApi;
import android.graphics.Point;
import android.view.Display;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(17)
class c extends a.AbstractC0194a {
    c() {
    }

    @Override // com.ximalaya.ting.android.framework.view.snackbar.a.AbstractC0194a
    void a(Display display, Point point) {
        display.getSize(point);
    }

    @Override // com.ximalaya.ting.android.framework.view.snackbar.a.AbstractC0194a
    void b(Display display, Point point) {
        display.getRealSize(point);
    }
}
