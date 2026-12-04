package android.support.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* JADX INFO: loaded from: classes.dex */
class al implements am {
    private final ViewGroupOverlay Ab;

    al(ViewGroup viewGroup) {
        this.Ab = viewGroup.getOverlay();
    }

    @Override // android.support.transition.at
    public void add(Drawable drawable) {
        this.Ab.add(drawable);
    }

    @Override // android.support.transition.at
    public void remove(Drawable drawable) {
        this.Ab.remove(drawable);
    }

    @Override // android.support.transition.am
    public void add(View view) {
        this.Ab.add(view);
    }

    @Override // android.support.transition.am
    public void remove(View view) {
        this.Ab.remove(view);
    }
}
