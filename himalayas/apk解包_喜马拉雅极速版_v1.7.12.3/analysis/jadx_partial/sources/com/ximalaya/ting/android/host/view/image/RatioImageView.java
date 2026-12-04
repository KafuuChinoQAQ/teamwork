package com.ximalaya.ting.android.host.view.image;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.ximalaya.ting.android.host.a;

/* JADX INFO: loaded from: classes2.dex */
public class RatioImageView extends ImageView {
    private float cwP;
    private boolean cwQ;

    public RatioImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.cwP = 0.0f;
    }

    public RatioImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.cwP = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.j.RatioImageView);
        this.cwP = typedArrayObtainStyledAttributes.getFloat(a.j.RatioImageView_ratio, 0.0f);
        this.cwQ = typedArrayObtainStyledAttributes.getBoolean(a.j.RatioImageView_needColorFilter, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    public RatioImageView(Context context) {
        super(context);
        this.cwP = 0.0f;
    }

    public void setRatio(float f) {
        this.cwP = f;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        float f = this.cwP;
        if (f != 0.0f) {
            i2 = View.MeasureSpec.makeMeasureSpec((int) (size / f), 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.cwQ) {
            return false;
        }
        switch (motionEvent.getAction()) {
            case 0:
                Drawable drawable = getDrawable();
                if (drawable != null) {
                    drawable.mutate().setColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
                }
                break;
            case 1:
            case 3:
                Drawable drawable2 = getDrawable();
                if (drawable2 != null) {
                    drawable2.mutate().clearColorFilter();
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}
