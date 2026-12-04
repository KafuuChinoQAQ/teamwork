package com.ximalaya.ting.android.hybridview.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes2.dex */
public class CrossFadeIcon extends FrameLayout {
    protected Drawable cIY;
    protected Drawable cIZ;
    protected Drawable cJa;
    protected ImageView cJb;
    protected ImageView cJc;
    protected int cJd;

    public void setmFadePercent(int i) {
        this.cJd = i;
    }

    public CrossFadeIcon(Context context) {
        super(context);
        this.cJd = 0;
        init(context, null);
    }

    public CrossFadeIcon(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.cJd = 0;
        init(context, attributeSet);
    }

    public CrossFadeIcon(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.cJd = 0;
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.cJb = new ImageView(context);
        this.cJb.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.cJb.setLayoutParams(layoutParams);
        addView(this.cJb);
        this.cJc = new ImageView(context);
        this.cJc.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        this.cJc.setLayoutParams(layoutParams2);
        addView(this.cJc);
        this.cJc.setVisibility(8);
        if (attributeSet == null || isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.aG(getContext(), "CrossFadeIcon"));
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(e.aH(getContext(), "CrossFadeIcon_lowLayerIcon"), -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(e.aH(getContext(), "CrossFadeIcon_highLayerIcon"), -1);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(e.aH(getContext(), "CrossFadeIcon_lowLayerBackground"), -1);
        if (resourceId != -1) {
            this.cIZ = context.getResources().getDrawable(resourceId).mutate();
            this.cIZ.setAlpha(255);
            this.cJb.setImageDrawable(this.cIZ);
        }
        if (resourceId2 != -1) {
            this.cJa = context.getResources().getDrawable(resourceId2).mutate();
            ma(0);
            this.cJc.setImageDrawable(this.cJa);
        }
        if (resourceId3 != -1) {
            this.cIY = context.getResources().getDrawable(resourceId3).mutate();
            this.cIY.setAlpha(255);
            this.cJb.setBackgroundDrawable(this.cIY);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setCrossFadePercentage(int i) {
        this.cJd = Math.max(0, Math.min(i, 100));
        int lowLayerAlpha = getLowLayerAlpha();
        Drawable drawable = this.cIZ;
        if (drawable != null) {
            drawable.setAlpha(lowLayerAlpha);
            this.cJb.setImageDrawable(this.cIZ);
            this.cJb.invalidate();
        }
        Drawable drawable2 = this.cIY;
        if (drawable2 != null) {
            drawable2.setAlpha(lowLayerAlpha);
            this.cJb.setBackgroundDrawable(this.cIY);
        }
        if (this.cJa != null) {
            ma(255 - lowLayerAlpha);
        }
    }

    protected void ma(int i) {
        this.cJc.setVisibility(0);
        this.cJa.setAlpha(i);
        this.cJc.setImageDrawable(this.cJa);
        this.cJc.invalidate();
        this.cJb.invalidate();
    }

    private void akF() {
        ma(getHighLayerAlpha());
    }

    public void setLowLayerIconResId(int i) {
        this.cIZ = getContext().getResources().getDrawable(i).mutate();
        this.cIZ.setAlpha(getLowLayerAlpha());
        this.cJb.setImageDrawable(this.cIZ);
        this.cJb.invalidate();
    }

    public void setLowLayerIconBackground(int i) {
        this.cIY = getContext().getResources().getDrawable(i).mutate();
        this.cIY.setAlpha(255);
        this.cJb.setBackgroundDrawable(this.cIY);
    }

    public void setHighLayerIconResId(int i) {
        this.cJa = getContext().getResources().getDrawable(i).mutate();
        akF();
    }

    private int getHighLayerAlpha() {
        return Math.max(0, Math.min((int) ((this.cJd / 100.0f) * 255.0f), 255));
    }

    protected int getLowLayerAlpha() {
        return 255 - getHighLayerAlpha();
    }
}
