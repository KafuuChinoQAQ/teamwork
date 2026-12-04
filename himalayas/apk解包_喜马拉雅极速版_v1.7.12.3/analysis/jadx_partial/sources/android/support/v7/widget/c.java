package android.support.v7.widget;

import android.graphics.Outline;

/* JADX INFO: loaded from: classes.dex */
class c extends b {
    public c(ActionBarContainer actionBarContainer) {
        super(actionBarContainer);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.ada.adi) {
            if (this.ada.adh != null) {
                this.ada.adh.getOutline(outline);
            }
        } else if (this.ada.aby != null) {
            this.ada.aby.getOutline(outline);
        }
    }
}
