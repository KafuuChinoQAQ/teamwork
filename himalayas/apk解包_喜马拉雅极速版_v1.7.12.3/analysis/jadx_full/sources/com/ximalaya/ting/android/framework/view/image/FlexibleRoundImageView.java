package com.ximalaya.ting.android.framework.view.image;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.ximalaya.ting.android.framework.c;
import com.ximalaya.ting.android.framework.view.a.a;

/* JADX INFO: loaded from: classes2.dex */
public class FlexibleRoundImageView extends ImageView {
    private int bzB;
    private a bzJ;
    private Drawable bzK;
    private int bzL;

    public FlexibleRoundImageView(Context context) {
        super(context);
        this.bzB = 15;
    }

    public FlexibleRoundImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlexibleRoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.bzB = 15;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.l.FlexibleRoundImageView, i, 0);
        this.bzL = typedArrayObtainStyledAttributes.getDimensionPixelSize(c.l.FlexibleRoundImageView_flexible_round_corner_radius, 0);
        this.bzB = typedArrayObtainStyledAttributes.getInt(c.l.FlexibleRoundImageView_flexible_round_corner, 15);
        setImageDrawable(getDrawable());
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            this.bzJ = new a(bitmap, this.bzL, this.bzB);
            setImageDrawable(this.bzJ);
        } else {
            this.bzJ = null;
            super.setImageDrawable(null);
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (drawable != null) {
            if (drawable instanceof a) {
                this.bzJ = (a) drawable;
                this.bzJ.setCornerRadius(this.bzL);
                this.bzJ.setCorners(this.bzB);
            } else {
                this.bzJ = new a(drawable, this.bzL, this.bzB);
            }
            super.setImageDrawable(this.bzJ);
            return;
        }
        this.bzJ = null;
        super.setImageDrawable(null);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        if (i > 0) {
            setImageDrawable(getResources().getDrawable(i));
        } else {
            super.setImageResource(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && !(drawable instanceof a)) {
            drawable = a.a(drawable, this.bzL, this.bzB);
        }
        this.bzK = drawable;
        super.setBackgroundDrawable(drawable);
    }

    public int getCornerRadius() {
        return this.bzL;
    }

    public void setCornerRadius(int i) {
        this.bzL = i;
        a aVar = this.bzJ;
        if (aVar != null) {
            aVar.setCornerRadius(i);
        }
    }

    public int getCorners() {
        return this.bzB;
    }

    public void setCorners(int i) {
        this.bzB = i;
        a aVar = this.bzJ;
        if (aVar != null) {
            aVar.setCorners(i);
        }
    }
}
