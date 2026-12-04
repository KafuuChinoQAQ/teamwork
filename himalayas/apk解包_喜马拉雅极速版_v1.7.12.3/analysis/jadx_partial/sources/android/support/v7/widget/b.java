package android.support.v7.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
class b extends Drawable {
    final ActionBarContainer ada;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public b(ActionBarContainer actionBarContainer) {
        this.ada = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.ada.adi) {
            if (this.ada.adh != null) {
                this.ada.adh.draw(canvas);
            }
        } else {
            if (this.ada.aby != null) {
                this.ada.aby.draw(canvas);
            }
            if (this.ada.adg == null || !this.ada.adj) {
                return;
            }
            this.ada.adg.draw(canvas);
        }
    }
}
