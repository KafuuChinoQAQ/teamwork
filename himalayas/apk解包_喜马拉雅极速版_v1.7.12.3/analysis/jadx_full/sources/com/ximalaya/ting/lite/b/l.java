package com.ximalaya.ting.lite.b;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class l implements View.OnLayoutChangeListener {
    private WeakReference<View.OnLayoutChangeListener> dFq;

    public l(View.OnLayoutChangeListener onLayoutChangeListener) {
        this.dFq = new WeakReference<>(onLayoutChangeListener);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        WeakReference<View.OnLayoutChangeListener> weakReference = this.dFq;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.dFq.get().onLayoutChange(view, i, i2, i3, i4, i5, i6, i7, i8);
    }
}
