package com.ximalaya.ting.android.framework.c;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class d implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {
    h btb;
    j btc;
    WeakReference<ImageView> btd;

    d(h hVar, ImageView imageView, j jVar) {
        this.btb = hVar;
        this.btc = jVar;
        if (imageView != null) {
            this.btd = new WeakReference<>(imageView);
            imageView.addOnAttachStateChangeListener(this);
            if (imageView.getWindowToken() != null) {
                onViewAttachedToWindow(imageView);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        WeakReference<ImageView> weakReference = this.btd;
        ImageView imageView = weakReference != null ? weakReference.get() : null;
        if (imageView == null) {
            return true;
        }
        imageView.removeOnAttachStateChangeListener(this);
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        WeakReference<ImageView> weakReference2 = this.btd;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        viewTreeObserver.removeOnPreDrawListener(this);
        this.btb.a(imageView, this.btc);
        return true;
    }

    public void cancel() {
        WeakReference<ImageView> weakReference = this.btd;
        ImageView imageView = weakReference != null ? weakReference.get() : null;
        if (imageView == null) {
            return;
        }
        WeakReference<ImageView> weakReference2 = this.btd;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        imageView.removeOnAttachStateChangeListener(this);
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        cancel();
    }
}
