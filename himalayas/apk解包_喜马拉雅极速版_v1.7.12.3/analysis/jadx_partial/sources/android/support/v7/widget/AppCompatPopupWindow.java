package android.support.v7.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
class AppCompatPopupWindow extends PopupWindow {
    private static final boolean agl;
    private boolean agm;

    static {
        agl = Build.VERSION.SDK_INT < 21;
    }

    public AppCompatPopupWindow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context, attributeSet, i, 0);
    }

    public AppCompatPopupWindow(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        a(context, attributeSet, i, i2);
    }

    private void a(Context context, AttributeSet attributeSet, int i, int i2) {
        be beVarA = be.a(context, attributeSet, android.support.v7.a.a.j.PopupWindow, i, i2);
        if (beVarA.hasValue(android.support.v7.a.a.j.PopupWindow_overlapAnchor)) {
            aA(beVarA.getBoolean(android.support.v7.a.a.j.PopupWindow_overlapAnchor, false));
        }
        setBackgroundDrawable(beVarA.getDrawable(android.support.v7.a.a.j.PopupWindow_android_popupBackground));
        beVarA.recycle();
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2) {
        if (agl && this.agm) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2, int i3) {
        if (agl && this.agm) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2, i3);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i, int i2, int i3, int i4) {
        super.update(view, i, (agl && this.agm) ? i2 - view.getHeight() : i2, i3, i4);
    }

    private void aA(boolean z) {
        if (agl) {
            this.agm = z;
        } else {
            android.support.v4.widget.l.a(this, z);
        }
    }
}
