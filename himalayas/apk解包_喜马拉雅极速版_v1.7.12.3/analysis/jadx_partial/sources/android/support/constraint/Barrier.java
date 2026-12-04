package android.support.constraint;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends ConstraintHelper {
    private int cl;
    private int co;
    private android.support.constraint.a.a.b cp;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        super.setVisibility(8);
    }

    public int getType() {
        return this.cl;
    }

    public void setType(int i) {
        this.cl = i;
        this.co = i;
        if (Build.VERSION.SDK_INT < 17) {
            int i2 = this.cl;
            if (i2 == 5) {
                this.co = 0;
            } else if (i2 == 6) {
                this.co = 1;
            }
        } else {
            if (1 == getResources().getConfiguration().getLayoutDirection()) {
                int i3 = this.cl;
                if (i3 == 5) {
                    this.co = 1;
                } else if (i3 == 6) {
                    this.co = 0;
                }
            } else {
                int i4 = this.cl;
                if (i4 == 5) {
                    this.co = 0;
                } else if (i4 == 6) {
                    this.co = 1;
                }
            }
        }
        this.cp.B(this.co);
    }

    @Override // android.support.constraint.ConstraintHelper
    protected void b(AttributeSet attributeSet) {
        super.b(attributeSet);
        this.cp = new android.support.constraint.a.a.b();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.C0005b.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == b.C0005b.ConstraintLayout_Layout_barrierDirection) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == b.C0005b.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.cp.setAllowsGoneWidget(typedArrayObtainStyledAttributes.getBoolean(index, true));
                }
            }
        }
        this.cu = this.cp;
        at();
    }

    public void setAllowsGoneWidget(boolean z) {
        this.cp.setAllowsGoneWidget(z);
    }
}
