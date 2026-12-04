package android.support.v7.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {
    private static final int[] ahk = {R.attr.colorBackground};
    private static final x ahl;
    private boolean ahm;
    int ahn;
    int aho;
    final Rect ahp;
    final Rect ahq;
    private final w ahr;
    private boolean pK;

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            ahl = new u();
        } else if (Build.VERSION.SDK_INT >= 17) {
            ahl = new t();
        } else {
            ahl = new v();
        }
        ahl.nf();
    }

    public CardView(Context context) {
        this(context, null);
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.support.v7.b.a.C0030a.cardViewStyle);
    }

    public CardView(Context context, AttributeSet attributeSet, int i) {
        int color;
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i);
        this.ahp = new Rect();
        this.ahq = new Rect();
        this.ahr = new w() { // from class: android.support.v7.widget.CardView.1
            private Drawable ahs;

            @Override // android.support.v7.widget.w
            public void v(Drawable drawable) {
                this.ahs = drawable;
                CardView.this.setBackgroundDrawable(drawable);
            }

            @Override // android.support.v7.widget.w
            public boolean getUseCompatPadding() {
                return CardView.this.getUseCompatPadding();
            }

            @Override // android.support.v7.widget.w
            public boolean getPreventCornerOverlap() {
                return CardView.this.getPreventCornerOverlap();
            }

            @Override // android.support.v7.widget.w
            public void f(int i2, int i3, int i4, int i5) {
                CardView.this.ahq.set(i2, i3, i4, i5);
                CardView cardView = CardView.this;
                CardView.super.setPadding(i2 + cardView.ahp.left, i3 + CardView.this.ahp.top, i4 + CardView.this.ahp.right, i5 + CardView.this.ahp.bottom);
            }

            @Override // android.support.v7.widget.w
            public void al(int i2, int i3) {
                if (i2 > CardView.this.ahn) {
                    CardView.super.setMinimumWidth(i2);
                }
                if (i3 > CardView.this.aho) {
                    CardView.super.setMinimumHeight(i3);
                }
            }

            @Override // android.support.v7.widget.w
            public Drawable nd() {
                return this.ahs;
            }

            @Override // android.support.v7.widget.w
            public View ne() {
                return CardView.this;
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.v7.b.a.e.CardView, i, android.support.v7.b.a.d.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(android.support.v7.b.a.e.CardView_cardBackgroundColor)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(android.support.v7.b.a.e.CardView_cardBackgroundColor);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(ahk);
            int color2 = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color2, fArr);
            if (fArr[2] > 0.5f) {
                color = getResources().getColor(android.support.v7.b.a.b.cardview_light_background);
            } else {
                color = getResources().getColor(android.support.v7.b.a.b.cardview_dark_background);
            }
            colorStateListValueOf = ColorStateList.valueOf(color);
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(android.support.v7.b.a.e.CardView_cardCornerRadius, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(android.support.v7.b.a.e.CardView_cardElevation, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(android.support.v7.b.a.e.CardView_cardMaxElevation, 0.0f);
        this.pK = typedArrayObtainStyledAttributes.getBoolean(android.support.v7.b.a.e.CardView_cardUseCompatPadding, false);
        this.ahm = typedArrayObtainStyledAttributes.getBoolean(android.support.v7.b.a.e.CardView_cardPreventCornerOverlap, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.v7.b.a.e.CardView_contentPadding, 0);
        this.ahp.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.v7.b.a.e.CardView_contentPaddingLeft, dimensionPixelSize);
        this.ahp.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.v7.b.a.e.CardView_contentPaddingTop, dimensionPixelSize);
        this.ahp.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.v7.b.a.e.CardView_contentPaddingRight, dimensionPixelSize);
        this.ahp.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.v7.b.a.e.CardView_contentPaddingBottom, dimensionPixelSize);
        float f = dimension2 > dimension3 ? dimension2 : dimension3;
        this.ahn = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.v7.b.a.e.CardView_android_minWidth, 0);
        this.aho = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.v7.b.a.e.CardView_android_minHeight, 0);
        typedArrayObtainStyledAttributes.recycle();
        ahl.a(this.ahr, context, colorStateListValueOf, dimension, dimension2, f);
    }

    public boolean getUseCompatPadding() {
        return this.pK;
    }

    public void setUseCompatPadding(boolean z) {
        if (this.pK != z) {
            this.pK = z;
            ahl.g(this.ahr);
        }
    }

    public void setContentPadding(int i, int i2, int i3, int i4) {
        this.ahp.set(i, i2, i3, i4);
        ahl.f(this.ahr);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (!(ahl instanceof u)) {
            int mode = View.MeasureSpec.getMode(i);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                i = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(ahl.b(this.ahr)), View.MeasureSpec.getSize(i)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(ahl.c(this.ahr)), View.MeasureSpec.getSize(i2)), mode2);
            }
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        this.ahn = i;
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        this.aho = i;
        super.setMinimumHeight(i);
    }

    public void setCardBackgroundColor(int i) {
        ahl.a(this.ahr, ColorStateList.valueOf(i));
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        ahl.a(this.ahr, colorStateList);
    }

    public ColorStateList getCardBackgroundColor() {
        return ahl.i(this.ahr);
    }

    public int getContentPaddingLeft() {
        return this.ahp.left;
    }

    public int getContentPaddingRight() {
        return this.ahp.right;
    }

    public int getContentPaddingTop() {
        return this.ahp.top;
    }

    public int getContentPaddingBottom() {
        return this.ahp.bottom;
    }

    public void setRadius(float f) {
        ahl.a(this.ahr, f);
    }

    public float getRadius() {
        return ahl.d(this.ahr);
    }

    public void setCardElevation(float f) {
        ahl.c(this.ahr, f);
    }

    public float getCardElevation() {
        return ahl.e(this.ahr);
    }

    public void setMaxCardElevation(float f) {
        ahl.b(this.ahr, f);
    }

    public float getMaxCardElevation() {
        return ahl.a(this.ahr);
    }

    public boolean getPreventCornerOverlap() {
        return this.ahm;
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.ahm) {
            this.ahm = z;
            ahl.h(this.ahr);
        }
    }
}
