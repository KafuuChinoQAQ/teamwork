package android.support.v4.app;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
class aa implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {
    private ViewTreeObserver Gt;
    private final Runnable Gu;
    private final View mV;

    private aa(View view, Runnable runnable) {
        this.mV = view;
        this.Gt = view.getViewTreeObserver();
        this.Gu = runnable;
    }

    public static aa a(View view, Runnable runnable) {
        aa aaVar = new aa(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(aaVar);
        view.addOnAttachStateChangeListener(aaVar);
        return aaVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        gq();
        this.Gu.run();
        return true;
    }

    public void gq() {
        if (this.Gt.isAlive()) {
            this.Gt.removeOnPreDrawListener(this);
        } else {
            this.mV.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.mV.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.Gt = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        gq();
    }
}
