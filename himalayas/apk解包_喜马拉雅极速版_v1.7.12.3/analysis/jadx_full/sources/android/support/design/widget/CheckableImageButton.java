package android.support.design.widget;

import android.R;
import android.content.Context;
import android.support.v4.view.t;
import android.support.v7.widget.AppCompatImageButton;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;

/* JADX INFO: loaded from: classes.dex */
public class CheckableImageButton extends AppCompatImageButton implements Checkable {
    private static final int[] nd = {R.attr.state_checked};
    private boolean ne;

    public CheckableImageButton(Context context) {
        this(context, null);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.support.v7.a.a.C0028a.imageButtonStyle);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        t.a(this, new android.support.v4.view.a() { // from class: android.support.design.widget.CheckableImageButton.1
            @Override // android.support.v4.view.a
            public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
            }

            @Override // android.support.v4.view.a
            public void a(View view, android.support.v4.view.a.b bVar) {
                super.a(view, bVar);
                bVar.setCheckable(true);
                bVar.setChecked(CheckableImageButton.this.isChecked());
            }
        });
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.ne != z) {
            this.ne = z;
            refreshDrawableState();
            sendAccessibilityEvent(2048);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.ne;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.ne);
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i) {
        if (this.ne) {
            return mergeDrawableStates(super.onCreateDrawableState(i + nd.length), nd);
        }
        return super.onCreateDrawableState(i);
    }
}
