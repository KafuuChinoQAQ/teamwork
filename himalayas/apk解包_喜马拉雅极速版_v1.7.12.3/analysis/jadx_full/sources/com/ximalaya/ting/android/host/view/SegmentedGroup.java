package com.ximalaya.ting.android.host.view;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;

/* JADX INFO: loaded from: classes2.dex */
public class SegmentedGroup extends RadioGroup {
    private int csa;
    private int csb;
    private int csc;
    private a csd;
    private Float cse;

    public SegmentedGroup(Context context) {
        super(context);
        this.csc = -1;
        this.csb = android.support.v4.content.a.m(getContext(), com.ximalaya.ting.android.host.a.b.host_radio_button_selected_color);
        this.csa = (int) getResources().getDimension(com.ximalaya.ting.android.host.a.c.host_radio_button_stroke_border);
        this.cse = Float.valueOf(getResources().getDimension(com.ximalaya.ting.android.host.a.c.host_radio_button_conner_radius));
        this.csd = new a(this.cse.floatValue());
    }

    private void m(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, com.ximalaya.ting.android.host.a.j.SegmentedGroup, 0, 0);
        try {
            this.csa = (int) typedArrayObtainStyledAttributes.getDimension(com.ximalaya.ting.android.host.a.j.SegmentedGroup_sc_border_width, getResources().getDimension(com.ximalaya.ting.android.host.a.c.host_radio_button_stroke_border));
            this.cse = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(com.ximalaya.ting.android.host.a.j.SegmentedGroup_sc_corner_radius, getResources().getDimension(com.ximalaya.ting.android.host.a.c.host_radio_button_conner_radius)));
            this.csb = typedArrayObtainStyledAttributes.getColor(com.ximalaya.ting.android.host.a.j.SegmentedGroup_sc_tint_color, android.support.v4.content.a.m(getContext(), com.ximalaya.ting.android.host.a.b.host_radio_button_selected_color));
            this.csc = typedArrayObtainStyledAttributes.getColor(com.ximalaya.ting.android.host.a.j.SegmentedGroup_sc_checked_text_color, android.support.v4.content.a.m(getContext(), R.color.white));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public SegmentedGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.csc = -1;
        this.csb = android.support.v4.content.a.m(getContext(), com.ximalaya.ting.android.host.a.b.host_radio_button_selected_color);
        this.csa = (int) getResources().getDimension(com.ximalaya.ting.android.host.a.c.host_radio_button_stroke_border);
        this.cse = Float.valueOf(getResources().getDimension(com.ximalaya.ting.android.host.a.c.host_radio_button_conner_radius));
        m(attributeSet);
        this.csd = new a(this.cse.floatValue());
    }

    @Override // android.widget.RadioGroup, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        agz();
    }

    public void setTintColor(int i) {
        this.csb = i;
        agz();
    }

    public void setTintColor(int i, int i2) {
        this.csb = i;
        this.csc = i2;
        agz();
    }

    public void agz() {
        int childCount = super.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            dm(childAt);
            if (i == childCount - 1) {
                return;
            }
            RadioGroup.LayoutParams layoutParams = (RadioGroup.LayoutParams) childAt.getLayoutParams();
            RadioGroup.LayoutParams layoutParams2 = new RadioGroup.LayoutParams(layoutParams.width, layoutParams.height, layoutParams.weight);
            if (getOrientation() == 0) {
                layoutParams2.setMargins(0, 0, -this.csa, 0);
            } else {
                layoutParams2.setMargins(0, 0, 0, -this.csa);
            }
            childAt.setLayoutParams(layoutParams2);
        }
    }

    private void dm(View view) {
        int iAgB = this.csd.agB();
        int iAgC = this.csd.agC();
        ((Button) view).setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{-16842919, -16842912}, new int[]{-16842919, R.attr.state_checked}}, new int[]{-7829368, this.csb, this.csc}));
        Drawable drawableMutate = android.support.v4.content.a.k(getContext(), iAgB).mutate();
        Drawable drawableMutate2 = android.support.v4.content.a.k(getContext(), iAgC).mutate();
        GradientDrawable gradientDrawable = (GradientDrawable) drawableMutate;
        gradientDrawable.setColor(this.csb);
        gradientDrawable.setStroke(this.csa, this.csb);
        GradientDrawable gradientDrawable2 = (GradientDrawable) drawableMutate2;
        gradientDrawable2.setStroke(this.csa, this.csb);
        gradientDrawable.setCornerRadii(this.csd.m599do(view));
        gradientDrawable2.setCornerRadii(this.csd.m599do(view));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842912}, drawableMutate2);
        stateListDrawable.addState(new int[]{R.attr.state_checked}, drawableMutate);
        com.ximalaya.ting.android.host.util.e.b.setBackgroundDrawable(view, stateListDrawable);
    }

    private class a {
        private float aPU;
        private final float csj;
        private final float[] csk;
        private final float[] csl;
        private final float[] csm;
        private final float[] csn;
        private final float[] cso;
        private final float[] csp;
        private float[] csq;
        private final int csh = com.ximalaya.ting.android.host.a.d.host_radio_checked;
        private final int csi = com.ximalaya.ting.android.host.a.d.host_radio_unchecked;
        private int csf = -1;
        private int csg = -1;

        public a(float f) {
            this.csj = TypedValue.applyDimension(1, 0.1f, SegmentedGroup.this.getResources().getDisplayMetrics());
            this.aPU = f;
            float f2 = this.aPU;
            float f3 = this.csj;
            this.csk = new float[]{f2, f2, f3, f3, f3, f3, f2, f2};
            this.csl = new float[]{f3, f3, f2, f2, f2, f2, f3, f3};
            this.csm = new float[]{f3, f3, f3, f3, f3, f3, f3, f3};
            this.csn = new float[]{f2, f2, f2, f2, f2, f2, f2, f2};
            this.cso = new float[]{f2, f2, f2, f2, f3, f3, f3, f3};
            this.csp = new float[]{f3, f3, f3, f3, f2, f2, f2, f2};
        }

        private int agA() {
            return SegmentedGroup.this.getChildCount();
        }

        private int dn(View view) {
            return SegmentedGroup.this.indexOfChild(view);
        }

        private void bU(int i, int i2) {
            if (this.csf == i && this.csg == i2) {
                return;
            }
            this.csf = i;
            this.csg = i2;
            int i3 = this.csf;
            if (i3 == 1) {
                this.csq = this.csn;
                return;
            }
            int i4 = this.csg;
            if (i4 == 0) {
                this.csq = SegmentedGroup.this.getOrientation() == 0 ? this.csk : this.cso;
            } else if (i4 == i3 - 1) {
                this.csq = SegmentedGroup.this.getOrientation() == 0 ? this.csl : this.csp;
            } else {
                this.csq = this.csm;
            }
        }

        public int agB() {
            return this.csh;
        }

        public int agC() {
            return this.csi;
        }

        /* JADX INFO: renamed from: do, reason: not valid java name */
        public float[] m599do(View view) {
            bU(agA(), dn(view));
            return this.csq;
        }
    }
}
