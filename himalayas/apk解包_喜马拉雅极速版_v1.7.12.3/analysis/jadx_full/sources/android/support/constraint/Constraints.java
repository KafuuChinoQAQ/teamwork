package android.support.constraint;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class Constraints extends ViewGroup {
    a eI;

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(attributeSet);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        b(attributeSet);
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public static class LayoutParams extends ConstraintLayout.LayoutParams {
        public float alpha;
        public boolean ej;
        public float ek;
        public float el;
        public float em;
        public float en;
        public float eo;
        public float ep;
        public float eq;
        public float er;
        public float es;
        public float et;
        public float eu;

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.alpha = 1.0f;
            this.ej = false;
            this.ek = 0.0f;
            this.el = 0.0f;
            this.em = 0.0f;
            this.en = 0.0f;
            this.eo = 1.0f;
            this.ep = 1.0f;
            this.eq = 0.0f;
            this.er = 0.0f;
            this.es = 0.0f;
            this.et = 0.0f;
            this.eu = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.alpha = 1.0f;
            this.ej = false;
            this.ek = 0.0f;
            this.el = 0.0f;
            this.em = 0.0f;
            this.en = 0.0f;
            this.eo = 1.0f;
            this.ep = 1.0f;
            this.eq = 0.0f;
            this.er = 0.0f;
            this.es = 0.0f;
            this.et = 0.0f;
            this.eu = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.C0005b.ConstraintSet);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == b.C0005b.ConstraintSet_android_alpha) {
                    this.alpha = typedArrayObtainStyledAttributes.getFloat(index, this.alpha);
                } else if (index == b.C0005b.ConstraintSet_android_elevation) {
                    this.ek = typedArrayObtainStyledAttributes.getFloat(index, this.ek);
                    this.ej = true;
                } else if (index == b.C0005b.ConstraintSet_android_rotationX) {
                    this.em = typedArrayObtainStyledAttributes.getFloat(index, this.em);
                } else if (index == b.C0005b.ConstraintSet_android_rotationY) {
                    this.en = typedArrayObtainStyledAttributes.getFloat(index, this.en);
                } else if (index == b.C0005b.ConstraintSet_android_rotation) {
                    this.el = typedArrayObtainStyledAttributes.getFloat(index, this.el);
                } else if (index == b.C0005b.ConstraintSet_android_scaleX) {
                    this.eo = typedArrayObtainStyledAttributes.getFloat(index, this.eo);
                } else if (index == b.C0005b.ConstraintSet_android_scaleY) {
                    this.ep = typedArrayObtainStyledAttributes.getFloat(index, this.ep);
                } else if (index == b.C0005b.ConstraintSet_android_transformPivotX) {
                    this.eq = typedArrayObtainStyledAttributes.getFloat(index, this.eq);
                } else if (index == b.C0005b.ConstraintSet_android_transformPivotY) {
                    this.er = typedArrayObtainStyledAttributes.getFloat(index, this.er);
                } else if (index == b.C0005b.ConstraintSet_android_translationX) {
                    this.es = typedArrayObtainStyledAttributes.getFloat(index, this.es);
                } else if (index == b.C0005b.ConstraintSet_android_translationY) {
                    this.et = typedArrayObtainStyledAttributes.getFloat(index, this.et);
                } else if (index == b.C0005b.ConstraintSet_android_translationZ) {
                    this.es = typedArrayObtainStyledAttributes.getFloat(index, this.eu);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: az, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    private void b(AttributeSet attributeSet) {
        Log.v("Constraints", " ################# init");
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.LayoutParams(layoutParams);
    }

    public a getConstraintSet() {
        if (this.eI == null) {
            this.eI = new a();
        }
        this.eI.a(this);
        return this.eI;
    }
}
