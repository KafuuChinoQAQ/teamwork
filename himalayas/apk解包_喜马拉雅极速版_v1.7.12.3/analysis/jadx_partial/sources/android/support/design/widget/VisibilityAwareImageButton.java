package android.support.design.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* JADX INFO: loaded from: classes.dex */
class VisibilityAwareImageButton extends ImageButton {
    private int tG;

    public VisibilityAwareImageButton(Context context) {
        this(context, null);
    }

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.tG = getVisibility();
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        k(i, true);
    }

    final void k(int i, boolean z) {
        super.setVisibility(i);
        if (z) {
            this.tG = i;
        }
    }

    final int getUserSetVisibility() {
        return this.tG;
    }
}
