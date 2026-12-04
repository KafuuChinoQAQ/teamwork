package android.support.design.widget;

import android.graphics.Outline;

/* JADX INFO: loaded from: classes.dex */
class f extends e {
    f() {
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        copyBounds(this.nh);
        outline.setOval(this.nh);
    }
}
