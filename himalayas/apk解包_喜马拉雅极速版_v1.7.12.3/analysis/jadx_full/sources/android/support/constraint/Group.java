package android.support.constraint;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class Group extends ConstraintHelper {
    public Group(Context context) {
        super(context);
    }

    public Group(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Group(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.support.constraint.ConstraintHelper
    protected void b(AttributeSet attributeSet) {
        super.b(attributeSet);
        this.cv = false;
    }

    @Override // android.support.constraint.ConstraintHelper
    public void a(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = Build.VERSION.SDK_INT >= 21 ? getElevation() : 0.0f;
        for (int i = 0; i < this.cs; i++) {
            View viewY = constraintLayout.y(this.cq[i]);
            if (viewY != null) {
                viewY.setVisibility(visibility);
                if (elevation > 0.0f && Build.VERSION.SDK_INT >= 21) {
                    viewY.setElevation(elevation);
                }
            }
        }
    }

    @Override // android.support.constraint.ConstraintHelper
    public void b(ConstraintLayout constraintLayout) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.dZ.setWidth(0);
        layoutParams.dZ.setHeight(0);
    }
}
