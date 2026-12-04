package android.support.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* JADX INFO: loaded from: classes.dex */
class as implements at {
    private final ViewOverlay Ar;

    as(View view) {
        this.Ar = view.getOverlay();
    }

    @Override // android.support.transition.at
    public void add(Drawable drawable) {
        this.Ar.add(drawable);
    }

    @Override // android.support.transition.at
    public void remove(Drawable drawable) {
        this.Ar.remove(drawable);
    }
}
