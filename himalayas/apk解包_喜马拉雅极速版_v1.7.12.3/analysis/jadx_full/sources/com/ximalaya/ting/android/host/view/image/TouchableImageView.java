package com.ximalaya.ting.android.host.view.image;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.tencent.smtt.sdk.WebView;
import com.ximalaya.ting.android.host.a;

/* JADX INFO: loaded from: classes2.dex */
public class TouchableImageView extends ImageView {
    private int cwS;
    private boolean cwT;
    private Paint ng;

    public TouchableImageView(Context context) {
        super(context);
        this.cwS = 0;
        this.cwT = false;
    }

    public TouchableImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.cwS = 0;
        this.cwT = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.j.TouchableImageView);
        try {
            this.cwT = typedArrayObtainStyledAttributes.getBoolean(a.j.TouchableImageView_is_square, false);
            int i = typedArrayObtainStyledAttributes.getInt(a.j.TouchableImageView_image_type, 0);
            if (i == 0) {
                this.cwS = 0;
            } else if (i == 1) {
                this.cwS = 1;
            } else if (i == 2) {
                this.cwS = 2;
            } else {
                this.cwS = 0;
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 3) {
            switch (action) {
                case 0:
                    ahs();
                    break;
                case 1:
                    ahr();
                    break;
            }
        } else {
            ahr();
        }
        return super.onTouchEvent(motionEvent);
    }

    private void ahr() {
        int i = this.cwS;
        if (i == 0 || i == 1) {
            this.ng = null;
            invalidate();
        } else if (i == 2) {
            Drawable drawable = getDrawable();
            if (drawable == null) {
                drawable = getBackground();
            }
            if (drawable != null) {
                drawable.clearColorFilter();
            }
        }
    }

    private void ahs() {
        int i = this.cwS;
        if (i == 0 || i == 1) {
            this.ng = new Paint();
            this.ng.setColor(WebView.NIGHT_MODE_COLOR);
            this.ng.setAlpha(100);
            invalidate();
            return;
        }
        if (i == 2) {
            Drawable drawable = getDrawable();
            if (drawable == null) {
                drawable = getBackground();
            }
            if (drawable != null) {
                drawable.setColorFilter(Color.parseColor("#CCCCCC"), PorterDuff.Mode.MULTIPLY);
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.ng != null) {
            if (this.cwS == 1) {
                canvas.drawCircle((getWidth() * 1.0f) / 2.0f, (getHeight() * 1.0f) / 2.0f, getWidth() / 2, this.ng);
            } else {
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.ng);
            }
        }
    }

    public int getImageType() {
        return this.cwS;
    }

    public void setImageType(int i) {
        this.cwS = i;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.cwT) {
            setMeasuredDimension(getDefaultSize(0, i), getDefaultSize(0, i2));
            int measuredWidth = getMeasuredWidth();
            getMeasuredHeight();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            i2 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            i = iMakeMeasureSpec;
        }
        super.onMeasure(i, i2);
    }
}
