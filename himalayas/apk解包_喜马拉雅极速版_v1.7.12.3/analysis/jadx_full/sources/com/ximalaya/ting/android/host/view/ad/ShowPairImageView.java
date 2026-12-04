package com.ximalaya.ting.android.host.view.ad;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes2.dex */
public class ShowPairImageView extends ImageView {
    private int csY;

    public ShowPairImageView(Context context) {
        super(context);
    }

    public ShowPairImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ShowPairImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (getWidth() != 0 && getHeight() != 0 && this.csY > 0) {
            canvas.clipRect(0, 0, getWidth(), this.csY);
        }
        super.onDraw(canvas);
    }

    public void setShowHeight(int i) {
        this.csY = i;
        invalidate();
    }

    public int getShowHeight() {
        return this.csY;
    }
}
