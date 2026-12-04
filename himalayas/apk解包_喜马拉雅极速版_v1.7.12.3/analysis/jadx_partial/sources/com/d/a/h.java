package com.d.a;

import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class h implements ViewTreeObserver.OnPreDrawListener {
    final y aZK;
    Object aZL;
    e aZM;
    final WeakReference<ImageView> aZe;

    h(y yVar, ImageView imageView, e eVar) {
        this.aZK = yVar;
        this.aZe = new WeakReference<>(imageView);
        this.aZM = eVar;
        if (Build.VERSION.SDK_INT >= 12 && imageView.getWindowToken() == null) {
            this.aZL = a.a(imageView, this);
        } else {
            imageView.getViewTreeObserver().addOnPreDrawListener(this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        ImageView imageView = this.aZe.get();
        if (imageView == null) {
            return true;
        }
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        int width = imageView.getWidth();
        int height = imageView.getHeight();
        if (width <= 0 || height <= 0 || imageView.isLayoutRequested()) {
            return true;
        }
        viewTreeObserver.removeOnPreDrawListener(this);
        this.aZe.clear();
        this.aZK.BO().bg(width, height).a(imageView, this.aZM);
        return true;
    }

    void cancel() {
        this.aZK.BP();
        this.aZM = null;
        ImageView imageView = this.aZe.get();
        if (imageView == null) {
            return;
        }
        this.aZe.clear();
        Object obj = this.aZL;
        if (obj != null) {
            a.b(imageView, obj);
            this.aZL = null;
        } else {
            ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
        }
    }

    static class a {
        static Object a(View view, final h hVar) {
            View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.d.a.h.a.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view2) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view2) {
                    view2.removeOnAttachStateChangeListener(this);
                    view2.getViewTreeObserver().addOnPreDrawListener(hVar);
                    hVar.aZL = null;
                }
            };
            view.addOnAttachStateChangeListener(onAttachStateChangeListener);
            return onAttachStateChangeListener;
        }

        static void b(View view, Object obj) {
            view.removeOnAttachStateChangeListener((View.OnAttachStateChangeListener) obj);
        }
    }
}
