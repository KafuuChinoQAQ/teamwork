package android.support.constraint;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.support.constraint.a.a.j;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class ConstraintHelper extends View {
    protected int[] cq;
    protected int cs;
    protected Context ct;
    protected j cu;
    protected boolean cv;
    private String cw;

    public void b(ConstraintLayout constraintLayout) {
    }

    public void c(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    public ConstraintHelper(Context context) {
        super(context);
        this.cq = new int[32];
        this.cv = false;
        this.ct = context;
        b((AttributeSet) null);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.cq = new int[32];
        this.cv = false;
        this.ct = context;
        b(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.cq = new int[32];
        this.cv = false;
        this.ct = context;
        b(attributeSet);
    }

    protected void b(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.C0005b.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == b.C0005b.ConstraintLayout_Layout_constraint_referenced_ids) {
                    this.cw = typedArrayObtainStyledAttributes.getString(index);
                    setIds(this.cw);
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.cq, this.cs);
    }

    public void setReferencedIds(int[] iArr) {
        this.cs = 0;
        for (int i : iArr) {
            setTag(i, null);
        }
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        int i2 = this.cs + 1;
        int[] iArr = this.cq;
        if (i2 > iArr.length) {
            this.cq = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.cq;
        int i3 = this.cs;
        iArr2[i3] = i;
        this.cs = i3 + 1;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.cv) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void at() {
        if (this.cu == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) layoutParams).dZ = this.cu;
        }
    }

    private void Q(String str) {
        int iIntValue;
        Object objB;
        if (str == null || this.ct == null) {
            return;
        }
        String strTrim = str.trim();
        try {
            iIntValue = b.a.class.getField(strTrim).getInt(null);
        } catch (Exception unused) {
            iIntValue = 0;
        }
        if (iIntValue == 0) {
            iIntValue = this.ct.getResources().getIdentifier(strTrim, "id", this.ct.getPackageName());
        }
        if (iIntValue == 0 && isInEditMode() && (getParent() instanceof ConstraintLayout) && (objB = ((ConstraintLayout) getParent()).b(0, strTrim)) != null && (objB instanceof Integer)) {
            iIntValue = ((Integer) objB).intValue();
        }
        if (iIntValue != 0) {
            setTag(iIntValue, null);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
    }

    private void setIds(String str) {
        if (str == null) {
            return;
        }
        int i = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                Q(str.substring(i));
                return;
            } else {
                Q(str.substring(i, iIndexOf));
                i = iIndexOf + 1;
            }
        }
    }

    public void a(ConstraintLayout constraintLayout) {
        if (isInEditMode()) {
            setIds(this.cw);
        }
        j jVar = this.cu;
        if (jVar == null) {
            return;
        }
        jVar.bP();
        for (int i = 0; i < this.cs; i++) {
            View viewY = constraintLayout.y(this.cq[i]);
            if (viewY != null) {
                this.cu.f(constraintLayout.f(viewY));
            }
        }
    }
}
